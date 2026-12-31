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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class t30 extends a {
    public final /* synthetic */ byte L1;
    public final /* synthetic */ Object M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t30(byte b, Context context, Object obj) {
        super(context, null);
        this.L1 = b;
        this.M1 = obj;
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void C() {
        switch (this.L1) {
            case 1:
                super.C();
                ((jl3) this.M1).h.a(false, true);
                break;
            default:
                super.C();
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final boolean F() {
        switch (this.L1) {
            case 1:
                ek3 ek3Var = ((jl3) this.M1).K3;
                return ek3Var != null && ek3Var.c();
            default:
                return super.F();
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void G(boolean z) {
        switch (this.L1) {
            case 1:
                ek3 ek3Var = ((jl3) this.M1).K3;
                if (ek3Var != null && ek3Var.c() && getBackButton() != null) {
                    getBackButton().animate().alpha(z ? 1.0f : 0.0f).start();
                }
                super.G(z);
                break;
            default:
                super.G(z);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void I(String str) {
        switch (this.L1) {
            case 1:
                ((jl3) this.M1).c0.b(true);
                setSearchFieldText("");
                break;
            default:
                super.I(str);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void L(int i, boolean z) {
        ImageView imageView;
        switch (this.L1) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.M1;
                super.L(i, z);
                if (!z) {
                    profileActivity.T5 = i;
                    profileActivity.t4();
                    ImageView imageView2 = profileActivity.b1;
                    if (imageView2 != null) {
                        imageView2.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                    }
                }
                if (profileActivity.M0 && (imageView = this.e) != null) {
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
    public final boolean V(View view) {
        switch (this.L1) {
            case 1:
                return super.V(view) || view == ((jl3) this.M1).q0;
            default:
                return super.V(view);
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void W(View[] viewArr, boolean[] zArr) {
        switch (this.L1) {
            case 1:
                super.W(viewArr, zArr);
                ((jl3) this.M1).h.a(true, true);
                break;
            default:
                super.W(viewArr, zArr);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.L1) {
            case 1:
                jl3 jl3Var = (jl3) this.M1;
                xk3 xk3Var = jl3Var.b0;
                if (xk3Var == null || xk3Var.getAlpha() <= 0.0f || !jl3Var.b.f) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.ActionBar.a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.L1) {
            case 6:
                super.onLayout(z, i, i2, i3, i4);
                ProfileActivity profileActivity = (ProfileActivity) this.M1;
                RectF rectF = ProfileActivity.o7;
                profileActivity.F4(false);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.L1) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.M1;
                ju5 ju5Var = profileActivity.b0;
                Rect rect = profileActivity.P2;
                ju5Var.getHitRect(rect);
                if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        byte b = this.L1;
        Object obj = this.M1;
        switch (b) {
            case 0:
                super.setAlpha(f);
                ((e40) obj).b.invalidate();
                break;
            case 1:
            case 6:
            default:
                super.setAlpha(f);
                break;
            case 2:
                super.setAlpha(f);
                ((vc8) obj).b.invalidate();
                break;
            case 3:
                super.setAlpha(f);
                ((PhotoViewer) obj).i0.invalidate();
                break;
            case 4:
                super.setAlpha(f);
                ((do8) obj).b.invalidate();
                break;
            case 5:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((gq8) obj).b.invalidate();
                    break;
                }
                break;
            case 7:
                super.setAlpha(f);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                secretMediaViewer.r.setAlpha(f);
                secretMediaViewer.n.setAlpha(f);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void setSearchFieldText(String str) {
        switch (this.L1) {
            case 1:
                jl3 jl3Var = (jl3) this.M1;
                jl3Var.b0.r.setText(str);
                n7 n7Var = jl3Var.b0.r;
                n7Var.setSelection(n7Var.length());
                break;
            default:
                super.setSearchFieldText(str);
                break;
        }
    }

    @Override // android.view.View
    public final void setTag(Object obj) {
        switch (this.L1) {
            case 5:
                super.setTag(obj);
                gq8 gq8Var = (gq8) this.M1;
                t30 t30Var = gq8Var.G1;
                if (t30Var != null && t30Var.getTag() != null) {
                    pm.q3(gq8Var, en2.h(ave.u0(ave.b5, gq8Var.K0)) > 0.699999988079071d);
                    break;
                } else {
                    e eVar = gq8Var.k1;
                    if (eVar != null) {
                        pm.q3(gq8Var, eVar.isLightStatusBar());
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
        switch (this.L1) {
            case 1:
                if (f != getTranslationY() && (view = ((jl3) this.M1).fragmentView) != null) {
                    view.invalidate();
                }
                super.setTranslationY(f);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void t(boolean z) {
        switch (this.L1) {
            case 1:
                jl3 jl3Var = (jl3) this.M1;
                jl3Var.b0.r.getText().clear();
                if (z && jl3Var.b0.r.isFocused()) {
                    pm.x1(jl3Var.b0.r);
                }
                jl3Var.b0.r.clearFocus();
                jl3Var.c0.b(false);
                break;
            default:
                super.t(z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t30(ss7 ss7Var, Context context, wue wueVar, byte b) {
        super(context, wueVar);
        this.L1 = b;
        this.M1 = ss7Var;
    }
}
