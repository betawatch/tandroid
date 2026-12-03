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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ q88(u59 u59Var, IOException iOException, boolean z) {
        this.a = (byte) 20;
        this.c = u59Var;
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
                ((s88) obj).e.q0.J.D(1 - (z ? 1 : 0));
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
                k11.u(((fx8) obj).e.getParentActivity(), of6.M0(z ? 2131746418 : 2131746420, null));
                break;
            case 5:
                mp9 mp9Var = (mp9) obj;
                qq9 qq9Var = mp9Var.a;
                boolean z2 = !z;
                TLObject tLObject = mp9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z2;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z2;
                }
                View view = qq9Var.Q;
                if (view != null) {
                    mp9Var.r.a = view;
                }
                mp9Var.r.f(-1, z2, true);
                View view2 = qq9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 6:
                ((wr9) obj).r0(z ? "shown after a change away" : "shown, height differs", false);
                break;
            case 7:
                zs9 zs9Var = (zs9) obj;
                zs9Var.O = z;
                zs9Var.P = zs9Var.E();
                zs9Var.Q = 0;
                zs9Var.R = 0;
                zs9Var.j.b("torch requested: enabled=" + z + ", available=" + zs9Var.E() + ", cameraId=" + zs9Var.o + ", facing=" + zs9Var.F);
                zs9Var.a();
                break;
            case 8:
                mw9 mw9Var = (mw9) obj;
                mw9Var.P.X = z ? 1.0f : 0.0f;
                mw9Var.L = true;
                mw9Var.requestLayout();
                break;
            case 9:
                v01 v01Var = ((ax9) obj).e;
                boolean z3 = !z;
                v01Var.getClass();
                v01Var.y = z3 == 1;
                break;
            case 10:
                ((k1a) obj).H.presentFragment(new PremiumPreviewFragment(0, z ? "upload_speed" : "download_speed"));
                break;
            case 11:
                s7a s7aVar = (s7a) obj;
                if (!z) {
                    s7aVar.setVisibility(8);
                    break;
                }
                break;
            case 12:
                toa toaVar = (toa) obj;
                if (!z) {
                    toaVar.p0.setVisibility(8);
                    break;
                }
                break;
            case 13:
                qla qlaVar = (qla) obj;
                if (!z) {
                    qlaVar.W.t0.setVisibility(8);
                    break;
                }
                break;
            case 14:
                tla tlaVar = (tla) obj;
                if (!z) {
                    tlaVar.x.t0.setVisibility(8);
                    break;
                }
                break;
            case 15:
                osa osaVar = (osa) obj;
                ArrayList arrayList = osaVar.r;
                nsa nsaVar = osaVar.n;
                if (nsaVar != null) {
                    nsaVar.M(osaVar.f, z);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((nsa) arrayList.get(i)).M(osaVar.f, z);
                }
                break;
            case 16:
                psa psaVar = (psa) obj;
                ArrayList arrayList2 = psaVar.r;
                nsa nsaVar2 = psaVar.n;
                if (nsaVar2 != null) {
                    nsaVar2.M(psaVar.s0, z);
                }
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((nsa) arrayList2.get(i2)).M(psaVar.s0, z);
                }
                break;
            case 17:
                xwa xwaVar = (xwa) obj;
                if (!z) {
                    xwaVar.h2.setVisibility(8);
                    break;
                }
                break;
            case 18:
                p0b p0bVar = (p0b) obj;
                p0bVar.p2(p0bVar.d3, ol.T2(of6.a0(null, null, z ? 2131750377 : 2131750374, p0bVar.n1())), true);
                break;
            case 19:
                p0b p0bVar2 = ((yya) obj).W;
                TL_stars.SavedStarGift s1 = p0bVar2.s1(z);
                if (s1 != null) {
                    p0bVar2.V2 = true;
                    p0bVar2.i2(s1, p0bVar2.x2);
                } else {
                    TL_stars.TL_starGiftUnique t1 = p0bVar2.t1(z);
                    if (t1 != null) {
                        p0bVar2.V2 = true;
                        p0bVar2.h2(t1.slug, t1, p0bVar2.x2);
                    }
                }
                p0bVar2.L2 = -1;
                t31 t31Var = t31.x;
                if (t31Var != null) {
                    t31Var.c(0L, false);
                    break;
                }
                break;
            case 20:
                nz3 nz3Var = ((d8b) ((u59) obj).b).e;
                nz3Var.getClass();
                ok5 ok5Var = (ok5) nz3Var.b;
                v2f.p(ok5Var.k);
                if (z && ok5Var.m == null) {
                    ok5Var.f();
                    break;
                }
                break;
            case 21:
                rgb rgbVar = (rgb) obj;
                if (!z) {
                    rgbVar.y2.k1.setVisibility(8);
                    break;
                }
                break;
            case 22:
                izb izbVar = (izb) obj;
                ol.d3(new azb(izbVar, b2));
                ld2 ld2Var = izbVar.L;
                if (ld2Var != null) {
                    ld2Var.setVisibility(0);
                    if (!z) {
                        ld2 ld2Var2 = izbVar.L;
                        int e2 = ld2Var2.e2(izbVar.P);
                        gzb gzbVar = izbVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = ld2Var2.i7;
                        if (checkBoxBaseArr2 != null && e2 >= 0 && e2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[e2]) != null && gzbVar != null && (checkBoxBaseArr = gzbVar.i7) != null && e2 >= 0 && e2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[e2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    ld2 ld2Var3 = izbVar.L;
                    ld2Var3.f6 = -1;
                    ld2Var3.invalidate();
                }
                uu1 uu1Var = izbVar.d0;
                if (uu1Var != null) {
                    ol.d3(uu1Var);
                    izbVar.d0 = null;
                    break;
                }
                break;
            case 23:
                ((iic) obj).a(null, Boolean.valueOf(z));
                break;
            case 24:
                ((kfc) obj).Q(z);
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
    public /* synthetic */ q88(s88 s88Var, int i) {
        this.a = (byte) 0;
        this.c = s88Var;
        this.b = i;
    }

    public /* synthetic */ q88(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
