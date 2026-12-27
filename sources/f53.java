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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f53(int i, Object obj, byte b) {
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
        ws3 ws3Var;
        long nativeFileNew;
        String nativeFileNext;
        int i;
        String nativeFileNext2;
        int i2;
        ws3 ws3Var2;
        int i3;
        p5f p5fVar;
        p5f p5fVar2;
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
                ((yr3) this.c).g(this.b);
                return;
            case 2:
                ct3 ct3Var = (ct3) this.c;
                int i5 = this.b;
                int i6 = i5 / 32;
                ct3Var.i = i6;
                if (ct3Var.e.length() > 0) {
                    ct3Var.b(null);
                }
                long o = DictationAsr.o(ct3Var.b);
                if (o == 0) {
                    ct3Var.b(ct3Var.s);
                    return;
                }
                DictationAsr.n0();
                et3 et3Var = ct3Var.a;
                synchronized (et3Var.a) {
                    z = et3Var.d;
                }
                if (!z) {
                    String a = ct3Var.b.a(ct3Var.c);
                    String str = a.split(",")[0];
                    nativeSessionNew = DictationAsr.nativeSessionNew(o, a, str, DictationAsr.P() ? 4 : 2, !DictationAsr.P());
                    if (nativeSessionNew != 0 && (ws3Var = ct3Var.t) != null && !ws3Var.a()) {
                        ws3 ws3Var3 = ct3Var.t;
                        DictationAsr.nativeSessionSetContext(nativeSessionNew, ws3Var3.a, ws3Var3.b, ws3Var3.c, 0.0f);
                    }
                    StringBuilder sb2 = new StringBuilder("Dictation: tinyasr: session ");
                    qz6.w(sb2, ct3Var.b.a, " in ", a, " (from ");
                    sb2.append(str);
                    sb2.append("), audio from ");
                    sb2.append(i6);
                    sb2.append(" ms");
                    mk4.b(sb2.toString());
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i7 = i5;
                    long j = 0;
                    while (true) {
                        try {
                            if (!ct3Var.p) {
                                boolean z3 = ct3Var.o;
                                int c = ct3Var.a.c() - i7;
                                if (c >= 2) {
                                    int min = i7 + Math.min(10240, c & (-2));
                                    byte[] b2 = ct3Var.a.b(i7, min);
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                    nativeSessionPush = DictationAsr.nativeSessionPush(nativeSessionNew, b2, 0, b2.length);
                                    j = (SystemClock.elapsedRealtime() - elapsedRealtime2) + j;
                                    try {
                                        ct3Var.q = min;
                                        ct3Var.a(nativeSessionPush);
                                        i7 = min;
                                    } catch (InterruptedException unused) {
                                        i7 = min;
                                        if (ct3Var.p) {
                                            sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                                            sb.append((i7 - i5) / 32);
                                            sb.append(" ms of audio, ");
                                            sb.append(j);
                                            sb.append(" ms busy, ");
                                            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                            sb.append(" ms in all");
                                            mk4.b(sb.toString());
                                        }
                                        DictationAsr.nativeSessionFree(nativeSessionNew);
                                        DictationAsr.s0(ct3Var.b);
                                        ct3Var.b(ct3Var.s);
                                        return;
                                    } catch (Throwable th) {
                                        th = th;
                                        i7 = min;
                                        if (ct3Var.p) {
                                            mk4.b("Dictation: tinyasr: cancelled, " + ((i7 - i5) / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms in all");
                                        }
                                        DictationAsr.nativeSessionFree(nativeSessionNew);
                                        DictationAsr.s0(ct3Var.b);
                                        throw th;
                                    }
                                } else if (z3) {
                                    nativeSessionFinish = DictationAsr.nativeSessionFinish(nativeSessionNew);
                                    ct3Var.a(nativeSessionFinish);
                                    mk4.b("Dictation: tinyasr: finished, " + ((i7 - i5) / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms in all");
                                } else {
                                    Thread.sleep(40L);
                                }
                            }
                        } catch (InterruptedException unused2) {
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    if (ct3Var.p) {
                        sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                        sb.append((i7 - i5) / 32);
                        sb.append(" ms of audio, ");
                        sb.append(j);
                        sb.append(" ms busy, ");
                        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        sb.append(" ms in all");
                        mk4.b(sb.toString());
                    }
                    DictationAsr.nativeSessionFree(nativeSessionNew);
                    DictationAsr.s0(ct3Var.b);
                    ct3Var.b(ct3Var.s);
                    return;
                }
                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                et3 et3Var2 = ct3Var.a;
                byte[] b3 = et3Var2.b(i5, et3Var2.c());
                ct3Var.q = i5 + b3.length;
                if (b3.length < 2) {
                    DictationAsr.s0(ct3Var.b);
                    while (!ct3Var.o && !ct3Var.p) {
                        try {
                            Thread.sleep(10L);
                        } catch (InterruptedException unused3) {
                        }
                    }
                    ct3Var.b(ct3Var.s);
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
                nativeFileNew = DictationAsr.nativeFileNew(o, ct3Var.b.a(ct3Var.c), DictationAsr.P() ? (byte) 4 : (byte) 2);
                if (nativeFileNew != 0 && (ws3Var2 = ct3Var.t) != null && !ws3Var2.a()) {
                    ws3 ws3Var4 = ct3Var.t;
                    DictationAsr.nativeFileSetContext(nativeFileNew, ws3Var4.a, ws3Var4.b, ws3Var4.c, 0.0f);
                }
                try {
                    if (nativeFileNew == 0) {
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.s0(ct3Var.b);
                        while (!ct3Var.o && !ct3Var.p) {
                            Thread.sleep(10L);
                        }
                    } else {
                        for (int i10 = 0; !ct3Var.p && i10 < length; i10 += i) {
                            try {
                                i = 48000;
                                DictationAsr.nativeFilePush(nativeFileNew, fArr, i10, Math.min(48000, length - i10));
                                while (!ct3Var.p && nativeFileNext2 != null) {
                                    try {
                                        i2 = i;
                                    } catch (Exception e) {
                                        e = e;
                                        i2 = i;
                                    }
                                    try {
                                        DictationAsr.t(ct3Var.e, new JSONArray(nativeFileNext2), null, 0);
                                    } catch (Exception e2) {
                                        e = e2;
                                        mk4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext2.length() + " chars): " + e.getClass().getSimpleName());
                                        ct3Var.b(null);
                                        i = i2;
                                    }
                                    ct3Var.b(null);
                                    i = i2;
                                }
                            } catch (Throwable th3) {
                                if (nativeFileNew != 0) {
                                    DictationAsr.nativeFileFree(nativeFileNew);
                                }
                                DictationAsr.s0(ct3Var.b);
                                while (!ct3Var.o && !ct3Var.p) {
                                    try {
                                        Thread.sleep(10L);
                                    } catch (InterruptedException unused4) {
                                    }
                                }
                                ct3Var.b(ct3Var.s);
                                throw th3;
                            }
                        }
                        if (!ct3Var.p) {
                            DictationAsr.nativeFileFinish(nativeFileNew);
                            while (!ct3Var.p && nativeFileNext != null) {
                                try {
                                    DictationAsr.t(ct3Var.e, new JSONArray(nativeFileNext), null, 0);
                                } catch (Exception e3) {
                                    mk4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e3.getClass().getSimpleName());
                                }
                                ct3Var.b(null);
                            }
                        }
                        mk4.b("Dictation: tinyasr: file pass in " + ct3Var.c + ", " + (length / 16) + " ms of audio in " + (SystemClock.elapsedRealtime() - elapsedRealtime3) + " ms");
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.s0(ct3Var.b);
                        while (!ct3Var.o && !ct3Var.p) {
                            Thread.sleep(10L);
                        }
                    }
                } catch (InterruptedException unused5) {
                }
                ct3Var.b(ct3Var.s);
                return;
            case 3:
                yt3 yt3Var = (yt3) this.c;
                int i11 = this.b;
                ExecutorService executorService = DictationLid.a;
                yt3Var.f(i11, 0L, null);
                return;
            case 4:
                qhe qheVar = (qhe) this.c;
                int i12 = this.b;
                ExecutorService executorService2 = DictationLid.a;
                qheVar.a(Integer.valueOf(i12));
                return;
            case 5:
                ((y34) this.c).D0(this.b);
                return;
            case 6:
                j94 j94Var = (j94) this.c;
                int i13 = this.b;
                if (j94Var.T1) {
                    k84 k84Var = j94Var.x1;
                    if (k84Var != null && k84Var.l()) {
                        try {
                            j94Var.y.performHapticFeedback(3);
                        } catch (Exception unused6) {
                        }
                    }
                    j94Var.U1 = true;
                    int max = Math.max(50, i13 - 100);
                    an.i3(new f53((Object) j94Var, max, (byte) 6), max);
                    return;
                }
                return;
            case 7:
                db4 db4Var = (db4) this.c;
                db4Var.Q = this.b;
                db4Var.P = true;
                try {
                    db4Var.performHapticFeedback(3, 2);
                } catch (Exception unused7) {
                }
                ValueAnimator valueAnimator = db4Var.U;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = db4Var.V;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                db4Var.U = duration;
                duration.setInterpolator(d93.f);
                db4Var.U.addUpdateListener(new za4(db4Var, b));
                db4Var.U.addListener(new ab4(db4Var, r8));
                db4Var.U.start();
                return;
            case 8:
                de4 de4Var = (de4) this.c;
                int i14 = this.b;
                ff3 ff3Var = de4Var.Q;
                nl Q = ff3Var.Q();
                ff3Var.V(Q, 1034, new bf3(Q, i14, b));
                return;
            case 9:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.c;
                int i15 = this.b;
                boolean z4 = FilesMigrationService.c;
                kl4.t();
                ((NotificationManager) filesMigrationService.getSystemService("notification")).notify(e38.X4, zl.a(filesMigrationService, c58.n0).setContentTitle(qo6.M0(2131748064, null)).setContentText(i15 + "/" + filesMigrationService.a).setSmallIcon(R.drawable.notification).setAutoCancel(false).setProgress(filesMigrationService.a, i15, false).build());
                return;
            case 10:
                ((e84) this.c).C0(this.b, 0, null);
                return;
            case 11:
                ((o75) this.c).B0(this.b, true);
                return;
            case 12:
                int i16 = this.b;
                dt6 dt6Var = (dt6) this.c;
                c F = c.F(i16);
                e38 f = e38.f(i16);
                ie5 ie5Var = new ie5(f, dt6Var, F, i16);
                f.a(ie5Var, e38.i4);
                an.i3(ie5Var, 10000L);
                if (F.e == null && F.D < 0) {
                    F.o0();
                }
                F.m0();
                ie5Var.a();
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
                e38.f(this.b).n((yg5) this.c, e38.i4);
                return;
            case 15:
                rk5 rk5Var = (rk5) this.c;
                int i18 = this.b;
                pl5 pl5Var = rk5Var.b;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(i18);
                    pl5Var.m5 = Integer.valueOf(i18);
                }
                x51 x51Var = new x51(pl5Var.H, new ta3());
                Resources resources = pl5Var.getContext().getResources();
                if (i18 == 2) {
                    i3 = R.drawable.msg_voice_bluetooth;
                } else if (i18 == 0) {
                    i3 = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i3 = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                x51Var.M(resources.getDrawable(i3).mutate(), pl5.T0(i18)).k(pl5Var.b1());
                return;
            case 16:
                vo5 vo5Var = (vo5) this.c;
                int i19 = this.b;
                AnimatorSet animatorSet = new AnimatorSet();
                int childCount = vo5Var.n.getChildCount();
                for (int i20 = 0; i20 < childCount; i20++) {
                    View childAt = vo5Var.n.getChildAt(i20);
                    vo5Var.n.getClass();
                    if (RecyclerView.U(childAt) >= i19) {
                        childAt.setAlpha(0.0f);
                        int min2 = (int) ((Math.min(vo5Var.n.getMeasuredHeight(), Math.max(0, childAt.getTop())) / vo5Var.n.getMeasuredHeight()) * 100.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay(min2);
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return;
            case 17:
                n46 n46Var = (n46) this.c;
                int i21 = this.b;
                int i22 = n46.H;
                n46Var.a(R.drawable.intro_powerful_mask, 17, i21, true);
                n46Var.c();
                n46Var.b(n46Var.w, 23, true);
                n46Var.d();
                Intro.a(i21);
                return;
            case 18:
                bt8 bt8Var = (bt8) this.c;
                int i23 = this.b;
                l0c l0cVar = bt8Var.p1;
                bt8Var.p0(l0cVar, null);
                rn8.e(i23).j(l0cVar.c);
                return;
            case 19:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                int i24 = this.b;
                String str2 = LaunchActivity.I1;
                ConnectionsManager.getInstance(launchActivity.S).cancelRequest(i24, true);
                return;
            case 20:
                ((js6) this.c).a.f[this.b].E(1.0f);
                return;
            case 21:
                df dfVar = (df) this.c;
                int i25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    dfVar.o(i25);
                    return;
                } catch (Exception e4) {
                    mk4.g(e4, true);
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
                g17 g17Var = (g17) this.c;
                int i27 = this.b;
                MediaController mediaController2 = g17Var.a;
                if (i27 == 1) {
                    if (mediaController2.H(mediaController2.y0) && !mediaController2.G()) {
                        mediaController2.P(mediaController2.y0, true);
                    } else if (mediaController2.I()) {
                        mediaController2.A0(2, 0, false, false);
                    }
                    i24 i24Var = i24.Q1;
                    if (i24Var != null && (p5fVar2 = i24Var.l1) != null && p5fVar2.x) {
                        p5fVar2.a.f0();
                        p5fVar2.n();
                        p5fVar2.j0.d(true, true);
                    }
                    mediaController2.a0 = true;
                    return;
                }
                if (i27 == 0) {
                    mediaController2.a0 = false;
                    return;
                }
                if (i27 == 2) {
                    i24 i24Var2 = i24.Q1;
                    if (i24Var2 != null && (p5fVar = i24Var2.l1) != null && p5fVar.x) {
                        p5fVar.a.f0();
                        p5fVar.n();
                        p5fVar.j0.d(true, true);
                    }
                    mediaController2.a0 = true;
                    return;
                }
                return;
            case 24:
                q57 q57Var = (q57) this.c;
                int i28 = this.b;
                q57Var.Z[i28] = false;
                q57Var.a0[i28] = true;
                Runnable[] runnableArr = q57Var.Y;
                Runnable runnable = runnableArr[i28];
                if (runnable != null) {
                    runnable.run();
                    runnableArr[i28] = null;
                    return;
                }
                return;
            case 25:
                ((cg7) this.c).b.b.I(this.b);
                return;
            case 26:
                int i29 = this.b;
                TLRPC.TL_help_appConfig tL_help_appConfig = (TLRPC.TL_help_appConfig) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = at7.b0(i29).b;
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
                    mk4.g(e5, true);
                    return;
                }
            case 27:
                int i30 = this.b;
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase2 = at7.b0(i30).b;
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
                    mk4.g(e6, true);
                    return;
                }
            case 28:
                ?? r1 = this.b;
                jhe jheVar = (jhe) this.c;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = at7.b0(r1).b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteCursor = sQLiteDatabase3.queryFinalized("SELECT data FROM web_browser_settings", new Object[0]);
                            try {
                                TL_account.WebBrowserSettings webBrowserSettings = sQLiteCursor.next() ? (TL_account.WebBrowserSettings) sQLiteCursor.tlObjectValue(0, new gc7((byte) 27), true) : null;
                                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                                    jheVar.a(Long.valueOf(tL_webBrowserSettings.hash), tL_webBrowserSettings);
                                } else {
                                    jheVar.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e7) {
                                e = e7;
                                mk4.g(e, true);
                                jheVar.a(0L, null);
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
                    SQLiteDatabase sQLiteDatabase4 = at7.b0(i31).b;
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
                    mk4.g(e9, true);
                    return;
                }
        }
    }

    public /* synthetic */ f53(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
