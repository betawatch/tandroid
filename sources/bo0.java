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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bo0 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bo0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        a aVar;
        switch (this.a) {
            case 0:
                ((ho0) this.b).getOutline(outline);
                break;
            case 1:
                xfa xfaVar = (xfa) this.b;
                mu0 mu0Var = (mu0) xfaVar.c;
                RectF rectF = (RectF) xfaVar.b;
                k93 k93Var = mu0.I;
                mu0Var.p0(rectF);
                fr frVar = mu0Var.s;
                if (frVar != null) {
                    float height = ((RectF) frVar.a).height() / 2.0f;
                    float t0 = mu0Var.t0();
                    r6 = Math.min(cn.V1(height, t0, mu0Var.x), Math.max(height, t0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, r6);
                break;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((qc1) this.b).d);
                break;
            case 3:
                wx1 wx1Var = (wx1) this.b;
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
                    outline.setOval(0, 0, cn.f3(wx1Var.m8(), xwa.B0), cn.f3(wx1Var.m8(), xwa.B0));
                    break;
                }
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                y42 y42Var = chatAttachAlertPhotoLayout.d;
                float f = y42Var.S1[1];
                ne1 ne1Var = y42Var.J4;
                int min = (int) Math.min((y42Var.d.getTranslationY() + (f - (ne1Var != null ? ne1Var.d() + cn.M(16.0f) : 0.0f))) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.q0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.s0) {
                    min = cn.Y1(chatAttachAlertPhotoLayout.t0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.s0;
                if (z) {
                    RectF rectF2 = cn.P;
                    rectF2.set(pl4.z(1.0f, chatAttachAlertPhotoLayout.t0, 0.0f, chatAttachAlertPhotoLayout.P1), Math.max(chatAttachAlertPhotoLayout.M1, chatAttachAlertPhotoLayout.v0(view)), chatAttachAlertPhotoLayout.O1, Math.min(chatAttachAlertPhotoLayout.N1, chatAttachAlertPhotoLayout.t0(view)));
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    break;
                } else if (!z && !chatAttachAlertPhotoLayout.q0) {
                    int M = cn.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.o0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    break;
                }
                break;
            case 5:
                int M2 = cn.M(16.0f);
                l92 l92Var = (l92) this.b;
                if (!(view.getTag() instanceof Integer) || l92Var.O(((Integer) view.getTag()).intValue()) != 0) {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    break;
                } else {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    break;
                }
                break;
            case 6:
                if (((s) this.b).Y1 != null) {
                    outline.setRect(0, 0, view.getWidth(), view.getHeight());
                    break;
                } else {
                    outline.setOval(0, 0, view.getWidth(), view.getHeight());
                    break;
                }
            case 7:
                outline.setRoundRect(0, ((mi7) this.b).a0 + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), cn.M(8.0f));
                break;
            case 8:
                int M3 = cn.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) this.b)).actionBar;
                outline.setRoundRect(M3, cn.M(12.0f) + aVar.getBottom(), view.getWidth() - cn.M(12.0f), cn.M(16.0f) + view.getMeasuredHeight(), cn.M(16.0f));
                break;
            case 9:
                o5d o5dVar = (o5d) this.b;
                float f2 = o5dVar.U;
                if (f2 >= 0.0f) {
                    if (f2 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        break;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), o5dVar.U);
                        break;
                    }
                } else if (o5dVar.Q) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), o5dVar.Q ? cn.M(4.0f) : 0.0f);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    break;
                }
            default:
                f8d f8dVar = (f8d) this.b;
                float f3 = f8dVar.b;
                float f4 = f8dVar.S;
                if (f3 < 1.0f) {
                    outline.setRect((int) f4, (int) f8dVar.R, (int) (view.getMeasuredWidth() - f8dVar.S), (int) (view.getMeasuredHeight() - f8dVar.R));
                    break;
                } else {
                    outline.setRoundRect((int) f4, (int) f8dVar.R, (int) (view.getMeasuredWidth() - f8dVar.S), (int) (view.getMeasuredHeight() - f8dVar.R), f8dVar.b);
                    break;
                }
        }
    }
}
