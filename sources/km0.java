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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                k9a k9aVar = (k9a) obj;
                vs0 vs0Var = (vs0) k9aVar.c;
                RectF rectF = (RectF) k9aVar.b;
                a73 a73Var = vs0.F;
                vs0Var.i0(rectF);
                eq eqVar = vs0Var.s;
                if (eqVar != null) {
                    float height = ((RectF) eqVar.a).height() / 2.0f;
                    float m0 = vs0Var.m0();
                    r6 = Math.min(bm.V1(height, m0, vs0Var.x), Math.max(height, m0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, r6);
                break;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((za1) obj).d);
                break;
            case 3:
                zv1 zv1Var = (zv1) obj;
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
                    outline.setOval(0, 0, bm.f3(zv1Var.d8(), zv1Var.R7()), bm.f3(zv1Var.d8(), zv1Var.R7()));
                    break;
                }
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                u22 u22Var = chatAttachAlertPhotoLayout.d;
                float f = u22Var.P1[1];
                wc1 wc1Var = u22Var.G4;
                int min = (int) Math.min((u22Var.d.getTranslationY() + (f - (wc1Var != null ? wc1Var.d() + bm.M(16.0f) : 0.0f))) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.n0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.p0) {
                    min = bm.Y1(chatAttachAlertPhotoLayout.q0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.p0;
                if (z) {
                    RectF rectF2 = bm.P;
                    rectF2.set(ho4.z(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.M1), Math.max(chatAttachAlertPhotoLayout.J1, chatAttachAlertPhotoLayout.v0(view)), chatAttachAlertPhotoLayout.L1, Math.min(chatAttachAlertPhotoLayout.K1, chatAttachAlertPhotoLayout.u0(view)));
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
                i72 i72Var = (i72) obj;
                if (!(view.getTag() instanceof Integer) || i72Var.O(((Integer) view.getTag()).intValue()) != 0) {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    break;
                } else {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    break;
                }
                break;
            case 6:
                outline.setRoundRect(0, ((bd7) obj).U + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), bm.M(8.0f));
                break;
            case 7:
                int M3 = bm.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) obj)).actionBar;
                outline.setRoundRect(M3, bm.M(12.0f) + aVar.getBottom(), view.getWidth() - bm.M(12.0f), bm.M(16.0f) + view.getMeasuredHeight(), bm.M(16.0f));
                break;
            case 8:
                oxc oxcVar = (oxc) obj;
                float f2 = oxcVar.R;
                if (f2 >= 0.0f) {
                    if (f2 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        break;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), oxcVar.R);
                        break;
                    }
                } else if (oxcVar.N) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), oxcVar.N ? bm.M(4.0f) : 0.0f);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    break;
                }
            default:
                c0d c0dVar = (c0d) obj;
                float f3 = c0dVar.b;
                float f4 = c0dVar.P;
                if (f3 < 1.0f) {
                    outline.setRect((int) f4, (int) c0dVar.O, (int) (view.getMeasuredWidth() - c0dVar.P), (int) (view.getMeasuredHeight() - c0dVar.O));
                    break;
                } else {
                    outline.setRoundRect((int) f4, (int) c0dVar.O, (int) (view.getMeasuredWidth() - c0dVar.P), (int) (view.getMeasuredHeight() - c0dVar.O), c0dVar.b);
                    break;
                }
        }
    }
}
