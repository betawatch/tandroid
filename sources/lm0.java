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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                n7a n7aVar = (n7a) obj;
                zs0 zs0Var = (zs0) n7aVar.c;
                RectF rectF = (RectF) n7aVar.b;
                f73 f73Var = zs0.F;
                zs0Var.j0(rectF);
                eq eqVar = zs0Var.s;
                if (eqVar != null) {
                    float height = ((RectF) eqVar.a).height() / 2.0f;
                    float n0 = zs0Var.n0();
                    r6 = Math.min(bm.U1(height, n0, zs0Var.x), Math.max(height, n0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, r6);
                break;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((cb1) obj).d);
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
                    outline.setOval(0, 0, bm.e3(gw1Var.b8(), gw1Var.Q7()), bm.e3(gw1Var.b8(), gw1Var.Q7()));
                    break;
                }
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                b32 b32Var = chatAttachAlertPhotoLayout.d;
                float f = b32Var.P1[1];
                zc1 zc1Var = b32Var.G4;
                int min = (int) Math.min((b32Var.d.getTranslationY() + (f - (zc1Var != null ? zc1Var.d() + bm.M(16.0f) : 0.0f))) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.n0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.p0) {
                    min = bm.X1(chatAttachAlertPhotoLayout.q0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.p0;
                if (z) {
                    RectF rectF2 = bm.P;
                    rectF2.set(jo4.z(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.S1), Math.max(chatAttachAlertPhotoLayout.P1, chatAttachAlertPhotoLayout.w0(view)), chatAttachAlertPhotoLayout.R1, Math.min(chatAttachAlertPhotoLayout.Q1, chatAttachAlertPhotoLayout.v0(view)));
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
                n72 n72Var = (n72) obj;
                if (!(view.getTag() instanceof Integer) || n72Var.O(((Integer) view.getTag()).intValue()) != 0) {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    break;
                } else {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    break;
                }
                break;
            case 6:
                outline.setRoundRect(0, ((xb7) obj).U + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), bm.M(8.0f));
                break;
            case 7:
                int M3 = bm.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) obj)).actionBar;
                outline.setRoundRect(M3, bm.M(12.0f) + aVar.getBottom(), view.getWidth() - bm.M(12.0f), bm.M(16.0f) + view.getMeasuredHeight(), bm.M(16.0f));
                break;
            case 8:
                guc gucVar = (guc) obj;
                float f2 = gucVar.R;
                if (f2 >= 0.0f) {
                    if (f2 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        break;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), gucVar.R);
                        break;
                    }
                } else if (gucVar.N) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), gucVar.N ? bm.M(4.0f) : 0.0f);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    break;
                }
            default:
                twc twcVar = (twc) obj;
                float f3 = twcVar.b;
                float f4 = twcVar.P;
                if (f3 < 1.0f) {
                    outline.setRect((int) f4, (int) twcVar.O, (int) (view.getMeasuredWidth() - twcVar.P), (int) (view.getMeasuredHeight() - twcVar.O));
                    break;
                } else {
                    outline.setRoundRect((int) f4, (int) twcVar.O, (int) (view.getMeasuredWidth() - twcVar.P), (int) (view.getMeasuredHeight() - twcVar.O), twcVar.b);
                    break;
                }
        }
    }
}
