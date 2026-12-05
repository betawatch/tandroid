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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        td9 td9Var;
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
                yy yyVar = w22Var.f3;
                w22Var.T();
                if (w22Var.H1 != null) {
                    if (yyVar.j != w22Var.Z3) {
                        w22Var.t1();
                    }
                    w22Var.D(yyVar);
                }
                RectF rectF = w22Var.o4;
                RectF rectF2 = w22Var.p4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
                s62 s62Var = chatAttachAlertPhotoLayout != null ? chatAttachAlertPhotoLayout.Q : null;
                if (chatAttachAlertPhotoLayout != null && s62Var != null && !w22Var.l1 && yyVar.x && w22Var.H1 == chatAttachAlertPhotoLayout && w22Var.I1 == null && !yyVar.m && !chatAttachAlertPhotoLayout.b1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && s62Var.getVisibility() == 0 && s62Var.getAlpha() == 1.0f && s62Var.getTranslationX() == 0.0f && s62Var.getScaleX() == 1.0f && s62Var.getScaleY() == 1.0f && s62Var.getWidth() > 0 && s62Var.getHeight() > 0 && !s62Var.d1()) {
                    z = true;
                }
                if (z) {
                    float x = s62Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + s62Var.getY();
                    rectF2.set(x + 1.0f, yyVar.u + pl.M(24.0f) + 1.0f, (x + s62Var.getWidth()) - 1.0f, (s62Var.getHeight() + y) - 1.0f);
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
                eo4 eo4Var = ((EditTextBoldCursor) obj).Z0;
                if (eo4Var != null) {
                    eo4Var.c();
                    break;
                }
                break;
            case 4:
                ((jy5) obj).invalidate();
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.a7;
                profileActivity.U3();
                profileActivity.V3();
                break;
            case 6:
                tra traVar = (tra) obj;
                if (traVar.a && traVar.b > 0) {
                    traVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                traVar.s();
                if (traVar.h0 && (td9Var = traVar.F) != null && !td9Var.e0()) {
                    float p = traVar.p();
                    if (!Float.isInfinite(p)) {
                        traVar.h0 = false;
                        traVar.u(traVar.F, Math.round(p - traVar.V));
                        traVar.C();
                    }
                }
                if (traVar.a && traVar.b > 0) {
                    traVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    traVar.b--;
                    traVar.c++;
                    break;
                }
                break;
            case 7:
                ((c9b) obj).t0();
                break;
            case 8:
                pyc pycVar = (pyc) ((fxb) obj).b;
                if (pycVar.G) {
                    pycVar.a1();
                    break;
                }
                break;
            case 9:
                eyc eycVar = (eyc) obj;
                pyc pycVar2 = eycVar.e;
                if (pycVar2.f0 != null && (waVar = pycVar2.a) != null) {
                    boolean z2 = pycVar2.w0 && !waVar.canScrollVertically(1);
                    if (pycVar2.h0 != z2) {
                        pycVar2.h0 = z2;
                        pycVar2.f0.animate().cancel();
                        ya6 ya6Var = pycVar2.f0;
                        if (z2) {
                            ya6Var.setVisibility(0);
                            pycVar2.f0.animate().alpha(1.0f).setDuration(180L).setInterpolator(j63.g).start();
                        } else {
                            ya6Var.setAlpha(0.0f);
                            pycVar2.f0.setVisibility(4);
                        }
                    }
                }
                pycVar2.i1();
                View m = pycVar2.a.f3.m(pycVar2.h);
                if (m != null) {
                    r6 = m.getY();
                    i = m.getHeight();
                }
                if (m != eycVar.a || r6 != eycVar.b || i != eycVar.c) {
                    eycVar.a = m;
                    eycVar.b = r6;
                    eycVar.c = i;
                    pycVar2.b1();
                    break;
                }
                break;
            case 10:
                t0d t0dVar = (t0d) obj;
                czc czcVar = t0dVar.c;
                float cardRotationX = czcVar.getCardRotationX();
                float cardRotationY = czcVar.getCardRotationY();
                if (cardRotationX != t0dVar.b0 || cardRotationY != t0dVar.c0) {
                    t0dVar.b0 = cardRotationX;
                    t0dVar.c0 = cardRotationY;
                    t0dVar.M.invalidate();
                    break;
                }
                break;
            case 11:
                x1d x1dVar = (x1d) ((g7) obj).c;
                g7 g7Var = x1dVar.x;
                if (g7Var != null && x1dVar.a0 != null && g7Var.getHeight() > 0 && x1dVar.a0.getHeight() > 0) {
                    float paddingTop = x1dVar.fragmentView.getPaddingTop();
                    if (x1dVar.w.getVisibility() == 0) {
                        paddingTop = Math.max(paddingTop, (x1dVar.w.getScaleY() * (x1dVar.w.getContentBottom() - x1dVar.w.getPivotY())) + x1dVar.w.getPivotY() + x1dVar.w.getY());
                    }
                    float max = Math.max(0.0f, Math.min(x1dVar.fragmentView.getHeight() - x1dVar.fragmentView.getPaddingBottom(), x1dVar.a0.getY()) - paddingTop);
                    float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(pl.M(12.0f), max / 4.0f) * 2.0f)) / x1dVar.x.getHeight());
                    x1dVar.x.setPivotX(r2.getWidth() / 2.0f);
                    x1dVar.x.setPivotY(r2.getHeight() / 2.0f);
                    x1dVar.x.setScaleX(min);
                    x1dVar.x.setScaleY(min);
                    x1dVar.x.setTranslationY((((max / 2.0f) + paddingTop) - r1.getTop()) - (x1dVar.x.getHeight() / 2.0f));
                }
                if (x1dVar.b0 != null || x1dVar.c0 < 1.0f) {
                    x1dVar.G0();
                    break;
                }
                break;
            default:
                n2d n2dVar = (n2d) obj;
                zvb zvbVar = n2dVar.n;
                if (zvbVar != null && n2dVar.F != null && zvbVar.getHeight() > 0 && n2dVar.F.getHeight() > 0) {
                    float max2 = Math.max(n2dVar.fragmentView.getPaddingTop(), n2dVar.r.getY() + n2dVar.r.getHeight());
                    float max3 = Math.max(0.0f, Math.min(n2dVar.fragmentView.getHeight() - n2dVar.fragmentView.getPaddingBottom(), n2dVar.F.getY()) - max2);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(pl.M(12.0f), max3 / 4.0f) * 2.0f)) / n2dVar.n.getHeight());
                    n2dVar.n.setPivotX(r2.getWidth() / 2.0f);
                    n2dVar.n.setPivotY(r2.getHeight() / 2.0f);
                    n2dVar.n.setScaleX(min2);
                    n2dVar.n.setScaleY(min2);
                    n2dVar.n.setTranslationY((((max3 / 2.0f) + max2) - r1.getTop()) - (n2dVar.n.getHeight() / 2.0f));
                    break;
                }
                break;
        }
        return true;
    }
}
