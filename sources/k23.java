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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k23 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k23(int i, Object obj, byte b) {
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
        vp3 vp3Var;
        long nativeFileNew;
        String nativeFileNext;
        int i;
        String nativeFileNext2;
        int i2;
        vp3 vp3Var2;
        int i3;
        awf awfVar;
        awf awfVar2;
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
                ((xo3) this.c).g(this.b);
                return;
            case 2:
                bq3 bq3Var = (bq3) this.c;
                int i5 = this.b;
                int i6 = i5 / 32;
                bq3Var.i = i6;
                if (bq3Var.e.length() > 0) {
                    bq3Var.b(null);
                }
                long o = DictationAsr.o(bq3Var.b);
                if (o == 0) {
                    bq3Var.b(bq3Var.s);
                    return;
                }
                DictationAsr.n0();
                dq3 dq3Var = bq3Var.a;
                synchronized (dq3Var.a) {
                    z = dq3Var.d;
                }
                if (!z) {
                    String a = bq3Var.b.a(bq3Var.c);
                    String str = a.split(",")[0];
                    nativeSessionNew = DictationAsr.nativeSessionNew(o, a, str, DictationAsr.P() ? 4 : 2, !DictationAsr.P());
                    if (nativeSessionNew != 0 && (vp3Var = bq3Var.t) != null && !vp3Var.a()) {
                        vp3 vp3Var3 = bq3Var.t;
                        DictationAsr.nativeSessionSetContext(nativeSessionNew, vp3Var3.a, vp3Var3.b, vp3Var3.c, 0.0f);
                    }
                    StringBuilder sb2 = new StringBuilder("Dictation: tinyasr: session ");
                    ss6.x(sb2, bq3Var.b.a, " in ", a, " (from ");
                    sb2.append(str);
                    sb2.append("), audio from ");
                    sb2.append(i6);
                    sb2.append(" ms");
                    tg4.b(sb2.toString());
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i7 = i5;
                    long j = 0;
                    while (true) {
                        try {
                            if (!bq3Var.p) {
                                boolean z3 = bq3Var.o;
                                int c = bq3Var.a.c() - i7;
                                if (c >= 2) {
                                    int min = i7 + Math.min(10240, c & (-2));
                                    byte[] b2 = bq3Var.a.b(i7, min);
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                    nativeSessionPush = DictationAsr.nativeSessionPush(nativeSessionNew, b2, 0, b2.length);
                                    j = (SystemClock.elapsedRealtime() - elapsedRealtime2) + j;
                                    try {
                                        bq3Var.q = min;
                                        bq3Var.a(nativeSessionPush);
                                        i7 = min;
                                    } catch (InterruptedException unused) {
                                        i7 = min;
                                        if (bq3Var.p) {
                                            sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                                            sb.append((i7 - i5) / 32);
                                            sb.append(" ms of audio, ");
                                            sb.append(j);
                                            sb.append(" ms busy, ");
                                            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                            sb.append(" ms in all");
                                            tg4.b(sb.toString());
                                        }
                                        DictationAsr.nativeSessionFree(nativeSessionNew);
                                        DictationAsr.s0(bq3Var.b);
                                        bq3Var.b(bq3Var.s);
                                        return;
                                    } catch (Throwable th) {
                                        th = th;
                                        i7 = min;
                                        if (bq3Var.p) {
                                            tg4.b("Dictation: tinyasr: cancelled, " + ((i7 - i5) / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms in all");
                                        }
                                        DictationAsr.nativeSessionFree(nativeSessionNew);
                                        DictationAsr.s0(bq3Var.b);
                                        throw th;
                                    }
                                } else if (z3) {
                                    nativeSessionFinish = DictationAsr.nativeSessionFinish(nativeSessionNew);
                                    bq3Var.a(nativeSessionFinish);
                                    tg4.b("Dictation: tinyasr: finished, " + ((i7 - i5) / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms in all");
                                } else {
                                    Thread.sleep(40L);
                                }
                            }
                        } catch (InterruptedException unused2) {
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    if (bq3Var.p) {
                        sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                        sb.append((i7 - i5) / 32);
                        sb.append(" ms of audio, ");
                        sb.append(j);
                        sb.append(" ms busy, ");
                        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        sb.append(" ms in all");
                        tg4.b(sb.toString());
                    }
                    DictationAsr.nativeSessionFree(nativeSessionNew);
                    DictationAsr.s0(bq3Var.b);
                    bq3Var.b(bq3Var.s);
                    return;
                }
                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                dq3 dq3Var2 = bq3Var.a;
                byte[] b3 = dq3Var2.b(i5, dq3Var2.c());
                bq3Var.q = i5 + b3.length;
                if (b3.length < 2) {
                    DictationAsr.s0(bq3Var.b);
                    while (!bq3Var.o && !bq3Var.p) {
                        try {
                            Thread.sleep(10L);
                        } catch (InterruptedException unused3) {
                        }
                    }
                    bq3Var.b(bq3Var.s);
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
                nativeFileNew = DictationAsr.nativeFileNew(o, bq3Var.b.a(bq3Var.c), DictationAsr.P() ? (byte) 4 : (byte) 2);
                if (nativeFileNew != 0 && (vp3Var2 = bq3Var.t) != null && !vp3Var2.a()) {
                    vp3 vp3Var4 = bq3Var.t;
                    DictationAsr.nativeFileSetContext(nativeFileNew, vp3Var4.a, vp3Var4.b, vp3Var4.c, 0.0f);
                }
                try {
                    if (nativeFileNew == 0) {
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.s0(bq3Var.b);
                        while (!bq3Var.o && !bq3Var.p) {
                            Thread.sleep(10L);
                        }
                    } else {
                        for (int i10 = 0; !bq3Var.p && i10 < length; i10 += i) {
                            try {
                                i = 48000;
                                DictationAsr.nativeFilePush(nativeFileNew, fArr, i10, Math.min(48000, length - i10));
                                while (!bq3Var.p && nativeFileNext2 != null) {
                                    try {
                                        i2 = i;
                                    } catch (Exception e) {
                                        e = e;
                                        i2 = i;
                                    }
                                    try {
                                        DictationAsr.t(bq3Var.e, new JSONArray(nativeFileNext2), null, 0);
                                    } catch (Exception e2) {
                                        e = e2;
                                        tg4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext2.length() + " chars): " + e.getClass().getSimpleName());
                                        bq3Var.b(null);
                                        i = i2;
                                    }
                                    bq3Var.b(null);
                                    i = i2;
                                }
                            } catch (Throwable th3) {
                                if (nativeFileNew != 0) {
                                    DictationAsr.nativeFileFree(nativeFileNew);
                                }
                                DictationAsr.s0(bq3Var.b);
                                while (!bq3Var.o && !bq3Var.p) {
                                    try {
                                        Thread.sleep(10L);
                                    } catch (InterruptedException unused4) {
                                    }
                                }
                                bq3Var.b(bq3Var.s);
                                throw th3;
                            }
                        }
                        if (!bq3Var.p) {
                            DictationAsr.nativeFileFinish(nativeFileNew);
                            while (!bq3Var.p && nativeFileNext != null) {
                                try {
                                    DictationAsr.t(bq3Var.e, new JSONArray(nativeFileNext), null, 0);
                                } catch (Exception e3) {
                                    tg4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e3.getClass().getSimpleName());
                                }
                                bq3Var.b(null);
                            }
                        }
                        tg4.b("Dictation: tinyasr: file pass in " + bq3Var.c + ", " + (length / 16) + " ms of audio in " + (SystemClock.elapsedRealtime() - elapsedRealtime3) + " ms");
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.s0(bq3Var.b);
                        while (!bq3Var.o && !bq3Var.p) {
                            Thread.sleep(10L);
                        }
                    }
                } catch (InterruptedException unused5) {
                }
                bq3Var.b(bq3Var.s);
                return;
            case 3:
                xq3 xq3Var = (xq3) this.c;
                int i11 = this.b;
                ExecutorService executorService = DictationLid.a;
                xq3Var.d(i11, 0L, null);
                return;
            case 4:
                d8f d8fVar = (d8f) this.c;
                int i12 = this.b;
                ExecutorService executorService2 = DictationLid.a;
                d8fVar.a(Integer.valueOf(i12));
                return;
            case 5:
                ((v04) this.c).D0(this.b);
                return;
            case 6:
                t54 t54Var = (t54) this.c;
                int i13 = this.b;
                if (t54Var.T1) {
                    v44 v44Var = t54Var.x1;
                    if (v44Var != null && v44Var.j()) {
                        try {
                            t54Var.y.performHapticFeedback(3);
                        } catch (Exception unused6) {
                        }
                    }
                    t54Var.U1 = true;
                    int max = Math.max(50, i13 - 100);
                    nm.i3(new k23((Object) t54Var, max, (byte) 6), max);
                    return;
                }
                return;
            case 7:
                n74 n74Var = (n74) this.c;
                n74Var.Q = this.b;
                n74Var.P = true;
                try {
                    n74Var.performHapticFeedback(3, 2);
                } catch (Exception unused7) {
                }
                ValueAnimator valueAnimator = n74Var.U;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = n74Var.V;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                n74Var.U = duration;
                duration.setInterpolator(h63.f);
                n74Var.U.addUpdateListener(new j74(n74Var, b));
                n74Var.U.addListener(new k74(n74Var, r8));
                n74Var.U.start();
                return;
            case 8:
                oa4 oa4Var = (oa4) this.c;
                int i14 = this.b;
                ic3 ic3Var = oa4Var.Q;
                al Q = ic3Var.Q();
                ic3Var.V(Q, 1034, new ec3(Q, i14, b));
                return;
            case 9:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.c;
                int i15 = this.b;
                boolean z4 = FilesMigrationService.c;
                rh4.t();
                ((NotificationManager) filesMigrationService.getSystemService("notification")).notify(yv7.X4, ml.a(filesMigrationService, xx7.n0).setContentTitle(ki6.M0(2131748064, null)).setContentText(i15 + "/" + filesMigrationService.a).setSmallIcon(R.drawable.notification).setAutoCancel(false).setProgress(filesMigrationService.a, i15, false).build());
                return;
            case 10:
                ((p44) this.c).C0(this.b, 0, null);
                return;
            case 11:
                ((n35) this.c).B0(this.b, true);
                return;
            case 12:
                int i16 = this.b;
                vm6 vm6Var = (vm6) this.c;
                c F = c.F(i16);
                yv7 f = yv7.f(i16);
                fa5 fa5Var = new fa5(f, vm6Var, F, i16);
                f.a(fa5Var, yv7.i4);
                nm.i3(fa5Var, 10000L);
                if (F.e == null && F.D < 0) {
                    F.o0();
                }
                F.m0();
                fa5Var.a();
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
                yv7.f(this.b).n((uc5) this.c, yv7.i4);
                return;
            case 15:
                rf5 rf5Var = (rf5) this.c;
                int i18 = this.b;
                mg5 mg5Var = rf5Var.b;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(i18);
                    mg5Var.m5 = Integer.valueOf(i18);
                }
                u41 u41Var = new u41(mg5Var.H, new w73());
                Resources resources = mg5Var.getContext().getResources();
                if (i18 == 2) {
                    i3 = R.drawable.msg_voice_bluetooth;
                } else if (i18 == 0) {
                    i3 = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i3 = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                u41Var.M(resources.getDrawable(i3).mutate(), mg5.T0(i18)).k(mg5Var.b1());
                return;
            case 16:
                jj5 jj5Var = (jj5) this.c;
                int i19 = this.b;
                AnimatorSet animatorSet = new AnimatorSet();
                int childCount = jj5Var.n.getChildCount();
                for (int i20 = 0; i20 < childCount; i20++) {
                    View childAt = jj5Var.n.getChildAt(i20);
                    jj5Var.n.getClass();
                    if (RecyclerView.U(childAt) >= i19) {
                        childAt.setAlpha(0.0f);
                        int min2 = (int) ((Math.min(jj5Var.n.getMeasuredHeight(), Math.max(0, childAt.getTop())) / jj5Var.n.getMeasuredHeight()) * 100.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay(min2);
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return;
            case 17:
                zy5 zy5Var = (zy5) this.c;
                int i21 = this.b;
                int i22 = zy5.H;
                zy5Var.a(R.drawable.intro_powerful_mask, 17, i21, true);
                zy5Var.c();
                zy5Var.b(zy5Var.w, 23, true);
                zy5Var.d();
                Intro.a(i21);
                return;
            case 18:
                rk8 rk8Var = (rk8) this.c;
                int i23 = this.b;
                nob nobVar = rk8Var.p1;
                rk8Var.o0(nobVar, null);
                nf8.e(i23).j(nobVar.c);
                return;
            case 19:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                int i24 = this.b;
                String str2 = LaunchActivity.I1;
                ConnectionsManager.getInstance(launchActivity.S).cancelRequest(i24, true);
                return;
            case 20:
                ((bm6) this.c).a.f[this.b].E(1.0f);
                return;
            case 21:
                ze zeVar = (ze) this.c;
                int i25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    zeVar.o(i25);
                    return;
                } catch (Exception e4) {
                    tg4.g(e4, true);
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
                iu6 iu6Var = (iu6) this.c;
                int i27 = this.b;
                MediaController mediaController2 = iu6Var.a;
                if (i27 == 1) {
                    if (mediaController2.H(mediaController2.y0) && !mediaController2.G()) {
                        mediaController2.P(mediaController2.y0, true);
                    } else if (mediaController2.I()) {
                        mediaController2.A0(2, 0, false, false);
                    }
                    gz3 gz3Var = gz3.Q1;
                    if (gz3Var != null && (awfVar2 = gz3Var.l1) != null && awfVar2.x) {
                        awfVar2.a.f0();
                        awfVar2.n();
                        awfVar2.j0.d(true, true);
                    }
                    mediaController2.a0 = true;
                    return;
                }
                if (i27 == 0) {
                    mediaController2.a0 = false;
                    return;
                }
                if (i27 == 2) {
                    gz3 gz3Var2 = gz3.Q1;
                    if (gz3Var2 != null && (awfVar = gz3Var2.l1) != null && awfVar.x) {
                        awfVar.a.f0();
                        awfVar.n();
                        awfVar.j0.d(true, true);
                    }
                    mediaController2.a0 = true;
                    return;
                }
                return;
            case 24:
                sy6 sy6Var = (sy6) this.c;
                int i28 = this.b;
                sy6Var.Z[i28] = false;
                sy6Var.a0[i28] = true;
                Runnable[] runnableArr = sy6Var.Y;
                Runnable runnable = runnableArr[i28];
                if (runnable != null) {
                    runnable.run();
                    runnableArr[i28] = null;
                    return;
                }
                return;
            case 25:
                ((e97) this.c).b.b.I(this.b);
                return;
            case 26:
                int i29 = this.b;
                l8d l8dVar = (l8d) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = xl7.b0(i29).b;
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.executeFast("DELETE FROM app_config").stepThis().dispose();
                        if (l8dVar != null) {
                            SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("INSERT INTO app_config VALUES(?)");
                            executeFast.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(l8dVar.getObjectSize());
                            l8dVar.serializeToStream(nativeByteBuffer);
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
                    tg4.g(e5, true);
                    return;
                }
            case 27:
                int i30 = this.b;
                cad cadVar = (cad) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase2 = xl7.b0(i30).b;
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.executeFast("DELETE FROM effects").stepThis().dispose();
                        if (cadVar != null) {
                            SQLitePreparedStatement executeFast2 = sQLiteDatabase2.executeFast("INSERT INTO effects VALUES(?)");
                            executeFast2.requery();
                            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(cadVar.getObjectSize());
                            cadVar.serializeToStream(nativeByteBuffer2);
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
                    tg4.g(e6, true);
                    return;
                }
            case 28:
                ?? r1 = this.b;
                w7f w7fVar = (w7f) this.c;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = xl7.b0(r1).b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteCursor = sQLiteDatabase3.queryFinalized("SELECT data FROM web_browser_settings", new Object[0]);
                            try {
                                u4d u4dVar = sQLiteCursor.next() ? (u4d) sQLiteCursor.tlObjectValue(0, new j57((byte) 27), true) : null;
                                if (u4dVar instanceof v4d) {
                                    v4d v4dVar = (v4d) u4dVar;
                                    w7fVar.a(Long.valueOf(v4dVar.hash), v4dVar);
                                } else {
                                    w7fVar.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e7) {
                                e = e7;
                                tg4.g(e, true);
                                w7fVar.a(0L, null);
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
                v4d v4dVar2 = (v4d) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase4 = xl7.b0(i31).b;
                    if (sQLiteDatabase4 != null) {
                        sQLiteDatabase4.executeFast("DELETE FROM web_browser_settings").stepThis().dispose();
                        if (v4dVar2 != null) {
                            SQLitePreparedStatement executeFast3 = sQLiteDatabase4.executeFast("INSERT INTO web_browser_settings VALUES(?)");
                            executeFast3.requery();
                            executeFast3.bindTlObject(1, v4dVar2);
                            executeFast3.step();
                            executeFast3.dispose();
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e9) {
                    tg4.g(e9, true);
                    return;
                }
        }
    }

    public /* synthetic */ k23(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
