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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class op extends CheckedTextView implements ubc {
    public final pp a;
    public final u25 b;
    public final qr c;
    public jq d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0083 A[Catch: all -> 0x00a9, TryCatch #1 {all -> 0x00a9, blocks: (B:3:0x004c, B:5:0x0053, B:8:0x0059, B:9:0x007c, B:11:0x0083, B:12:0x008a, B:14:0x0091, B:21:0x0065, B:23:0x006b, B:25:0x0071), top: B:2:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0091 A[Catch: all -> 0x00a9, TRY_LEAVE, TryCatch #1 {all -> 0x00a9, blocks: (B:3:0x004c, B:5:0x0053, B:8:0x0059, B:9:0x007c, B:11:0x0083, B:12:0x008a, B:14:0x0091, B:21:0x0065, B:23:0x006b, B:25:0x0071), top: B:2:0x004c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public op(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        int resourceId;
        int resourceId2;
        sbc.a(context);
        s9c.a(getContext(), this);
        qr qrVar = new qr(this);
        this.c = qrVar;
        qrVar.f(attributeSet, R.attr.checkedTextViewStyle);
        qrVar.b();
        u25 u25Var = new u25(this);
        this.b = u25Var;
        u25Var.h(attributeSet, R.attr.checkedTextViewStyle);
        this.a = new pp(this);
        Context context2 = getContext();
        int[] iArr = wh9.l;
        e29 T = e29.T(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) T.c;
        c2d.k(this, getContext(), iArr, attributeSet, (TypedArray) T.c, R.attr.checkedTextViewStyle);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(tce.a(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    setCheckMarkTintList(T.D(2));
                }
                if (typedArray.hasValue(3)) {
                    setCheckMarkTintMode(sw3.b(typedArray.getInt(3, -1), null));
                }
                T.X();
                getEmojiTextViewHelper().a(attributeSet, R.attr.checkedTextViewStyle);
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(tce.a(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
            T.X();
            getEmojiTextViewHelper().a(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            T.X();
            throw th;
        }
    }

    private jq getEmojiTextViewHelper() {
        jq jqVar = this.d;
        if (jqVar != null) {
            return jqVar;
        }
        jq jqVar2 = new jq(this);
        this.d = jqVar2;
        return jqVar2;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        qr qrVar = this.c;
        if (qrVar != null) {
            qrVar.b();
        }
        u25 u25Var = this.b;
        if (u25Var != null) {
            u25Var.b();
        }
        pp ppVar = this.a;
        if (ppVar != null) {
            ppVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return dnf.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        u25 u25Var = this.b;
        if (u25Var != null) {
            return u25Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        u25 u25Var = this.b;
        if (u25Var != null) {
            return u25Var.g();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        pp ppVar = this.a;
        if (ppVar != null) {
            return (ColorStateList) ppVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        pp ppVar = this.a;
        if (ppVar != null) {
            return (PorterDuff.Mode) ppVar.b;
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
        sce.a(editorInfo, onCreateInputConnection, this);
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
        u25 u25Var = this.b;
        if (u25Var != null) {
            u25Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        u25 u25Var = this.b;
        if (u25Var != null) {
            u25Var.j(i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        pp ppVar = this.a;
        if (ppVar != null) {
            if (ppVar.e) {
                ppVar.e = false;
            } else {
                ppVar.e = true;
                ppVar.b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        qr qrVar = this.c;
        if (qrVar != null) {
            qrVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        qr qrVar = this.c;
        if (qrVar != null) {
            qrVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(dnf.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        u25 u25Var = this.b;
        if (u25Var != null) {
            u25Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        u25 u25Var = this.b;
        if (u25Var != null) {
            u25Var.q(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        pp ppVar = this.a;
        if (ppVar != null) {
            ppVar.a = colorStateList;
            ppVar.c = true;
            ppVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        pp ppVar = this.a;
        if (ppVar != null) {
            ppVar.b = mode;
            ppVar.d = true;
            ppVar.b();
        }
    }

    @Override // ubc
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        qr qrVar = this.c;
        qrVar.l(colorStateList);
        qrVar.b();
    }

    @Override // ubc
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        qr qrVar = this.c;
        qrVar.m(mode);
        qrVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        qr qrVar = this.c;
        if (qrVar != null) {
            qrVar.g(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(tce.a(getContext(), i));
    }
}
