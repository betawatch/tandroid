// default package

import android.graphics.RectF;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.reflect.Field;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class et1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ et1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        a aVar;
        lc9 lc9Var;
        wa waVar;
        byte b = this.a;
        boolean z = false;
        int i = 0;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                aVar = ((e) ((ft1) obj).d).actionBar;
                aVar.invalidate();
                break;
            case 1:
                w22 w22Var = (w22) obj;
                xy xyVar = w22Var.f3;
                w22Var.T();
                if (w22Var.H1 != null) {
                    if (xyVar.j != w22Var.Z3) {
                        w22Var.t1();
                    }
                    w22Var.C(xyVar);
                }
                RectF rectF = w22Var.o4;
                RectF rectF2 = w22Var.p4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
                s62 s62Var = chatAttachAlertPhotoLayout != null ? chatAttachAlertPhotoLayout.Q : null;
                if (chatAttachAlertPhotoLayout != null && s62Var != null && !w22Var.l1 && xyVar.x && w22Var.H1 == chatAttachAlertPhotoLayout && w22Var.I1 == null && !xyVar.m && !chatAttachAlertPhotoLayout.b1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && s62Var.getVisibility() == 0 && s62Var.getAlpha() == 1.0f && s62Var.getTranslationX() == 0.0f && s62Var.getScaleX() == 1.0f && s62Var.getScaleY() == 1.0f && s62Var.getWidth() > 0 && s62Var.getHeight() > 0 && !s62Var.d1()) {
                    z = true;
                }
                if (z) {
                    float x = s62Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + s62Var.getY();
                    rectF2.set(x + 1.0f, xyVar.u + ol.M(24.0f) + 1.0f, (x + s62Var.getWidth()) - 1.0f, (s62Var.getHeight() + y) - 1.0f);
                    z = !rectF2.isEmpty();
                    r6 = y;
                }
                if (z != w22Var.q4 || (z && !rectF2.equals(rectF))) {
                    w22Var.q4 = z;
                    if (z) {
                        rectF.set(rectF2);
                        w22Var.r4 = ((rectF.top - 1.0f) - r6) - 1.0f;
                    } else {
                        w22Var.r4 = Float.NaN;
                    }
                    w22Var.d.invalidate();
                    if (s62Var != null) {
                        s62Var.invalidate();
                        break;
                    }
                }
                break;
            case 2:
                c62 c62Var = (c62) obj;
                q52 q52Var = c62Var.d.i2;
                r6 = q52Var != null ? q52Var.d : 0.0f;
                if (r6 != c62Var.R0) {
                    c62Var.R0 = r6;
                    c62Var.w0();
                    break;
                }
                break;
            case 3:
                Field field = EditTextBoldCursor.F1;
                tn4 tn4Var = ((EditTextBoldCursor) obj).Z0;
                if (tn4Var != null) {
                    tn4Var.c();
                    break;
                }
                break;
            case 4:
                ((xx5) obj).invalidate();
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.Z6;
                profileActivity.U3();
                profileActivity.V3();
                break;
            case 6:
                mqa mqaVar = (mqa) obj;
                if (mqaVar.a && mqaVar.b > 0) {
                    mqaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                mqaVar.s();
                if (mqaVar.h0 && (lc9Var = mqaVar.F) != null && !lc9Var.e0()) {
                    float p = mqaVar.p();
                    if (!Float.isInfinite(p)) {
                        mqaVar.h0 = false;
                        mqaVar.u(mqaVar.F, Math.round(p - mqaVar.V));
                        mqaVar.C();
                    }
                }
                if (mqaVar.a && mqaVar.b > 0) {
                    mqaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    mqaVar.b--;
                    mqaVar.c++;
                    break;
                }
                break;
            case 7:
                ((o7b) obj).t0();
                break;
            case 8:
                xwc xwcVar = (xwc) ((pvb) obj).b;
                if (xwcVar.G) {
                    xwcVar.a1();
                    break;
                }
                break;
            case 9:
                mwc mwcVar = (mwc) obj;
                xwc xwcVar2 = mwcVar.e;
                if (xwcVar2.f0 != null && (waVar = xwcVar2.a) != null) {
                    boolean z2 = xwcVar2.w0 && !waVar.canScrollVertically(1);
                    if (xwcVar2.h0 != z2) {
                        xwcVar2.h0 = z2;
                        xwcVar2.f0.animate().cancel();
                        ma6 ma6Var = xwcVar2.f0;
                        if (z2) {
                            ma6Var.setVisibility(0);
                            xwcVar2.f0.animate().alpha(1.0f).setDuration(180L).setInterpolator(j63.g).start();
                        } else {
                            ma6Var.setAlpha(0.0f);
                            xwcVar2.f0.setVisibility(4);
                        }
                    }
                }
                xwcVar2.i1();
                View m = xwcVar2.a.f3.m(xwcVar2.h);
                if (m != null) {
                    r6 = m.getY();
                    i = m.getHeight();
                }
                if (m != mwcVar.a || r6 != mwcVar.b || i != mwcVar.c) {
                    mwcVar.a = m;
                    mwcVar.b = r6;
                    mwcVar.c = i;
                    xwcVar2.b1();
                    break;
                }
                break;
            case 10:
                dzc dzcVar = (dzc) obj;
                kxc kxcVar = dzcVar.c;
                float cardRotationX = kxcVar.getCardRotationX();
                float cardRotationY = kxcVar.getCardRotationY();
                if (cardRotationX != dzcVar.b0 || cardRotationY != dzcVar.c0) {
                    dzcVar.b0 = cardRotationX;
                    dzcVar.c0 = cardRotationY;
                    dzcVar.M.invalidate();
                    break;
                }
                break;
            case 11:
                j0d j0dVar = (j0d) ((f7) obj).c;
                f7 f7Var = j0dVar.x;
                if (f7Var != null && j0dVar.a0 != null && f7Var.getHeight() > 0 && j0dVar.a0.getHeight() > 0) {
                    float paddingTop = j0dVar.fragmentView.getPaddingTop();
                    if (j0dVar.w.getVisibility() == 0) {
                        paddingTop = Math.max(paddingTop, (j0dVar.w.getScaleY() * (j0dVar.w.getContentBottom() - j0dVar.w.getPivotY())) + j0dVar.w.getPivotY() + j0dVar.w.getY());
                    }
                    float max = Math.max(0.0f, Math.min(j0dVar.fragmentView.getHeight() - j0dVar.fragmentView.getPaddingBottom(), j0dVar.a0.getY()) - paddingTop);
                    float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(ol.M(12.0f), max / 4.0f) * 2.0f)) / j0dVar.x.getHeight());
                    j0dVar.x.setPivotX(r2.getWidth() / 2.0f);
                    j0dVar.x.setPivotY(r2.getHeight() / 2.0f);
                    j0dVar.x.setScaleX(min);
                    j0dVar.x.setScaleY(min);
                    j0dVar.x.setTranslationY((((max / 2.0f) + paddingTop) - r1.getTop()) - (j0dVar.x.getHeight() / 2.0f));
                }
                if (j0dVar.b0 != null || j0dVar.c0 < 1.0f) {
                    j0dVar.G0();
                    break;
                }
                break;
            default:
                y0d y0dVar = (y0d) obj;
                kub kubVar = y0dVar.n;
                if (kubVar != null && y0dVar.F != null && kubVar.getHeight() > 0 && y0dVar.F.getHeight() > 0) {
                    float max2 = Math.max(y0dVar.fragmentView.getPaddingTop(), y0dVar.r.getY() + y0dVar.r.getHeight());
                    float max3 = Math.max(0.0f, Math.min(y0dVar.fragmentView.getHeight() - y0dVar.fragmentView.getPaddingBottom(), y0dVar.F.getY()) - max2);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(ol.M(12.0f), max3 / 4.0f) * 2.0f)) / y0dVar.n.getHeight());
                    y0dVar.n.setPivotX(r2.getWidth() / 2.0f);
                    y0dVar.n.setPivotY(r2.getHeight() / 2.0f);
                    y0dVar.n.setScaleX(min2);
                    y0dVar.n.setScaleY(min2);
                    y0dVar.n.setTranslationY((((max3 / 2.0f) + max2) - r1.getTop()) - (y0dVar.n.getHeight() / 2.0f));
                    break;
                }
                break;
        }
        return true;
    }
}
