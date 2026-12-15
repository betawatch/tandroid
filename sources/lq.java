// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class lq extends ImageView {
    public final oy4 a;
    public final kq b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        y2c.a(context);
        this.c = false;
        c1c.a(getContext(), this);
        oy4 oy4Var = new oy4(this);
        this.a = oy4Var;
        oy4Var.h(attributeSet, i);
        kq kqVar = new kq(this);
        this.b = kqVar;
        kqVar.t(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        oy4 oy4Var = this.a;
        if (oy4Var != null) {
            oy4Var.b();
        }
        kq kqVar = this.b;
        if (kqVar != null) {
            kqVar.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        oy4 oy4Var = this.a;
        if (oy4Var != null) {
            return oy4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        oy4 oy4Var = this.a;
        if (oy4Var != null) {
            return oy4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        a64 a64Var;
        kq kqVar = this.b;
        if (kqVar == null || (a64Var = (a64) kqVar.d) == null) {
            return null;
        }
        return (ColorStateList) a64Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        a64 a64Var;
        kq kqVar = this.b;
        if (kqVar == null || (a64Var = (a64) kqVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) a64Var.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.b.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        oy4 oy4Var = this.a;
        if (oy4Var != null) {
            oy4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        oy4 oy4Var = this.a;
        if (oy4Var != null) {
            oy4Var.j(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        kq kqVar = this.b;
        if (kqVar != null) {
            kqVar.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        kq kqVar = this.b;
        if (kqVar != null && drawable != null && !this.c) {
            kqVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (kqVar != null) {
            kqVar.c();
            if (this.c) {
                return;
            }
            ImageView imageView = (ImageView) kqVar.c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(kqVar.b);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        kq kqVar = this.b;
        if (kqVar != null) {
            ImageView imageView = (ImageView) kqVar.c;
            if (i != 0) {
                Drawable a = u1e.a(imageView.getContext(), i);
                if (a != null) {
                    zt3.a(a);
                }
                imageView.setImageDrawable(a);
            } else {
                imageView.setImageDrawable(null);
            }
            kqVar.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        kq kqVar = this.b;
        if (kqVar != null) {
            kqVar.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        oy4 oy4Var = this.a;
        if (oy4Var != null) {
            oy4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        oy4 oy4Var = this.a;
        if (oy4Var != null) {
            oy4Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        kq kqVar = this.b;
        if (kqVar != null) {
            a64 a64Var = (a64) kqVar.d;
            if (a64Var == null) {
                a64Var = new a64();
                kqVar.d = a64Var;
            }
            a64Var.c = colorStateList;
            a64Var.b = true;
            kqVar.c();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        kq kqVar = this.b;
        if (kqVar != null) {
            a64 a64Var = (a64) kqVar.d;
            if (a64Var == null) {
                a64Var = new a64();
                kqVar.d = a64Var;
            }
            a64Var.d = mode;
            a64Var.a = true;
            kqVar.c();
        }
    }
}
