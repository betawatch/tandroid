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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class e30 extends a {
    public final /* synthetic */ byte I1;
    public final /* synthetic */ Object J1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e30(byte b, Context context, Object obj) {
        super(context, null);
        this.I1 = b;
        this.J1 = obj;
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void B() {
        switch (this.I1) {
            case 1:
                super.B();
                ((am3) this.J1).h.a(false, true);
                break;
            default:
                super.B();
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final boolean E() {
        switch (this.I1) {
            case 1:
                sk3 sk3Var = ((am3) this.J1).H3;
                return sk3Var != null && sk3Var.c();
            default:
                return super.E();
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void F(boolean z) {
        switch (this.I1) {
            case 1:
                sk3 sk3Var = ((am3) this.J1).H3;
                if (sk3Var != null && sk3Var.c() && getBackButton() != null) {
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
    public final void H(String str) {
        switch (this.I1) {
            case 1:
                ((am3) this.J1).Z.b(true);
                setSearchFieldText("");
                break;
            default:
                super.H(str);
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
                    profileActivity.W5 = i;
                    profileActivity.h4();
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
                return super.U(view) || view == ((am3) this.J1).n0;
            default:
                return super.U(view);
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void V(View[] viewArr, boolean[] zArr) {
        switch (this.I1) {
            case 1:
                super.V(viewArr, zArr);
                ((am3) this.J1).h.a(true, true);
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
                am3 am3Var = (am3) this.J1;
                nl3 nl3Var = am3Var.Y;
                if (nl3Var == null || nl3Var.getAlpha() <= 0.0f || !am3Var.b.f) {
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
                RectF rectF = ProfileActivity.s7;
                profileActivity.t4(false);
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
                u76 u76Var = profileActivity.Y;
                Rect rect = profileActivity.M2;
                u76Var.getHitRect(rect);
                if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void s(boolean z) {
        switch (this.I1) {
            case 1:
                am3 am3Var = (am3) this.J1;
                am3Var.Y.r.getText().clear();
                if (z && am3Var.Y.r.isFocused()) {
                    am.w1(am3Var.Y.r);
                }
                am3Var.Y.r.clearFocus();
                am3Var.Z.b(false);
                break;
            default:
                super.s(z);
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
                ((p30) obj).b.invalidate();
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
                ((mq8) obj).b.invalidate();
                break;
            case 4:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((os8) obj).b.invalidate();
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

    @Override // org.telegram.ui.ActionBar.a
    public final void setSearchFieldText(String str) {
        switch (this.I1) {
            case 1:
                am3 am3Var = (am3) this.J1;
                am3Var.Y.r.setText(str);
                n7 n7Var = am3Var.Y.r;
                n7Var.setSelection(n7Var.length());
                break;
            default:
                super.setSearchFieldText(str);
                break;
        }
    }

    @Override // android.view.View
    public final void setTag(Object obj) {
        switch (this.I1) {
            case 4:
                super.setTag(obj);
                os8 os8Var = (os8) this.J1;
                e30 e30Var = os8Var.D1;
                if (e30Var != null && e30Var.getTag() != null) {
                    am.o3(os8Var, vo2.h(jwb.w0(jwb.h5, os8Var.H0)) > 0.699999988079071d);
                    break;
                } else {
                    e eVar = os8Var.h1;
                    if (eVar != null) {
                        am.o3(os8Var, eVar.isLightStatusBar());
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
                if (f != getTranslationY() && (view = ((am3) this.J1).fragmentView) != null) {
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
    public /* synthetic */ e30(nu7 nu7Var, Context context, ewb ewbVar, byte b) {
        super(context, ewbVar);
        this.I1 = b;
        this.J1 = nu7Var;
    }
}
