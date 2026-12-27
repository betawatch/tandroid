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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e53(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:309:0x05b9, code lost:
    
        r12 = org.telegram.ui.Dictation.DictationAsr.nativeFileNext(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x060b, code lost:
    
        r4 = org.telegram.ui.Dictation.DictationAsr.nativeFileNext(r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a7  */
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
        vs3 vs3Var;
        long nativeFileNew;
        String nativeFileNext;
        int i;
        String nativeFileNext2;
        int i2;
        vs3 vs3Var2;
        int i3;
        a4f a4fVar;
        a4f a4fVar2;
        SQLiteCursor sQLiteCursor;
        byte b = 5;
        SQLiteCursor sQLiteCursor2 = null;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                d01 d01Var = (d01) this.c;
                int i4 = this.b;
                e T = LaunchActivity.T();
                if (T != null) {
                    d01Var.dismiss();
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "create_bot");
                    premiumPreviewFragment.setCurrentAccount(i4);
                    T.presentFragment(premiumPreviewFragment);
                    return;
                }
                return;
            case 1:
                ((xr3) this.c).g(this.b);
                return;
            case 2:
                bt3 bt3Var = (bt3) this.c;
                int i5 = this.b;
                int i6 = i5 / 32;
                bt3Var.i = i6;
                if (bt3Var.e.length() > 0) {
                    bt3Var.b(null);
                }
                long o = DictationAsr.o(bt3Var.b);
                if (o == 0) {
                    bt3Var.b(bt3Var.s);
                    return;
                }
                DictationAsr.n0();
                dt3 dt3Var = bt3Var.a;
                synchronized (dt3Var.a) {
                    z = dt3Var.d;
                }
                if (!z) {
                    String a = bt3Var.b.a(bt3Var.c);
                    String str = a.split(",")[0];
                    nativeSessionNew = DictationAsr.nativeSessionNew(o, a, str, DictationAsr.P() ? 4 : 2, !DictationAsr.P());
                    if (nativeSessionNew != 0 && (vs3Var = bt3Var.t) != null && !vs3Var.a()) {
                        vs3 vs3Var3 = bt3Var.t;
                        DictationAsr.nativeSessionSetContext(nativeSessionNew, vs3Var3.a, vs3Var3.b, vs3Var3.c, 0.0f);
                    }
                    StringBuilder sb2 = new StringBuilder("Dictation: tinyasr: session ");
                    cz6.w(sb2, bt3Var.b.a, " in ", a, " (from ");
                    sb2.append(str);
                    sb2.append("), audio from ");
                    sb2.append(i6);
                    sb2.append(" ms");
                    lk4.b(sb2.toString());
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i7 = i5;
                    long j = 0;
                    while (true) {
                        try {
                            if (!bt3Var.p) {
                                boolean z3 = bt3Var.o;
                                int c = bt3Var.a.c() - i7;
                                if (c >= 2) {
                                    int min = i7 + Math.min(10240, c & (-2));
                                    byte[] b2 = bt3Var.a.b(i7, min);
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                    nativeSessionPush = DictationAsr.nativeSessionPush(nativeSessionNew, b2, 0, b2.length);
                                    j = (SystemClock.elapsedRealtime() - elapsedRealtime2) + j;
                                    try {
                                        bt3Var.q = min;
                                        bt3Var.a(nativeSessionPush);
                                        i7 = min;
                                    } catch (InterruptedException unused) {
                                        i7 = min;
                                        if (bt3Var.p) {
                                            sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                                            sb.append((i7 - i5) / 32);
                                            sb.append(" ms of audio, ");
                                            sb.append(j);
                                            sb.append(" ms busy, ");
                                            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                            sb.append(" ms in all");
                                            lk4.b(sb.toString());
                                        }
                                        DictationAsr.nativeSessionFree(nativeSessionNew);
                                        DictationAsr.s0(bt3Var.b);
                                        bt3Var.b(bt3Var.s);
                                        return;
                                    } catch (Throwable th) {
                                        th = th;
                                        i7 = min;
                                        if (bt3Var.p) {
                                            lk4.b("Dictation: tinyasr: cancelled, " + ((i7 - i5) / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms in all");
                                        }
                                        DictationAsr.nativeSessionFree(nativeSessionNew);
                                        DictationAsr.s0(bt3Var.b);
                                        throw th;
                                    }
                                } else if (z3) {
                                    nativeSessionFinish = DictationAsr.nativeSessionFinish(nativeSessionNew);
                                    bt3Var.a(nativeSessionFinish);
                                    lk4.b("Dictation: tinyasr: finished, " + ((i7 - i5) / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms in all");
                                } else {
                                    Thread.sleep(40L);
                                }
                            }
                        } catch (InterruptedException unused2) {
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    if (bt3Var.p) {
                        sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                        sb.append((i7 - i5) / 32);
                        sb.append(" ms of audio, ");
                        sb.append(j);
                        sb.append(" ms busy, ");
                        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        sb.append(" ms in all");
                        lk4.b(sb.toString());
                    }
                    DictationAsr.nativeSessionFree(nativeSessionNew);
                    DictationAsr.s0(bt3Var.b);
                    bt3Var.b(bt3Var.s);
                    return;
                }
                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                dt3 dt3Var2 = bt3Var.a;
                byte[] b3 = dt3Var2.b(i5, dt3Var2.c());
                bt3Var.q = i5 + b3.length;
                if (b3.length < 2) {
                    DictationAsr.s0(bt3Var.b);
                    while (!bt3Var.o && !bt3Var.p) {
                        try {
                            Thread.sleep(10L);
                        } catch (InterruptedException unused3) {
                        }
                    }
                    bt3Var.b(bt3Var.s);
                    return;
                }
                int length = b3.length / 2;
                float[] fArr = new float[length];
                int i8 = 0;
                while (i8 < length) {
                    int i9 = i8 << 1;
                    fArr[i8] = ((short) ((b3[i9] & 255) | (b3[i9 + 1] << 8))) / 32768.0f;
                    i8++;
                    z2 = z2;
                }
                nativeFileNew = DictationAsr.nativeFileNew(o, bt3Var.b.a(bt3Var.c), DictationAsr.P() ? (byte) 4 : (byte) 2);
                if (nativeFileNew != 0 && (vs3Var2 = bt3Var.t) != null && !vs3Var2.a()) {
                    vs3 vs3Var4 = bt3Var.t;
                    DictationAsr.nativeFileSetContext(nativeFileNew, vs3Var4.a, vs3Var4.b, vs3Var4.c, 0.0f);
                }
                try {
                    if (nativeFileNew == 0) {
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.s0(bt3Var.b);
                        while (!bt3Var.o && !bt3Var.p) {
                            Thread.sleep(10L);
                        }
                    } else {
                        for (int i10 = 0; !bt3Var.p && i10 < length; i10 += i) {
                            try {
                                i = 48000;
                                DictationAsr.nativeFilePush(nativeFileNew, fArr, i10, Math.min(48000, length - i10));
                                while (!bt3Var.p && nativeFileNext2 != null) {
                                    try {
                                        i2 = i;
                                    } catch (Exception e) {
                                        e = e;
                                        i2 = i;
                                    }
                                    try {
                                        DictationAsr.t(bt3Var.e, new JSONArray(nativeFileNext2), null, 0);
                                    } catch (Exception e2) {
                                        e = e2;
                                        lk4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext2.length() + " chars): " + e.getClass().getSimpleName());
                                        bt3Var.b(null);
                                        i = i2;
                                    }
                                    bt3Var.b(null);
                                    i = i2;
                                }
                            } catch (Throwable th3) {
                                if (nativeFileNew != 0) {
                                    DictationAsr.nativeFileFree(nativeFileNew);
                                }
                                DictationAsr.s0(bt3Var.b);
                                while (!bt3Var.o && !bt3Var.p) {
                                    try {
                                        Thread.sleep(10L);
                                    } catch (InterruptedException unused4) {
                                    }
                                }
                                bt3Var.b(bt3Var.s);
                                throw th3;
                            }
                        }
                        if (!bt3Var.p) {
                            DictationAsr.nativeFileFinish(nativeFileNew);
                            while (!bt3Var.p && nativeFileNext != null) {
                                try {
                                    DictationAsr.t(bt3Var.e, new JSONArray(nativeFileNext), null, 0);
                                } catch (Exception e3) {
                                    lk4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e3.getClass().getSimpleName());
                                }
                                bt3Var.b(null);
                            }
                        }
                        lk4.b("Dictation: tinyasr: file pass in " + bt3Var.c + ", " + (length / 16) + " ms of audio in " + (SystemClock.elapsedRealtime() - elapsedRealtime3) + " ms");
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.s0(bt3Var.b);
                        while (!bt3Var.o && !bt3Var.p) {
                            Thread.sleep(10L);
                        }
                    }
                } catch (InterruptedException unused5) {
                }
                bt3Var.b(bt3Var.s);
                return;
            case 3:
                xt3 xt3Var = (xt3) this.c;
                int i11 = this.b;
                ExecutorService executorService = DictationLid.a;
                xt3Var.f(i11, 0L, null);
                return;
            case 4:
                ege egeVar = (ege) this.c;
                int i12 = this.b;
                ExecutorService executorService2 = DictationLid.a;
                egeVar.a(Integer.valueOf(i12));
                return;
            case 5:
                ((x34) this.c).D0(this.b);
                return;
            case 6:
                i94 i94Var = (i94) this.c;
                int i13 = this.b;
                if (i94Var.T1) {
                    j84 j84Var = i94Var.x1;
                    if (j84Var != null && j84Var.l()) {
                        try {
                            i94Var.y.performHapticFeedback(3);
                        } catch (Exception unused6) {
                        }
                    }
                    i94Var.U1 = true;
                    int max = Math.max(50, i13 - 100);
                    an.i3(new e53((Object) i94Var, max, (byte) 6), max);
                    return;
                }
                return;
            case 7:
                cb4 cb4Var = (cb4) this.c;
                cb4Var.Q = this.b;
                cb4Var.P = true;
                try {
                    cb4Var.performHapticFeedback(3, 2);
                } catch (Exception unused7) {
                }
                ValueAnimator valueAnimator = cb4Var.U;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = cb4Var.V;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                cb4Var.U = duration;
                duration.setInterpolator(c93.f);
                cb4Var.U.addUpdateListener(new ya4(cb4Var, b));
                cb4Var.U.addListener(new za4(cb4Var, r8));
                cb4Var.U.start();
                return;
            case 8:
                ce4 ce4Var = (ce4) this.c;
                int i14 = this.b;
                ef3 ef3Var = ce4Var.Q;
                nl Q = ef3Var.Q();
                ef3Var.V(Q, 1034, new af3(Q, i14, b));
                return;
            case 9:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.c;
                int i15 = this.b;
                boolean z4 = FilesMigrationService.c;
                jl4.t();
                ((NotificationManager) filesMigrationService.getSystemService("notification")).notify(q28.X4, zl.a(filesMigrationService, o48.n0).setContentTitle(oo6.M0(2131748064, null)).setContentText(i15 + "/" + filesMigrationService.a).setSmallIcon(R.drawable.notification).setAutoCancel(false).setProgress(filesMigrationService.a, i15, false).build());
                return;
            case 10:
                ((d84) this.c).C0(this.b, 0, null);
                return;
            case 11:
                ((n75) this.c).B0(this.b, true);
                return;
            case 12:
                int i16 = this.b;
                bt6 bt6Var = (bt6) this.c;
                c F = c.F(i16);
                q28 f = q28.f(i16);
                he5 he5Var = new he5(f, bt6Var, F, i16);
                f.a(he5Var, q28.i4);
                an.i3(he5Var, 10000L);
                if (F.e == null && F.D < 0) {
                    F.o0();
                }
                F.m0();
                he5Var.a();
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
                q28.f(this.b).n((wg5) this.c, q28.i4);
                return;
            case 15:
                pk5 pk5Var = (pk5) this.c;
                int i18 = this.b;
                nl5 nl5Var = pk5Var.b;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(i18);
                    nl5Var.m5 = Integer.valueOf(i18);
                }
                w51 w51Var = new w51(nl5Var.H, new sa3());
                Resources resources = nl5Var.getContext().getResources();
                if (i18 == 2) {
                    i3 = R.drawable.msg_voice_bluetooth;
                } else if (i18 == 0) {
                    i3 = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i3 = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                w51Var.M(resources.getDrawable(i3).mutate(), nl5.T0(i18)).k(nl5Var.b1());
                return;
            case 16:
                to5 to5Var = (to5) this.c;
                int i19 = this.b;
                AnimatorSet animatorSet = new AnimatorSet();
                int childCount = to5Var.n.getChildCount();
                for (int i20 = 0; i20 < childCount; i20++) {
                    View childAt = to5Var.n.getChildAt(i20);
                    to5Var.n.getClass();
                    if (RecyclerView.U(childAt) >= i19) {
                        childAt.setAlpha(0.0f);
                        int min2 = (int) ((Math.min(to5Var.n.getMeasuredHeight(), Math.max(0, childAt.getTop())) / to5Var.n.getMeasuredHeight()) * 100.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay(min2);
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return;
            case 17:
                l46 l46Var = (l46) this.c;
                int i21 = this.b;
                int i22 = l46.H;
                l46Var.a(R.drawable.intro_powerful_mask, 17, i21, true);
                l46Var.c();
                l46Var.b(l46Var.w, 23, true);
                l46Var.d();
                Intro.a(i21);
                return;
            case 18:
                bs8 bs8Var = (bs8) this.c;
                int i23 = this.b;
                ezb ezbVar = bs8Var.p1;
                bs8Var.p0(ezbVar, null);
                rm8.e(i23).j(ezbVar.c);
                return;
            case 19:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                int i24 = this.b;
                String str2 = LaunchActivity.I1;
                ConnectionsManager.getInstance(launchActivity.S).cancelRequest(i24, true);
                return;
            case 20:
                ((hs6) this.c).a.f[this.b].E(1.0f);
                return;
            case 21:
                df dfVar = (df) this.c;
                int i25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    dfVar.o(i25);
                    return;
                } catch (Exception e4) {
                    lk4.g(e4, true);
                    return;
                }
            case 22:
                MediaController mediaController = (MediaController) this.c;
                int i26 = this.b;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                if (i26 == -1) {
                    if (mediaController.H(mediaController.y0) && !mediaController.G()) {
                        mediaController.P(mediaController.y0, true);
                    }
                    mediaController.Y = (byte) 0;
                    mediaController.b0 = (byte) 0;
                } else if (i26 == 1) {
                    mediaController.b0 = (byte) 2;
                    if (mediaController.c0) {
                        mediaController.c0 = false;
                        if (mediaController.H(mediaController.y0) && mediaController.G()) {
                            mediaController.Q(mediaController.y0);
                        }
                    }
                } else if (i26 == -3) {
                    mediaController.b0 = (byte) 1;
                } else if (i26 == -2) {
                    mediaController.b0 = (byte) 0;
                    if (mediaController.H(mediaController.y0) && !mediaController.G()) {
                        mediaController.P(mediaController.y0, true);
                        mediaController.c0 = true;
                    }
                }
                mediaController.l0();
                return;
            case 23:
                s07 s07Var = (s07) this.c;
                int i27 = this.b;
                MediaController mediaController2 = s07Var.a;
                if (i27 == 1) {
                    if (mediaController2.H(mediaController2.y0) && !mediaController2.G()) {
                        mediaController2.P(mediaController2.y0, true);
                    } else if (mediaController2.I()) {
                        mediaController2.A0(2, 0, false, false);
                    }
                    h24 h24Var = h24.Q1;
                    if (h24Var != null && (a4fVar2 = h24Var.l1) != null && a4fVar2.x) {
                        a4fVar2.a.f0();
                        a4fVar2.n();
                        a4fVar2.j0.d(true, true);
                    }
                    mediaController2.a0 = true;
                    return;
                }
                if (i27 == 0) {
                    mediaController2.a0 = false;
                    return;
                }
                if (i27 == 2) {
                    h24 h24Var2 = h24.Q1;
                    if (h24Var2 != null && (a4fVar = h24Var2.l1) != null && a4fVar.x) {
                        a4fVar.a.f0();
                        a4fVar.n();
                        a4fVar.j0.d(true, true);
                    }
                    mediaController2.a0 = true;
                    return;
                }
                return;
            case 24:
                c57 c57Var = (c57) this.c;
                int i28 = this.b;
                c57Var.Z[i28] = false;
                c57Var.a0[i28] = true;
                Runnable[] runnableArr = c57Var.Y;
                Runnable runnable = runnableArr[i28];
                if (runnable != null) {
                    runnable.run();
                    runnableArr[i28] = null;
                    return;
                }
                return;
            case 25:
                ((of7) this.c).b.b.I(this.b);
                return;
            case 26:
                int i29 = this.b;
                TLRPC.TL_help_appConfig tL_help_appConfig = (TLRPC.TL_help_appConfig) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = ms7.b0(i29).b;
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
                    lk4.g(e5, true);
                    return;
                }
            case 27:
                int i30 = this.b;
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase2 = ms7.b0(i30).b;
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
                    lk4.g(e6, true);
                    return;
                }
            case 28:
                ?? r1 = this.b;
                xfe xfeVar = (xfe) this.c;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = ms7.b0(r1).b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteCursor = sQLiteDatabase3.queryFinalized("SELECT data FROM web_browser_settings", new Object[0]);
                            try {
                                TL_account.WebBrowserSettings webBrowserSettings = sQLiteCursor.next() ? (TL_account.WebBrowserSettings) sQLiteCursor.tlObjectValue(0, new sb7((byte) 27), true) : null;
                                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                                    xfeVar.a(Long.valueOf(tL_webBrowserSettings.hash), tL_webBrowserSettings);
                                } else {
                                    xfeVar.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e7) {
                                e = e7;
                                lk4.g(e, true);
                                xfeVar.a(0L, null);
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
                    SQLiteDatabase sQLiteDatabase4 = ms7.b0(i31).b;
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
                    lk4.g(e9, true);
                    return;
                }
        }
    }

    public /* synthetic */ e53(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
