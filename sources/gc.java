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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
        uo9 uo9Var;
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
                    e5b e5bVar = hcVar.c;
                    if (e5bVar.d != null && (actionBarPopupWindow$ActionBarPopupWindowLayout = e5bVar.f) != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() == e5bVar && e5bVar.getWidth() != 0) {
                        e5bVar.onMeasure(View.MeasureSpec.makeMeasureSpec(e5bVar.getWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(e5bVar.getHeight(), TLObject.FLAG_30));
                        e5bVar.onLayout(false, e5bVar.getLeft(), e5bVar.getTop(), e5bVar.getRight(), e5bVar.getBottom());
                        e5bVar.invalidate();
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
                df dfVar = (df) obj;
                if (dfVar.h != null) {
                    ViewTreeObserver viewTreeObserver = dfVar.g.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnPreDrawListener(dfVar.h);
                    }
                    dfVar.h = null;
                    dfVar.g = null;
                }
                AnimatorSet d = dfVar.d(1.0f, 1.0f, null);
                dfVar.a = d;
                d.start();
                dfVar.q();
                break;
            case 3:
                aVar = ((e) ((bv1) obj).d).actionBar;
                aVar.invalidate();
                break;
            case 4:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f = ChatActivityEnterView.s9;
                xz1 xz1Var = chatActivityEnterView.j2;
                tz1 tz1Var = chatActivityEnterView.i1;
                Object[] objArr = tz1Var != null && tz1Var.getVisibility() == 0;
                if (objArr == false || chatActivityEnterView.x3) {
                    chatActivityEnterView.q7 = false;
                }
                ut3 ut3Var = chatActivityEnterView.m1;
                boolean z3 = (ut3Var == null || !ut3Var.q()) && !chatActivityEnterView.q7 && (chatActivityEnterView.x3 || (chatActivityEnterView.n <= 0.0f && (objArr == true || chatActivityEnterView.p7)));
                if (chatActivityEnterView.p7 != z3 && chatActivityEnterView.j7 != null) {
                    chatActivityEnterView.p7 = z3;
                    chatActivityEnterView.v2();
                    chatActivityEnterView.requestLayout();
                }
                if (chatActivityEnterView.W0()) {
                    float e = chatActivityEnterView.n7.e(!chatActivityEnterView.p7);
                    io ioVar = chatActivityEnterView.m7;
                    ut3 ut3Var2 = chatActivityEnterView.m1;
                    if (ut3Var2 != null && ut3Var2.q()) {
                        z = true;
                    }
                    float e2 = ioVar.e(z);
                    float max = Math.max(Math.min(Math.min(1.0f, chatActivityEnterView.n), e), e2);
                    float max2 = Math.max(Math.min(chatActivityEnterView.h, e), e2);
                    yc ycVar = chatActivityEnterView.j7;
                    xc xcVar = ycVar.d;
                    xcVar.setScaleX(max2);
                    xcVar.setScaleY(max2);
                    ycVar.setAlpha(max);
                    if (xz1Var != null && (xz1Var.getAlpha() != max || xz1Var.getScaleX() != max2 || xz1Var.getScaleY() != max2)) {
                        xz1Var.animate().cancel();
                        chatActivityEnterView.n2 = max;
                        xz1Var.setAlpha(max);
                        xz1Var.setScaleX(max2);
                        xz1Var.setScaleY(max2);
                        break;
                    }
                }
                break;
            case 5:
                a52 a52Var = (a52) obj;
                p00 p00Var = a52Var.i3;
                a52Var.S();
                if (a52Var.K1 != null) {
                    if (p00Var.j != a52Var.c4) {
                        a52Var.t1();
                    }
                    a52Var.D(p00Var);
                }
                RectF rectF = a52Var.r4;
                RectF rectF2 = a52Var.s4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = a52Var.s1;
                x82 x82Var = chatAttachAlertPhotoLayout != null ? chatAttachAlertPhotoLayout.T : null;
                if (chatAttachAlertPhotoLayout != null && x82Var != null && !a52Var.o1 && p00Var.x && a52Var.K1 == chatAttachAlertPhotoLayout && a52Var.L1 == null && !p00Var.m && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && x82Var.getVisibility() == 0 && x82Var.getAlpha() == 1.0f && x82Var.getTranslationX() == 0.0f && x82Var.getScaleX() == 1.0f && x82Var.getScaleY() == 1.0f && x82Var.getWidth() > 0 && x82Var.getHeight() > 0 && !x82Var.f1()) {
                    z2 = true;
                }
                if (z2) {
                    float x = x82Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + x82Var.getY();
                    rectF2.set(x + 1.0f, p00Var.u + cn.M(24.0f) + 1.0f, (x + x82Var.getWidth()) - 1.0f, (x82Var.getHeight() + y) - 1.0f);
                    z2 = !rectF2.isEmpty();
                    r7 = y;
                }
                if (z2 != a52Var.t4 || (z2 && !rectF2.equals(rectF))) {
                    a52Var.t4 = z2;
                    if (z2) {
                        rectF.set(rectF2);
                        a52Var.u4 = ((rectF.top - 1.0f) - r7) - 1.0f;
                    } else {
                        a52Var.u4 = Float.NaN;
                    }
                    a52Var.d.invalidate();
                    if (x82Var != null) {
                        x82Var.invalidate();
                        break;
                    }
                }
                break;
            case 6:
                h82 h82Var = (h82) obj;
                u72 u72Var = h82Var.d.l2;
                r7 = u72Var != null ? u72Var.d : 0.0f;
                if (r7 != h82Var.U0) {
                    h82Var.U0 = r7;
                    h82Var.x0();
                    break;
                }
                break;
            case 7:
                Field field = EditTextBoldCursor.I1;
                yt4 yt4Var = ((EditTextBoldCursor) obj).c1;
                if (yt4Var != null) {
                    yt4Var.c();
                    break;
                }
                break;
            case 8:
                ((c76) obj).invalidate();
                break;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity.r4();
                profileActivity.s4();
                break;
            case 10:
                s3b s3bVar = (s3b) obj;
                if (s3bVar.a && s3bVar.b > 0) {
                    s3bVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                s3bVar.s();
                if (s3bVar.k0 && (uo9Var = s3bVar.I) != null && !uo9Var.g0()) {
                    float p = s3bVar.p();
                    if (!Float.isInfinite(p)) {
                        s3bVar.k0 = false;
                        s3bVar.u(s3bVar.I, Math.round(p - s3bVar.b0));
                        s3bVar.C();
                    }
                }
                if (s3bVar.a && s3bVar.b > 0) {
                    s3bVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    s3bVar.b--;
                    s3bVar.c++;
                    break;
                }
                break;
            case 11:
                ((llb) obj).B0();
                break;
            case 12:
                ied iedVar = (ied) ((kac) obj).b;
                if (iedVar.J) {
                    iedVar.i1();
                    break;
                }
                break;
            case 13:
                xdd xddVar = (xdd) obj;
                ied iedVar2 = xddVar.e;
                if (iedVar2.i0 != null && (zaVar = iedVar2.a) != null) {
                    boolean z4 = iedVar2.z0 && !zaVar.canScrollVertically(1);
                    if (iedVar2.k0 != z4) {
                        iedVar2.k0 = z4;
                        iedVar2.i0.animate().cancel();
                        vj6 vj6Var = iedVar2.i0;
                        if (z4) {
                            vj6Var.setVisibility(0);
                            iedVar2.i0.animate().alpha(1.0f).setDuration(180L).setInterpolator(m93.g).start();
                        } else {
                            vj6Var.setAlpha(0.0f);
                            iedVar2.i0.setVisibility(4);
                        }
                    }
                }
                iedVar2.q1();
                View m = iedVar2.a.i3.m(iedVar2.h);
                if (m != null) {
                    r7 = m.getY();
                    i = m.getHeight();
                }
                if (m != xddVar.a || r7 != xddVar.b || i != xddVar.c) {
                    xddVar.a = m;
                    xddVar.b = r7;
                    xddVar.c = i;
                    iedVar2.j1();
                    break;
                }
                break;
            case 14:
                mgd mgdVar = (mgd) obj;
                ved vedVar = mgdVar.c;
                float cardRotationX = vedVar.getCardRotationX();
                float cardRotationY = vedVar.getCardRotationY();
                if (cardRotationX != mgdVar.e0 || cardRotationY != mgdVar.f0) {
                    mgdVar.e0 = cardRotationX;
                    mgdVar.f0 = cardRotationY;
                    mgdVar.P.invalidate();
                    break;
                }
                break;
            case 15:
                thd thdVar = (thd) ((h7) obj).c;
                h7 h7Var = thdVar.x;
                if (h7Var != null && thdVar.d0 != null && h7Var.getHeight() > 0 && thdVar.d0.getHeight() > 0) {
                    float currentActionBarHeight = a.getCurrentActionBarHeight() + thdVar.getSimpleGlassTopInset();
                    if (thdVar.w.getVisibility() == 0) {
                        currentActionBarHeight = Math.max(currentActionBarHeight, (thdVar.w.getScaleY() * (thdVar.w.getContentBottom() - thdVar.w.getPivotY())) + thdVar.w.getPivotY() + thdVar.w.getY());
                    }
                    float max3 = Math.max(0.0f, Math.min(thdVar.fragmentView.getHeight() - thdVar.fragmentView.getPaddingBottom(), thdVar.d0.getY()) - currentActionBarHeight);
                    float min = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(cn.M(12.0f), max3 / 4.0f) * 2.0f)) / thdVar.x.getHeight());
                    thdVar.x.setPivotX(r3.getWidth() / 2.0f);
                    thdVar.x.setPivotY(r3.getHeight() / 2.0f);
                    thdVar.x.setScaleX(min);
                    thdVar.x.setScaleY(min);
                    thdVar.x.setTranslationY((((max3 / 2.0f) + currentActionBarHeight) - r2.getTop()) - (thdVar.x.getHeight() / 2.0f));
                }
                if (thdVar.e0 != null || thdVar.f0 < 1.0f) {
                    thdVar.O0();
                    break;
                }
                break;
            default:
                jid jidVar = (jid) obj;
                z8c z8cVar = jidVar.n;
                if (z8cVar != null && jidVar.I != null && z8cVar.getHeight() > 0 && jidVar.I.getHeight() > 0) {
                    float max4 = Math.max(a.getCurrentActionBarHeight() + jidVar.getSimpleGlassTopInset(), jidVar.r.getY() + jidVar.r.getHeight());
                    float max5 = Math.max(0.0f, Math.min(jidVar.fragmentView.getHeight() - jidVar.fragmentView.getPaddingBottom(), jidVar.I.getY()) - max4);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max5 - (Math.min(cn.M(12.0f), max5 / 4.0f) * 2.0f)) / jidVar.n.getHeight());
                    jidVar.n.setPivotX(r3.getWidth() / 2.0f);
                    jidVar.n.setPivotY(r3.getHeight() / 2.0f);
                    jidVar.n.setScaleX(min2);
                    jidVar.n.setScaleY(min2);
                    jidVar.n.setTranslationY((((max5 / 2.0f) + max4) - r2.getTop()) - (jidVar.n.getHeight() / 2.0f));
                    break;
                }
                break;
        }
        return true;
    }
}
