// default package

import android.graphics.RectF;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.reflect.Field;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dc implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        a aVar;
        u99 u99Var;
        wa waVar;
        byte b = this.a;
        boolean z = false;
        int i = 0;
        z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ec ecVar = (ec) obj;
                View view = ecVar.b;
                int[] iArr = ecVar.r;
                view.getLocationInWindow(iArr);
                int i2 = iArr[1];
                if (i2 != ecVar.s) {
                    ecVar.s = i2;
                    ooa ooaVar = ecVar.c;
                    if (ooaVar.d != null && (actionBarPopupWindow$ActionBarPopupWindowLayout = ooaVar.f) != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() == ooaVar && ooaVar.getWidth() != 0) {
                        ooaVar.onMeasure(View.MeasureSpec.makeMeasureSpec(ooaVar.getWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ooaVar.getHeight(), TLObject.FLAG_30));
                        ooaVar.onLayout(false, ooaVar.getLeft(), ooaVar.getTop(), ooaVar.getRight(), ooaVar.getBottom());
                        ooaVar.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                aVar = ((e) ((et1) obj).d).actionBar;
                aVar.invalidate();
                break;
            case 2:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i3 = ChatActivityEnterView.f8;
                wx1 wx1Var = chatActivityEnterView.g2;
                sx1 sx1Var = chatActivityEnterView.f1;
                Object[] objArr = sx1Var != null && sx1Var.getVisibility() == 0;
                if (objArr == false || chatActivityEnterView.u3) {
                    chatActivityEnterView.q7 = false;
                }
                io3 io3Var = chatActivityEnterView.j1;
                boolean z2 = (io3Var == null || !io3Var.q()) && !chatActivityEnterView.q7 && (chatActivityEnterView.u3 || (chatActivityEnterView.n <= 0.0f && (objArr == true || chatActivityEnterView.p7)));
                if (chatActivityEnterView.p7 != z2 && chatActivityEnterView.j7 != null) {
                    chatActivityEnterView.p7 = z2;
                    chatActivityEnterView.s2();
                    chatActivityEnterView.requestLayout();
                }
                if (chatActivityEnterView.S0()) {
                    float d = chatActivityEnterView.n7.d(!chatActivityEnterView.p7);
                    mn mnVar = chatActivityEnterView.m7;
                    io3 io3Var2 = chatActivityEnterView.j1;
                    if (io3Var2 != null && io3Var2.q()) {
                        z = true;
                    }
                    float d2 = mnVar.d(z);
                    float max = Math.max(Math.min(Math.min(1.0f, chatActivityEnterView.n), d), d2);
                    float max2 = Math.max(Math.min(chatActivityEnterView.h, d), d2);
                    uc ucVar = chatActivityEnterView.j7;
                    tc tcVar = ucVar.d;
                    tcVar.setScaleX(max2);
                    tcVar.setScaleY(max2);
                    ucVar.setAlpha(max);
                    if (wx1Var != null && (wx1Var.getAlpha() != max || wx1Var.getScaleX() != max2 || wx1Var.getScaleY() != max2)) {
                        wx1Var.animate().cancel();
                        chatActivityEnterView.k2 = max;
                        wx1Var.setAlpha(max);
                        wx1Var.setScaleX(max2);
                        wx1Var.setScaleY(max2);
                        break;
                    }
                }
                break;
            case 3:
                t52 t52Var = (t52) obj;
                x20 x20Var = t52Var.b.U2;
                r3 = x20Var != null ? x20Var.getAlpha() : 0.0f;
                if (r3 != t52Var.A0) {
                    t52Var.A0 = r3;
                    t52Var.h0();
                    break;
                }
                break;
            case 4:
                Field field = EditTextBoldCursor.F1;
                gm4 gm4Var = ((EditTextBoldCursor) obj).Z0;
                if (gm4Var != null) {
                    gm4Var.c();
                    break;
                }
                break;
            case 5:
                ((xv5) obj).invalidate();
                break;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.e7;
                profileActivity.X3();
                profileActivity.Y3();
                break;
            case 7:
                rna rnaVar = (rna) obj;
                if (rnaVar.a && rnaVar.b > 0) {
                    rnaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                rnaVar.s();
                if (rnaVar.h0 && (u99Var = rnaVar.F) != null && !u99Var.e0()) {
                    float p = rnaVar.p();
                    if (!Float.isInfinite(p)) {
                        rnaVar.h0 = false;
                        rnaVar.u(rnaVar.F, Math.round(p - rnaVar.V));
                        rnaVar.C();
                    }
                }
                if (rnaVar.a && rnaVar.b > 0) {
                    rnaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    rnaVar.b--;
                    rnaVar.c++;
                    break;
                }
                break;
            case 8:
                ((q4b) obj).t0();
                break;
            case 9:
                ytc ytcVar = (ytc) ((vsb) obj).b;
                if (ytcVar.G) {
                    ytcVar.W0();
                    break;
                }
                break;
            case 10:
                ntc ntcVar = (ntc) obj;
                ytc ytcVar2 = ntcVar.e;
                if (ytcVar2.a0 != null && (waVar = ytcVar2.a) != null) {
                    boolean z3 = ytcVar2.r0 && !waVar.canScrollVertically(1);
                    if (ytcVar2.c0 != z3) {
                        ytcVar2.c0 = z3;
                        ytcVar2.a0.animate().cancel();
                        n86 n86Var = ytcVar2.a0;
                        if (z3) {
                            n86Var.setVisibility(0);
                            ytcVar2.a0.animate().alpha(1.0f).setDuration(180L).setInterpolator(r53.g).start();
                        } else {
                            n86Var.setAlpha(0.0f);
                            ytcVar2.a0.setVisibility(4);
                        }
                    }
                }
                ytcVar2.e1();
                View m = ytcVar2.a.f3.m(ytcVar2.h);
                if (m != null) {
                    r3 = m.getY();
                    i = m.getHeight();
                }
                if (m != ntcVar.a || r3 != ntcVar.b || i != ntcVar.c) {
                    ntcVar.a = m;
                    ntcVar.b = r3;
                    ntcVar.c = i;
                    ytcVar2.X0();
                    break;
                }
                break;
            case 11:
                cwc cwcVar = (cwc) obj;
                kuc kucVar = cwcVar.c;
                float cardRotationX = kucVar.getCardRotationX();
                float cardRotationY = kucVar.getCardRotationY();
                if (cardRotationX != cwcVar.b0 || cardRotationY != cwcVar.c0) {
                    cwcVar.b0 = cardRotationX;
                    cwcVar.c0 = cardRotationY;
                    cwcVar.M.invalidate();
                    break;
                }
                break;
            default:
                jxc jxcVar = (jxc) ((f7) obj).c;
                f7 f7Var = jxcVar.x;
                if (f7Var != null && jxcVar.a0 != null && f7Var.getHeight() > 0 && jxcVar.a0.getHeight() > 0) {
                    float paddingTop = jxcVar.fragmentView.getPaddingTop();
                    if (jxcVar.w.getVisibility() == 0) {
                        paddingTop = Math.max(paddingTop, (jxcVar.w.getScaleY() * (jxcVar.w.getContentBottom() - jxcVar.w.getPivotY())) + jxcVar.w.getPivotY() + jxcVar.w.getY());
                    }
                    float max3 = Math.max(0.0f, Math.min(jxcVar.fragmentView.getHeight() - jxcVar.fragmentView.getPaddingBottom(), jxcVar.a0.getY()) - paddingTop);
                    float min = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(hm.L(12.0f), max3 / 4.0f) * 2.0f)) / jxcVar.x.getHeight());
                    jxcVar.x.setPivotX(r5.getWidth() / 2.0f);
                    jxcVar.x.setPivotY(r5.getHeight() / 2.0f);
                    jxcVar.x.setScaleX(min);
                    jxcVar.x.setScaleY(min);
                    jxcVar.x.setTranslationY((((max3 / 2.0f) + paddingTop) - r3.getTop()) - (jxcVar.x.getHeight() / 2.0f));
                }
                if (jxcVar.b0 != null || jxcVar.c0 < 1.0f) {
                    jxcVar.G0();
                    break;
                }
                break;
        }
        return true;
    }
}
