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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ q58(t29 t29Var, IOException iOException, boolean z) {
        this.a = (byte) 20;
        this.c = t29Var;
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
                ((s58) obj).e.q0.J.F(1 - (z ? 1 : 0));
                break;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.d9;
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
                n01.u(((cu8) obj).e.getParentActivity(), sc6.M0(z ? 2131746423 : 2131746425, null));
                break;
            case 5:
                lm9 lm9Var = (lm9) obj;
                pn9 pn9Var = lm9Var.a;
                boolean z2 = !z;
                TLObject tLObject = lm9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z2;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z2;
                }
                View view = pn9Var.Q;
                if (view != null) {
                    lm9Var.r.a = view;
                }
                lm9Var.r.f(-1, z2, true);
                View view2 = pn9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 6:
                ((vo9) obj).p0(z ? "shown after a change away" : "shown, height differs", false);
                break;
            case 7:
                yp9 yp9Var = (yp9) obj;
                yp9Var.O = z;
                yp9Var.P = yp9Var.E();
                yp9Var.Q = 0;
                yp9Var.R = 0;
                yp9Var.j.b("torch requested: enabled=" + z + ", available=" + yp9Var.E() + ", cameraId=" + yp9Var.o + ", facing=" + yp9Var.F);
                yp9Var.a();
                break;
            case 8:
                nt9 nt9Var = (nt9) obj;
                nt9Var.P.X = z ? 1.0f : 0.0f;
                nt9Var.L = true;
                nt9Var.requestLayout();
                break;
            case 9:
                yz0 yz0Var = ((au9) obj).e;
                boolean z3 = !z;
                yz0Var.getClass();
                yz0Var.y = z3 == 1;
                break;
            case 10:
                ((ky9) obj).H.presentFragment(new PremiumPreviewFragment(0, z ? "upload_speed" : "download_speed"));
                break;
            case 11:
                t4a t4aVar = (t4a) obj;
                if (!z) {
                    t4aVar.setVisibility(8);
                    break;
                }
                break;
            case 12:
                sla slaVar = (sla) obj;
                if (!z) {
                    slaVar.p0.setVisibility(8);
                    break;
                }
                break;
            case 13:
                pia piaVar = (pia) obj;
                if (!z) {
                    piaVar.W.t0.setVisibility(8);
                    break;
                }
                break;
            case 14:
                tia tiaVar = (tia) obj;
                if (!z) {
                    tiaVar.x.t0.setVisibility(8);
                    break;
                }
                break;
            case 15:
                jpa jpaVar = (jpa) obj;
                ArrayList arrayList = jpaVar.r;
                ipa ipaVar = jpaVar.n;
                if (ipaVar != null) {
                    ipaVar.K(jpaVar.f, z);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((ipa) arrayList.get(i)).K(jpaVar.f, z);
                }
                break;
            case 16:
                kpa kpaVar = (kpa) obj;
                ArrayList arrayList2 = kpaVar.r;
                ipa ipaVar2 = kpaVar.n;
                if (ipaVar2 != null) {
                    ipaVar2.K(kpaVar.i0, z);
                }
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((ipa) arrayList2.get(i2)).K(kpaVar.i0, z);
                }
                break;
            case 17:
                sta staVar = (sta) obj;
                if (!z) {
                    staVar.l2.setVisibility(8);
                    break;
                }
                break;
            case 18:
                kxa kxaVar = (kxa) obj;
                kxaVar.v2(kxaVar.h3, gl.T2(sc6.a0(null, null, z ? 2131750377 : 2131750374, kxaVar.t1())), true);
                break;
            case 19:
                kxa kxaVar2 = ((tva) obj).W;
                TL_stars.SavedStarGift y1 = kxaVar2.y1(z);
                if (y1 != null) {
                    kxaVar2.Z2 = true;
                    kxaVar2.o2(y1, kxaVar2.B2);
                } else {
                    TL_stars.TL_starGiftUnique z1 = kxaVar2.z1(z);
                    if (z1 != null) {
                        kxaVar2.Z2 = true;
                        kxaVar2.n2(z1.slug, z1, kxaVar2.B2);
                    }
                }
                kxaVar2.P2 = -1;
                w21 w21Var = w21.x;
                if (w21Var != null) {
                    w21Var.c(0L, false);
                    break;
                }
                break;
            case 20:
                e44 e44Var = ((z4b) ((t29) obj).b).e;
                e44Var.getClass();
                th5 th5Var = (th5) e44Var.b;
                yye.p(th5Var.k);
                if (z && th5Var.m == null) {
                    th5Var.f();
                    break;
                }
                break;
            case 21:
                ndb ndbVar = (ndb) obj;
                if (!z) {
                    ndbVar.o2.k1.setVisibility(8);
                    break;
                }
                break;
            case 22:
                bwb bwbVar = (bwb) obj;
                gl.d3(new uvb(bwbVar, b2));
                ec2 ec2Var = bwbVar.L;
                if (ec2Var != null) {
                    ec2Var.setVisibility(0);
                    if (!z) {
                        ec2 ec2Var2 = bwbVar.L;
                        int e2 = ec2Var2.e2(bwbVar.P);
                        zvb zvbVar = bwbVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = ec2Var2.f7;
                        if (checkBoxBaseArr2 != null && e2 >= 0 && e2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[e2]) != null && zvbVar != null && (checkBoxBaseArr = zvbVar.f7) != null && e2 >= 0 && e2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[e2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    ec2 ec2Var3 = bwbVar.L;
                    ec2Var3.c6 = -1;
                    ec2Var3.invalidate();
                }
                vt1 vt1Var = bwbVar.d0;
                if (vt1Var != null) {
                    gl.d3(vt1Var);
                    bwbVar.d0 = null;
                    break;
                }
                break;
            case 23:
                ((zec) obj).a(null, Boolean.valueOf(z));
                break;
            case 24:
                ((ccc) obj).Q(z);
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
    public /* synthetic */ q58(s58 s58Var, int i) {
        this.a = (byte) 0;
        this.c = s58Var;
        this.b = i;
    }

    public /* synthetic */ q58(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
