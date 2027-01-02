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
import org.telegram.ui.Components.s;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tm0 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tm0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        a aVar;
        switch (this.a) {
            case 0:
                ((zm0) this.b).getOutline(outline);
                break;
            case 1:
                ey9 ey9Var = (ey9) this.b;
                ws0 ws0Var = (ws0) ey9Var.c;
                RectF rectF = (RectF) ey9Var.b;
                q33 q33Var = ws0.I;
                ws0Var.p0(rectF);
                sq sqVar = ws0Var.s;
                if (sqVar != null) {
                    float height = ((RectF) sqVar.a).height() / 2.0f;
                    float u0 = ws0Var.u0();
                    r7 = Math.min(pm.V1(height, u0, ws0Var.x), Math.max(height, u0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, r7);
                break;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((ka1) this.b).d);
                break;
            case 3:
                ku1 ku1Var = (ku1) this.b;
                ImageReceiver imageReceiver = (ImageReceiver) view.getTag(R.id.parent_tag);
                if (imageReceiver != null) {
                    int[] iArr = imageReceiver.a1;
                    int i = 0;
                    for (int i2 = 0; i2 < 4; i2++) {
                        i = Math.max(i, iArr[i2]);
                    }
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), i);
                    break;
                } else {
                    outline.setOval(0, 0, pm.g3(ku1Var.p8(), yda.B0), pm.g3(ku1Var.p8(), yda.B0));
                    break;
                }
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                f12 f12Var = chatAttachAlertPhotoLayout.d;
                float f = f12Var.S1[1];
                gc1 gc1Var = f12Var.J4;
                int min = (int) Math.min((f12Var.d.getTranslationY() + (f - (gc1Var != null ? gc1Var.d() + pm.M(16.0f) : 0.0f))) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.q0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.s0) {
                    min = pm.Y1(chatAttachAlertPhotoLayout.t0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.s0;
                if (z) {
                    RectF rectF2 = pm.P;
                    rectF2.set(vd4.A(1.0f, chatAttachAlertPhotoLayout.t0, 0.0f, chatAttachAlertPhotoLayout.P1), Math.max(chatAttachAlertPhotoLayout.M1, chatAttachAlertPhotoLayout.v0(view)), chatAttachAlertPhotoLayout.O1, Math.min(chatAttachAlertPhotoLayout.N1, chatAttachAlertPhotoLayout.u0(view)));
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    break;
                } else if (!z && !chatAttachAlertPhotoLayout.q0) {
                    int M = pm.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.o0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    break;
                }
                break;
            case 5:
                int M2 = pm.M(16.0f);
                p52 p52Var = (p52) this.b;
                if (!(view.getTag() instanceof Integer) || p52Var.O(((Integer) view.getTag()).intValue()) != 0) {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    break;
                } else {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    break;
                }
                break;
            case 6:
                if (((s) this.b).Z1 != null) {
                    outline.setRect(0, 0, view.getWidth(), view.getHeight());
                    break;
                } else {
                    outline.setOval(0, 0, view.getWidth(), view.getHeight());
                    break;
                }
            case 7:
                outline.setRoundRect(0, ((f67) this.b).a0 + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), pm.M(8.0f));
                break;
            case 8:
                int M3 = pm.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) this.b)).actionBar;
                outline.setRoundRect(M3, pm.M(12.0f) + aVar.getBottom(), view.getWidth() - pm.M(12.0f), pm.M(16.0f) + view.getMeasuredHeight(), pm.M(16.0f));
                break;
            case 9:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (1.0f - ((vq9) this.b).X) * pm.M(12.0f));
                break;
            case 10:
                usf usfVar = (usf) this.b;
                float f2 = usfVar.U;
                if (f2 >= 0.0f) {
                    if (f2 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        break;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), usfVar.U);
                        break;
                    }
                } else if (usfVar.Q) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), usfVar.Q ? pm.M(4.0f) : 0.0f);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    break;
                }
            default:
                fvf fvfVar = (fvf) this.b;
                float f3 = fvfVar.b;
                float f4 = fvfVar.S;
                if (f3 < 1.0f) {
                    outline.setRect((int) f4, (int) fvfVar.R, (int) (view.getMeasuredWidth() - fvfVar.S), (int) (view.getMeasuredHeight() - fvfVar.R));
                    break;
                } else {
                    outline.setRoundRect((int) f4, (int) fvfVar.R, (int) (view.getMeasuredWidth() - fvfVar.S), (int) (view.getMeasuredHeight() - fvfVar.R), fvfVar.b);
                    break;
                }
        }
    }
}
