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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gc implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        a aVar;
        oo9 oo9Var;
        za zaVar;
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
                hc hcVar = (hc) obj;
                View view = hcVar.b;
                int[] iArr = hcVar.r;
                view.getLocationInWindow(iArr);
                int i2 = iArr[1];
                if (i2 != hcVar.s) {
                    hcVar.s = i2;
                    w4b w4bVar = hcVar.c;
                    if (w4bVar.d != null && (actionBarPopupWindow$ActionBarPopupWindowLayout = w4bVar.f) != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() == w4bVar && w4bVar.getWidth() != 0) {
                        w4bVar.onMeasure(View.MeasureSpec.makeMeasureSpec(w4bVar.getWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(w4bVar.getHeight(), TLObject.FLAG_30));
                        w4bVar.onLayout(false, w4bVar.getLeft(), w4bVar.getTop(), w4bVar.getRight(), w4bVar.getBottom());
                        w4bVar.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                qe qeVar = (qe) obj;
                if (qeVar.w.H0 != null && qeVar.a()) {
                    qeVar.invalidate();
                    break;
                }
                break;
            case 2:
                cf cfVar = (cf) obj;
                if (cfVar.h != null) {
                    ViewTreeObserver viewTreeObserver = cfVar.g.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnPreDrawListener(cfVar.h);
                    }
                    cfVar.h = null;
                    cfVar.g = null;
                }
                AnimatorSet d = cfVar.d(1.0f, 1.0f, null);
                cfVar.a = d;
                d.start();
                cfVar.q();
                break;
            case 3:
                aVar = ((e) ((uu1) obj).d).actionBar;
                aVar.invalidate();
                break;
            case 4:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f = ChatActivityEnterView.s9;
                qz1 qz1Var = chatActivityEnterView.j2;
                mz1 mz1Var = chatActivityEnterView.i1;
                Object[] objArr = mz1Var != null && mz1Var.getVisibility() == 0;
                if (objArr == false || chatActivityEnterView.x3) {
                    chatActivityEnterView.q7 = false;
                }
                nt3 nt3Var = chatActivityEnterView.m1;
                boolean z3 = (nt3Var == null || !nt3Var.q()) && !chatActivityEnterView.q7 && (chatActivityEnterView.x3 || (chatActivityEnterView.n <= 0.0f && (objArr == true || chatActivityEnterView.p7)));
                if (chatActivityEnterView.p7 != z3 && chatActivityEnterView.j7 != null) {
                    chatActivityEnterView.p7 = z3;
                    chatActivityEnterView.v2();
                    chatActivityEnterView.requestLayout();
                }
                if (chatActivityEnterView.W0()) {
                    float e = chatActivityEnterView.n7.e(!chatActivityEnterView.p7);
                    go goVar = chatActivityEnterView.m7;
                    nt3 nt3Var2 = chatActivityEnterView.m1;
                    if (nt3Var2 != null && nt3Var2.q()) {
                        z = true;
                    }
                    float e2 = goVar.e(z);
                    float max = Math.max(Math.min(Math.min(1.0f, chatActivityEnterView.n), e), e2);
                    float max2 = Math.max(Math.min(chatActivityEnterView.h, e), e2);
                    yc ycVar = chatActivityEnterView.j7;
                    xc xcVar = ycVar.d;
                    xcVar.setScaleX(max2);
                    xcVar.setScaleY(max2);
                    ycVar.setAlpha(max);
                    if (qz1Var != null && (qz1Var.getAlpha() != max || qz1Var.getScaleX() != max2 || qz1Var.getScaleY() != max2)) {
                        qz1Var.animate().cancel();
                        chatActivityEnterView.n2 = max;
                        qz1Var.setAlpha(max);
                        qz1Var.setScaleX(max2);
                        qz1Var.setScaleY(max2);
                        break;
                    }
                }
                break;
            case 5:
                t42 t42Var = (t42) obj;
                n00 n00Var = t42Var.i3;
                t42Var.S();
                if (t42Var.K1 != null) {
                    if (n00Var.j != t42Var.c4) {
                        t42Var.t1();
                    }
                    t42Var.C(n00Var);
                }
                RectF rectF = t42Var.r4;
                RectF rectF2 = t42Var.s4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t42Var.s1;
                q82 q82Var = chatAttachAlertPhotoLayout != null ? chatAttachAlertPhotoLayout.T : null;
                if (chatAttachAlertPhotoLayout != null && q82Var != null && !t42Var.o1 && n00Var.x && t42Var.K1 == chatAttachAlertPhotoLayout && t42Var.L1 == null && !n00Var.m && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && q82Var.getVisibility() == 0 && q82Var.getAlpha() == 1.0f && q82Var.getTranslationX() == 0.0f && q82Var.getScaleX() == 1.0f && q82Var.getScaleY() == 1.0f && q82Var.getWidth() > 0 && q82Var.getHeight() > 0 && !q82Var.f1()) {
                    z2 = true;
                }
                if (z2) {
                    float x = q82Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + q82Var.getY();
                    rectF2.set(x + 1.0f, n00Var.u + an.M(24.0f) + 1.0f, (x + q82Var.getWidth()) - 1.0f, (q82Var.getHeight() + y) - 1.0f);
                    z2 = !rectF2.isEmpty();
                    r7 = y;
                }
                if (z2 != t42Var.t4 || (z2 && !rectF2.equals(rectF))) {
                    t42Var.t4 = z2;
                    if (z2) {
                        rectF.set(rectF2);
                        t42Var.u4 = ((rectF.top - 1.0f) - r7) - 1.0f;
                    } else {
                        t42Var.u4 = Float.NaN;
                    }
                    t42Var.d.invalidate();
                    if (q82Var != null) {
                        q82Var.invalidate();
                        break;
                    }
                }
                break;
            case 6:
                a82 a82Var = (a82) obj;
                n72 n72Var = a82Var.d.l2;
                r7 = n72Var != null ? n72Var.d : 0.0f;
                if (r7 != a82Var.U0) {
                    a82Var.U0 = r7;
                    a82Var.x0();
                    break;
                }
                break;
            case 7:
                Field field = EditTextBoldCursor.I1;
                rt4 rt4Var = ((EditTextBoldCursor) obj).c1;
                if (rt4Var != null) {
                    rt4Var.c();
                    break;
                }
                break;
            case 8:
                ((u66) obj).invalidate();
                break;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity.r4();
                profileActivity.s4();
                break;
            case 10:
                k3b k3bVar = (k3b) obj;
                if (k3bVar.a && k3bVar.b > 0) {
                    k3bVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                k3bVar.s();
                if (k3bVar.k0 && (oo9Var = k3bVar.I) != null && !oo9Var.g0()) {
                    float p = k3bVar.p();
                    if (!Float.isInfinite(p)) {
                        k3bVar.k0 = false;
                        k3bVar.u(k3bVar.I, Math.round(p - k3bVar.b0));
                        k3bVar.C();
                    }
                }
                if (k3bVar.a && k3bVar.b > 0) {
                    k3bVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    k3bVar.b--;
                    k3bVar.c++;
                    break;
                }
                break;
            case 11:
                ((elb) obj).B0();
                break;
            case 12:
                pxe pxeVar = (pxe) ((mtd) obj).b;
                if (pxeVar.J) {
                    pxeVar.l1();
                    break;
                }
                break;
            case 13:
                dxe dxeVar = (dxe) obj;
                pxe pxeVar2 = dxeVar.e;
                if (pxeVar2.i0 != null && (zaVar = pxeVar2.a) != null) {
                    boolean z4 = pxeVar2.z0 && !zaVar.canScrollVertically(1);
                    if (pxeVar2.k0 != z4) {
                        pxeVar2.k0 = z4;
                        pxeVar2.i0.animate().cancel();
                        pj6 pj6Var = pxeVar2.i0;
                        if (z4) {
                            pj6Var.setVisibility(0);
                            pxeVar2.i0.animate().alpha(1.0f).setDuration(180L).setInterpolator(d93.g).start();
                        } else {
                            pj6Var.setAlpha(0.0f);
                            pxeVar2.i0.setVisibility(4);
                        }
                    }
                }
                pxeVar2.t1();
                View m = pxeVar2.a.i3.m(pxeVar2.h);
                if (m != null) {
                    r7 = m.getY();
                    i = m.getHeight();
                }
                if (m != dxeVar.a || r7 != dxeVar.b || i != dxeVar.c) {
                    dxeVar.a = m;
                    dxeVar.b = r7;
                    dxeVar.c = i;
                    pxeVar2.m1();
                    break;
                }
                break;
            case 14:
                uze uzeVar = (uze) obj;
                cye cyeVar = uzeVar.c;
                float cardRotationX = cyeVar.getCardRotationX();
                float cardRotationY = cyeVar.getCardRotationY();
                if (cardRotationX != uzeVar.e0 || cardRotationY != uzeVar.f0) {
                    uzeVar.e0 = cardRotationX;
                    uzeVar.f0 = cardRotationY;
                    uzeVar.P.invalidate();
                    break;
                }
                break;
            case 15:
                c1f c1fVar = (c1f) ((h7) obj).c;
                h7 h7Var = c1fVar.x;
                if (h7Var != null && c1fVar.d0 != null && h7Var.getHeight() > 0 && c1fVar.d0.getHeight() > 0) {
                    float currentActionBarHeight = a.getCurrentActionBarHeight() + c1fVar.getSimpleGlassTopInset();
                    if (c1fVar.w.getVisibility() == 0) {
                        currentActionBarHeight = Math.max(currentActionBarHeight, (c1fVar.w.getScaleY() * (c1fVar.w.getContentBottom() - c1fVar.w.getPivotY())) + c1fVar.w.getPivotY() + c1fVar.w.getY());
                    }
                    float max3 = Math.max(0.0f, Math.min(c1fVar.fragmentView.getHeight() - c1fVar.fragmentView.getPaddingBottom(), c1fVar.d0.getY()) - currentActionBarHeight);
                    float min = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(an.M(12.0f), max3 / 4.0f) * 2.0f)) / c1fVar.x.getHeight());
                    c1fVar.x.setPivotX(r3.getWidth() / 2.0f);
                    c1fVar.x.setPivotY(r3.getHeight() / 2.0f);
                    c1fVar.x.setScaleX(min);
                    c1fVar.x.setScaleY(min);
                    c1fVar.x.setTranslationY((((max3 / 2.0f) + currentActionBarHeight) - r2.getTop()) - (c1fVar.x.getHeight() / 2.0f));
                }
                if (c1fVar.e0 != null || c1fVar.f0 < 1.0f) {
                    c1fVar.O0();
                    break;
                }
                break;
            default:
                r1f r1fVar = (r1f) obj;
                csd csdVar = r1fVar.n;
                if (csdVar != null && r1fVar.I != null && csdVar.getHeight() > 0 && r1fVar.I.getHeight() > 0) {
                    float max4 = Math.max(a.getCurrentActionBarHeight() + r1fVar.getSimpleGlassTopInset(), r1fVar.r.getY() + r1fVar.r.getHeight());
                    float max5 = Math.max(0.0f, Math.min(r1fVar.fragmentView.getHeight() - r1fVar.fragmentView.getPaddingBottom(), r1fVar.I.getY()) - max4);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max5 - (Math.min(an.M(12.0f), max5 / 4.0f) * 2.0f)) / r1fVar.n.getHeight());
                    r1fVar.n.setPivotX(r3.getWidth() / 2.0f);
                    r1fVar.n.setPivotY(r3.getHeight() / 2.0f);
                    r1fVar.n.setScaleX(min2);
                    r1fVar.n.setScaleY(min2);
                    r1fVar.n.setTranslationY((((max5 / 2.0f) + max4) - r2.getTop()) - (r1fVar.n.getHeight() / 2.0f));
                    break;
                }
                break;
        }
        return true;
    }
}
