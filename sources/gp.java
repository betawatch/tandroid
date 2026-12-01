// default package

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class gp extends EditText implements mw7, dyb {
    public final pw4 a;
    public final oq b;
    public final gq c;
    public final yrb d;
    public final u07 e;
    public fp f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.editTextStyle);
        byb.a(context);
        ewb.a(getContext(), this);
        pw4 pw4Var = new pw4(this);
        this.a = pw4Var;
        pw4Var.h(attributeSet, R.attr.editTextStyle);
        oq oqVar = new oq(this);
        this.b = oqVar;
        oqVar.f(attributeSet, R.attr.editTextStyle);
        oqVar.b();
        gq gqVar = new gq();
        gqVar.a = this;
        this.c = gqVar;
        this.d = new yrb();
        u07 u07Var = new u07(this, (byte) 4);
        this.e = u07Var;
        u07Var.K(attributeSet, R.attr.editTextStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = isFocusable();
        boolean isClickable = isClickable();
        boolean isLongClickable = isLongClickable();
        int inputType = getInputType();
        KeyListener J = u07Var.J(keyListener);
        if (J != keyListener) {
            super.setKeyListener(J);
            setRawInputType(inputType);
            setFocusable(isFocusable);
            setClickable(isClickable);
            setLongClickable(isLongClickable);
        }
    }

    private fp getSuperCaller() {
        fp fpVar = this.f;
        if (fpVar != null) {
            return fpVar;
        }
        fp fpVar2 = new fp(this);
        this.f = fpVar2;
        return fpVar2;
    }

    @Override // mw7
    public final fx2 a(fx2 fx2Var) {
        this.d.getClass();
        return yrb.a(this, fx2Var);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        pw4 pw4Var = this.a;
        if (pw4Var != null) {
            pw4Var.b();
        }
        oq oqVar = this.b;
        if (oqVar != null) {
            oqVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return y5f.d(super.getCustomSelectionActionModeCallback());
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

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.b.e();
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : getEditableText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        gq gqVar;
        if (Build.VERSION.SDK_INT >= 28 || (gqVar = this.c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = gqVar.b;
        return textClassifier == null ? fq.a(gqVar.a) : textClassifier;
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] g;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        oq.h(editorInfo, onCreateInputConnection, this);
        uwd.a(editorInfo, onCreateInputConnection, this);
        if (onCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (g = lmc.g(this)) != null) {
            dw3.b(editorInfo, g);
            onCreateInputConnection = qve.a(onCreateInputConnection, editorInfo, new u25((Object) this, (byte) 12));
        }
        return this.e.L(onCreateInputConnection, editorInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i < 31 && i >= 24 && dragEvent.getLocalState() == null && lmc.g(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                z = pp.a(dragEvent, this, activity);
            }
        }
        if (z) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        bx2 bx2Var;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31 || lmc.g(this) == null || !(i == 16908322 || i == 16908337)) {
            return super.onTextContextMenuItem(i);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i2 >= 31) {
                bx2Var = new ax2(primaryClip, 1);
            } else {
                cx2 cx2Var = new cx2();
                cx2Var.b = primaryClip;
                cx2Var.c = (byte) 1;
                bx2Var = cx2Var;
            }
            bx2Var.d(i == 16908322 ? 0 : 1);
            lmc.j(this, bx2Var.build());
        }
        return true;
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

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        oq oqVar = this.b;
        if (oqVar != null) {
            oqVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        oq oqVar = this.b;
        if (oqVar != null) {
            oqVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(y5f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.e.S(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.e.J(keyListener));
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

    @Override // dyb
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        oq oqVar = this.b;
        oqVar.l(colorStateList);
        oqVar.b();
    }

    @Override // dyb
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        oq oqVar = this.b;
        oqVar.m(mode);
        oqVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        oq oqVar = this.b;
        if (oqVar != null) {
            oqVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        gq gqVar;
        if (Build.VERSION.SDK_INT >= 28 || (gqVar = this.c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            gqVar.b = textClassifier;
        }
    }
}
