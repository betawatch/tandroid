// default package

import android.animation.ObjectAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.view.View;
import android.widget.FrameLayout;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b88(ru8 ru8Var, IOException iOException, boolean z) {
        this.a = (byte) 20;
        this.c = ru8Var;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CheckBoxBase checkBoxBase;
        CheckBoxBase[] checkBoxBaseArr;
        CheckBoxBase checkBoxBase2;
        byte b = this.a;
        byte b2 = 1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((d88) obj).e.q0.J.E(1 - (z ? 1 : 0));
                break;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!z) {
                    photoViewer.W0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).Z3(z, true);
                break;
            case 3:
                ((FrameLayout) obj).setVisibility(z ? 4 : 0);
                break;
            case 4:
                y01.u(((pw8) obj).e.getParentActivity(), ue6.M0(z ? 2131746418 : 2131746420, null));
                break;
            case 5:
                xo9 xo9Var = (xo9) obj;
                bq9 bq9Var = xo9Var.a;
                boolean z2 = !z;
                TLObject tLObject = xo9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z2;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z2;
                }
                View view = bq9Var.Q;
                if (view != null) {
                    xo9Var.r.a = view;
                }
                xo9Var.r.f(-1, z2, true);
                View view2 = bq9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 6:
                ((hr9) obj).r0(z ? "shown after a change away" : "shown, height differs", false);
                break;
            case 7:
                ks9 ks9Var = (ks9) obj;
                ks9Var.O = z;
                ks9Var.P = ks9Var.E();
                ks9Var.Q = 0;
                ks9Var.R = 0;
                ks9Var.j.b("torch requested: enabled=" + z + ", available=" + ks9Var.E() + ", cameraId=" + ks9Var.o + ", facing=" + ks9Var.F);
                ks9Var.a();
                break;
            case 8:
                xv9 xv9Var = (xv9) obj;
                xv9Var.P.X = z ? 1.0f : 0.0f;
                xv9Var.L = true;
                xv9Var.requestLayout();
                break;
            case 9:
                j01 j01Var = ((mw9) obj).e;
                boolean z3 = !z;
                j01Var.getClass();
                j01Var.y = z3 == 1;
                break;
            case 10:
                ((v0a) obj).H.presentFragment(new PremiumPreviewFragment(0, z ? "upload_speed" : "download_speed"));
                break;
            case 11:
                e7a e7aVar = (e7a) obj;
                if (!z) {
                    e7aVar.setVisibility(8);
                    break;
                }
                break;
            case 12:
                foa foaVar = (foa) obj;
                if (!z) {
                    foaVar.p0.setVisibility(8);
                    break;
                }
                break;
            case 13:
                cla claVar = (cla) obj;
                if (!z) {
                    claVar.W.t0.setVisibility(8);
                    break;
                }
                break;
            case 14:
                fla flaVar = (fla) obj;
                if (!z) {
                    flaVar.x.t0.setVisibility(8);
                    break;
                }
                break;
            case 15:
                wra wraVar = (wra) obj;
                ArrayList arrayList = wraVar.r;
                vra vraVar = wraVar.n;
                if (vraVar != null) {
                    vraVar.M(wraVar.f, z);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((vra) arrayList.get(i)).M(wraVar.f, z);
                }
                break;
            case 16:
                xra xraVar = (xra) obj;
                ArrayList arrayList2 = xraVar.r;
                vra vraVar2 = xraVar.n;
                if (vraVar2 != null) {
                    vraVar2.M(xraVar.o0, z);
                }
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((vra) arrayList2.get(i2)).M(xraVar.o0, z);
                }
                break;
            case 17:
                fwa fwaVar = (fwa) obj;
                if (!z) {
                    fwaVar.h2.setVisibility(8);
                    break;
                }
                break;
            case 18:
                xza xzaVar = (xza) obj;
                xzaVar.p2(xzaVar.d3, gl.T2(ue6.a0(null, null, z ? 2131750377 : 2131750374, xzaVar.n1())), true);
                break;
            case 19:
                xza xzaVar2 = ((gya) obj).W;
                TL_stars.SavedStarGift s1 = xzaVar2.s1(z);
                if (s1 != null) {
                    xzaVar2.V2 = true;
                    xzaVar2.i2(s1, xzaVar2.x2);
                } else {
                    TL_stars.TL_starGiftUnique t1 = xzaVar2.t1(z);
                    if (t1 != null) {
                        xzaVar2.V2 = true;
                        xzaVar2.h2(t1.slug, t1, xzaVar2.x2);
                    }
                }
                xzaVar2.L2 = -1;
                h31 h31Var = h31.x;
                if (h31Var != null) {
                    h31Var.c(0L, false);
                    break;
                }
                break;
            case 20:
                sq3 sq3Var = ((l7b) ((ru8) obj).b).e;
                sq3Var.getClass();
                uj5 uj5Var = (uj5) sq3Var.a;
                y1f.p(uj5Var.k);
                if (z && uj5Var.m == null) {
                    uj5Var.f();
                    break;
                }
                break;
            case 21:
                zfb zfbVar = (zfb) obj;
                if (!z) {
                    zfbVar.u2.k1.setVisibility(8);
                    break;
                }
                break;
            case 22:
                qyb qybVar = (qyb) obj;
                gl.d3(new iyb(qybVar, b2));
                yc2 yc2Var = qybVar.L;
                if (yc2Var != null) {
                    yc2Var.setVisibility(0);
                    if (!z) {
                        yc2 yc2Var2 = qybVar.L;
                        int e2 = yc2Var2.e2(qybVar.P);
                        oyb oybVar = qybVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = yc2Var2.f7;
                        if (checkBoxBaseArr2 != null && e2 >= 0 && e2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[e2]) != null && oybVar != null && (checkBoxBaseArr = oybVar.f7) != null && e2 >= 0 && e2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[e2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    yc2 yc2Var3 = qybVar.L;
                    yc2Var3.c6 = -1;
                    yc2Var3.invalidate();
                }
                hu1 hu1Var = qybVar.d0;
                if (hu1Var != null) {
                    gl.d3(hu1Var);
                    qybVar.d0 = null;
                    break;
                }
                break;
            case 23:
                ((ohc) obj).a(null, Boolean.valueOf(z));
                break;
            case 24:
                ((qec) obj).Q(z);
                break;
            case 25:
                ((VideoCapturerDevice) obj).lambda$new$0(z);
                break;
            case 26:
                ((VideoSource) obj).lambda$setIsScreencast$1(z);
                break;
            case 27:
                ((VoIPService) obj).lambda$startGroupCall$30(z);
                break;
            case 28:
                ((AudioManager) obj).setSpeakerphoneOn(z);
                break;
            default:
                ((View) obj).setVisibility(z ? 0 : 8);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ b88(d88 d88Var, int i) {
        this.a = (byte) 0;
        this.c = d88Var;
        this.b = i;
    }

    public /* synthetic */ b88(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
