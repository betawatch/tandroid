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
import java.util.ArrayList;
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
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fn3(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:300:0x059e, code lost:
    
        r6 = org.telegram.ui.Dictation.DictationAsr.nativeFileNext(r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a7  */
    /* JADX WARN: Type inference failed for: r1v79, types: [int] */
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
        long nativeFileNew;
        String nativeFileNext;
        int i;
        z4d z4dVar;
        z4d z4dVar2;
        SQLiteCursor sQLiteCursor;
        byte b = 5;
        long j = 0;
        SQLiteCursor sQLiteCursor2 = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((rn3) this.c).g(this.b);
                return;
            case 1:
                ro3 ro3Var = (ro3) this.c;
                int i2 = this.b;
                int i3 = i2 / 32;
                ro3Var.i = i3;
                if (ro3Var.e.length() > 0) {
                    ro3Var.b(null);
                }
                long h = DictationAsr.h(ro3Var.b);
                if (h == 0) {
                    ro3Var.b(ro3Var.q);
                    return;
                }
                DictationAsr.W();
                to3 to3Var = ro3Var.a;
                synchronized (to3Var.a) {
                    z = to3Var.d;
                }
                if (z) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    to3 to3Var2 = ro3Var.a;
                    byte[] b3 = to3Var2.b(i2, to3Var2.c());
                    ro3Var.o = i2 + b3.length;
                    if (b3.length < 2) {
                        DictationAsr.a0(ro3Var.b);
                        while (!ro3Var.m && !ro3Var.n) {
                            try {
                                Thread.sleep(10L);
                            } catch (InterruptedException unused) {
                            }
                        }
                        ro3Var.b(ro3Var.q);
                        return;
                    }
                    int length = b3.length / 2;
                    float[] fArr = new float[length];
                    int i4 = 0;
                    while (i4 < length) {
                        int i5 = i4 << 1;
                        fArr[i4] = ((short) ((b3[i5] & 255) | (b3[i5 + 1] << 8))) / 32768.0f;
                        i4++;
                        j = j;
                    }
                    long j2 = j;
                    nativeFileNew = DictationAsr.nativeFileNew(h, fArr, ro3Var.b.a(ro3Var.c), DictationAsr.B() ? (byte) 4 : (byte) 2);
                    try {
                        if (nativeFileNew == j2) {
                            if (nativeFileNew != j2) {
                                DictationAsr.nativeFileFree(nativeFileNew);
                            }
                            DictationAsr.a0(ro3Var.b);
                            while (!ro3Var.m && !ro3Var.n) {
                                Thread.sleep(10L);
                            }
                        } else {
                            while (!ro3Var.n && nativeFileNext != null) {
                                try {
                                    try {
                                        DictationAsr.m(ro3Var.e, new JSONArray(nativeFileNext), null, 0);
                                    } catch (Exception e) {
                                        ve4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e.getClass().getSimpleName());
                                    }
                                    ro3Var.b(null);
                                } catch (Throwable th) {
                                    if (nativeFileNew != j2) {
                                        DictationAsr.nativeFileFree(nativeFileNew);
                                    }
                                    DictationAsr.a0(ro3Var.b);
                                    while (!ro3Var.m && !ro3Var.n) {
                                        try {
                                            Thread.sleep(10L);
                                        } catch (InterruptedException unused2) {
                                        }
                                    }
                                    ro3Var.b(ro3Var.q);
                                    throw th;
                                }
                            }
                            ve4.b("Dictation: tinyasr: file pass in " + ro3Var.c + ", " + (length / 16) + " ms of audio in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                            if (nativeFileNew != j2) {
                                DictationAsr.nativeFileFree(nativeFileNew);
                            }
                            DictationAsr.a0(ro3Var.b);
                            while (!ro3Var.m && !ro3Var.n) {
                                Thread.sleep(10L);
                            }
                        }
                    } catch (InterruptedException unused3) {
                    }
                    ro3Var.b(ro3Var.q);
                    return;
                }
                String a = ro3Var.b.a(ro3Var.c);
                String str = a.split(",")[0];
                nativeSessionNew = DictationAsr.nativeSessionNew(h, a, str, DictationAsr.B() ? 4 : 2, !DictationAsr.B());
                StringBuilder sb2 = new StringBuilder("Dictation: tinyasr: session ");
                x07.u(sb2, ro3Var.b.a, " in ", a, " (from ");
                sb2.append(str);
                sb2.append("), audio from ");
                sb2.append(i3);
                sb2.append(" ms");
                ve4.b(sb2.toString());
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                int i6 = i2;
                long j3 = 0;
                while (true) {
                    try {
                        if (!ro3Var.n) {
                            boolean z2 = ro3Var.m;
                            int c = ro3Var.a.c() - i6;
                            if (c >= 2) {
                                int min = i6 + Math.min(10240, c & (-2));
                                byte[] b4 = ro3Var.a.b(i6, min);
                                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                                nativeSessionPush = DictationAsr.nativeSessionPush(nativeSessionNew, b4, 0, b4.length);
                                j3 = (SystemClock.elapsedRealtime() - elapsedRealtime3) + j3;
                                try {
                                    ro3Var.o = min;
                                    ro3Var.a(nativeSessionPush);
                                    i6 = min;
                                } catch (InterruptedException unused4) {
                                    i6 = min;
                                    if (ro3Var.n) {
                                        sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                                        sb.append((i6 - i2) / 32);
                                        sb.append(" ms of audio, ");
                                        sb.append(j3);
                                        sb.append(" ms busy, ");
                                        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                                        sb.append(" ms in all");
                                        ve4.b(sb.toString());
                                    }
                                    DictationAsr.nativeSessionFree(nativeSessionNew);
                                    DictationAsr.a0(ro3Var.b);
                                    ro3Var.b(ro3Var.q);
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    i6 = min;
                                    if (ro3Var.n) {
                                        ve4.b("Dictation: tinyasr: cancelled, " + ((i6 - i2) / 32) + " ms of audio, " + j3 + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime2) + " ms in all");
                                    }
                                    DictationAsr.nativeSessionFree(nativeSessionNew);
                                    DictationAsr.a0(ro3Var.b);
                                    throw th;
                                }
                            } else if (z2) {
                                nativeSessionFinish = DictationAsr.nativeSessionFinish(nativeSessionNew);
                                ro3Var.a(nativeSessionFinish);
                                ve4.b("Dictation: tinyasr: finished, " + ((i6 - i2) / 32) + " ms of audio, " + j3 + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime2) + " ms in all");
                            } else {
                                Thread.sleep(40L);
                            }
                        }
                    } catch (InterruptedException unused5) {
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                if (ro3Var.n) {
                    sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                    sb.append((i6 - i2) / 32);
                    sb.append(" ms of audio, ");
                    sb.append(j3);
                    sb.append(" ms busy, ");
                    sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                    sb.append(" ms in all");
                    ve4.b(sb.toString());
                }
                DictationAsr.nativeSessionFree(nativeSessionNew);
                DictationAsr.a0(ro3Var.b);
                ro3Var.b(ro3Var.q);
                return;
            case 2:
                qic qicVar = (qic) this.c;
                int i7 = this.b;
                ExecutorService executorService = DictationLid.a;
                qicVar.a(Integer.valueOf(i7));
                return;
            case 3:
                mp3 mp3Var = (mp3) this.c;
                int i8 = this.b;
                ExecutorService executorService2 = DictationLid.a;
                mp3Var.a(null, 0L, i8);
                return;
            case 4:
                ((dz3) this.c).C0(this.b);
                return;
            case 5:
                s44 s44Var = (s44) this.c;
                int i9 = this.b;
                if (s44Var.Q1) {
                    t34 t34Var = s44Var.u1;
                    if (t34Var != null && t34Var.l()) {
                        try {
                            s44Var.y.performHapticFeedback(3);
                        } catch (Exception unused6) {
                        }
                    }
                    s44Var.R1 = true;
                    int max = Math.max(50, i9 - 100);
                    pl.f3(new fn3(s44Var, max, b), max);
                    return;
                }
                return;
            case 6:
                k64 k64Var = (k64) this.c;
                k64Var.N = this.b;
                k64Var.M = true;
                try {
                    k64Var.performHapticFeedback(3, 2);
                } catch (Exception unused7) {
                }
                ValueAnimator valueAnimator = k64Var.R;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = k64Var.S;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                k64Var.R = duration;
                duration.setInterpolator(k63.f);
                k64Var.R.addUpdateListener(new g64(k64Var, b));
                k64Var.R.addListener(new h64(k64Var, r8));
                k64Var.R.start();
                return;
            case 7:
                e94 e94Var = (e94) this.c;
                int i10 = this.b;
                ec3 ec3Var = e94Var.N;
                ck Q = ec3Var.Q();
                ec3Var.V(Q, 1034, new ac3(Q, i10, b2));
                return;
            case 8:
                kf kfVar = (kf) this.c;
                ((bd4) kfVar.c).a(kfVar.b, this.b, (ArrayList) kfVar.d);
                return;
            case 9:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.c;
                int i11 = this.b;
                boolean z3 = FilesMigrationService.c;
                zt2.p();
                ((NotificationManager) filesMigrationService.getSystemService("notification")).notify(es7.X4, ok.a(filesMigrationService, fu7.k0).setContentTitle(qf6.M0(2131748173, null)).setContentText(i11 + "/" + filesMigrationService.a).setSmallIcon(R.drawable.notification).setAutoCancel(false).setProgress(filesMigrationService.a, i11, false).build());
                return;
            case 10:
                ((n34) this.c).A0(this.b, 0, null);
                return;
            case 11:
                ((yz4) this.c).A0(this.b, true);
                return;
            case 12:
                int i12 = this.b;
                y96 y96Var = (y96) this.c;
                c D = c.D(i12);
                es7 f = es7.f(i12);
                e65 e65Var = new e65(f, y96Var, D);
                f.a(e65Var, es7.c4);
                pl.f3(e65Var, 10000L);
                if (D.e == null && D.C < 0) {
                    D.l0();
                }
                D.j0();
                e65Var.a();
                return;
            case 13:
                c cVar = (c) this.c;
                int i13 = this.b;
                HashSet hashSet = cVar.G;
                hashSet.remove(Integer.valueOf(i13));
                if (hashSet.isEmpty()) {
                    cVar.d0();
                    return;
                }
                return;
            case 14:
                es7.f(this.b).n((v85) this.c, es7.c4);
                return;
            case 15:
                gc5 gc5Var = (gc5) this.c;
                int i14 = this.b;
                fd5 fd5Var = gc5Var.b;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(i14);
                    fd5Var.j5 = Integer.valueOf(i14);
                }
                c41 c41Var = new c41(fd5Var.E, new w73());
                Resources resources = fd5Var.getContext().getResources();
                if (i14 == 2) {
                    i = R.drawable.msg_voice_bluetooth;
                } else if (i14 == 0) {
                    i = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                c41Var.M(resources.getDrawable(i).mutate(), fd5.S0(i14)).k(fd5Var.a1());
                return;
            case 16:
                ng5 ng5Var = (ng5) this.c;
                int i15 = this.b;
                AnimatorSet animatorSet = new AnimatorSet();
                int childCount = ng5Var.n.getChildCount();
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt = ng5Var.n.getChildAt(i16);
                    ng5Var.n.getClass();
                    if (RecyclerView.S(childAt) >= i15) {
                        childAt.setAlpha(0.0f);
                        int min2 = (int) ((Math.min(ng5Var.n.getMeasuredHeight(), Math.max(0, childAt.getTop())) / ng5Var.n.getMeasuredHeight()) * 100.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay(min2);
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return;
            case 17:
                tv5 tv5Var = (tv5) this.c;
                int i17 = this.b;
                int i18 = tv5.E;
                tv5Var.a(R.drawable.intro_powerful_mask, 17, i17, true);
                tv5Var.c();
                tv5Var.b(tv5Var.w, 23, true);
                tv5Var.d();
                Intro.a(i17);
                return;
            case 18:
                kh8 kh8Var = (kh8) this.c;
                int i19 = this.b;
                emb embVar = kh8Var.E1;
                kh8Var.w0(embVar, null);
                ac8.e(i19).j(embVar.c);
                return;
            case 19:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                int i20 = this.b;
                String str2 = LaunchActivity.C1;
                ConnectionsManager.getInstance(launchActivity.P).cancelRequest(i20, true);
                return;
            case 20:
                ((gj6) this.c).a.f[this.b].E(1.0f);
                return;
            case 21:
                MediaController mediaController = (MediaController) this.c;
                int i21 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (i21 == -1) {
                    if (mediaController.H(mediaController.v0) && !mediaController.G()) {
                        mediaController.U(mediaController.v0, true);
                    }
                    mediaController.V = (byte) 0;
                    mediaController.Y = (byte) 0;
                } else if (i21 == 1) {
                    mediaController.Y = (byte) 2;
                    if (mediaController.Z) {
                        mediaController.Z = false;
                        if (mediaController.H(mediaController.v0) && mediaController.G()) {
                            mediaController.V(mediaController.v0);
                        }
                    }
                } else if (i21 == -3) {
                    mediaController.Y = (byte) 1;
                } else if (i21 == -2) {
                    mediaController.Y = (byte) 0;
                    if (mediaController.H(mediaController.v0) && !mediaController.G()) {
                        mediaController.U(mediaController.v0, true);
                        mediaController.Z = true;
                    }
                }
                mediaController.p0();
                return;
            case 22:
                qd qdVar = (qd) this.c;
                int i22 = this.b;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                try {
                    qdVar.n(i22);
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 23:
                zr6 zr6Var = (zr6) this.c;
                int i23 = this.b;
                MediaController mediaController2 = zr6Var.a;
                if (i23 == 1) {
                    if (mediaController2.H(mediaController2.v0) && !mediaController2.G()) {
                        mediaController2.U(mediaController2.v0, true);
                    } else if (mediaController2.I()) {
                        mediaController2.F0(2, 0, false, false);
                    }
                    mx3 mx3Var = mx3.N1;
                    if (mx3Var != null && (z4dVar2 = mx3Var.i1) != null && z4dVar2.x) {
                        z4dVar2.a.f0();
                        z4dVar2.n();
                        z4dVar2.g0.d(true, true);
                    }
                    mediaController2.X = true;
                    return;
                }
                if (i23 == 0) {
                    mediaController2.X = false;
                    return;
                }
                if (i23 == 2) {
                    mx3 mx3Var2 = mx3.N1;
                    if (mx3Var2 != null && (z4dVar = mx3Var2.i1) != null && z4dVar.x) {
                        z4dVar.a.f0();
                        z4dVar.n();
                        z4dVar.g0.d(true, true);
                    }
                    mediaController2.X = true;
                    return;
                }
                return;
            case 24:
                iw6 iw6Var = (iw6) this.c;
                int i24 = this.b;
                iw6Var.W[i24] = false;
                iw6Var.X[i24] = true;
                Runnable[] runnableArr = iw6Var.V;
                Runnable runnable = runnableArr[i24];
                if (runnable != null) {
                    runnable.run();
                    runnableArr[i24] = null;
                    return;
                }
                return;
            case 25:
                ((z67) this.c).b.b.I(this.b);
                return;
            case 26:
                int i25 = this.b;
                TLRPC.TL_help_appConfig tL_help_appConfig = (TLRPC.TL_help_appConfig) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = pj7.a0(i25).b;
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
                } catch (Exception e3) {
                    ve4.g(e3, true);
                    return;
                }
            case 27:
                int i26 = this.b;
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase2 = pj7.a0(i26).b;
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
                } catch (Exception e4) {
                    ve4.g(e4, true);
                    return;
                }
            case 28:
                ?? r1 = this.b;
                jic jicVar = (jic) this.c;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = pj7.a0(r1).b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteCursor = sQLiteDatabase3.queryFinalized("SELECT data FROM web_browser_settings", new Object[0]);
                            try {
                                TL_account.WebBrowserSettings webBrowserSettings = sQLiteCursor.next() ? (TL_account.WebBrowserSettings) sQLiteCursor.tlObjectValue(0, new c37((byte) 22), true) : null;
                                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                                    jicVar.a(Long.valueOf(tL_webBrowserSettings.hash), tL_webBrowserSettings);
                                } else {
                                    jicVar.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e5) {
                                e = e5;
                                ve4.g(e, true);
                                jicVar.a(0L, null);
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
                } catch (Exception e6) {
                    e = e6;
                    sQLiteCursor = null;
                } catch (Throwable th5) {
                    th = th5;
                    if (sQLiteCursor2 != null) {
                    }
                    throw th;
                }
            default:
                int i27 = this.b;
                TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = (TL_account.TL_webBrowserSettings) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase4 = pj7.a0(i27).b;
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
                } catch (Exception e7) {
                    ve4.g(e7, true);
                    return;
                }
        }
    }

    public /* synthetic */ fn3(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
