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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class k43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k43(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:286:0x056a, code lost:
    
        r6 = org.telegram.ui.Dictation.DictationAsr.nativeFileNext(r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0072  */
    /* JADX WARN: Type inference failed for: r1v82, types: [int] */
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
        vjd vjdVar;
        vjd vjdVar2;
        SQLiteCursor sQLiteCursor;
        byte b = 5;
        long j = 0;
        SQLiteCursor sQLiteCursor2 = null;
        switch (this.a) {
            case 0:
                jz0 jz0Var = (jz0) this.c;
                int i2 = this.b;
                e S = LaunchActivity.S();
                if (S != null) {
                    jz0Var.dismiss();
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "create_bot");
                    premiumPreviewFragment.setCurrentAccount(i2);
                    S.presentFragment(premiumPreviewFragment);
                    return;
                }
                return;
            case 1:
                ((ar3) this.c).g(this.b);
                return;
            case 2:
                cs3 cs3Var = (cs3) this.c;
                int i3 = this.b;
                int i4 = i3 / 32;
                cs3Var.i = i4;
                if (cs3Var.e.length() > 0) {
                    cs3Var.b(null);
                }
                long i5 = DictationAsr.i(cs3Var.b);
                if (i5 == 0) {
                    cs3Var.b(cs3Var.s);
                    return;
                }
                DictationAsr.d0();
                es3 es3Var = cs3Var.a;
                synchronized (es3Var.a) {
                    z = es3Var.d;
                }
                if (z) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    es3 es3Var2 = cs3Var.a;
                    byte[] b2 = es3Var2.b(i3, es3Var2.c());
                    cs3Var.q = i3 + b2.length;
                    if (b2.length < 2) {
                        DictationAsr.h0(cs3Var.b);
                        while (!cs3Var.o && !cs3Var.p) {
                            try {
                                Thread.sleep(10L);
                            } catch (InterruptedException unused) {
                            }
                        }
                        cs3Var.b(cs3Var.s);
                        return;
                    }
                    int length = b2.length / 2;
                    float[] fArr = new float[length];
                    int i6 = 0;
                    while (i6 < length) {
                        int i7 = i6 << 1;
                        fArr[i6] = ((short) ((b2[i7] & 255) | (b2[i7 + 1] << 8))) / 32768.0f;
                        i6++;
                        j = j;
                    }
                    long j2 = j;
                    nativeFileNew = DictationAsr.nativeFileNew(i5, fArr, cs3Var.b.a(cs3Var.c), DictationAsr.F() ? (byte) 4 : (byte) 2);
                    try {
                        if (nativeFileNew == j2) {
                            if (nativeFileNew != j2) {
                                DictationAsr.nativeFileFree(nativeFileNew);
                            }
                            DictationAsr.h0(cs3Var.b);
                            while (!cs3Var.o && !cs3Var.p) {
                                Thread.sleep(10L);
                            }
                        } else {
                            while (!cs3Var.p && nativeFileNext != null) {
                                try {
                                    try {
                                        DictationAsr.n(cs3Var.e, new JSONArray(nativeFileNext), null, 0);
                                    } catch (Exception e) {
                                        pj4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e.getClass().getSimpleName());
                                    }
                                    cs3Var.b(null);
                                } catch (Throwable th) {
                                    if (nativeFileNew != j2) {
                                        DictationAsr.nativeFileFree(nativeFileNew);
                                    }
                                    DictationAsr.h0(cs3Var.b);
                                    while (!cs3Var.o && !cs3Var.p) {
                                        try {
                                            Thread.sleep(10L);
                                        } catch (InterruptedException unused2) {
                                        }
                                    }
                                    cs3Var.b(cs3Var.s);
                                    throw th;
                                }
                            }
                            pj4.b("Dictation: tinyasr: file pass in " + cs3Var.c + ", " + (length / 16) + " ms of audio in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                            if (nativeFileNew != j2) {
                                DictationAsr.nativeFileFree(nativeFileNew);
                            }
                            DictationAsr.h0(cs3Var.b);
                            while (!cs3Var.o && !cs3Var.p) {
                                Thread.sleep(10L);
                            }
                        }
                    } catch (InterruptedException unused3) {
                    }
                    cs3Var.b(cs3Var.s);
                    return;
                }
                String a = cs3Var.b.a(cs3Var.c);
                String str = a.split(",")[0];
                nativeSessionNew = DictationAsr.nativeSessionNew(i5, a, str, DictationAsr.F() ? 4 : 2, !DictationAsr.F());
                StringBuilder sb2 = new StringBuilder("Dictation: tinyasr: session ");
                ny6.v(sb2, cs3Var.b.a, " in ", a, " (from ");
                sb2.append(str);
                sb2.append("), audio from ");
                sb2.append(i4);
                sb2.append(" ms");
                pj4.b(sb2.toString());
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                int i8 = i3;
                long j3 = 0;
                while (true) {
                    try {
                        if (!cs3Var.p) {
                            boolean z2 = cs3Var.o;
                            int c = cs3Var.a.c() - i8;
                            if (c >= 2) {
                                int min = i8 + Math.min(10240, c & (-2));
                                byte[] b3 = cs3Var.a.b(i8, min);
                                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                                nativeSessionPush = DictationAsr.nativeSessionPush(nativeSessionNew, b3, 0, b3.length);
                                j3 = (SystemClock.elapsedRealtime() - elapsedRealtime3) + j3;
                                try {
                                    cs3Var.q = min;
                                    cs3Var.a(nativeSessionPush);
                                    i8 = min;
                                } catch (InterruptedException unused4) {
                                    i8 = min;
                                    if (cs3Var.p) {
                                        sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                                        sb.append((i8 - i3) / 32);
                                        sb.append(" ms of audio, ");
                                        sb.append(j3);
                                        sb.append(" ms busy, ");
                                        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                                        sb.append(" ms in all");
                                        pj4.b(sb.toString());
                                    }
                                    DictationAsr.nativeSessionFree(nativeSessionNew);
                                    DictationAsr.h0(cs3Var.b);
                                    cs3Var.b(cs3Var.s);
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    i8 = min;
                                    if (cs3Var.p) {
                                        pj4.b("Dictation: tinyasr: cancelled, " + ((i8 - i3) / 32) + " ms of audio, " + j3 + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime2) + " ms in all");
                                    }
                                    DictationAsr.nativeSessionFree(nativeSessionNew);
                                    DictationAsr.h0(cs3Var.b);
                                    throw th;
                                }
                            } else if (z2) {
                                nativeSessionFinish = DictationAsr.nativeSessionFinish(nativeSessionNew);
                                cs3Var.a(nativeSessionFinish);
                                pj4.b("Dictation: tinyasr: finished, " + ((i8 - i3) / 32) + " ms of audio, " + j3 + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime2) + " ms in all");
                            } else {
                                Thread.sleep(40L);
                            }
                        }
                    } catch (InterruptedException unused5) {
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                if (cs3Var.p) {
                    sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                    sb.append((i8 - i3) / 32);
                    sb.append(" ms of audio, ");
                    sb.append(j3);
                    sb.append(" ms busy, ");
                    sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                    sb.append(" ms in all");
                    pj4.b(sb.toString());
                }
                DictationAsr.nativeSessionFree(nativeSessionNew);
                DictationAsr.h0(cs3Var.b);
                cs3Var.b(cs3Var.s);
                return;
            case 3:
                xs3 xs3Var = (xs3) this.c;
                int i9 = this.b;
                ExecutorService executorService = DictationLid.a;
                xs3Var.d(i9, 0L, null);
                return;
            case 4:
                yvc yvcVar = (yvc) this.c;
                int i10 = this.b;
                ExecutorService executorService2 = DictationLid.a;
                yvcVar.a(Integer.valueOf(i10));
                return;
            case 5:
                ((v24) this.c).C0(this.b);
                return;
            case 6:
                i84 i84Var = (i84) this.c;
                int i11 = this.b;
                if (i84Var.T1) {
                    j74 j74Var = i84Var.x1;
                    if (j74Var != null && j74Var.l()) {
                        try {
                            i84Var.y.performHapticFeedback(3);
                        } catch (Exception unused6) {
                        }
                    }
                    i84Var.U1 = true;
                    int max = Math.max(50, i11 - 100);
                    cm.g3(new k43((Object) i84Var, max, (byte) 6), max);
                    return;
                }
                return;
            case 7:
                ca4 ca4Var = (ca4) this.c;
                ca4Var.Q = this.b;
                ca4Var.P = true;
                try {
                    ca4Var.performHapticFeedback(3, 2);
                } catch (Exception unused7) {
                }
                ValueAnimator valueAnimator = ca4Var.U;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = ca4Var.V;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                ca4Var.U = duration;
                duration.setInterpolator(i83.f);
                ca4Var.U.addUpdateListener(new y94(ca4Var, b));
                ca4Var.U.addListener(new z94(ca4Var, r8));
                ca4Var.U.start();
                return;
            case 8:
                fd4 fd4Var = (fd4) this.c;
                int i12 = this.b;
                je3 je3Var = fd4Var.Q;
                pk Q = je3Var.Q();
                je3Var.V(Q, 1034, new fe3(Q, i12, b));
                return;
            case 9:
                xf xfVar = (xf) this.c;
                ((vh4) xfVar.c).a(xfVar.b, this.b, (ArrayList) xfVar.d);
                return;
            case 10:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.c;
                int i13 = this.b;
                boolean z3 = FilesMigrationService.c;
                nk4.t();
                ((NotificationManager) filesMigrationService.getSystemService("notification")).notify(v18.X4, bl.a(filesMigrationService, t38.n0).setContentTitle(on6.M0(2131748105, null)).setContentText(i13 + "/" + filesMigrationService.a).setSmallIcon(R.drawable.notification).setAutoCancel(false).setProgress(filesMigrationService.a, i13, false).build());
                return;
            case 11:
                ((d74) this.c).C0(this.b, 0, null);
                return;
            case 12:
                ((l65) this.c).A0(this.b, true);
                return;
            case 13:
                int i14 = this.b;
                ps6 ps6Var = (ps6) this.c;
                c D = c.D(i14);
                v18 f = v18.f(i14);
                gd5 gd5Var = new gd5(f, ps6Var, D);
                f.a(gd5Var, 256);
                cm.g3(gd5Var, 10000L);
                if (D.e == null && D.D < 0) {
                    D.l0();
                }
                D.j0();
                gd5Var.a();
                return;
            case 14:
                c cVar = (c) this.c;
                int i15 = this.b;
                HashSet hashSet = cVar.H;
                hashSet.remove(Integer.valueOf(i15));
                if (hashSet.isEmpty()) {
                    cVar.d0();
                    return;
                }
                return;
            case 15:
                v18.f(this.b).n((zf5) this.c, 256);
                return;
            case 16:
                sj5 sj5Var = (sj5) this.c;
                int i16 = this.b;
                rk5 rk5Var = sj5Var.b;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(i16);
                    rk5Var.m5 = Integer.valueOf(i16);
                }
                d51 d51Var = new d51(rk5Var.H, new x93());
                Resources resources = rk5Var.getContext().getResources();
                if (i16 == 2) {
                    i = R.drawable.msg_voice_bluetooth;
                } else if (i16 == 0) {
                    i = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                d51Var.M(resources.getDrawable(i).mutate(), rk5.S0(i16)).k(rk5Var.a1());
                return;
            case 17:
                xn5 xn5Var = (xn5) this.c;
                int i17 = this.b;
                AnimatorSet animatorSet = new AnimatorSet();
                int childCount = xn5Var.n.getChildCount();
                for (int i18 = 0; i18 < childCount; i18++) {
                    View childAt = xn5Var.n.getChildAt(i18);
                    xn5Var.n.getClass();
                    if (RecyclerView.U(childAt) >= i17) {
                        childAt.setAlpha(0.0f);
                        int min2 = (int) ((Math.min(xn5Var.n.getMeasuredHeight(), Math.max(0, childAt.getTop())) / xn5Var.n.getMeasuredHeight()) * 100.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay(min2);
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return;
            case 18:
                n36 n36Var = (n36) this.c;
                int i19 = this.b;
                int i20 = n36.H;
                n36Var.a(R.drawable.intro_powerful_mask, 17, i19, true);
                n36Var.c();
                n36Var.b(n36Var.w, 23, true);
                n36Var.d();
                Intro.a(i19);
                return;
            case 19:
                sr8 sr8Var = (sr8) this.c;
                int i21 = this.b;
                qyb qybVar = sr8Var.o1;
                sr8Var.o0(qybVar, null);
                jm8.e(i21).j(qybVar.c);
                return;
            case 20:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                int i22 = this.b;
                String str2 = LaunchActivity.G1;
                ConnectionsManager.getInstance(launchActivity.S).cancelRequest(i22, true);
                return;
            case 21:
                ((fr6) this.c).a.f[this.b].E(1.0f);
                return;
            case 22:
                ee eeVar = (ee) this.c;
                int i23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    eeVar.o(i23);
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 23:
                MediaController mediaController = (MediaController) this.c;
                int i24 = this.b;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                if (i24 == -1) {
                    if (mediaController.H(mediaController.y0) && !mediaController.G()) {
                        mediaController.P(mediaController.y0, true);
                    }
                    mediaController.Y = (byte) 0;
                    mediaController.b0 = (byte) 0;
                } else if (i24 == 1) {
                    mediaController.b0 = (byte) 2;
                    if (mediaController.c0) {
                        mediaController.c0 = false;
                        if (mediaController.H(mediaController.y0) && mediaController.G()) {
                            mediaController.Q(mediaController.y0);
                        }
                    }
                } else if (i24 == -3) {
                    mediaController.b0 = (byte) 1;
                } else if (i24 == -2) {
                    mediaController.b0 = (byte) 0;
                    if (mediaController.H(mediaController.y0) && !mediaController.G()) {
                        mediaController.P(mediaController.y0, true);
                        mediaController.c0 = true;
                    }
                }
                mediaController.l0();
                return;
            case 24:
                c07 c07Var = (c07) this.c;
                int i25 = this.b;
                MediaController mediaController2 = c07Var.a;
                if (i25 == 1) {
                    if (mediaController2.H(mediaController2.y0) && !mediaController2.G()) {
                        mediaController2.P(mediaController2.y0, true);
                    } else if (mediaController2.I()) {
                        mediaController2.A0(2, 0, false, false);
                    }
                    f14 f14Var = f14.Q1;
                    if (f14Var != null && (vjdVar2 = f14Var.l1) != null && vjdVar2.x) {
                        vjdVar2.a.f0();
                        vjdVar2.n();
                        vjdVar2.j0.d(true, true);
                    }
                    mediaController2.a0 = true;
                    return;
                }
                if (i25 == 0) {
                    mediaController2.a0 = false;
                    return;
                }
                if (i25 == 2) {
                    f14 f14Var2 = f14.Q1;
                    if (f14Var2 != null && (vjdVar = f14Var2.l1) != null && vjdVar.x) {
                        vjdVar.a.f0();
                        vjdVar.n();
                        vjdVar.j0.d(true, true);
                    }
                    mediaController2.a0 = true;
                    return;
                }
                return;
            case 25:
                l47 l47Var = (l47) this.c;
                int i26 = this.b;
                l47Var.Z[i26] = false;
                l47Var.a0[i26] = true;
                Runnable[] runnableArr = l47Var.Y;
                Runnable runnable = runnableArr[i26];
                if (runnable != null) {
                    runnable.run();
                    runnableArr[i26] = null;
                    return;
                }
                return;
            case 26:
                ((ye7) this.c).b.b.I(this.b);
                return;
            case 27:
                int i27 = this.b;
                TLRPC.TL_help_appConfig tL_help_appConfig = (TLRPC.TL_help_appConfig) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = sr7.a0(i27).b;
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
                    pj4.g(e3, true);
                    return;
                }
            case 28:
                int i28 = this.b;
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase2 = sr7.a0(i28).b;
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
                    pj4.g(e4, true);
                    return;
                }
            default:
                ?? r1 = this.b;
                rvc rvcVar = (rvc) this.c;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = sr7.a0(r1).b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteCursor = sQLiteDatabase3.queryFinalized("SELECT data FROM web_browser_settings", new Object[0]);
                            try {
                                TL_account.WebBrowserSettings webBrowserSettings = sQLiteCursor.next() ? (TL_account.WebBrowserSettings) sQLiteCursor.tlObjectValue(0, new bb7((byte) 27), true) : null;
                                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                                    rvcVar.a(Long.valueOf(tL_webBrowserSettings.hash), tL_webBrowserSettings);
                                } else {
                                    rvcVar.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e5) {
                                e = e5;
                                pj4.g(e, true);
                                rvcVar.a(0L, null);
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
        }
    }

    public /* synthetic */ k43(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
