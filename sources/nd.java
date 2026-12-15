// default package

import android.animation.AnimatorSet;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.reflect.Field;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nd implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        a aVar;
        dg9 dg9Var;
        za zaVar;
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
                pd pdVar = (pd) obj;
                if (pdVar.w.E0 != null && pdVar.a()) {
                    pdVar.invalidate();
                    break;
                }
                break;
            case 1:
                ce ceVar = (ce) obj;
                if (ceVar.h != null) {
                    ViewTreeObserver viewTreeObserver = ceVar.g.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnPreDrawListener(ceVar.h);
                    }
                    ceVar.h = null;
                    ceVar.g = null;
                }
                AnimatorSet d = ceVar.d(1.0f, 1.0f, null);
                ceVar.a = d;
                d.start();
                ceVar.q();
                break;
            case 2:
                aVar = ((e) ((mt1) obj).d).actionBar;
                aVar.invalidate();
                break;
            case 3:
                b32 b32Var = (b32) obj;
                iz izVar = b32Var.f3;
                b32Var.T();
                if (b32Var.H1 != null) {
                    if (izVar.j != b32Var.Z3) {
                        b32Var.t1();
                    }
                    b32Var.D(izVar);
                }
                RectF rectF = b32Var.o4;
                RectF rectF2 = b32Var.p4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                x20 x20Var = chatAttachAlertPhotoLayout != null ? chatAttachAlertPhotoLayout.Q : null;
                if (chatAttachAlertPhotoLayout != null && x20Var != null && !b32Var.l1 && izVar.x && b32Var.H1 == chatAttachAlertPhotoLayout && b32Var.I1 == null && !izVar.m && !chatAttachAlertPhotoLayout.n1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && x20Var.getVisibility() == 0 && x20Var.getAlpha() == 1.0f && x20Var.getTranslationX() == 0.0f && x20Var.getScaleX() == 1.0f && x20Var.getScaleY() == 1.0f && x20Var.getWidth() > 0 && x20Var.getHeight() > 0 && !x20Var.e1()) {
                    z = true;
                }
                if (z) {
                    float x = x20Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + x20Var.getY();
                    rectF2.set(x + 1.0f, izVar.u + bm.M(24.0f) + 1.0f, (x + x20Var.getWidth()) - 1.0f, (x20Var.getHeight() + y) - 1.0f);
                    z = !rectF2.isEmpty();
                    r7 = y;
                }
                if (z != b32Var.q4 || (z && !rectF2.equals(rectF))) {
                    b32Var.q4 = z;
                    if (z) {
                        rectF.set(rectF2);
                        b32Var.r4 = ((rectF.top - 1.0f) - r7) - 1.0f;
                    } else {
                        b32Var.r4 = Float.NaN;
                    }
                    b32Var.d.invalidate();
                    if (x20Var != null) {
                        x20Var.invalidate();
                        break;
                    }
                }
                break;
            case 4:
                i62 i62Var = (i62) obj;
                v52 v52Var = i62Var.d.i2;
                r7 = v52Var != null ? v52Var.d : 0.0f;
                if (r7 != i62Var.R0) {
                    i62Var.R0 = r7;
                    i62Var.x0();
                    break;
                }
                break;
            case 5:
                Field field = EditTextBoldCursor.F1;
                zo4 zo4Var = ((EditTextBoldCursor) obj).Z0;
                if (zo4Var != null) {
                    zo4Var.c();
                    break;
                }
                break;
            case 6:
                ((o06) obj).invalidate();
                break;
            case 7:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.s7;
                profileActivity.f4();
                profileActivity.g4();
                profileActivity.h4();
                break;
            case 8:
                hua huaVar = (hua) obj;
                if (huaVar.a && huaVar.b > 0) {
                    huaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                huaVar.s();
                if (huaVar.h0 && (dg9Var = huaVar.F) != null && !dg9Var.f0()) {
                    float p = huaVar.p();
                    if (!Float.isInfinite(p)) {
                        huaVar.h0 = false;
                        huaVar.u(huaVar.F, Math.round(p - huaVar.V));
                        huaVar.C();
                    }
                }
                if (huaVar.a && huaVar.b > 0) {
                    huaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    huaVar.b--;
                    huaVar.c++;
                    break;
                }
                break;
            case 9:
                ((sbb) obj).u0();
                break;
            case 10:
                i1d i1dVar = (i1d) ((n4b) obj).c;
                if (i1dVar.G) {
                    i1dVar.b1();
                    break;
                }
                break;
            case 11:
                x0d x0dVar = (x0d) obj;
                i1d i1dVar2 = x0dVar.e;
                if (i1dVar2.f0 != null && (zaVar = i1dVar2.a) != null) {
                    boolean z2 = i1dVar2.w0 && !zaVar.canScrollVertically(1);
                    if (i1dVar2.h0 != z2) {
                        i1dVar2.h0 = z2;
                        i1dVar2.f0.animate().cancel();
                        fd6 fd6Var = i1dVar2.f0;
                        if (z2) {
                            fd6Var.setVisibility(0);
                            i1dVar2.f0.animate().alpha(1.0f).setDuration(180L).setInterpolator(f73.g).start();
                        } else {
                            fd6Var.setAlpha(0.0f);
                            i1dVar2.f0.setVisibility(4);
                        }
                    }
                }
                i1dVar2.j1();
                View m = i1dVar2.a.g3.m(i1dVar2.h);
                if (m != null) {
                    r7 = m.getY();
                    i = m.getHeight();
                }
                if (m != x0dVar.a || r7 != x0dVar.b || i != x0dVar.c) {
                    x0dVar.a = m;
                    x0dVar.b = r7;
                    x0dVar.c = i;
                    i1dVar2.c1();
                    break;
                }
                break;
            case 12:
                n3d n3dVar = (n3d) obj;
                u1d u1dVar = n3dVar.c;
                float cardRotationX = u1dVar.getCardRotationX();
                float cardRotationY = u1dVar.getCardRotationY();
                if (cardRotationX != n3dVar.b0 || cardRotationY != n3dVar.c0) {
                    n3dVar.b0 = cardRotationX;
                    n3dVar.c0 = cardRotationY;
                    n3dVar.M.invalidate();
                    break;
                }
                break;
            case 13:
                t4d t4dVar = (t4d) ((h7) obj).c;
                h7 h7Var = t4dVar.x;
                if (h7Var != null && t4dVar.a0 != null && h7Var.getHeight() > 0 && t4dVar.a0.getHeight() > 0) {
                    float paddingTop = t4dVar.fragmentView.getPaddingTop();
                    if (t4dVar.w.getVisibility() == 0) {
                        paddingTop = Math.max(paddingTop, (t4dVar.w.getScaleY() * (t4dVar.w.getContentBottom() - t4dVar.w.getPivotY())) + t4dVar.w.getPivotY() + t4dVar.w.getY());
                    }
                    float max = Math.max(0.0f, Math.min(t4dVar.fragmentView.getHeight() - t4dVar.fragmentView.getPaddingBottom(), t4dVar.a0.getY()) - paddingTop);
                    float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(bm.M(12.0f), max / 4.0f) * 2.0f)) / t4dVar.x.getHeight());
                    t4dVar.x.setPivotX(r3.getWidth() / 2.0f);
                    t4dVar.x.setPivotY(r3.getHeight() / 2.0f);
                    t4dVar.x.setScaleX(min);
                    t4dVar.x.setScaleY(min);
                    t4dVar.x.setTranslationY((((max / 2.0f) + paddingTop) - r2.getTop()) - (t4dVar.x.getHeight() / 2.0f));
                }
                if (t4dVar.b0 != null || t4dVar.c0 < 1.0f) {
                    t4dVar.H0();
                    break;
                }
                break;
            default:
                j5d j5dVar = (j5d) obj;
                qyb qybVar = j5dVar.n;
                if (qybVar != null && j5dVar.F != null && qybVar.getHeight() > 0 && j5dVar.F.getHeight() > 0) {
                    float max2 = Math.max(j5dVar.fragmentView.getPaddingTop(), j5dVar.r.getY() + j5dVar.r.getHeight());
                    float max3 = Math.max(0.0f, Math.min(j5dVar.fragmentView.getHeight() - j5dVar.fragmentView.getPaddingBottom(), j5dVar.F.getY()) - max2);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(bm.M(12.0f), max3 / 4.0f) * 2.0f)) / j5dVar.n.getHeight());
                    j5dVar.n.setPivotX(r3.getWidth() / 2.0f);
                    j5dVar.n.setPivotY(r3.getHeight() / 2.0f);
                    j5dVar.n.setScaleX(min2);
                    j5dVar.n.setScaleY(min2);
                    j5dVar.n.setTranslationY((((max3 / 2.0f) + max2) - r2.getTop()) - (j5dVar.n.getHeight() / 2.0f));
                    break;
                }
                break;
        }
        return true;
    }
}
