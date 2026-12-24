// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.NotificationManager;
import android.content.res.Resources;
import android.os.SystemClock;
import android.util.Property;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.Intro;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d33(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:309:0x05b7, code lost:
    
        r12 = org.telegram.ui.Dictation.DictationAsr.nativeFileNext(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0609, code lost:
    
        r4 = org.telegram.ui.Dictation.DictationAsr.nativeFileNext(r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a6  */
    /* JADX WARN: Type inference failed for: r1v77, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        long nativeSessionNew;
        StringBuilder sb;
        String nativeSessionPush;
        String nativeSessionFinish;
        lp3 lp3Var;
        long nativeFileNew;
        String nativeFileNext;
        int i;
        String nativeFileNext2;
        int i2;
        lp3 lp3Var2;
        int i3;
        tcd tcdVar;
        tcd tcdVar2;
        SQLiteCursor sQLiteCursor;
        byte b = 23;
        SQLiteCursor sQLiteCursor2 = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ry0 ry0Var = (ry0) this.c;
                int i4 = this.b;
                e T = LaunchActivity.T();
                if (T != null) {
                    ry0Var.dismiss();
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "create_bot");
                    premiumPreviewFragment.setCurrentAccount(i4);
                    T.presentFragment(premiumPreviewFragment);
                    return;
                }
                return;
            case 1:
                ((mo3) this.c).g(this.b);
                return;
            case 2:
                rp3 rp3Var = (rp3) this.c;
                int i5 = this.b;
                int i6 = i5 / 32;
                rp3Var.i = i6;
                if (rp3Var.e.length() > 0) {
                    rp3Var.b(null);
                }
                long o = DictationAsr.o(rp3Var.b);
                if (o == 0) {
                    rp3Var.b(rp3Var.s);
                    return;
                }
                DictationAsr.n0();
                tp3 tp3Var = rp3Var.a;
                synchronized (tp3Var.a) {
                    z = tp3Var.d;
                }
                if (!z) {
                    String a = rp3Var.b.a(rp3Var.c);
                    String str = a.split(",")[0];
                    nativeSessionNew = DictationAsr.nativeSessionNew(o, a, str, DictationAsr.P() ? 4 : 2, !DictationAsr.P());
                    if (nativeSessionNew != 0 && (lp3Var = rp3Var.t) != null && !lp3Var.a()) {
                        lp3 lp3Var3 = rp3Var.t;
                        DictationAsr.nativeSessionSetContext(nativeSessionNew, lp3Var3.a, lp3Var3.b, lp3Var3.c, 0.0f);
                    }
                    StringBuilder sb2 = new StringBuilder("Dictation: tinyasr: session ");
                    j47.u(sb2, rp3Var.b.a, " in ", a, " (from ");
                    sb2.append(str);
                    sb2.append("), audio from ");
                    sb2.append(i6);
                    sb2.append(" ms");
                    zf4.b(sb2.toString());
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i7 = i5;
                    long j = 0;
                    while (true) {
                        try {
                            if (!rp3Var.p) {
                                boolean z2 = rp3Var.o;
                                int c = rp3Var.a.c() - i7;
                                if (c >= 2) {
                                    int min = i7 + Math.min(10240, c & (-2));
                                    byte[] b3 = rp3Var.a.b(i7, min);
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                    nativeSessionPush = DictationAsr.nativeSessionPush(nativeSessionNew, b3, 0, b3.length);
                                    j = (SystemClock.elapsedRealtime() - elapsedRealtime2) + j;
                                    try {
                                        rp3Var.q = min;
                                        rp3Var.a(nativeSessionPush);
                                        i7 = min;
                                    } catch (InterruptedException unused) {
                                        i7 = min;
                                        if (rp3Var.p) {
                                            sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                                            sb.append((i7 - i5) / 32);
                                            sb.append(" ms of audio, ");
                                            sb.append(j);
                                            sb.append(" ms busy, ");
                                            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                            sb.append(" ms in all");
                                            zf4.b(sb.toString());
                                        }
                                        DictationAsr.nativeSessionFree(nativeSessionNew);
                                        DictationAsr.s0(rp3Var.b);
                                        rp3Var.b(rp3Var.s);
                                        return;
                                    } catch (Throwable th) {
                                        th = th;
                                        i7 = min;
                                        if (rp3Var.p) {
                                            zf4.b("Dictation: tinyasr: cancelled, " + ((i7 - i5) / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms in all");
                                        }
                                        DictationAsr.nativeSessionFree(nativeSessionNew);
                                        DictationAsr.s0(rp3Var.b);
                                        throw th;
                                    }
                                } else if (z2) {
                                    nativeSessionFinish = DictationAsr.nativeSessionFinish(nativeSessionNew);
                                    rp3Var.a(nativeSessionFinish);
                                    zf4.b("Dictation: tinyasr: finished, " + ((i7 - i5) / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms in all");
                                } else {
                                    Thread.sleep(40L);
                                }
                            }
                        } catch (InterruptedException unused2) {
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    if (rp3Var.p) {
                        sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                        sb.append((i7 - i5) / 32);
                        sb.append(" ms of audio, ");
                        sb.append(j);
                        sb.append(" ms busy, ");
                        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        sb.append(" ms in all");
                        zf4.b(sb.toString());
                    }
                    DictationAsr.nativeSessionFree(nativeSessionNew);
                    DictationAsr.s0(rp3Var.b);
                    rp3Var.b(rp3Var.s);
                    return;
                }
                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                tp3 tp3Var2 = rp3Var.a;
                byte[] b4 = tp3Var2.b(i5, tp3Var2.c());
                rp3Var.q = i5 + b4.length;
                if (b4.length < 2) {
                    DictationAsr.s0(rp3Var.b);
                    while (!rp3Var.o && !rp3Var.p) {
                        try {
                            Thread.sleep(10L);
                        } catch (InterruptedException unused3) {
                        }
                    }
                    rp3Var.b(rp3Var.s);
                    return;
                }
                int length = b4.length / 2;
                float[] fArr = new float[length];
                int i8 = 0;
                while (i8 < length) {
                    int i9 = i8 << 1;
                    fArr[i8] = ((short) ((b4[i9] & 255) | (b4[i9 + 1] << 8))) / 32768.0f;
                    i8++;
                    b2 = b2;
                }
                nativeFileNew = DictationAsr.nativeFileNew(o, rp3Var.b.a(rp3Var.c), DictationAsr.P() ? (byte) 4 : (byte) 2);
                if (nativeFileNew != 0 && (lp3Var2 = rp3Var.t) != null && !lp3Var2.a()) {
                    lp3 lp3Var4 = rp3Var.t;
                    DictationAsr.nativeFileSetContext(nativeFileNew, lp3Var4.a, lp3Var4.b, lp3Var4.c, 0.0f);
                }
                try {
                    if (nativeFileNew == 0) {
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.s0(rp3Var.b);
                        while (!rp3Var.o && !rp3Var.p) {
                            Thread.sleep(10L);
                        }
                    } else {
                        for (int i10 = 0; !rp3Var.p && i10 < length; i10 += i) {
                            try {
                                i = 48000;
                                DictationAsr.nativeFilePush(nativeFileNew, fArr, i10, Math.min(48000, length - i10));
                                while (!rp3Var.p && nativeFileNext2 != null) {
                                    try {
                                        i2 = i;
                                    } catch (Exception e) {
                                        e = e;
                                        i2 = i;
                                    }
                                    try {
                                        DictationAsr.t(rp3Var.e, new JSONArray(nativeFileNext2), null, 0);
                                    } catch (Exception e2) {
                                        e = e2;
                                        zf4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext2.length() + " chars): " + e.getClass().getSimpleName());
                                        rp3Var.b(null);
                                        i = i2;
                                    }
                                    rp3Var.b(null);
                                    i = i2;
                                }
                            } catch (Throwable th3) {
                                if (nativeFileNew != 0) {
                                    DictationAsr.nativeFileFree(nativeFileNew);
                                }
                                DictationAsr.s0(rp3Var.b);
                                while (!rp3Var.o && !rp3Var.p) {
                                    try {
                                        Thread.sleep(10L);
                                    } catch (InterruptedException unused4) {
                                    }
                                }
                                rp3Var.b(rp3Var.s);
                                throw th3;
                            }
                        }
                        if (!rp3Var.p) {
                            DictationAsr.nativeFileFinish(nativeFileNew);
                            while (!rp3Var.p && nativeFileNext != null) {
                                try {
                                    DictationAsr.t(rp3Var.e, new JSONArray(nativeFileNext), null, 0);
                                } catch (Exception e3) {
                                    zf4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e3.getClass().getSimpleName());
                                }
                                rp3Var.b(null);
                            }
                        }
                        zf4.b("Dictation: tinyasr: file pass in " + rp3Var.c + ", " + (length / 16) + " ms of audio in " + (SystemClock.elapsedRealtime() - elapsedRealtime3) + " ms");
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.s0(rp3Var.b);
                        while (!rp3Var.o && !rp3Var.p) {
                            Thread.sleep(10L);
                        }
                    }
                } catch (InterruptedException unused5) {
                }
                rp3Var.b(rp3Var.s);
                return;
            case 3:
                mq3 mq3Var = (mq3) this.c;
                int i11 = this.b;
                ExecutorService executorService = DictationLid.a;
                mq3Var.a(null, 0L, i11);
                return;
            case 4:
                cqc cqcVar = (cqc) this.c;
                int i12 = this.b;
                ExecutorService executorService2 = DictationLid.a;
                cqcVar.a(Integer.valueOf(i12));
                return;
            case 5:
                ((b04) this.c).D0(this.b);
                return;
            case 6:
                n54 n54Var = (n54) this.c;
                int i13 = this.b;
                if (n54Var.Q1) {
                    o44 o44Var = n54Var.u1;
                    if (o44Var != null && o44Var.l()) {
                        try {
                            n54Var.y.performHapticFeedback(3);
                        } catch (Exception unused6) {
                        }
                    }
                    n54Var.R1 = true;
                    int max = Math.max(50, i13 - 100);
                    bm.h3(new d33((Object) n54Var, max, (byte) 6), max);
                    return;
                }
                return;
            case 7:
                e74 e74Var = (e74) this.c;
                e74Var.N = this.b;
                e74Var.M = true;
                try {
                    e74Var.performHapticFeedback(3, 2);
                } catch (Exception unused7) {
                }
                ValueAnimator valueAnimator = e74Var.R;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = e74Var.S;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                e74Var.R = duration;
                duration.setInterpolator(a73.f);
                e74Var.R.addUpdateListener(new a74(e74Var, (byte) 5));
                e74Var.R.addListener(new b74(e74Var, r8));
                e74Var.R.start();
                return;
            case 8:
                y94 y94Var = (y94) this.c;
                int i14 = this.b;
                uc3 uc3Var = y94Var.N;
                ok Q = uc3Var.Q();
                uc3Var.V(Q, 1034, new qc3(Q, i14, b2));
                return;
            case 9:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.c;
                int i15 = this.b;
                boolean z3 = FilesMigrationService.c;
                xu2.o();
                ((NotificationManager) filesMigrationService.getSystemService("notification")).notify(xw7.X4, al.a(filesMigrationService, vy7.k0).setContentTitle(wi6.M0(2131748092, null)).setContentText(i15 + "/" + filesMigrationService.a).setSmallIcon(R.drawable.notification).setAutoCancel(false).setProgress(filesMigrationService.a, i15, false).build());
                return;
            case 10:
                ((i44) this.c).C0(this.b, 0, null);
                return;
            case 11:
                ((s25) this.c).B0(this.b, true);
                return;
            case 12:
                int i16 = this.b;
                xo6 xo6Var = (xo6) this.c;
                c F = c.F(i16);
                xw7 f = xw7.f(i16);
                a95 a95Var = new a95(f, xo6Var, F, i16);
                f.a(a95Var, xw7.h4);
                bm.h3(a95Var, 10000L);
                if (F.e == null && F.D < 0) {
                    F.o0();
                }
                F.m0();
                a95Var.a();
                return;
            case 13:
                c cVar = (c) this.c;
                int i17 = this.b;
                HashSet hashSet = cVar.H;
                hashSet.remove(Integer.valueOf(i17));
                if (hashSet.isEmpty()) {
                    cVar.g0();
                    return;
                }
                return;
            case 14:
                xw7.f(this.b).n((rb5) this.c, xw7.h4);
                return;
            case 15:
                kf5 kf5Var = (kf5) this.c;
                int i18 = this.b;
                jg5 jg5Var = kf5Var.b;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(i18);
                    jg5Var.j5 = Integer.valueOf(i18);
                }
                j41 j41Var = new j41(jg5Var.E, new m83());
                Resources resources = jg5Var.getContext().getResources();
                if (i18 == 2) {
                    i3 = R.drawable.msg_voice_bluetooth;
                } else if (i18 == 0) {
                    i3 = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i3 = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                j41Var.M(resources.getDrawable(i3).mutate(), jg5.T0(i18)).k(jg5Var.b1());
                return;
            case 16:
                pj5 pj5Var = (pj5) this.c;
                int i19 = this.b;
                AnimatorSet animatorSet = new AnimatorSet();
                int childCount = pj5Var.n.getChildCount();
                for (int i20 = 0; i20 < childCount; i20++) {
                    View childAt = pj5Var.n.getChildAt(i20);
                    pj5Var.n.getClass();
                    if (RecyclerView.U(childAt) >= i19) {
                        childAt.setAlpha(0.0f);
                        int min2 = (int) ((Math.min(pj5Var.n.getMeasuredHeight(), Math.max(0, childAt.getTop())) / pj5Var.n.getMeasuredHeight()) * 100.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay(min2);
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return;
            case 17:
                vy5 vy5Var = (vy5) this.c;
                int i21 = this.b;
                int i22 = vy5.E;
                vy5Var.a(R.drawable.intro_powerful_mask, 17, i21, true);
                vy5Var.c();
                vy5Var.b(vy5Var.w, 23, true);
                vy5Var.d();
                Intro.a(i21);
                return;
            case 18:
                sm8 sm8Var = (sm8) this.c;
                int i23 = this.b;
                vsb vsbVar = sm8Var.m1;
                sm8Var.p0(vsbVar, null);
                hh8.e(i23).j(vsbVar.c);
                return;
            case 19:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                int i24 = this.b;
                String str2 = LaunchActivity.G1;
                ConnectionsManager.getInstance(launchActivity.P).cancelRequest(i24, true);
                return;
            case 20:
                ((nm6) this.c).a.f[this.b].E(1.0f);
                return;
            case 21:
                de deVar = (de) this.c;
                int i25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                try {
                    deVar.o(i25);
                    return;
                } catch (Exception e4) {
                    zf4.g(e4, true);
                    return;
                }
            case 22:
                MediaController mediaController = (MediaController) this.c;
                int i26 = this.b;
                ConcurrentHashMap concurrentHashMap2 = MediaController.K1;
                if (i26 == -1) {
                    if (mediaController.H(mediaController.v0) && !mediaController.G()) {
                        mediaController.P(mediaController.v0, true);
                    }
                    mediaController.V = (byte) 0;
                    mediaController.Y = (byte) 0;
                } else if (i26 == 1) {
                    mediaController.Y = (byte) 2;
                    if (mediaController.Z) {
                        mediaController.Z = false;
                        if (mediaController.H(mediaController.v0) && mediaController.G()) {
                            mediaController.Q(mediaController.v0);
                        }
                    }
                } else if (i26 == -3) {
                    mediaController.Y = (byte) 1;
                } else if (i26 == -2) {
                    mediaController.Y = (byte) 0;
                    if (mediaController.H(mediaController.v0) && !mediaController.G()) {
                        mediaController.P(mediaController.v0, true);
                        mediaController.Z = true;
                    }
                }
                mediaController.l0();
                return;
            case 23:
                iv6 iv6Var = (iv6) this.c;
                int i27 = this.b;
                MediaController mediaController2 = iv6Var.a;
                if (i27 == 1) {
                    if (mediaController2.H(mediaController2.v0) && !mediaController2.G()) {
                        mediaController2.P(mediaController2.v0, true);
                    } else if (mediaController2.I()) {
                        mediaController2.A0(2, 0, false, false);
                    }
                    ly3 ly3Var = ly3.N1;
                    if (ly3Var != null && (tcdVar2 = ly3Var.i1) != null && tcdVar2.x) {
                        tcdVar2.a.f0();
                        tcdVar2.n();
                        tcdVar2.g0.d(true, true);
                    }
                    mediaController2.X = true;
                    return;
                }
                if (i27 == 0) {
                    mediaController2.X = false;
                    return;
                }
                if (i27 == 2) {
                    ly3 ly3Var2 = ly3.N1;
                    if (ly3Var2 != null && (tcdVar = ly3Var2.i1) != null && tcdVar.x) {
                        tcdVar.a.f0();
                        tcdVar.n();
                        tcdVar.g0.d(true, true);
                    }
                    mediaController2.X = true;
                    return;
                }
                return;
            case 24:
                uz6 uz6Var = (uz6) this.c;
                int i28 = this.b;
                uz6Var.W[i28] = false;
                uz6Var.X[i28] = true;
                Runnable[] runnableArr = uz6Var.V;
                Runnable runnable = runnableArr[i28];
                if (runnable != null) {
                    runnable.run();
                    runnableArr[i28] = null;
                    return;
                }
                return;
            case 25:
                ((ka7) this.c).b.b.I(this.b);
                return;
            case 26:
                int i29 = this.b;
                TLRPC.TL_help_appConfig tL_help_appConfig = (TLRPC.TL_help_appConfig) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = en7.a0(i29).b;
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.executeFast("DELETE FROM app_config").stepThis().dispose();
                        if (tL_help_appConfig != null) {
                            SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("INSERT INTO app_config VALUES(?)");
                            executeFast.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_help_appConfig.getObjectSize());
                            tL_help_appConfig.serializeToStream(nativeByteBuffer);
                            executeFast.bindByteBuffer(1, nativeByteBuffer);
                            executeFast.step();
                            nativeByteBuffer.reuse();
                            executeFast.dispose();
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    zf4.g(e5, true);
                    return;
                }
            case 27:
                int i30 = this.b;
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase2 = en7.a0(i30).b;
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.executeFast("DELETE FROM effects").stepThis().dispose();
                        if (messages_availableeffects != null) {
                            SQLitePreparedStatement executeFast2 = sQLiteDatabase2.executeFast("INSERT INTO effects VALUES(?)");
                            executeFast2.requery();
                            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(messages_availableeffects.getObjectSize());
                            messages_availableeffects.serializeToStream(nativeByteBuffer2);
                            executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                            executeFast2.step();
                            nativeByteBuffer2.reuse();
                            executeFast2.dispose();
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e6) {
                    zf4.g(e6, true);
                    return;
                }
            case 28:
                ?? r1 = this.b;
                vpc vpcVar = (vpc) this.c;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = en7.a0(r1).b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteCursor = sQLiteDatabase3.queryFinalized("SELECT data FROM web_browser_settings", new Object[0]);
                            try {
                                TL_account.WebBrowserSettings webBrowserSettings = sQLiteCursor.next() ? (TL_account.WebBrowserSettings) sQLiteCursor.tlObjectValue(0, new o67(b), true) : null;
                                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                                    vpcVar.a(Long.valueOf(tL_webBrowserSettings.hash), tL_webBrowserSettings);
                                } else {
                                    vpcVar.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e7) {
                                e = e7;
                                zf4.g(e, true);
                                vpcVar.a(0L, null);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                    return;
                                }
                                return;
                            }
                        }
                        if (sQLiteCursor2 != null) {
                            sQLiteCursor2.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th4) {
                        th = th4;
                        sQLiteCursor2 = r1;
                        if (sQLiteCursor2 != null) {
                            sQLiteCursor2.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e8) {
                    e = e8;
                    sQLiteCursor = null;
                } catch (Throwable th5) {
                    th = th5;
                    if (sQLiteCursor2 != null) {
                    }
                    throw th;
                }
            default:
                int i31 = this.b;
                TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = (TL_account.TL_webBrowserSettings) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase4 = en7.a0(i31).b;
                    if (sQLiteDatabase4 != null) {
                        sQLiteDatabase4.executeFast("DELETE FROM web_browser_settings").stepThis().dispose();
                        if (tL_webBrowserSettings2 != null) {
                            SQLitePreparedStatement executeFast3 = sQLiteDatabase4.executeFast("INSERT INTO web_browser_settings VALUES(?)");
                            executeFast3.requery();
                            executeFast3.bindTlObject(1, tL_webBrowserSettings2);
                            executeFast3.step();
                            executeFast3.dispose();
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e9) {
                    zf4.g(e9, true);
                    return;
                }
        }
    }

    public /* synthetic */ d33(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
