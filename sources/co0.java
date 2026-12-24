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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class co0 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ co0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        a aVar;
        switch (this.a) {
            case 0:
                ((io0) this.b).getOutline(outline);
                break;
            case 1:
                wga wgaVar = (wga) this.b;
                nu0 nu0Var = (nu0) wgaVar.c;
                RectF rectF = (RectF) wgaVar.b;
                m93 m93Var = nu0.I;
                nu0Var.p0(rectF);
                fr frVar = nu0Var.s;
                if (frVar != null) {
                    float height = ((RectF) frVar.a).height() / 2.0f;
                    float t0 = nu0Var.t0();
                    r6 = Math.min(cn.V1(height, t0, nu0Var.x), Math.max(height, t0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, r6);
                break;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((sc1) this.b).d);
                break;
            case 3:
                yx1 yx1Var = (yx1) this.b;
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
                    outline.setOval(0, 0, cn.f3(yx1Var.l8(), yxa.B0), cn.f3(yx1Var.l8(), yxa.B0));
                    break;
                }
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                a52 a52Var = chatAttachAlertPhotoLayout.d;
                float f = a52Var.S1[1];
                pe1 pe1Var = a52Var.J4;
                int min = (int) Math.min((a52Var.d.getTranslationY() + (f - (pe1Var != null ? pe1Var.d() + cn.M(16.0f) : 0.0f))) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.q0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.s0) {
                    min = cn.Y1(chatAttachAlertPhotoLayout.t0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.s0;
                if (z) {
                    RectF rectF2 = cn.P;
                    rectF2.set(rl4.z(1.0f, chatAttachAlertPhotoLayout.t0, 0.0f, chatAttachAlertPhotoLayout.P1), Math.max(chatAttachAlertPhotoLayout.M1, chatAttachAlertPhotoLayout.u0(view)), chatAttachAlertPhotoLayout.O1, Math.min(chatAttachAlertPhotoLayout.N1, chatAttachAlertPhotoLayout.t0(view)));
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
                n92 n92Var = (n92) this.b;
                if (!(view.getTag() instanceof Integer) || n92Var.O(((Integer) view.getTag()).intValue()) != 0) {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    break;
                } else {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    break;
                }
                break;
            case 6:
                if (((s) this.b).V1 != null) {
                    outline.setRect(0, 0, view.getWidth(), view.getHeight());
                    break;
                } else {
                    outline.setOval(0, 0, view.getWidth(), view.getHeight());
                    break;
                }
            case 7:
                outline.setRoundRect(0, ((aj7) this.b).a0 + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), cn.M(8.0f));
                break;
            case 8:
                int M3 = cn.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) this.b)).actionBar;
                outline.setRoundRect(M3, cn.M(12.0f) + aVar.getBottom(), view.getWidth() - cn.M(12.0f), cn.M(16.0f) + view.getMeasuredHeight(), cn.M(16.0f));
                break;
            case 9:
                z6d z6dVar = (z6d) this.b;
                float f2 = z6dVar.U;
                if (f2 >= 0.0f) {
                    if (f2 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        break;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), z6dVar.U);
                        break;
                    }
                } else if (z6dVar.Q) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), z6dVar.Q ? cn.M(4.0f) : 0.0f);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    break;
                }
            default:
                r9d r9dVar = (r9d) this.b;
                float f3 = r9dVar.b;
                float f4 = r9dVar.S;
                if (f3 < 1.0f) {
                    outline.setRect((int) f4, (int) r9dVar.R, (int) (view.getMeasuredWidth() - r9dVar.S), (int) (view.getMeasuredHeight() - r9dVar.R));
                    break;
                } else {
                    outline.setRoundRect((int) f4, (int) r9dVar.R, (int) (view.getMeasuredWidth() - r9dVar.S), (int) (view.getMeasuredHeight() - r9dVar.R), r9dVar.b);
                    break;
                }
        }
    }
}
