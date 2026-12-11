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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t23 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ t23(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:287:0x056b, code lost:
    
        r7 = org.telegram.ui.Dictation.DictationAsr.nativeFileNext(r3);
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
        g7d g7dVar;
        g7d g7dVar2;
        SQLiteCursor sQLiteCursor;
        SQLiteCursor sQLiteCursor2 = null;
        byte b = 1;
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
                ((yn3) this.c).g(this.b);
                return;
            case 2:
                zo3 zo3Var = (zo3) this.c;
                int i3 = this.b;
                int i4 = i3 / 32;
                zo3Var.i = i4;
                if (zo3Var.e.length() > 0) {
                    zo3Var.b(null);
                }
                long i5 = DictationAsr.i(zo3Var.b);
                if (i5 == 0) {
                    zo3Var.b(zo3Var.s);
                    return;
                }
                DictationAsr.Z();
                bp3 bp3Var = zo3Var.a;
                synchronized (bp3Var.a) {
                    z = bp3Var.d;
                }
                if (z) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    bp3 bp3Var2 = zo3Var.a;
                    byte[] b2 = bp3Var2.b(i3, bp3Var2.c());
                    zo3Var.q = i3 + b2.length;
                    if (b2.length < 2) {
                        DictationAsr.d0(zo3Var.b);
                        while (!zo3Var.o && !zo3Var.p) {
                            try {
                                Thread.sleep(10L);
                            } catch (InterruptedException unused) {
                            }
                        }
                        zo3Var.b(zo3Var.s);
                        return;
                    }
                    int length = b2.length / 2;
                    float[] fArr = new float[length];
                    int i6 = 0;
                    while (i6 < length) {
                        int i7 = i6 << 1;
                        fArr[i6] = ((short) ((b2[i7] & 255) | (b2[i7 + 1] << 8))) / 32768.0f;
                        i6++;
                        b = b;
                    }
                    nativeFileNew = DictationAsr.nativeFileNew(i5, fArr, zo3Var.b.a(zo3Var.c), DictationAsr.D() ? (byte) 4 : (byte) 2);
                    try {
                        if (nativeFileNew == 0) {
                            if (nativeFileNew != 0) {
                                DictationAsr.nativeFileFree(nativeFileNew);
                            }
                            DictationAsr.d0(zo3Var.b);
                            while (!zo3Var.o && !zo3Var.p) {
                                Thread.sleep(10L);
                            }
                        } else {
                            while (!zo3Var.p && nativeFileNext != null) {
                                try {
                                    try {
                                        DictationAsr.n(zo3Var.e, new JSONArray(nativeFileNext), null, 0);
                                    } catch (Exception e) {
                                        lf4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e.getClass().getSimpleName());
                                    }
                                    zo3Var.b(null);
                                } catch (Throwable th) {
                                    if (nativeFileNew != 0) {
                                        DictationAsr.nativeFileFree(nativeFileNew);
                                    }
                                    DictationAsr.d0(zo3Var.b);
                                    while (!zo3Var.o && !zo3Var.p) {
                                        try {
                                            Thread.sleep(10L);
                                        } catch (InterruptedException unused2) {
                                        }
                                    }
                                    zo3Var.b(zo3Var.s);
                                    throw th;
                                }
                            }
                            lf4.b("Dictation: tinyasr: file pass in " + zo3Var.c + ", " + (length / 16) + " ms of audio in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                            if (nativeFileNew != 0) {
                                DictationAsr.nativeFileFree(nativeFileNew);
                            }
                            DictationAsr.d0(zo3Var.b);
                            while (!zo3Var.o && !zo3Var.p) {
                                Thread.sleep(10L);
                            }
                        }
                    } catch (InterruptedException unused3) {
                    }
                    zo3Var.b(zo3Var.s);
                    return;
                }
                String a = zo3Var.b.a(zo3Var.c);
                String str = a.split(",")[0];
                nativeSessionNew = DictationAsr.nativeSessionNew(i5, a, str, DictationAsr.D() ? 4 : 2, !DictationAsr.D());
                StringBuilder sb2 = new StringBuilder("Dictation: tinyasr: session ");
                xz6.u(sb2, zo3Var.b.a, " in ", a, " (from ");
                sb2.append(str);
                sb2.append("), audio from ");
                sb2.append(i4);
                sb2.append(" ms");
                lf4.b(sb2.toString());
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                int i8 = i3;
                long j = 0;
                while (true) {
                    try {
                        if (!zo3Var.p) {
                            boolean z2 = zo3Var.o;
                            int c = zo3Var.a.c() - i8;
                            if (c >= 2) {
                                int min = i8 + Math.min(10240, c & (-2));
                                byte[] b3 = zo3Var.a.b(i8, min);
                                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                                nativeSessionPush = DictationAsr.nativeSessionPush(nativeSessionNew, b3, 0, b3.length);
                                j += SystemClock.elapsedRealtime() - elapsedRealtime3;
                                try {
                                    zo3Var.q = min;
                                    zo3Var.a(nativeSessionPush);
                                    i8 = min;
                                } catch (InterruptedException unused4) {
                                    i8 = min;
                                    if (zo3Var.p) {
                                        sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                                        sb.append((i8 - i3) / 32);
                                        sb.append(" ms of audio, ");
                                        sb.append(j);
                                        sb.append(" ms busy, ");
                                        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                                        sb.append(" ms in all");
                                        lf4.b(sb.toString());
                                    }
                                    DictationAsr.nativeSessionFree(nativeSessionNew);
                                    DictationAsr.d0(zo3Var.b);
                                    zo3Var.b(zo3Var.s);
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    i8 = min;
                                    if (zo3Var.p) {
                                        lf4.b("Dictation: tinyasr: cancelled, " + ((i8 - i3) / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime2) + " ms in all");
                                    }
                                    DictationAsr.nativeSessionFree(nativeSessionNew);
                                    DictationAsr.d0(zo3Var.b);
                                    throw th;
                                }
                            } else if (z2) {
                                nativeSessionFinish = DictationAsr.nativeSessionFinish(nativeSessionNew);
                                zo3Var.a(nativeSessionFinish);
                                lf4.b("Dictation: tinyasr: finished, " + ((i8 - i3) / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime2) + " ms in all");
                            } else {
                                Thread.sleep(40L);
                            }
                        }
                    } catch (InterruptedException unused5) {
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                if (zo3Var.p) {
                    sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                    sb.append((i8 - i3) / 32);
                    sb.append(" ms of audio, ");
                    sb.append(j);
                    sb.append(" ms busy, ");
                    sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                    sb.append(" ms in all");
                    lf4.b(sb.toString());
                }
                DictationAsr.nativeSessionFree(nativeSessionNew);
                DictationAsr.d0(zo3Var.b);
                zo3Var.b(zo3Var.s);
                return;
            case 3:
                xkc xkcVar = (xkc) this.c;
                int i9 = this.b;
                ExecutorService executorService = DictationLid.a;
                xkcVar.a(Integer.valueOf(i9));
                return;
            case 4:
                tp3 tp3Var = (tp3) this.c;
                int i10 = this.b;
                ExecutorService executorService2 = DictationLid.a;
                tp3Var.a(null, 0L, i10);
                return;
            case 5:
                ((kz3) this.c).C0(this.b);
                return;
            case 6:
                y44 y44Var = (y44) this.c;
                int i11 = this.b;
                if (y44Var.Q1) {
                    z34 z34Var = y44Var.u1;
                    if (z34Var != null && z34Var.l()) {
                        try {
                            y44Var.y.performHapticFeedback(3);
                        } catch (Exception unused6) {
                        }
                    }
                    y44Var.R1 = true;
                    int max = Math.max(50, i11 - 100);
                    am.g3(new t23((Object) y44Var, max, (byte) 6), max);
                    return;
                }
                return;
            case 7:
                p64 p64Var = (p64) this.c;
                p64Var.N = this.b;
                p64Var.M = true;
                try {
                    p64Var.performHapticFeedback(3, 2);
                } catch (Exception unused7) {
                }
                ValueAnimator valueAnimator = p64Var.R;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = p64Var.S;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                p64Var.R = duration;
                duration.setInterpolator(r63.f);
                p64Var.R.addUpdateListener(new l64(p64Var, (byte) 5));
                p64Var.R.addListener(new m64(p64Var, r7));
                p64Var.R.start();
                return;
            case 8:
                k94 k94Var = (k94) this.c;
                int i12 = this.b;
                lc3 lc3Var = k94Var.N;
                nk Q = lc3Var.Q();
                lc3Var.V(Q, 1034, new hc3(Q, i12, b));
                return;
            case 9:
                vf vfVar = (vf) this.c;
                ((sd4) vfVar.c).a(vfVar.b, this.b, (ArrayList) vfVar.d);
                return;
            case 10:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.c;
                int i13 = this.b;
                boolean z3 = FilesMigrationService.c;
                ku2.p();
                ((NotificationManager) filesMigrationService.getSystemService("notification")).notify(ru7.X4, zk.a(filesMigrationService, pw7.k0).setContentTitle(jh6.M0(2131748157, null)).setContentText(i13 + "/" + filesMigrationService.a).setSmallIcon(R.drawable.notification).setAutoCancel(false).setProgress(filesMigrationService.a, i13, false).build());
                return;
            case 11:
                ((t34) this.c).A0(this.b, 0, null);
                return;
            case 12:
                ((q15) this.c).A0(this.b, true);
                return;
            case 13:
                int i14 = this.b;
                jn6 jn6Var = (jn6) this.c;
                c D = c.D(i14);
                ru7 f = ru7.f(i14);
                x75 x75Var = new x75(f, jn6Var, D);
                f.a(x75Var, 256);
                am.g3(x75Var, 10000L);
                if (D.e == null && D.C < 0) {
                    D.l0();
                }
                D.j0();
                x75Var.a();
                return;
            case 14:
                c cVar = (c) this.c;
                int i15 = this.b;
                HashSet hashSet = cVar.G;
                hashSet.remove(Integer.valueOf(i15));
                if (hashSet.isEmpty()) {
                    cVar.d0();
                    return;
                }
                return;
            case 15:
                ru7.f(this.b).n((na5) this.c, 256);
                return;
            case 16:
                zd5 zd5Var = (zd5) this.c;
                int i16 = this.b;
                xe5 xe5Var = zd5Var.b;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(i16);
                    xe5Var.j5 = Integer.valueOf(i16);
                }
                m41 m41Var = new m41(xe5Var.E, new d83());
                Resources resources = xe5Var.getContext().getResources();
                if (i16 == 2) {
                    i = R.drawable.msg_voice_bluetooth;
                } else if (i16 == 0) {
                    i = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                m41Var.M(resources.getDrawable(i).mutate(), xe5.S0(i16)).k(xe5Var.a1());
                return;
            case 17:
                ei5 ei5Var = (ei5) this.c;
                int i17 = this.b;
                AnimatorSet animatorSet = new AnimatorSet();
                int childCount = ei5Var.n.getChildCount();
                for (int i18 = 0; i18 < childCount; i18++) {
                    View childAt = ei5Var.n.getChildAt(i18);
                    ei5Var.n.getClass();
                    if (RecyclerView.S(childAt) >= i17) {
                        childAt.setAlpha(0.0f);
                        int min2 = (int) ((Math.min(ei5Var.n.getMeasuredHeight(), Math.max(0, childAt.getTop())) / ei5Var.n.getMeasuredHeight()) * 100.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay(min2);
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return;
            case 18:
                jx5 jx5Var = (jx5) this.c;
                int i19 = this.b;
                int i20 = jx5.E;
                jx5Var.a(R.drawable.intro_powerful_mask, 17, i19, true);
                jx5Var.c();
                jx5Var.b(jx5Var.w, 23, true);
                jx5Var.d();
                Intro.a(i19);
                return;
            case 19:
                vj8 vj8Var = (vj8) this.c;
                int i21 = this.b;
                rob robVar = vj8Var.k1;
                vj8Var.o0(robVar, null);
                le8.e(i21).j(robVar.c);
                return;
            case 20:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                int i22 = this.b;
                String str2 = LaunchActivity.D1;
                ConnectionsManager.getInstance(launchActivity.P).cancelRequest(i22, true);
                return;
            case 21:
                ((zk6) this.c).a.f[this.b].E(1.0f);
                return;
            case 22:
                ce ceVar = (ce) this.c;
                int i23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                try {
                    ceVar.o(i23);
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 23:
                MediaController mediaController = (MediaController) this.c;
                int i24 = this.b;
                ConcurrentHashMap concurrentHashMap2 = MediaController.J1;
                if (i24 == -1) {
                    if (mediaController.I(mediaController.v0) && !mediaController.H()) {
                        mediaController.Q(mediaController.v0, true);
                    }
                    mediaController.V = (byte) 0;
                    mediaController.Y = (byte) 0;
                } else if (i24 == 1) {
                    mediaController.Y = (byte) 2;
                    if (mediaController.Z) {
                        mediaController.Z = false;
                        if (mediaController.I(mediaController.v0) && mediaController.H()) {
                            mediaController.R(mediaController.v0);
                        }
                    }
                } else if (i24 == -3) {
                    mediaController.Y = (byte) 1;
                } else if (i24 == -2) {
                    mediaController.Y = (byte) 0;
                    if (mediaController.I(mediaController.v0) && !mediaController.H()) {
                        mediaController.Q(mediaController.v0, true);
                        mediaController.Z = true;
                    }
                }
                mediaController.m0();
                return;
            case 24:
                ht6 ht6Var = (ht6) this.c;
                int i25 = this.b;
                MediaController mediaController2 = ht6Var.a;
                if (i25 == 1) {
                    if (mediaController2.I(mediaController2.v0) && !mediaController2.H()) {
                        mediaController2.Q(mediaController2.v0, true);
                    } else if (mediaController2.J()) {
                        mediaController2.B0(2, 0, false, false);
                    }
                    tx3 tx3Var = tx3.N1;
                    if (tx3Var != null && (g7dVar2 = tx3Var.i1) != null && g7dVar2.x) {
                        g7dVar2.a.f0();
                        g7dVar2.n();
                        g7dVar2.g0.d(true, true);
                    }
                    mediaController2.X = true;
                    return;
                }
                if (i25 == 0) {
                    mediaController2.X = false;
                    return;
                }
                if (i25 == 2) {
                    tx3 tx3Var2 = tx3.N1;
                    if (tx3Var2 != null && (g7dVar = tx3Var2.i1) != null && g7dVar.x) {
                        g7dVar.a.f0();
                        g7dVar.n();
                        g7dVar.g0.d(true, true);
                    }
                    mediaController2.X = true;
                    return;
                }
                return;
            case 25:
                rx6 rx6Var = (rx6) this.c;
                int i26 = this.b;
                rx6Var.W[i26] = false;
                rx6Var.X[i26] = true;
                Runnable[] runnableArr = rx6Var.V;
                Runnable runnable = runnableArr[i26];
                if (runnable != null) {
                    runnable.run();
                    runnableArr[i26] = null;
                    return;
                }
                return;
            case 26:
                ((h87) this.c).b.b.I(this.b);
                return;
            case 27:
                int i27 = this.b;
                TLRPC.TL_help_appConfig tL_help_appConfig = (TLRPC.TL_help_appConfig) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = zk7.a0(i27).b;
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
                    lf4.g(e3, true);
                    return;
                }
            case 28:
                int i28 = this.b;
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase2 = zk7.a0(i28).b;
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
                    lf4.g(e4, true);
                    return;
                }
            default:
                ?? r1 = this.b;
                qkc qkcVar = (qkc) this.c;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = zk7.a0(r1).b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteCursor = sQLiteDatabase3.queryFinalized("SELECT data FROM web_browser_settings", new Object[0]);
                            try {
                                TL_account.WebBrowserSettings webBrowserSettings = sQLiteCursor.next() ? (TL_account.WebBrowserSettings) sQLiteCursor.tlObjectValue(0, new k47((byte) 22), true) : null;
                                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                                    qkcVar.a(Long.valueOf(tL_webBrowserSettings.hash), tL_webBrowserSettings);
                                } else {
                                    qkcVar.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e5) {
                                e = e5;
                                lf4.g(e, true);
                                qkcVar.a(0L, null);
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

    public /* synthetic */ t23(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
