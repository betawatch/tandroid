// default package

import android.app.NotificationManager;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e2b implements Runnable {
    public final /* synthetic */ byte a;
    public final Object b;

    public e2b(tcf tcfVar) {
        this.a = (byte) 24;
        Objects.requireNonNull(tcfVar);
        this.b = tcfVar;
    }

    private final void a() {
        ute uteVar = (ute) this.b;
        synchronized (uteVar.a) {
            if (uteVar.b()) {
                Log.e("WakeLock", String.valueOf(uteVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                uteVar.d();
                if (uteVar.b()) {
                    uteVar.c = 1;
                    uteVar.e();
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [m82] */
    @Override // java.lang.Runnable
    public final void run() {
        gqb gqbVar;
        yob yobVar;
        e9 e9Var;
        dd8 dd8Var;
        qs8 qs8Var;
        int i;
        hqb hqbVar = null;
        char c = 1;
        final byte b = 0;
        switch (this.a) {
            case 0:
                ShutterButton shutterButton = (ShutterButton) this.b;
                f2b f2bVar = shutterButton.e;
                if (f2bVar != null) {
                    final n82 n82Var = (n82) f2bVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = n82Var.e;
                    s42 s42Var = chatAttachAlertPhotoLayout.d;
                    y82 y82Var = chatAttachAlertPhotoLayout.j0;
                    byte b2 = s42Var.c2;
                    e eVar = s42Var.n1;
                    if ((b2 == 2 || (eVar instanceof qx1)) && !chatAttachAlertPhotoLayout.H0 && !s42Var.Z0 && chatAttachAlertPhotoLayout.h0 != null && !s42Var.K0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.R();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.L0) {
                                uwb.v(null, 2131749197, new w51(chatAttachAlertPhotoLayout.h0, n82Var.c), null);
                            } else {
                                if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
                                    for (int i2 = 0; i2 < 2; i2++) {
                                        chatAttachAlertPhotoLayout.k0[i2].animate().alpha(0.0f).translationX(an.M(30.0f)).setDuration(150L).setInterpolator(c93.f).start();
                                    }
                                    ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.G0.animate().alpha(0.0f).translationX(-an.M(30.0f)).setDuration(150L);
                                    c93 c93Var = c93.f;
                                    duration.setInterpolator(c93Var).start();
                                    chatAttachAlertPhotoLayout.F0.animate().alpha(0.0f).setDuration(150L).setInterpolator(c93Var).start();
                                    e eVar2 = s42Var.n1;
                                    n82Var.a = an.t0((eVar2 instanceof qx1) && ((qx1) eVar2).B());
                                    an.W3(y82Var, true);
                                    y82Var.setText(an.h0(0, true, false));
                                    chatAttachAlertPhotoLayout.v0 = 0;
                                    chatAttachAlertPhotoLayout.w0 = new Runnable() { // from class: m82
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b;
                                            n82 n82Var2 = n82Var;
                                            switch (b3) {
                                                case 0:
                                                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = n82Var2.e;
                                                    if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                        int i3 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                        chatAttachAlertPhotoLayout2.v0 = i3;
                                                        chatAttachAlertPhotoLayout2.j0.setText(an.h0(i3, true, false));
                                                        an.i3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    an.i3(n82Var2.e.w0, 1000L);
                                                    break;
                                            }
                                        }
                                    };
                                    an.h2(eVar.getParentActivity());
                                    CameraController cameraController = CameraController.getInstance();
                                    Object cameraSessionObject = chatAttachAlertPhotoLayout.h0.getCameraSessionObject();
                                    File file = n82Var.a;
                                    boolean z = s42Var.c2 != 0;
                                    te1 te1Var = new te1((Object) n82Var, (byte) 18);
                                    final char c2 = c == true ? 1 : 0;
                                    cameraController.recordVideo(cameraSessionObject, file, z, te1Var, new Runnable() { // from class: m82
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = c2;
                                            n82 n82Var2 = n82Var;
                                            switch (b3) {
                                                case 0:
                                                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = n82Var2.e;
                                                    if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                        int i3 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                        chatAttachAlertPhotoLayout2.v0 = i3;
                                                        chatAttachAlertPhotoLayout2.j0.setText(an.h0(i3, true, false));
                                                        an.i3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    an.i3(n82Var2.e.w0, 1000L);
                                                    break;
                                            }
                                        }
                                    }, chatAttachAlertPhotoLayout.h0);
                                    chatAttachAlertPhotoLayout.z0.a(g2b.b);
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
                odb odbVar = (odb) this.b;
                try {
                    ndb ndbVar = odbVar.a;
                    if (ndbVar != null) {
                        ndbVar.g();
                        odbVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 2:
                ((fkb) this.b).e0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 3:
                long currentTimeMillis = System.currentTimeMillis();
                jkb jkbVar = (jkb) this.b;
                int[][] iArr = jkbVar.f;
                int[][] iArr2 = jkbVar.e;
                long[][] jArr = jkbVar.d;
                long[][] jArr2 = jkbVar.c;
                RandomAccessFile randomAccessFile = jkbVar.r;
                j06 j06Var = jkbVar.s;
                if (Math.abs(currentTimeMillis - jkbVar.b) < 2000) {
                    return;
                }
                jkbVar.b = currentTimeMillis;
                try {
                    j06Var.b();
                    int i3 = 0;
                    while (true) {
                        int i4 = 7;
                        if (i3 >= 3) {
                            int[][] iArr3 = iArr;
                            for (int i5 = 0; i5 < 3; i5++) {
                                j06Var.write(jkbVar.k(jArr2[i5][7]), 0, 8);
                                j06Var.write(jkbVar.k(jArr[i5][7]), 0, 8);
                                j06Var.write(jkbVar.j(iArr2[i5][7]), 0, 4);
                                j06Var.write(jkbVar.j(iArr3[i5][7]), 0, 4);
                            }
                            randomAccessFile.seek(0L);
                            randomAccessFile.write(j06Var.a, 0, j06Var.b);
                            randomAccessFile.getFD().sync();
                            return;
                        }
                        int i6 = 0;
                        while (i6 < i4) {
                            int[][] iArr4 = iArr;
                            j06Var.write(jkbVar.k(jArr2[i3][i6]), 0, 8);
                            j06Var.write(jkbVar.k(jArr[i3][i6]), 0, 8);
                            j06Var.write(jkbVar.j(iArr2[i3][i6]), 0, 4);
                            j06Var.write(jkbVar.j(iArr4[i3][i6]), 0, 4);
                            i6++;
                            i4 = i4;
                            iArr = iArr4;
                        }
                        j06Var.write(jkbVar.j(jkbVar.n[i3]), 0, 4);
                        j06Var.write(jkbVar.k(jkbVar.h[i3]), 0, 8);
                        i3++;
                        iArr = iArr;
                    }
                } catch (Exception unused) {
                    return;
                }
            case 4:
                ilb ilbVar = (ilb) this.b;
                View view = ilbVar.s;
                if (view == null) {
                    ilbVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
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
                ((wub) this.b).P0 = false;
                return;
            case 6:
                jpb jpbVar = (jpb) this.b;
                jpbVar.b = false;
                jpbVar.invalidate();
                return;
            case 7:
                kqb kqbVar = (kqb) this.b;
                TreeMap treeMap = kqbVar.t;
                if (kqbVar.i || (gqbVar = kqbVar.y) == null || kqbVar.m < 0) {
                    return;
                }
                int b3 = kqb.b(gqbVar.get());
                boolean z2 = kqbVar.n;
                int i7 = kqbVar.m;
                if (!z2 ? i7 < b3 || i7 > Math.max(0, kqbVar.d) + b3 : i7 != b3) {
                    an.i3(this, 100L);
                    return;
                }
                lk4.b("Dictation: captions: chunk " + kqbVar.m + " dropped, the video is in " + b3);
                AtomicBoolean atomicBoolean = kqbVar.o;
                if (atomicBoolean != null) {
                    atomicBoolean.set(true);
                    kqbVar.o = null;
                    return;
                }
                if (kqbVar.n || (yobVar = kqbVar.I) == null) {
                    an.i3(this, 100L);
                    return;
                }
                yobVar.run();
                kqbVar.I = null;
                bqb bqbVar = (bqb) treeMap.get(Integer.valueOf(kqbVar.m));
                if (bqbVar != null && !bqbVar.c) {
                    treeMap.remove(Integer.valueOf(kqbVar.m));
                }
                kqbVar.m = -1;
                kqbVar.A = false;
                kqbVar.q();
                kqbVar.o();
                return;
            case 8:
                ((ThemeEditorView) this.b).a = false;
                try {
                    fqd.k();
                    fqd.n();
                    fqd.p();
                    fqd.j(false, false);
                    hrd.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity != null) {
                        launchActivity.c0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
            case 9:
                qud qudVar = (qud) this.b;
                View view2 = qudVar.a;
                if (qudVar.j) {
                    float e3 = qudVar.e();
                    if (!qudVar.d || e3 == 0.0f) {
                        qudVar.j = false;
                        return;
                    }
                    float min = Math.min(r4 - qudVar.k, 32L) / 1000.0f;
                    qudVar.k = SystemClock.uptimeMillis();
                    float f = qudVar.f;
                    float i8 = Utilities.i(wr1.f(e3, 1.0f, min, f), 0.0f, 1.0f - qudVar.e);
                    qudVar.f = i8;
                    float f2 = i8 - f;
                    if (f2 != 0.0f) {
                        qudVar.q = f;
                        tjd tjdVar = qudVar.b;
                        float f3 = (-f2) * qudVar.c.c * qudVar.i;
                        switch (tjdVar.a) {
                            case 5:
                                bvd bvdVar = (bvd) tjdVar.b;
                                float f4 = bvdVar.k1;
                                qud qudVar2 = bvdVar.z1;
                                bvdVar.b(f4, f3 / qudVar2.a(), true);
                                bvdVar.j();
                                if (qudVar2.d && bvdVar.q(bvdVar.l1)) {
                                    qudVar2.d(bvdVar.D1, true);
                                }
                                bvdVar.y();
                                break;
                            default:
                                ile ileVar = (ile) tjdVar.b;
                                ileVar.b(ileVar.y);
                                ileVar.f();
                                ileVar.O.d(ileVar.e(), true);
                                ileVar.m();
                                break;
                        }
                        qudVar.q = Float.NaN;
                    }
                    if (qudVar.f == f) {
                        qudVar.j = false;
                        return;
                    } else {
                        view2.invalidate();
                        view2.postOnAnimation(this);
                        return;
                    }
                }
                return;
            case 10:
                rzd rzdVar = (rzd) this.b;
                rzdVar.J.setVisibility(0);
                rzdVar.J.setAlpha(0.0f);
                rzdVar.J.animate().alpha(1.0f).start();
                return;
            case 11:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView == null || (e9Var = actionMenuView.N) == null) {
                    return;
                }
                e9Var.l();
                return;
            case 12:
                uee ueeVar = (uee) this.b;
                String str = ueeVar.h2;
                if (str != null) {
                    if (ueeVar.p2 >= 0) {
                        ConnectionsManager.getInstance(ueeVar.a).cancelRequest(ueeVar.p2, true);
                        ueeVar.p2 = -1;
                    }
                    g0d g0dVar = new g0d();
                    g0dVar.q = str;
                    ueeVar.p2 = ConnectionsManager.getInstance(ueeVar.a).sendRequest(g0dVar, new sia(ueeVar, (byte) 22));
                    return;
                }
                return;
            case 13:
                eke ekeVar = (eke) this.b;
                if (ekeVar.d && (dd8Var = ekeVar.f) != null && dd8Var.isAttachedToWindow()) {
                    ekeVar.k();
                    PhotoViewer photoViewer = ekeVar.a.a;
                    cke ckeVar = photoViewer.J2;
                    long S = ckeVar != null ? ckeVar.S() : 0L;
                    kqb kqbVar2 = ekeVar.b;
                    if (kqbVar2 != null) {
                        kqbVar2.m(S);
                    }
                    if (ekeVar.g != null) {
                        int i9 = 0;
                        while (true) {
                            if (i9 < ekeVar.g.size()) {
                                hqb hqbVar2 = (hqb) ekeVar.g.get(i9);
                                if (S < hqbVar2.a || S >= hqbVar2.b) {
                                    i9++;
                                } else {
                                    hqbVar = hqbVar2;
                                }
                            }
                        }
                    }
                    boolean z3 = (hqbVar == null || TextUtils.isEmpty(hqbVar.c)) ? false : true;
                    if (z3) {
                        if (hqbVar != ekeVar.h || !TextUtils.equals(hqbVar.c, ekeVar.f.getText())) {
                            ekeVar.h = hqbVar;
                            ekeVar.f.setText(hqbVar.c);
                        }
                        ekeVar.f.setSpokenWords(hqbVar.d);
                        ekeVar.f.B(S);
                    }
                    if (z3 != ekeVar.i) {
                        ekeVar.i = z3;
                        ekeVar.f.animate().cancel();
                        ekeVar.f.animate().alpha(z3 ? 1.0f : 0.0f).setDuration(z3 ? 120L : 180L).start();
                    }
                    float height = (photoViewer.i0.getHeight() - photoViewer.w2.bottom) - an.M(8.0f);
                    et8 et8Var = photoViewer.l3;
                    if (et8Var != null && et8Var.getVisibility() == 0) {
                        height = an.V1(height, Math.min(height, photoViewer.l3.getY()), Utilities.i(photoViewer.l3.getAlpha(), 1.0f, 0.0f));
                    }
                    cs8 cs8Var = photoViewer.X1;
                    if (cs8Var != null && photoViewer.d2 != null && cs8Var.getVisibility() == 0 && (qs8Var = photoViewer.U1) != null && qs8Var.getVisibility() == 0) {
                        height = an.V1(height, Math.min(height, photoViewer.U1.getTranslationY() + ((photoViewer.X1.getY() + photoViewer.d2.getTop()) - photoViewer.X1.getScrollY())), Utilities.i(photoViewer.X1.getAlpha(), 1.0f, 0.0f));
                    }
                    for (int i10 = 0; i10 < photoViewer.i0.getChildCount(); i10++) {
                        View childAt = photoViewer.i0.getChildAt(i10);
                        if (childAt instanceof ViewGroup) {
                            ViewGroup viewGroup = (ViewGroup) childAt;
                            if (viewGroup.getChildCount() > 0) {
                                View childAt2 = viewGroup.getChildAt(0);
                                if ((childAt2 instanceof t41) && !((t41) childAt2).top && childAt2.getVisibility() == 0 && childAt2.getHeight() > 0) {
                                    float y = childAt2.getY() + childAt.getY();
                                    if (y < photoViewer.i0.getHeight()) {
                                        height = Math.min(height, y);
                                    }
                                }
                            }
                        }
                    }
                    float M = (height - an.M(8.0f)) - photoViewer.i0.getHeight();
                    if (ekeVar.f.getTranslationY() != M) {
                        ekeVar.f.setTranslationY(M);
                    }
                    ekeVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 14:
                ane aneVar = (ane) this.b;
                aneVar.setScrollState(0);
                aneVar.s();
                return;
            case 15:
                pne pneVar = (pne) this.b;
                if (pneVar.N) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f5 = (elapsedRealtime / 200.0f) + pneVar.j0;
                    pneVar.j0 = f5;
                    pneVar.setAnimationIdicatorProgress(pneVar.e0.getInterpolation(f5));
                    float f6 = pneVar.j0;
                    if (f6 > 1.0f) {
                        pneVar.j0 = 1.0f;
                        f6 = 1.0f;
                    }
                    if (f6 < 1.0f) {
                        an.h3(pneVar.m0);
                        return;
                    }
                    pneVar.N = false;
                    pneVar.setEnabled(true);
                    one oneVar = pneVar.H;
                    if (oneVar != null) {
                        oneVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                eqe eqeVar = (eqe) this.b;
                nc1 nc1Var = eqeVar.b;
                if (nc1Var != null) {
                    nc1Var.b();
                }
                long c3 = hc1.c();
                boolean a = nc1.a(VoIPService.getSharedInstance());
                if (c3 != eqeVar.c || a != eqeVar.d) {
                    eqeVar.c = c3;
                    eqeVar.d = a;
                    hu8 hu8Var = eqeVar.a;
                    if (hu8Var != null) {
                        hu8Var.e();
                    }
                }
                an.i3(this, 500L);
                return;
            case 17:
                bwe bweVar = (bwe) this.b;
                if (bweVar.a == null || bweVar.e == null) {
                    return;
                }
                bweVar.p1();
                if (bweVar.s) {
                    bweVar.a.postOnAnimation(this);
                    return;
                }
                return;
            case 18:
                hwe hweVar = (hwe) this.b;
                qwe qweVar = hweVar.K;
                if (hweVar.e0) {
                    long nanoTime = System.nanoTime();
                    if (qweVar.a) {
                        if (qweVar.j == 0) {
                            qweVar.j = nanoTime;
                        } else {
                            float min2 = Math.min(0.1f, Math.max(0.0f, (nanoTime - r11) * 1.0E-9f));
                            qweVar.j = nanoTime;
                            if (qweVar.i - qweVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min2) / 1.0f));
                                float f7 = qweVar.d;
                                qweVar.d = jl4.z(qweVar.b, f7, exp, f7);
                                float f8 = qweVar.e;
                                qweVar.e = jl4.z(qweVar.c, f8, exp, f8);
                            }
                        }
                    }
                    hweVar.O = qweVar.a ? uwb.z(qweVar.b, qweVar.d, 15.0f, -15.0f) : 0.0f;
                    float c4 = hwe.c((qweVar.a ? uwb.z(qweVar.c, qweVar.e, 15.0f, -15.0f) : 0.0f) * 1.5f, -15.0f, 15.0f);
                    float f9 = hweVar.P;
                    float z4 = jl4.z(hweVar.O, f9, 1.0f, f9);
                    hweVar.P = z4;
                    float f10 = hweVar.Q;
                    float z5 = jl4.z(c4, f10, 1.0f, f10);
                    hweVar.Q = z5;
                    float f11 = hweVar.i0;
                    hweVar.b((z4 * f11) + hweVar.R + hweVar.h0, (z5 * f11) + hweVar.S);
                    hweVar.postOnAnimation(this);
                    return;
                }
                return;
            case 19:
                c5f c5fVar = (c5f) this.b;
                hh7 hh7Var = c5fVar.n;
                if (hh7Var == null || c5fVar.getParentActivity() == null || c5fVar.s == null) {
                    return;
                }
                i = ((e) c5fVar).currentAccount;
                wp7.w1(i).W4(6, 0, hh7.E0(hh7Var.k), 0L, null);
                an.i3(c5fVar.s, 25000L);
                return;
            case 20:
                if (g6f.h.remove(this)) {
                    an.r(this);
                    ((qo1) this.b).run();
                    return;
                }
                return;
            case 21:
                ubf ubfVar = (ubf) this.b;
                wb5 wb5Var = ubfVar.d;
                Context context = ubfVar.c;
                wb5Var.getClass();
                if (qc5.a.getAndSet(true)) {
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
                ((fcf) this.b).a();
                return;
            case 23:
                rb5 rb5Var = ((fcf) ((d79) this.b).b).b;
                rb5Var.d(rb5Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 24:
                ((tcf) this.b).k.b(new mx2(4, null, null));
                return;
            case 25:
                return;
            case 26:
                xdf xdfVar = (xdf) this.b;
                ReentrantLock reentrantLock = xdfVar.o;
                reentrantLock.lock();
                try {
                    xdfVar.j();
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
                gkf gkfVar = (gkf) this.b;
                synchronized (gkf.i) {
                    if (gkfVar.d()) {
                        gkfVar.f(15);
                        return;
                    }
                    return;
                }
        }
    }

    public /* synthetic */ e2b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public e2b(qdf qdfVar, re reVar) {
        this.a = (byte) 25;
        this.b = reVar;
    }
}
