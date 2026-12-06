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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kn3(int i, Object obj, byte b) {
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
        v6d v6dVar;
        v6d v6dVar2;
        SQLiteCursor sQLiteCursor;
        byte b = 5;
        long j = 0;
        SQLiteCursor sQLiteCursor2 = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((wn3) this.c).g(this.b);
                return;
            case 1:
                xo3 xo3Var = (xo3) this.c;
                int i2 = this.b;
                int i3 = i2 / 32;
                xo3Var.i = i3;
                if (xo3Var.e.length() > 0) {
                    xo3Var.b(null);
                }
                long i4 = DictationAsr.i(xo3Var.b);
                if (i4 == 0) {
                    xo3Var.b(xo3Var.s);
                    return;
                }
                DictationAsr.Z();
                zo3 zo3Var = xo3Var.a;
                synchronized (zo3Var.a) {
                    z = zo3Var.d;
                }
                if (z) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    zo3 zo3Var2 = xo3Var.a;
                    byte[] b3 = zo3Var2.b(i2, zo3Var2.c());
                    xo3Var.q = i2 + b3.length;
                    if (b3.length < 2) {
                        DictationAsr.d0(xo3Var.b);
                        while (!xo3Var.o && !xo3Var.p) {
                            try {
                                Thread.sleep(10L);
                            } catch (InterruptedException unused) {
                            }
                        }
                        xo3Var.b(xo3Var.s);
                        return;
                    }
                    int length = b3.length / 2;
                    float[] fArr = new float[length];
                    int i5 = 0;
                    while (i5 < length) {
                        int i6 = i5 << 1;
                        fArr[i5] = ((short) ((b3[i6] & 255) | (b3[i6 + 1] << 8))) / 32768.0f;
                        i5++;
                        j = j;
                    }
                    long j2 = j;
                    nativeFileNew = DictationAsr.nativeFileNew(i4, fArr, xo3Var.b.a(xo3Var.c), DictationAsr.D() ? (byte) 4 : (byte) 2);
                    try {
                        if (nativeFileNew == j2) {
                            if (nativeFileNew != j2) {
                                DictationAsr.nativeFileFree(nativeFileNew);
                            }
                            DictationAsr.d0(xo3Var.b);
                            while (!xo3Var.o && !xo3Var.p) {
                                Thread.sleep(10L);
                            }
                        } else {
                            while (!xo3Var.p && nativeFileNext != null) {
                                try {
                                    try {
                                        DictationAsr.n(xo3Var.e, new JSONArray(nativeFileNext), null, 0);
                                    } catch (Exception e) {
                                        if4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e.getClass().getSimpleName());
                                    }
                                    xo3Var.b(null);
                                } catch (Throwable th) {
                                    if (nativeFileNew != j2) {
                                        DictationAsr.nativeFileFree(nativeFileNew);
                                    }
                                    DictationAsr.d0(xo3Var.b);
                                    while (!xo3Var.o && !xo3Var.p) {
                                        try {
                                            Thread.sleep(10L);
                                        } catch (InterruptedException unused2) {
                                        }
                                    }
                                    xo3Var.b(xo3Var.s);
                                    throw th;
                                }
                            }
                            if4.b("Dictation: tinyasr: file pass in " + xo3Var.c + ", " + (length / 16) + " ms of audio in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                            if (nativeFileNew != j2) {
                                DictationAsr.nativeFileFree(nativeFileNew);
                            }
                            DictationAsr.d0(xo3Var.b);
                            while (!xo3Var.o && !xo3Var.p) {
                                Thread.sleep(10L);
                            }
                        }
                    } catch (InterruptedException unused3) {
                    }
                    xo3Var.b(xo3Var.s);
                    return;
                }
                String a = xo3Var.b.a(xo3Var.c);
                String str = a.split(",")[0];
                nativeSessionNew = DictationAsr.nativeSessionNew(i4, a, str, DictationAsr.D() ? 4 : 2, !DictationAsr.D());
                StringBuilder sb2 = new StringBuilder("Dictation: tinyasr: session ");
                ez6.u(sb2, xo3Var.b.a, " in ", a, " (from ");
                sb2.append(str);
                sb2.append("), audio from ");
                sb2.append(i3);
                sb2.append(" ms");
                if4.b(sb2.toString());
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                int i7 = i2;
                long j3 = 0;
                while (true) {
                    try {
                        if (!xo3Var.p) {
                            boolean z2 = xo3Var.o;
                            int c = xo3Var.a.c() - i7;
                            if (c >= 2) {
                                int min = i7 + Math.min(10240, c & (-2));
                                byte[] b4 = xo3Var.a.b(i7, min);
                                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                                nativeSessionPush = DictationAsr.nativeSessionPush(nativeSessionNew, b4, 0, b4.length);
                                j3 = (SystemClock.elapsedRealtime() - elapsedRealtime3) + j3;
                                try {
                                    xo3Var.q = min;
                                    xo3Var.a(nativeSessionPush);
                                    i7 = min;
                                } catch (InterruptedException unused4) {
                                    i7 = min;
                                    if (xo3Var.p) {
                                        sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                                        sb.append((i7 - i2) / 32);
                                        sb.append(" ms of audio, ");
                                        sb.append(j3);
                                        sb.append(" ms busy, ");
                                        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                                        sb.append(" ms in all");
                                        if4.b(sb.toString());
                                    }
                                    DictationAsr.nativeSessionFree(nativeSessionNew);
                                    DictationAsr.d0(xo3Var.b);
                                    xo3Var.b(xo3Var.s);
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    i7 = min;
                                    if (xo3Var.p) {
                                        if4.b("Dictation: tinyasr: cancelled, " + ((i7 - i2) / 32) + " ms of audio, " + j3 + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime2) + " ms in all");
                                    }
                                    DictationAsr.nativeSessionFree(nativeSessionNew);
                                    DictationAsr.d0(xo3Var.b);
                                    throw th;
                                }
                            } else if (z2) {
                                nativeSessionFinish = DictationAsr.nativeSessionFinish(nativeSessionNew);
                                xo3Var.a(nativeSessionFinish);
                                if4.b("Dictation: tinyasr: finished, " + ((i7 - i2) / 32) + " ms of audio, " + j3 + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime2) + " ms in all");
                            } else {
                                Thread.sleep(40L);
                            }
                        }
                    } catch (InterruptedException unused5) {
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                if (xo3Var.p) {
                    sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                    sb.append((i7 - i2) / 32);
                    sb.append(" ms of audio, ");
                    sb.append(j3);
                    sb.append(" ms busy, ");
                    sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                    sb.append(" ms in all");
                    if4.b(sb.toString());
                }
                DictationAsr.nativeSessionFree(nativeSessionNew);
                DictationAsr.d0(xo3Var.b);
                xo3Var.b(xo3Var.s);
                return;
            case 2:
                mkc mkcVar = (mkc) this.c;
                int i8 = this.b;
                ExecutorService executorService = DictationLid.a;
                mkcVar.a(Integer.valueOf(i8));
                return;
            case 3:
                rp3 rp3Var = (rp3) this.c;
                int i9 = this.b;
                ExecutorService executorService2 = DictationLid.a;
                rp3Var.a(null, 0L, i9);
                return;
            case 4:
                ((iz3) this.c).C0(this.b);
                return;
            case 5:
                w44 w44Var = (w44) this.c;
                int i10 = this.b;
                if (w44Var.Q1) {
                    x34 x34Var = w44Var.u1;
                    if (x34Var != null && x34Var.l()) {
                        try {
                            w44Var.y.performHapticFeedback(3);
                        } catch (Exception unused6) {
                        }
                    }
                    w44Var.R1 = true;
                    int max = Math.max(50, i10 - 100);
                    ul.f3(new kn3(w44Var, max, b), max);
                    return;
                }
                return;
            case 6:
                n64 n64Var = (n64) this.c;
                n64Var.N = this.b;
                n64Var.M = true;
                try {
                    n64Var.performHapticFeedback(3, 2);
                } catch (Exception unused7) {
                }
                ValueAnimator valueAnimator = n64Var.R;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = n64Var.S;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                n64Var.R = duration;
                duration.setInterpolator(n63.f);
                n64Var.R.addUpdateListener(new j64(n64Var, b));
                n64Var.R.addListener(new k64(n64Var, r8));
                n64Var.R.start();
                return;
            case 7:
                h94 h94Var = (h94) this.c;
                int i11 = this.b;
                ic3 ic3Var = h94Var.N;
                ik Q = ic3Var.Q();
                ic3Var.V(Q, 1034, new ec3(Q, i11, b2));
                return;
            case 8:
                qf qfVar = (qf) this.c;
                ((pd4) qfVar.c).a(qfVar.b, this.b, (ArrayList) qfVar.d);
                return;
            case 9:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.c;
                int i12 = this.b;
                boolean z3 = FilesMigrationService.c;
                gu2.p();
                ((NotificationManager) filesMigrationService.getSystemService("notification")).notify(yt7.X4, uk.a(filesMigrationService, xv7.k0).setContentTitle(fg6.M0(2131748174, null)).setContentText(i12 + "/" + filesMigrationService.a).setSmallIcon(R.drawable.notification).setAutoCancel(false).setProgress(filesMigrationService.a, i12, false).build());
                return;
            case 10:
                ((r34) this.c).A0(this.b, 0, null);
                return;
            case 11:
                ((m05) this.c).A0(this.b, true);
                return;
            case 12:
                int i13 = this.b;
                j86 j86Var = (j86) this.c;
                c D = c.D(i13);
                yt7 f = yt7.f(i13);
                s65 s65Var = new s65(f, j86Var, D);
                f.a(s65Var, 256);
                ul.f3(s65Var, 10000L);
                if (D.e == null && D.C < 0) {
                    D.l0();
                }
                D.j0();
                s65Var.a();
                return;
            case 13:
                c cVar = (c) this.c;
                int i14 = this.b;
                HashSet hashSet = cVar.G;
                hashSet.remove(Integer.valueOf(i14));
                if (hashSet.isEmpty()) {
                    cVar.d0();
                    return;
                }
                return;
            case 14:
                yt7.f(this.b).n((j95) this.c, 256);
                return;
            case 15:
                uc5 uc5Var = (uc5) this.c;
                int i15 = this.b;
                td5 td5Var = uc5Var.b;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(i15);
                    td5Var.j5 = Integer.valueOf(i15);
                }
                h41 h41Var = new h41(td5Var.E, new a83());
                Resources resources = td5Var.getContext().getResources();
                if (i15 == 2) {
                    i = R.drawable.msg_voice_bluetooth;
                } else if (i15 == 0) {
                    i = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                h41Var.M(resources.getDrawable(i).mutate(), td5.S0(i15)).k(td5Var.a1());
                return;
            case 16:
                ah5 ah5Var = (ah5) this.c;
                int i16 = this.b;
                AnimatorSet animatorSet = new AnimatorSet();
                int childCount = ah5Var.n.getChildCount();
                for (int i17 = 0; i17 < childCount; i17++) {
                    View childAt = ah5Var.n.getChildAt(i17);
                    ah5Var.n.getClass();
                    if (RecyclerView.S(childAt) >= i16) {
                        childAt.setAlpha(0.0f);
                        int min2 = (int) ((Math.min(ah5Var.n.getMeasuredHeight(), Math.max(0, childAt.getTop())) / ah5Var.n.getMeasuredHeight()) * 100.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay(min2);
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return;
            case 17:
                gw5 gw5Var = (gw5) this.c;
                int i18 = this.b;
                int i19 = gw5.E;
                gw5Var.a(R.drawable.intro_powerful_mask, 17, i18, true);
                gw5Var.c();
                gw5Var.b(gw5Var.w, 23, true);
                gw5Var.d();
                Intro.a(i18);
                return;
            case 18:
                zi8 zi8Var = (zi8) this.c;
                int i20 = this.b;
                znb znbVar = zi8Var.k1;
                zi8Var.o0(znbVar, null);
                pd8.e(i20).j(znbVar.c);
                return;
            case 19:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                int i21 = this.b;
                String str2 = LaunchActivity.C1;
                ConnectionsManager.getInstance(launchActivity.P).cancelRequest(i21, true);
                return;
            case 20:
                ((vj6) this.c).a.f[this.b].E(1.0f);
                return;
            case 21:
                MediaController mediaController = (MediaController) this.c;
                int i22 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (i22 == -1) {
                    if (mediaController.H(mediaController.v0) && !mediaController.G()) {
                        mediaController.U(mediaController.v0, true);
                    }
                    mediaController.V = (byte) 0;
                    mediaController.Y = (byte) 0;
                } else if (i22 == 1) {
                    mediaController.Y = (byte) 2;
                    if (mediaController.Z) {
                        mediaController.Z = false;
                        if (mediaController.H(mediaController.v0) && mediaController.G()) {
                            mediaController.V(mediaController.v0);
                        }
                    }
                } else if (i22 == -3) {
                    mediaController.Y = (byte) 1;
                } else if (i22 == -2) {
                    mediaController.Y = (byte) 0;
                    if (mediaController.H(mediaController.v0) && !mediaController.G()) {
                        mediaController.U(mediaController.v0, true);
                        mediaController.Z = true;
                    }
                }
                mediaController.p0();
                return;
            case 22:
                wd wdVar = (wd) this.c;
                int i23 = this.b;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                try {
                    wdVar.q(i23);
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 23:
                ps6 ps6Var = (ps6) this.c;
                int i24 = this.b;
                MediaController mediaController2 = ps6Var.a;
                if (i24 == 1) {
                    if (mediaController2.H(mediaController2.v0) && !mediaController2.G()) {
                        mediaController2.U(mediaController2.v0, true);
                    } else if (mediaController2.I()) {
                        mediaController2.F0(2, 0, false, false);
                    }
                    rx3 rx3Var = rx3.N1;
                    if (rx3Var != null && (v6dVar2 = rx3Var.i1) != null && v6dVar2.x) {
                        v6dVar2.a.f0();
                        v6dVar2.n();
                        v6dVar2.g0.d(true, true);
                    }
                    mediaController2.X = true;
                    return;
                }
                if (i24 == 0) {
                    mediaController2.X = false;
                    return;
                }
                if (i24 == 2) {
                    rx3 rx3Var2 = rx3.N1;
                    if (rx3Var2 != null && (v6dVar = rx3Var2.i1) != null && v6dVar.x) {
                        v6dVar.a.f0();
                        v6dVar.n();
                        v6dVar.g0.d(true, true);
                    }
                    mediaController2.X = true;
                    return;
                }
                return;
            case 24:
                yw6 yw6Var = (yw6) this.c;
                int i25 = this.b;
                yw6Var.W[i25] = false;
                yw6Var.X[i25] = true;
                Runnable[] runnableArr = yw6Var.V;
                Runnable runnable = runnableArr[i25];
                if (runnable != null) {
                    runnable.run();
                    runnableArr[i25] = null;
                    return;
                }
                return;
            case 25:
                ((p77) this.c).b.b.I(this.b);
                return;
            case 26:
                int i26 = this.b;
                TLRPC.TL_help_appConfig tL_help_appConfig = (TLRPC.TL_help_appConfig) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = gk7.a0(i26).b;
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
                    if4.g(e3, true);
                    return;
                }
            case 27:
                int i27 = this.b;
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase2 = gk7.a0(i27).b;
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
                    if4.g(e4, true);
                    return;
                }
            case 28:
                ?? r1 = this.b;
                fkc fkcVar = (fkc) this.c;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = gk7.a0(r1).b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteCursor = sQLiteDatabase3.queryFinalized("SELECT data FROM web_browser_settings", new Object[0]);
                            try {
                                TL_account.WebBrowserSettings webBrowserSettings = sQLiteCursor.next() ? (TL_account.WebBrowserSettings) sQLiteCursor.tlObjectValue(0, new s37((byte) 22), true) : null;
                                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                                    fkcVar.a(Long.valueOf(tL_webBrowserSettings.hash), tL_webBrowserSettings);
                                } else {
                                    fkcVar.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e5) {
                                e = e5;
                                if4.g(e, true);
                                fkcVar.a(0L, null);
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
                int i28 = this.b;
                TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = (TL_account.TL_webBrowserSettings) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase4 = gk7.a0(i28).b;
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
                    if4.g(e7, true);
                    return;
                }
        }
    }

    public /* synthetic */ kn3(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
