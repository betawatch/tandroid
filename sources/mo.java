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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class mo extends CheckedTextView implements fyb {
    public final no a;
    public final ow4 b;
    public final oq c;
    public hp d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0083 A[Catch: all -> 0x00a9, TryCatch #1 {all -> 0x00a9, blocks: (B:3:0x004c, B:5:0x0053, B:8:0x0059, B:9:0x007c, B:11:0x0083, B:12:0x008a, B:14:0x0091, B:21:0x0065, B:23:0x006b, B:25:0x0071), top: B:2:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0091 A[Catch: all -> 0x00a9, TRY_LEAVE, TryCatch #1 {all -> 0x00a9, blocks: (B:3:0x004c, B:5:0x0053, B:8:0x0059, B:9:0x007c, B:11:0x0083, B:12:0x008a, B:14:0x0091, B:21:0x0065, B:23:0x006b, B:25:0x0071), top: B:2:0x004c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        int resourceId;
        int resourceId2;
        dyb.a(context);
        gwb.a(getContext(), this);
        oq oqVar = new oq(this);
        this.c = oqVar;
        oqVar.f(attributeSet, R.attr.checkedTextViewStyle);
        oqVar.b();
        ow4 ow4Var = new ow4(this);
        this.b = ow4Var;
        ow4Var.h(attributeSet, R.attr.checkedTextViewStyle);
        this.a = new no(this);
        Context context2 = getContext();
        int[] iArr = o69.l;
        is9 s = is9.s(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) s.c;
        pmc.k(this, getContext(), iArr, attributeSet, (TypedArray) s.c, R.attr.checkedTextViewStyle);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(wwd.a(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    setCheckMarkTintList(s.j(2));
                }
                if (typedArray.hasValue(3)) {
                    setCheckMarkTintMode(js3.b(typedArray.getInt(3, -1), null));
                }
                s.x();
                getEmojiTextViewHelper().a(attributeSet, R.attr.checkedTextViewStyle);
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(wwd.a(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
            s.x();
            getEmojiTextViewHelper().a(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            s.x();
            throw th;
        }
    }

    private hp getEmojiTextViewHelper() {
        hp hpVar = this.d;
        if (hpVar != null) {
            return hpVar;
        }
        hp hpVar2 = new hp(this);
        this.d = hpVar2;
        return hpVar2;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        oq oqVar = this.c;
        if (oqVar != null) {
            oqVar.b();
        }
        ow4 ow4Var = this.b;
        if (ow4Var != null) {
            ow4Var.b();
        }
        no noVar = this.a;
        if (noVar != null) {
            noVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return z5f.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        ow4 ow4Var = this.b;
        if (ow4Var != null) {
            return ow4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ow4 ow4Var = this.b;
        if (ow4Var != null) {
            return ow4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        no noVar = this.a;
        if (noVar != null) {
            return (ColorStateList) noVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        no noVar = this.a;
        if (noVar != null) {
            return (PorterDuff.Mode) noVar.b;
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
        vwd.a(editorInfo, onCreateInputConnection, this);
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
        ow4 ow4Var = this.b;
        if (ow4Var != null) {
            ow4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ow4 ow4Var = this.b;
        if (ow4Var != null) {
            ow4Var.j(i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        no noVar = this.a;
        if (noVar != null) {
            if (noVar.e) {
                noVar.e = false;
            } else {
                noVar.e = true;
                noVar.b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        oq oqVar = this.c;
        if (oqVar != null) {
            oqVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        oq oqVar = this.c;
        if (oqVar != null) {
            oqVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(z5f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ow4 ow4Var = this.b;
        if (ow4Var != null) {
            ow4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ow4 ow4Var = this.b;
        if (ow4Var != null) {
            ow4Var.q(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        no noVar = this.a;
        if (noVar != null) {
            noVar.a = colorStateList;
            noVar.c = true;
            noVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        no noVar = this.a;
        if (noVar != null) {
            noVar.b = mode;
            noVar.d = true;
            noVar.b();
        }
    }

    @Override // fyb
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        oq oqVar = this.c;
        oqVar.l(colorStateList);
        oqVar.b();
    }

    @Override // fyb
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        oq oqVar = this.c;
        oqVar.m(mode);
        oqVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        oq oqVar = this.c;
        if (oqVar != null) {
            oqVar.g(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(wwd.a(getContext(), i));
    }
}
