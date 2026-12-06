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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class od implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ od(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        a aVar;
        ce9 ce9Var;
        ya yaVar;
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
                qd qdVar = (qd) obj;
                int[] iArr = qdVar.d;
                wd wdVar = qdVar.f;
                if (wdVar.E0 != null) {
                    qdVar.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    int[] iArr2 = wdVar.y0;
                    if (i2 != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i2;
                        iArr2[1] = iArr[1];
                        qdVar.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                aVar = ((e) ((kt1) obj).d).actionBar;
                aVar.invalidate();
                break;
            case 2:
                b32 b32Var = (b32) obj;
                dz dzVar = b32Var.f3;
                b32Var.T();
                if (b32Var.H1 != null) {
                    if (dzVar.j != b32Var.Z3) {
                        b32Var.t1();
                    }
                    b32Var.D(dzVar);
                }
                RectF rectF = b32Var.o4;
                RectF rectF2 = b32Var.p4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                x62 x62Var = chatAttachAlertPhotoLayout != null ? chatAttachAlertPhotoLayout.Q : null;
                if (chatAttachAlertPhotoLayout != null && x62Var != null && !b32Var.l1 && dzVar.x && b32Var.H1 == chatAttachAlertPhotoLayout && b32Var.I1 == null && !dzVar.m && !chatAttachAlertPhotoLayout.b1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && x62Var.getVisibility() == 0 && x62Var.getAlpha() == 1.0f && x62Var.getTranslationX() == 0.0f && x62Var.getScaleX() == 1.0f && x62Var.getScaleY() == 1.0f && x62Var.getWidth() > 0 && x62Var.getHeight() > 0 && !x62Var.e1()) {
                    z = true;
                }
                if (z) {
                    float x = x62Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + x62Var.getY();
                    rectF2.set(x + 1.0f, dzVar.u + ul.M(24.0f) + 1.0f, (x + x62Var.getWidth()) - 1.0f, (x62Var.getHeight() + y) - 1.0f);
                    z = !rectF2.isEmpty();
                    r6 = y;
                }
                if (z != b32Var.q4 || (z && !rectF2.equals(rectF))) {
                    b32Var.q4 = z;
                    if (z) {
                        rectF.set(rectF2);
                        b32Var.r4 = ((rectF.top - 1.0f) - r6) - 1.0f;
                    } else {
                        b32Var.r4 = Float.NaN;
                    }
                    b32Var.d.invalidate();
                    if (x62Var != null) {
                        x62Var.invalidate();
                        break;
                    }
                }
                break;
            case 3:
                h62 h62Var = (h62) obj;
                v52 v52Var = h62Var.d.i2;
                r6 = v52Var != null ? v52Var.d : 0.0f;
                if (r6 != h62Var.R0) {
                    h62Var.R0 = r6;
                    h62Var.w0();
                    break;
                }
                break;
            case 4:
                Field field = EditTextBoldCursor.F1;
                fo4 fo4Var = ((EditTextBoldCursor) obj).Z0;
                if (fo4Var != null) {
                    fo4Var.c();
                    break;
                }
                break;
            case 5:
                ((oy5) obj).invalidate();
                break;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.s7;
                profileActivity.e4();
                profileActivity.f4();
                profileActivity.g4();
                break;
            case 7:
                gsa gsaVar = (gsa) obj;
                if (gsaVar.a && gsaVar.b > 0) {
                    gsaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                gsaVar.s();
                if (gsaVar.h0 && (ce9Var = gsaVar.F) != null && !ce9Var.e0()) {
                    float p = gsaVar.p();
                    if (!Float.isInfinite(p)) {
                        gsaVar.h0 = false;
                        gsaVar.u(gsaVar.F, Math.round(p - gsaVar.V));
                        gsaVar.C();
                    }
                }
                if (gsaVar.a && gsaVar.b > 0) {
                    gsaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    gsaVar.b--;
                    gsaVar.c++;
                    break;
                }
                break;
            case 8:
                ((l9b) obj).t0();
                break;
            case 9:
                wyc wycVar = (wyc) ((mxb) obj).b;
                if (wycVar.G) {
                    wycVar.a1();
                    break;
                }
                break;
            case 10:
                lyc lycVar = (lyc) obj;
                wyc wycVar2 = lycVar.e;
                if (wycVar2.f0 != null && (yaVar = wycVar2.a) != null) {
                    boolean z2 = wycVar2.w0 && !yaVar.canScrollVertically(1);
                    if (wycVar2.h0 != z2) {
                        wycVar2.h0 = z2;
                        wycVar2.f0.animate().cancel();
                        db6 db6Var = wycVar2.f0;
                        if (z2) {
                            db6Var.setVisibility(0);
                            wycVar2.f0.animate().alpha(1.0f).setDuration(180L).setInterpolator(n63.g).start();
                        } else {
                            db6Var.setAlpha(0.0f);
                            wycVar2.f0.setVisibility(4);
                        }
                    }
                }
                wycVar2.i1();
                View m = wycVar2.a.g3.m(wycVar2.h);
                if (m != null) {
                    r6 = m.getY();
                    i = m.getHeight();
                }
                if (m != lycVar.a || r6 != lycVar.b || i != lycVar.c) {
                    lycVar.a = m;
                    lycVar.b = r6;
                    lycVar.c = i;
                    wycVar2.b1();
                    break;
                }
                break;
            case 11:
                a1d a1dVar = (a1d) obj;
                jzc jzcVar = a1dVar.c;
                float cardRotationX = jzcVar.getCardRotationX();
                float cardRotationY = jzcVar.getCardRotationY();
                if (cardRotationX != a1dVar.b0 || cardRotationY != a1dVar.c0) {
                    a1dVar.b0 = cardRotationX;
                    a1dVar.c0 = cardRotationY;
                    a1dVar.M.invalidate();
                    break;
                }
                break;
            case 12:
                e2d e2dVar = (e2d) ((h7) obj).c;
                h7 h7Var = e2dVar.x;
                if (h7Var != null && e2dVar.a0 != null && h7Var.getHeight() > 0 && e2dVar.a0.getHeight() > 0) {
                    float paddingTop = e2dVar.fragmentView.getPaddingTop();
                    if (e2dVar.w.getVisibility() == 0) {
                        paddingTop = Math.max(paddingTop, (e2dVar.w.getScaleY() * (e2dVar.w.getContentBottom() - e2dVar.w.getPivotY())) + e2dVar.w.getPivotY() + e2dVar.w.getY());
                    }
                    float max = Math.max(0.0f, Math.min(e2dVar.fragmentView.getHeight() - e2dVar.fragmentView.getPaddingBottom(), e2dVar.a0.getY()) - paddingTop);
                    float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(ul.M(12.0f), max / 4.0f) * 2.0f)) / e2dVar.x.getHeight());
                    e2dVar.x.setPivotX(r2.getWidth() / 2.0f);
                    e2dVar.x.setPivotY(r2.getHeight() / 2.0f);
                    e2dVar.x.setScaleX(min);
                    e2dVar.x.setScaleY(min);
                    e2dVar.x.setTranslationY((((max / 2.0f) + paddingTop) - r1.getTop()) - (e2dVar.x.getHeight() / 2.0f));
                }
                if (e2dVar.b0 != null || e2dVar.c0 < 1.0f) {
                    e2dVar.G0();
                    break;
                }
                break;
            default:
                u2d u2dVar = (u2d) obj;
                gwb gwbVar = u2dVar.n;
                if (gwbVar != null && u2dVar.F != null && gwbVar.getHeight() > 0 && u2dVar.F.getHeight() > 0) {
                    float max2 = Math.max(u2dVar.fragmentView.getPaddingTop(), u2dVar.r.getY() + u2dVar.r.getHeight());
                    float max3 = Math.max(0.0f, Math.min(u2dVar.fragmentView.getHeight() - u2dVar.fragmentView.getPaddingBottom(), u2dVar.F.getY()) - max2);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(ul.M(12.0f), max3 / 4.0f) * 2.0f)) / u2dVar.n.getHeight());
                    u2dVar.n.setPivotX(r2.getWidth() / 2.0f);
                    u2dVar.n.setPivotY(r2.getHeight() / 2.0f);
                    u2dVar.n.setScaleX(min2);
                    u2dVar.n.setScaleY(min2);
                    u2dVar.n.setTranslationY((((max3 / 2.0f) + max2) - r1.getTop()) - (u2dVar.n.getHeight() / 2.0f));
                    break;
                }
                break;
        }
        return true;
    }
}
