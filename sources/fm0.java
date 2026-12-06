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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fm0 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fm0(Object obj, byte b) {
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
                ((lm0) obj).getOutline(outline);
                break;
            case 1:
                ku kuVar = (ku) obj;
                us0 us0Var = (us0) kuVar.c;
                RectF rectF = (RectF) kuVar.b;
                n63 n63Var = us0.F;
                us0Var.i0(rectF);
                wp wpVar = us0Var.s;
                if (wpVar != null) {
                    float height = ((RectF) wpVar.a).height() / 2.0f;
                    float m0 = us0Var.m0();
                    r6 = Math.min(ul.T1(height, m0, us0Var.x), Math.max(height, m0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, r6);
                break;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((ua1) obj).d);
                break;
            case 3:
                gw1 gw1Var = (gw1) obj;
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
                    outline.setOval(0, 0, ul.d3(gw1Var.e8(), gw1Var.T7()), ul.d3(gw1Var.e8(), gw1Var.T7()));
                    break;
                }
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                b32 b32Var = chatAttachAlertPhotoLayout.d;
                float f = b32Var.P1[1];
                rc1 rc1Var = b32Var.G4;
                int min = (int) Math.min((b32Var.d.getTranslationY() + (f - (rc1Var != null ? rc1Var.d() + ul.M(16.0f) : 0.0f))) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.n0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.p0) {
                    min = ul.W1(chatAttachAlertPhotoLayout.q0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.p0;
                if (z) {
                    RectF rectF2 = ul.P;
                    rectF2.set(xg4.A(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.G1), Math.max(chatAttachAlertPhotoLayout.D1, chatAttachAlertPhotoLayout.r0(view)), chatAttachAlertPhotoLayout.F1, Math.min(chatAttachAlertPhotoLayout.E1, chatAttachAlertPhotoLayout.q0(view)));
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    break;
                } else if (!z && !chatAttachAlertPhotoLayout.n0) {
                    int M = ul.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.l0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    break;
                }
            case 5:
                int M2 = ul.M(16.0f);
                m72 m72Var = (m72) obj;
                if (!(view.getTag() instanceof Integer) || m72Var.N(((Integer) view.getTag()).intValue()) != 0) {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    break;
                } else {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    break;
                }
                break;
            case 6:
                outline.setRoundRect(0, ((ga7) obj).U + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), ul.M(8.0f));
                break;
            case 7:
                int M3 = ul.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) obj)).actionBar;
                outline.setRoundRect(M3, ul.M(12.0f) + aVar.getBottom(), view.getWidth() - ul.M(12.0f), ul.M(16.0f) + view.getMeasuredHeight(), ul.M(16.0f));
                break;
            case 8:
                urc urcVar = (urc) obj;
                float f2 = urcVar.R;
                if (f2 >= 0.0f) {
                    if (f2 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        break;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), urcVar.R);
                        break;
                    }
                } else if (urcVar.N) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), urcVar.N ? ul.M(4.0f) : 0.0f);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    break;
                }
            default:
                guc gucVar = (guc) obj;
                float f3 = gucVar.b;
                float f4 = gucVar.P;
                if (f3 < 1.0f) {
                    outline.setRect((int) f4, (int) gucVar.O, (int) (view.getMeasuredWidth() - gucVar.P), (int) (view.getMeasuredHeight() - gucVar.O));
                    break;
                } else {
                    outline.setRoundRect((int) f4, (int) gucVar.O, (int) (view.getMeasuredWidth() - gucVar.P), (int) (view.getMeasuredHeight() - gucVar.O), gucVar.b);
                    break;
                }
        }
    }
}
