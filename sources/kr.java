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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class kr extends ImageView {
    public final t35 a;
    public final jr b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cxd.a(context);
        this.c = false;
        yud.a(getContext(), this);
        t35 t35Var = new t35(this);
        this.a = t35Var;
        t35Var.h(attributeSet, i);
        jr jrVar = new jr(this);
        this.b = jrVar;
        jrVar.u(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        t35 t35Var = this.a;
        if (t35Var != null) {
            t35Var.b();
        }
        jr jrVar = this.b;
        if (jrVar != null) {
            jrVar.d();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        t35 t35Var = this.a;
        if (t35Var != null) {
            return t35Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        t35 t35Var = this.a;
        if (t35Var != null) {
            return t35Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        x94 x94Var;
        jr jrVar = this.b;
        if (jrVar == null || (x94Var = (x94) jrVar.d) == null) {
            return null;
        }
        return (ColorStateList) x94Var.d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        x94 x94Var;
        jr jrVar = this.b;
        if (jrVar == null || (x94Var = (x94) jrVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) x94Var.e;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.b.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        t35 t35Var = this.a;
        if (t35Var != null) {
            t35Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        t35 t35Var = this.a;
        if (t35Var != null) {
            t35Var.j(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        jr jrVar = this.b;
        if (jrVar != null) {
            jrVar.d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        jr jrVar = this.b;
        if (jrVar != null && drawable != null && !this.c) {
            jrVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (jrVar != null) {
            jrVar.d();
            if (this.c) {
                return;
            }
            ImageView imageView = (ImageView) jrVar.c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(jrVar.b);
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
        jr jrVar = this.b;
        if (jrVar != null) {
            ImageView imageView = (ImageView) jrVar.c;
            if (i != 0) {
                Drawable a = uyf.a(imageView.getContext(), i);
                if (a != null) {
                    tx3.a(a);
                }
                imageView.setImageDrawable(a);
            } else {
                imageView.setImageDrawable(null);
            }
            jrVar.d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        jr jrVar = this.b;
        if (jrVar != null) {
            jrVar.d();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        t35 t35Var = this.a;
        if (t35Var != null) {
            t35Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        t35 t35Var = this.a;
        if (t35Var != null) {
            t35Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        jr jrVar = this.b;
        if (jrVar != null) {
            x94 x94Var = (x94) jrVar.d;
            if (x94Var == null) {
                x94Var = new x94();
                jrVar.d = x94Var;
            }
            x94Var.d = colorStateList;
            x94Var.c = true;
            jrVar.d();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        jr jrVar = this.b;
        if (jrVar != null) {
            x94 x94Var = (x94) jrVar.d;
            if (x94Var == null) {
                x94Var = new x94();
                jrVar.d = x94Var;
            }
            x94Var.e = mode;
            x94Var.b = true;
            jrVar.d();
        }
    }
}
