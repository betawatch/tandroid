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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uaa implements Runnable {
    public final /* synthetic */ byte a;
    public final Object b;

    public uaa(s4g s4gVar) {
        this.a = (byte) 28;
        Objects.requireNonNull(s4gVar);
        this.b = s4gVar;
    }

    /* JADX WARN: Type inference failed for: r2v24, types: [n62] */
    @Override // java.lang.Runnable
    public final void run() {
        vfb vfbVar;
        oeb oebVar;
        c9 c9Var;
        j68 j68Var;
        gl8 gl8Var;
        int i;
        byte b = this.a;
        byte b2 = 21;
        wfb wfbVar = null;
        char c = 1;
        final byte b3 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                waa waaVar = (waa) obj;
                String str = waaVar.h2;
                if (str != null) {
                    waaVar.W0(waaVar.l2, str, false);
                    break;
                }
                break;
            case 1:
                eda edaVar = (eda) obj;
                edaVar.a();
                RectF rectF = edaVar.r;
                edaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                nm.i3(edaVar.H, 1000L);
                break;
            case 2:
                kna knaVar = (kna) obj;
                fh0 fh0Var = knaVar.b;
                if (fh0Var == null) {
                    fh0Var = new fh0(knaVar, (byte) 4);
                    knaVar.b = fh0Var;
                }
                int i2 = knaVar.c + 1;
                knaVar.c = i2;
                fh0Var.b = i2;
                knaVar.postDelayed(fh0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                break;
            case 3:
                ora oraVar = (ora) obj;
                RectF rectF2 = oraVar.s;
                oraVar.invalidate(((int) rectF2.left) - 5, ((int) rectF2.top) - 5, ((int) rectF2.right) + 5, ((int) rectF2.bottom) + 5);
                nm.i3(oraVar.J, 1000L);
                break;
            case 4:
                ShutterButton shutterButton = (ShutterButton) obj;
                fsa fsaVar = shutterButton.e;
                if (fsaVar != null) {
                    final o62 o62Var = (o62) fsaVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o62Var.e;
                    v22 v22Var = chatAttachAlertPhotoLayout.d;
                    z62 z62Var = chatAttachAlertPhotoLayout.j0;
                    byte b4 = v22Var.c2;
                    e eVar = v22Var.n1;
                    if ((b4 == 2 || (eVar instanceof yv1)) && !chatAttachAlertPhotoLayout.H0 && !v22Var.Z0 && chatAttachAlertPhotoLayout.h0 != null && !v22Var.K0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.R();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.L0) {
                                emb.w(null, 2131749197, new u41(chatAttachAlertPhotoLayout.h0, o62Var.c), null);
                            } else if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
                                for (int i3 = 0; i3 < 2; i3++) {
                                    chatAttachAlertPhotoLayout.k0[i3].animate().alpha(0.0f).translationX(nm.M(30.0f)).setDuration(150L).setInterpolator(h63.f).start();
                                }
                                ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.G0.animate().alpha(0.0f).translationX(-nm.M(30.0f)).setDuration(150L);
                                h63 h63Var = h63.f;
                                duration.setInterpolator(h63Var).start();
                                chatAttachAlertPhotoLayout.F0.animate().alpha(0.0f).setDuration(150L).setInterpolator(h63Var).start();
                                e eVar2 = v22Var.n1;
                                o62Var.a = nm.t0((eVar2 instanceof yv1) && ((yv1) eVar2).C());
                                nm.W3(z62Var, true);
                                z62Var.setText(nm.h0(0, true, false));
                                chatAttachAlertPhotoLayout.v0 = 0;
                                chatAttachAlertPhotoLayout.w0 = new Runnable() { // from class: n62
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b3;
                                        o62 o62Var2 = o62Var;
                                        switch (b5) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = o62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                    int i4 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                    chatAttachAlertPhotoLayout2.v0 = i4;
                                                    chatAttachAlertPhotoLayout2.j0.setText(nm.h0(i4, true, false));
                                                    nm.i3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                    break;
                                                }
                                                break;
                                            default:
                                                nm.i3(o62Var2.e.w0, 1000L);
                                                break;
                                        }
                                    }
                                };
                                nm.h2(eVar.getParentActivity());
                                CameraController cameraController = CameraController.getInstance();
                                Object cameraSessionObject = chatAttachAlertPhotoLayout.h0.getCameraSessionObject();
                                File file = o62Var.a;
                                boolean z = v22Var.c2 != 0;
                                ld1 ld1Var = new ld1((Object) o62Var, (byte) 18);
                                final char c2 = c == true ? 1 : 0;
                                cameraController.recordVideo(cameraSessionObject, file, z, ld1Var, new Runnable() { // from class: n62
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = c2;
                                        o62 o62Var2 = o62Var;
                                        switch (b5) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = o62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                    int i4 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                    chatAttachAlertPhotoLayout2.v0 = i4;
                                                    chatAttachAlertPhotoLayout2.j0.setText(nm.h0(i4, true, false));
                                                    nm.i3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                    break;
                                                }
                                                break;
                                            default:
                                                nm.i3(o62Var2.e.w0, 1000L);
                                                break;
                                        }
                                    }
                                }, chatAttachAlertPhotoLayout.h0);
                                chatAttachAlertPhotoLayout.z0.a(gsa.b);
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
                j3b j3bVar = (j3b) obj;
                try {
                    i3b i3bVar = j3bVar.a;
                    if (i3bVar != null) {
                        i3bVar.g();
                        j3bVar.invalidate();
                        break;
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
                break;
            case 6:
                ((z9b) obj).e0.animate().alpha(1.0f).setDuration(230L);
                break;
            case 7:
                long currentTimeMillis = System.currentTimeMillis();
                bab babVar = (bab) obj;
                int[][] iArr = babVar.f;
                int[][] iArr2 = babVar.e;
                long[][] jArr = babVar.d;
                long[][] jArr2 = babVar.c;
                RandomAccessFile randomAccessFile = babVar.r;
                vu5 vu5Var = babVar.s;
                if (Math.abs(currentTimeMillis - babVar.b) >= 2000) {
                    babVar.b = currentTimeMillis;
                    try {
                        vu5Var.b();
                        int i4 = 0;
                        while (i4 < 3) {
                            int i5 = 0;
                            while (i5 < 7) {
                                vu5Var.write(babVar.k(jArr2[i4][i5]), 0, 8);
                                vu5 vu5Var2 = vu5Var;
                                vu5Var2.write(babVar.k(jArr[i4][i5]), 0, 8);
                                vu5Var2.write(babVar.j(iArr2[i4][i5]), 0, 4);
                                vu5Var2.write(babVar.j(iArr[i4][i5]), 0, 4);
                                i5++;
                                vu5Var = vu5Var2;
                            }
                            vu5 vu5Var3 = vu5Var;
                            vu5Var3.write(babVar.j(babVar.n[i4]), 0, 4);
                            vu5Var3.write(babVar.k(babVar.h[i4]), 0, 8);
                            i4++;
                            vu5Var = vu5Var3;
                        }
                        vu5 vu5Var4 = vu5Var;
                        for (int i6 = 0; i6 < 3; i6++) {
                            vu5Var4.write(babVar.k(jArr2[i6][7]), 0, 8);
                            vu5Var4.write(babVar.k(jArr[i6][7]), 0, 8);
                            vu5Var4.write(babVar.j(iArr2[i6][7]), 0, 4);
                            vu5Var4.write(babVar.j(iArr[i6][7]), 0, 4);
                        }
                        randomAccessFile.seek(0L);
                        randomAccessFile.write(vu5Var4.a, 0, vu5Var4.b);
                        randomAccessFile.getFD().sync();
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 8:
                zab zabVar = (zab) obj;
                View view = zabVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    break;
                } else {
                    zabVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    break;
                }
            case 9:
                ((gkb) obj).P0 = false;
                break;
            case 10:
                yeb yebVar = (yeb) obj;
                yebVar.b = false;
                yebVar.invalidate();
                break;
            case 11:
                zfb zfbVar = (zfb) obj;
                TreeMap treeMap = zfbVar.t;
                if (!zfbVar.i && (vfbVar = zfbVar.y) != null && zfbVar.m >= 0) {
                    int b5 = zfb.b(vfbVar.get());
                    boolean z2 = zfbVar.n;
                    int i7 = zfbVar.m;
                    if (!z2 ? i7 < b5 || i7 > Math.max(0, zfbVar.d) + b5 : i7 != b5) {
                        tg4.b("Dictation: captions: chunk " + zfbVar.m + " dropped, the video is in " + b5);
                        AtomicBoolean atomicBoolean = zfbVar.o;
                        if (atomicBoolean != null) {
                            atomicBoolean.set(true);
                            zfbVar.o = null;
                            break;
                        } else if (!zfbVar.n && (oebVar = zfbVar.I) != null) {
                            oebVar.run();
                            zfbVar.I = null;
                            qfb qfbVar = (qfb) treeMap.get(Integer.valueOf(zfbVar.m));
                            if (qfbVar != null && !qfbVar.c) {
                                treeMap.remove(Integer.valueOf(zfbVar.m));
                            }
                            zfbVar.m = -1;
                            zfbVar.A = false;
                            zfbVar.q();
                            zfbVar.o();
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
                    aje.k();
                    aje.n();
                    aje.p();
                    aje.j(false, false);
                    cke.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity != null) {
                        launchActivity.c0();
                        break;
                    }
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
                break;
            case 13:
                fne fneVar = (fne) obj;
                View view2 = fneVar.a;
                if (fneVar.j) {
                    float e3 = fneVar.e();
                    if (!fneVar.d || e3 == 0.0f) {
                        fneVar.j = false;
                        break;
                    } else {
                        float min = Math.min(r4 - fneVar.k, 32L) / 1000.0f;
                        fneVar.k = SystemClock.uptimeMillis();
                        float f = fneVar.f;
                        float i8 = Utilities.i(mq1.f(e3, 1.0f, min, f), 0.0f, 1.0f - fneVar.e);
                        fneVar.f = i8;
                        float f2 = i8 - f;
                        if (f2 != 0.0f) {
                            fneVar.q = f;
                            uce uceVar = fneVar.b;
                            float f3 = (-f2) * fneVar.c.c * fneVar.i;
                            switch (uceVar.a) {
                                case 5:
                                    qne qneVar = (qne) uceVar.b;
                                    float f4 = qneVar.k1;
                                    fne fneVar2 = qneVar.z1;
                                    qneVar.b(f4, f3 / fneVar2.a(), true);
                                    qneVar.j();
                                    if (fneVar2.d && qneVar.q(qneVar.l1)) {
                                        fneVar2.d(qneVar.D1, true);
                                    }
                                    qneVar.y();
                                    break;
                                default:
                                    kdf kdfVar = (kdf) uceVar.b;
                                    kdfVar.b(kdfVar.y);
                                    kdfVar.f();
                                    kdfVar.O.d(kdfVar.e(), true);
                                    kdfVar.m();
                                    break;
                            }
                            fneVar.q = Float.NaN;
                        }
                        if (fneVar.f == f) {
                            fneVar.j = false;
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
                dse dseVar = (dse) obj;
                dseVar.J.setVisibility(0);
                dseVar.J.setAlpha(0.0f);
                dseVar.J.animate().alpha(1.0f).start();
                break;
            case 15:
                ActionMenuView actionMenuView = ((Toolbar) obj).a;
                if (actionMenuView != null && (c9Var = actionMenuView.N) != null) {
                    c9Var.l();
                    break;
                }
                break;
            case 16:
                u6f u6fVar = (u6f) obj;
                String str2 = u6fVar.h2;
                if (str2 != null) {
                    if (u6fVar.p2 >= 0) {
                        ConnectionsManager.getInstance(u6fVar.a).cancelRequest(u6fVar.p2, true);
                        u6fVar.p2 = -1;
                    }
                    rtd rtdVar = new rtd();
                    rtdVar.q = str2;
                    u6fVar.p2 = ConnectionsManager.getInstance(u6fVar.a).sendRequest(rtdVar, new kpa(u6fVar, b2));
                    break;
                }
                break;
            case 17:
                ecf ecfVar = (ecf) obj;
                if (ecfVar.d && (j68Var = ecfVar.f) != null && j68Var.isAttachedToWindow()) {
                    ecfVar.k();
                    PhotoViewer photoViewer = ecfVar.a.a;
                    ccf ccfVar = photoViewer.J2;
                    long S = ccfVar != null ? ccfVar.S() : 0L;
                    zfb zfbVar2 = ecfVar.b;
                    if (zfbVar2 != null) {
                        zfbVar2.m(S);
                    }
                    if (ecfVar.g != null) {
                        int i9 = 0;
                        while (true) {
                            if (i9 < ecfVar.g.size()) {
                                wfb wfbVar2 = (wfb) ecfVar.g.get(i9);
                                if (S < wfbVar2.a || S >= wfbVar2.b) {
                                    i9++;
                                } else {
                                    wfbVar = wfbVar2;
                                }
                            }
                        }
                    }
                    boolean z3 = (wfbVar == null || TextUtils.isEmpty(wfbVar.c)) ? false : true;
                    if (z3) {
                        if (wfbVar != ecfVar.h || !TextUtils.equals(wfbVar.c, ecfVar.f.getText())) {
                            ecfVar.h = wfbVar;
                            ecfVar.f.setText(wfbVar.c);
                        }
                        ecfVar.f.setSpokenWords(wfbVar.d);
                        ecfVar.f.B(S);
                    }
                    if (z3 != ecfVar.i) {
                        ecfVar.i = z3;
                        ecfVar.f.animate().cancel();
                        ecfVar.f.animate().alpha(z3 ? 1.0f : 0.0f).setDuration(z3 ? 120L : 180L).start();
                    }
                    float height = (photoViewer.i0.getHeight() - photoViewer.w2.bottom) - nm.M(8.0f);
                    tl8 tl8Var = photoViewer.l3;
                    if (tl8Var != null && tl8Var.getVisibility() == 0) {
                        height = nm.V1(height, Math.min(height, photoViewer.l3.getY()), Utilities.i(photoViewer.l3.getAlpha(), 1.0f, 0.0f));
                    }
                    sk8 sk8Var = photoViewer.X1;
                    if (sk8Var != null && photoViewer.d2 != null && sk8Var.getVisibility() == 0 && (gl8Var = photoViewer.U1) != null && gl8Var.getVisibility() == 0) {
                        height = nm.V1(height, Math.min(height, photoViewer.U1.getTranslationY() + ((photoViewer.X1.getY() + photoViewer.d2.getTop()) - photoViewer.X1.getScrollY())), Utilities.i(photoViewer.X1.getAlpha(), 1.0f, 0.0f));
                    }
                    for (int i10 = 0; i10 < photoViewer.i0.getChildCount(); i10++) {
                        View childAt = photoViewer.i0.getChildAt(i10);
                        if (childAt instanceof ViewGroup) {
                            ViewGroup viewGroup = (ViewGroup) childAt;
                            if (viewGroup.getChildCount() > 0) {
                                View childAt2 = viewGroup.getChildAt(0);
                                if ((childAt2 instanceof s31) && !((s31) childAt2).top && childAt2.getVisibility() == 0 && childAt2.getHeight() > 0) {
                                    float y = childAt2.getY() + childAt.getY();
                                    if (y < photoViewer.i0.getHeight()) {
                                        height = Math.min(height, y);
                                    }
                                }
                            }
                        }
                    }
                    float M = (height - nm.M(8.0f)) - photoViewer.i0.getHeight();
                    if (ecfVar.f.getTranslationY() != M) {
                        ecfVar.f.setTranslationY(M);
                    }
                    ecfVar.f.postOnAnimation(this);
                    break;
                }
                break;
            case 18:
                dff dffVar = (dff) obj;
                dffVar.setScrollState(0);
                dffVar.s();
                break;
            case 19:
                sff sffVar = (sff) obj;
                if (sffVar.N) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f5 = (elapsedRealtime / 200.0f) + sffVar.j0;
                    sffVar.j0 = f5;
                    sffVar.setAnimationIdicatorProgress(sffVar.e0.getInterpolation(f5));
                    float f6 = sffVar.j0;
                    if (f6 > 1.0f) {
                        sffVar.j0 = 1.0f;
                        f6 = 1.0f;
                    }
                    if (f6 < 1.0f) {
                        nm.h3(sffVar.m0);
                        break;
                    } else {
                        sffVar.N = false;
                        sffVar.setEnabled(true);
                        rff rffVar = sffVar.H;
                        if (rffVar != null) {
                            rffVar.a(1.0f);
                            break;
                        }
                    }
                }
                break;
            case 20:
                fif fifVar = (fif) obj;
                gb1 gb1Var = fifVar.b;
                if (gb1Var != null) {
                    gb1Var.b();
                }
                long c3 = ttg.c();
                boolean a = gb1.a(VoIPService.getSharedInstance());
                if (c3 != fifVar.c || a != fifVar.d) {
                    fifVar.c = c3;
                    fifVar.d = a;
                    xm8 xm8Var = fifVar.a;
                    if (xm8Var != null) {
                        xm8Var.e();
                    }
                }
                nm.i3(this, 500L);
                break;
            case 21:
                cof cofVar = (cof) obj;
                if (cofVar.a != null && cofVar.e != null) {
                    cofVar.p1();
                    if (cofVar.s) {
                        cofVar.a.postOnAnimation(this);
                        break;
                    }
                }
                break;
            case 22:
                iof iofVar = (iof) obj;
                rof rofVar = iofVar.K;
                if (iofVar.e0) {
                    long nanoTime = System.nanoTime();
                    if (rofVar.a) {
                        if (rofVar.j == 0) {
                            rofVar.j = nanoTime;
                        } else {
                            float min2 = Math.min(0.1f, Math.max(0.0f, (nanoTime - r5) * 1.0E-9f));
                            rofVar.j = nanoTime;
                            if (rofVar.i - rofVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min2) / 1.0f));
                                float f7 = rofVar.d;
                                rofVar.d = rh4.z(rofVar.b, f7, exp, f7);
                                float f8 = rofVar.e;
                                rofVar.e = rh4.z(rofVar.c, f8, exp, f8);
                            }
                        }
                    }
                    iofVar.O = rofVar.a ? emb.z(rofVar.b, rofVar.d, 15.0f, -15.0f) : 0.0f;
                    float c4 = iof.c((rofVar.a ? emb.z(rofVar.c, rofVar.e, 15.0f, -15.0f) : 0.0f) * 1.5f, -15.0f, 15.0f);
                    float f9 = iofVar.P;
                    float z4 = rh4.z(iofVar.O, f9, 1.0f, f9);
                    iofVar.P = z4;
                    float f10 = iofVar.Q;
                    float z5 = rh4.z(c4, f10, 1.0f, f10);
                    iofVar.Q = z5;
                    float f11 = iofVar.i0;
                    iofVar.b((z4 * f11) + iofVar.R + iofVar.h0, (z5 * f11) + iofVar.S);
                    iofVar.postOnAnimation(this);
                    break;
                }
                break;
            case 23:
                cxf cxfVar = (cxf) obj;
                xa7 xa7Var = cxfVar.n;
                if (xa7Var != null && cxfVar.getParentActivity() != null && cxfVar.s != null) {
                    i = ((e) cxfVar).currentAccount;
                    gj7.w1(i).W4(6, 0, xa7.E0(xa7Var.k), 0L, null);
                    nm.i3(cxfVar.s, 25000L);
                    break;
                }
                break;
            case 24:
                if (fyf.h.remove(this)) {
                    nm.r(this);
                    ((gn1) obj).run();
                    break;
                }
                break;
            case 25:
                t3g t3gVar = (t3g) obj;
                v75 v75Var = t3gVar.d;
                Context context = t3gVar.c;
                v75Var.getClass();
                if (!o85.a.getAndSet(true)) {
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
                ((e4g) obj).a();
                break;
            case 27:
                p75 p75Var = ((e4g) ((q19) obj).b).b;
                p75Var.d(p75Var.getClass().getName().concat(" disconnecting because it was signed out."));
                break;
            case 28:
                ((s4g) obj).k.b(new vu2(4, null, null));
                break;
        }
    }

    public /* synthetic */ uaa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public uaa(p5g p5gVar, ne neVar) {
        this.a = (byte) 29;
        this.b = neVar;
    }
}
