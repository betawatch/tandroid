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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class iq extends EditText implements b78, ubc {
    public final u25 a;
    public final qr b;
    public final ir c;
    public final e5c d;
    public final o97 e;
    public hq f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.editTextStyle);
        sbc.a(context);
        s9c.a(getContext(), this);
        u25 u25Var = new u25(this);
        this.a = u25Var;
        u25Var.h(attributeSet, R.attr.editTextStyle);
        qr qrVar = new qr(this);
        this.b = qrVar;
        qrVar.f(attributeSet, R.attr.editTextStyle);
        qrVar.b();
        ir irVar = new ir();
        irVar.a = this;
        this.c = irVar;
        this.d = new e5c();
        o97 o97Var = new o97(this);
        this.e = o97Var;
        o97Var.H(attributeSet, R.attr.editTextStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = isFocusable();
        boolean isClickable = isClickable();
        boolean isLongClickable = isLongClickable();
        int inputType = getInputType();
        KeyListener G = o97Var.G(keyListener);
        if (G != keyListener) {
            super.setKeyListener(G);
            setRawInputType(inputType);
            setFocusable(isFocusable);
            setClickable(isClickable);
            setLongClickable(isLongClickable);
        }
    }

    private hq getSuperCaller() {
        hq hqVar = this.f;
        if (hqVar != null) {
            return hqVar;
        }
        hq hqVar2 = new hq(this);
        this.f = hqVar2;
        return hqVar2;
    }

    @Override // b78
    public final xz2 a(xz2 xz2Var) {
        this.d.getClass();
        return e5c.a(this, xz2Var);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        u25 u25Var = this.a;
        if (u25Var != null) {
            u25Var.b();
        }
        qr qrVar = this.b;
        if (qrVar != null) {
            qrVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return dnf.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        u25 u25Var = this.a;
        if (u25Var != null) {
            return u25Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        u25 u25Var = this.a;
        if (u25Var != null) {
            return u25Var.g();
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
        ir irVar;
        if (Build.VERSION.SDK_INT >= 28 || (irVar = this.c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = irVar.b;
        return textClassifier == null ? hr.a(irVar.a) : textClassifier;
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] g;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        qr.h(editorInfo, onCreateInputConnection, this);
        sce.a(editorInfo, onCreateInputConnection, this);
        if (onCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (g = c2d.g(this)) != null) {
            o04.b(editorInfo, g);
            onCreateInputConnection = rbf.a(onCreateInputConnection, editorInfo, new qa5((Object) this, (byte) 13));
        }
        return this.e.I(onCreateInputConnection, editorInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i < 31 && i >= 24 && dragEvent.getLocalState() == null && c2d.g(this) != null) {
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
                z = rq.a(dragEvent, this, activity);
            }
        }
        if (z) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        tz2 tz2Var;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31 || c2d.g(this) == null || !(i == 16908322 || i == 16908337)) {
            return super.onTextContextMenuItem(i);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i2 >= 31) {
                tz2Var = new sz2(primaryClip, 1);
            } else {
                uz2 uz2Var = new uz2();
                uz2Var.b = primaryClip;
                uz2Var.c = (byte) 1;
                tz2Var = uz2Var;
            }
            tz2Var.d(i == 16908322 ? 0 : 1);
            c2d.j(this, tz2Var.build());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        u25 u25Var = this.a;
        if (u25Var != null) {
            u25Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        u25 u25Var = this.a;
        if (u25Var != null) {
            u25Var.j(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        qr qrVar = this.b;
        if (qrVar != null) {
            qrVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        qr qrVar = this.b;
        if (qrVar != null) {
            qrVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(dnf.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.e.T(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.e.G(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        u25 u25Var = this.a;
        if (u25Var != null) {
            u25Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        u25 u25Var = this.a;
        if (u25Var != null) {
            u25Var.q(mode);
        }
    }

    @Override // ubc
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        qr qrVar = this.b;
        qrVar.l(colorStateList);
        qrVar.b();
    }

    @Override // ubc
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        qr qrVar = this.b;
        qrVar.m(mode);
        qrVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        qr qrVar = this.b;
        if (qrVar != null) {
            qrVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        ir irVar;
        if (Build.VERSION.SDK_INT >= 28 || (irVar = this.c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            irVar.b = textClassifier;
        }
    }
}
