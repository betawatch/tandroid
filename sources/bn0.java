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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bn0 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bn0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        a aVar;
        switch (this.a) {
            case 0:
                ((hn0) this.b).getOutline(outline);
                break;
            case 1:
                gfa gfaVar = (gfa) this.b;
                nt0 nt0Var = (nt0) gfaVar.c;
                RectF rectF = (RectF) gfaVar.b;
                i83 i83Var = nt0.I;
                nt0Var.p0(rectF);
                fq fqVar = nt0Var.s;
                if (fqVar != null) {
                    float height = ((RectF) fqVar.a).height() / 2.0f;
                    float t0 = nt0Var.t0();
                    r6 = Math.min(cm.U1(height, t0, nt0Var.x), Math.max(height, t0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, r6);
                break;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((tb1) this.b).d);
                break;
            case 3:
                zw1 zw1Var = (zw1) this.b;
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
                    outline.setOval(0, 0, cm.e3(zw1Var.i8(), zw1Var.X7()), cm.e3(zw1Var.i8(), zw1Var.X7()));
                    break;
                }
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                d42 d42Var = chatAttachAlertPhotoLayout.d;
                float f = d42Var.S1[1];
                qd1 qd1Var = d42Var.J4;
                int min = (int) Math.min((d42Var.d.getTranslationY() + (f - (qd1Var != null ? qd1Var.d() + cm.M(16.0f) : 0.0f))) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.q0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.s0) {
                    min = cm.X1(chatAttachAlertPhotoLayout.t0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.s0;
                if (z) {
                    RectF rectF2 = cm.P;
                    rectF2.set(nk4.z(1.0f, chatAttachAlertPhotoLayout.t0, 0.0f, chatAttachAlertPhotoLayout.P1), Math.max(chatAttachAlertPhotoLayout.M1, chatAttachAlertPhotoLayout.u0(view)), chatAttachAlertPhotoLayout.O1, Math.min(chatAttachAlertPhotoLayout.N1, chatAttachAlertPhotoLayout.t0(view)));
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    break;
                } else if (!z && !chatAttachAlertPhotoLayout.q0) {
                    int M = cm.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.o0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    break;
                }
                break;
            case 5:
                int M2 = cm.M(16.0f);
                q82 q82Var = (q82) this.b;
                if (!(view.getTag() instanceof Integer) || q82Var.O(((Integer) view.getTag()).intValue()) != 0) {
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
                outline.setRoundRect(0, ((ph7) this.b).a0 + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), cm.M(8.0f));
                break;
            case 8:
                int M3 = cm.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) this.b)).actionBar;
                outline.setRoundRect(M3, cm.M(12.0f) + aVar.getBottom(), view.getWidth() - cm.M(12.0f), cm.M(16.0f) + view.getMeasuredHeight(), cm.M(16.0f));
                break;
            case 9:
                q4d q4dVar = (q4d) this.b;
                float f2 = q4dVar.U;
                if (f2 >= 0.0f) {
                    if (f2 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        break;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), q4dVar.U);
                        break;
                    }
                } else if (q4dVar.Q) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), q4dVar.Q ? cm.M(4.0f) : 0.0f);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    break;
                }
            default:
                e7d e7dVar = (e7d) this.b;
                float f3 = e7dVar.b;
                float f4 = e7dVar.S;
                if (f3 < 1.0f) {
                    outline.setRect((int) f4, (int) e7dVar.R, (int) (view.getMeasuredWidth() - e7dVar.S), (int) (view.getMeasuredHeight() - e7dVar.R));
                    break;
                } else {
                    outline.setRoundRect((int) f4, (int) e7dVar.R, (int) (view.getMeasuredWidth() - e7dVar.S), (int) (view.getMeasuredHeight() - e7dVar.R), e7dVar.b);
                    break;
                }
        }
    }
}
