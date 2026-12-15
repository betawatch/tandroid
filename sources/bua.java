// default package

import android.app.NotificationManager;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bua implements Runnable {
    public final /* synthetic */ byte a;
    public final Object b;

    public bua(aid aidVar) {
        this.a = (byte) 23;
        Objects.requireNonNull(aidVar);
        this.b = aidVar;
    }

    private final void a() {
        qpd qpdVar = (qpd) this.b;
        synchronized (qpd.i) {
            if (qpdVar.d()) {
                qpdVar.f(15);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [v62] */
    @Override // java.lang.Runnable
    public final void run() {
        rhb rhbVar;
        wn1 wn1Var;
        e9 e9Var;
        d68 d68Var;
        ql8 ql8Var;
        int i;
        shb shbVar = null;
        char c = 1;
        final byte b = 0;
        switch (this.a) {
            case 0:
                ShutterButton shutterButton = (ShutterButton) this.b;
                cua cuaVar = shutterButton.e;
                if (cuaVar != null) {
                    final w62 w62Var = (w62) cuaVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w62Var.e;
                    b32 b32Var = chatAttachAlertPhotoLayout.d;
                    g72 g72Var = chatAttachAlertPhotoLayout.g0;
                    byte b2 = b32Var.Z1;
                    e eVar = b32Var.k1;
                    if ((b2 == 2 || (eVar instanceof gw1)) && !chatAttachAlertPhotoLayout.E0 && !b32Var.W0 && chatAttachAlertPhotoLayout.e0 != null && !b32Var.H0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.Q();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.I0) {
                                l4c.x(null, 2131749276, new m41(chatAttachAlertPhotoLayout.e0, w62Var.c), null);
                            } else {
                                if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
                                    for (int i2 = 0; i2 < 2; i2++) {
                                        chatAttachAlertPhotoLayout.h0[i2].animate().alpha(0.0f).translationX(bm.M(30.0f)).setDuration(150L).setInterpolator(f73.f).start();
                                    }
                                    ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.D0.animate().alpha(0.0f).translationX(-bm.M(30.0f)).setDuration(150L);
                                    f73 f73Var = f73.f;
                                    duration.setInterpolator(f73Var).start();
                                    chatAttachAlertPhotoLayout.C0.animate().alpha(0.0f).setDuration(150L).setInterpolator(f73Var).start();
                                    e eVar2 = b32Var.k1;
                                    w62Var.a = bm.t0((eVar2 instanceof gw1) && ((gw1) eVar2).z());
                                    bm.U3(g72Var, true);
                                    g72Var.setText(bm.h0(0, true, false));
                                    chatAttachAlertPhotoLayout.s0 = 0;
                                    chatAttachAlertPhotoLayout.t0 = new Runnable() { // from class: v62
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b;
                                            w62 w62Var2 = w62Var;
                                            switch (b3) {
                                                case 0:
                                                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w62Var2.e;
                                                    if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                        int i3 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                        chatAttachAlertPhotoLayout2.s0 = i3;
                                                        chatAttachAlertPhotoLayout2.g0.setText(bm.h0(i3, true, false));
                                                        bm.g3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    bm.g3(w62Var2.e.t0, 1000L);
                                                    break;
                                            }
                                        }
                                    };
                                    bm.g2(eVar.getParentActivity());
                                    CameraController cameraController = CameraController.getInstance();
                                    Object cameraSessionObject = chatAttachAlertPhotoLayout.e0.getCameraSessionObject();
                                    File file = w62Var.a;
                                    boolean z = b32Var.Z1 != 0;
                                    ff1 ff1Var = new ff1((Object) w62Var, (byte) 16);
                                    final char c2 = c == true ? 1 : 0;
                                    cameraController.recordVideo(cameraSessionObject, file, z, ff1Var, new Runnable() { // from class: v62
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = c2;
                                            w62 w62Var2 = w62Var;
                                            switch (b3) {
                                                case 0:
                                                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w62Var2.e;
                                                    if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                        int i3 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                        chatAttachAlertPhotoLayout2.s0 = i3;
                                                        chatAttachAlertPhotoLayout2.g0.setText(bm.h0(i3, true, false));
                                                        bm.g3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    bm.g3(w62Var2.e.t0, 1000L);
                                                    break;
                                            }
                                        }
                                    }, chatAttachAlertPhotoLayout.e0);
                                    chatAttachAlertPhotoLayout.w0.a(dua.b);
                                    chatAttachAlertPhotoLayout.e0.runHaptic();
                                    return;
                                }
                                chatAttachAlertPhotoLayout.o1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            }
                        }
                    }
                    shutterButton.w = false;
                    return;
                }
                return;
            case 1:
                a5b a5bVar = (a5b) this.b;
                try {
                    z4b z4bVar = a5bVar.a;
                    if (z4bVar != null) {
                        z4bVar.g();
                        a5bVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 2:
                ((tbb) this.b).b0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 3:
                long currentTimeMillis = System.currentTimeMillis();
                xbb xbbVar = (xbb) this.b;
                int[][] iArr = xbbVar.f;
                int[][] iArr2 = xbbVar.e;
                long[][] jArr = xbbVar.d;
                long[][] jArr2 = xbbVar.c;
                RandomAccessFile randomAccessFile = xbbVar.r;
                qu5 qu5Var = xbbVar.s;
                if (Math.abs(currentTimeMillis - xbbVar.b) < 2000) {
                    return;
                }
                xbbVar.b = currentTimeMillis;
                try {
                    qu5Var.b();
                    int i3 = 0;
                    while (true) {
                        int i4 = 7;
                        if (i3 >= 3) {
                            int[][] iArr3 = iArr;
                            for (int i5 = 0; i5 < 3; i5++) {
                                qu5Var.write(xbbVar.k(jArr2[i5][7]), 0, 8);
                                qu5Var.write(xbbVar.k(jArr[i5][7]), 0, 8);
                                qu5Var.write(xbbVar.j(iArr2[i5][7]), 0, 4);
                                qu5Var.write(xbbVar.j(iArr3[i5][7]), 0, 4);
                            }
                            randomAccessFile.seek(0L);
                            randomAccessFile.write(qu5Var.a, 0, qu5Var.b);
                            randomAccessFile.getFD().sync();
                            return;
                        }
                        int i6 = 0;
                        while (i6 < i4) {
                            int[][] iArr4 = iArr;
                            qu5Var.write(xbbVar.k(jArr2[i3][i6]), 0, 8);
                            qu5Var.write(xbbVar.k(jArr[i3][i6]), 0, 8);
                            qu5Var.write(xbbVar.j(iArr2[i3][i6]), 0, 4);
                            qu5Var.write(xbbVar.j(iArr4[i3][i6]), 0, 4);
                            i6++;
                            i4 = i4;
                            iArr = iArr4;
                        }
                        qu5Var.write(xbbVar.j(xbbVar.n[i3]), 0, 4);
                        qu5Var.write(xbbVar.k(xbbVar.h[i3]), 0, 8);
                        i3++;
                        iArr = iArr;
                    }
                } catch (Exception unused) {
                    return;
                }
            case 4:
                xcb xcbVar = (xcb) this.b;
                View view = xcbVar.s;
                if (view == null) {
                    xcbVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    return;
                }
                if (view.getVisibility() != 0) {
                    view.setVisibility(0);
                    view.setAlpha(0.0f);
                }
                view.animate().setListener(null).cancel();
                view.animate().alpha(1.0f).setDuration(150L).start();
                return;
            case 5:
                ((gmb) this.b).M0 = false;
                return;
            case 6:
                xgb xgbVar = (xgb) this.b;
                xgbVar.b = false;
                xgbVar.invalidate();
                return;
            case 7:
                vhb vhbVar = (vhb) this.b;
                TreeMap treeMap = vhbVar.s;
                if (vhbVar.h || (rhbVar = vhbVar.x) == null || vhbVar.l < 0) {
                    return;
                }
                int b3 = vhb.b(rhbVar.get());
                boolean z2 = vhbVar.m;
                int i7 = vhbVar.l;
                if (!z2 ? i7 < b3 || i7 > Math.max(0, vhbVar.d) + b3 : i7 != b3) {
                    bm.g3(this, 100L);
                    return;
                }
                cg4.b("Dictation: captions: chunk " + vhbVar.l + " dropped, the video is in " + b3);
                AtomicBoolean atomicBoolean = vhbVar.n;
                if (atomicBoolean != null) {
                    atomicBoolean.set(true);
                    vhbVar.n = null;
                    return;
                }
                if (vhbVar.m || (wn1Var = vhbVar.H) == null) {
                    bm.g3(this, 100L);
                    return;
                }
                wn1Var.run();
                vhbVar.H = null;
                mhb mhbVar = (mhb) treeMap.get(Integer.valueOf(vhbVar.l));
                if (mhbVar != null && !mhbVar.c) {
                    treeMap.remove(Integer.valueOf(vhbVar.l));
                }
                vhbVar.l = -1;
                vhbVar.z = false;
                vhbVar.o();
                vhbVar.m();
                return;
            case 8:
                ((ThemeEditorView) this.b).a = false;
                try {
                    eyb.k();
                    eyb.n();
                    eyb.p();
                    eyb.j(false, false);
                    gzb.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.I1;
                    if (launchActivity != null) {
                        launchActivity.b0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 9:
                l7c l7cVar = (l7c) this.b;
                l7cVar.G.setVisibility(0);
                l7cVar.G.setAlpha(0.0f);
                l7cVar.G.animate().alpha(1.0f).start();
                return;
            case 10:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView == null || (e9Var = actionMenuView.K) == null) {
                    return;
                }
                e9Var.l();
                return;
            case 11:
                amc amcVar = (amc) this.b;
                String str = amcVar.e2;
                if (str != null) {
                    if (amcVar.m2 >= 0) {
                        ConnectionsManager.getInstance(amcVar.a).cancelRequest(amcVar.m2, true);
                        amcVar.m2 = -1;
                    }
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    amcVar.m2 = ConnectionsManager.getInstance(amcVar.a).sendRequest(tL_contacts_search, new vv9(amcVar, (byte) 23));
                    return;
                }
                return;
            case 12:
                xpc xpcVar = (xpc) this.b;
                if (xpcVar.d && (d68Var = xpcVar.f) != null && d68Var.isAttachedToWindow()) {
                    xpcVar.f();
                    PhotoViewer photoViewer = xpcVar.a.a;
                    vpc vpcVar = photoViewer.G2;
                    long S = vpcVar != null ? vpcVar.S() : 0L;
                    vhb vhbVar2 = xpcVar.b;
                    if (vhbVar2 != null && vhbVar2.y && !vhbVar2.h && !vhbVar2.k(vhb.b(S))) {
                        vhbVar2.m();
                    }
                    if (xpcVar.g != null) {
                        int i8 = 0;
                        while (true) {
                            if (i8 < xpcVar.g.size()) {
                                shb shbVar2 = (shb) xpcVar.g.get(i8);
                                if (S < shbVar2.a || S >= shbVar2.b) {
                                    i8++;
                                } else {
                                    shbVar = shbVar2;
                                }
                            }
                        }
                    }
                    boolean z3 = (shbVar == null || TextUtils.isEmpty(shbVar.c)) ? false : true;
                    if (z3) {
                        if (shbVar != xpcVar.h || !TextUtils.equals(shbVar.c, xpcVar.f.getText())) {
                            xpcVar.h = shbVar;
                            xpcVar.f.setText(shbVar.c);
                        }
                        xpcVar.f.setSpokenWords(shbVar.d);
                        xpcVar.f.B(S);
                    }
                    if (z3 != xpcVar.i) {
                        xpcVar.i = z3;
                        xpcVar.f.animate().cancel();
                        xpcVar.f.animate().alpha(z3 ? 1.0f : 0.0f).setDuration(z3 ? 120L : 180L).start();
                    }
                    float height = (photoViewer.f0.getHeight() - photoViewer.t2.bottom) - bm.M(8.0f);
                    em8 em8Var = photoViewer.i3;
                    if (em8Var != null && em8Var.getVisibility() == 0) {
                        height = bm.U1(height, Math.min(height, photoViewer.i3.getY()), Utilities.i(photoViewer.i3.getAlpha(), 1.0f, 0.0f));
                    }
                    al8 al8Var = photoViewer.U1;
                    if (al8Var != null && photoViewer.a2 != null && al8Var.getVisibility() == 0 && (ql8Var = photoViewer.R1) != null && ql8Var.getVisibility() == 0) {
                        height = bm.U1(height, Math.min(height, photoViewer.R1.getTranslationY() + ((photoViewer.U1.getY() + photoViewer.a2.getTop()) - photoViewer.U1.getScrollY())), Utilities.i(photoViewer.U1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - bm.M(8.0f)) - photoViewer.f0.getHeight();
                    if (xpcVar.f.getTranslationY() != M) {
                        xpcVar.f.setTranslationY(M);
                    }
                    xpcVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 13:
                psc pscVar = (psc) this.b;
                pscVar.setScrollState(0);
                pscVar.s();
                return;
            case 14:
                etc etcVar = (etc) this.b;
                if (etcVar.K) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f = (elapsedRealtime / 200.0f) + etcVar.g0;
                    etcVar.g0 = f;
                    etcVar.setAnimationIdicatorProgress(etcVar.b0.getInterpolation(f));
                    float f2 = etcVar.g0;
                    if (f2 > 1.0f) {
                        etcVar.g0 = 1.0f;
                        f2 = 1.0f;
                    }
                    if (f2 < 1.0f) {
                        bm.f3(etcVar.j0);
                        return;
                    }
                    etcVar.K = false;
                    etcVar.setEnabled(true);
                    dtc dtcVar = etcVar.E;
                    if (dtcVar != null) {
                        dtcVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                qvc qvcVar = (qvc) this.b;
                eb1 eb1Var = qvcVar.b;
                if (eb1Var != null) {
                    eb1Var.b();
                }
                long c3 = ya1.c();
                boolean a = eb1.a(VoIPService.getSharedInstance());
                if (c3 != qvcVar.c || a != qvcVar.d) {
                    qvcVar.c = c3;
                    qvcVar.d = a;
                    hn8 hn8Var = qvcVar.a;
                    if (hn8Var != null) {
                        hn8Var.e();
                    }
                }
                bm.g3(this, 500L);
                return;
            case 16:
                k1d k1dVar = (k1d) this.b;
                if (k1dVar.a == null || k1dVar.e == null) {
                    return;
                }
                k1dVar.f1();
                if (k1dVar.s) {
                    k1dVar.a.postOnAnimation(this);
                    return;
                }
                return;
            case 17:
                q1d q1dVar = (q1d) this.b;
                z1d z1dVar = q1dVar.H;
                if (q1dVar.b0) {
                    long nanoTime = System.nanoTime();
                    if (z1dVar.a) {
                        if (z1dVar.j == 0) {
                            z1dVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, (nanoTime - r10) * 1.0E-9f));
                            z1dVar.j = nanoTime;
                            if (z1dVar.i - z1dVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f3 = z1dVar.d;
                                z1dVar.d = jo4.z(z1dVar.b, f3, exp, f3);
                                float f4 = z1dVar.e;
                                z1dVar.e = jo4.z(z1dVar.c, f4, exp, f4);
                            }
                        }
                    }
                    q1dVar.L = z1dVar.a ? Math.max(-15.0f, Math.min(15.0f, z1dVar.b - z1dVar.d)) : 0.0f;
                    float c4 = q1d.c((z1dVar.a ? Math.max(-15.0f, Math.min(15.0f, z1dVar.c - z1dVar.e)) : 0.0f) * 1.5f, -15.0f, 15.0f);
                    float f5 = q1dVar.M;
                    float z4 = jo4.z(q1dVar.L, f5, 1.0f, f5);
                    q1dVar.M = z4;
                    float f6 = q1dVar.N;
                    float z5 = jo4.z(c4, f6, 1.0f, f6);
                    q1dVar.N = z5;
                    float f7 = q1dVar.f0;
                    q1dVar.b((z4 * f7) + q1dVar.O + q1dVar.e0, (z5 * f7) + q1dVar.P);
                    q1dVar.postOnAnimation(this);
                    return;
                }
                return;
            case 18:
                nad nadVar = (nad) this.b;
                bb7 bb7Var = nadVar.n;
                if (bb7Var == null || nadVar.getParentActivity() == null || nadVar.s == null) {
                    return;
                }
                i = ((e) nadVar).currentAccount;
                mj7.s1(i).Q4(6, 0, bb7.B0(bb7Var.k), 0L, null);
                bm.g3(nadVar.s, 25000L);
                return;
            case 19:
                if (pbd.h.remove(this)) {
                    bm.r(this);
                    ((on1) this.b).run();
                    return;
                }
                return;
            case 20:
                bhd bhdVar = (bhd) this.b;
                f65 f65Var = bhdVar.d;
                Context context = bhdVar.c;
                f65Var.getClass();
                if (y65.a.getAndSet(true)) {
                    return;
                }
                try {
                    NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                    if (notificationManager != null) {
                        notificationManager.cancel(10436);
                        return;
                    }
                    return;
                } catch (SecurityException e3) {
                    Log.d("GooglePlayServicesUtil", "Suppressing Security Exception %s in cancelAvailabilityErrorNotifications.", e3);
                    return;
                }
            case 21:
                ((mhd) this.b).a();
                return;
            case 22:
                z55 z55Var = ((mhd) ((a09) this.b).b).b;
                z55Var.d(z55Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 23:
                ((aid) this.b).k.b(new mv2(4, null, null));
                return;
            case 24:
                return;
            case 25:
                ejd ejdVar = (ejd) this.b;
                ReentrantLock reentrantLock = ejdVar.o;
                reentrantLock.lock();
                try {
                    ejdVar.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 26:
                ezc ezcVar = (ezc) this.b;
                synchronized (ezcVar.a) {
                    if (ezcVar.b()) {
                        Log.e("WakeLock", String.valueOf(ezcVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                        ezcVar.d();
                        if (ezcVar.b()) {
                            ezcVar.c = 1;
                            ezcVar.e();
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 27:
                if (((TaskCompletionSource) this.b).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            case 28:
                a();
                return;
            default:
                qsd qsdVar = (qsd) this.b;
                ej0 ej0Var = qsdVar.e;
                ej0Var.k(0);
                qj0 qj0Var = kzd.i;
                ej0Var.j(24, qsdVar.d, qj0Var);
                qsdVar.c(qj0Var);
                return;
        }
    }

    public /* synthetic */ bua(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public bua(yid yidVar, qd qdVar) {
        this.a = (byte) 24;
        this.b = qdVar;
    }
}
