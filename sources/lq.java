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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class lq extends ImageView {
    public final ry4 a;
    public final kq b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i3c.a(context);
        this.c = false;
        l1c.a(getContext(), this);
        ry4 ry4Var = new ry4(this);
        this.a = ry4Var;
        ry4Var.h(attributeSet, i);
        kq kqVar = new kq(this);
        this.b = kqVar;
        kqVar.t(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ry4 ry4Var = this.a;
        if (ry4Var != null) {
            ry4Var.b();
        }
        kq kqVar = this.b;
        if (kqVar != null) {
            kqVar.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        ry4 ry4Var = this.a;
        if (ry4Var != null) {
            return ry4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ry4 ry4Var = this.a;
        if (ry4Var != null) {
            return ry4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        d64 d64Var;
        kq kqVar = this.b;
        if (kqVar == null || (d64Var = (d64) kqVar.d) == null) {
            return null;
        }
        return (ColorStateList) d64Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        d64 d64Var;
        kq kqVar = this.b;
        if (kqVar == null || (d64Var = (d64) kqVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) d64Var.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.b.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ry4 ry4Var = this.a;
        if (ry4Var != null) {
            ry4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ry4 ry4Var = this.a;
        if (ry4Var != null) {
            ry4Var.j(i);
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
                Drawable a = g2e.a(imageView.getContext(), i);
                if (a != null) {
                    cu3.a(a);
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
        ry4 ry4Var = this.a;
        if (ry4Var != null) {
            ry4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ry4 ry4Var = this.a;
        if (ry4Var != null) {
            ry4Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        kq kqVar = this.b;
        if (kqVar != null) {
            d64 d64Var = (d64) kqVar.d;
            if (d64Var == null) {
                d64Var = new d64();
                kqVar.d = d64Var;
            }
            d64Var.c = colorStateList;
            d64Var.b = true;
            kqVar.c();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        kq kqVar = this.b;
        if (kqVar != null) {
            d64 d64Var = (d64) kqVar.d;
            if (d64Var == null) {
                d64Var = new d64();
                kqVar.d = d64Var;
            }
            d64Var.d = mode;
            d64Var.a = true;
            kqVar.c();
        }
    }
}
