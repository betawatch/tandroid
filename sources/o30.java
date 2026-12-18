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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class o30 extends a {
    public final /* synthetic */ byte L1;
    public final /* synthetic */ Object M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o30(byte b, Context context, Object obj) {
        super(context, null);
        this.L1 = b;
        this.M1 = obj;
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void A() {
        switch (this.L1) {
            case 1:
                super.A();
                ((bp3) this.M1).h.a(false, true);
                break;
            default:
                super.A();
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final boolean D() {
        switch (this.L1) {
            case 1:
                tn3 tn3Var = ((bp3) this.M1).K3;
                return tn3Var != null && tn3Var.c();
            default:
                return super.D();
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void E(boolean z) {
        switch (this.L1) {
            case 1:
                tn3 tn3Var = ((bp3) this.M1).K3;
                if (tn3Var != null && tn3Var.c() && getBackButton() != null) {
                    getBackButton().animate().alpha(z ? 1.0f : 0.0f).start();
                }
                super.E(z);
                break;
            default:
                super.E(z);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void G(String str) {
        switch (this.L1) {
            case 1:
                ((bp3) this.M1).c0.b(true);
                setSearchFieldText("");
                break;
            default:
                super.G(str);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void J(int i, boolean z) {
        ImageView imageView;
        switch (this.L1) {
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.M1;
                super.J(i, z);
                if (!z) {
                    profileActivity.Z5 = i;
                    profileActivity.o4();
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
                super.J(i, z);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final boolean T(View view) {
        switch (this.L1) {
            case 1:
                return super.T(view) || view == ((bp3) this.M1).q0;
            default:
                return super.T(view);
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void U(View[] viewArr, boolean[] zArr) {
        switch (this.L1) {
            case 1:
                super.U(viewArr, zArr);
                ((bp3) this.M1).h.a(true, true);
                break;
            default:
                super.U(viewArr, zArr);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.L1) {
            case 1:
                bp3 bp3Var = (bp3) this.M1;
                oo3 oo3Var = bp3Var.b0;
                if (oo3Var == null || oo3Var.getAlpha() <= 0.0f || !bp3Var.b.f) {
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
                RectF rectF = ProfileActivity.v7;
                profileActivity.A4(false);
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
                la6 la6Var = profileActivity.b0;
                Rect rect = profileActivity.P2;
                la6Var.getHitRect(rect);
                if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void r(boolean z) {
        switch (this.L1) {
            case 1:
                bp3 bp3Var = (bp3) this.M1;
                bp3Var.b0.r.getText().clear();
                if (z && bp3Var.b0.r.isFocused()) {
                    cm.w1(bp3Var.b0.r);
                }
                bp3Var.b0.r.clearFocus();
                bp3Var.c0.b(false);
                break;
            default:
                super.r(z);
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        byte b = this.L1;
        Object obj = this.M1;
        switch (b) {
            case 0:
                super.setAlpha(f);
                ((z30) obj).b.invalidate();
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
                ((jy8) obj).b.invalidate();
                break;
            case 4:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((m09) obj).b.invalidate();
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
                bp3 bp3Var = (bp3) this.M1;
                bp3Var.b0.r.setText(str);
                n7 n7Var = bp3Var.b0.r;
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
                m09 m09Var = (m09) this.M1;
                o30 o30Var = m09Var.G1;
                if (o30Var != null && o30Var.getTag() != null) {
                    cm.o3(m09Var, lq2.h(j6c.u0(j6c.b5, m09Var.K0)) > 0.699999988079071d);
                    break;
                } else {
                    e eVar = m09Var.k1;
                    if (eVar != null) {
                        cm.o3(m09Var, eVar.isLightStatusBar());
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
                if (f != getTranslationY() && (view = ((bp3) this.M1).fragmentView) != null) {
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
    public /* synthetic */ o30(r18 r18Var, Context context, f6c f6cVar, byte b) {
        super(context, f6cVar);
        this.L1 = b;
        this.M1 = r18Var;
    }
}
