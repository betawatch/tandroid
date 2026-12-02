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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class kp extends ImageView {
    public final ow4 a;
    public final jp b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        dyb.a(context);
        this.c = false;
        gwb.a(getContext(), this);
        ow4 ow4Var = new ow4(this);
        this.a = ow4Var;
        ow4Var.h(attributeSet, i);
        jp jpVar = new jp(this);
        this.b = jpVar;
        jpVar.t(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ow4 ow4Var = this.a;
        if (ow4Var != null) {
            ow4Var.b();
        }
        jp jpVar = this.b;
        if (jpVar != null) {
            jpVar.d();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        ow4 ow4Var = this.a;
        if (ow4Var != null) {
            return ow4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ow4 ow4Var = this.a;
        if (ow4Var != null) {
            return ow4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        k44 k44Var;
        jp jpVar = this.b;
        if (jpVar == null || (k44Var = (k44) jpVar.d) == null) {
            return null;
        }
        return (ColorStateList) k44Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        k44 k44Var;
        jp jpVar = this.b;
        if (jpVar == null || (k44Var = (k44) jpVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) k44Var.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.b.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ow4 ow4Var = this.a;
        if (ow4Var != null) {
            ow4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ow4 ow4Var = this.a;
        if (ow4Var != null) {
            ow4Var.j(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        jp jpVar = this.b;
        if (jpVar != null) {
            jpVar.d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        jp jpVar = this.b;
        if (jpVar != null && drawable != null && !this.c) {
            jpVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (jpVar != null) {
            jpVar.d();
            if (this.c) {
                return;
            }
            ImageView imageView = (ImageView) jpVar.c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(jpVar.b);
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
        jp jpVar = this.b;
        if (jpVar != null) {
            ImageView imageView = (ImageView) jpVar.c;
            if (i != 0) {
                Drawable a = wwd.a(imageView.getContext(), i);
                if (a != null) {
                    js3.a(a);
                }
                imageView.setImageDrawable(a);
            } else {
                imageView.setImageDrawable(null);
            }
            jpVar.d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        jp jpVar = this.b;
        if (jpVar != null) {
            jpVar.d();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ow4 ow4Var = this.a;
        if (ow4Var != null) {
            ow4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ow4 ow4Var = this.a;
        if (ow4Var != null) {
            ow4Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        jp jpVar = this.b;
        if (jpVar != null) {
            k44 k44Var = (k44) jpVar.d;
            if (k44Var == null) {
                k44Var = new k44();
                jpVar.d = k44Var;
            }
            k44Var.c = colorStateList;
            k44Var.b = true;
            jpVar.d();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        jp jpVar = this.b;
        if (jpVar != null) {
            k44 k44Var = (k44) jpVar.d;
            if (k44Var == null) {
                k44Var = new k44();
                jpVar.d = k44Var;
            }
            k44Var.d = mode;
            k44Var.a = true;
            jpVar.d();
        }
    }
}
