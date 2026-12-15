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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f33(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:286:0x0568, code lost:
    
        r6 = org.telegram.ui.Dictation.DictationAsr.nativeFileNext(r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0071  */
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
        k9d k9dVar;
        k9d k9dVar2;
        SQLiteCursor sQLiteCursor;
        byte b = 23;
        long j = 0;
        SQLiteCursor sQLiteCursor2 = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                vy0 vy0Var = (vy0) this.c;
                int i2 = this.b;
                e S = LaunchActivity.S();
                if (S != null) {
                    vy0Var.dismiss();
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "create_bot");
                    premiumPreviewFragment.setCurrentAccount(i2);
                    S.presentFragment(premiumPreviewFragment);
                    return;
                }
                return;
            case 1:
                ((lo3) this.c).g(this.b);
                return;
            case 2:
                op3 op3Var = (op3) this.c;
                int i3 = this.b;
                int i4 = i3 / 32;
                op3Var.i = i4;
                if (op3Var.e.length() > 0) {
                    op3Var.b(null);
                }
                long i5 = DictationAsr.i(op3Var.b);
                if (i5 == 0) {
                    op3Var.b(op3Var.s);
                    return;
                }
                DictationAsr.c0();
                qp3 qp3Var = op3Var.a;
                synchronized (qp3Var.a) {
                    z = qp3Var.d;
                }
                if (z) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    qp3 qp3Var2 = op3Var.a;
                    byte[] b3 = qp3Var2.b(i3, qp3Var2.c());
                    op3Var.q = i3 + b3.length;
                    if (b3.length < 2) {
                        DictationAsr.g0(op3Var.b);
                        while (!op3Var.o && !op3Var.p) {
                            try {
                                Thread.sleep(10L);
                            } catch (InterruptedException unused) {
                            }
                        }
                        op3Var.b(op3Var.s);
                        return;
                    }
                    int length = b3.length / 2;
                    float[] fArr = new float[length];
                    int i6 = 0;
                    while (i6 < length) {
                        int i7 = i6 << 1;
                        fArr[i6] = ((short) ((b3[i7] & 255) | (b3[i7 + 1] << 8))) / 32768.0f;
                        i6++;
                        j = j;
                    }
                    long j2 = j;
                    nativeFileNew = DictationAsr.nativeFileNew(i5, fArr, op3Var.b.a(op3Var.c), DictationAsr.E() ? (byte) 4 : (byte) 2);
                    try {
                        if (nativeFileNew == j2) {
                            if (nativeFileNew != j2) {
                                DictationAsr.nativeFileFree(nativeFileNew);
                            }
                            DictationAsr.g0(op3Var.b);
                            while (!op3Var.o && !op3Var.p) {
                                Thread.sleep(10L);
                            }
                        } else {
                            while (!op3Var.p && nativeFileNext != null) {
                                try {
                                    try {
                                        DictationAsr.n(op3Var.e, new JSONArray(nativeFileNext), null, 0);
                                    } catch (Exception e) {
                                        bg4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e.getClass().getSimpleName());
                                    }
                                    op3Var.b(null);
                                } catch (Throwable th) {
                                    if (nativeFileNew != j2) {
                                        DictationAsr.nativeFileFree(nativeFileNew);
                                    }
                                    DictationAsr.g0(op3Var.b);
                                    while (!op3Var.o && !op3Var.p) {
                                        try {
                                            Thread.sleep(10L);
                                        } catch (InterruptedException unused2) {
                                        }
                                    }
                                    op3Var.b(op3Var.s);
                                    throw th;
                                }
                            }
                            bg4.b("Dictation: tinyasr: file pass in " + op3Var.c + ", " + (length / 16) + " ms of audio in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                            if (nativeFileNew != j2) {
                                DictationAsr.nativeFileFree(nativeFileNew);
                            }
                            DictationAsr.g0(op3Var.b);
                            while (!op3Var.o && !op3Var.p) {
                                Thread.sleep(10L);
                            }
                        }
                    } catch (InterruptedException unused3) {
                    }
                    op3Var.b(op3Var.s);
                    return;
                }
                String a = op3Var.b.a(op3Var.c);
                String str = a.split(",")[0];
                nativeSessionNew = DictationAsr.nativeSessionNew(i5, a, str, DictationAsr.E() ? 4 : 2, !DictationAsr.E());
                StringBuilder sb2 = new StringBuilder("Dictation: tinyasr: session ");
                d37.u(sb2, op3Var.b.a, " in ", a, " (from ");
                sb2.append(str);
                sb2.append("), audio from ");
                sb2.append(i4);
                sb2.append(" ms");
                bg4.b(sb2.toString());
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                int i8 = i3;
                long j3 = 0;
                while (true) {
                    try {
                        if (!op3Var.p) {
                            boolean z2 = op3Var.o;
                            int c = op3Var.a.c() - i8;
                            if (c >= 2) {
                                int min = i8 + Math.min(10240, c & (-2));
                                byte[] b4 = op3Var.a.b(i8, min);
                                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                                nativeSessionPush = DictationAsr.nativeSessionPush(nativeSessionNew, b4, 0, b4.length);
                                j3 = (SystemClock.elapsedRealtime() - elapsedRealtime3) + j3;
                                try {
                                    op3Var.q = min;
                                    op3Var.a(nativeSessionPush);
                                    i8 = min;
                                } catch (InterruptedException unused4) {
                                    i8 = min;
                                    if (op3Var.p) {
                                        sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                                        sb.append((i8 - i3) / 32);
                                        sb.append(" ms of audio, ");
                                        sb.append(j3);
                                        sb.append(" ms busy, ");
                                        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                                        sb.append(" ms in all");
                                        bg4.b(sb.toString());
                                    }
                                    DictationAsr.nativeSessionFree(nativeSessionNew);
                                    DictationAsr.g0(op3Var.b);
                                    op3Var.b(op3Var.s);
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    i8 = min;
                                    if (op3Var.p) {
                                        bg4.b("Dictation: tinyasr: cancelled, " + ((i8 - i3) / 32) + " ms of audio, " + j3 + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime2) + " ms in all");
                                    }
                                    DictationAsr.nativeSessionFree(nativeSessionNew);
                                    DictationAsr.g0(op3Var.b);
                                    throw th;
                                }
                            } else if (z2) {
                                nativeSessionFinish = DictationAsr.nativeSessionFinish(nativeSessionNew);
                                op3Var.a(nativeSessionFinish);
                                bg4.b("Dictation: tinyasr: finished, " + ((i8 - i3) / 32) + " ms of audio, " + j3 + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime2) + " ms in all");
                            } else {
                                Thread.sleep(40L);
                            }
                        }
                    } catch (InterruptedException unused5) {
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                if (op3Var.p) {
                    sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                    sb.append((i8 - i3) / 32);
                    sb.append(" ms of audio, ");
                    sb.append(j3);
                    sb.append(" ms busy, ");
                    sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                    sb.append(" ms in all");
                    bg4.b(sb.toString());
                }
                DictationAsr.nativeSessionFree(nativeSessionNew);
                DictationAsr.g0(op3Var.b);
                op3Var.b(op3Var.s);
                return;
            case 3:
                xmc xmcVar = (xmc) this.c;
                int i9 = this.b;
                ExecutorService executorService = DictationLid.a;
                xmcVar.a(Integer.valueOf(i9));
                return;
            case 4:
                iq3 iq3Var = (iq3) this.c;
                int i10 = this.b;
                ExecutorService executorService2 = DictationLid.a;
                iq3Var.a(null, 0L, i10);
                return;
            case 5:
                ((a04) this.c).C0(this.b);
                return;
            case 6:
                o54 o54Var = (o54) this.c;
                int i11 = this.b;
                if (o54Var.Q1) {
                    p44 p44Var = o54Var.u1;
                    if (p44Var != null && p44Var.l()) {
                        try {
                            o54Var.y.performHapticFeedback(3);
                        } catch (Exception unused6) {
                        }
                    }
                    o54Var.R1 = true;
                    int max = Math.max(50, i11 - 100);
                    bm.g3(new f33((Object) o54Var, max, (byte) 6), max);
                    return;
                }
                return;
            case 7:
                g74 g74Var = (g74) this.c;
                g74Var.N = this.b;
                g74Var.M = true;
                try {
                    g74Var.performHapticFeedback(3, 2);
                } catch (Exception unused7) {
                }
                ValueAnimator valueAnimator = g74Var.R;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = g74Var.S;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                g74Var.R = duration;
                duration.setInterpolator(f73.f);
                g74Var.R.addUpdateListener(new c74(g74Var, (byte) 5));
                g74Var.R.addListener(new d74(g74Var, r8));
                g74Var.R.start();
                return;
            case 8:
                aa4 aa4Var = (aa4) this.c;
                int i12 = this.b;
                zc3 zc3Var = aa4Var.N;
                ok Q = zc3Var.Q();
                zc3Var.V(Q, 1034, new vc3(Q, i12, b2));
                return;
            case 9:
                wf wfVar = (wf) this.c;
                ((ie4) wfVar.c).a(wfVar.b, this.b, (ArrayList) wfVar.d);
                return;
            case 10:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.c;
                int i13 = this.b;
                boolean z3 = FilesMigrationService.c;
                zu2.o();
                ((NotificationManager) filesMigrationService.getSystemService("notification")).notify(rv7.X4, al.a(filesMigrationService, px7.k0).setContentTitle(hi6.M0(2131748141, null)).setContentText(i13 + "/" + filesMigrationService.a).setSmallIcon(R.drawable.notification).setAutoCancel(false).setProgress(filesMigrationService.a, i13, false).build());
                return;
            case 11:
                ((j44) this.c).B0(this.b, 0, null);
                return;
            case 12:
                ((g25) this.c).A0(this.b, true);
                return;
            case 13:
                int i14 = this.b;
                no6 no6Var = (no6) this.c;
                c D = c.D(i14);
                rv7 f = rv7.f(i14);
                p85 p85Var = new p85(f, no6Var, D);
                f.a(p85Var, 256);
                bm.g3(p85Var, 10000L);
                if (D.e == null && D.D < 0) {
                    D.l0();
                }
                D.j0();
                p85Var.a();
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
                rv7.f(this.b).n((hb5) this.c, 256);
                return;
            case 16:
                we5 we5Var = (we5) this.c;
                int i16 = this.b;
                uf5 uf5Var = we5Var.b;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(i16);
                    uf5Var.j5 = Integer.valueOf(i16);
                }
                m41 m41Var = new m41(uf5Var.E, new r83());
                Resources resources = uf5Var.getContext().getResources();
                if (i16 == 2) {
                    i = R.drawable.msg_voice_bluetooth;
                } else if (i16 == 0) {
                    i = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                m41Var.M(resources.getDrawable(i).mutate(), uf5.S0(i16)).k(uf5Var.a1());
                return;
            case 17:
                bj5 bj5Var = (bj5) this.c;
                int i17 = this.b;
                AnimatorSet animatorSet = new AnimatorSet();
                int childCount = bj5Var.n.getChildCount();
                for (int i18 = 0; i18 < childCount; i18++) {
                    View childAt = bj5Var.n.getChildAt(i18);
                    bj5Var.n.getClass();
                    if (RecyclerView.T(childAt) >= i17) {
                        childAt.setAlpha(0.0f);
                        int min2 = (int) ((Math.min(bj5Var.n.getMeasuredHeight(), Math.max(0, childAt.getTop())) / bj5Var.n.getMeasuredHeight()) * 100.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay(min2);
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return;
            case 18:
                hy5 hy5Var = (hy5) this.c;
                int i19 = this.b;
                int i20 = hy5.E;
                hy5Var.a(R.drawable.intro_powerful_mask, 17, i19, true);
                hy5Var.c();
                hy5Var.b(hy5Var.w, 23, true);
                hy5Var.d();
                Intro.a(i19);
                return;
            case 19:
                yk8 yk8Var = (yk8) this.c;
                int i21 = this.b;
                jqb jqbVar = yk8Var.l1;
                yk8Var.o0(jqbVar, null);
                qf8.e(i21).j(jqbVar.c);
                return;
            case 20:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                int i22 = this.b;
                String str2 = LaunchActivity.D1;
                ConnectionsManager.getInstance(launchActivity.P).cancelRequest(i22, true);
                return;
            case 21:
                ((xl6) this.c).a.f[this.b].E(1.0f);
                return;
            case 22:
                de deVar = (de) this.c;
                int i23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                try {
                    deVar.o(i23);
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
            case 23:
                MediaController mediaController = (MediaController) this.c;
                int i24 = this.b;
                ConcurrentHashMap concurrentHashMap2 = MediaController.K1;
                if (i24 == -1) {
                    if (mediaController.H(mediaController.v0) && !mediaController.G()) {
                        mediaController.P(mediaController.v0, true);
                    }
                    mediaController.V = (byte) 0;
                    mediaController.Y = (byte) 0;
                } else if (i24 == 1) {
                    mediaController.Y = (byte) 2;
                    if (mediaController.Z) {
                        mediaController.Z = false;
                        if (mediaController.H(mediaController.v0) && mediaController.G()) {
                            mediaController.Q(mediaController.v0);
                        }
                    }
                } else if (i24 == -3) {
                    mediaController.Y = (byte) 1;
                } else if (i24 == -2) {
                    mediaController.Y = (byte) 0;
                    if (mediaController.H(mediaController.v0) && !mediaController.G()) {
                        mediaController.P(mediaController.v0, true);
                        mediaController.Z = true;
                    }
                }
                mediaController.l0();
                return;
            case 24:
                eu6 eu6Var = (eu6) this.c;
                int i25 = this.b;
                MediaController mediaController2 = eu6Var.a;
                if (i25 == 1) {
                    if (mediaController2.H(mediaController2.v0) && !mediaController2.G()) {
                        mediaController2.P(mediaController2.v0, true);
                    } else if (mediaController2.I()) {
                        mediaController2.A0(2, 0, false, false);
                    }
                    jy3 jy3Var = jy3.N1;
                    if (jy3Var != null && (k9dVar2 = jy3Var.i1) != null && k9dVar2.x) {
                        k9dVar2.a.f0();
                        k9dVar2.n();
                        k9dVar2.g0.d(true, true);
                    }
                    mediaController2.X = true;
                    return;
                }
                if (i25 == 0) {
                    mediaController2.X = false;
                    return;
                }
                if (i25 == 2) {
                    jy3 jy3Var2 = jy3.N1;
                    if (jy3Var2 != null && (k9dVar = jy3Var2.i1) != null && k9dVar.x) {
                        k9dVar.a.f0();
                        k9dVar.n();
                        k9dVar.g0.d(true, true);
                    }
                    mediaController2.X = true;
                    return;
                }
                return;
            case 25:
                py6 py6Var = (py6) this.c;
                int i26 = this.b;
                py6Var.W[i26] = false;
                py6Var.X[i26] = true;
                Runnable[] runnableArr = py6Var.V;
                Runnable runnable = runnableArr[i26];
                if (runnable != null) {
                    runnable.run();
                    runnableArr[i26] = null;
                    return;
                }
                return;
            case 26:
                ((f97) this.c).b.b.I(this.b);
                return;
            case 27:
                int i27 = this.b;
                TLRPC.TL_help_appConfig tL_help_appConfig = (TLRPC.TL_help_appConfig) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = zl7.a0(i27).b;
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
                    bg4.g(e3, true);
                    return;
                }
            case 28:
                int i28 = this.b;
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase2 = zl7.a0(i28).b;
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
                    bg4.g(e4, true);
                    return;
                }
            default:
                ?? r1 = this.b;
                qmc qmcVar = (qmc) this.c;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = zl7.a0(r1).b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteCursor = sQLiteDatabase3.queryFinalized("SELECT data FROM web_browser_settings", new Object[0]);
                            try {
                                TL_account.WebBrowserSettings webBrowserSettings = sQLiteCursor.next() ? (TL_account.WebBrowserSettings) sQLiteCursor.tlObjectValue(0, new i57(b), true) : null;
                                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                                    qmcVar.a(Long.valueOf(tL_webBrowserSettings.hash), tL_webBrowserSettings);
                                } else {
                                    qmcVar.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e5) {
                                e = e5;
                                bg4.g(e, true);
                                qmcVar.a(0L, null);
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

    public /* synthetic */ f33(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
