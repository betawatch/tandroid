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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bq extends CheckedTextView implements h0f {
    public final cq a;
    public final jv4 b;
    public final ds c;
    public wq d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0083 A[Catch: all -> 0x00a9, TryCatch #1 {all -> 0x00a9, blocks: (B:3:0x004c, B:5:0x0053, B:8:0x0059, B:9:0x007c, B:11:0x0083, B:12:0x008a, B:14:0x0091, B:21:0x0065, B:23:0x006b, B:25:0x0071), top: B:2:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0091 A[Catch: all -> 0x00a9, TRY_LEAVE, TryCatch #1 {all -> 0x00a9, blocks: (B:3:0x004c, B:5:0x0053, B:8:0x0059, B:9:0x007c, B:11:0x0083, B:12:0x008a, B:14:0x0091, B:21:0x0065, B:23:0x006b, B:25:0x0071), top: B:2:0x004c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        int resourceId;
        int resourceId2;
        f0f.a(context);
        bye.a(getContext(), this);
        ds dsVar = new ds(this);
        this.c = dsVar;
        dsVar.f(attributeSet, R.attr.checkedTextViewStyle);
        dsVar.b();
        jv4 jv4Var = new jv4(this);
        this.b = jv4Var;
        jv4Var.h(attributeSet, R.attr.checkedTextViewStyle);
        this.a = new cq(this);
        Context context2 = getContext();
        int[] iArr = i39.l;
        lu6 J0 = lu6.J0(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) J0.c;
        eqf.k(this, getContext(), iArr, attributeSet, (TypedArray) J0.c, R.attr.checkedTextViewStyle);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(a1h.a(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    setCheckMarkTintList(J0.C0(2));
                }
                if (typedArray.hasValue(3)) {
                    setCheckMarkTintMode(tr3.b(typedArray.getInt(3, -1), null));
                }
                J0.O0();
                getEmojiTextViewHelper().a(attributeSet, R.attr.checkedTextViewStyle);
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(a1h.a(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
            J0.O0();
            getEmojiTextViewHelper().a(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            J0.O0();
            throw th;
        }
    }

    private wq getEmojiTextViewHelper() {
        wq wqVar = this.d;
        if (wqVar != null) {
            return wqVar;
        }
        wq wqVar2 = new wq(this);
        this.d = wqVar2;
        return wqVar2;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ds dsVar = this.c;
        if (dsVar != null) {
            dsVar.b();
        }
        jv4 jv4Var = this.b;
        if (jv4Var != null) {
            jv4Var.b();
        }
        cq cqVar = this.a;
        if (cqVar != null) {
            cqVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return zdi.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        jv4 jv4Var = this.b;
        if (jv4Var != null) {
            return jv4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        jv4 jv4Var = this.b;
        if (jv4Var != null) {
            return jv4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        cq cqVar = this.a;
        if (cqVar != null) {
            return (ColorStateList) cqVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        cq cqVar = this.a;
        if (cqVar != null) {
            return (PorterDuff.Mode) cqVar.b;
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
        d0h.a(editorInfo, onCreateInputConnection, this);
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
        jv4 jv4Var = this.b;
        if (jv4Var != null) {
            jv4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        jv4 jv4Var = this.b;
        if (jv4Var != null) {
            jv4Var.j(i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        cq cqVar = this.a;
        if (cqVar != null) {
            if (cqVar.e) {
                cqVar.e = false;
            } else {
                cqVar.e = true;
                cqVar.b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        ds dsVar = this.c;
        if (dsVar != null) {
            dsVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        ds dsVar = this.c;
        if (dsVar != null) {
            dsVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(zdi.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        jv4 jv4Var = this.b;
        if (jv4Var != null) {
            jv4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        jv4 jv4Var = this.b;
        if (jv4Var != null) {
            jv4Var.q(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        cq cqVar = this.a;
        if (cqVar != null) {
            cqVar.a = colorStateList;
            cqVar.c = true;
            cqVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        cq cqVar = this.a;
        if (cqVar != null) {
            cqVar.b = mode;
            cqVar.d = true;
            cqVar.b();
        }
    }

    @Override // h0f
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        ds dsVar = this.c;
        dsVar.l(colorStateList);
        dsVar.b();
    }

    @Override // h0f
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        ds dsVar = this.c;
        dsVar.m(mode);
        dsVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ds dsVar = this.c;
        if (dsVar != null) {
            dsVar.g(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(a1h.a(getContext(), i));
    }
}
