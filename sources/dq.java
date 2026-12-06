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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class dq extends ImageView {
    public final yx4 a;
    public final cq b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        r0c.a(context);
        this.c = false;
        wyb.a(getContext(), this);
        yx4 yx4Var = new yx4(this);
        this.a = yx4Var;
        yx4Var.h(attributeSet, i);
        cq cqVar = new cq(this);
        this.b = cqVar;
        cqVar.u(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.b();
        }
        cq cqVar = this.b;
        if (cqVar != null) {
            cqVar.d();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            return yx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            return yx4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        k54 k54Var;
        cq cqVar = this.b;
        if (cqVar == null || (k54Var = (k54) cqVar.d) == null) {
            return null;
        }
        return (ColorStateList) k54Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        k54 k54Var;
        cq cqVar = this.b;
        if (cqVar == null || (k54Var = (k54) cqVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) k54Var.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.b.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.j(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        cq cqVar = this.b;
        if (cqVar != null) {
            cqVar.d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        cq cqVar = this.b;
        if (cqVar != null && drawable != null && !this.c) {
            cqVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (cqVar != null) {
            cqVar.d();
            if (this.c) {
                return;
            }
            ImageView imageView = (ImageView) cqVar.c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(cqVar.b);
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
        cq cqVar = this.b;
        if (cqVar != null) {
            ImageView imageView = (ImageView) cqVar.c;
            if (i != 0) {
                Drawable a = pzd.a(imageView.getContext(), i);
                if (a != null) {
                    jt3.a(a);
                }
                imageView.setImageDrawable(a);
            } else {
                imageView.setImageDrawable(null);
            }
            cqVar.d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        cq cqVar = this.b;
        if (cqVar != null) {
            cqVar.d();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        cq cqVar = this.b;
        if (cqVar != null) {
            k54 k54Var = (k54) cqVar.d;
            if (k54Var == null) {
                k54Var = new k54();
                cqVar.d = k54Var;
            }
            k54Var.c = colorStateList;
            k54Var.b = true;
            cqVar.d();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        cq cqVar = this.b;
        if (cqVar != null) {
            k54 k54Var = (k54) cqVar.d;
            if (k54Var == null) {
                k54Var = new k54();
                cqVar.d = k54Var;
            }
            k54Var.d = mode;
            k54Var.a = true;
            cqVar.d();
        }
    }
}
