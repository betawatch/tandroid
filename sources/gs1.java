// default package

import android.graphics.RectF;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.reflect.Field;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gs1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gs1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        a aVar;
        l99 l99Var;
        va vaVar;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                aVar = ((e) ((hs1) obj).d).actionBar;
                aVar.invalidate();
                break;
            case 1:
                x42 x42Var = (x42) obj;
                x10 x10Var = x42Var.b.U2;
                r3 = x10Var != null ? x10Var.getAlpha() : 0.0f;
                if (r3 != x42Var.A0) {
                    x42Var.A0 = r3;
                    x42Var.g0();
                    break;
                }
                break;
            case 2:
                Field field = EditTextBoldCursor.F1;
                yl4 yl4Var = ((EditTextBoldCursor) obj).Z0;
                if (yl4Var != null) {
                    yl4Var.c();
                    break;
                }
                break;
            case 3:
                ((cv5) obj).invalidate();
                break;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.T3();
                profileActivity.U3();
                break;
            case 5:
                ina inaVar = (ina) obj;
                if (inaVar.a && inaVar.b > 0) {
                    inaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                inaVar.s();
                if (inaVar.h0 && (l99Var = inaVar.F) != null && !l99Var.e0()) {
                    float p = inaVar.p();
                    if (!Float.isInfinite(p)) {
                        inaVar.h0 = false;
                        inaVar.u(inaVar.F, Math.round(p - inaVar.V));
                        inaVar.C();
                    }
                }
                if (inaVar.a && inaVar.b > 0) {
                    inaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    inaVar.b--;
                    inaVar.c++;
                    break;
                }
                break;
            case 6:
                ((k4b) obj).r0();
                break;
            case 7:
                otc otcVar = (otc) ((isb) obj).b;
                if (otcVar.G) {
                    otcVar.V0();
                    break;
                }
                break;
            case 8:
                dtc dtcVar = (dtc) obj;
                otc otcVar2 = dtcVar.e;
                if (otcVar2.a0 != null && (vaVar = otcVar2.a) != null) {
                    boolean z = otcVar2.r0 && !vaVar.canScrollVertically(1);
                    if (otcVar2.c0 != z) {
                        otcVar2.c0 = z;
                        otcVar2.a0.animate().cancel();
                        s76 s76Var = otcVar2.a0;
                        if (z) {
                            s76Var.setVisibility(0);
                            otcVar2.a0.animate().alpha(1.0f).setDuration(180L).setInterpolator(t43.g).start();
                        } else {
                            s76Var.setAlpha(0.0f);
                            otcVar2.a0.setVisibility(4);
                        }
                    }
                }
                otcVar2.d1();
                View m = otcVar2.a.f3.m(otcVar2.h);
                if (m != null) {
                    r3 = m.getY();
                    i = m.getHeight();
                }
                if (m != dtcVar.a || r3 != dtcVar.b || i != dtcVar.c) {
                    dtcVar.a = m;
                    dtcVar.b = r3;
                    dtcVar.c = i;
                    otcVar2.W0();
                    break;
                }
                break;
            case 9:
                tvc tvcVar = (tvc) obj;
                auc aucVar = tvcVar.c;
                float cardRotationX = aucVar.getCardRotationX();
                float cardRotationY = aucVar.getCardRotationY();
                if (cardRotationX != tvcVar.b0 || cardRotationY != tvcVar.c0) {
                    tvcVar.b0 = cardRotationX;
                    tvcVar.c0 = cardRotationY;
                    tvcVar.M.invalidate();
                    break;
                }
                break;
            default:
                zwc zwcVar = (zwc) ((f7) obj).c;
                f7 f7Var = zwcVar.x;
                if (f7Var != null && zwcVar.a0 != null && f7Var.getHeight() > 0 && zwcVar.a0.getHeight() > 0) {
                    float paddingTop = zwcVar.fragmentView.getPaddingTop();
                    if (zwcVar.w.getVisibility() == 0) {
                        paddingTop = Math.max(paddingTop, (zwcVar.w.getScaleY() * (zwcVar.w.getContentBottom() - zwcVar.w.getPivotY())) + zwcVar.w.getPivotY() + zwcVar.w.getY());
                    }
                    float max = Math.max(0.0f, Math.min(zwcVar.fragmentView.getHeight() - zwcVar.fragmentView.getPaddingBottom(), zwcVar.a0.getY()) - paddingTop);
                    float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(gl.M(12.0f), max / 4.0f) * 2.0f)) / zwcVar.x.getHeight());
                    zwcVar.x.setPivotX(r5.getWidth() / 2.0f);
                    zwcVar.x.setPivotY(r5.getHeight() / 2.0f);
                    zwcVar.x.setScaleX(min);
                    zwcVar.x.setScaleY(min);
                    zwcVar.x.setTranslationY((((max / 2.0f) + paddingTop) - r3.getTop()) - (zwcVar.x.getHeight() / 2.0f));
                }
                if (zwcVar.b0 != null || zwcVar.c0 < 1.0f) {
                    zwcVar.F0();
                    break;
                }
                break;
        }
        return true;
    }
}
