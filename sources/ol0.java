// default package

import android.graphics.Outline;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ol0 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ol0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        a aVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ul0) obj).getOutline(outline);
                break;
            case 1:
                rt rtVar = (rt) obj;
                cs0 cs0Var = (cs0) rtVar.c;
                RectF rectF = (RectF) rtVar.b;
                q53 q53Var = cs0.F;
                cs0Var.i0(rectF);
                dp dpVar = cs0Var.s;
                if (dpVar != null) {
                    float height = ((RectF) dpVar.a).height() / 2.0f;
                    float m0 = cs0Var.m0();
                    r6 = Math.min(gl.S1(height, m0, cs0Var.x), Math.max(height, m0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, r6);
                break;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((ca1) obj).d);
                break;
            case 3:
                ov1 ov1Var = (ov1) obj;
                ImageReceiver imageReceiver = (ImageReceiver) view.getTag(R.id.parent_tag);
                if (imageReceiver != null) {
                    int[] iArr = imageReceiver.X0;
                    int i = 0;
                    for (int i2 = 0; i2 < 4; i2++) {
                        i = Math.max(i, iArr[i2]);
                    }
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), i);
                    break;
                } else {
                    outline.setOval(0, 0, gl.c3(ov1Var.e8(), ov1Var.T7()), gl.c3(ov1Var.e8(), ov1Var.T7()));
                    break;
                }
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                j22 j22Var = chatAttachAlertPhotoLayout.d;
                float f = j22Var.P1[1];
                zb1 zb1Var = j22Var.G4;
                int min = (int) Math.min((j22Var.d.getTranslationY() + (f - (zb1Var != null ? zb1Var.d() + gl.M(16.0f) : 0.0f))) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.n0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.p0) {
                    min = gl.V1(chatAttachAlertPhotoLayout.q0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.p0;
                if (z) {
                    RectF rectF2 = gl.P;
                    rectF2.set(nf4.A(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.G1), Math.max(chatAttachAlertPhotoLayout.D1, chatAttachAlertPhotoLayout.r0(view)), chatAttachAlertPhotoLayout.F1, Math.min(chatAttachAlertPhotoLayout.E1, chatAttachAlertPhotoLayout.q0(view)));
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    break;
                } else if (!z && !chatAttachAlertPhotoLayout.n0) {
                    int M = gl.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.l0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    break;
                }
            case 5:
                int M2 = gl.M(16.0f);
                u62 u62Var = (u62) obj;
                if (!(view.getTag() instanceof Integer) || u62Var.N(((Integer) view.getTag()).intValue()) != 0) {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    break;
                } else {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    break;
                }
                break;
            case 6:
                outline.setRoundRect(0, ((v87) obj).U + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), gl.M(8.0f));
                break;
            case 7:
                int M3 = gl.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) obj)).actionBar;
                outline.setRoundRect(M3, gl.M(12.0f) + aVar.getBottom(), view.getWidth() - gl.M(12.0f), gl.M(16.0f) + view.getMeasuredHeight(), gl.M(16.0f));
                break;
            case 8:
                cpc cpcVar = (cpc) obj;
                float f2 = cpcVar.R;
                if (f2 >= 0.0f) {
                    if (f2 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        break;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), cpcVar.R);
                        break;
                    }
                } else if (cpcVar.N) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), cpcVar.N ? gl.M(4.0f) : 0.0f);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    break;
                }
            default:
                prc prcVar = (prc) obj;
                float f3 = prcVar.b;
                float f4 = prcVar.P;
                if (f3 < 1.0f) {
                    outline.setRect((int) f4, (int) prcVar.O, (int) (view.getMeasuredWidth() - prcVar.P), (int) (view.getMeasuredHeight() - prcVar.O));
                    break;
                } else {
                    outline.setRoundRect((int) f4, (int) prcVar.O, (int) (view.getMeasuredWidth() - prcVar.P), (int) (view.getMeasuredHeight() - prcVar.O), prcVar.b);
                    break;
                }
        }
    }
}
