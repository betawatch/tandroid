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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        pn9 pn9Var;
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
                    x3b x3bVar = hcVar.c;
                    if (x3bVar.d != null && (actionBarPopupWindow$ActionBarPopupWindowLayout = x3bVar.f) != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() == x3bVar && x3bVar.getWidth() != 0) {
                        x3bVar.onMeasure(View.MeasureSpec.makeMeasureSpec(x3bVar.getWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(x3bVar.getHeight(), TLObject.FLAG_30));
                        x3bVar.onLayout(false, x3bVar.getLeft(), x3bVar.getTop(), x3bVar.getRight(), x3bVar.getBottom());
                        x3bVar.invalidate();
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
                aVar = ((e) ((tu1) obj).d).actionBar;
                aVar.invalidate();
                break;
            case 4:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f = ChatActivityEnterView.s9;
                pz1 pz1Var = chatActivityEnterView.j2;
                lz1 lz1Var = chatActivityEnterView.i1;
                Object[] objArr = lz1Var != null && lz1Var.getVisibility() == 0;
                if (objArr == false || chatActivityEnterView.x3) {
                    chatActivityEnterView.q7 = false;
                }
                mt3 mt3Var = chatActivityEnterView.m1;
                boolean z3 = (mt3Var == null || !mt3Var.q()) && !chatActivityEnterView.q7 && (chatActivityEnterView.x3 || (chatActivityEnterView.n <= 0.0f && (objArr == true || chatActivityEnterView.p7)));
                if (chatActivityEnterView.p7 != z3 && chatActivityEnterView.j7 != null) {
                    chatActivityEnterView.p7 = z3;
                    chatActivityEnterView.v2();
                    chatActivityEnterView.requestLayout();
                }
                if (chatActivityEnterView.W0()) {
                    float e = chatActivityEnterView.n7.e(!chatActivityEnterView.p7);
                    go goVar = chatActivityEnterView.m7;
                    mt3 mt3Var2 = chatActivityEnterView.m1;
                    if (mt3Var2 != null && mt3Var2.q()) {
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
                    if (pz1Var != null && (pz1Var.getAlpha() != max || pz1Var.getScaleX() != max2 || pz1Var.getScaleY() != max2)) {
                        pz1Var.animate().cancel();
                        chatActivityEnterView.n2 = max;
                        pz1Var.setAlpha(max);
                        pz1Var.setScaleX(max2);
                        pz1Var.setScaleY(max2);
                        break;
                    }
                }
                break;
            case 5:
                s42 s42Var = (s42) obj;
                n00 n00Var = s42Var.i3;
                s42Var.S();
                if (s42Var.K1 != null) {
                    if (n00Var.j != s42Var.c4) {
                        s42Var.t1();
                    }
                    s42Var.C(n00Var);
                }
                RectF rectF = s42Var.r4;
                RectF rectF2 = s42Var.s4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s42Var.s1;
                p82 p82Var = chatAttachAlertPhotoLayout != null ? chatAttachAlertPhotoLayout.T : null;
                if (chatAttachAlertPhotoLayout != null && p82Var != null && !s42Var.o1 && n00Var.x && s42Var.K1 == chatAttachAlertPhotoLayout && s42Var.L1 == null && !n00Var.m && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && p82Var.getVisibility() == 0 && p82Var.getAlpha() == 1.0f && p82Var.getTranslationX() == 0.0f && p82Var.getScaleX() == 1.0f && p82Var.getScaleY() == 1.0f && p82Var.getWidth() > 0 && p82Var.getHeight() > 0 && !p82Var.f1()) {
                    z2 = true;
                }
                if (z2) {
                    float x = p82Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + p82Var.getY();
                    rectF2.set(x + 1.0f, n00Var.u + an.M(24.0f) + 1.0f, (x + p82Var.getWidth()) - 1.0f, (p82Var.getHeight() + y) - 1.0f);
                    z2 = !rectF2.isEmpty();
                    r7 = y;
                }
                if (z2 != s42Var.t4 || (z2 && !rectF2.equals(rectF))) {
                    s42Var.t4 = z2;
                    if (z2) {
                        rectF.set(rectF2);
                        s42Var.u4 = ((rectF.top - 1.0f) - r7) - 1.0f;
                    } else {
                        s42Var.u4 = Float.NaN;
                    }
                    s42Var.d.invalidate();
                    if (p82Var != null) {
                        p82Var.invalidate();
                        break;
                    }
                }
                break;
            case 6:
                z72 z72Var = (z72) obj;
                m72 m72Var = z72Var.d.l2;
                r7 = m72Var != null ? m72Var.d : 0.0f;
                if (r7 != z72Var.U0) {
                    z72Var.U0 = r7;
                    z72Var.x0();
                    break;
                }
                break;
            case 7:
                Field field = EditTextBoldCursor.I1;
                qt4 qt4Var = ((EditTextBoldCursor) obj).c1;
                if (qt4Var != null) {
                    qt4Var.c();
                    break;
                }
                break;
            case 8:
                ((s66) obj).invalidate();
                break;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity.r4();
                profileActivity.s4();
                break;
            case 10:
                l2b l2bVar = (l2b) obj;
                if (l2bVar.a && l2bVar.b > 0) {
                    l2bVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                l2bVar.s();
                if (l2bVar.k0 && (pn9Var = l2bVar.I) != null && !pn9Var.g0()) {
                    float p = l2bVar.p();
                    if (!Float.isInfinite(p)) {
                        l2bVar.k0 = false;
                        l2bVar.u(l2bVar.I, Math.round(p - l2bVar.b0));
                        l2bVar.C();
                    }
                }
                if (l2bVar.a && l2bVar.b > 0) {
                    l2bVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    l2bVar.b--;
                    l2bVar.c++;
                    break;
                }
                break;
            case 11:
                ((fkb) obj).B0();
                break;
            case 12:
                bwe bweVar = (bwe) ((dsd) obj).b;
                if (bweVar.J) {
                    bweVar.l1();
                    break;
                }
                break;
            case 13:
                pve pveVar = (pve) obj;
                bwe bweVar2 = pveVar.e;
                if (bweVar2.i0 != null && (zaVar = bweVar2.a) != null) {
                    boolean z4 = bweVar2.z0 && !zaVar.canScrollVertically(1);
                    if (bweVar2.k0 != z4) {
                        bweVar2.k0 = z4;
                        bweVar2.i0.animate().cancel();
                        nj6 nj6Var = bweVar2.i0;
                        if (z4) {
                            nj6Var.setVisibility(0);
                            bweVar2.i0.animate().alpha(1.0f).setDuration(180L).setInterpolator(c93.g).start();
                        } else {
                            nj6Var.setAlpha(0.0f);
                            bweVar2.i0.setVisibility(4);
                        }
                    }
                }
                bweVar2.t1();
                View m = bweVar2.a.i3.m(bweVar2.h);
                if (m != null) {
                    r7 = m.getY();
                    i = m.getHeight();
                }
                if (m != pveVar.a || r7 != pveVar.b || i != pveVar.c) {
                    pveVar.a = m;
                    pveVar.b = r7;
                    pveVar.c = i;
                    bweVar2.m1();
                    break;
                }
                break;
            case 14:
                gye gyeVar = (gye) obj;
                nwe nweVar = gyeVar.c;
                float cardRotationX = nweVar.getCardRotationX();
                float cardRotationY = nweVar.getCardRotationY();
                if (cardRotationX != gyeVar.e0 || cardRotationY != gyeVar.f0) {
                    gyeVar.e0 = cardRotationX;
                    gyeVar.f0 = cardRotationY;
                    gyeVar.P.invalidate();
                    break;
                }
                break;
            case 15:
                nze nzeVar = (nze) ((h7) obj).c;
                h7 h7Var = nzeVar.x;
                if (h7Var != null && nzeVar.d0 != null && h7Var.getHeight() > 0 && nzeVar.d0.getHeight() > 0) {
                    float currentActionBarHeight = a.getCurrentActionBarHeight() + nzeVar.getSimpleGlassTopInset();
                    if (nzeVar.w.getVisibility() == 0) {
                        currentActionBarHeight = Math.max(currentActionBarHeight, (nzeVar.w.getScaleY() * (nzeVar.w.getContentBottom() - nzeVar.w.getPivotY())) + nzeVar.w.getPivotY() + nzeVar.w.getY());
                    }
                    float max3 = Math.max(0.0f, Math.min(nzeVar.fragmentView.getHeight() - nzeVar.fragmentView.getPaddingBottom(), nzeVar.d0.getY()) - currentActionBarHeight);
                    float min = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(an.M(12.0f), max3 / 4.0f) * 2.0f)) / nzeVar.x.getHeight());
                    nzeVar.x.setPivotX(r3.getWidth() / 2.0f);
                    nzeVar.x.setPivotY(r3.getHeight() / 2.0f);
                    nzeVar.x.setScaleX(min);
                    nzeVar.x.setScaleY(min);
                    nzeVar.x.setTranslationY((((max3 / 2.0f) + currentActionBarHeight) - r2.getTop()) - (nzeVar.x.getHeight() / 2.0f));
                }
                if (nzeVar.e0 != null || nzeVar.f0 < 1.0f) {
                    nzeVar.O0();
                    break;
                }
                break;
            default:
                c0f c0fVar = (c0f) obj;
                tqd tqdVar = c0fVar.n;
                if (tqdVar != null && c0fVar.I != null && tqdVar.getHeight() > 0 && c0fVar.I.getHeight() > 0) {
                    float max4 = Math.max(a.getCurrentActionBarHeight() + c0fVar.getSimpleGlassTopInset(), c0fVar.r.getY() + c0fVar.r.getHeight());
                    float max5 = Math.max(0.0f, Math.min(c0fVar.fragmentView.getHeight() - c0fVar.fragmentView.getPaddingBottom(), c0fVar.I.getY()) - max4);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max5 - (Math.min(an.M(12.0f), max5 / 4.0f) * 2.0f)) / c0fVar.n.getHeight());
                    c0fVar.n.setPivotX(r3.getWidth() / 2.0f);
                    c0fVar.n.setPivotY(r3.getHeight() / 2.0f);
                    c0fVar.n.setScaleX(min2);
                    c0fVar.n.setScaleY(min2);
                    c0fVar.n.setTranslationY((((max5 / 2.0f) + max4) - r2.getTop()) - (c0fVar.n.getHeight() / 2.0f));
                    break;
                }
                break;
        }
        return true;
    }
}
