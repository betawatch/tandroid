// default package

import android.graphics.RectF;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.reflect.Field;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
        ra9 ra9Var;
        wa waVar;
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
                r6 = x10Var != null ? x10Var.getAlpha() : 0.0f;
                if (r6 != x42Var.A0) {
                    x42Var.A0 = r6;
                    x42Var.h0();
                    break;
                }
                break;
            case 2:
                Field field = EditTextBoldCursor.F1;
                dm4 dm4Var = ((EditTextBoldCursor) obj).Z0;
                if (dm4Var != null) {
                    dm4Var.c();
                    break;
                }
                break;
            case 3:
                ((fw5) obj).invalidate();
                break;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.T3();
                profileActivity.U3();
                break;
            case 5:
                poa poaVar = (poa) obj;
                if (poaVar.a && poaVar.b > 0) {
                    poaVar.f("PRE_DRAW_BEFORE", null, 0, 0, true);
                }
                poaVar.s();
                if (poaVar.h0 && (ra9Var = poaVar.F) != null && !ra9Var.e0()) {
                    float p = poaVar.p();
                    if (!Float.isInfinite(p)) {
                        poaVar.h0 = false;
                        poaVar.u(poaVar.F, Math.round(p - poaVar.V));
                        poaVar.C();
                    }
                }
                if (poaVar.a && poaVar.b > 0) {
                    poaVar.f("PRE_DRAW_AFTER", null, 0, 0, true);
                    poaVar.b--;
                    poaVar.c++;
                    break;
                }
                break;
            case 6:
                ((q5b) obj).s0();
                break;
            case 7:
                zuc zucVar = (zuc) ((qtb) obj).b;
                if (zucVar.G) {
                    zucVar.Z0();
                    break;
                }
                break;
            case 8:
                ouc oucVar = (ouc) obj;
                zuc zucVar2 = oucVar.e;
                if (zucVar2.f0 != null && (waVar = zucVar2.a) != null) {
                    boolean z = zucVar2.w0 && !waVar.canScrollVertically(1);
                    if (zucVar2.h0 != z) {
                        zucVar2.h0 = z;
                        zucVar2.f0.animate().cancel();
                        v86 v86Var = zucVar2.f0;
                        if (z) {
                            v86Var.setVisibility(0);
                            zucVar2.f0.animate().alpha(1.0f).setDuration(180L).setInterpolator(v43.g).start();
                        } else {
                            v86Var.setAlpha(0.0f);
                            zucVar2.f0.setVisibility(4);
                        }
                    }
                }
                zucVar2.h1();
                View m = zucVar2.a.f3.m(zucVar2.h);
                if (m != null) {
                    r6 = m.getY();
                    i = m.getHeight();
                }
                if (m != oucVar.a || r6 != oucVar.b || i != oucVar.c) {
                    oucVar.a = m;
                    oucVar.b = r6;
                    oucVar.c = i;
                    zucVar2.a1();
                    break;
                }
                break;
            case 9:
                dxc dxcVar = (dxc) obj;
                lvc lvcVar = dxcVar.c;
                float cardRotationX = lvcVar.getCardRotationX();
                float cardRotationY = lvcVar.getCardRotationY();
                if (cardRotationX != dxcVar.b0 || cardRotationY != dxcVar.c0) {
                    dxcVar.b0 = cardRotationX;
                    dxcVar.c0 = cardRotationY;
                    dxcVar.M.invalidate();
                    break;
                }
                break;
            case 10:
                kyc kycVar = (kyc) ((f7) obj).c;
                f7 f7Var = kycVar.x;
                if (f7Var != null && kycVar.a0 != null && f7Var.getHeight() > 0 && kycVar.a0.getHeight() > 0) {
                    float paddingTop = kycVar.fragmentView.getPaddingTop();
                    if (kycVar.w.getVisibility() == 0) {
                        paddingTop = Math.max(paddingTop, (kycVar.w.getScaleY() * (kycVar.w.getContentBottom() - kycVar.w.getPivotY())) + kycVar.w.getPivotY() + kycVar.w.getY());
                    }
                    float max = Math.max(0.0f, Math.min(kycVar.fragmentView.getHeight() - kycVar.fragmentView.getPaddingBottom(), kycVar.a0.getY()) - paddingTop);
                    float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(hl.M(12.0f), max / 4.0f) * 2.0f)) / kycVar.x.getHeight());
                    kycVar.x.setPivotX(r3.getWidth() / 2.0f);
                    kycVar.x.setPivotY(r3.getHeight() / 2.0f);
                    kycVar.x.setScaleX(min);
                    kycVar.x.setScaleY(min);
                    kycVar.x.setTranslationY((((max / 2.0f) + paddingTop) - r2.getTop()) - (kycVar.x.getHeight() / 2.0f));
                }
                if (kycVar.b0 != null || kycVar.c0 < 1.0f) {
                    kycVar.F0();
                    break;
                }
                break;
            default:
                azc azcVar = (azc) obj;
                lsb lsbVar = azcVar.n;
                if (lsbVar != null && azcVar.F != null && lsbVar.getHeight() > 0 && azcVar.F.getHeight() > 0) {
                    float max2 = Math.max(azcVar.fragmentView.getPaddingTop(), azcVar.r.getY() + azcVar.r.getHeight());
                    float max3 = Math.max(0.0f, Math.min(azcVar.fragmentView.getHeight() - azcVar.fragmentView.getPaddingBottom(), azcVar.F.getY()) - max2);
                    float min2 = Math.min(1.0f, Math.max(0.0f, max3 - (Math.min(hl.M(12.0f), max3 / 4.0f) * 2.0f)) / azcVar.n.getHeight());
                    azcVar.n.setPivotX(r3.getWidth() / 2.0f);
                    azcVar.n.setPivotY(r3.getHeight() / 2.0f);
                    azcVar.n.setScaleX(min2);
                    azcVar.n.setScaleY(min2);
                    azcVar.n.setTranslationY((((max3 / 2.0f) + max2) - r2.getTop()) - (azcVar.n.getHeight() / 2.0f));
                    break;
                }
                break;
        }
        return true;
    }
}
