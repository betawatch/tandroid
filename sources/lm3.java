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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lm3(int i, Object obj, byte b) {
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
        a4d a4dVar;
        a4d a4dVar2;
        SQLiteCursor sQLiteCursor;
        byte b = this.a;
        SQLiteCursor sQLiteCursor2 = null;
        byte b2 = 2;
        byte b3 = 1;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((xm3) obj).g(i2);
                return;
            case 1:
                ExecutorService executorService = DictationLid.a;
                ((ro3) obj).a(null, 0L, i2);
                return;
            case 2:
                ExecutorService executorService2 = DictationLid.a;
                ((gy1) obj).a(Integer.valueOf(i2));
                return;
            case 3:
                ((iy3) obj).C0(i2);
                return;
            case 4:
                w34 w34Var = (w34) obj;
                if (w34Var.Q1) {
                    x24 x24Var = w34Var.u1;
                    if (x24Var != null && x24Var.l()) {
                        try {
                            w34Var.y.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    w34Var.R1 = true;
                    int max = Math.max(50, i2 - 100);
                    gl.e3(new lm3((Object) w34Var, max, (byte) 4), max);
                    return;
                }
                return;
            case 5:
                o54 o54Var = (o54) obj;
                o54Var.N = i2;
                o54Var.M = true;
                try {
                    o54Var.performHapticFeedback(3, 2);
                } catch (Exception unused2) {
                }
                ValueAnimator valueAnimator = o54Var.R;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = o54Var.S;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                o54Var.R = duration;
                duration.setInterpolator(q53.f);
                o54Var.R.addUpdateListener(new k54(o54Var, (byte) 5));
                o54Var.R.addListener(new l54(o54Var, b2));
                o54Var.R.start();
                return;
            case 6:
                kb3 kb3Var = ((i84) obj).N;
                tj Q = kb3Var.Q();
                kb3Var.V(Q, 1034, new gb3(Q, i2, b3));
                return;
            case 7:
                af afVar = (af) obj;
                ((gc4) afVar.c).a(afVar.b, i2, (ArrayList) afVar.d);
                return;
            case 8:
                FilesMigrationService filesMigrationService = (FilesMigrationService) obj;
                boolean z = FilesMigrationService.c;
                et2.p();
                ((NotificationManager) filesMigrationService.getSystemService("notification")).notify(or7.X4, fk.a(filesMigrationService, pt7.k0).setContentTitle(ue6.M0(2131748173, null)).setContentText(i2 + "/" + filesMigrationService.a).setSmallIcon(R.drawable.notification).setAutoCancel(false).setProgress(filesMigrationService.a, i2, false).build());
                return;
            case 9:
                ((r24) obj).A0(i2, 0, null);
                return;
            case 10:
                ((cz4) obj).A0(i2, true);
                return;
            case 11:
                c D = c.D(i2);
                or7 f = or7.f(i2);
                i55 i55Var = new i55(f, (c96) obj, D);
                f.a(i55Var, or7.c4);
                gl.e3(i55Var, 10000L);
                if (D.e == null && D.C < 0) {
                    D.l0();
                }
                D.j0();
                i55Var.a();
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
                or7.f(i2).n((z75) obj, or7.c4);
                return;
            case 14:
                jc5 jc5Var = ((kb5) obj).b;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(i2);
                    jc5Var.j5 = Integer.valueOf(i2);
                }
                p31 p31Var = new p31(jc5Var.E, new c73());
                Resources resources = jc5Var.getContext().getResources();
                if (i2 == 2) {
                    i = R.drawable.msg_voice_bluetooth;
                } else if (i2 == 0) {
                    i = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                p31Var.M(resources.getDrawable(i).mutate(), jc5.S0(i2)).k(jc5Var.a1());
                return;
            case 15:
                rf5 rf5Var = (rf5) obj;
                AnimatorSet animatorSet = new AnimatorSet();
                int childCount = rf5Var.n.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = rf5Var.n.getChildAt(i3);
                    rf5Var.n.getClass();
                    if (RecyclerView.S(childAt) >= i2) {
                        childAt.setAlpha(0.0f);
                        int min = (int) ((Math.min(rf5Var.n.getMeasuredHeight(), Math.max(0, childAt.getTop())) / rf5Var.n.getMeasuredHeight()) * 100.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay(min);
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return;
            case 16:
                xu5 xu5Var = (xu5) obj;
                int i4 = xu5.E;
                xu5Var.a(R.drawable.intro_powerful_mask, 17, i2, true);
                xu5Var.c();
                xu5Var.b(xu5Var.w, 23, true);
                xu5Var.d();
                Intro.a(i2);
                return;
            case 17:
                ug8 ug8Var = (ug8) obj;
                llb llbVar = ug8Var.A1;
                ug8Var.u0(llbVar, null);
                kb8.e(i2).j(llbVar.c);
                return;
            case 18:
                String str = LaunchActivity.C1;
                ConnectionsManager.getInstance(((LaunchActivity) obj).P).cancelRequest(i2, true);
                return;
            case 19:
                ((ki6) obj).a.f[i2].D(1.0f);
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
                hd hdVar = (hd) obj;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                try {
                    hdVar.n(i2);
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 22:
                MediaController mediaController2 = ((er6) obj).a;
                if (i2 == 1) {
                    if (mediaController2.H(mediaController2.v0) && !mediaController2.G()) {
                        mediaController2.U(mediaController2.v0, true);
                    } else if (mediaController2.I()) {
                        mediaController2.F0(2, 0, false, false);
                    }
                    rw3 rw3Var = rw3.N1;
                    if (rw3Var != null && (a4dVar2 = rw3Var.i1) != null && a4dVar2.x) {
                        a4dVar2.a.f0();
                        a4dVar2.n();
                        a4dVar2.g0.d(true, true);
                    }
                    mediaController2.X = true;
                    return;
                }
                if (i2 == 0) {
                    mediaController2.X = false;
                    return;
                }
                if (i2 == 2) {
                    rw3 rw3Var2 = rw3.N1;
                    if (rw3Var2 != null && (a4dVar = rw3Var2.i1) != null && a4dVar.x) {
                        a4dVar.a.f0();
                        a4dVar.n();
                        a4dVar.g0.d(true, true);
                    }
                    mediaController2.X = true;
                    return;
                }
                return;
            case 23:
                nv6 nv6Var = (nv6) obj;
                nv6Var.W[i2] = false;
                nv6Var.X[i2] = true;
                Runnable[] runnableArr = nv6Var.V;
                Runnable runnable = runnableArr[i2];
                if (runnable != null) {
                    runnable.run();
                    runnableArr[i2] = null;
                    return;
                }
                return;
            case 24:
                ((e67) obj).b.b.H(i2);
                return;
            case 25:
                TLRPC.TL_help_appConfig tL_help_appConfig = (TLRPC.TL_help_appConfig) obj;
                try {
                    SQLiteDatabase sQLiteDatabase = vi7.a0(i2).b;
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
                    zd4.g(e2, true);
                    return;
                }
            case 26:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                try {
                    SQLiteDatabase sQLiteDatabase2 = vi7.a0(i2).b;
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
                    zd4.g(e3, true);
                    return;
                }
            case 27:
                ohc ohcVar = (ohc) obj;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = vi7.a0(i2).b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteCursor = sQLiteDatabase3.queryFinalized("SELECT data FROM web_browser_settings", new Object[0]);
                            try {
                                TL_account.WebBrowserSettings webBrowserSettings = sQLiteCursor.next() ? (TL_account.WebBrowserSettings) sQLiteCursor.tlObjectValue(0, new h27((byte) 22), true) : null;
                                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                                    TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) webBrowserSettings;
                                    ohcVar.a(Long.valueOf(tL_webBrowserSettings.hash), tL_webBrowserSettings);
                                } else {
                                    ohcVar.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e4) {
                                e = e4;
                                zd4.g(e, true);
                                ohcVar.a(0L, null);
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
                    SQLiteDatabase sQLiteDatabase4 = vi7.a0(i2).b;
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
                    zd4.g(e6, true);
                    return;
                }
            default:
                ((ra) obj).a(Integer.valueOf(i2));
                return;
        }
    }

    public /* synthetic */ lm3(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
