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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class am0 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ am0(Object obj, byte b) {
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
                ((gm0) obj).getOutline(outline);
                break;
            case 1:
                eu euVar = (eu) obj;
                os0 os0Var = (os0) euVar.c;
                RectF rectF = (RectF) euVar.b;
                j63 j63Var = os0.F;
                os0Var.i0(rectF);
                qp qpVar = os0Var.s;
                if (qpVar != null) {
                    float height = ((RectF) qpVar.a).height() / 2.0f;
                    float m0 = os0Var.m0();
                    r6 = Math.min(ol.S1(height, m0, os0Var.x), Math.max(height, m0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, r6);
                break;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((oa1) obj).d);
                break;
            case 3:
                bw1 bw1Var = (bw1) obj;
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
                    outline.setOval(0, 0, ol.c3(bw1Var.e8(), bw1Var.T7()), ol.c3(bw1Var.e8(), bw1Var.T7()));
                    break;
                }
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                w22 w22Var = chatAttachAlertPhotoLayout.d;
                float f = w22Var.P1[1];
                lc1 lc1Var = w22Var.G4;
                int min = (int) Math.min((w22Var.d.getTranslationY() + (f - (lc1Var != null ? lc1Var.d() + ol.M(16.0f) : 0.0f))) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.n0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.p0) {
                    min = ol.V1(chatAttachAlertPhotoLayout.q0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.p0;
                if (z) {
                    RectF rectF2 = ol.P;
                    rectF2.set(jg4.A(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.G1), Math.max(chatAttachAlertPhotoLayout.D1, chatAttachAlertPhotoLayout.r0(view)), chatAttachAlertPhotoLayout.F1, Math.min(chatAttachAlertPhotoLayout.E1, chatAttachAlertPhotoLayout.q0(view)));
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    break;
                } else if (!z && !chatAttachAlertPhotoLayout.n0) {
                    int M = ol.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.l0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    break;
                }
            case 5:
                int M2 = ol.M(16.0f);
                h72 h72Var = (h72) obj;
                if (!(view.getTag() instanceof Integer) || h72Var.N(((Integer) view.getTag()).intValue()) != 0) {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    break;
                } else {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    break;
                }
                break;
            case 6:
                outline.setRoundRect(0, ((p97) obj).U + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), ol.M(8.0f));
                break;
            case 7:
                int M3 = ol.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) obj)).actionBar;
                outline.setRoundRect(M3, ol.M(12.0f) + aVar.getBottom(), view.getWidth() - ol.M(12.0f), ol.M(16.0f) + view.getMeasuredHeight(), ol.M(16.0f));
                break;
            case 8:
                xpc xpcVar = (xpc) obj;
                float f2 = xpcVar.R;
                if (f2 >= 0.0f) {
                    if (f2 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        break;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), xpcVar.R);
                        break;
                    }
                } else if (xpcVar.N) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), xpcVar.N ? ol.M(4.0f) : 0.0f);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    break;
                }
            default:
                ksc kscVar = (ksc) obj;
                float f3 = kscVar.b;
                float f4 = kscVar.P;
                if (f3 < 1.0f) {
                    outline.setRect((int) f4, (int) kscVar.O, (int) (view.getMeasuredWidth() - kscVar.P), (int) (view.getMeasuredHeight() - kscVar.O));
                    break;
                } else {
                    outline.setRoundRect((int) f4, (int) kscVar.O, (int) (view.getMeasuredWidth() - kscVar.P), (int) (view.getMeasuredHeight() - kscVar.O), kscVar.b);
                    break;
                }
        }
    }
}
