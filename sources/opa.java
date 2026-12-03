// default package

import android.app.NotificationManager;
import android.content.Context;
import android.graphics.RectF;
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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class opa implements Runnable {
    public final /* synthetic */ byte a;
    public final Object b;

    public opa(qdd qddVar) {
        this.a = (byte) 24;
        Objects.requireNonNull(qddVar);
        this.b = qddVar;
    }

    private final void a() {
        suc sucVar = (suc) this.b;
        synchronized (sucVar.a) {
            if (sucVar.b()) {
                Log.e("WakeLock", String.valueOf(sucVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                sucVar.d();
                if (sucVar.b()) {
                    sucVar.c = 1;
                    sucVar.e();
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [p62] */
    @Override // java.lang.Runnable
    public final void run() {
        b9 b9Var;
        m28 m28Var;
        yh8 yh8Var;
        int i;
        hdb hdbVar = null;
        char c = 1;
        final byte b = 0;
        switch (this.a) {
            case 0:
                ppa ppaVar = (ppa) this.b;
                RectF rectF = ppaVar.s;
                ppaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                ol.e3(ppaVar.G, 1000L);
                return;
            case 1:
                ShutterButton shutterButton = (ShutterButton) this.b;
                gqa gqaVar = shutterButton.e;
                if (gqaVar != null) {
                    final q62 q62Var = (q62) gqaVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = q62Var.e;
                    w22 w22Var = chatAttachAlertPhotoLayout.d;
                    a72 a72Var = chatAttachAlertPhotoLayout.g0;
                    byte b2 = w22Var.Z1;
                    e eVar = w22Var.k1;
                    if ((b2 == 2 || (eVar instanceof bw1)) && !chatAttachAlertPhotoLayout.E0 && !w22Var.W0 && chatAttachAlertPhotoLayout.e0 != null && !w22Var.H0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.Q();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.I0) {
                                ttb.x(null, 2131749301, new b41(chatAttachAlertPhotoLayout.e0, q62Var.c), null);
                            } else {
                                if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
                                    for (int i2 = 0; i2 < 2; i2++) {
                                        chatAttachAlertPhotoLayout.h0[i2].animate().alpha(0.0f).translationX(ol.M(30.0f)).setDuration(150L).setInterpolator(j63.f).start();
                                    }
                                    ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.D0.animate().alpha(0.0f).translationX(-ol.M(30.0f)).setDuration(150L);
                                    j63 j63Var = j63.f;
                                    duration.setInterpolator(j63Var).start();
                                    chatAttachAlertPhotoLayout.C0.animate().alpha(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                                    e eVar2 = w22Var.k1;
                                    q62Var.a = ol.t0((eVar2 instanceof bw1) && ((bw1) eVar2).y());
                                    ol.S3(a72Var, true);
                                    a72Var.setText(ol.h0(0, true, false));
                                    chatAttachAlertPhotoLayout.s0 = 0;
                                    chatAttachAlertPhotoLayout.t0 = new Runnable() { // from class: p62
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b;
                                            q62 q62Var2 = q62Var;
                                            switch (b3) {
                                                case 0:
                                                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = q62Var2.e;
                                                    if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                        int i3 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                        chatAttachAlertPhotoLayout2.s0 = i3;
                                                        chatAttachAlertPhotoLayout2.g0.setText(ol.h0(i3, true, false));
                                                        ol.e3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    ol.e3(q62Var2.e.t0, 1000L);
                                                    break;
                                            }
                                        }
                                    };
                                    ol.e2(eVar.getParentActivity());
                                    CameraController cameraController = CameraController.getInstance();
                                    Object cameraSessionObject = chatAttachAlertPhotoLayout.e0.getCameraSessionObject();
                                    File file = q62Var.a;
                                    boolean z = w22Var.Z1 != 0;
                                    re1 re1Var = new re1((Object) q62Var, (byte) 17);
                                    final char c2 = c == true ? 1 : 0;
                                    cameraController.recordVideo(cameraSessionObject, file, z, re1Var, new Runnable() { // from class: p62
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = c2;
                                            q62 q62Var2 = q62Var;
                                            switch (b3) {
                                                case 0:
                                                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = q62Var2.e;
                                                    if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                        int i3 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                        chatAttachAlertPhotoLayout2.s0 = i3;
                                                        chatAttachAlertPhotoLayout2.g0.setText(ol.h0(i3, true, false));
                                                        ol.e3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    ol.e3(q62Var2.e.t0, 1000L);
                                                    break;
                                            }
                                        }
                                    }, chatAttachAlertPhotoLayout.e0);
                                    chatAttachAlertPhotoLayout.w0.a(hqa.b);
                                    chatAttachAlertPhotoLayout.e0.runHaptic();
                                    return;
                                }
                                chatAttachAlertPhotoLayout.c1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            }
                        }
                    }
                    shutterButton.w = false;
                    return;
                }
                return;
            case 2:
                System.currentTimeMillis();
                throw null;
            case 3:
                w0b w0bVar = (w0b) this.b;
                try {
                    v0b v0bVar = w0bVar.a;
                    if (v0bVar != null) {
                        v0bVar.g();
                        w0bVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 4:
                ((o7b) this.b).b0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 5:
                long currentTimeMillis = System.currentTimeMillis();
                s7b s7bVar = (s7b) this.b;
                int[][] iArr = s7bVar.f;
                int[][] iArr2 = s7bVar.e;
                long[][] jArr = s7bVar.d;
                long[][] jArr2 = s7bVar.c;
                RandomAccessFile randomAccessFile = s7bVar.r;
                zr5 zr5Var = s7bVar.s;
                if (Math.abs(currentTimeMillis - s7bVar.b) < 2000) {
                    return;
                }
                s7bVar.b = currentTimeMillis;
                try {
                    zr5Var.b();
                    int i3 = 0;
                    while (true) {
                        int i4 = 7;
                        if (i3 >= 3) {
                            int[][] iArr3 = iArr;
                            for (int i5 = 0; i5 < 3; i5++) {
                                zr5Var.write(s7bVar.k(jArr2[i5][7]), 0, 8);
                                zr5Var.write(s7bVar.k(jArr[i5][7]), 0, 8);
                                zr5Var.write(s7bVar.j(iArr2[i5][7]), 0, 4);
                                zr5Var.write(s7bVar.j(iArr3[i5][7]), 0, 4);
                            }
                            randomAccessFile.seek(0L);
                            randomAccessFile.write(zr5Var.a, 0, zr5Var.b);
                            randomAccessFile.getFD().sync();
                            return;
                        }
                        int i6 = 0;
                        while (i6 < i4) {
                            int[][] iArr4 = iArr;
                            zr5Var.write(s7bVar.k(jArr2[i3][i6]), 0, 8);
                            zr5Var.write(s7bVar.k(jArr[i3][i6]), 0, 8);
                            zr5Var.write(s7bVar.j(iArr2[i3][i6]), 0, 4);
                            zr5Var.write(s7bVar.j(iArr4[i3][i6]), 0, 4);
                            i6++;
                            i4 = i4;
                            iArr = iArr4;
                        }
                        zr5Var.write(s7bVar.j(s7bVar.n[i3]), 0, 4);
                        zr5Var.write(s7bVar.k(s7bVar.h[i3]), 0, 8);
                        i3++;
                        iArr = iArr;
                    }
                } catch (Exception unused) {
                    return;
                }
            case 6:
                s8b s8bVar = (s8b) this.b;
                View view = s8bVar.s;
                if (view == null) {
                    s8bVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    return;
                }
                if (view.getVisibility() != 0) {
                    view.setVisibility(0);
                    view.setAlpha(0.0f);
                }
                view.animate().setListener(null).cancel();
                view.animate().alpha(1.0f).setDuration(150L).start();
                return;
            case 7:
                ((whb) this.b).M0 = false;
                return;
            case 8:
                scb scbVar = (scb) this.b;
                scbVar.b = false;
                scbVar.invalidate();
                return;
            case 9:
                ((ThemeEditorView) this.b).a = false;
                try {
                    wtb.k();
                    wtb.n();
                    wtb.p();
                    wtb.j(false, false);
                    uub.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity != null) {
                        launchActivity.b0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
            case 10:
                z2c z2cVar = (z2c) this.b;
                z2cVar.G.setVisibility(0);
                z2cVar.G.setAlpha(0.0f);
                z2cVar.G.animate().alpha(1.0f).start();
                return;
            case 11:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView == null || (b9Var = actionMenuView.K) == null) {
                    return;
                }
                b9Var.l();
                return;
            case 12:
                shc shcVar = (shc) this.b;
                String str = shcVar.e2;
                if (str != null) {
                    if (shcVar.m2 >= 0) {
                        ConnectionsManager.getInstance(shcVar.a).cancelRequest(shcVar.m2, true);
                        shcVar.m2 = -1;
                    }
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    shcVar.m2 = ConnectionsManager.getInstance(shcVar.a).sendRequest(tL_contacts_search, new hv9(shcVar, (byte) 22));
                    return;
                }
                return;
            case 13:
                mlc mlcVar = (mlc) this.b;
                if (mlcVar.d && (m28Var = mlcVar.f) != null && m28Var.isAttachedToWindow()) {
                    PhotoViewer photoViewer = mlcVar.a.a;
                    llc llcVar = photoViewer.G2;
                    long S = llcVar != null ? llcVar.S() : 0L;
                    kdb kdbVar = mlcVar.b;
                    if (kdbVar != null && kdbVar.o && !kdbVar.h && !kdbVar.e(kdb.a(S))) {
                        kdbVar.f();
                    }
                    if (mlcVar.g != null) {
                        int i7 = 0;
                        while (true) {
                            if (i7 < mlcVar.g.size()) {
                                hdb hdbVar2 = (hdb) mlcVar.g.get(i7);
                                if (S < hdbVar2.a || S >= hdbVar2.b) {
                                    i7++;
                                } else {
                                    hdbVar = hdbVar2;
                                }
                            }
                        }
                    }
                    boolean z2 = (hdbVar == null || TextUtils.isEmpty(hdbVar.c)) ? false : true;
                    if (z2) {
                        if (hdbVar != mlcVar.h || !TextUtils.equals(hdbVar.c, mlcVar.f.getText())) {
                            mlcVar.h = hdbVar;
                            mlcVar.f.setText(hdbVar.c);
                        }
                        mlcVar.f.setSpokenWords(hdbVar.d);
                        mlcVar.f.B(S);
                    }
                    if (z2 != mlcVar.i) {
                        mlcVar.i = z2;
                        mlcVar.f.animate().cancel();
                        mlcVar.f.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(z2 ? 120L : 180L).start();
                    }
                    float height = (photoViewer.f0.getHeight() - photoViewer.t2.bottom) - ol.M(8.0f);
                    mi8 mi8Var = photoViewer.i3;
                    if (mi8Var != null && mi8Var.getVisibility() == 0) {
                        height = ol.S1(height, Math.min(height, photoViewer.i3.getY()), Utilities.i(photoViewer.i3.getAlpha(), 1.0f, 0.0f));
                    }
                    kh8 kh8Var = photoViewer.U1;
                    if (kh8Var != null && photoViewer.a2 != null && kh8Var.getVisibility() == 0 && (yh8Var = photoViewer.R1) != null && yh8Var.getVisibility() == 0) {
                        height = ol.S1(height, Math.min(height, photoViewer.R1.getTranslationY() + ((photoViewer.U1.getY() + photoViewer.a2.getTop()) - photoViewer.U1.getScrollY())), Utilities.i(photoViewer.U1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - ol.M(8.0f)) - mlcVar.f.getHeight();
                    if (mlcVar.f.getTranslationY() != M) {
                        mlcVar.f.setTranslationY(M);
                    }
                    mlcVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 14:
                foc focVar = (foc) this.b;
                focVar.setScrollState(0);
                focVar.s();
                return;
            case 15:
                uoc uocVar = (uoc) this.b;
                if (uocVar.K) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f = (elapsedRealtime / 200.0f) + uocVar.g0;
                    uocVar.g0 = f;
                    uocVar.setAnimationIdicatorProgress(uocVar.b0.getInterpolation(f));
                    float f2 = uocVar.g0;
                    if (f2 > 1.0f) {
                        uocVar.g0 = 1.0f;
                        f2 = 1.0f;
                    }
                    if (f2 < 1.0f) {
                        ol.d3(uocVar.j0);
                        return;
                    }
                    uocVar.K = false;
                    uocVar.setEnabled(true);
                    toc tocVar = uocVar.E;
                    if (tocVar != null) {
                        tocVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                hrc hrcVar = (hrc) this.b;
                qa1 qa1Var = hrcVar.b;
                if (qa1Var != null) {
                    qa1Var.b();
                }
                long c3 = ka1.c();
                boolean a = qa1.a(VoIPService.getSharedInstance());
                if (c3 != hrcVar.c || a != hrcVar.d) {
                    hrcVar.c = c3;
                    hrcVar.d = a;
                    rj8 rj8Var = hrcVar.a;
                    if (rj8Var != null) {
                        rj8Var.e();
                    }
                }
                ol.e3(this, 500L);
                return;
            case 17:
                xwc xwcVar = (xwc) this.b;
                if (xwcVar.a == null || xwcVar.e == null) {
                    return;
                }
                xwcVar.e1();
                if (xwcVar.s) {
                    xwcVar.a.postOnAnimation(this);
                    return;
                }
                return;
            case 18:
                exc excVar = (exc) this.b;
                nxc nxcVar = excVar.H;
                if (excVar.b0) {
                    long nanoTime = System.nanoTime();
                    if (nxcVar.a) {
                        if (nxcVar.j == 0) {
                            nxcVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, (nanoTime - r9) * 1.0E-9f));
                            nxcVar.j = nanoTime;
                            if (nxcVar.i - nxcVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f3 = nxcVar.d;
                                nxcVar.d = ig4.A(nxcVar.b, f3, exp, f3);
                                float f4 = nxcVar.e;
                                nxcVar.e = ig4.A(nxcVar.c, f4, exp, f4);
                            }
                        }
                    }
                    excVar.L = nxcVar.a ? Math.max(-15.0f, Math.min(15.0f, nxcVar.b - nxcVar.d)) : 0.0f;
                    float c4 = exc.c((nxcVar.a ? Math.max(-15.0f, Math.min(15.0f, nxcVar.c - nxcVar.e)) : 0.0f) * 1.5f, -15.0f, 15.0f);
                    float f5 = excVar.M;
                    float A = ig4.A(excVar.L, f5, 1.0f, f5);
                    excVar.M = A;
                    float f6 = excVar.N;
                    float A2 = ig4.A(c4, f6, 1.0f, f6);
                    excVar.N = A2;
                    float f7 = excVar.f0;
                    excVar.b((A * f7) + excVar.O + excVar.e0, (A2 * f7) + excVar.P);
                    excVar.postOnAnimation(this);
                    return;
                }
                return;
            case 19:
                z5d z5dVar = (z5d) this.b;
                s87 s87Var = z5dVar.n;
                if (s87Var == null || z5dVar.getParentActivity() == null || z5dVar.s == null) {
                    return;
                }
                i = ((e) z5dVar).currentAccount;
                yg7.s1(i).O4(6, 0, s87.B0(s87Var.k), 0L, null);
                ol.e3(z5dVar.s, 25000L);
                return;
            case 20:
                if (b7d.h.remove(this)) {
                    ol.r(this);
                    ((in1) this.b).run();
                    return;
                }
                return;
            case 21:
                rcd rcdVar = (rcd) this.b;
                s35 s35Var = rcdVar.d;
                Context context = rcdVar.c;
                s35Var.getClass();
                if (l45.a.getAndSet(true)) {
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
            case 22:
                ((cdd) this.b).a();
                return;
            case 23:
                m35 m35Var = ((cdd) ((xt8) this.b).b).b;
                m35Var.d(m35Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 24:
                ((qdd) this.b).k.b(new ru2(4, null, null));
                return;
            case 25:
                return;
            case 26:
                sed sedVar = (sed) this.b;
                ReentrantLock reentrantLock = sedVar.o;
                reentrantLock.lock();
                try {
                    sedVar.j();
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
                fld fldVar = (fld) this.b;
                synchronized (fld.i) {
                    if (fldVar.d()) {
                        fldVar.f(15);
                        return;
                    }
                    return;
                }
        }
    }

    public /* synthetic */ opa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public opa(ned nedVar, ld ldVar) {
        this.a = (byte) 25;
        this.b = ldVar;
    }
}
