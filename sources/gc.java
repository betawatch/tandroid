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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
        a89 a89Var;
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
                dd ddVar = (dd) obj;
                View view = ddVar.b;
                int[] iArr = ddVar.r;
                view.getLocationInWindow(iArr);
                int i2 = iArr[1];
                if (i2 != ddVar.s) {
                    ddVar.s = i2;
                    bka bkaVar = ddVar.c;
                    if (bkaVar.d != null && (actionBarPopupWindow$ActionBarPopupWindowLayout = bkaVar.f) != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() == bkaVar && bkaVar.getWidth() != 0) {
                        bkaVar.onMeasure(View.MeasureSpec.makeMeasureSpec(bkaVar.getWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bkaVar.getHeight(), TLObject.FLAG_30));
                        bkaVar.onLayout(false, bkaVar.getLeft(), bkaVar.getTop(), bkaVar.getRight(), bkaVar.getBottom());
                        bkaVar.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                oe oeVar = (oe) obj;
                if (oeVar.w.H0 != null && oeVar.a()) {
                    oeVar.invalidate();
                    break;
                }
                break;
            case 2:
                af afVar = (af) obj;
                if (afVar.h != null) {
                    ViewTreeObserver viewTreeObserver = afVar.g.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnPreDrawListener(afVar.h);
                    }
                    afVar.h = null;
                    afVar.g = null;
                }
                AnimatorSet d = afVar.d(1.0f, 1.0f, null);
                afVar.a = d;
                d.start();
                afVar.q();
                break;
            case 3:
                aVar = ((e) ((cs1) obj).d).actionBar;
                aVar.invalidate();
                break;
            case 4:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f = ChatActivityEnterView.s9;
                jw1 jw1Var = chatActivityEnterView.j2;
                fw1 fw1Var = chatActivityEnterView.i1;
                Object[] objArr = fw1Var != null && fw1Var.getVisibility() == 0;
                if (objArr == false || chatActivityEnterView.x3) {
                    chatActivityEnterView.q7 = false;
                }
                on3 on3Var = chatActivityEnterView.m1;
                boolean z3 = (on3Var == null || !on3Var.q()) && !chatActivityEnterView.q7 && (chatActivityEnterView.x3 || (chatActivityEnterView.n <= 0.0f && (objArr == true || chatActivityEnterView.p7)));
                if (chatActivityEnterView.p7 != z3 && chatActivityEnterView.j7 != null) {
                    chatActivityEnterView.p7 = z3;
                    chatActivityEnterView.w2();
                    chatActivityEnterView.requestLayout();
                }
                if (chatActivityEnterView.X0()) {
                    float e = chatActivityEnterView.n7.e(!chatActivityEnterView.p7);
                    un unVar = chatActivityEnterView.m7;
                    on3 on3Var2 = chatActivityEnterView.m1;
                    if (on3Var2 != null && on3Var2.q()) {
                        z = true;
                    }
                    float e2 = unVar.e(z);
                    float max = Math.max(Math.min(Math.min(1.0f, chatActivityEnterView.n), e), e2);
                    float max2 = Math.max(Math.min(chatActivityEnterView.h, e), e2);
                    wc wcVar = chatActivityEnterView.j7;
                    vc vcVar = wcVar.d;
                    vcVar.setScaleX(max2);
                    vcVar.setScaleY(max2);
                    wcVar.setAlpha(max);
                    if (jw1Var != null && (jw1Var.getAlpha() != max || jw1Var.getScaleX() != max2 || jw1Var.getScaleY() != max2)) {
                        jw1Var.animate().cancel();
                        chatActivityEnterView.n2 = max;
                        jw1Var.setAlpha(max);
                        jw1Var.setScaleX(max2);
                        jw1Var.setScaleY(max2);
                        break;
                    }
                }
                break;
            case 5:
                f12 f12Var = (f12) obj;
                tz tzVar = f12Var.i3;
                f12Var.S();
                if (f12Var.K1 != null) {
                    if (tzVar.j != f12Var.c4) {
                        f12Var.t1();
                    }
                    f12Var.C(tzVar);
                }
                RectF rectF = f12Var.r4;
                RectF rectF2 = f12Var.s4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f12Var.s1;
                a52 a52Var = chatAttachAlertPhotoLayout != null ? chatAttachAlertPhotoLayout.T : null;
                if (chatAttachAlertPhotoLayout != null && a52Var != null && !f12Var.o1 && tzVar.x && f12Var.K1 == chatAttachAlertPhotoLayout && f12Var.L1 == null && !tzVar.m && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && a52Var.getVisibility() == 0 && a52Var.getAlpha() == 1.0f && a52Var.getTranslationX() == 0.0f && a52Var.getScaleX() == 1.0f && a52Var.getScaleY() == 1.0f && a52Var.getWidth() > 0 && a52Var.getHeight() > 0 && !a52Var.f1()) {
                    z2 = true;
                }
                if (z2) {
                    float x = a52Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + a52Var.getY();
                    rectF2.set(x + 1.0f, tzVar.u + pm.M(24.0f) + 1.0f, (x + a52Var.getWidth()) - 1.0f, (a52Var.getHeight() + y) - 1.0f);
                    z2 = !rectF2.isEmpty();
                    r7 = y;
                }
                if (z2 != f12Var.t4 || (z2 && !rectF2.equals(rectF))) {
                    f12Var.t4 = z2;
                    if (z2) {
                        rectF.set(rectF2);
                        f12Var.u4 = ((rectF.top - 1.0f) - r7) - 1.0f;
                    } else {
                        f12Var.u4 = Float.NaN;
                    }
                    f12Var.d.invalidate();
                    if (a52Var != null) {
                        a52Var.invalidate();
                        break;
                    }
                }
                break;
            case 6:
                k42 k42Var = (k42) obj;
                x32 x32Var = k42Var.d.l2;
                r7 = x32Var != null ? x32Var.d : 0.0f;
                if (r7 != k42Var.U0) {
                    k42Var.U0 = r7;
                    k42Var.x0();
                    break;
                }
                break;
            case 7:
                Field field = EditTextBoldCursor.I1;
                ol4 ol4Var = ((EditTextBoldCursor) obj).c1;
                if (ol4Var != null) {
                    ol4Var.c();
                    break;
                }
                break;
            case 8:
                ((qv5) obj).invalidate();
                break;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity.r4();
                profileActivity.s4();
                break;
            case 10:
                ria riaVar = (ria) obj;
                if (riaVar.a && riaVar.b > 0) {
                    riaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                riaVar.s();
                if (riaVar.k0 && (a89Var = riaVar.I) != null && !a89Var.g0()) {
                    float p = riaVar.p();
                    if (!Float.isInfinite(p)) {
                        riaVar.k0 = false;
                        riaVar.u(riaVar.I, Math.round(p - riaVar.b0));
                        riaVar.C();
                    }
                }
                if (riaVar.a && riaVar.b > 0) {
                    riaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    riaVar.b--;
                    riaVar.c++;
                    break;
                }
                break;
            case 11:
                ((tza) obj).B0();
                break;
            case 12:
                ((haf) obj).a();
                break;
            case 13:
                szf szfVar = (szf) ((sz9) obj).c;
                if (szfVar.J) {
                    szfVar.l1();
                    break;
                }
                break;
            case 14:
                gzf gzfVar = (gzf) obj;
                szf szfVar2 = gzfVar.e;
                if (szfVar2.i0 != null && (zaVar = szfVar2.a) != null) {
                    boolean z4 = szfVar2.z0 && !zaVar.canScrollVertically(1);
                    if (szfVar2.k0 != z4) {
                        szfVar2.k0 = z4;
                        szfVar2.i0.animate().cancel();
                        x76 x76Var = szfVar2.i0;
                        if (z4) {
                            x76Var.setVisibility(0);
                            szfVar2.i0.animate().alpha(1.0f).setDuration(180L).setInterpolator(q33.g).start();
                        } else {
                            x76Var.setAlpha(0.0f);
                            szfVar2.i0.setVisibility(4);
                        }
                    }
                }
                szfVar2.t1();
                View m = szfVar2.a.i3.m(szfVar2.h);
                if (m != null) {
                    r7 = m.getY();
                    i = m.getHeight();
                }
                if (m != gzfVar.a || r7 != gzfVar.b || i != gzfVar.c) {
                    gzfVar.a = m;
                    gzfVar.b = r7;
                    gzfVar.c = i;
                    szfVar2.m1();
                    break;
                }
                break;
            case 15:
                u1g u1gVar = (u1g) obj;
                e0g e0gVar = u1gVar.c;
                float cardRotationX = e0gVar.getCardRotationX();
                float cardRotationY = e0gVar.getCardRotationY();
                if (cardRotationX != u1gVar.e0 || cardRotationY != u1gVar.f0) {
                    u1gVar.e0 = cardRotationX;
                    u1gVar.f0 = cardRotationY;
                    u1gVar.P.invalidate();
                    break;
                }
                break;
            case 16:
                b3g b3gVar = (b3g) ((h7) obj).c;
                h7 h7Var = b3gVar.x;
                if (h7Var != null && b3gVar.d0 != null && h7Var.getHeight() > 0 && b3gVar.d0.getHeight() > 0) {
                    float currentActionBarHeight = a.getCurrentActionBarHeight() + b3gVar.getSimpleGlassTopInset();
                    if (b3gVar.w.getVisibility() == 0) {
                        currentActionBarHeight = Math.max(currentActionBarHeight, (b3gVar.w.getScaleY() * (b3gVar.w.getContentBottom() - b3gVar.w.getPivotY())) + b3gVar.w.getPivotY() + b3gVar.w.getY());
                    }
                    float max3 = Math.max(0.0f, Math.min(b3gVar.fragmentView.getHeight() - b3gVar.fragmentView.getPaddingBottom(), b3gVar.d0.getY()) - currentActionBarHeight);
                    float min = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(pm.M(12.0f), max3 / 4.0f) * 2.0f)) / b3gVar.x.getHeight());
                    b3gVar.x.setPivotX(r3.getWidth() / 2.0f);
                    b3gVar.x.setPivotY(r3.getHeight() / 2.0f);
                    b3gVar.x.setScaleX(min);
                    b3gVar.x.setScaleY(min);
                    b3gVar.x.setTranslationY((((max3 / 2.0f) + currentActionBarHeight) - r2.getTop()) - (b3gVar.x.getHeight() / 2.0f));
                }
                if (b3gVar.e0 != null || b3gVar.f0 < 1.0f) {
                    b3gVar.O0();
                    break;
                }
                break;
            default:
                q3g q3gVar = (q3g) obj;
                rve rveVar = q3gVar.n;
                if (rveVar != null && q3gVar.I != null && rveVar.getHeight() > 0 && q3gVar.I.getHeight() > 0) {
                    float max4 = Math.max(a.getCurrentActionBarHeight() + q3gVar.getSimpleGlassTopInset(), q3gVar.r.getY() + q3gVar.r.getHeight());
                    float max5 = Math.max(0.0f, Math.min(q3gVar.fragmentView.getHeight() - q3gVar.fragmentView.getPaddingBottom(), q3gVar.I.getY()) - max4);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max5 - (Math.min(pm.M(12.0f), max5 / 4.0f) * 2.0f)) / q3gVar.n.getHeight());
                    q3gVar.n.setPivotX(r3.getWidth() / 2.0f);
                    q3gVar.n.setPivotY(r3.getHeight() / 2.0f);
                    q3gVar.n.setScaleX(min2);
                    q3gVar.n.setScaleY(min2);
                    q3gVar.n.setTranslationY((((max5 / 2.0f) + max4) - r2.getTop()) - (q3gVar.n.getHeight() / 2.0f));
                    break;
                }
                break;
        }
        return true;
    }
}
