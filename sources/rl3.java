// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.NotificationManager;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rl3(int i, Object obj, byte b) {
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
        e1d e1dVar;
        e1d e1dVar2;
        SQLiteCursor sQLiteCursor;
        byte b = this.a;
        SQLiteCursor sQLiteCursor2 = null;
        byte b2 = 2;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((dm3) obj).g(i2);
                return;
            case 1:
                ExecutorService executorService = DictationLid.a;
                ((vn3) obj).a(null, 0L, i2);
                return;
            case 2:
                ExecutorService executorService2 = DictationLid.a;
                ((ux1) obj).a(Integer.valueOf(i2));
                return;
            case 3:
                ((ix3) obj).I0(i2);
                return;
            case 4:
                x24 x24Var = (x24) obj;
                if (x24Var.Q1) {
                    y14 y14Var = x24Var.u1;
                    if (y14Var != null && y14Var.l()) {
                        try {
                            x24Var.y.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    x24Var.R1 = true;
                    int max = Math.max(50, i2 - 100);
                    gl.e3(new rl3((Object) x24Var, max, (byte) 4), max);
                    return;
                }
                return;
            case 5:
                q44 q44Var = (q44) obj;
                q44Var.N = i2;
                q44Var.M = true;
                try {
                    q44Var.performHapticFeedback(3, 2);
                } catch (Exception unused2) {
                }
                ValueAnimator valueAnimator = q44Var.R;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = q44Var.S;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                q44Var.R = duration;
                duration.setInterpolator(t43.f);
                q44Var.R.addUpdateListener(new m44(q44Var, (byte) 5));
                q44Var.R.addListener(new n44(q44Var, b2));
                q44Var.R.start();
                return;
            case 6:
                na3 na3Var = ((l74) obj).N;
                tj Q = na3Var.Q();
                na3Var.V(Q, 1034, new dz2(Q, i2, (byte) 29));
                return;
            case 7:
                af afVar = (af) obj;
                ((fb4) afVar.c).a(afVar.b, i2, (ArrayList) afVar.d);
                return;
            case 8:
                FilesMigrationService filesMigrationService = (FilesMigrationService) obj;
                boolean z = FilesMigrationService.c;
                ks2.q();
                ((NotificationManager) filesMigrationService.getSystemService("notification")).notify(ep7.X4, fk.a(filesMigrationService, dr7.k0).setContentTitle(sc6.M0(2131748176, null)).setContentText(i2 + "/" + filesMigrationService.a).setSmallIcon(R.drawable.notification).setAutoCancel(false).setProgress(filesMigrationService.a, i2, false).build());
                return;
            case 9:
                ((s14) obj).z0(i2, 0, null);
                return;
            case 10:
                ((lx4) obj).G0(i2, true);
                return;
            case 11:
                c C = c.C(i2);
                ep7 f = ep7.f(i2);
                q35 q35Var = new q35(f, (c76) obj, C);
                f.a(q35Var, ep7.d4);
                gl.e3(q35Var, 10000L);
                if (C.e == null && C.C < 0) {
                    C.i0();
                }
                C.g0();
                q35Var.a();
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
                ep7.f(i2).n((z55) obj, ep7.d4);
                return;
            case 14:
                ha5 ha5Var = ((j95) obj).b;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(i2);
                    ha5Var.n5 = Integer.valueOf(i2);
                }
                e31 e31Var = new e31(ha5Var.F, new f63());
                Resources resources = ha5Var.getContext().getResources();
                if (i2 == 2) {
                    i = R.drawable.msg_voice_bluetooth;
                } else if (i2 == 0) {
                    i = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                e31Var.M(resources.getDrawable(i).mutate(), ha5.Y0(i2)).k(ha5Var.g1());
                return;
            case 15:
                pd5 pd5Var = (pd5) obj;
                AnimatorSet animatorSet = new AnimatorSet();
                int childCount = pd5Var.n.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = pd5Var.n.getChildAt(i3);
                    pd5Var.n.getClass();
                    if (RecyclerView.S(childAt) >= i2) {
                        childAt.setAlpha(0.0f);
                        int min = (int) ((Math.min(pd5Var.n.getMeasuredHeight(), Math.max(0, childAt.getTop())) / pd5Var.n.getMeasuredHeight()) * 100.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay(min);
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return;
            case 16:
                xs5 xs5Var = (xs5) obj;
                int i4 = xs5.E;
                xs5Var.a(R.drawable.intro_powerful_mask, 17, i2, true);
                xs5Var.c();
                xs5Var.b(xs5Var.w, 23, true);
                xs5Var.d();
                Intro.a(i2);
                return;
            case 17:
                he8 he8Var = (he8) obj;
                yib yibVar = he8Var.u1;
                he8Var.u0(yibVar, null);
                y88.e(i2).j(yibVar.c);
                return;
            case 18:
                String str = LaunchActivity.C1;
                ConnectionsManager.getInstance(((LaunchActivity) obj).P).cancelRequest(i2, true);
                return;
            case 19:
                ((ig6) obj).a.f[i2].D(1.0f);
                return;
            case 20:
                MediaController mediaController = (MediaController) obj;
                String[] strArr = MediaController.W1;
                if (i2 == -1) {
                    if (mediaController.H(mediaController.v0) && !mediaController.G()) {
                        mediaController.V(mediaController.v0, true);
                    }
                    mediaController.V = (byte) 0;
                    mediaController.Y = (byte) 0;
                } else if (i2 == 1) {
                    mediaController.Y = (byte) 2;
                    if (mediaController.Z) {
                        mediaController.Z = false;
                        if (mediaController.H(mediaController.v0) && mediaController.G()) {
                            mediaController.W(mediaController.v0);
                        }
                    }
                } else if (i2 == -3) {
                    mediaController.Y = (byte) 1;
                } else if (i2 == -2) {
                    mediaController.Y = (byte) 0;
                    if (mediaController.H(mediaController.v0) && !mediaController.G()) {
                        mediaController.V(mediaController.v0, true);
                        mediaController.Z = true;
                    }
                }
                mediaController.q0();
                return;
            case 21:
                hd hdVar = (hd) obj;
                String[] strArr2 = MediaController.W1;
                try {
                    hdVar.n(i2);
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 22:
                MediaController mediaController2 = ((ep6) obj).a;
                if (i2 == 1) {
                    if (mediaController2.H(mediaController2.v0) && !mediaController2.G()) {
                        mediaController2.V(mediaController2.v0, true);
                    } else if (mediaController2.I()) {
                        mediaController2.G0(2, 0, false, false);
                    }
                    rv3 rv3Var = rv3.R1;
                    if (rv3Var != null && (e1dVar2 = rv3Var.m1) != null && e1dVar2.x) {
                        e1dVar2.a.f0();
                        e1dVar2.n();
                        e1dVar2.g0.d(true, true);
                    }
                    mediaController2.X = true;
                    return;
                }
                if (i2 == 0) {
                    mediaController2.X = false;
                    return;
                }
                if (i2 == 2) {
                    rv3 rv3Var2 = rv3.R1;
                    if (rv3Var2 != null && (e1dVar = rv3Var2.m1) != null && e1dVar.x) {
                        e1dVar.a.f0();
                        e1dVar.n();
                        e1dVar.g0.d(true, true);
                    }
                    mediaController2.X = true;
                    return;
                }
                return;
            case 23:
                ot6 ot6Var = (ot6) obj;
                ot6Var.W[i2] = false;
                ot6Var.X[i2] = true;
                Runnable[] runnableArr = ot6Var.V;
                Runnable runnable = runnableArr[i2];
                if (runnable != null) {
                    runnable.run();
                    runnableArr[i2] = null;
                    return;
                }
                return;
            case 24:
                ((e47) obj).b.b.H(i2);
                return;
            case 25:
                TLRPC.TL_help_appConfig tL_help_appConfig = (TLRPC.TL_help_appConfig) obj;
                try {
                    SQLiteDatabase sQLiteDatabase = rg7.a0(i2).b;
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
                    yc4.g(e2, true);
                    return;
                }
            case 26:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                try {
                    SQLiteDatabase sQLiteDatabase2 = rg7.a0(i2).b;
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
                    yc4.g(e3, true);
                    return;
                }
            case 27:
                zec zecVar = (zec) obj;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = rg7.a0(i2).b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteCursor = sQLiteDatabase3.queryFinalized("SELECT data FROM web_browser_settings", new Object[0]);
                            try {
                                TL_account.WebBrowserSettings webBrowserSettings = sQLiteCursor.next() ? (TL_account.WebBrowserSettings) sQLiteCursor.tlObjectValue(0, new l07((byte) 12), true) : null;
                                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                                    zecVar.a(Long.valueOf(tL_webBrowserSettings.hash), tL_webBrowserSettings);
                                } else {
                                    zecVar.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e4) {
                                e = e4;
                                yc4.g(e, true);
                                zecVar.a(0L, null);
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
                    SQLiteDatabase sQLiteDatabase4 = rg7.a0(i2).b;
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
                    yc4.g(e6, true);
                    return;
                }
            default:
                ((ra) obj).a(Integer.valueOf(i2));
                return;
        }
    }

    public /* synthetic */ rl3(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
