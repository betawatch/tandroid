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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class km0 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ km0(Object obj, byte b) {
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
                ((qm0) obj).getOutline(outline);
                break;
            case 1:
                pu puVar = (pu) obj;
                zs0 zs0Var = (zs0) puVar.c;
                RectF rectF = (RectF) puVar.b;
                t63 t63Var = zs0.F;
                zs0Var.i0(rectF);
                dq dqVar = zs0Var.s;
                if (dqVar != null) {
                    float height = ((RectF) dqVar.a).height() / 2.0f;
                    float m0 = zs0Var.m0();
                    r6 = Math.min(bm.U1(height, m0, zs0Var.x), Math.max(height, m0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, r6);
                break;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((za1) obj).d);
                break;
            case 3:
                kw1 kw1Var = (kw1) obj;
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
                    outline.setOval(0, 0, bm.e3(kw1Var.e8(), kw1Var.T7()), bm.e3(kw1Var.e8(), kw1Var.T7()));
                    break;
                }
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                f32 f32Var = chatAttachAlertPhotoLayout.d;
                float f = f32Var.P1[1];
                wc1 wc1Var = f32Var.G4;
                int min = (int) Math.min((f32Var.d.getTranslationY() + (f - (wc1Var != null ? wc1Var.d() + bm.M(16.0f) : 0.0f))) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.n0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.p0) {
                    min = bm.X1(chatAttachAlertPhotoLayout.q0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.p0;
                if (z) {
                    RectF rectF2 = bm.P;
                    rectF2.set(bh4.A(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.G1), Math.max(chatAttachAlertPhotoLayout.D1, chatAttachAlertPhotoLayout.r0(view)), chatAttachAlertPhotoLayout.F1, Math.min(chatAttachAlertPhotoLayout.E1, chatAttachAlertPhotoLayout.q0(view)));
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    break;
                } else if (!z && !chatAttachAlertPhotoLayout.n0) {
                    int M = bm.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.l0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    break;
                }
            case 5:
                int M2 = bm.M(16.0f);
                q72 q72Var = (q72) obj;
                if (!(view.getTag() instanceof Integer) || q72Var.N(((Integer) view.getTag()).intValue()) != 0) {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    break;
                } else {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    break;
                }
                break;
            case 6:
                outline.setRoundRect(0, ((lb7) obj).U + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), bm.M(8.0f));
                break;
            case 7:
                int M3 = bm.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) obj)).actionBar;
                outline.setRoundRect(M3, bm.M(12.0f) + aVar.getBottom(), view.getWidth() - bm.M(12.0f), bm.M(16.0f) + view.getMeasuredHeight(), bm.M(16.0f));
                break;
            case 8:
                msc mscVar = (msc) obj;
                float f2 = mscVar.R;
                if (f2 >= 0.0f) {
                    if (f2 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        break;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), mscVar.R);
                        break;
                    }
                } else if (mscVar.N) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), mscVar.N ? bm.M(4.0f) : 0.0f);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    break;
                }
            default:
                yuc yucVar = (yuc) obj;
                float f3 = yucVar.b;
                float f4 = yucVar.P;
                if (f3 < 1.0f) {
                    outline.setRect((int) f4, (int) yucVar.O, (int) (view.getMeasuredWidth() - yucVar.P), (int) (view.getMeasuredHeight() - yucVar.O));
                    break;
                } else {
                    outline.setRoundRect((int) f4, (int) yucVar.O, (int) (view.getMeasuredWidth() - yucVar.P), (int) (view.getMeasuredHeight() - yucVar.O), yucVar.b);
                    break;
                }
        }
    }
}
