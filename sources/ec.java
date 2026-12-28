// default package

import android.animation.AnimatorSet;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.reflect.Field;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ec implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ec(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        a aVar;
        kf9 kf9Var;
        xa xaVar;
        byte b = this.a;
        boolean z = false;
        int i = 0;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        r5 = false;
        boolean z2 = false;
        z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                fc fcVar = (fc) obj;
                View view = fcVar.b;
                int[] iArr = fcVar.r;
                view.getLocationInWindow(iArr);
                int i2 = iArr[1];
                if (i2 != fcVar.s) {
                    fcVar.s = i2;
                    vta vtaVar = fcVar.c;
                    if (vtaVar.d != null && (actionBarPopupWindow$ActionBarPopupWindowLayout = vtaVar.f) != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() == vtaVar && vtaVar.getWidth() != 0) {
                        vtaVar.onMeasure(View.MeasureSpec.makeMeasureSpec(vtaVar.getWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(vtaVar.getHeight(), TLObject.FLAG_30));
                        vtaVar.onLayout(false, vtaVar.getLeft(), vtaVar.getTop(), vtaVar.getRight(), vtaVar.getBottom());
                        vtaVar.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                me meVar = (me) obj;
                if (meVar.w.H0 != null && meVar.a()) {
                    meVar.invalidate();
                    break;
                }
                break;
            case 2:
                ye yeVar = (ye) obj;
                if (yeVar.h != null) {
                    ViewTreeObserver viewTreeObserver = yeVar.g.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnPreDrawListener(yeVar.h);
                    }
                    yeVar.h = null;
                    yeVar.g = null;
                }
                AnimatorSet d = yeVar.d(1.0f, 1.0f, null);
                yeVar.a = d;
                d.start();
                yeVar.q();
                break;
            case 3:
                aVar = ((e) ((gt1) obj).d).actionBar;
                aVar.invalidate();
                break;
            case 4:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f = ChatActivityEnterView.s9;
                vx1 vx1Var = chatActivityEnterView.j2;
                sx1 sx1Var = chatActivityEnterView.i1;
                Object[] objArr = sx1Var != null && sx1Var.getVisibility() == 0;
                if (objArr == false || chatActivityEnterView.x3) {
                    chatActivityEnterView.q7 = false;
                }
                mq3 mq3Var = chatActivityEnterView.m1;
                boolean z3 = (mq3Var == null || !mq3Var.o()) && !chatActivityEnterView.q7 && (chatActivityEnterView.x3 || (chatActivityEnterView.n <= 0.0f && (objArr == true || chatActivityEnterView.p7)));
                if (chatActivityEnterView.p7 != z3 && chatActivityEnterView.j7 != null) {
                    chatActivityEnterView.p7 = z3;
                    chatActivityEnterView.v2();
                    chatActivityEnterView.requestLayout();
                }
                if (chatActivityEnterView.W0()) {
                    float e = chatActivityEnterView.n7.e(!chatActivityEnterView.p7);
                    sn snVar = chatActivityEnterView.m7;
                    mq3 mq3Var2 = chatActivityEnterView.m1;
                    if (mq3Var2 != null && mq3Var2.o()) {
                        z = true;
                    }
                    float e2 = snVar.e(z);
                    float max = Math.max(Math.min(Math.min(1.0f, chatActivityEnterView.n), e), e2);
                    float max2 = Math.max(Math.min(chatActivityEnterView.h, e), e2);
                    uc ucVar = chatActivityEnterView.j7;
                    tc tcVar = ucVar.d;
                    tcVar.setScaleX(max2);
                    tcVar.setScaleY(max2);
                    ucVar.setAlpha(max);
                    if (vx1Var != null && (vx1Var.getAlpha() != max || vx1Var.getScaleX() != max2 || vx1Var.getScaleY() != max2)) {
                        vx1Var.animate().cancel();
                        chatActivityEnterView.n2 = max;
                        vx1Var.setAlpha(max);
                        vx1Var.setScaleX(max2);
                        vx1Var.setScaleY(max2);
                        break;
                    }
                }
                break;
            case 5:
                v22 v22Var = (v22) obj;
                yz yzVar = v22Var.i3;
                v22Var.S();
                if (v22Var.K1 != null) {
                    if (yzVar.j != v22Var.c4) {
                        v22Var.t1();
                    }
                    v22Var.C(yzVar);
                }
                RectF rectF = v22Var.r4;
                RectF rectF2 = v22Var.s4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v22Var.s1;
                q62 q62Var = chatAttachAlertPhotoLayout != null ? chatAttachAlertPhotoLayout.T : null;
                if (chatAttachAlertPhotoLayout != null && q62Var != null && !v22Var.o1 && yzVar.x && v22Var.K1 == chatAttachAlertPhotoLayout && v22Var.L1 == null && !yzVar.m && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && q62Var.getVisibility() == 0 && q62Var.getAlpha() == 1.0f && q62Var.getTranslationX() == 0.0f && q62Var.getScaleX() == 1.0f && q62Var.getScaleY() == 1.0f && q62Var.getWidth() > 0 && q62Var.getHeight() > 0 && !q62Var.f1()) {
                    z2 = true;
                }
                if (z2) {
                    float x = q62Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + q62Var.getY();
                    rectF2.set(x + 1.0f, yzVar.u + nm.M(24.0f) + 1.0f, (x + q62Var.getWidth()) - 1.0f, (q62Var.getHeight() + y) - 1.0f);
                    z2 = !rectF2.isEmpty();
                    r7 = y;
                }
                if (z2 != v22Var.t4 || (z2 && !rectF2.equals(rectF))) {
                    v22Var.t4 = z2;
                    if (z2) {
                        rectF.set(rectF2);
                        v22Var.u4 = ((rectF.top - 1.0f) - r7) - 1.0f;
                    } else {
                        v22Var.u4 = Float.NaN;
                    }
                    v22Var.d.invalidate();
                    if (q62Var != null) {
                        q62Var.invalidate();
                        break;
                    }
                }
                break;
            case 6:
                a62 a62Var = (a62) obj;
                n52 n52Var = a62Var.d.l2;
                r7 = n52Var != null ? n52Var.d : 0.0f;
                if (r7 != a62Var.U0) {
                    a62Var.U0 = r7;
                    a62Var.x0();
                    break;
                }
                break;
            case 7:
                Field field = EditTextBoldCursor.I1;
                tp4 tp4Var = ((EditTextBoldCursor) obj).c1;
                if (tp4Var != null) {
                    tp4Var.c();
                    break;
                }
                break;
            case 8:
                ((c16) obj).invalidate();
                break;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity.r4();
                profileActivity.s4();
                break;
            case 10:
                msa msaVar = (msa) obj;
                if (msaVar.a && msaVar.b > 0) {
                    msaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                msaVar.s();
                if (msaVar.k0 && (kf9Var = msaVar.I) != null && !kf9Var.g0()) {
                    float p = msaVar.p();
                    if (!Float.isInfinite(p)) {
                        msaVar.k0 = false;
                        msaVar.u(msaVar.I, Math.round(p - msaVar.b0));
                        msaVar.C();
                    }
                }
                if (msaVar.a && msaVar.b > 0) {
                    msaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    msaVar.b--;
                    msaVar.c++;
                    break;
                }
                break;
            case 11:
                ((z9b) obj).B0();
                break;
            case 12:
                cof cofVar = (cof) ((i8a) obj).c;
                if (cofVar.J) {
                    cofVar.l1();
                    break;
                }
                break;
            case 13:
                qnf qnfVar = (qnf) obj;
                cof cofVar2 = qnfVar.e;
                if (cofVar2.i0 != null && (xaVar = cofVar2.a) != null) {
                    boolean z4 = cofVar2.z0 && !xaVar.canScrollVertically(1);
                    if (cofVar2.k0 != z4) {
                        cofVar2.k0 = z4;
                        cofVar2.i0.animate().cancel();
                        kd6 kd6Var = cofVar2.i0;
                        if (z4) {
                            kd6Var.setVisibility(0);
                            cofVar2.i0.animate().alpha(1.0f).setDuration(180L).setInterpolator(h63.g).start();
                        } else {
                            kd6Var.setAlpha(0.0f);
                            cofVar2.i0.setVisibility(4);
                        }
                    }
                }
                cofVar2.t1();
                View m = cofVar2.a.i3.m(cofVar2.h);
                if (m != null) {
                    r7 = m.getY();
                    i = m.getHeight();
                }
                if (m != qnfVar.a || r7 != qnfVar.b || i != qnfVar.c) {
                    qnfVar.a = m;
                    qnfVar.b = r7;
                    qnfVar.c = i;
                    cofVar2.m1();
                    break;
                }
                break;
            case 14:
                hqf hqfVar = (hqf) obj;
                oof oofVar = hqfVar.c;
                float cardRotationX = oofVar.getCardRotationX();
                float cardRotationY = oofVar.getCardRotationY();
                if (cardRotationX != hqfVar.e0 || cardRotationY != hqfVar.f0) {
                    hqfVar.e0 = cardRotationX;
                    hqfVar.f0 = cardRotationY;
                    hqfVar.P.invalidate();
                    break;
                }
                break;
            case 15:
                nrf nrfVar = (nrf) ((f7) obj).c;
                f7 f7Var = nrfVar.x;
                if (f7Var != null && nrfVar.d0 != null && f7Var.getHeight() > 0 && nrfVar.d0.getHeight() > 0) {
                    float currentActionBarHeight = a.getCurrentActionBarHeight() + nrfVar.getSimpleGlassTopInset();
                    if (nrfVar.w.getVisibility() == 0) {
                        currentActionBarHeight = Math.max(currentActionBarHeight, (nrfVar.w.getScaleY() * (nrfVar.w.getContentBottom() - nrfVar.w.getPivotY())) + nrfVar.w.getPivotY() + nrfVar.w.getY());
                    }
                    float max3 = Math.max(0.0f, Math.min(nrfVar.fragmentView.getHeight() - nrfVar.fragmentView.getPaddingBottom(), nrfVar.d0.getY()) - currentActionBarHeight);
                    float min = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(nm.M(12.0f), max3 / 4.0f) * 2.0f)) / nrfVar.x.getHeight());
                    nrfVar.x.setPivotX(r3.getWidth() / 2.0f);
                    nrfVar.x.setPivotY(r3.getHeight() / 2.0f);
                    nrfVar.x.setScaleX(min);
                    nrfVar.x.setScaleY(min);
                    nrfVar.x.setTranslationY((((max3 / 2.0f) + currentActionBarHeight) - r2.getTop()) - (nrfVar.x.getHeight() / 2.0f));
                }
                if (nrfVar.e0 != null || nrfVar.f0 < 1.0f) {
                    nrfVar.O0();
                    break;
                }
                break;
            default:
                dsf dsfVar = (dsf) obj;
                oje ojeVar = dsfVar.n;
                if (ojeVar != null && dsfVar.I != null && ojeVar.getHeight() > 0 && dsfVar.I.getHeight() > 0) {
                    float max4 = Math.max(a.getCurrentActionBarHeight() + dsfVar.getSimpleGlassTopInset(), dsfVar.r.getY() + dsfVar.r.getHeight());
                    float max5 = Math.max(0.0f, Math.min(dsfVar.fragmentView.getHeight() - dsfVar.fragmentView.getPaddingBottom(), dsfVar.I.getY()) - max4);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max5 - (Math.min(nm.M(12.0f), max5 / 4.0f) * 2.0f)) / dsfVar.n.getHeight());
                    dsfVar.n.setPivotX(r3.getWidth() / 2.0f);
                    dsfVar.n.setPivotY(r3.getHeight() / 2.0f);
                    dsfVar.n.setScaleX(min2);
                    dsfVar.n.setScaleY(min2);
                    dsfVar.n.setTranslationY((((max5 / 2.0f) + max4) - r2.getTop()) - (dsfVar.n.getHeight() / 2.0f));
                    break;
                }
                break;
        }
        return true;
    }
}
