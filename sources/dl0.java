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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dl0 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dl0(Object obj, byte b) {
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
                ((jl0) obj).getOutline(outline);
                break;
            case 1:
                st stVar = (st) obj;
                rr0 rr0Var = (rr0) stVar.c;
                RectF rectF = (RectF) stVar.b;
                t43 t43Var = rr0.F;
                rr0Var.g0(rectF);
                ep epVar = rr0Var.s;
                if (epVar != null) {
                    float height = ((RectF) epVar.a).height() / 2.0f;
                    float k0 = rr0Var.k0();
                    r5 = Math.min(gl.S1(height, k0, rr0Var.x), Math.max(height, k0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, r5);
                break;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((q91) obj).d);
                break;
            case 3:
                cv1 cv1Var = (cv1) obj;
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
                    outline.setOval(0, 0, gl.c3(cv1Var.e8(), cv1Var.T7()), gl.c3(cv1Var.e8(), cv1Var.T7()));
                    break;
                }
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                s12 s12Var = chatAttachAlertPhotoLayout.b;
                float f = s12Var.D2[1];
                ob1 ob1Var = s12Var.B4;
                int min = (int) Math.min((s12Var.b.getTranslationY() + ((f - (ob1Var != null ? ob1Var.d() + gl.M(16.0f) : 0.0f)) + chatAttachAlertPhotoLayout.X0)) - chatAttachAlertPhotoLayout.Q.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.c0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.e0) {
                    min = gl.V1(chatAttachAlertPhotoLayout.f0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.e0;
                if (z) {
                    RectF rectF2 = gl.P;
                    float f2 = chatAttachAlertPhotoLayout.q1;
                    float f3 = 1.0f - chatAttachAlertPhotoLayout.f0;
                    rectF2.set((0.0f * f3) + f2, (f3 * chatAttachAlertPhotoLayout.a0) + chatAttachAlertPhotoLayout.n1, chatAttachAlertPhotoLayout.p1, chatAttachAlertPhotoLayout.o1);
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    break;
                } else if (!z && !chatAttachAlertPhotoLayout.c0) {
                    int M = gl.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.a0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    break;
                }
                break;
            case 5:
                ba8 ba8Var = (ba8) view;
                if (ba8Var.getTag() != null) {
                    int intValue = ((Integer) ba8Var.getTag()).intValue();
                    a62 a62Var = (a62) obj;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = a62Var.w;
                    if (a62Var.d && chatAttachAlertPhotoLayout2.U0 == chatAttachAlertPhotoLayout2.V0 && !chatAttachAlertPhotoLayout2.P0) {
                        intValue++;
                    }
                    if (chatAttachAlertPhotoLayout2.h1) {
                        intValue++;
                    }
                    if (intValue == 0) {
                        int M2 = gl.M(16.0f);
                        outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                        break;
                    } else if (intValue == chatAttachAlertPhotoLayout2.N0 - 1) {
                        int M3 = gl.M(16.0f);
                        outline.setRoundRect(-M3, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M3, M3);
                        break;
                    } else {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        break;
                    }
                }
                break;
            case 6:
                outline.setRoundRect(0, ((t67) obj).U + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), gl.M(8.0f));
                break;
            case 7:
                int M4 = gl.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) obj)).actionBar;
                outline.setRoundRect(M4, gl.M(12.0f) + aVar.getBottom(), view.getWidth() - gl.M(12.0f), gl.M(16.0f) + view.getMeasuredHeight(), gl.M(16.0f));
                break;
            case 8:
                mmc mmcVar = (mmc) obj;
                float f4 = mmcVar.R;
                if (f4 >= 0.0f) {
                    if (f4 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        break;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), mmcVar.R);
                        break;
                    }
                } else if (mmcVar.N) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), mmcVar.N ? gl.M(4.0f) : 0.0f);
                    break;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    break;
                }
            default:
                apc apcVar = (apc) obj;
                float f5 = apcVar.b;
                float f6 = apcVar.P;
                if (f5 < 1.0f) {
                    outline.setRect((int) f6, (int) apcVar.O, (int) (view.getMeasuredWidth() - apcVar.P), (int) (view.getMeasuredHeight() - apcVar.O));
                    break;
                } else {
                    outline.setRoundRect((int) f6, (int) apcVar.O, (int) (view.getMeasuredWidth() - apcVar.P), (int) (view.getMeasuredHeight() - apcVar.O), apcVar.b);
                    break;
                }
        }
    }
}
