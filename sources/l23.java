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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class l23 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l23(int i, Object obj, byte b) {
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
        wp3 wp3Var;
        long nativeFileNew;
        String nativeFileNext;
        int i;
        String nativeFileNext2;
        int i2;
        wp3 wp3Var2;
        int i3;
        vzf vzfVar;
        vzf vzfVar2;
        SQLiteCursor sQLiteCursor;
        byte b = 5;
        SQLiteCursor sQLiteCursor2 = null;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                dz0 dz0Var = (dz0) this.c;
                int i4 = this.b;
                e T = LaunchActivity.T();
                if (T != null) {
                    dz0Var.dismiss();
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "create_bot");
                    premiumPreviewFragment.setCurrentAccount(i4);
                    T.presentFragment(premiumPreviewFragment);
                    return;
                }
                return;
            case 1:
                ((yo3) this.c).g(this.b);
                return;
            case 2:
                cq3 cq3Var = (cq3) this.c;
                int i5 = this.b;
                int i6 = i5 / 32;
                cq3Var.i = i6;
                if (cq3Var.e.length() > 0) {
                    cq3Var.b(null);
                }
                long o = DictationAsr.o(cq3Var.b);
                if (o == 0) {
                    cq3Var.b(cq3Var.s);
                    return;
                }
                DictationAsr.n0();
                eq3 eq3Var = cq3Var.a;
                synchronized (eq3Var.a) {
                    z = eq3Var.d;
                }
                if (!z) {
                    String a = cq3Var.b.a(cq3Var.c);
                    String str = a.split(",")[0];
                    nativeSessionNew = DictationAsr.nativeSessionNew(o, a, str, DictationAsr.P() ? 4 : 2, !DictationAsr.P());
                    if (nativeSessionNew != 0 && (wp3Var = cq3Var.t) != null && !wp3Var.a()) {
                        wp3 wp3Var3 = cq3Var.t;
                        DictationAsr.nativeSessionSetContext(nativeSessionNew, wp3Var3.a, wp3Var3.b, wp3Var3.c, 0.0f);
                    }
                    StringBuilder sb2 = new StringBuilder("Dictation: tinyasr: session ");
                    zt6.x(sb2, cq3Var.b.a, " in ", a, " (from ");
                    sb2.append(str);
                    sb2.append("), audio from ");
                    sb2.append(i6);
                    sb2.append(" ms");
                    ug4.b(sb2.toString());
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i7 = i5;
                    long j = 0;
                    while (true) {
                        try {
                            if (!cq3Var.p) {
                                boolean z3 = cq3Var.o;
                                int c = cq3Var.a.c() - i7;
                                if (c >= 2) {
                                    int min = i7 + Math.min(10240, c & (-2));
                                    byte[] b2 = cq3Var.a.b(i7, min);
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                    nativeSessionPush = DictationAsr.nativeSessionPush(nativeSessionNew, b2, 0, b2.length);
                                    j = (SystemClock.elapsedRealtime() - elapsedRealtime2) + j;
                                    try {
                                        cq3Var.q = min;
                                        cq3Var.a(nativeSessionPush);
                                        i7 = min;
                                    } catch (InterruptedException unused) {
                                        i7 = min;
                                        if (cq3Var.p) {
                                            sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                                            sb.append((i7 - i5) / 32);
                                            sb.append(" ms of audio, ");
                                            sb.append(j);
                                            sb.append(" ms busy, ");
                                            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                            sb.append(" ms in all");
                                            ug4.b(sb.toString());
                                        }
                                        DictationAsr.nativeSessionFree(nativeSessionNew);
                                        DictationAsr.s0(cq3Var.b);
                                        cq3Var.b(cq3Var.s);
                                        return;
                                    } catch (Throwable th) {
                                        th = th;
                                        i7 = min;
                                        if (cq3Var.p) {
                                            ug4.b("Dictation: tinyasr: cancelled, " + ((i7 - i5) / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms in all");
                                        }
                                        DictationAsr.nativeSessionFree(nativeSessionNew);
                                        DictationAsr.s0(cq3Var.b);
                                        throw th;
                                    }
                                } else if (z3) {
                                    nativeSessionFinish = DictationAsr.nativeSessionFinish(nativeSessionNew);
                                    cq3Var.a(nativeSessionFinish);
                                    ug4.b("Dictation: tinyasr: finished, " + ((i7 - i5) / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms in all");
                                } else {
                                    Thread.sleep(40L);
                                }
                            }
                        } catch (InterruptedException unused2) {
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    if (cq3Var.p) {
                        sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                        sb.append((i7 - i5) / 32);
                        sb.append(" ms of audio, ");
                        sb.append(j);
                        sb.append(" ms busy, ");
                        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        sb.append(" ms in all");
                        ug4.b(sb.toString());
                    }
                    DictationAsr.nativeSessionFree(nativeSessionNew);
                    DictationAsr.s0(cq3Var.b);
                    cq3Var.b(cq3Var.s);
                    return;
                }
                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                eq3 eq3Var2 = cq3Var.a;
                byte[] b3 = eq3Var2.b(i5, eq3Var2.c());
                cq3Var.q = i5 + b3.length;
                if (b3.length < 2) {
                    DictationAsr.s0(cq3Var.b);
                    while (!cq3Var.o && !cq3Var.p) {
                        try {
                            Thread.sleep(10L);
                        } catch (InterruptedException unused3) {
                        }
                    }
                    cq3Var.b(cq3Var.s);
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
                nativeFileNew = DictationAsr.nativeFileNew(o, cq3Var.b.a(cq3Var.c), DictationAsr.P() ? (byte) 4 : (byte) 2);
                if (nativeFileNew != 0 && (wp3Var2 = cq3Var.t) != null && !wp3Var2.a()) {
                    wp3 wp3Var4 = cq3Var.t;
                    DictationAsr.nativeFileSetContext(nativeFileNew, wp3Var4.a, wp3Var4.b, wp3Var4.c, 0.0f);
                }
                try {
                    if (nativeFileNew == 0) {
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.s0(cq3Var.b);
                        while (!cq3Var.o && !cq3Var.p) {
                            Thread.sleep(10L);
                        }
                    } else {
                        for (int i10 = 0; !cq3Var.p && i10 < length; i10 += i) {
                            try {
                                i = 48000;
                                DictationAsr.nativeFilePush(nativeFileNew, fArr, i10, Math.min(48000, length - i10));
                                while (!cq3Var.p && nativeFileNext2 != null) {
                                    try {
                                        i2 = i;
                                    } catch (Exception e) {
                                        e = e;
                                        i2 = i;
                                    }
                                    try {
                                        DictationAsr.t(cq3Var.e, new JSONArray(nativeFileNext2), null, 0);
                                    } catch (Exception e2) {
                                        e = e2;
                                        ug4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext2.length() + " chars): " + e.getClass().getSimpleName());
                                        cq3Var.b(null);
                                        i = i2;
                                    }
                                    cq3Var.b(null);
                                    i = i2;
                                }
                            } catch (Throwable th3) {
                                if (nativeFileNew != 0) {
                                    DictationAsr.nativeFileFree(nativeFileNew);
                                }
                                DictationAsr.s0(cq3Var.b);
                                while (!cq3Var.o && !cq3Var.p) {
                                    try {
                                        Thread.sleep(10L);
                                    } catch (InterruptedException unused4) {
                                    }
                                }
                                cq3Var.b(cq3Var.s);
                                throw th3;
                            }
                        }
                        if (!cq3Var.p) {
                            DictationAsr.nativeFileFinish(nativeFileNew);
                            while (!cq3Var.p && nativeFileNext != null) {
                                try {
                                    DictationAsr.t(cq3Var.e, new JSONArray(nativeFileNext), null, 0);
                                } catch (Exception e3) {
                                    ug4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e3.getClass().getSimpleName());
                                }
                                cq3Var.b(null);
                            }
                        }
                        ug4.b("Dictation: tinyasr: file pass in " + cq3Var.c + ", " + (length / 16) + " ms of audio in " + (SystemClock.elapsedRealtime() - elapsedRealtime3) + " ms");
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.s0(cq3Var.b);
                        while (!cq3Var.o && !cq3Var.p) {
                            Thread.sleep(10L);
                        }
                    }
                } catch (InterruptedException unused5) {
                }
                cq3Var.b(cq3Var.s);
                return;
            case 3:
                yq3 yq3Var = (yq3) this.c;
                int i11 = this.b;
                ExecutorService executorService = DictationLid.a;
                yq3Var.d(i11, 0L, null);
                return;
            case 4:
                ubf ubfVar = (ubf) this.c;
                int i12 = this.b;
                ExecutorService executorService2 = DictationLid.a;
                ubfVar.a(Integer.valueOf(i12));
                return;
            case 5:
                ((w04) this.c).D0(this.b);
                return;
            case 6:
                u54 u54Var = (u54) this.c;
                int i13 = this.b;
                if (u54Var.T1) {
                    w44 w44Var = u54Var.x1;
                    if (w44Var != null && w44Var.j()) {
                        try {
                            u54Var.y.performHapticFeedback(3);
                        } catch (Exception unused6) {
                        }
                    }
                    u54Var.U1 = true;
                    int max = Math.max(50, i13 - 100);
                    nm.i3(new l23((Object) u54Var, max, (byte) 6), max);
                    return;
                }
                return;
            case 7:
                o74 o74Var = (o74) this.c;
                o74Var.Q = this.b;
                o74Var.P = true;
                try {
                    o74Var.performHapticFeedback(3, 2);
                } catch (Exception unused7) {
                }
                ValueAnimator valueAnimator = o74Var.U;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = o74Var.V;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                o74Var.U = duration;
                duration.setInterpolator(i63.f);
                o74Var.U.addUpdateListener(new k74(o74Var, b));
                o74Var.U.addListener(new l74(o74Var, r8));
                o74Var.U.start();
                return;
            case 8:
                pa4 pa4Var = (pa4) this.c;
                int i14 = this.b;
                jc3 jc3Var = pa4Var.Q;
                al Q = jc3Var.Q();
                jc3Var.V(Q, 1034, new fc3(Q, i14, b));
                return;
            case 9:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.c;
                int i15 = this.b;
                boolean z4 = FilesMigrationService.c;
                sh4.t();
                ((NotificationManager) filesMigrationService.getSystemService("notification")).notify(ex7.X4, ml.a(filesMigrationService, dz7.n0).setContentTitle(fj6.M0(2131748031, null)).setContentText(i15 + "/" + filesMigrationService.a).setSmallIcon(R.drawable.notification).setAutoCancel(false).setProgress(filesMigrationService.a, i15, false).build());
                return;
            case 10:
                ((q44) this.c).C0(this.b, 0, null);
                return;
            case 11:
                ((o35) this.c).B0(this.b, true);
                return;
            case 12:
                int i16 = this.b;
                dn6 dn6Var = (dn6) this.c;
                c F = c.F(i16);
                ex7 f = ex7.f(i16);
                ga5 ga5Var = new ga5(f, dn6Var, F, i16);
                f.a(ga5Var, ex7.i4);
                nm.i3(ga5Var, 10000L);
                if (F.e == null && F.D < 0) {
                    F.o0();
                }
                F.m0();
                ga5Var.a();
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
                ex7.f(this.b).n((wc5) this.c, ex7.i4);
                return;
            case 15:
                tf5 tf5Var = (tf5) this.c;
                int i18 = this.b;
                og5 og5Var = tf5Var.b;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(i18);
                    og5Var.m5 = Integer.valueOf(i18);
                }
                v41 v41Var = new v41(og5Var.H, new x73());
                Resources resources = og5Var.getContext().getResources();
                if (i18 == 2) {
                    i3 = R.drawable.msg_voice_bluetooth;
                } else if (i18 == 0) {
                    i3 = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i3 = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                v41Var.M(resources.getDrawable(i3).mutate(), og5.T0(i18)).k(og5Var.b1());
                return;
            case 16:
                lj5 lj5Var = (lj5) this.c;
                int i19 = this.b;
                AnimatorSet animatorSet = new AnimatorSet();
                int childCount = lj5Var.n.getChildCount();
                for (int i20 = 0; i20 < childCount; i20++) {
                    View childAt = lj5Var.n.getChildAt(i20);
                    lj5Var.n.getClass();
                    if (RecyclerView.U(childAt) >= i19) {
                        childAt.setAlpha(0.0f);
                        int min2 = (int) ((Math.min(lj5Var.n.getMeasuredHeight(), Math.max(0, childAt.getTop())) / lj5Var.n.getMeasuredHeight()) * 100.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay(min2);
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return;
            case 17:
                az5 az5Var = (az5) this.c;
                int i21 = this.b;
                int i22 = az5.H;
                az5Var.a(R.drawable.intro_powerful_mask, 17, i21, true);
                az5Var.c();
                az5Var.b(az5Var.w, 23, true);
                az5Var.d();
                Intro.a(i21);
                return;
            case 18:
                jm8 jm8Var = (jm8) this.c;
                int i23 = this.b;
                vqb vqbVar = jm8Var.p1;
                jm8Var.o0(vqbVar, null);
                fh8.e(i23).j(vqbVar.c);
                return;
            case 19:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                int i24 = this.b;
                String str2 = LaunchActivity.I1;
                ConnectionsManager.getInstance(launchActivity.S).cancelRequest(i24, true);
                return;
            case 20:
                ((vm6) this.c).a.f[this.b].E(1.0f);
                return;
            case 21:
                ze zeVar = (ze) this.c;
                int i25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    zeVar.o(i25);
                    return;
                } catch (Exception e4) {
                    ug4.g(e4, true);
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
                ov6 ov6Var = (ov6) this.c;
                int i27 = this.b;
                MediaController mediaController2 = ov6Var.a;
                if (i27 == 1) {
                    if (mediaController2.H(mediaController2.y0) && !mediaController2.G()) {
                        mediaController2.P(mediaController2.y0, true);
                    } else if (mediaController2.I()) {
                        mediaController2.A0(2, 0, false, false);
                    }
                    hz3 hz3Var = hz3.Q1;
                    if (hz3Var != null && (vzfVar2 = hz3Var.l1) != null && vzfVar2.x) {
                        vzfVar2.a.f0();
                        vzfVar2.n();
                        vzfVar2.j0.d(true, true);
                    }
                    mediaController2.a0 = true;
                    return;
                }
                if (i27 == 0) {
                    mediaController2.a0 = false;
                    return;
                }
                if (i27 == 2) {
                    hz3 hz3Var2 = hz3.Q1;
                    if (hz3Var2 != null && (vzfVar = hz3Var2.l1) != null && vzfVar.x) {
                        vzfVar.a.f0();
                        vzfVar.n();
                        vzfVar.j0.d(true, true);
                    }
                    mediaController2.a0 = true;
                    return;
                }
                return;
            case 24:
                zz6 zz6Var = (zz6) this.c;
                int i28 = this.b;
                zz6Var.Z[i28] = false;
                zz6Var.a0[i28] = true;
                Runnable[] runnableArr = zz6Var.Y;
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
                fbd fbdVar = (fbd) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = cn7.c0(i29).b;
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.executeFast("DELETE FROM app_config").stepThis().dispose();
                        if (fbdVar != null) {
                            SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("INSERT INTO app_config VALUES(?)");
                            executeFast.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(fbdVar.getObjectSize());
                            fbdVar.serializeToStream(nativeByteBuffer);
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
                    ug4.g(e5, true);
                    return;
                }
            case 27:
                int i30 = this.b;
                wcd wcdVar = (wcd) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase2 = cn7.c0(i30).b;
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.executeFast("DELETE FROM effects").stepThis().dispose();
                        if (wcdVar != null) {
                            SQLitePreparedStatement executeFast2 = sQLiteDatabase2.executeFast("INSERT INTO effects VALUES(?)");
                            executeFast2.requery();
                            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(wcdVar.getObjectSize());
                            wcdVar.serializeToStream(nativeByteBuffer2);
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
                    ug4.g(e6, true);
                    return;
                }
            case 28:
                ?? r1 = this.b;
                nbf nbfVar = (nbf) this.c;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = cn7.c0(r1).b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteCursor = sQLiteDatabase3.queryFinalized("SELECT data FROM web_browser_settings", new Object[0]);
                            try {
                                o7d o7dVar = sQLiteCursor.next() ? (o7d) sQLiteCursor.tlObjectValue(0, new r67((byte) 27), true) : null;
                                if (o7dVar instanceof p7d) {
                                    p7d p7dVar = (p7d) o7dVar;
                                    nbfVar.a(Long.valueOf(p7dVar.hash), p7dVar);
                                } else {
                                    nbfVar.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e7) {
                                e = e7;
                                ug4.g(e, true);
                                nbfVar.a(0L, null);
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
                p7d p7dVar2 = (p7d) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase4 = cn7.c0(i31).b;
                    if (sQLiteDatabase4 != null) {
                        sQLiteDatabase4.executeFast("DELETE FROM web_browser_settings").stepThis().dispose();
                        if (p7dVar2 != null) {
                            SQLitePreparedStatement executeFast3 = sQLiteDatabase4.executeFast("INSERT INTO web_browser_settings VALUES(?)");
                            executeFast3.requery();
                            executeFast3.bindTlObject(1, p7dVar2);
                            executeFast3.step();
                            executeFast3.dispose();
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e9) {
                    ug4.g(e9, true);
                    return;
                }
        }
    }

    public /* synthetic */ l23(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
