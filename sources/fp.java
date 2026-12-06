// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fp extends CheckedTextView implements t0c {
    public final gp a;
    public final yx4 b;
    public final hr c;
    public aq d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0083 A[Catch: all -> 0x00a9, TryCatch #1 {all -> 0x00a9, blocks: (B:3:0x004c, B:5:0x0053, B:8:0x0059, B:9:0x007c, B:11:0x0083, B:12:0x008a, B:14:0x0091, B:21:0x0065, B:23:0x006b, B:25:0x0071), top: B:2:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0091 A[Catch: all -> 0x00a9, TRY_LEAVE, TryCatch #1 {all -> 0x00a9, blocks: (B:3:0x004c, B:5:0x0053, B:8:0x0059, B:9:0x007c, B:11:0x0083, B:12:0x008a, B:14:0x0091, B:21:0x0065, B:23:0x006b, B:25:0x0071), top: B:2:0x004c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        int resourceId;
        int resourceId2;
        r0c.a(context);
        wyb.a(getContext(), this);
        hr hrVar = new hr(this);
        this.c = hrVar;
        hrVar.f(attributeSet, R.attr.checkedTextViewStyle);
        hrVar.b();
        yx4 yx4Var = new yx4(this);
        this.b = yx4Var;
        yx4Var.h(attributeSet, R.attr.checkedTextViewStyle);
        this.a = new gp(this);
        Context context2 = getContext();
        int[] iArr = y89.l;
        ou9 v = ou9.v(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) v.c;
        gpc.k(this, getContext(), iArr, attributeSet, (TypedArray) v.c, R.attr.checkedTextViewStyle);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(pzd.a(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    setCheckMarkTintList(v.n(2));
                }
                if (typedArray.hasValue(3)) {
                    setCheckMarkTintMode(jt3.b(typedArray.getInt(3, -1), null));
                }
                v.y();
                getEmojiTextViewHelper().a(attributeSet, R.attr.checkedTextViewStyle);
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(pzd.a(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
            v.y();
            getEmojiTextViewHelper().a(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            v.y();
            throw th;
        }
    }

    private aq getEmojiTextViewHelper() {
        aq aqVar = this.d;
        if (aqVar != null) {
            return aqVar;
        }
        aq aqVar2 = new aq(this);
        this.d = aqVar2;
        return aqVar2;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        hr hrVar = this.c;
        if (hrVar != null) {
            hrVar.b();
        }
        yx4 yx4Var = this.b;
        if (yx4Var != null) {
            yx4Var.b();
        }
        gp gpVar = this.a;
        if (gpVar != null) {
            gpVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return w8f.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        yx4 yx4Var = this.b;
        if (yx4Var != null) {
            return yx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        yx4 yx4Var = this.b;
        if (yx4Var != null) {
            return yx4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        gp gpVar = this.a;
        if (gpVar != null) {
            return (ColorStateList) gpVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        gp gpVar = this.a;
        if (gpVar != null) {
            return (PorterDuff.Mode) gpVar.b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.c.e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        ozd.a(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        yx4 yx4Var = this.b;
        if (yx4Var != null) {
            yx4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        yx4 yx4Var = this.b;
        if (yx4Var != null) {
            yx4Var.j(i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        gp gpVar = this.a;
        if (gpVar != null) {
            if (gpVar.e) {
                gpVar.e = false;
            } else {
                gpVar.e = true;
                gpVar.b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        hr hrVar = this.c;
        if (hrVar != null) {
            hrVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        hr hrVar = this.c;
        if (hrVar != null) {
            hrVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(w8f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        yx4 yx4Var = this.b;
        if (yx4Var != null) {
            yx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        yx4 yx4Var = this.b;
        if (yx4Var != null) {
            yx4Var.q(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        gp gpVar = this.a;
        if (gpVar != null) {
            gpVar.a = colorStateList;
            gpVar.c = true;
            gpVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        gp gpVar = this.a;
        if (gpVar != null) {
            gpVar.b = mode;
            gpVar.d = true;
            gpVar.b();
        }
    }

    @Override // t0c
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        hr hrVar = this.c;
        hrVar.l(colorStateList);
        hrVar.b();
    }

    @Override // t0c
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        hr hrVar = this.c;
        hrVar.m(mode);
        hrVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        hr hrVar = this.c;
        if (hrVar != null) {
            hrVar.g(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(pzd.a(getContext(), i));
    }
}
