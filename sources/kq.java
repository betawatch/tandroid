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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class kq extends ImageView {
    public final cy4 a;
    public final jq b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m1c.a(context);
        this.c = false;
        qzb.a(getContext(), this);
        cy4 cy4Var = new cy4(this);
        this.a = cy4Var;
        cy4Var.h(attributeSet, i);
        jq jqVar = new jq(this);
        this.b = jqVar;
        jqVar.u(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        cy4 cy4Var = this.a;
        if (cy4Var != null) {
            cy4Var.b();
        }
        jq jqVar = this.b;
        if (jqVar != null) {
            jqVar.d();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        cy4 cy4Var = this.a;
        if (cy4Var != null) {
            return cy4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        cy4 cy4Var = this.a;
        if (cy4Var != null) {
            return cy4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        o54 o54Var;
        jq jqVar = this.b;
        if (jqVar == null || (o54Var = (o54) jqVar.d) == null) {
            return null;
        }
        return (ColorStateList) o54Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        o54 o54Var;
        jq jqVar = this.b;
        if (jqVar == null || (o54Var = (o54) jqVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) o54Var.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.b.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        cy4 cy4Var = this.a;
        if (cy4Var != null) {
            cy4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        cy4 cy4Var = this.a;
        if (cy4Var != null) {
            cy4Var.j(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        jq jqVar = this.b;
        if (jqVar != null) {
            jqVar.d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        jq jqVar = this.b;
        if (jqVar != null && drawable != null && !this.c) {
            jqVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (jqVar != null) {
            jqVar.d();
            if (this.c) {
                return;
            }
            ImageView imageView = (ImageView) jqVar.c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(jqVar.b);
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
        jq jqVar = this.b;
        if (jqVar != null) {
            ImageView imageView = (ImageView) jqVar.c;
            if (i != 0) {
                Drawable a = i0e.a(imageView.getContext(), i);
                if (a != null) {
                    nt3.a(a);
                }
                imageView.setImageDrawable(a);
            } else {
                imageView.setImageDrawable(null);
            }
            jqVar.d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        jq jqVar = this.b;
        if (jqVar != null) {
            jqVar.d();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        cy4 cy4Var = this.a;
        if (cy4Var != null) {
            cy4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        cy4 cy4Var = this.a;
        if (cy4Var != null) {
            cy4Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        jq jqVar = this.b;
        if (jqVar != null) {
            o54 o54Var = (o54) jqVar.d;
            if (o54Var == null) {
                o54Var = new o54();
                jqVar.d = o54Var;
            }
            o54Var.c = colorStateList;
            o54Var.b = true;
            jqVar.d();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        jq jqVar = this.b;
        if (jqVar != null) {
            o54 o54Var = (o54) jqVar.d;
            if (o54Var == null) {
                o54Var = new o54();
                jqVar.d = o54Var;
            }
            o54Var.d = mode;
            o54Var.a = true;
            jqVar.d();
        }
    }
}
