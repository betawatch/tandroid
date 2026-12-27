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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gr extends EditText implements o78, rvd {
    public final s35 a;
    public final os b;
    public final gs c;
    public final bpd d;
    public final rl2 e;
    public fr f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.editTextStyle);
        pvd.a(context);
        otd.a(getContext(), this);
        s35 s35Var = new s35(this);
        this.a = s35Var;
        s35Var.h(attributeSet, R.attr.editTextStyle);
        os osVar = new os(this);
        this.b = osVar;
        osVar.f(attributeSet, R.attr.editTextStyle);
        osVar.b();
        gs gsVar = new gs();
        gsVar.a = this;
        this.c = gsVar;
        this.d = new bpd();
        rl2 rl2Var = new rl2(this);
        this.e = rl2Var;
        rl2Var.W(attributeSet, R.attr.editTextStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = isFocusable();
        boolean isClickable = isClickable();
        boolean isLongClickable = isLongClickable();
        int inputType = getInputType();
        KeyListener U = rl2Var.U(keyListener);
        if (U != keyListener) {
            super.setKeyListener(U);
            setRawInputType(inputType);
            setFocusable(isFocusable);
            setClickable(isClickable);
            setLongClickable(isLongClickable);
        }
    }

    private fr getSuperCaller() {
        fr frVar = this.f;
        if (frVar != null) {
            return frVar;
        }
        fr frVar2 = new fr(this);
        this.f = frVar2;
        return frVar2;
    }

    @Override // o78
    public final q03 a(q03 q03Var) {
        this.d.getClass();
        return bpd.a(this, q03Var);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        s35 s35Var = this.a;
        if (s35Var != null) {
            s35Var.b();
        }
        os osVar = this.b;
        if (osVar != null) {
            osVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return u7h.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        s35 s35Var = this.a;
        if (s35Var != null) {
            return s35Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        s35 s35Var = this.a;
        if (s35Var != null) {
            return s35Var.g();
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
        gs gsVar;
        if (Build.VERSION.SDK_INT >= 28 || (gsVar = this.c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = gsVar.b;
        return textClassifier == null ? fs.a(gsVar.a) : textClassifier;
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] g;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        os.h(editorInfo, onCreateInputConnection, this);
        fxf.a(editorInfo, onCreateInputConnection, this);
        if (onCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (g = dme.g(this)) != null) {
            p14.b(editorInfo, g);
            onCreateInputConnection = awg.a(onCreateInputConnection, editorInfo, new s55((Object) this, (byte) 17));
        }
        return this.e.X(onCreateInputConnection, editorInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i < 31 && i >= 24 && dragEvent.getLocalState() == null && dme.g(this) != null) {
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
                z = pr.a(dragEvent, this, activity);
            }
        }
        if (z) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        m03 m03Var;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31 || dme.g(this) == null || !(i == 16908322 || i == 16908337)) {
            return super.onTextContextMenuItem(i);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i2 >= 31) {
                m03Var = new l03(primaryClip, 1);
            } else {
                n03 n03Var = new n03();
                n03Var.b = primaryClip;
                n03Var.c = (byte) 1;
                m03Var = n03Var;
            }
            m03Var.d(i == 16908322 ? 0 : 1);
            dme.j(this, m03Var.build());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        s35 s35Var = this.a;
        if (s35Var != null) {
            s35Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        s35 s35Var = this.a;
        if (s35Var != null) {
            s35Var.j(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        os osVar = this.b;
        if (osVar != null) {
            osVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        os osVar = this.b;
        if (osVar != null) {
            osVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(u7h.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.e.b0(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.e.U(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        s35 s35Var = this.a;
        if (s35Var != null) {
            s35Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        s35 s35Var = this.a;
        if (s35Var != null) {
            s35Var.q(mode);
        }
    }

    @Override // rvd
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        os osVar = this.b;
        osVar.l(colorStateList);
        osVar.b();
    }

    @Override // rvd
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        os osVar = this.b;
        osVar.m(mode);
        osVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        os osVar = this.b;
        if (osVar != null) {
            osVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        gs gsVar;
        if (Build.VERSION.SDK_INT >= 28 || (gsVar = this.c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            gsVar.b = textClassifier;
        }
    }
}
