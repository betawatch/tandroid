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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class l53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l53(int i, Object obj, byte b) {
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
        bt3 bt3Var;
        long nativeFileNew;
        String nativeFileNext;
        int i;
        String nativeFileNext2;
        int i2;
        bt3 bt3Var2;
        int i3;
        bld bldVar;
        bld bldVar2;
        SQLiteCursor sQLiteCursor;
        byte b = 5;
        SQLiteCursor sQLiteCursor2 = null;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                h01 h01Var = (h01) this.c;
                int i4 = this.b;
                e T = LaunchActivity.T();
                if (T != null) {
                    h01Var.dismiss();
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "create_bot");
                    premiumPreviewFragment.setCurrentAccount(i4);
                    T.presentFragment(premiumPreviewFragment);
                    return;
                }
                return;
            case 1:
                ((cs3) this.c).g(this.b);
                return;
            case 2:
                ht3 ht3Var = (ht3) this.c;
                int i5 = this.b;
                int i6 = i5 / 32;
                ht3Var.i = i6;
                if (ht3Var.e.length() > 0) {
                    ht3Var.b(null);
                }
                long o = DictationAsr.o(ht3Var.b);
                if (o == 0) {
                    ht3Var.b(ht3Var.s);
                    return;
                }
                DictationAsr.n0();
                jt3 jt3Var = ht3Var.a;
                synchronized (jt3Var.a) {
                    z = jt3Var.d;
                }
                if (!z) {
                    String a = ht3Var.b.a(ht3Var.c);
                    String str = a.split(",")[0];
                    nativeSessionNew = DictationAsr.nativeSessionNew(o, a, str, DictationAsr.P() ? 4 : 2, !DictationAsr.P());
                    if (nativeSessionNew != 0 && (bt3Var = ht3Var.t) != null && !bt3Var.a()) {
                        bt3 bt3Var3 = ht3Var.t;
                        DictationAsr.nativeSessionSetContext(nativeSessionNew, bt3Var3.a, bt3Var3.b, bt3Var3.c, 0.0f);
                    }
                    StringBuilder sb2 = new StringBuilder("Dictation: tinyasr: session ");
                    jz6.w(sb2, ht3Var.b.a, " in ", a, " (from ");
                    sb2.append(str);
                    sb2.append("), audio from ");
                    sb2.append(i6);
                    sb2.append(" ms");
                    rk4.b(sb2.toString());
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i7 = i5;
                    long j = 0;
                    while (true) {
                        try {
                            if (!ht3Var.p) {
                                boolean z3 = ht3Var.o;
                                int c = ht3Var.a.c() - i7;
                                if (c >= 2) {
                                    int min = i7 + Math.min(10240, c & (-2));
                                    byte[] b2 = ht3Var.a.b(i7, min);
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                    nativeSessionPush = DictationAsr.nativeSessionPush(nativeSessionNew, b2, 0, b2.length);
                                    j = (SystemClock.elapsedRealtime() - elapsedRealtime2) + j;
                                    try {
                                        ht3Var.q = min;
                                        ht3Var.a(nativeSessionPush);
                                        i7 = min;
                                    } catch (InterruptedException unused) {
                                        i7 = min;
                                        if (ht3Var.p) {
                                            sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                                            sb.append((i7 - i5) / 32);
                                            sb.append(" ms of audio, ");
                                            sb.append(j);
                                            sb.append(" ms busy, ");
                                            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                            sb.append(" ms in all");
                                            rk4.b(sb.toString());
                                        }
                                        DictationAsr.nativeSessionFree(nativeSessionNew);
                                        DictationAsr.s0(ht3Var.b);
                                        ht3Var.b(ht3Var.s);
                                        return;
                                    } catch (Throwable th) {
                                        th = th;
                                        i7 = min;
                                        if (ht3Var.p) {
                                            rk4.b("Dictation: tinyasr: cancelled, " + ((i7 - i5) / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms in all");
                                        }
                                        DictationAsr.nativeSessionFree(nativeSessionNew);
                                        DictationAsr.s0(ht3Var.b);
                                        throw th;
                                    }
                                } else if (z3) {
                                    nativeSessionFinish = DictationAsr.nativeSessionFinish(nativeSessionNew);
                                    ht3Var.a(nativeSessionFinish);
                                    rk4.b("Dictation: tinyasr: finished, " + ((i7 - i5) / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms in all");
                                } else {
                                    Thread.sleep(40L);
                                }
                            }
                        } catch (InterruptedException unused2) {
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    if (ht3Var.p) {
                        sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                        sb.append((i7 - i5) / 32);
                        sb.append(" ms of audio, ");
                        sb.append(j);
                        sb.append(" ms busy, ");
                        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        sb.append(" ms in all");
                        rk4.b(sb.toString());
                    }
                    DictationAsr.nativeSessionFree(nativeSessionNew);
                    DictationAsr.s0(ht3Var.b);
                    ht3Var.b(ht3Var.s);
                    return;
                }
                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                jt3 jt3Var2 = ht3Var.a;
                byte[] b3 = jt3Var2.b(i5, jt3Var2.c());
                ht3Var.q = i5 + b3.length;
                if (b3.length < 2) {
                    DictationAsr.s0(ht3Var.b);
                    while (!ht3Var.o && !ht3Var.p) {
                        try {
                            Thread.sleep(10L);
                        } catch (InterruptedException unused3) {
                        }
                    }
                    ht3Var.b(ht3Var.s);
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
                nativeFileNew = DictationAsr.nativeFileNew(o, ht3Var.b.a(ht3Var.c), DictationAsr.P() ? (byte) 4 : (byte) 2);
                if (nativeFileNew != 0 && (bt3Var2 = ht3Var.t) != null && !bt3Var2.a()) {
                    bt3 bt3Var4 = ht3Var.t;
                    DictationAsr.nativeFileSetContext(nativeFileNew, bt3Var4.a, bt3Var4.b, bt3Var4.c, 0.0f);
                }
                try {
                    if (nativeFileNew == 0) {
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.s0(ht3Var.b);
                        while (!ht3Var.o && !ht3Var.p) {
                            Thread.sleep(10L);
                        }
                    } else {
                        for (int i10 = 0; !ht3Var.p && i10 < length; i10 += i) {
                            try {
                                i = 48000;
                                DictationAsr.nativeFilePush(nativeFileNew, fArr, i10, Math.min(48000, length - i10));
                                while (!ht3Var.p && nativeFileNext2 != null) {
                                    try {
                                        i2 = i;
                                    } catch (Exception e) {
                                        e = e;
                                        i2 = i;
                                    }
                                    try {
                                        DictationAsr.t(ht3Var.e, new JSONArray(nativeFileNext2), null, 0);
                                    } catch (Exception e2) {
                                        e = e2;
                                        rk4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext2.length() + " chars): " + e.getClass().getSimpleName());
                                        ht3Var.b(null);
                                        i = i2;
                                    }
                                    ht3Var.b(null);
                                    i = i2;
                                }
                            } catch (Throwable th3) {
                                if (nativeFileNew != 0) {
                                    DictationAsr.nativeFileFree(nativeFileNew);
                                }
                                DictationAsr.s0(ht3Var.b);
                                while (!ht3Var.o && !ht3Var.p) {
                                    try {
                                        Thread.sleep(10L);
                                    } catch (InterruptedException unused4) {
                                    }
                                }
                                ht3Var.b(ht3Var.s);
                                throw th3;
                            }
                        }
                        if (!ht3Var.p) {
                            DictationAsr.nativeFileFinish(nativeFileNew);
                            while (!ht3Var.p && nativeFileNext != null) {
                                try {
                                    DictationAsr.t(ht3Var.e, new JSONArray(nativeFileNext), null, 0);
                                } catch (Exception e3) {
                                    rk4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e3.getClass().getSimpleName());
                                }
                                ht3Var.b(null);
                            }
                        }
                        rk4.b("Dictation: tinyasr: file pass in " + ht3Var.c + ", " + (length / 16) + " ms of audio in " + (SystemClock.elapsedRealtime() - elapsedRealtime3) + " ms");
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.s0(ht3Var.b);
                        while (!ht3Var.o && !ht3Var.p) {
                            Thread.sleep(10L);
                        }
                    }
                } catch (InterruptedException unused5) {
                }
                ht3Var.b(ht3Var.s);
                return;
            case 3:
                cu3 cu3Var = (cu3) this.c;
                int i11 = this.b;
                ExecutorService executorService = DictationLid.a;
                cu3Var.d(i11, 0L, null);
                return;
            case 4:
                cxc cxcVar = (cxc) this.c;
                int i12 = this.b;
                ExecutorService executorService2 = DictationLid.a;
                cxcVar.a(Integer.valueOf(i12));
                return;
            case 5:
                ((b44) this.c).D0(this.b);
                return;
            case 6:
                n94 n94Var = (n94) this.c;
                int i13 = this.b;
                if (n94Var.T1) {
                    o84 o84Var = n94Var.x1;
                    if (o84Var != null && o84Var.l()) {
                        try {
                            n94Var.y.performHapticFeedback(3);
                        } catch (Exception unused6) {
                        }
                    }
                    n94Var.U1 = true;
                    int max = Math.max(50, i13 - 100);
                    cn.h3(new l53((Object) n94Var, max, (byte) 6), max);
                    return;
                }
                return;
            case 7:
                hb4 hb4Var = (hb4) this.c;
                hb4Var.Q = this.b;
                hb4Var.P = true;
                try {
                    hb4Var.performHapticFeedback(3, 2);
                } catch (Exception unused7) {
                }
                ValueAnimator valueAnimator = hb4Var.U;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = hb4Var.V;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                hb4Var.U = duration;
                duration.setInterpolator(k93.f);
                hb4Var.U.addUpdateListener(new db4(hb4Var, b));
                hb4Var.U.addListener(new eb4(hb4Var, r8));
                hb4Var.U.start();
                return;
            case 8:
                ie4 ie4Var = (ie4) this.c;
                int i14 = this.b;
                lf3 lf3Var = ie4Var.Q;
                pl Q = lf3Var.Q();
                lf3Var.V(Q, 1034, new hf3(Q, i14, b));
                return;
            case 9:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.c;
                int i15 = this.b;
                boolean z4 = FilesMigrationService.c;
                pl4.t();
                ((NotificationManager) filesMigrationService.getSystemService("notification")).notify(v28.X4, bm.a(filesMigrationService, t48.n0).setContentTitle(uo6.M0(2131748064, null)).setContentText(i15 + "/" + filesMigrationService.a).setSmallIcon(R.drawable.notification).setAutoCancel(false).setProgress(filesMigrationService.a, i15, false).build());
                return;
            case 10:
                ((i84) this.c).C0(this.b, 0, null);
                return;
            case 11:
                ((r75) this.c).B0(this.b, true);
                return;
            case 12:
                int i16 = this.b;
                ht6 ht6Var = (ht6) this.c;
                c F = c.F(i16);
                v28 f = v28.f(i16);
                le5 le5Var = new le5(f, ht6Var, F, i16);
                f.a(le5Var, v28.i4);
                cn.h3(le5Var, 10000L);
                if (F.e == null && F.D < 0) {
                    F.o0();
                }
                F.m0();
                le5Var.a();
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
                v28.f(this.b).n((dh5) this.c, v28.i4);
                return;
            case 15:
                wk5 wk5Var = (wk5) this.c;
                int i18 = this.b;
                ul5 ul5Var = wk5Var.b;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(i18);
                    ul5Var.m5 = Integer.valueOf(i18);
                }
                b61 b61Var = new b61(ul5Var.H, new za3());
                Resources resources = ul5Var.getContext().getResources();
                if (i18 == 2) {
                    i3 = R.drawable.msg_voice_bluetooth;
                } else if (i18 == 0) {
                    i3 = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i3 = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                b61Var.M(resources.getDrawable(i3).mutate(), ul5.T0(i18)).k(ul5Var.b1());
                return;
            case 16:
                ap5 ap5Var = (ap5) this.c;
                int i19 = this.b;
                AnimatorSet animatorSet = new AnimatorSet();
                int childCount = ap5Var.n.getChildCount();
                for (int i20 = 0; i20 < childCount; i20++) {
                    View childAt = ap5Var.n.getChildAt(i20);
                    ap5Var.n.getClass();
                    if (RecyclerView.U(childAt) >= i19) {
                        childAt.setAlpha(0.0f);
                        int min2 = (int) ((Math.min(ap5Var.n.getMeasuredHeight(), Math.max(0, childAt.getTop())) / ap5Var.n.getMeasuredHeight()) * 100.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay(min2);
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return;
            case 17:
                s46 s46Var = (s46) this.c;
                int i21 = this.b;
                int i22 = s46.H;
                s46Var.a(R.drawable.intro_powerful_mask, 17, i21, true);
                s46Var.c();
                s46Var.b(s46Var.w, 23, true);
                s46Var.d();
                Intro.a(i21);
                return;
            case 18:
                fs8 fs8Var = (fs8) this.c;
                int i23 = this.b;
                lzb lzbVar = fs8Var.p1;
                fs8Var.p0(lzbVar, null);
                vm8.e(i23).j(lzbVar.c);
                return;
            case 19:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                int i24 = this.b;
                String str2 = LaunchActivity.I1;
                ConnectionsManager.getInstance(launchActivity.S).cancelRequest(i24, true);
                return;
            case 20:
                ((ns6) this.c).a.f[this.b].E(1.0f);
                return;
            case 21:
                ef efVar = (ef) this.c;
                int i25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    efVar.o(i25);
                    return;
                } catch (Exception e4) {
                    rk4.g(e4, true);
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
                y07 y07Var = (y07) this.c;
                int i27 = this.b;
                MediaController mediaController2 = y07Var.a;
                if (i27 == 1) {
                    if (mediaController2.H(mediaController2.y0) && !mediaController2.G()) {
                        mediaController2.P(mediaController2.y0, true);
                    } else if (mediaController2.I()) {
                        mediaController2.A0(2, 0, false, false);
                    }
                    l24 l24Var = l24.Q1;
                    if (l24Var != null && (bldVar2 = l24Var.l1) != null && bldVar2.x) {
                        bldVar2.a.f0();
                        bldVar2.n();
                        bldVar2.j0.d(true, true);
                    }
                    mediaController2.a0 = true;
                    return;
                }
                if (i27 == 0) {
                    mediaController2.a0 = false;
                    return;
                }
                if (i27 == 2) {
                    l24 l24Var2 = l24.Q1;
                    if (l24Var2 != null && (bldVar = l24Var2.l1) != null && bldVar.x) {
                        bldVar.a.f0();
                        bldVar.n();
                        bldVar.j0.d(true, true);
                    }
                    mediaController2.a0 = true;
                    return;
                }
                return;
            case 24:
                i57 i57Var = (i57) this.c;
                int i28 = this.b;
                i57Var.Z[i28] = false;
                i57Var.a0[i28] = true;
                Runnable[] runnableArr = i57Var.Y;
                Runnable runnable = runnableArr[i28];
                if (runnable != null) {
                    runnable.run();
                    runnableArr[i28] = null;
                    return;
                }
                return;
            case 25:
                ((wf7) this.c).b.b.I(this.b);
                return;
            case 26:
                int i29 = this.b;
                TLRPC.TL_help_appConfig tL_help_appConfig = (TLRPC.TL_help_appConfig) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = qs7.a0(i29).b;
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
                    rk4.g(e5, true);
                    return;
                }
            case 27:
                int i30 = this.b;
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase2 = qs7.a0(i30).b;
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
                    rk4.g(e6, true);
                    return;
                }
            case 28:
                ?? r1 = this.b;
                vwc vwcVar = (vwc) this.c;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = qs7.a0(r1).b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteCursor = sQLiteDatabase3.queryFinalized("SELECT data FROM web_browser_settings", new Object[0]);
                            try {
                                TL_account.WebBrowserSettings webBrowserSettings = sQLiteCursor.next() ? (TL_account.WebBrowserSettings) sQLiteCursor.tlObjectValue(0, new zb7((byte) 27), true) : null;
                                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                                    vwcVar.a(Long.valueOf(tL_webBrowserSettings.hash), tL_webBrowserSettings);
                                } else {
                                    vwcVar.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e7) {
                                e = e7;
                                rk4.g(e, true);
                                vwcVar.a(0L, null);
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
                    SQLiteDatabase sQLiteDatabase4 = qs7.a0(i31).b;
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
                    rk4.g(e9, true);
                    return;
                }
        }
    }

    public /* synthetic */ l53(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
