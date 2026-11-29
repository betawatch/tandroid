// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.NotificationManager;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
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
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class om3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ om3(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00a9  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        p1d p1dVar;
        p1d p1dVar2;
        SQLiteCursor sQLiteCursor;
        byte b = this.a;
        byte b2 = 17;
        SQLiteCursor sQLiteCursor2 = null;
        byte b3 = 2;
        byte b4 = 1;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((an3) obj).g(i2);
                return;
            case 1:
                ExecutorService executorService = DictationLid.a;
                ((so3) obj).a(null, 0L, i2);
                return;
            case 2:
                ExecutorService executorService2 = DictationLid.a;
                ((ox1) obj).a(Integer.valueOf(i2));
                return;
            case 3:
                ((fy3) obj).I0(i2);
                return;
            case 4:
                t34 t34Var = (t34) obj;
                if (t34Var.Q1) {
                    u24 u24Var = t34Var.u1;
                    if (u24Var != null && u24Var.l()) {
                        try {
                            t34Var.y.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    t34Var.R1 = true;
                    int max = Math.max(50, i2 - 100);
                    hm.d3(new om3((Object) t34Var, max, (byte) 4), max);
                    return;
                }
                return;
            case 5:
                m54 m54Var = (m54) obj;
                m54Var.N = i2;
                m54Var.M = true;
                try {
                    m54Var.performHapticFeedback(3, 2);
                } catch (Exception unused2) {
                }
                ValueAnimator valueAnimator = m54Var.R;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = m54Var.S;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                m54Var.R = duration;
                duration.setInterpolator(r53.f);
                m54Var.R.addUpdateListener(new i54(m54Var, (byte) 5));
                m54Var.R.addListener(new j54(m54Var, b3));
                m54Var.R.start();
                return;
            case 6:
                mb3 mb3Var = ((f84) obj).N;
                uk Q = mb3Var.Q();
                mb3Var.V(Q, 1034, new ib3(Q, i2, b4));
                return;
            case 7:
                cg cgVar = (cg) obj;
                ((mb4) cgVar.c).a(cgVar.b, i2, (ArrayList) cgVar.d);
                return;
            case 8:
                FilesMigrationService filesMigrationService = (FilesMigrationService) obj;
                boolean z = FilesMigrationService.c;
                ht2.q();
                ((NotificationManager) filesMigrationService.getSystemService("notification")).notify(op7.X4, gl.a(filesMigrationService, nr7.k0).setContentTitle(nd6.M0(2131748152, null)).setContentText(i2 + "/" + filesMigrationService.a).setSmallIcon(R.drawable.notification).setAutoCancel(false).setProgress(filesMigrationService.a, i2, false).build());
                return;
            case 9:
                ((o24) obj).y0(i2, 0, null);
                return;
            case 10:
                ((hy4) obj).G0(i2, true);
                return;
            case 11:
                c C = c.C(i2);
                op7 f = op7.f(i2);
                m45 m45Var = new m45(f, (x56) obj, C);
                f.a(m45Var, op7.d4);
                hm.d3(m45Var, 10000L);
                if (C.e == null && C.C < 0) {
                    C.i0();
                }
                C.g0();
                m45Var.a();
                return;
            case 12:
                c cVar = (c) obj;
                HashSet hashSet = cVar.G;
                hashSet.remove(Integer.valueOf(i2));
                if (hashSet.isEmpty()) {
                    cVar.a0();
                    return;
                }
                return;
            case 13:
                op7.f(i2).n((u65) obj, op7.d4);
                return;
            case 14:
                db5 db5Var = ((ea5) obj).b;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(i2);
                    db5Var.n5 = Integer.valueOf(i2);
                }
                d41 d41Var = new d41(db5Var.F, new e73());
                Resources resources = db5Var.getContext().getResources();
                if (i2 == 2) {
                    i = R.drawable.msg_voice_bluetooth;
                } else if (i2 == 0) {
                    i = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                d41Var.M(resources.getDrawable(i).mutate(), db5.Y0(i2)).k(db5Var.g1());
                return;
            case 15:
                le5 le5Var = (le5) obj;
                AnimatorSet animatorSet = new AnimatorSet();
                int childCount = le5Var.n.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = le5Var.n.getChildAt(i3);
                    le5Var.n.getClass();
                    if (RecyclerView.S(childAt) >= i2) {
                        childAt.setAlpha(0.0f);
                        int min = (int) ((Math.min(le5Var.n.getMeasuredHeight(), Math.max(0, childAt.getTop())) / le5Var.n.getMeasuredHeight()) * 100.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay(min);
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return;
            case 16:
                st5 st5Var = (st5) obj;
                int i4 = st5.E;
                st5Var.a(R.drawable.intro_powerful_mask, 17, i2, true);
                st5Var.c();
                st5Var.b(st5Var.w, 23, true);
                st5Var.d();
                Intro.a(i2);
                return;
            case 17:
                re8 re8Var = (re8) obj;
                ijb ijbVar = re8Var.A1;
                re8Var.u0(ijbVar, null);
                j98.e(i2).j(ijbVar.c);
                return;
            case 18:
                String str = LaunchActivity.C1;
                ConnectionsManager.getInstance(((LaunchActivity) obj).P).cancelRequest(i2, true);
                return;
            case 19:
                ((dh6) obj).a.f[i2].D(1.0f);
                return;
            case 20:
                MediaController mediaController = (MediaController) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (i2 == -1) {
                    if (mediaController.H(mediaController.v0) && !mediaController.G()) {
                        mediaController.U(mediaController.v0, true);
                    }
                    mediaController.V = (byte) 0;
                    mediaController.Y = (byte) 0;
                } else if (i2 == 1) {
                    mediaController.Y = (byte) 2;
                    if (mediaController.Z) {
                        mediaController.Z = false;
                        if (mediaController.H(mediaController.v0) && mediaController.G()) {
                            mediaController.V(mediaController.v0);
                        }
                    }
                } else if (i2 == -3) {
                    mediaController.Y = (byte) 1;
                } else if (i2 == -2) {
                    mediaController.Y = (byte) 0;
                    if (mediaController.H(mediaController.v0) && !mediaController.G()) {
                        mediaController.U(mediaController.v0, true);
                        mediaController.Z = true;
                    }
                }
                mediaController.p0();
                return;
            case 21:
                ie ieVar = (ie) obj;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                try {
                    ieVar.n(i2);
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 22:
                MediaController mediaController2 = ((yp6) obj).a;
                if (i2 == 1) {
                    if (mediaController2.H(mediaController2.v0) && !mediaController2.G()) {
                        mediaController2.U(mediaController2.v0, true);
                    } else if (mediaController2.I()) {
                        mediaController2.F0(2, 0, false, false);
                    }
                    nw3 nw3Var = nw3.R1;
                    if (nw3Var != null && (p1dVar2 = nw3Var.m1) != null && p1dVar2.x) {
                        p1dVar2.a.f0();
                        p1dVar2.n();
                        p1dVar2.g0.d(true, true);
                    }
                    mediaController2.X = true;
                    return;
                }
                if (i2 == 0) {
                    mediaController2.X = false;
                    return;
                }
                if (i2 == 2) {
                    nw3 nw3Var2 = nw3.R1;
                    if (nw3Var2 != null && (p1dVar = nw3Var2.m1) != null && p1dVar.x) {
                        p1dVar.a.f0();
                        p1dVar.n();
                        p1dVar.g0.d(true, true);
                    }
                    mediaController2.X = true;
                    return;
                }
                return;
            case 23:
                iu6 iu6Var = (iu6) obj;
                iu6Var.W[i2] = false;
                iu6Var.X[i2] = true;
                Runnable[] runnableArr = iu6Var.V;
                Runnable runnable = runnableArr[i2];
                if (runnable != null) {
                    runnable.run();
                    runnableArr[i2] = null;
                    return;
                }
                return;
            case 24:
                ((y47) obj).b.b.H(i2);
                return;
            case 25:
                TLRPC.TL_help_appConfig tL_help_appConfig = (TLRPC.TL_help_appConfig) obj;
                try {
                    SQLiteDatabase sQLiteDatabase = nh7.a0(i2).b;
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
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 26:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                try {
                    SQLiteDatabase sQLiteDatabase2 = nh7.a0(i2).b;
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
                } catch (Exception e3) {
                    fd4.g(e3, true);
                    return;
                }
            case 27:
                kfc kfcVar = (kfc) obj;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = nh7.a0(i2).b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteCursor = sQLiteDatabase3.queryFinalized("SELECT data FROM web_browser_settings", new Object[0]);
                            try {
                                TL_account.WebBrowserSettings webBrowserSettings = sQLiteCursor.next() ? (TL_account.WebBrowserSettings) sQLiteCursor.tlObjectValue(0, new c17(b2), true) : null;
                                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                                    kfcVar.a(Long.valueOf(tL_webBrowserSettings.hash), tL_webBrowserSettings);
                                } else {
                                    kfcVar.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e4) {
                                e = e4;
                                fd4.g(e, true);
                                kfcVar.a(0L, null);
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
                    } catch (Throwable th) {
                        th = th;
                        sQLiteCursor2 = 3;
                        if (sQLiteCursor2 != null) {
                            sQLiteCursor2.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e5) {
                    e = e5;
                    sQLiteCursor = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (sQLiteCursor2 != null) {
                    }
                    throw th;
                }
            case 28:
                TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = (TL_account.TL_webBrowserSettings) obj;
                try {
                    SQLiteDatabase sQLiteDatabase4 = nh7.a0(i2).b;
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
                } catch (Exception e6) {
                    fd4.g(e6, true);
                    return;
                }
            default:
                ((sa) obj).a(Integer.valueOf(i2));
                return;
        }
    }

    public /* synthetic */ om3(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
