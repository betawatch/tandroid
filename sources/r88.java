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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r88(v59 v59Var, IOException iOException, boolean z) {
        this.a = (byte) 20;
        this.c = v59Var;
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
                ((t88) obj).e.q0.J.D(1 - (z ? 1 : 0));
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
                k11.u(((gx8) obj).e.getParentActivity(), pf6.M0(z ? 2131746418 : 2131746420, null));
                break;
            case 5:
                np9 np9Var = (np9) obj;
                rq9 rq9Var = np9Var.a;
                boolean z2 = !z;
                TLObject tLObject = np9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z2;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z2;
                }
                View view = rq9Var.Q;
                if (view != null) {
                    np9Var.r.a = view;
                }
                np9Var.r.f(-1, z2, true);
                View view2 = rq9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 6:
                ((xr9) obj).r0(z ? "shown after a change away" : "shown, height differs", false);
                break;
            case 7:
                at9 at9Var = (at9) obj;
                at9Var.O = z;
                at9Var.P = at9Var.E();
                at9Var.Q = 0;
                at9Var.R = 0;
                at9Var.j.b("torch requested: enabled=" + z + ", available=" + at9Var.E() + ", cameraId=" + at9Var.o + ", facing=" + at9Var.F);
                at9Var.a();
                break;
            case 8:
                nw9 nw9Var = (nw9) obj;
                nw9Var.P.X = z ? 1.0f : 0.0f;
                nw9Var.L = true;
                nw9Var.requestLayout();
                break;
            case 9:
                v01 v01Var = ((bx9) obj).e;
                boolean z3 = !z;
                v01Var.getClass();
                v01Var.y = z3 == 1;
                break;
            case 10:
                ((l1a) obj).H.presentFragment(new PremiumPreviewFragment(0, z ? "upload_speed" : "download_speed"));
                break;
            case 11:
                t7a t7aVar = (t7a) obj;
                if (!z) {
                    t7aVar.setVisibility(8);
                    break;
                }
                break;
            case 12:
                uoa uoaVar = (uoa) obj;
                if (!z) {
                    uoaVar.p0.setVisibility(8);
                    break;
                }
                break;
            case 13:
                rla rlaVar = (rla) obj;
                if (!z) {
                    rlaVar.W.t0.setVisibility(8);
                    break;
                }
                break;
            case 14:
                ula ulaVar = (ula) obj;
                if (!z) {
                    ulaVar.x.t0.setVisibility(8);
                    break;
                }
                break;
            case 15:
                psa psaVar = (psa) obj;
                ArrayList arrayList = psaVar.r;
                osa osaVar = psaVar.n;
                if (osaVar != null) {
                    osaVar.M(psaVar.f, z);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((osa) arrayList.get(i)).M(psaVar.f, z);
                }
                break;
            case 16:
                qsa qsaVar = (qsa) obj;
                ArrayList arrayList2 = qsaVar.r;
                osa osaVar2 = qsaVar.n;
                if (osaVar2 != null) {
                    osaVar2.M(qsaVar.s0, z);
                }
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((osa) arrayList2.get(i2)).M(qsaVar.s0, z);
                }
                break;
            case 17:
                ywa ywaVar = (ywa) obj;
                if (!z) {
                    ywaVar.h2.setVisibility(8);
                    break;
                }
                break;
            case 18:
                q0b q0bVar = (q0b) obj;
                q0bVar.p2(q0bVar.d3, ol.T2(pf6.a0(null, null, z ? 2131750377 : 2131750374, q0bVar.n1())), true);
                break;
            case 19:
                q0b q0bVar2 = ((zya) obj).W;
                TL_stars.SavedStarGift s1 = q0bVar2.s1(z);
                if (s1 != null) {
                    q0bVar2.V2 = true;
                    q0bVar2.i2(s1, q0bVar2.x2);
                } else {
                    TL_stars.TL_starGiftUnique t1 = q0bVar2.t1(z);
                    if (t1 != null) {
                        q0bVar2.V2 = true;
                        q0bVar2.h2(t1.slug, t1, q0bVar2.x2);
                    }
                }
                q0bVar2.L2 = -1;
                t31 t31Var = t31.x;
                if (t31Var != null) {
                    t31Var.c(0L, false);
                    break;
                }
                break;
            case 20:
                nz3 nz3Var = ((e8b) ((v59) obj).b).e;
                nz3Var.getClass();
                pk5 pk5Var = (pk5) nz3Var.b;
                w2f.p(pk5Var.k);
                if (z && pk5Var.m == null) {
                    pk5Var.f();
                    break;
                }
                break;
            case 21:
                sgb sgbVar = (sgb) obj;
                if (!z) {
                    sgbVar.y2.k1.setVisibility(8);
                    break;
                }
                break;
            case 22:
                jzb jzbVar = (jzb) obj;
                ol.d3(new bzb(jzbVar, b2));
                ld2 ld2Var = jzbVar.L;
                if (ld2Var != null) {
                    ld2Var.setVisibility(0);
                    if (!z) {
                        ld2 ld2Var2 = jzbVar.L;
                        int e2 = ld2Var2.e2(jzbVar.P);
                        hzb hzbVar = jzbVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = ld2Var2.i7;
                        if (checkBoxBaseArr2 != null && e2 >= 0 && e2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[e2]) != null && hzbVar != null && (checkBoxBaseArr = hzbVar.i7) != null && e2 >= 0 && e2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[e2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    ld2 ld2Var3 = jzbVar.L;
                    ld2Var3.f6 = -1;
                    ld2Var3.invalidate();
                }
                uu1 uu1Var = jzbVar.d0;
                if (uu1Var != null) {
                    ol.d3(uu1Var);
                    jzbVar.d0 = null;
                    break;
                }
                break;
            case 23:
                ((jic) obj).a(null, Boolean.valueOf(z));
                break;
            case 24:
                ((lfc) obj).Q(z);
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
    public /* synthetic */ r88(t88 t88Var, int i) {
        this.a = (byte) 0;
        this.c = t88Var;
        this.b = i;
    }

    public /* synthetic */ r88(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
