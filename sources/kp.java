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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class kp extends ImageView {
    public final pw4 a;
    public final jp b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        byb.a(context);
        this.c = false;
        ewb.a(getContext(), this);
        pw4 pw4Var = new pw4(this);
        this.a = pw4Var;
        pw4Var.h(attributeSet, i);
        jp jpVar = new jp(this);
        this.b = jpVar;
        jpVar.t(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        pw4 pw4Var = this.a;
        if (pw4Var != null) {
            pw4Var.b();
        }
        jp jpVar = this.b;
        if (jpVar != null) {
            jpVar.d();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        pw4 pw4Var = this.a;
        if (pw4Var != null) {
            return pw4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        pw4 pw4Var = this.a;
        if (pw4Var != null) {
            return pw4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        l44 l44Var;
        jp jpVar = this.b;
        if (jpVar == null || (l44Var = (l44) jpVar.d) == null) {
            return null;
        }
        return (ColorStateList) l44Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        l44 l44Var;
        jp jpVar = this.b;
        if (jpVar == null || (l44Var = (l44) jpVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) l44Var.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.b.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        pw4 pw4Var = this.a;
        if (pw4Var != null) {
            pw4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        pw4 pw4Var = this.a;
        if (pw4Var != null) {
            pw4Var.j(i);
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
                Drawable a = vwd.a(imageView.getContext(), i);
                if (a != null) {
                    ks3.a(a);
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
        pw4 pw4Var = this.a;
        if (pw4Var != null) {
            pw4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        pw4 pw4Var = this.a;
        if (pw4Var != null) {
            pw4Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        jp jpVar = this.b;
        if (jpVar != null) {
            l44 l44Var = (l44) jpVar.d;
            if (l44Var == null) {
                l44Var = new l44();
                jpVar.d = l44Var;
            }
            l44Var.c = colorStateList;
            l44Var.b = true;
            jpVar.d();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        jp jpVar = this.b;
        if (jpVar != null) {
            l44 l44Var = (l44) jpVar.d;
            if (l44Var == null) {
                l44Var = new l44();
                jpVar.d = l44Var;
            }
            l44Var.d = mode;
            l44Var.a = true;
            jpVar.d();
        }
    }
}
