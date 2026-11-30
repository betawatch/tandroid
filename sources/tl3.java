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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tl3(int i, Object obj, byte b) {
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
        w2d w2dVar;
        w2d w2dVar2;
        SQLiteCursor sQLiteCursor;
        byte b = this.a;
        SQLiteCursor sQLiteCursor2 = null;
        byte b2 = 2;
        byte b3 = 1;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((fm3) obj).g(i2);
                return;
            case 1:
                ExecutorService executorService = DictationLid.a;
                ((yn3) obj).a(null, 0L, i2);
                return;
            case 2:
                ExecutorService executorService2 = DictationLid.a;
                ((ux1) obj).a(Integer.valueOf(i2));
                return;
            case 3:
                ((lx3) obj).I0(i2);
                return;
            case 4:
                a34 a34Var = (a34) obj;
                if (a34Var.Q1) {
                    b24 b24Var = a34Var.u1;
                    if (b24Var != null && b24Var.l()) {
                        try {
                            a34Var.y.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    a34Var.R1 = true;
                    int max = Math.max(50, i2 - 100);
                    hl.e3(new tl3((Object) a34Var, max, (byte) 4), max);
                    return;
                }
                return;
            case 5:
                t44 t44Var = (t44) obj;
                t44Var.N = i2;
                t44Var.M = true;
                try {
                    t44Var.performHapticFeedback(3, 2);
                } catch (Exception unused2) {
                }
                ValueAnimator valueAnimator = t44Var.R;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = t44Var.S;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                t44Var.R = duration;
                duration.setInterpolator(v43.f);
                t44Var.R.addUpdateListener(new p44(t44Var, (byte) 5));
                t44Var.R.addListener(new q44(t44Var, b2));
                t44Var.R.start();
                return;
            case 6:
                qa3 qa3Var = ((n74) obj).N;
                uj Q = qa3Var.Q();
                qa3Var.V(Q, 1034, new ma3(Q, i2, b3));
                return;
            case 7:
                bf bfVar = (bf) obj;
                ((lb4) bfVar.c).a(bfVar.b, i2, (ArrayList) bfVar.d);
                return;
            case 8:
                FilesMigrationService filesMigrationService = (FilesMigrationService) obj;
                boolean z = FilesMigrationService.c;
                ls2.p();
                ((NotificationManager) filesMigrationService.getSystemService("notification")).notify(lq7.X4, gk.a(filesMigrationService, ls7.k0).setContentTitle(xd6.M0(2131748176, null)).setContentText(i2 + "/" + filesMigrationService.a).setSmallIcon(R.drawable.notification).setAutoCancel(false).setProgress(filesMigrationService.a, i2, false).build());
                return;
            case 9:
                ((v14) obj).z0(i2, 0, null);
                return;
            case 10:
                ((gy4) obj).G0(i2, true);
                return;
            case 11:
                c D = c.D(i2);
                lq7 f = lq7.f(i2);
                l45 l45Var = new l45(f, (f66) obj, D);
                f.a(l45Var, lq7.c4);
                hl.e3(l45Var, 10000L);
                if (D.e == null && D.C < 0) {
                    D.l0();
                }
                D.j0();
                l45Var.a();
                return;
            case 12:
                c cVar = (c) obj;
                HashSet hashSet = cVar.G;
                hashSet.remove(Integer.valueOf(i2));
                if (hashSet.isEmpty()) {
                    cVar.d0();
                    return;
                }
                return;
            case 13:
                lq7.f(i2).n((c75) obj, lq7.c4);
                return;
            case 14:
                lb5 lb5Var = ((na5) obj).b;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(i2);
                    lb5Var.n5 = Integer.valueOf(i2);
                }
                e31 e31Var = new e31(lb5Var.F, new i63());
                Resources resources = lb5Var.getContext().getResources();
                if (i2 == 2) {
                    i = R.drawable.msg_voice_bluetooth;
                } else if (i2 == 0) {
                    i = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                e31Var.M(resources.getDrawable(i).mutate(), lb5.Y0(i2)).k(lb5Var.g1());
                return;
            case 15:
                te5 te5Var = (te5) obj;
                AnimatorSet animatorSet = new AnimatorSet();
                int childCount = te5Var.n.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = te5Var.n.getChildAt(i3);
                    te5Var.n.getClass();
                    if (RecyclerView.S(childAt) >= i2) {
                        childAt.setAlpha(0.0f);
                        int min = (int) ((Math.min(te5Var.n.getMeasuredHeight(), Math.max(0, childAt.getTop())) / te5Var.n.getMeasuredHeight()) * 100.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay(min);
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return;
            case 16:
                au5 au5Var = (au5) obj;
                int i4 = au5.E;
                au5Var.a(R.drawable.intro_powerful_mask, 17, i2, true);
                au5Var.c();
                au5Var.b(au5Var.w, 23, true);
                au5Var.d();
                Intro.a(i2);
                return;
            case 17:
                pf8 pf8Var = (pf8) obj;
                fkb fkbVar = pf8Var.A1;
                pf8Var.u0(fkbVar, null);
                fa8.e(i2).j(fkbVar.c);
                return;
            case 18:
                String str = LaunchActivity.C1;
                ConnectionsManager.getInstance(((LaunchActivity) obj).P).cancelRequest(i2, true);
                return;
            case 19:
                ((nh6) obj).a.f[i2].D(1.0f);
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
                id idVar = (id) obj;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                try {
                    idVar.n(i2);
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 22:
                MediaController mediaController2 = ((hq6) obj).a;
                if (i2 == 1) {
                    if (mediaController2.H(mediaController2.v0) && !mediaController2.G()) {
                        mediaController2.U(mediaController2.v0, true);
                    } else if (mediaController2.I()) {
                        mediaController2.F0(2, 0, false, false);
                    }
                    uv3 uv3Var = uv3.R1;
                    if (uv3Var != null && (w2dVar2 = uv3Var.m1) != null && w2dVar2.x) {
                        w2dVar2.a.f0();
                        w2dVar2.n();
                        w2dVar2.g0.d(true, true);
                    }
                    mediaController2.X = true;
                    return;
                }
                if (i2 == 0) {
                    mediaController2.X = false;
                    return;
                }
                if (i2 == 2) {
                    uv3 uv3Var2 = uv3.R1;
                    if (uv3Var2 != null && (w2dVar = uv3Var2.m1) != null && w2dVar.x) {
                        w2dVar.a.f0();
                        w2dVar.n();
                        w2dVar.g0.d(true, true);
                    }
                    mediaController2.X = true;
                    return;
                }
                return;
            case 23:
                qu6 qu6Var = (qu6) obj;
                qu6Var.W[i2] = false;
                qu6Var.X[i2] = true;
                Runnable[] runnableArr = qu6Var.V;
                Runnable runnable = runnableArr[i2];
                if (runnable != null) {
                    runnable.run();
                    runnableArr[i2] = null;
                    return;
                }
                return;
            case 24:
                ((g57) obj).b.b.H(i2);
                return;
            case 25:
                TLRPC.TL_help_appConfig tL_help_appConfig = (TLRPC.TL_help_appConfig) obj;
                try {
                    SQLiteDatabase sQLiteDatabase = uh7.a0(i2).b;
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
                    ed4.g(e2, true);
                    return;
                }
            case 26:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                try {
                    SQLiteDatabase sQLiteDatabase2 = uh7.a0(i2).b;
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
                    ed4.g(e3, true);
                    return;
                }
            case 27:
                ggc ggcVar = (ggc) obj;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = uh7.a0(i2).b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteCursor = sQLiteDatabase3.queryFinalized("SELECT data FROM web_browser_settings", new Object[0]);
                            try {
                                TL_account.WebBrowserSettings webBrowserSettings = sQLiteCursor.next() ? (TL_account.WebBrowserSettings) sQLiteCursor.tlObjectValue(0, new j17((byte) 22), true) : null;
                                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                                    ggcVar.a(Long.valueOf(tL_webBrowserSettings.hash), tL_webBrowserSettings);
                                } else {
                                    ggcVar.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e4) {
                                e = e4;
                                ed4.g(e, true);
                                ggcVar.a(0L, null);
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
                    SQLiteDatabase sQLiteDatabase4 = uh7.a0(i2).b;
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
                    ed4.g(e6, true);
                    return;
                }
            default:
                ((sa) obj).a(Integer.valueOf(i2));
                return;
        }
    }

    public /* synthetic */ tl3(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
