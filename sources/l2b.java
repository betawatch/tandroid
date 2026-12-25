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
import org.telegram.tlgen.TLMethod_contacts_search;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l2b implements Runnable {
    public final /* synthetic */ byte a;
    public final Object b;

    public l2b(ttd ttdVar) {
        this.a = (byte) 24;
        Objects.requireNonNull(ttdVar);
        this.b = ttdVar;
    }

    private final void a() {
        rad radVar = (rad) this.b;
        synchronized (radVar.a) {
            if (radVar.b()) {
                Log.e("WakeLock", String.valueOf(radVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                radVar.d();
                if (radVar.b()) {
                    radVar.c = 1;
                    radVar.e();
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [s82] */
    @Override // java.lang.Runnable
    public final void run() {
        nqb nqbVar;
        epb epbVar;
        e9 e9Var;
        id8 id8Var;
        us8 us8Var;
        int i;
        oqb oqbVar = null;
        char c = 1;
        final byte b = 0;
        switch (this.a) {
            case 0:
                ShutterButton shutterButton = (ShutterButton) this.b;
                m2b m2bVar = shutterButton.e;
                if (m2bVar != null) {
                    final t82 t82Var = (t82) m2bVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t82Var.e;
                    y42 y42Var = chatAttachAlertPhotoLayout.d;
                    e92 e92Var = chatAttachAlertPhotoLayout.j0;
                    byte b2 = y42Var.c2;
                    e eVar = y42Var.n1;
                    if ((b2 == 2 || (eVar instanceof wx1)) && !chatAttachAlertPhotoLayout.H0 && !y42Var.Z0 && chatAttachAlertPhotoLayout.h0 != null && !y42Var.K0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.R();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.L0) {
                                bxb.v(null, 2131749197, new b61(chatAttachAlertPhotoLayout.h0, t82Var.c), null);
                            } else {
                                if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
                                    for (int i2 = 0; i2 < 2; i2++) {
                                        chatAttachAlertPhotoLayout.k0[i2].animate().alpha(0.0f).translationX(cn.M(30.0f)).setDuration(150L).setInterpolator(k93.f).start();
                                    }
                                    ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.G0.animate().alpha(0.0f).translationX(-cn.M(30.0f)).setDuration(150L);
                                    k93 k93Var = k93.f;
                                    duration.setInterpolator(k93Var).start();
                                    chatAttachAlertPhotoLayout.F0.animate().alpha(0.0f).setDuration(150L).setInterpolator(k93Var).start();
                                    e eVar2 = y42Var.n1;
                                    t82Var.a = cn.t0((eVar2 instanceof wx1) && ((wx1) eVar2).B());
                                    cn.V3(e92Var, true);
                                    e92Var.setText(cn.h0(0, true, false));
                                    chatAttachAlertPhotoLayout.v0 = 0;
                                    chatAttachAlertPhotoLayout.w0 = new Runnable() { // from class: s82
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b;
                                            t82 t82Var2 = t82Var;
                                            switch (b3) {
                                                case 0:
                                                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = t82Var2.e;
                                                    if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                        int i3 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                        chatAttachAlertPhotoLayout2.v0 = i3;
                                                        chatAttachAlertPhotoLayout2.j0.setText(cn.h0(i3, true, false));
                                                        cn.h3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    cn.h3(t82Var2.e.w0, 1000L);
                                                    break;
                                            }
                                        }
                                    };
                                    cn.h2(eVar.getParentActivity());
                                    CameraController cameraController = CameraController.getInstance();
                                    Object cameraSessionObject = chatAttachAlertPhotoLayout.h0.getCameraSessionObject();
                                    File file = t82Var.a;
                                    boolean z = y42Var.c2 != 0;
                                    ye1 ye1Var = new ye1((Object) t82Var, (byte) 18);
                                    final char c2 = c == true ? 1 : 0;
                                    cameraController.recordVideo(cameraSessionObject, file, z, ye1Var, new Runnable() { // from class: s82
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = c2;
                                            t82 t82Var2 = t82Var;
                                            switch (b3) {
                                                case 0:
                                                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = t82Var2.e;
                                                    if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                        int i3 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                        chatAttachAlertPhotoLayout2.v0 = i3;
                                                        chatAttachAlertPhotoLayout2.j0.setText(cn.h0(i3, true, false));
                                                        cn.h3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    cn.h3(t82Var2.e.w0, 1000L);
                                                    break;
                                            }
                                        }
                                    }, chatAttachAlertPhotoLayout.h0);
                                    chatAttachAlertPhotoLayout.z0.a(n2b.b);
                                    chatAttachAlertPhotoLayout.h0.runHaptic();
                                    return;
                                }
                                chatAttachAlertPhotoLayout.l1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            }
                        }
                    }
                    shutterButton.w = false;
                    return;
                }
                return;
            case 1:
                udb udbVar = (udb) this.b;
                try {
                    tdb tdbVar = udbVar.a;
                    if (tdbVar != null) {
                        tdbVar.g();
                        udbVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 2:
                ((mkb) this.b).e0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 3:
                long currentTimeMillis = System.currentTimeMillis();
                qkb qkbVar = (qkb) this.b;
                int[][] iArr = qkbVar.f;
                int[][] iArr2 = qkbVar.e;
                long[][] jArr = qkbVar.d;
                long[][] jArr2 = qkbVar.c;
                RandomAccessFile randomAccessFile = qkbVar.r;
                p06 p06Var = qkbVar.s;
                if (Math.abs(currentTimeMillis - qkbVar.b) < 2000) {
                    return;
                }
                qkbVar.b = currentTimeMillis;
                try {
                    p06Var.b();
                    int i3 = 0;
                    while (true) {
                        int i4 = 7;
                        if (i3 >= 3) {
                            int[][] iArr3 = iArr;
                            for (int i5 = 0; i5 < 3; i5++) {
                                p06Var.write(qkbVar.k(jArr2[i5][7]), 0, 8);
                                p06Var.write(qkbVar.k(jArr[i5][7]), 0, 8);
                                p06Var.write(qkbVar.j(iArr2[i5][7]), 0, 4);
                                p06Var.write(qkbVar.j(iArr3[i5][7]), 0, 4);
                            }
                            randomAccessFile.seek(0L);
                            randomAccessFile.write(p06Var.a, 0, p06Var.b);
                            randomAccessFile.getFD().sync();
                            return;
                        }
                        int i6 = 0;
                        while (i6 < i4) {
                            int[][] iArr4 = iArr;
                            p06Var.write(qkbVar.k(jArr2[i3][i6]), 0, 8);
                            p06Var.write(qkbVar.k(jArr[i3][i6]), 0, 8);
                            p06Var.write(qkbVar.j(iArr2[i3][i6]), 0, 4);
                            p06Var.write(qkbVar.j(iArr4[i3][i6]), 0, 4);
                            i6++;
                            i4 = i4;
                            iArr = iArr4;
                        }
                        p06Var.write(qkbVar.j(qkbVar.n[i3]), 0, 4);
                        p06Var.write(qkbVar.k(qkbVar.h[i3]), 0, 8);
                        i3++;
                        iArr = iArr;
                    }
                } catch (Exception unused) {
                    return;
                }
            case 4:
                plb plbVar = (plb) this.b;
                View view = plbVar.s;
                if (view == null) {
                    plbVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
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
                ((dvb) this.b).P0 = false;
                return;
            case 6:
                qpb qpbVar = (qpb) this.b;
                qpbVar.b = false;
                qpbVar.invalidate();
                return;
            case 7:
                rqb rqbVar = (rqb) this.b;
                TreeMap treeMap = rqbVar.t;
                if (rqbVar.i || (nqbVar = rqbVar.y) == null || rqbVar.m < 0) {
                    return;
                }
                int b3 = rqb.b(nqbVar.get());
                boolean z2 = rqbVar.n;
                int i7 = rqbVar.m;
                if (!z2 ? i7 < b3 || i7 > Math.max(0, rqbVar.d) + b3 : i7 != b3) {
                    cn.h3(this, 100L);
                    return;
                }
                rk4.b("Dictation: captions: chunk " + rqbVar.m + " dropped, the video is in " + b3);
                AtomicBoolean atomicBoolean = rqbVar.o;
                if (atomicBoolean != null) {
                    atomicBoolean.set(true);
                    rqbVar.o = null;
                    return;
                }
                if (rqbVar.n || (epbVar = rqbVar.I) == null) {
                    cn.h3(this, 100L);
                    return;
                }
                epbVar.run();
                rqbVar.I = null;
                iqb iqbVar = (iqb) treeMap.get(Integer.valueOf(rqbVar.m));
                if (iqbVar != null && !iqbVar.c) {
                    treeMap.remove(Integer.valueOf(rqbVar.m));
                }
                rqbVar.m = -1;
                rqbVar.A = false;
                rqbVar.q();
                rqbVar.o();
                return;
            case 8:
                ((ThemeEditorView) this.b).a = false;
                try {
                    d7c.k();
                    d7c.n();
                    d7c.p();
                    d7c.j(false, false);
                    f8c.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity != null) {
                        launchActivity.c0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            case 9:
                obc obcVar = (obc) this.b;
                View view2 = obcVar.a;
                if (obcVar.j) {
                    float e3 = obcVar.e();
                    if (!obcVar.d || e3 == 0.0f) {
                        obcVar.j = false;
                        return;
                    }
                    float min = Math.min(r4 - obcVar.k, 32L) / 1000.0f;
                    obcVar.k = SystemClock.uptimeMillis();
                    float f = obcVar.f;
                    float i8 = Utilities.i(bs1.f(e3, 1.0f, min, f), 0.0f, 1.0f - obcVar.e);
                    obcVar.f = i8;
                    float f2 = i8 - f;
                    if (f2 != 0.0f) {
                        obcVar.q = f;
                        p0c p0cVar = obcVar.b;
                        float f3 = (-f2) * obcVar.c.c * obcVar.i;
                        switch (p0cVar.a) {
                            case 5:
                                acc accVar = (acc) p0cVar.b;
                                float f4 = accVar.k1;
                                obc obcVar2 = accVar.z1;
                                accVar.b(f4, f3 / obcVar2.a(), true);
                                accVar.j();
                                if (obcVar2.d && accVar.q(accVar.l1)) {
                                    obcVar2.d(accVar.D1, true);
                                }
                                accVar.y();
                                break;
                            default:
                                g2d g2dVar = (g2d) p0cVar.b;
                                g2dVar.b(g2dVar.y);
                                g2dVar.f();
                                g2dVar.O.d(g2dVar.e(), true);
                                g2dVar.m();
                                break;
                        }
                        obcVar.q = Float.NaN;
                    }
                    if (obcVar.f == f) {
                        obcVar.j = false;
                        return;
                    } else {
                        view2.invalidate();
                        view2.postOnAnimation(this);
                        return;
                    }
                }
                return;
            case 10:
                qgc qgcVar = (qgc) this.b;
                qgcVar.J.setVisibility(0);
                qgcVar.J.setAlpha(0.0f);
                qgcVar.J.animate().alpha(1.0f).start();
                return;
            case 11:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView == null || (e9Var = actionMenuView.N) == null) {
                    return;
                }
                e9Var.l();
                return;
            case 12:
                svc svcVar = (svc) this.b;
                String str = svcVar.h2;
                if (str != null) {
                    if (svcVar.p2 >= 0) {
                        ConnectionsManager.getInstance(svcVar.a).cancelRequest(svcVar.p2, true);
                        svcVar.p2 = -1;
                    }
                    TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
                    tLMethod_contacts_search.q = str;
                    svcVar.p2 = ConnectionsManager.getInstance(svcVar.a).sendRequest(tLMethod_contacts_search, new aja(svcVar, (byte) 22));
                    return;
                }
                return;
            case 13:
                c1d c1dVar = (c1d) this.b;
                if (c1dVar.d && (id8Var = c1dVar.f) != null && id8Var.isAttachedToWindow()) {
                    c1dVar.k();
                    PhotoViewer photoViewer = c1dVar.a.a;
                    a1d a1dVar = photoViewer.J2;
                    long S = a1dVar != null ? a1dVar.S() : 0L;
                    rqb rqbVar2 = c1dVar.b;
                    if (rqbVar2 != null) {
                        rqbVar2.m(S);
                    }
                    if (c1dVar.g != null) {
                        int i9 = 0;
                        while (true) {
                            if (i9 < c1dVar.g.size()) {
                                oqb oqbVar2 = (oqb) c1dVar.g.get(i9);
                                if (S < oqbVar2.a || S >= oqbVar2.b) {
                                    i9++;
                                } else {
                                    oqbVar = oqbVar2;
                                }
                            }
                        }
                    }
                    boolean z3 = (oqbVar == null || TextUtils.isEmpty(oqbVar.c)) ? false : true;
                    if (z3) {
                        if (oqbVar != c1dVar.h || !TextUtils.equals(oqbVar.c, c1dVar.f.getText())) {
                            c1dVar.h = oqbVar;
                            c1dVar.f.setText(oqbVar.c);
                        }
                        c1dVar.f.setSpokenWords(oqbVar.d);
                        c1dVar.f.B(S);
                    }
                    if (z3 != c1dVar.i) {
                        c1dVar.i = z3;
                        c1dVar.f.animate().cancel();
                        c1dVar.f.animate().alpha(z3 ? 1.0f : 0.0f).setDuration(z3 ? 120L : 180L).start();
                    }
                    float height = (photoViewer.i0.getHeight() - photoViewer.w2.bottom) - cn.M(8.0f);
                    it8 it8Var = photoViewer.l3;
                    if (it8Var != null && it8Var.getVisibility() == 0) {
                        height = cn.V1(height, Math.min(height, photoViewer.l3.getY()), Utilities.i(photoViewer.l3.getAlpha(), 1.0f, 0.0f));
                    }
                    gs8 gs8Var = photoViewer.X1;
                    if (gs8Var != null && photoViewer.d2 != null && gs8Var.getVisibility() == 0 && (us8Var = photoViewer.U1) != null && us8Var.getVisibility() == 0) {
                        height = cn.V1(height, Math.min(height, photoViewer.U1.getTranslationY() + ((photoViewer.X1.getY() + photoViewer.d2.getTop()) - photoViewer.X1.getScrollY())), Utilities.i(photoViewer.X1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - cn.M(8.0f)) - photoViewer.i0.getHeight();
                    if (c1dVar.f.getTranslationY() != M) {
                        c1dVar.f.setTranslationY(M);
                    }
                    c1dVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 14:
                y3d y3dVar = (y3d) this.b;
                y3dVar.setScrollState(0);
                y3dVar.s();
                return;
            case 15:
                n4d n4dVar = (n4d) this.b;
                if (n4dVar.N) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f5 = (elapsedRealtime / 200.0f) + n4dVar.j0;
                    n4dVar.j0 = f5;
                    n4dVar.setAnimationIdicatorProgress(n4dVar.e0.getInterpolation(f5));
                    float f6 = n4dVar.j0;
                    if (f6 > 1.0f) {
                        n4dVar.j0 = 1.0f;
                        f6 = 1.0f;
                    }
                    if (f6 < 1.0f) {
                        cn.g3(n4dVar.m0);
                        return;
                    }
                    n4dVar.N = false;
                    n4dVar.setEnabled(true);
                    m4d m4dVar = n4dVar.H;
                    if (m4dVar != null) {
                        m4dVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                a7d a7dVar = (a7d) this.b;
                sc1 sc1Var = a7dVar.b;
                if (sc1Var != null) {
                    sc1Var.b();
                }
                long c3 = mc1.c();
                boolean a = sc1.a(VoIPService.getSharedInstance());
                if (c3 != a7dVar.c || a != a7dVar.d) {
                    a7dVar.c = c3;
                    a7dVar.d = a;
                    lu8 lu8Var = a7dVar.a;
                    if (lu8Var != null) {
                        lu8Var.e();
                    }
                }
                cn.h3(this, 500L);
                return;
            case 17:
                ycd ycdVar = (ycd) this.b;
                if (ycdVar.a == null || ycdVar.e == null) {
                    return;
                }
                ycdVar.p1();
                if (ycdVar.s) {
                    ycdVar.a.postOnAnimation(this);
                    return;
                }
                return;
            case 18:
                edd eddVar = (edd) this.b;
                ndd nddVar = eddVar.K;
                if (eddVar.e0) {
                    long nanoTime = System.nanoTime();
                    if (nddVar.a) {
                        if (nddVar.j == 0) {
                            nddVar.j = nanoTime;
                        } else {
                            float min2 = Math.min(0.1f, Math.max(0.0f, (nanoTime - r11) * 1.0E-9f));
                            nddVar.j = nanoTime;
                            if (nddVar.i - nddVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min2) / 1.0f));
                                float f7 = nddVar.d;
                                nddVar.d = pl4.z(nddVar.b, f7, exp, f7);
                                float f8 = nddVar.e;
                                nddVar.e = pl4.z(nddVar.c, f8, exp, f8);
                            }
                        }
                    }
                    eddVar.O = nddVar.a ? bxb.z(nddVar.b, nddVar.d, 15.0f, -15.0f) : 0.0f;
                    float c4 = edd.c((nddVar.a ? bxb.z(nddVar.c, nddVar.e, 15.0f, -15.0f) : 0.0f) * 1.5f, -15.0f, 15.0f);
                    float f9 = eddVar.P;
                    float z4 = pl4.z(eddVar.O, f9, 1.0f, f9);
                    eddVar.P = z4;
                    float f10 = eddVar.Q;
                    float z5 = pl4.z(c4, f10, 1.0f, f10);
                    eddVar.Q = z5;
                    float f11 = eddVar.i0;
                    eddVar.b((z4 * f11) + eddVar.R + eddVar.h0, (z5 * f11) + eddVar.S);
                    eddVar.postOnAnimation(this);
                    return;
                }
                return;
            case 19:
                dmd dmdVar = (dmd) this.b;
                qh7 qh7Var = dmdVar.n;
                if (qh7Var == null || dmdVar.getParentActivity() == null || dmdVar.s == null) {
                    return;
                }
                i = ((e) dmdVar).currentAccount;
                cq7.w1(i).V4(6, 0, qh7.E0(qh7Var.k), 0L, null);
                cn.h3(dmdVar.s, 25000L);
                return;
            case 20:
                if (gnd.h.remove(this)) {
                    cn.r(this);
                    ((vo1) this.b).run();
                    return;
                }
                return;
            case 21:
                usd usdVar = (usd) this.b;
                ac5 ac5Var = usdVar.d;
                Context context = usdVar.c;
                ac5Var.getClass();
                if (uc5.a.getAndSet(true)) {
                    return;
                }
                try {
                    NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                    if (notificationManager != null) {
                        notificationManager.cancel(10436);
                        return;
                    }
                    return;
                } catch (SecurityException e4) {
                    Log.d("GooglePlayServicesUtil", "Suppressing Security Exception %s in cancelAvailabilityErrorNotifications.", e4);
                    return;
                }
            case 22:
                ((ftd) this.b).a();
                return;
            case 23:
                vb5 vb5Var = ((ftd) ((kkd) this.b).b).b;
                vb5Var.d(vb5Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 24:
                ((ttd) this.b).k.b(new tx2(4, null, null));
                return;
            case 25:
                return;
            case 26:
                xud xudVar = (xud) this.b;
                ReentrantLock reentrantLock = xudVar.o;
                reentrantLock.lock();
                try {
                    xudVar.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 27:
                a();
                return;
            case 28:
                if (((TaskCompletionSource) this.b).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            default:
                f1e f1eVar = (f1e) this.b;
                synchronized (f1e.i) {
                    if (f1eVar.d()) {
                        f1eVar.f(15);
                        return;
                    }
                    return;
                }
        }
    }

    public /* synthetic */ l2b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public l2b(qud qudVar, re reVar) {
        this.a = (byte) 25;
        this.b = reVar;
    }
}
