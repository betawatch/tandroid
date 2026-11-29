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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dm0 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dm0(Object obj, byte b) {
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
                ((jm0) obj).getOutline(outline);
                break;
            case 1:
                su suVar = (su) obj;
                rs0 rs0Var = (rs0) suVar.c;
                RectF rectF = (RectF) suVar.b;
                r53 r53Var = rs0.F;
                rs0Var.i0(rectF);
                eq eqVar = rs0Var.s;
                if (eqVar != null) {
                    float height = ((RectF) eqVar.a).height() / 2.0f;
                    float m0 = rs0Var.m0();
                    r5 = Math.min(hm.R1(height, m0, rs0Var.x), Math.max(height, m0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, r5);
                break;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((qa1) obj).d);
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
                    outline.setOval(0, 0, hm.b3(zv1Var.f8(), zv1Var.U7()), hm.b3(zv1Var.f8(), zv1Var.U7()));
                    break;
                }
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                o22 o22Var = chatAttachAlertPhotoLayout.b;
                float f = o22Var.D2[1];
                nc1 nc1Var = o22Var.B4;
                int min = (int) Math.min((o22Var.b.getTranslationY() + ((f - (nc1Var != null ? nc1Var.d() + hm.L(16.0f) : 0.0f)) + chatAttachAlertPhotoLayout.b1)) - chatAttachAlertPhotoLayout.Q.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.c0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.e0) {
                    min = hm.U1(chatAttachAlertPhotoLayout.f0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.e0;
                if (z) {
                    RectF rectF2 = hm.P;
                    float f2 = chatAttachAlertPhotoLayout.u1;
                    float f3 = 1.0f - chatAttachAlertPhotoLayout.f0;
                    rectF2.set((0.0f * f3) + f2, (f3 * chatAttachAlertPhotoLayout.a0) + chatAttachAlertPhotoLayout.r1, chatAttachAlertPhotoLayout.t1, chatAttachAlertPhotoLayout.s1);
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    break;
                } else if (!z && !chatAttachAlertPhotoLayout.c0) {
                    int L = hm.L(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.a0, view.getMeasuredWidth() + L, Math.min(min, view.getMeasuredHeight()) + L, L);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    break;
                }
                break;
            case 5:
                ma8 ma8Var = (ma8) view;
                if (ma8Var.getTag() != null) {
                    int intValue = ((Integer) ma8Var.getTag()).intValue();
                    x62 x62Var = (x62) obj;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = x62Var.w;
                    if (x62Var.d && chatAttachAlertPhotoLayout2.U0 == chatAttachAlertPhotoLayout2.V0 && !chatAttachAlertPhotoLayout2.P0) {
                        intValue++;
                    }
                    if (chatAttachAlertPhotoLayout2.l1) {
                        intValue++;
                    }
                    if (intValue == 0) {
                        int L2 = hm.L(16.0f);
                        outline.setRoundRect(0, 0, view.getMeasuredWidth() + L2, view.getMeasuredHeight() + L2, L2);
                        break;
                    } else if (intValue == chatAttachAlertPhotoLayout2.N0 - 1) {
                        int L3 = hm.L(16.0f);
                        outline.setRoundRect(-L3, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + L3, L3);
                        break;
                    } else {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        break;
                    }
                }
                break;
            case 6:
                outline.setRoundRect(0, ((n77) obj).U + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), hm.L(8.0f));
                break;
            case 7:
                int L4 = hm.L(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) obj)).actionBar;
                outline.setRoundRect(L4, hm.L(12.0f) + aVar.getBottom(), view.getWidth() - hm.L(12.0f), hm.L(16.0f) + view.getMeasuredHeight(), hm.L(16.0f));
                break;
            case 8:
                wmc wmcVar = (wmc) obj;
                float f4 = wmcVar.R;
                if (f4 >= 0.0f) {
                    if (f4 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        break;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), wmcVar.R);
                        break;
                    }
                } else if (wmcVar.N) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), wmcVar.N ? hm.L(4.0f) : 0.0f);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    break;
                }
            default:
                kpc kpcVar = (kpc) obj;
                float f5 = kpcVar.b;
                float f6 = kpcVar.P;
                if (f5 < 1.0f) {
                    outline.setRect((int) f6, (int) kpcVar.O, (int) (view.getMeasuredWidth() - kpcVar.P), (int) (view.getMeasuredHeight() - kpcVar.O));
                    break;
                } else {
                    outline.setRoundRect((int) f6, (int) kpcVar.O, (int) (view.getMeasuredWidth() - kpcVar.P), (int) (view.getMeasuredHeight() - kpcVar.O), kpcVar.b);
                    break;
                }
        }
    }
}
