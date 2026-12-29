// default package

import android.app.NotificationManager;
import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import j$.util.Objects;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class oca implements Runnable {
    public final /* synthetic */ byte a;
    public final Object b;

    public oca(m8g m8gVar) {
        this.a = (byte) 28;
        Objects.requireNonNull(m8gVar);
        this.b = m8gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03af  */
    /* JADX WARN: Type inference failed for: r2v24, types: [o62] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        phb phbVar;
        ufb ufbVar;
        c9 c9Var;
        b88 b88Var;
        qhb qhbVar;
        qhb qhbVar2;
        ArrayList arrayList;
        qhb qhbVar3;
        boolean z;
        float height;
        ln8 ln8Var;
        km8 km8Var;
        int i;
        float M;
        ym8 ym8Var;
        int i2;
        byte b = this.a;
        byte b2 = 21;
        char c = 1;
        final byte b3 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                qca qcaVar = (qca) obj;
                String str = qcaVar.h2;
                if (str != null) {
                    qcaVar.W0(qcaVar.l2, str, false);
                    break;
                }
                break;
            case 1:
                yea yeaVar = (yea) obj;
                yeaVar.a();
                RectF rectF = yeaVar.r;
                yeaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                nm.i3(yeaVar.H, 1000L);
                break;
            case 2:
                fpa fpaVar = (fpa) obj;
                fh0 fh0Var = fpaVar.b;
                if (fh0Var == null) {
                    fh0Var = new fh0(fpaVar, (byte) 4);
                    fpaVar.b = fh0Var;
                }
                int i3 = fpaVar.c + 1;
                fpaVar.c = i3;
                fh0Var.b = i3;
                fpaVar.postDelayed(fh0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                break;
            case 3:
                hta htaVar = (hta) obj;
                RectF rectF2 = htaVar.s;
                htaVar.invalidate(((int) rectF2.left) - 5, ((int) rectF2.top) - 5, ((int) rectF2.right) + 5, ((int) rectF2.bottom) + 5);
                nm.i3(htaVar.J, 1000L);
                break;
            case 4:
                ShutterButton shutterButton = (ShutterButton) obj;
                yta ytaVar = shutterButton.e;
                if (ytaVar != null) {
                    final p62 p62Var = (p62) ytaVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = p62Var.e;
                    w22 w22Var = chatAttachAlertPhotoLayout.d;
                    a72 a72Var = chatAttachAlertPhotoLayout.j0;
                    byte b4 = w22Var.c2;
                    e eVar = w22Var.n1;
                    if ((b4 == 2 || (eVar instanceof yv1)) && !chatAttachAlertPhotoLayout.H0 && !w22Var.Z0 && chatAttachAlertPhotoLayout.h0 != null && !w22Var.K0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.R();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.L0) {
                                mob.w(null, 2131749197, new v41(chatAttachAlertPhotoLayout.h0, p62Var.c), null);
                            } else if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
                                for (int i4 = 0; i4 < 2; i4++) {
                                    chatAttachAlertPhotoLayout.k0[i4].animate().alpha(0.0f).translationX(nm.M(30.0f)).setDuration(150L).setInterpolator(i63.f).start();
                                }
                                ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.G0.animate().alpha(0.0f).translationX(-nm.M(30.0f)).setDuration(150L);
                                i63 i63Var = i63.f;
                                duration.setInterpolator(i63Var).start();
                                chatAttachAlertPhotoLayout.F0.animate().alpha(0.0f).setDuration(150L).setInterpolator(i63Var).start();
                                e eVar2 = w22Var.n1;
                                p62Var.a = nm.t0((eVar2 instanceof yv1) && ((yv1) eVar2).C());
                                nm.W3(a72Var, true);
                                a72Var.setText(nm.h0(0, true, false));
                                chatAttachAlertPhotoLayout.v0 = 0;
                                chatAttachAlertPhotoLayout.w0 = new Runnable() { // from class: o62
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b3;
                                        p62 p62Var2 = p62Var;
                                        switch (b5) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = p62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                    int i5 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                    chatAttachAlertPhotoLayout2.v0 = i5;
                                                    chatAttachAlertPhotoLayout2.j0.setText(nm.h0(i5, true, false));
                                                    nm.i3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                    break;
                                                }
                                                break;
                                            default:
                                                nm.i3(p62Var2.e.w0, 1000L);
                                                break;
                                        }
                                    }
                                };
                                nm.h2(eVar.getParentActivity());
                                CameraController cameraController = CameraController.getInstance();
                                Object cameraSessionObject = chatAttachAlertPhotoLayout.h0.getCameraSessionObject();
                                File file = p62Var.a;
                                boolean z2 = w22Var.c2 != 0;
                                md1 md1Var = new md1((Object) p62Var, (byte) 18);
                                final char c2 = c == true ? 1 : 0;
                                cameraController.recordVideo(cameraSessionObject, file, z2, md1Var, new Runnable() { // from class: o62
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = c2;
                                        p62 p62Var2 = p62Var;
                                        switch (b5) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = p62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                    int i5 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                    chatAttachAlertPhotoLayout2.v0 = i5;
                                                    chatAttachAlertPhotoLayout2.j0.setText(nm.h0(i5, true, false));
                                                    nm.i3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                    break;
                                                }
                                                break;
                                            default:
                                                nm.i3(p62Var2.e.w0, 1000L);
                                                break;
                                        }
                                    }
                                }, chatAttachAlertPhotoLayout.h0);
                                chatAttachAlertPhotoLayout.z0.a(zta.b);
                                chatAttachAlertPhotoLayout.h0.runHaptic();
                                break;
                            } else {
                                chatAttachAlertPhotoLayout.l1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            }
                        }
                    }
                    shutterButton.w = false;
                    break;
                }
                break;
            case 5:
                c5b c5bVar = (c5b) obj;
                try {
                    b5b b5bVar = c5bVar.a;
                    if (b5bVar != null) {
                        b5bVar.g();
                        c5bVar.invalidate();
                        break;
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
                break;
            case 6:
                ((sbb) obj).e0.animate().alpha(1.0f).setDuration(230L);
                break;
            case 7:
                long currentTimeMillis = System.currentTimeMillis();
                ubb ubbVar = (ubb) obj;
                int[][] iArr = ubbVar.f;
                int[][] iArr2 = ubbVar.e;
                long[][] jArr = ubbVar.d;
                long[][] jArr2 = ubbVar.c;
                RandomAccessFile randomAccessFile = ubbVar.r;
                xu5 xu5Var = ubbVar.s;
                if (Math.abs(currentTimeMillis - ubbVar.b) >= 2000) {
                    ubbVar.b = currentTimeMillis;
                    try {
                        xu5Var.b();
                        int i5 = 0;
                        while (i5 < 3) {
                            int i6 = 0;
                            while (i6 < 7) {
                                xu5Var.write(ubbVar.k(jArr2[i5][i6]), 0, 8);
                                xu5 xu5Var2 = xu5Var;
                                xu5Var2.write(ubbVar.k(jArr[i5][i6]), 0, 8);
                                xu5Var2.write(ubbVar.j(iArr2[i5][i6]), 0, 4);
                                xu5Var2.write(ubbVar.j(iArr[i5][i6]), 0, 4);
                                i6++;
                                xu5Var = xu5Var2;
                            }
                            xu5 xu5Var3 = xu5Var;
                            xu5Var3.write(ubbVar.j(ubbVar.n[i5]), 0, 4);
                            xu5Var3.write(ubbVar.k(ubbVar.h[i5]), 0, 8);
                            i5++;
                            xu5Var = xu5Var3;
                        }
                        xu5 xu5Var4 = xu5Var;
                        for (int i7 = 0; i7 < 3; i7++) {
                            xu5Var4.write(ubbVar.k(jArr2[i7][7]), 0, 8);
                            xu5Var4.write(ubbVar.k(jArr[i7][7]), 0, 8);
                            xu5Var4.write(ubbVar.j(iArr2[i7][7]), 0, 4);
                            xu5Var4.write(ubbVar.j(iArr[i7][7]), 0, 4);
                        }
                        randomAccessFile.seek(0L);
                        randomAccessFile.write(xu5Var4.a, 0, xu5Var4.b);
                        randomAccessFile.getFD().sync();
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 8:
                scb scbVar = (scb) obj;
                View view = scbVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    break;
                } else {
                    scbVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    break;
                }
            case 9:
                ((bmb) obj).P0 = false;
                break;
            case 10:
                rgb rgbVar = (rgb) obj;
                rgbVar.b = false;
                rgbVar.invalidate();
                break;
            case 11:
                uhb uhbVar = (uhb) obj;
                TreeMap treeMap = uhbVar.t;
                if (!uhbVar.i && (phbVar = uhbVar.y) != null && uhbVar.m >= 0) {
                    int c3 = uhb.c(phbVar.get());
                    boolean z3 = uhbVar.n;
                    int i8 = uhbVar.m;
                    if (!z3 ? i8 < c3 || i8 > Math.max(0, uhbVar.d) + c3 : i8 != c3) {
                        ug4.b("Dictation: captions: chunk " + uhbVar.m + " dropped, the video is in " + c3);
                        AtomicBoolean atomicBoolean = uhbVar.o;
                        if (atomicBoolean != null) {
                            atomicBoolean.set(true);
                            uhbVar.o = null;
                            break;
                        } else if (!uhbVar.n && (ufbVar = uhbVar.I) != null) {
                            ufbVar.run();
                            uhbVar.I = null;
                            khb khbVar = (khb) treeMap.get(Integer.valueOf(uhbVar.m));
                            if (khbVar != null && !khbVar.c) {
                                treeMap.remove(Integer.valueOf(uhbVar.m));
                            }
                            uhbVar.m = -1;
                            uhbVar.A = false;
                            uhbVar.t();
                            uhbVar.q();
                            break;
                        } else {
                            nm.i3(this, 100L);
                            break;
                        }
                    } else {
                        nm.i3(this, 100L);
                        break;
                    }
                }
                break;
            case 12:
                ((ThemeEditorView) obj).a = false;
                try {
                    yle.k();
                    yle.n();
                    yle.p();
                    yle.j(false, false);
                    ane.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity != null) {
                        launchActivity.c0();
                        break;
                    }
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
                break;
            case 13:
                gqe gqeVar = (gqe) obj;
                View view2 = gqeVar.a;
                if (gqeVar.j) {
                    float e3 = gqeVar.e();
                    if (!gqeVar.d || e3 == 0.0f) {
                        gqeVar.j = false;
                        break;
                    } else {
                        float min = Math.min(r4 - gqeVar.k, 32L) / 1000.0f;
                        gqeVar.k = SystemClock.uptimeMillis();
                        float f = gqeVar.f;
                        float i9 = Utilities.i(oq1.f(e3, 1.0f, min, f), 0.0f, 1.0f - gqeVar.e);
                        gqeVar.f = i9;
                        float f2 = i9 - f;
                        if (f2 != 0.0f) {
                            gqeVar.q = f;
                            tlb tlbVar = gqeVar.b;
                            float f3 = (-f2) * gqeVar.c.c * gqeVar.i;
                            switch (tlbVar.a) {
                                case 8:
                                    rqe rqeVar = (rqe) tlbVar.b;
                                    float f4 = rqeVar.k1;
                                    gqe gqeVar2 = rqeVar.z1;
                                    rqeVar.b(f4, f3 / gqeVar2.a(), true);
                                    rqeVar.j();
                                    if (gqeVar2.d && rqeVar.q(rqeVar.l1)) {
                                        gqeVar2.d(rqeVar.D1, true);
                                    }
                                    rqeVar.y();
                                    break;
                                default:
                                    ghf ghfVar = (ghf) tlbVar.b;
                                    ghfVar.b(ghfVar.y);
                                    ghfVar.f();
                                    ghfVar.O.d(ghfVar.e(), true);
                                    ghfVar.m();
                                    break;
                            }
                            gqeVar.q = Float.NaN;
                        }
                        if (gqeVar.f == f) {
                            gqeVar.j = false;
                            break;
                        } else {
                            view2.invalidate();
                            view2.postOnAnimation(this);
                            break;
                        }
                    }
                }
                break;
            case 14:
                eve eveVar = (eve) obj;
                eveVar.J.setVisibility(0);
                eveVar.J.setAlpha(0.0f);
                eveVar.J.animate().alpha(1.0f).start();
                break;
            case 15:
                ActionMenuView actionMenuView = ((Toolbar) obj).a;
                if (actionMenuView != null && (c9Var = actionMenuView.N) != null) {
                    c9Var.l();
                    break;
                }
                break;
            case 16:
                naf nafVar = (naf) obj;
                String str2 = nafVar.h2;
                if (str2 != null) {
                    if (nafVar.p2 >= 0) {
                        ConnectionsManager.getInstance(nafVar.a).cancelRequest(nafVar.p2, true);
                        nafVar.p2 = -1;
                    }
                    mwd mwdVar = new mwd();
                    mwdVar.q = str2;
                    nafVar.p2 = ConnectionsManager.getInstance(nafVar.a).sendRequest(mwdVar, new dra(nafVar, b2));
                    break;
                }
                break;
            case 17:
                bgf bgfVar = (bgf) obj;
                if (bgfVar.d && (b88Var = bgfVar.f) != null && b88Var.isAttachedToWindow()) {
                    bgfVar.p();
                    PhotoViewer photoViewer = bgfVar.a.a;
                    yff yffVar = photoViewer.J2;
                    long S = yffVar != null ? yffVar.S() : 0L;
                    uhb uhbVar2 = bgfVar.b;
                    if (uhbVar2 != null) {
                        uhbVar2.o(S);
                    }
                    if (bgfVar.g != null) {
                        for (int i10 = 0; i10 < bgfVar.g.size(); i10++) {
                            qhbVar = (qhb) bgfVar.g.get(i10);
                            if (S >= qhbVar.a && S < qhbVar.b) {
                                if ((qhbVar != null || TextUtils.isEmpty(qhbVar.c)) && bgfVar.l && (qhbVar2 = bgfVar.h) != null && (arrayList = bgfVar.g) != null && arrayList.contains(qhbVar2)) {
                                    qhbVar3 = bgfVar.h;
                                    if (S >= qhbVar3.a && S - qhbVar3.b < 3000) {
                                        qhbVar = qhbVar3;
                                    }
                                }
                                z = qhbVar == null && !TextUtils.isEmpty(qhbVar.c);
                                if (z) {
                                    if (qhbVar != bgfVar.h || !TextUtils.equals(qhbVar.c, bgfVar.f.getText())) {
                                        bgfVar.h = qhbVar;
                                        bgfVar.f.setText(qhbVar.c);
                                    }
                                    b88 b88Var2 = bgfVar.f;
                                    uhb uhbVar3 = bgfVar.b;
                                    b88Var2.setSpokenWords((uhbVar3 == null || uhbVar3.L == null) ? qhbVar.d : null);
                                    bgfVar.f.B(S);
                                }
                                if (z != bgfVar.l) {
                                    bgfVar.l = z;
                                    bgfVar.f.animate().cancel();
                                    bgfVar.f.animate().alpha(z ? 1.0f : 0.0f).setDuration(z ? 120L : 180L).start();
                                }
                                height = (photoViewer.i0.getHeight() - photoViewer.w2.bottom) - nm.M(8.0f);
                                ln8Var = photoViewer.l3;
                                if (ln8Var != null && ln8Var.getVisibility() == 0) {
                                    height = nm.V1(height, Math.min(height, photoViewer.l3.getY()), Utilities.i(photoViewer.l3.getAlpha(), 1.0f, 0.0f));
                                }
                                km8Var = photoViewer.X1;
                                if (km8Var != null && photoViewer.d2 != null && km8Var.getVisibility() == 0 && (ym8Var = photoViewer.U1) != null && ym8Var.getVisibility() == 0) {
                                    height = nm.V1(height, Math.min(height, photoViewer.U1.getTranslationY() + ((photoViewer.X1.getY() + photoViewer.d2.getTop()) - photoViewer.X1.getScrollY())), Utilities.i(photoViewer.X1.getAlpha(), 1.0f, 0.0f));
                                }
                                for (i = 0; i < photoViewer.i0.getChildCount(); i++) {
                                    View childAt = photoViewer.i0.getChildAt(i);
                                    if (childAt instanceof ViewGroup) {
                                        ViewGroup viewGroup = (ViewGroup) childAt;
                                        if (viewGroup.getChildCount() > 0) {
                                            View childAt2 = viewGroup.getChildAt(0);
                                            if ((childAt2 instanceof t31) && !((t31) childAt2).top && childAt2.getVisibility() == 0 && childAt2.getHeight() > 0) {
                                                float y = childAt2.getY() + childAt.getY();
                                                if (y < photoViewer.i0.getHeight()) {
                                                    height = Math.min(height, y);
                                                }
                                            }
                                        }
                                    }
                                }
                                M = (height - nm.M(8.0f)) - photoViewer.i0.getHeight();
                                if (bgfVar.f.getTranslationY() != M) {
                                    bgfVar.f.setTranslationY(M);
                                }
                                bgfVar.f.postOnAnimation(this);
                                break;
                            }
                        }
                    }
                    qhbVar = null;
                    if (qhbVar != null) {
                    }
                    qhbVar3 = bgfVar.h;
                    if (S >= qhbVar3.a) {
                        qhbVar = qhbVar3;
                    }
                    if (qhbVar == null) {
                    }
                    if (z) {
                    }
                    if (z != bgfVar.l) {
                    }
                    height = (photoViewer.i0.getHeight() - photoViewer.w2.bottom) - nm.M(8.0f);
                    ln8Var = photoViewer.l3;
                    if (ln8Var != null) {
                        height = nm.V1(height, Math.min(height, photoViewer.l3.getY()), Utilities.i(photoViewer.l3.getAlpha(), 1.0f, 0.0f));
                    }
                    km8Var = photoViewer.X1;
                    if (km8Var != null) {
                        height = nm.V1(height, Math.min(height, photoViewer.U1.getTranslationY() + ((photoViewer.X1.getY() + photoViewer.d2.getTop()) - photoViewer.X1.getScrollY())), Utilities.i(photoViewer.X1.getAlpha(), 1.0f, 0.0f));
                    }
                    while (i < photoViewer.i0.getChildCount()) {
                    }
                    M = (height - nm.M(8.0f)) - photoViewer.i0.getHeight();
                    if (bgfVar.f.getTranslationY() != M) {
                    }
                    bgfVar.f.postOnAnimation(this);
                }
                break;
            case 18:
                ajf ajfVar = (ajf) obj;
                ajfVar.setScrollState(0);
                ajfVar.s();
                break;
            case 19:
                pjf pjfVar = (pjf) obj;
                if (pjfVar.N) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f5 = (elapsedRealtime / 200.0f) + pjfVar.j0;
                    pjfVar.j0 = f5;
                    pjfVar.setAnimationIdicatorProgress(pjfVar.e0.getInterpolation(f5));
                    float f6 = pjfVar.j0;
                    if (f6 > 1.0f) {
                        pjfVar.j0 = 1.0f;
                        f6 = 1.0f;
                    }
                    if (f6 < 1.0f) {
                        nm.h3(pjfVar.m0);
                        break;
                    } else {
                        pjfVar.N = false;
                        pjfVar.setEnabled(true);
                        ojf ojfVar = pjfVar.H;
                        if (ojfVar != null) {
                            ojfVar.a(1.0f);
                            break;
                        }
                    }
                }
                break;
            case 20:
                bmf bmfVar = (bmf) obj;
                hb1 hb1Var = bmfVar.b;
                if (hb1Var != null) {
                    hb1Var.b();
                }
                long c4 = ixg.c();
                boolean a = hb1.a(VoIPService.getSharedInstance());
                if (c4 != bmfVar.c || a != bmfVar.d) {
                    bmfVar.c = c4;
                    bmfVar.d = a;
                    po8 po8Var = bmfVar.a;
                    if (po8Var != null) {
                        po8Var.e();
                    }
                }
                nm.i3(this, 500L);
                break;
            case 21:
                wrf wrfVar = (wrf) obj;
                if (wrfVar.a != null && wrfVar.e != null) {
                    wrfVar.p1();
                    if (wrfVar.s) {
                        wrfVar.a.postOnAnimation(this);
                        break;
                    }
                }
                break;
            case 22:
                csf csfVar = (csf) obj;
                lsf lsfVar = csfVar.K;
                if (csfVar.e0) {
                    long nanoTime = System.nanoTime();
                    if (lsfVar.a) {
                        if (lsfVar.j == 0) {
                            lsfVar.j = nanoTime;
                        } else {
                            float min2 = Math.min(0.1f, Math.max(0.0f, (nanoTime - r5) * 1.0E-9f));
                            lsfVar.j = nanoTime;
                            if (lsfVar.i - lsfVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min2) / 1.0f));
                                float f7 = lsfVar.d;
                                lsfVar.d = sh4.z(lsfVar.b, f7, exp, f7);
                                float f8 = lsfVar.e;
                                lsfVar.e = sh4.z(lsfVar.c, f8, exp, f8);
                            }
                        }
                    }
                    csfVar.O = lsfVar.a ? mob.z(lsfVar.b, lsfVar.d, 15.0f, -15.0f) : 0.0f;
                    float c5 = csf.c((lsfVar.a ? mob.z(lsfVar.c, lsfVar.e, 15.0f, -15.0f) : 0.0f) * 1.5f, -15.0f, 15.0f);
                    float f9 = csfVar.P;
                    float z4 = sh4.z(csfVar.O, f9, 1.0f, f9);
                    csfVar.P = z4;
                    float f10 = csfVar.Q;
                    float z5 = sh4.z(c5, f10, 1.0f, f10);
                    csfVar.Q = z5;
                    float f11 = csfVar.i0;
                    csfVar.b((z4 * f11) + csfVar.R + csfVar.h0, (z5 * f11) + csfVar.S);
                    csfVar.postOnAnimation(this);
                    break;
                }
                break;
            case 23:
                w0g w0gVar = (w0g) obj;
                dc7 dc7Var = w0gVar.n;
                if (dc7Var != null && w0gVar.getParentActivity() != null && w0gVar.s != null) {
                    i2 = ((e) w0gVar).currentAccount;
                    mk7.w1(i2).U4(6, 0, dc7.E0(dc7Var.k), 0L, null);
                    nm.i3(w0gVar.s, 25000L);
                    break;
                }
                break;
            case 24:
                if (z1g.h.remove(this)) {
                    nm.r(this);
                    ((hn1) obj).run();
                    break;
                }
                break;
            case 25:
                n7g n7gVar = (n7g) obj;
                w75 w75Var = n7gVar.d;
                Context context = n7gVar.c;
                w75Var.getClass();
                if (!p85.a.getAndSet(true)) {
                    try {
                        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                        if (notificationManager != null) {
                            notificationManager.cancel(10436);
                            break;
                        }
                    } catch (SecurityException e4) {
                        Log.d("GooglePlayServicesUtil", "Suppressing Security Exception %s in cancelAvailabilityErrorNotifications.", e4);
                        return;
                    }
                }
                break;
            case 26:
                ((y7g) obj).a();
                break;
            case 27:
                q75 q75Var = ((y7g) ((h39) obj).b).b;
                q75Var.d(q75Var.getClass().getName().concat(" disconnecting because it was signed out."));
                break;
            case 28:
                ((m8g) obj).k.b(new wu2(4, null, null));
                break;
        }
    }

    public /* synthetic */ oca(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public oca(j9g j9gVar, ne neVar) {
        this.a = (byte) 29;
        this.b = neVar;
    }
}
