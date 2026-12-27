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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class kr extends ImageView {
    public final s35 a;
    public final jr b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        pvd.a(context);
        this.c = false;
        otd.a(getContext(), this);
        s35 s35Var = new s35(this);
        this.a = s35Var;
        s35Var.h(attributeSet, i);
        jr jrVar = new jr(this);
        this.b = jrVar;
        jrVar.u(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        s35 s35Var = this.a;
        if (s35Var != null) {
            s35Var.b();
        }
        jr jrVar = this.b;
        if (jrVar != null) {
            jrVar.d();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        s35 s35Var = this.a;
        if (s35Var != null) {
            return s35Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        s35 s35Var = this.a;
        if (s35Var != null) {
            return s35Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        w94 w94Var;
        jr jrVar = this.b;
        if (jrVar == null || (w94Var = (w94) jrVar.d) == null) {
            return null;
        }
        return (ColorStateList) w94Var.d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        w94 w94Var;
        jr jrVar = this.b;
        if (jrVar == null || (w94Var = (w94) jrVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) w94Var.e;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.b.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        s35 s35Var = this.a;
        if (s35Var != null) {
            s35Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        s35 s35Var = this.a;
        if (s35Var != null) {
            s35Var.j(i);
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
                Drawable a = gxf.a(imageView.getContext(), i);
                if (a != null) {
                    sx3.a(a);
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
        s35 s35Var = this.a;
        if (s35Var != null) {
            s35Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        s35 s35Var = this.a;
        if (s35Var != null) {
            s35Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        jr jrVar = this.b;
        if (jrVar != null) {
            w94 w94Var = (w94) jrVar.d;
            if (w94Var == null) {
                w94Var = new w94();
                jrVar.d = w94Var;
            }
            w94Var.d = colorStateList;
            w94Var.c = true;
            jrVar.d();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        jr jrVar = this.b;
        if (jrVar != null) {
            w94 w94Var = (w94) jrVar.d;
            if (w94Var == null) {
                w94Var = new w94();
                jrVar.d = w94Var;
            }
            w94Var.e = mode;
            w94Var.b = true;
            jrVar.d();
        }
    }
}
