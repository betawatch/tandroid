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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bm0 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bm0(Object obj, byte b) {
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
                ((hm0) obj).getOutline(outline);
                break;
            case 1:
                fu fuVar = (fu) obj;
                ps0 ps0Var = (ps0) fuVar.c;
                RectF rectF = (RectF) fuVar.b;
                j63 j63Var = ps0.F;
                ps0Var.i0(rectF);
                rp rpVar = ps0Var.s;
                if (rpVar != null) {
                    float height = ((RectF) rpVar.a).height() / 2.0f;
                    float m0 = ps0Var.m0();
                    r6 = Math.min(pl.T1(height, m0, ps0Var.x), Math.max(height, m0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, r6);
                break;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((pa1) obj).d);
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
                    outline.setOval(0, 0, pl.d3(bw1Var.e8(), bw1Var.T7()), pl.d3(bw1Var.e8(), bw1Var.T7()));
                    break;
                }
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                w22 w22Var = chatAttachAlertPhotoLayout.d;
                float f = w22Var.P1[1];
                mc1 mc1Var = w22Var.G4;
                int min = (int) Math.min((w22Var.d.getTranslationY() + (f - (mc1Var != null ? mc1Var.d() + pl.M(16.0f) : 0.0f))) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.n0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.p0) {
                    min = pl.W1(chatAttachAlertPhotoLayout.q0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.p0;
                if (z) {
                    RectF rectF2 = pl.P;
                    rectF2.set(tg4.A(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.G1), Math.max(chatAttachAlertPhotoLayout.D1, chatAttachAlertPhotoLayout.r0(view)), chatAttachAlertPhotoLayout.F1, Math.min(chatAttachAlertPhotoLayout.E1, chatAttachAlertPhotoLayout.q0(view)));
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    break;
                } else if (!z && !chatAttachAlertPhotoLayout.n0) {
                    int M = pl.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.l0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    break;
                }
            case 5:
                int M2 = pl.M(16.0f);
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
                outline.setRoundRect(0, ((aa7) obj).U + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), pl.M(8.0f));
                break;
            case 7:
                int M3 = pl.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) obj)).actionBar;
                outline.setRoundRect(M3, pl.M(12.0f) + aVar.getBottom(), view.getWidth() - pl.M(12.0f), pl.M(16.0f) + view.getMeasuredHeight(), pl.M(16.0f));
                break;
            case 8:
                mrc mrcVar = (mrc) obj;
                float f2 = mrcVar.R;
                if (f2 >= 0.0f) {
                    if (f2 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        break;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), mrcVar.R);
                        break;
                    }
                } else if (mrcVar.N) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), mrcVar.N ? pl.M(4.0f) : 0.0f);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    break;
                }
            default:
                ztc ztcVar = (ztc) obj;
                float f3 = ztcVar.b;
                float f4 = ztcVar.P;
                if (f3 < 1.0f) {
                    outline.setRect((int) f4, (int) ztcVar.O, (int) (view.getMeasuredWidth() - ztcVar.P), (int) (view.getMeasuredHeight() - ztcVar.O));
                    break;
                } else {
                    outline.setRoundRect((int) f4, (int) ztcVar.O, (int) (view.getMeasuredWidth() - ztcVar.P), (int) (view.getMeasuredHeight() - ztcVar.O), ztcVar.b);
                    break;
                }
        }
    }
}
