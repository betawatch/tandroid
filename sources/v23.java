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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v23 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v23(int i, Object obj, byte b) {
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
        p7d p7dVar;
        p7d p7dVar2;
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
                ((zn3) this.c).g(this.b);
                return;
            case 2:
                ap3 ap3Var = (ap3) this.c;
                int i3 = this.b;
                int i4 = i3 / 32;
                ap3Var.i = i4;
                if (ap3Var.e.length() > 0) {
                    ap3Var.b(null);
                }
                long i5 = DictationAsr.i(ap3Var.b);
                if (i5 == 0) {
                    ap3Var.b(ap3Var.s);
                    return;
                }
                DictationAsr.Z();
                cp3 cp3Var = ap3Var.a;
                synchronized (cp3Var.a) {
                    z = cp3Var.d;
                }
                if (z) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    cp3 cp3Var2 = ap3Var.a;
                    byte[] b2 = cp3Var2.b(i3, cp3Var2.c());
                    ap3Var.q = i3 + b2.length;
                    if (b2.length < 2) {
                        DictationAsr.d0(ap3Var.b);
                        while (!ap3Var.o && !ap3Var.p) {
                            try {
                                Thread.sleep(10L);
                            } catch (InterruptedException unused) {
                            }
                        }
                        ap3Var.b(ap3Var.s);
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
                    nativeFileNew = DictationAsr.nativeFileNew(i5, fArr, ap3Var.b.a(ap3Var.c), DictationAsr.D() ? (byte) 4 : (byte) 2);
                    try {
                        if (nativeFileNew == 0) {
                            if (nativeFileNew != 0) {
                                DictationAsr.nativeFileFree(nativeFileNew);
                            }
                            DictationAsr.d0(ap3Var.b);
                            while (!ap3Var.o && !ap3Var.p) {
                                Thread.sleep(10L);
                            }
                        } else {
                            while (!ap3Var.p && nativeFileNext != null) {
                                try {
                                    try {
                                        DictationAsr.n(ap3Var.e, new JSONArray(nativeFileNext), null, 0);
                                    } catch (Exception e) {
                                        mf4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e.getClass().getSimpleName());
                                    }
                                    ap3Var.b(null);
                                } catch (Throwable th) {
                                    if (nativeFileNew != 0) {
                                        DictationAsr.nativeFileFree(nativeFileNew);
                                    }
                                    DictationAsr.d0(ap3Var.b);
                                    while (!ap3Var.o && !ap3Var.p) {
                                        try {
                                            Thread.sleep(10L);
                                        } catch (InterruptedException unused2) {
                                        }
                                    }
                                    ap3Var.b(ap3Var.s);
                                    throw th;
                                }
                            }
                            mf4.b("Dictation: tinyasr: file pass in " + ap3Var.c + ", " + (length / 16) + " ms of audio in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                            if (nativeFileNew != 0) {
                                DictationAsr.nativeFileFree(nativeFileNew);
                            }
                            DictationAsr.d0(ap3Var.b);
                            while (!ap3Var.o && !ap3Var.p) {
                                Thread.sleep(10L);
                            }
                        }
                    } catch (InterruptedException unused3) {
                    }
                    ap3Var.b(ap3Var.s);
                    return;
                }
                String a = ap3Var.b.a(ap3Var.c);
                String str = a.split(",")[0];
                nativeSessionNew = DictationAsr.nativeSessionNew(i5, a, str, DictationAsr.D() ? 4 : 2, !DictationAsr.D());
                StringBuilder sb2 = new StringBuilder("Dictation: tinyasr: session ");
                j07.u(sb2, ap3Var.b.a, " in ", a, " (from ");
                sb2.append(str);
                sb2.append("), audio from ");
                sb2.append(i4);
                sb2.append(" ms");
                mf4.b(sb2.toString());
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                int i8 = i3;
                long j = 0;
                while (true) {
                    try {
                        if (!ap3Var.p) {
                            boolean z2 = ap3Var.o;
                            int c = ap3Var.a.c() - i8;
                            if (c >= 2) {
                                int min = i8 + Math.min(10240, c & (-2));
                                byte[] b3 = ap3Var.a.b(i8, min);
                                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                                nativeSessionPush = DictationAsr.nativeSessionPush(nativeSessionNew, b3, 0, b3.length);
                                j += SystemClock.elapsedRealtime() - elapsedRealtime3;
                                try {
                                    ap3Var.q = min;
                                    ap3Var.a(nativeSessionPush);
                                    i8 = min;
                                } catch (InterruptedException unused4) {
                                    i8 = min;
                                    if (ap3Var.p) {
                                        sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                                        sb.append((i8 - i3) / 32);
                                        sb.append(" ms of audio, ");
                                        sb.append(j);
                                        sb.append(" ms busy, ");
                                        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                                        sb.append(" ms in all");
                                        mf4.b(sb.toString());
                                    }
                                    DictationAsr.nativeSessionFree(nativeSessionNew);
                                    DictationAsr.d0(ap3Var.b);
                                    ap3Var.b(ap3Var.s);
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    i8 = min;
                                    if (ap3Var.p) {
                                        mf4.b("Dictation: tinyasr: cancelled, " + ((i8 - i3) / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime2) + " ms in all");
                                    }
                                    DictationAsr.nativeSessionFree(nativeSessionNew);
                                    DictationAsr.d0(ap3Var.b);
                                    throw th;
                                }
                            } else if (z2) {
                                nativeSessionFinish = DictationAsr.nativeSessionFinish(nativeSessionNew);
                                ap3Var.a(nativeSessionFinish);
                                mf4.b("Dictation: tinyasr: finished, " + ((i8 - i3) / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime2) + " ms in all");
                            } else {
                                Thread.sleep(40L);
                            }
                        }
                    } catch (InterruptedException unused5) {
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                if (ap3Var.p) {
                    sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                    sb.append((i8 - i3) / 32);
                    sb.append(" ms of audio, ");
                    sb.append(j);
                    sb.append(" ms busy, ");
                    sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                    sb.append(" ms in all");
                    mf4.b(sb.toString());
                }
                DictationAsr.nativeSessionFree(nativeSessionNew);
                DictationAsr.d0(ap3Var.b);
                ap3Var.b(ap3Var.s);
                return;
            case 3:
                glc glcVar = (glc) this.c;
                int i9 = this.b;
                ExecutorService executorService = DictationLid.a;
                glcVar.a(Integer.valueOf(i9));
                return;
            case 4:
                up3 up3Var = (up3) this.c;
                int i10 = this.b;
                ExecutorService executorService2 = DictationLid.a;
                up3Var.a(null, 0L, i10);
                return;
            case 5:
                ((mz3) this.c).C0(this.b);
                return;
            case 6:
                a54 a54Var = (a54) this.c;
                int i11 = this.b;
                if (a54Var.Q1) {
                    b44 b44Var = a54Var.u1;
                    if (b44Var != null && b44Var.l()) {
                        try {
                            a54Var.y.performHapticFeedback(3);
                        } catch (Exception unused6) {
                        }
                    }
                    a54Var.R1 = true;
                    int max = Math.max(50, i11 - 100);
                    bm.g3(new v23((Object) a54Var, max, (byte) 6), max);
                    return;
                }
                return;
            case 7:
                r64 r64Var = (r64) this.c;
                r64Var.N = this.b;
                r64Var.M = true;
                try {
                    r64Var.performHapticFeedback(3, 2);
                } catch (Exception unused7) {
                }
                ValueAnimator valueAnimator = r64Var.R;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = r64Var.S;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                r64Var.R = duration;
                duration.setInterpolator(t63.f);
                r64Var.R.addUpdateListener(new n64(r64Var, (byte) 5));
                r64Var.R.addListener(new o64(r64Var, r7));
                r64Var.R.start();
                return;
            case 8:
                l94 l94Var = (l94) this.c;
                int i12 = this.b;
                nc3 nc3Var = l94Var.N;
                ok Q = nc3Var.Q();
                nc3Var.V(Q, 1034, new jc3(Q, i12, b));
                return;
            case 9:
                wf wfVar = (wf) this.c;
                ((td4) wfVar.c).a(wfVar.b, this.b, (ArrayList) wfVar.d);
                return;
            case 10:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.c;
                int i13 = this.b;
                boolean z3 = FilesMigrationService.c;
                lu2.p();
                ((NotificationManager) filesMigrationService.getSystemService("notification")).notify(dv7.X4, al.a(filesMigrationService, cx7.k0).setContentTitle(kh6.M0(2131748165, null)).setContentText(i13 + "/" + filesMigrationService.a).setSmallIcon(R.drawable.notification).setAutoCancel(false).setProgress(filesMigrationService.a, i13, false).build());
                return;
            case 11:
                ((v34) this.c).A0(this.b, 0, null);
                return;
            case 12:
                ((q15) this.c).A0(this.b, true);
                return;
            case 13:
                int i14 = this.b;
                qn6 qn6Var = (qn6) this.c;
                c D = c.D(i14);
                dv7 f = dv7.f(i14);
                y75 y75Var = new y75(f, qn6Var, D);
                f.a(y75Var, 256);
                bm.g3(y75Var, 10000L);
                if (D.e == null && D.C < 0) {
                    D.l0();
                }
                D.j0();
                y75Var.a();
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
                dv7.f(this.b).n((oa5) this.c, 256);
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
                m41 m41Var = new m41(xe5Var.E, new f83());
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
                lx5 lx5Var = (lx5) this.c;
                int i19 = this.b;
                int i20 = lx5.E;
                lx5Var.a(R.drawable.intro_powerful_mask, 17, i19, true);
                lx5Var.c();
                lx5Var.b(lx5Var.w, 23, true);
                lx5Var.d();
                Intro.a(i19);
                return;
            case 19:
                ek8 ek8Var = (ek8) this.c;
                int i21 = this.b;
                vob vobVar = ek8Var.k1;
                ek8Var.o0(vobVar, null);
                ue8.e(i21).j(vobVar.c);
                return;
            case 20:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                int i22 = this.b;
                String str2 = LaunchActivity.C1;
                ConnectionsManager.getInstance(launchActivity.P).cancelRequest(i22, true);
                return;
            case 21:
                ((al6) this.c).a.f[this.b].E(1.0f);
                return;
            case 22:
                MediaController mediaController = (MediaController) this.c;
                int i23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (i23 == -1) {
                    if (mediaController.H(mediaController.v0) && !mediaController.G()) {
                        mediaController.U(mediaController.v0, true);
                    }
                    mediaController.V = (byte) 0;
                    mediaController.Y = (byte) 0;
                } else if (i23 == 1) {
                    mediaController.Y = (byte) 2;
                    if (mediaController.Z) {
                        mediaController.Z = false;
                        if (mediaController.H(mediaController.v0) && mediaController.G()) {
                            mediaController.V(mediaController.v0);
                        }
                    }
                } else if (i23 == -3) {
                    mediaController.Y = (byte) 1;
                } else if (i23 == -2) {
                    mediaController.Y = (byte) 0;
                    if (mediaController.H(mediaController.v0) && !mediaController.G()) {
                        mediaController.U(mediaController.v0, true);
                        mediaController.Z = true;
                    }
                }
                mediaController.p0();
                return;
            case 23:
                de deVar = (de) this.c;
                int i24 = this.b;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                try {
                    deVar.o(i24);
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            case 24:
                ut6 ut6Var = (ut6) this.c;
                int i25 = this.b;
                MediaController mediaController2 = ut6Var.a;
                if (i25 == 1) {
                    if (mediaController2.H(mediaController2.v0) && !mediaController2.G()) {
                        mediaController2.U(mediaController2.v0, true);
                    } else if (mediaController2.I()) {
                        mediaController2.F0(2, 0, false, false);
                    }
                    wx3 wx3Var = wx3.N1;
                    if (wx3Var != null && (p7dVar2 = wx3Var.i1) != null && p7dVar2.x) {
                        p7dVar2.a.f0();
                        p7dVar2.n();
                        p7dVar2.g0.d(true, true);
                    }
                    mediaController2.X = true;
                    return;
                }
                if (i25 == 0) {
                    mediaController2.X = false;
                    return;
                }
                if (i25 == 2) {
                    wx3 wx3Var2 = wx3.N1;
                    if (wx3Var2 != null && (p7dVar = wx3Var2.i1) != null && p7dVar.x) {
                        p7dVar.a.f0();
                        p7dVar.n();
                        p7dVar.g0.d(true, true);
                    }
                    mediaController2.X = true;
                    return;
                }
                return;
            case 25:
                dy6 dy6Var = (dy6) this.c;
                int i26 = this.b;
                dy6Var.W[i26] = false;
                dy6Var.X[i26] = true;
                Runnable[] runnableArr = dy6Var.V;
                Runnable runnable = runnableArr[i26];
                if (runnable != null) {
                    runnable.run();
                    runnableArr[i26] = null;
                    return;
                }
                return;
            case 26:
                ((t87) this.c).b.b.I(this.b);
                return;
            case 27:
                int i27 = this.b;
                TLRPC.TL_help_appConfig tL_help_appConfig = (TLRPC.TL_help_appConfig) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = ml7.a0(i27).b;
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
                    mf4.g(e3, true);
                    return;
                }
            case 28:
                int i28 = this.b;
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase2 = ml7.a0(i28).b;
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
                    mf4.g(e4, true);
                    return;
                }
            default:
                ?? r1 = this.b;
                zkc zkcVar = (zkc) this.c;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = ml7.a0(r1).b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteCursor = sQLiteDatabase3.queryFinalized("SELECT data FROM web_browser_settings", new Object[0]);
                            try {
                                TL_account.WebBrowserSettings webBrowserSettings = sQLiteCursor.next() ? (TL_account.WebBrowserSettings) sQLiteCursor.tlObjectValue(0, new w47((byte) 22), true) : null;
                                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                                    zkcVar.a(Long.valueOf(tL_webBrowserSettings.hash), tL_webBrowserSettings);
                                } else {
                                    zkcVar.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e5) {
                                e = e5;
                                mf4.g(e, true);
                                zkcVar.a(0L, null);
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

    public /* synthetic */ v23(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
