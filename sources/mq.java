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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mq extends CheckedTextView implements rvd {
    public final nq a;
    public final s35 b;
    public final os c;
    public hr d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0083 A[Catch: all -> 0x00a9, TryCatch #1 {all -> 0x00a9, blocks: (B:3:0x004c, B:5:0x0053, B:8:0x0059, B:9:0x007c, B:11:0x0083, B:12:0x008a, B:14:0x0091, B:21:0x0065, B:23:0x006b, B:25:0x0071), top: B:2:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0091 A[Catch: all -> 0x00a9, TRY_LEAVE, TryCatch #1 {all -> 0x00a9, blocks: (B:3:0x004c, B:5:0x0053, B:8:0x0059, B:9:0x007c, B:11:0x0083, B:12:0x008a, B:14:0x0091, B:21:0x0065, B:23:0x006b, B:25:0x0071), top: B:2:0x004c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        int resourceId;
        int resourceId2;
        pvd.a(context);
        otd.a(getContext(), this);
        os osVar = new os(this);
        this.c = osVar;
        osVar.f(attributeSet, R.attr.checkedTextViewStyle);
        osVar.b();
        s35 s35Var = new s35(this);
        this.b = s35Var;
        s35Var.h(attributeSet, R.attr.checkedTextViewStyle);
        this.a = new nq(this);
        Context context2 = getContext();
        int[] iArr = li9.l;
        sg8 T = sg8.T(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) T.c;
        dme.k(this, getContext(), iArr, attributeSet, (TypedArray) T.c, R.attr.checkedTextViewStyle);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(gxf.a(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    setCheckMarkTintList(T.H(2));
                }
                if (typedArray.hasValue(3)) {
                    setCheckMarkTintMode(sx3.b(typedArray.getInt(3, -1), null));
                }
                T.X();
                getEmojiTextViewHelper().a(attributeSet, R.attr.checkedTextViewStyle);
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(gxf.a(getContext(), resourceId));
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

    private hr getEmojiTextViewHelper() {
        hr hrVar = this.d;
        if (hrVar != null) {
            return hrVar;
        }
        hr hrVar2 = new hr(this);
        this.d = hrVar2;
        return hrVar2;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        os osVar = this.c;
        if (osVar != null) {
            osVar.b();
        }
        s35 s35Var = this.b;
        if (s35Var != null) {
            s35Var.b();
        }
        nq nqVar = this.a;
        if (nqVar != null) {
            nqVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return u7h.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        s35 s35Var = this.b;
        if (s35Var != null) {
            return s35Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        s35 s35Var = this.b;
        if (s35Var != null) {
            return s35Var.g();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        nq nqVar = this.a;
        if (nqVar != null) {
            return (ColorStateList) nqVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        nq nqVar = this.a;
        if (nqVar != null) {
            return (PorterDuff.Mode) nqVar.b;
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
        fxf.a(editorInfo, onCreateInputConnection, this);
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
        s35 s35Var = this.b;
        if (s35Var != null) {
            s35Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        s35 s35Var = this.b;
        if (s35Var != null) {
            s35Var.j(i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        nq nqVar = this.a;
        if (nqVar != null) {
            if (nqVar.e) {
                nqVar.e = false;
            } else {
                nqVar.e = true;
                nqVar.b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        os osVar = this.c;
        if (osVar != null) {
            osVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        os osVar = this.c;
        if (osVar != null) {
            osVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(u7h.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        s35 s35Var = this.b;
        if (s35Var != null) {
            s35Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        s35 s35Var = this.b;
        if (s35Var != null) {
            s35Var.q(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        nq nqVar = this.a;
        if (nqVar != null) {
            nqVar.a = colorStateList;
            nqVar.c = true;
            nqVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        nq nqVar = this.a;
        if (nqVar != null) {
            nqVar.b = mode;
            nqVar.d = true;
            nqVar.b();
        }
    }

    @Override // rvd
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        os osVar = this.c;
        osVar.l(colorStateList);
        osVar.b();
    }

    @Override // rvd
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        os osVar = this.c;
        osVar.m(mode);
        osVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        os osVar = this.c;
        if (osVar != null) {
            osVar.g(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(gxf.a(getContext(), i));
    }
}
