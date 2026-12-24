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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
        bi9 bi9Var;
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
                aVar = ((e) ((ft1) obj).d).actionBar;
                aVar.invalidate();
                break;
            case 3:
                u22 u22Var = (u22) obj;
                iz izVar = u22Var.f3;
                u22Var.S();
                if (u22Var.H1 != null) {
                    if (izVar.j != u22Var.Z3) {
                        u22Var.t1();
                    }
                    u22Var.D(izVar);
                }
                RectF rectF = u22Var.o4;
                RectF rectF2 = u22Var.p4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = u22Var.p1;
                s62 s62Var = chatAttachAlertPhotoLayout != null ? chatAttachAlertPhotoLayout.Q : null;
                if (chatAttachAlertPhotoLayout != null && s62Var != null && !u22Var.l1 && izVar.x && u22Var.H1 == chatAttachAlertPhotoLayout && u22Var.I1 == null && !izVar.m && !chatAttachAlertPhotoLayout.h1 && chatAttachAlertPhotoLayout.getVisibility() == 0 && chatAttachAlertPhotoLayout.getAlpha() == 1.0f && chatAttachAlertPhotoLayout.getTranslationX() == 0.0f && chatAttachAlertPhotoLayout.getScaleX() == 1.0f && chatAttachAlertPhotoLayout.getScaleY() == 1.0f && s62Var.getVisibility() == 0 && s62Var.getAlpha() == 1.0f && s62Var.getTranslationX() == 0.0f && s62Var.getScaleX() == 1.0f && s62Var.getScaleY() == 1.0f && s62Var.getWidth() > 0 && s62Var.getHeight() > 0 && !s62Var.f1()) {
                    z = true;
                }
                if (z) {
                    float x = s62Var.getX() + chatAttachAlertPhotoLayout.getX();
                    float y = chatAttachAlertPhotoLayout.getY() + s62Var.getY();
                    rectF2.set(x + 1.0f, izVar.u + bm.M(24.0f) + 1.0f, (x + s62Var.getWidth()) - 1.0f, (s62Var.getHeight() + y) - 1.0f);
                    z = !rectF2.isEmpty();
                    r7 = y;
                }
                if (z != u22Var.q4 || (z && !rectF2.equals(rectF))) {
                    u22Var.q4 = z;
                    if (z) {
                        rectF.set(rectF2);
                        u22Var.r4 = ((rectF.top - 1.0f) - r7) - 1.0f;
                    } else {
                        u22Var.r4 = Float.NaN;
                    }
                    u22Var.d.invalidate();
                    if (s62Var != null) {
                        s62Var.invalidate();
                        break;
                    }
                }
                break;
            case 4:
                c62 c62Var = (c62) obj;
                p52 p52Var = c62Var.d.i2;
                r7 = p52Var != null ? p52Var.d : 0.0f;
                if (r7 != c62Var.R0) {
                    c62Var.R0 = r7;
                    c62Var.x0();
                    break;
                }
                break;
            case 5:
                Field field = EditTextBoldCursor.F1;
                yo4 yo4Var = ((EditTextBoldCursor) obj).Z0;
                if (yo4Var != null) {
                    yo4Var.c();
                    break;
                }
                break;
            case 6:
                ((c16) obj).invalidate();
                break;
            case 7:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF3 = ProfileActivity.g7;
                profileActivity.h4();
                profileActivity.i4();
                break;
            case 8:
                bwa bwaVar = (bwa) obj;
                if (bwaVar.a && bwaVar.b > 0) {
                    bwaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                bwaVar.s();
                if (bwaVar.h0 && (bi9Var = bwaVar.F) != null && !bi9Var.g0()) {
                    float p = bwaVar.p();
                    if (!Float.isInfinite(p)) {
                        bwaVar.h0 = false;
                        bwaVar.u(bwaVar.F, Math.round(p - bwaVar.V));
                        bwaVar.C();
                    }
                }
                if (bwaVar.a && bwaVar.b > 0) {
                    bwaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    bwaVar.b--;
                    bwaVar.c++;
                    break;
                }
                break;
            case 9:
                ((pdb) obj).u0();
                break;
            case 10:
                s4d s4dVar = (s4d) ((n2c) obj).b;
                if (s4dVar.G) {
                    s4dVar.b1();
                    break;
                }
                break;
            case 11:
                h4d h4dVar = (h4d) obj;
                s4d s4dVar2 = h4dVar.e;
                if (s4dVar2.f0 != null && (zaVar = s4dVar2.a) != null) {
                    boolean z2 = s4dVar2.w0 && !zaVar.canScrollVertically(1);
                    if (s4dVar2.h0 != z2) {
                        s4dVar2.h0 = z2;
                        s4dVar2.f0.animate().cancel();
                        ud6 ud6Var = s4dVar2.f0;
                        if (z2) {
                            ud6Var.setVisibility(0);
                            s4dVar2.f0.animate().alpha(1.0f).setDuration(180L).setInterpolator(a73.g).start();
                        } else {
                            ud6Var.setAlpha(0.0f);
                            s4dVar2.f0.setVisibility(4);
                        }
                    }
                }
                s4dVar2.j1();
                View m = s4dVar2.a.f3.m(s4dVar2.h);
                if (m != null) {
                    r7 = m.getY();
                    i = m.getHeight();
                }
                if (m != h4dVar.a || r7 != h4dVar.b || i != h4dVar.c) {
                    h4dVar.a = m;
                    h4dVar.b = r7;
                    h4dVar.c = i;
                    s4dVar2.c1();
                    break;
                }
                break;
            case 12:
                x6d x6dVar = (x6d) obj;
                f5d f5dVar = x6dVar.c;
                float cardRotationX = f5dVar.getCardRotationX();
                float cardRotationY = f5dVar.getCardRotationY();
                if (cardRotationX != x6dVar.b0 || cardRotationY != x6dVar.c0) {
                    x6dVar.b0 = cardRotationX;
                    x6dVar.c0 = cardRotationY;
                    x6dVar.M.invalidate();
                    break;
                }
                break;
            case 13:
                e8d e8dVar = (e8d) ((h7) obj).c;
                h7 h7Var = e8dVar.x;
                if (h7Var != null && e8dVar.a0 != null && h7Var.getHeight() > 0 && e8dVar.a0.getHeight() > 0) {
                    float currentActionBarHeight = a.getCurrentActionBarHeight() + e8dVar.getSimpleGlassTopInset();
                    if (e8dVar.w.getVisibility() == 0) {
                        currentActionBarHeight = Math.max(currentActionBarHeight, (e8dVar.w.getScaleY() * (e8dVar.w.getContentBottom() - e8dVar.w.getPivotY())) + e8dVar.w.getPivotY() + e8dVar.w.getY());
                    }
                    float max = Math.max(0.0f, Math.min(e8dVar.fragmentView.getHeight() - e8dVar.fragmentView.getPaddingBottom(), e8dVar.a0.getY()) - currentActionBarHeight);
                    float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(bm.M(12.0f), max / 4.0f) * 2.0f)) / e8dVar.x.getHeight());
                    e8dVar.x.setPivotX(r3.getWidth() / 2.0f);
                    e8dVar.x.setPivotY(r3.getHeight() / 2.0f);
                    e8dVar.x.setScaleX(min);
                    e8dVar.x.setScaleY(min);
                    e8dVar.x.setTranslationY((((max / 2.0f) + currentActionBarHeight) - r2.getTop()) - (e8dVar.x.getHeight() / 2.0f));
                }
                if (e8dVar.b0 != null || e8dVar.c0 < 1.0f) {
                    e8dVar.H0();
                    break;
                }
                break;
            default:
                u8d u8dVar = (u8d) obj;
                d1c d1cVar = u8dVar.n;
                if (d1cVar != null && u8dVar.F != null && d1cVar.getHeight() > 0 && u8dVar.F.getHeight() > 0) {
                    float max2 = Math.max(a.getCurrentActionBarHeight() + u8dVar.getSimpleGlassTopInset(), u8dVar.r.getY() + u8dVar.r.getHeight());
                    float max3 = Math.max(0.0f, Math.min(u8dVar.fragmentView.getHeight() - u8dVar.fragmentView.getPaddingBottom(), u8dVar.F.getY()) - max2);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(bm.M(12.0f), max3 / 4.0f) * 2.0f)) / u8dVar.n.getHeight());
                    u8dVar.n.setPivotX(r3.getWidth() / 2.0f);
                    u8dVar.n.setPivotY(r3.getHeight() / 2.0f);
                    u8dVar.n.setScaleX(min2);
                    u8dVar.n.setScaleY(min2);
                    u8dVar.n.setTranslationY((((max3 / 2.0f) + max2) - r2.getTop()) - (u8dVar.n.getHeight() / 2.0f));
                    break;
                }
                break;
        }
        return true;
    }
}
