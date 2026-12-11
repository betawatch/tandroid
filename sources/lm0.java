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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lm0 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lm0(Object obj, byte b) {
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
                ((rm0) obj).getOutline(outline);
                break;
            case 1:
                f6a f6aVar = (f6a) obj;
                zs0 zs0Var = (zs0) f6aVar.c;
                RectF rectF = (RectF) f6aVar.b;
                r63 r63Var = zs0.F;
                zs0Var.j0(rectF);
                dq dqVar = zs0Var.s;
                if (dqVar != null) {
                    float height = ((RectF) dqVar.a).height() / 2.0f;
                    float n0 = zs0Var.n0();
                    r6 = Math.min(am.U1(height, n0, zs0Var.x), Math.max(height, n0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, r6);
                break;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((za1) obj).d);
                break;
            case 3:
                hw1 hw1Var = (hw1) obj;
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
                    outline.setOval(0, 0, am.e3(hw1Var.f8(), hw1Var.U7()), am.e3(hw1Var.f8(), hw1Var.U7()));
                    break;
                }
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                b32 b32Var = chatAttachAlertPhotoLayout.d;
                float f = b32Var.P1[1];
                wc1 wc1Var = b32Var.G4;
                int min = (int) Math.min((b32Var.d.getTranslationY() + (f - (wc1Var != null ? wc1Var.d() + am.M(16.0f) : 0.0f))) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.n0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.p0) {
                    min = am.X1(chatAttachAlertPhotoLayout.q0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.p0;
                if (z) {
                    RectF rectF2 = am.P;
                    rectF2.set(ah4.A(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.G1), Math.max(chatAttachAlertPhotoLayout.D1, chatAttachAlertPhotoLayout.r0(view)), chatAttachAlertPhotoLayout.F1, Math.min(chatAttachAlertPhotoLayout.E1, chatAttachAlertPhotoLayout.q0(view)));
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    break;
                } else if (!z && !chatAttachAlertPhotoLayout.n0) {
                    int M = am.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.l0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    break;
                }
            case 5:
                int M2 = am.M(16.0f);
                n72 n72Var = (n72) obj;
                if (!(view.getTag() instanceof Integer) || n72Var.N(((Integer) view.getTag()).intValue()) != 0) {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    break;
                } else {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    break;
                }
                break;
            case 6:
                outline.setRoundRect(0, ((ya7) obj).U + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), am.M(8.0f));
                break;
            case 7:
                int M3 = am.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) obj)).actionBar;
                outline.setRoundRect(M3, am.M(12.0f) + aVar.getBottom(), view.getWidth() - am.M(12.0f), am.M(16.0f) + view.getMeasuredHeight(), am.M(16.0f));
                break;
            case 8:
                dsc dscVar = (dsc) obj;
                float f2 = dscVar.R;
                if (f2 >= 0.0f) {
                    if (f2 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        break;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), dscVar.R);
                        break;
                    }
                } else if (dscVar.N) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), dscVar.N ? am.M(4.0f) : 0.0f);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    break;
                }
            default:
                puc pucVar = (puc) obj;
                float f3 = pucVar.b;
                float f4 = pucVar.P;
                if (f3 < 1.0f) {
                    outline.setRect((int) f4, (int) pucVar.O, (int) (view.getMeasuredWidth() - pucVar.P), (int) (view.getMeasuredHeight() - pucVar.O));
                    break;
                } else {
                    outline.setRoundRect((int) f4, (int) pucVar.O, (int) (view.getMeasuredWidth() - pucVar.P), (int) (view.getMeasuredHeight() - pucVar.O), pucVar.b);
                    break;
                }
        }
    }
}
