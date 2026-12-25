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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class p40 extends a {
    public final /* synthetic */ byte L1;
    public final /* synthetic */ Object M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p40(byte b, Context context, Object obj) {
        super(context, null);
        this.L1 = b;
        this.M1 = obj;
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void D() {
        switch (this.L1) {
            case 1:
                super.D();
                ((eq3) this.M1).h.a(false, true);
                break;
            default:
                super.D();
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final boolean G() {
        switch (this.L1) {
            case 1:
                wo3 wo3Var = ((eq3) this.M1).K3;
                return wo3Var != null && wo3Var.c();
            default:
                return super.G();
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void H(boolean z) {
        switch (this.L1) {
            case 1:
                wo3 wo3Var = ((eq3) this.M1).K3;
                if (wo3Var != null && wo3Var.c() && getBackButton() != null) {
                    getBackButton().animate().alpha(z ? 1.0f : 0.0f).start();
                }
                super.H(z);
                break;
            default:
                super.H(z);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void J(String str) {
        switch (this.L1) {
            case 1:
                ((eq3) this.M1).c0.b(true);
                setSearchFieldText("");
                break;
            default:
                super.J(str);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void M(int i, boolean z) {
        ImageView imageView;
        switch (this.L1) {
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.M1;
                super.M(i, z);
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
                super.M(i, z);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final boolean V(View view) {
        switch (this.L1) {
            case 1:
                return super.V(view) || view == ((eq3) this.M1).q0;
            default:
                return super.V(view);
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void W(View[] viewArr, boolean[] zArr) {
        switch (this.L1) {
            case 1:
                super.W(viewArr, zArr);
                ((eq3) this.M1).h.a(true, true);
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
                eq3 eq3Var = (eq3) this.M1;
                rp3 rp3Var = eq3Var.b0;
                if (rp3Var == null || rp3Var.getAlpha() <= 0.0f || !eq3Var.b.f) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.ActionBar.a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.L1) {
            case 5:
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
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.M1;
                ff6 ff6Var = profileActivity.b0;
                Rect rect = profileActivity.P2;
                ff6Var.getHitRect(rect);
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
                ((a50) obj).b.invalidate();
                break;
            case 1:
            case 5:
            default:
                super.setAlpha(f);
                break;
            case 2:
                super.setAlpha(f);
                ((PhotoViewer) obj).i0.invalidate();
                break;
            case 3:
                super.setAlpha(f);
                ((xy8) obj).b.invalidate();
                break;
            case 4:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((a19) obj).b.invalidate();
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
        switch (this.L1) {
            case 1:
                eq3 eq3Var = (eq3) this.M1;
                eq3Var.b0.r.setText(str);
                n7 n7Var = eq3Var.b0.r;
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
            case 4:
                super.setTag(obj);
                a19 a19Var = (a19) this.M1;
                p40 p40Var = a19Var.G1;
                if (p40Var != null && p40Var.getTag() != null) {
                    cn.p3(a19Var, mr2.h(d7c.u0(d7c.b5, a19Var.K0)) > 0.699999988079071d);
                    break;
                } else {
                    e eVar = a19Var.k1;
                    if (eVar != null) {
                        cn.p3(a19Var, eVar.isLightStatusBar());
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
                if (f != getTranslationY() && (view = ((eq3) this.M1).fragmentView) != null) {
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
                eq3 eq3Var = (eq3) this.M1;
                eq3Var.b0.r.getText().clear();
                if (z && eq3Var.b0.r.isFocused()) {
                    cn.x1(eq3Var.b0.r);
                }
                eq3Var.b0.r.clearFocus();
                eq3Var.c0.b(false);
                break;
            default:
                super.t(z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p40(r28 r28Var, Context context, z6c z6cVar, byte b) {
        super(context, z6cVar);
        this.L1 = b;
        this.M1 = r28Var;
    }
}
