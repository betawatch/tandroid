// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class u20 extends a {
    public final /* synthetic */ byte I1;
    public final /* synthetic */ Object J1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u20(byte b, Context context, Object obj) {
        super(context, null);
        this.I1 = b;
        this.J1 = obj;
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void A() {
        switch (this.I1) {
            case 1:
                super.A();
                ((rl3) this.J1).h.a(false, true);
                break;
            default:
                super.A();
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final boolean E() {
        switch (this.I1) {
            case 1:
                jk3 jk3Var = ((rl3) this.J1).H3;
                return jk3Var != null && jk3Var.c();
            default:
                return super.E();
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void F(boolean z) {
        switch (this.I1) {
            case 1:
                jk3 jk3Var = ((rl3) this.J1).H3;
                if (jk3Var != null && jk3Var.c() && getBackButton() != null) {
                    getBackButton().animate().alpha(z ? 1.0f : 0.0f).start();
                }
                super.F(z);
                break;
            default:
                super.F(z);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void L(int i, boolean z) {
        ImageView imageView;
        switch (this.I1) {
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.J1;
                super.L(i, z);
                if (!z) {
                    profileActivity.I5 = i;
                    profileActivity.W3();
                    ImageView imageView2 = profileActivity.Y0;
                    if (imageView2 != null) {
                        imageView2.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                    }
                }
                if (profileActivity.J0 && (imageView = this.e) != null) {
                    imageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
                    break;
                }
                break;
            default:
                super.L(i, z);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final boolean U(View view) {
        switch (this.I1) {
            case 1:
                return super.U(view) || view == ((rl3) this.J1).n0;
            default:
                return super.U(view);
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void V(View[] viewArr, boolean[] zArr) {
        switch (this.I1) {
            case 1:
                super.V(viewArr, zArr);
                ((rl3) this.J1).h.a(true, true);
                break;
            default:
                super.V(viewArr, zArr);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.I1) {
            case 1:
                rl3 rl3Var = (rl3) this.J1;
                el3 el3Var = rl3Var.Y;
                if (el3Var == null || el3Var.getAlpha() <= 0.0f || !rl3Var.b.f) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.ActionBar.a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.I1) {
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                ProfileActivity profileActivity = (ProfileActivity) this.J1;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.i4(false);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.I1) {
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.J1;
                z56 z56Var = profileActivity.Y;
                Rect rect = profileActivity.M2;
                z56Var.getHitRect(rect);
                if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void r(boolean z) {
        switch (this.I1) {
            case 1:
                rl3 rl3Var = (rl3) this.J1;
                rl3Var.Y.r.getText().clear();
                if (z && rl3Var.Y.r.isFocused()) {
                    ol.u1(rl3Var.Y.r);
                }
                rl3Var.Y.r.clearFocus();
                rl3Var.Z.b(false);
                break;
            default:
                super.r(z);
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        byte b = this.I1;
        Object obj = this.J1;
        switch (b) {
            case 0:
                super.setAlpha(f);
                ((f30) obj).b.invalidate();
                break;
            case 1:
            case 5:
            default:
                super.setAlpha(f);
                break;
            case 2:
                super.setAlpha(f);
                ((PhotoViewer) obj).f0.invalidate();
                break;
            case 3:
                super.setAlpha(f);
                ((ao8) obj).b.invalidate();
                break;
            case 4:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((cq8) obj).b.invalidate();
                    break;
                }
                break;
            case 6:
                super.setAlpha(f);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                secretMediaViewer.r.setAlpha(f);
                secretMediaViewer.n.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTag(Object obj) {
        switch (this.I1) {
            case 4:
                super.setTag(obj);
                cq8 cq8Var = (cq8) this.J1;
                u20 u20Var = cq8Var.D1;
                if (u20Var != null && u20Var.getTag() != null) {
                    ol.m3(cq8Var, lo2.h(wtb.v0(wtb.h5, cq8Var.H0)) > 0.699999988079071d);
                    break;
                } else {
                    e eVar = cq8Var.h1;
                    if (eVar != null) {
                        ol.m3(cq8Var, eVar.isLightStatusBar());
                        break;
                    }
                }
                break;
            default:
                super.setTag(obj);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.View
    public final void setTranslationY(float f) {
        View view;
        switch (this.I1) {
            case 1:
                if (f != getTranslationY() && (view = ((rl3) this.J1).fragmentView) != null) {
                    view.invalidate();
                }
                super.setTranslationY(f);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u20(zr7 zr7Var, Context context, rtb rtbVar, byte b) {
        super(context, rtbVar);
        this.I1 = b;
        this.J1 = zr7Var;
    }
}
