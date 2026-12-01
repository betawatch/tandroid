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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a88(qu8 qu8Var, IOException iOException, boolean z) {
        this.a = (byte) 20;
        this.c = qu8Var;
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
                ((c88) obj).e.q0.J.E(1 - (z ? 1 : 0));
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
                ((ProfileActivity) obj).Y3(z, true);
                break;
            case 3:
                ((FrameLayout) obj).setVisibility(z ? 4 : 0);
                break;
            case 4:
                y01.u(((ow8) obj).e.getParentActivity(), ve6.M0(z ? 2131746423 : 2131746425, null));
                break;
            case 5:
                vo9 vo9Var = (vo9) obj;
                zp9 zp9Var = vo9Var.a;
                boolean z2 = !z;
                TLObject tLObject = vo9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z2;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z2;
                }
                View view = zp9Var.Q;
                if (view != null) {
                    vo9Var.r.a = view;
                }
                vo9Var.r.f(-1, z2, true);
                View view2 = zp9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 6:
                ((gr9) obj).r0(z ? "shown after a change away" : "shown, height differs", false);
                break;
            case 7:
                is9 is9Var = (is9) obj;
                is9Var.O = z;
                is9Var.P = is9Var.E();
                is9Var.Q = 0;
                is9Var.R = 0;
                is9Var.j.b("torch requested: enabled=" + z + ", available=" + is9Var.E() + ", cameraId=" + is9Var.o + ", facing=" + is9Var.F);
                is9Var.a();
                break;
            case 8:
                wv9 wv9Var = (wv9) obj;
                wv9Var.P.X = z ? 1.0f : 0.0f;
                wv9Var.L = true;
                wv9Var.requestLayout();
                break;
            case 9:
                j01 j01Var = ((lw9) obj).e;
                boolean z3 = !z;
                j01Var.getClass();
                j01Var.y = z3 == 1;
                break;
            case 10:
                ((t0a) obj).H.presentFragment(new PremiumPreviewFragment(0, z ? "upload_speed" : "download_speed"));
                break;
            case 11:
                d7a d7aVar = (d7a) obj;
                if (!z) {
                    d7aVar.setVisibility(8);
                    break;
                }
                break;
            case 12:
                eoa eoaVar = (eoa) obj;
                if (!z) {
                    eoaVar.p0.setVisibility(8);
                    break;
                }
                break;
            case 13:
                bla blaVar = (bla) obj;
                if (!z) {
                    blaVar.W.t0.setVisibility(8);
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
                vra vraVar = (vra) obj;
                ArrayList arrayList = vraVar.r;
                ura uraVar = vraVar.n;
                if (uraVar != null) {
                    uraVar.L(vraVar.f, z);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((ura) arrayList.get(i)).L(vraVar.f, z);
                }
                break;
            case 16:
                wra wraVar = (wra) obj;
                ArrayList arrayList2 = wraVar.r;
                ura uraVar2 = wraVar.n;
                if (uraVar2 != null) {
                    uraVar2.L(wraVar.o0, z);
                }
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((ura) arrayList2.get(i2)).L(wraVar.o0, z);
                }
                break;
            case 17:
                ewa ewaVar = (ewa) obj;
                if (!z) {
                    ewaVar.h2.setVisibility(8);
                    break;
                }
                break;
            case 18:
                wza wzaVar = (wza) obj;
                wzaVar.p2(wzaVar.d3, gl.T2(ve6.a0(null, null, z ? 2131750377 : 2131750374, wzaVar.n1())), true);
                break;
            case 19:
                wza wzaVar2 = ((fya) obj).W;
                TL_stars.SavedStarGift s1 = wzaVar2.s1(z);
                if (s1 != null) {
                    wzaVar2.V2 = true;
                    wzaVar2.i2(s1, wzaVar2.x2);
                } else {
                    TL_stars.TL_starGiftUnique t1 = wzaVar2.t1(z);
                    if (t1 != null) {
                        wzaVar2.V2 = true;
                        wzaVar2.h2(t1.slug, t1, wzaVar2.x2);
                    }
                }
                wzaVar2.L2 = -1;
                h31 h31Var = h31.x;
                if (h31Var != null) {
                    h31Var.c(0L, false);
                    break;
                }
                break;
            case 20:
                tq3 tq3Var = ((k7b) ((qu8) obj).b).e;
                tq3Var.getClass();
                vj5 vj5Var = (vj5) tq3Var.a;
                x1f.p(vj5Var.k);
                if (z && vj5Var.m == null) {
                    vj5Var.f();
                    break;
                }
                break;
            case 21:
                yfb yfbVar = (yfb) obj;
                if (!z) {
                    yfbVar.u2.k1.setVisibility(8);
                    break;
                }
                break;
            case 22:
                oyb oybVar = (oyb) obj;
                gl.d3(new gyb(oybVar, b2));
                yc2 yc2Var = oybVar.L;
                if (yc2Var != null) {
                    yc2Var.setVisibility(0);
                    if (!z) {
                        yc2 yc2Var2 = oybVar.L;
                        int e2 = yc2Var2.e2(oybVar.P);
                        myb mybVar = oybVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = yc2Var2.f7;
                        if (checkBoxBaseArr2 != null && e2 >= 0 && e2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[e2]) != null && mybVar != null && (checkBoxBaseArr = mybVar.f7) != null && e2 >= 0 && e2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[e2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    yc2 yc2Var3 = oybVar.L;
                    yc2Var3.c6 = -1;
                    yc2Var3.invalidate();
                }
                hu1 hu1Var = oybVar.d0;
                if (hu1Var != null) {
                    gl.d3(hu1Var);
                    oybVar.d0 = null;
                    break;
                }
                break;
            case 23:
                ((lhc) obj).a(null, Boolean.valueOf(z));
                break;
            case 24:
                ((oec) obj).Q(z);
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
    public /* synthetic */ a88(c88 c88Var, int i) {
        this.a = (byte) 0;
        this.c = c88Var;
        this.b = i;
    }

    public /* synthetic */ a88(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
