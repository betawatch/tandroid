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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class oq extends CheckedTextView implements pcc {
    public final pq a;
    public final w35 b;
    public final qs c;
    public jr d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0083 A[Catch: all -> 0x00a9, TryCatch #1 {all -> 0x00a9, blocks: (B:3:0x004c, B:5:0x0053, B:8:0x0059, B:9:0x007c, B:11:0x0083, B:12:0x008a, B:14:0x0091, B:21:0x0065, B:23:0x006b, B:25:0x0071), top: B:2:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0091 A[Catch: all -> 0x00a9, TRY_LEAVE, TryCatch #1 {all -> 0x00a9, blocks: (B:3:0x004c, B:5:0x0053, B:8:0x0059, B:9:0x007c, B:11:0x0083, B:12:0x008a, B:14:0x0091, B:21:0x0065, B:23:0x006b, B:25:0x0071), top: B:2:0x004c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public oq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        int resourceId;
        int resourceId2;
        ncc.a(context);
        lac.a(getContext(), this);
        qs qsVar = new qs(this);
        this.c = qsVar;
        qsVar.f(attributeSet, R.attr.checkedTextViewStyle);
        qsVar.b();
        w35 w35Var = new w35(this);
        this.b = w35Var;
        w35Var.h(attributeSet, R.attr.checkedTextViewStyle);
        this.a = new pq(this);
        Context context2 = getContext();
        int[] iArr = qi9.l;
        xg8 R = xg8.R(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) R.c;
        b3d.k(this, getContext(), iArr, attributeSet, (TypedArray) R.c, R.attr.checkedTextViewStyle);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(fee.a(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    setCheckMarkTintList(R.D(2));
                }
                if (typedArray.hasValue(3)) {
                    setCheckMarkTintMode(xx3.b(typedArray.getInt(3, -1), null));
                }
                R.X();
                getEmojiTextViewHelper().a(attributeSet, R.attr.checkedTextViewStyle);
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(fee.a(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
            R.X();
            getEmojiTextViewHelper().a(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            R.X();
            throw th;
        }
    }

    private jr getEmojiTextViewHelper() {
        jr jrVar = this.d;
        if (jrVar != null) {
            return jrVar;
        }
        jr jrVar2 = new jr(this);
        this.d = jrVar2;
        return jrVar2;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        qs qsVar = this.c;
        if (qsVar != null) {
            qsVar.b();
        }
        w35 w35Var = this.b;
        if (w35Var != null) {
            w35Var.b();
        }
        pq pqVar = this.a;
        if (pqVar != null) {
            pqVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return kof.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        w35 w35Var = this.b;
        if (w35Var != null) {
            return w35Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        w35 w35Var = this.b;
        if (w35Var != null) {
            return w35Var.g();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        pq pqVar = this.a;
        if (pqVar != null) {
            return (ColorStateList) pqVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        pq pqVar = this.a;
        if (pqVar != null) {
            return (PorterDuff.Mode) pqVar.b;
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
        bee.a(editorInfo, onCreateInputConnection, this);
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
        w35 w35Var = this.b;
        if (w35Var != null) {
            w35Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        w35 w35Var = this.b;
        if (w35Var != null) {
            w35Var.j(i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        pq pqVar = this.a;
        if (pqVar != null) {
            if (pqVar.e) {
                pqVar.e = false;
            } else {
                pqVar.e = true;
                pqVar.b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        qs qsVar = this.c;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        qs qsVar = this.c;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(kof.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        w35 w35Var = this.b;
        if (w35Var != null) {
            w35Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        w35 w35Var = this.b;
        if (w35Var != null) {
            w35Var.q(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        pq pqVar = this.a;
        if (pqVar != null) {
            pqVar.a = colorStateList;
            pqVar.c = true;
            pqVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        pq pqVar = this.a;
        if (pqVar != null) {
            pqVar.b = mode;
            pqVar.d = true;
            pqVar.b();
        }
    }

    @Override // pcc
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        qs qsVar = this.c;
        qsVar.l(colorStateList);
        qsVar.b();
    }

    @Override // pcc
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        qs qsVar = this.c;
        qsVar.m(mode);
        qsVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        qs qsVar = this.c;
        if (qsVar != null) {
            qsVar.g(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(fee.a(getContext(), i));
    }
}
