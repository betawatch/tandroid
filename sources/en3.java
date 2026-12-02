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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ en3(int i, Object obj, byte b) {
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
                ((qn3) this.c).g(this.b);
                return;
            case 1:
                qo3 qo3Var = (qo3) this.c;
                int i2 = this.b;
                int i3 = i2 / 32;
                qo3Var.i = i3;
                if (qo3Var.e.length() > 0) {
                    qo3Var.b(null);
                }
                long h = DictationAsr.h(qo3Var.b);
                if (h == 0) {
                    qo3Var.b(qo3Var.q);
                    return;
                }
                DictationAsr.V();
                so3 so3Var = qo3Var.a;
                synchronized (so3Var.a) {
                    z = so3Var.d;
                }
                if (z) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    so3 so3Var2 = qo3Var.a;
                    byte[] b3 = so3Var2.b(i2, so3Var2.c());
                    qo3Var.o = i2 + b3.length;
                    if (b3.length < 2) {
                        DictationAsr.Z(qo3Var.b);
                        while (!qo3Var.m && !qo3Var.n) {
                            try {
                                Thread.sleep(10L);
                            } catch (InterruptedException unused) {
                            }
                        }
                        qo3Var.b(qo3Var.q);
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
                    nativeFileNew = DictationAsr.nativeFileNew(h, fArr, qo3Var.b.a(qo3Var.c), DictationAsr.B() ? (byte) 4 : (byte) 2);
                    try {
                        if (nativeFileNew == j2) {
                            if (nativeFileNew != j2) {
                                DictationAsr.nativeFileFree(nativeFileNew);
                            }
                            DictationAsr.Z(qo3Var.b);
                            while (!qo3Var.m && !qo3Var.n) {
                                Thread.sleep(10L);
                            }
                        } else {
                            while (!qo3Var.n && nativeFileNext != null) {
                                try {
                                    try {
                                        DictationAsr.m(qo3Var.e, new JSONArray(nativeFileNext), null, 0);
                                    } catch (Exception e) {
                                        ve4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e.getClass().getSimpleName());
                                    }
                                    qo3Var.b(null);
                                } catch (Throwable th) {
                                    if (nativeFileNew != j2) {
                                        DictationAsr.nativeFileFree(nativeFileNew);
                                    }
                                    DictationAsr.Z(qo3Var.b);
                                    while (!qo3Var.m && !qo3Var.n) {
                                        try {
                                            Thread.sleep(10L);
                                        } catch (InterruptedException unused2) {
                                        }
                                    }
                                    qo3Var.b(qo3Var.q);
                                    throw th;
                                }
                            }
                            ve4.b("Dictation: tinyasr: file pass in " + qo3Var.c + ", " + (length / 16) + " ms of audio in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                            if (nativeFileNew != j2) {
                                DictationAsr.nativeFileFree(nativeFileNew);
                            }
                            DictationAsr.Z(qo3Var.b);
                            while (!qo3Var.m && !qo3Var.n) {
                                Thread.sleep(10L);
                            }
                        }
                    } catch (InterruptedException unused3) {
                    }
                    qo3Var.b(qo3Var.q);
                    return;
                }
                String a = qo3Var.b.a(qo3Var.c);
                String str = a.split(",")[0];
                nativeSessionNew = DictationAsr.nativeSessionNew(h, a, str, DictationAsr.B() ? 4 : 2, !DictationAsr.B());
                StringBuilder sb2 = new StringBuilder("Dictation: tinyasr: session ");
                ny6.u(sb2, qo3Var.b.a, " in ", a, " (from ");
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
                        if (!qo3Var.n) {
                            boolean z2 = qo3Var.m;
                            int c = qo3Var.a.c() - i6;
                            if (c >= 2) {
                                int min = i6 + Math.min(10240, c & (-2));
                                byte[] b4 = qo3Var.a.b(i6, min);
                                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                                nativeSessionPush = DictationAsr.nativeSessionPush(nativeSessionNew, b4, 0, b4.length);
                                j3 = (SystemClock.elapsedRealtime() - elapsedRealtime3) + j3;
                                try {
                                    qo3Var.o = min;
                                    qo3Var.a(nativeSessionPush);
                                    i6 = min;
                                } catch (InterruptedException unused4) {
                                    i6 = min;
                                    if (qo3Var.n) {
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
                                    DictationAsr.Z(qo3Var.b);
                                    qo3Var.b(qo3Var.q);
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    i6 = min;
                                    if (qo3Var.n) {
                                        ve4.b("Dictation: tinyasr: cancelled, " + ((i6 - i2) / 32) + " ms of audio, " + j3 + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime2) + " ms in all");
                                    }
                                    DictationAsr.nativeSessionFree(nativeSessionNew);
                                    DictationAsr.Z(qo3Var.b);
                                    throw th;
                                }
                            } else if (z2) {
                                nativeSessionFinish = DictationAsr.nativeSessionFinish(nativeSessionNew);
                                qo3Var.a(nativeSessionFinish);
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
                if (qo3Var.n) {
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
                DictationAsr.Z(qo3Var.b);
                qo3Var.b(qo3Var.q);
                return;
            case 2:
                qic qicVar = (qic) this.c;
                int i7 = this.b;
                ExecutorService executorService = DictationLid.a;
                qicVar.a(Integer.valueOf(i7));
                return;
            case 3:
                lp3 lp3Var = (lp3) this.c;
                int i8 = this.b;
                ExecutorService executorService2 = DictationLid.a;
                lp3Var.a(null, 0L, i8);
                return;
            case 4:
                ((cz3) this.c).C0(this.b);
                return;
            case 5:
                r44 r44Var = (r44) this.c;
                int i9 = this.b;
                if (r44Var.Q1) {
                    s34 s34Var = r44Var.u1;
                    if (s34Var != null && s34Var.l()) {
                        try {
                            r44Var.y.performHapticFeedback(3);
                        } catch (Exception unused6) {
                        }
                    }
                    r44Var.R1 = true;
                    int max = Math.max(50, i9 - 100);
                    ol.e3(new en3(r44Var, max, b), max);
                    return;
                }
                return;
            case 6:
                j64 j64Var = (j64) this.c;
                j64Var.N = this.b;
                j64Var.M = true;
                try {
                    j64Var.performHapticFeedback(3, 2);
                } catch (Exception unused7) {
                }
                ValueAnimator valueAnimator = j64Var.R;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = j64Var.S;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                j64Var.R = duration;
                duration.setInterpolator(j63.f);
                j64Var.R.addUpdateListener(new f64(j64Var, b));
                j64Var.R.addListener(new g64(j64Var, r8));
                j64Var.R.start();
                return;
            case 7:
                d94 d94Var = (d94) this.c;
                int i10 = this.b;
                dc3 dc3Var = d94Var.N;
                bk Q = dc3Var.Q();
                dc3Var.V(Q, 1034, new zb3(Q, i10, b2));
                return;
            case 8:
                jf jfVar = (jf) this.c;
                ((bd4) jfVar.c).a(jfVar.b, this.b, (ArrayList) jfVar.d);
                return;
            case 9:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.c;
                int i11 = this.b;
                boolean z3 = FilesMigrationService.c;
                wt2.q();
                ((NotificationManager) filesMigrationService.getSystemService("notification")).notify(es7.X4, nk.a(filesMigrationService, fu7.k0).setContentTitle(pf6.M0(2131748173, null)).setContentText(i11 + "/" + filesMigrationService.a).setSmallIcon(R.drawable.notification).setAutoCancel(false).setProgress(filesMigrationService.a, i11, false).build());
                return;
            case 10:
                ((m34) this.c).A0(this.b, 0, null);
                return;
            case 11:
                ((xz4) this.c).A0(this.b, true);
                return;
            case 12:
                int i12 = this.b;
                x96 x96Var = (x96) this.c;
                c D = c.D(i12);
                es7 f = es7.f(i12);
                d65 d65Var = new d65(f, x96Var, D);
                f.a(d65Var, es7.c4);
                ol.e3(d65Var, 10000L);
                if (D.e == null && D.C < 0) {
                    D.l0();
                }
                D.j0();
                d65Var.a();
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
                es7.f(this.b).n((u85) this.c, es7.c4);
                return;
            case 15:
                fc5 fc5Var = (fc5) this.c;
                int i14 = this.b;
                ed5 ed5Var = fc5Var.b;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(i14);
                    ed5Var.j5 = Integer.valueOf(i14);
                }
                b41 b41Var = new b41(ed5Var.E, new v73());
                Resources resources = ed5Var.getContext().getResources();
                if (i14 == 2) {
                    i = R.drawable.msg_voice_bluetooth;
                } else if (i14 == 0) {
                    i = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                b41Var.M(resources.getDrawable(i).mutate(), ed5.S0(i14)).k(ed5Var.a1());
                return;
            case 16:
                mg5 mg5Var = (mg5) this.c;
                int i15 = this.b;
                AnimatorSet animatorSet = new AnimatorSet();
                int childCount = mg5Var.n.getChildCount();
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt = mg5Var.n.getChildAt(i16);
                    mg5Var.n.getClass();
                    if (RecyclerView.S(childAt) >= i15) {
                        childAt.setAlpha(0.0f);
                        int min2 = (int) ((Math.min(mg5Var.n.getMeasuredHeight(), Math.max(0, childAt.getTop())) / mg5Var.n.getMeasuredHeight()) * 100.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay(min2);
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return;
            case 17:
                sv5 sv5Var = (sv5) this.c;
                int i17 = this.b;
                int i18 = sv5.E;
                sv5Var.a(R.drawable.intro_powerful_mask, 17, i17, true);
                sv5Var.c();
                sv5Var.b(sv5Var.w, 23, true);
                sv5Var.d();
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
                ((fj6) this.c).a.f[this.b].E(1.0f);
                return;
            case 21:
                MediaController mediaController = (MediaController) this.c;
                int i21 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (i21 == -1) {
                    if (mediaController.G(mediaController.v0) && !mediaController.F()) {
                        mediaController.T(mediaController.v0, true);
                    }
                    mediaController.V = (byte) 0;
                    mediaController.Y = (byte) 0;
                } else if (i21 == 1) {
                    mediaController.Y = (byte) 2;
                    if (mediaController.Z) {
                        mediaController.Z = false;
                        if (mediaController.G(mediaController.v0) && mediaController.F()) {
                            mediaController.U(mediaController.v0);
                        }
                    }
                } else if (i21 == -3) {
                    mediaController.Y = (byte) 1;
                } else if (i21 == -2) {
                    mediaController.Y = (byte) 0;
                    if (mediaController.G(mediaController.v0) && !mediaController.F()) {
                        mediaController.T(mediaController.v0, true);
                        mediaController.Z = true;
                    }
                }
                mediaController.o0();
                return;
            case 22:
                pd pdVar = (pd) this.c;
                int i22 = this.b;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                try {
                    pdVar.n(i22);
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 23:
                yr6 yr6Var = (yr6) this.c;
                int i23 = this.b;
                MediaController mediaController2 = yr6Var.a;
                if (i23 == 1) {
                    if (mediaController2.G(mediaController2.v0) && !mediaController2.F()) {
                        mediaController2.T(mediaController2.v0, true);
                    } else if (mediaController2.H()) {
                        mediaController2.E0(2, 0, false, false);
                    }
                    lx3 lx3Var = lx3.N1;
                    if (lx3Var != null && (z4dVar2 = lx3Var.i1) != null && z4dVar2.x) {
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
                    lx3 lx3Var2 = lx3.N1;
                    if (lx3Var2 != null && (z4dVar = lx3Var2.i1) != null && z4dVar.x) {
                        z4dVar.a.f0();
                        z4dVar.n();
                        z4dVar.g0.d(true, true);
                    }
                    mediaController2.X = true;
                    return;
                }
                return;
            case 24:
                hw6 hw6Var = (hw6) this.c;
                int i24 = this.b;
                hw6Var.W[i24] = false;
                hw6Var.X[i24] = true;
                Runnable[] runnableArr = hw6Var.V;
                Runnable runnable = runnableArr[i24];
                if (runnable != null) {
                    runnable.run();
                    runnableArr[i24] = null;
                    return;
                }
                return;
            case 25:
                ((y67) this.c).b.b.I(this.b);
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
                                TL_account.WebBrowserSettings webBrowserSettings = sQLiteCursor.next() ? (TL_account.WebBrowserSettings) sQLiteCursor.tlObjectValue(0, new b37((byte) 22), true) : null;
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

    public /* synthetic */ en3(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
