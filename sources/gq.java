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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gq extends EditText implements yz7, o1c {
    public final cy4 a;
    public final or b;
    public final gr c;
    public final jvb d;
    public final i37 e;
    public fq f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.editTextStyle);
        m1c.a(context);
        qzb.a(getContext(), this);
        cy4 cy4Var = new cy4(this);
        this.a = cy4Var;
        cy4Var.h(attributeSet, R.attr.editTextStyle);
        or orVar = new or(this);
        this.b = orVar;
        orVar.f(attributeSet, R.attr.editTextStyle);
        orVar.b();
        gr grVar = new gr();
        grVar.a = this;
        this.c = grVar;
        this.d = new jvb();
        i37 i37Var = new i37(this, (byte) 4);
        this.e = i37Var;
        i37Var.I(attributeSet, R.attr.editTextStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = isFocusable();
        boolean isClickable = isClickable();
        boolean isLongClickable = isLongClickable();
        int inputType = getInputType();
        KeyListener G = i37Var.G(keyListener);
        if (G != keyListener) {
            super.setKeyListener(G);
            setRawInputType(inputType);
            setFocusable(isFocusable);
            setClickable(isClickable);
            setLongClickable(isLongClickable);
        }
    }

    private fq getSuperCaller() {
        fq fqVar = this.f;
        if (fqVar != null) {
            return fqVar;
        }
        fq fqVar2 = new fq(this);
        this.f = fqVar2;
        return fqVar2;
    }

    @Override // yz7
    public final iy2 a(iy2 iy2Var) {
        this.d.getClass();
        return jvb.a(this, iy2Var);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        cy4 cy4Var = this.a;
        if (cy4Var != null) {
            cy4Var.b();
        }
        or orVar = this.b;
        if (orVar != null) {
            orVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return r9f.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        cy4 cy4Var = this.a;
        if (cy4Var != null) {
            return cy4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        cy4 cy4Var = this.a;
        if (cy4Var != null) {
            return cy4Var.g();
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
        gr grVar;
        if (Build.VERSION.SDK_INT >= 28 || (grVar = this.c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = grVar.b;
        return textClassifier == null ? fr.a(grVar.a) : textClassifier;
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] g;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        or.h(editorInfo, onCreateInputConnection, this);
        h0e.a(editorInfo, onCreateInputConnection, this);
        if (onCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (g = aqc.g(this)) != null) {
            gx3.b(editorInfo, g);
            onCreateInputConnection = eze.a(onCreateInputConnection, editorInfo, new c35((Object) this, (byte) 13));
        }
        return this.e.J(onCreateInputConnection, editorInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i < 31 && i >= 24 && dragEvent.getLocalState() == null && aqc.g(this) != null) {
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
                z = pq.a(dragEvent, this, activity);
            }
        }
        if (z) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        ey2 ey2Var;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31 || aqc.g(this) == null || !(i == 16908322 || i == 16908337)) {
            return super.onTextContextMenuItem(i);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i2 >= 31) {
                ey2Var = new dy2(primaryClip, 1);
            } else {
                fy2 fy2Var = new fy2();
                fy2Var.b = primaryClip;
                fy2Var.c = (byte) 1;
                ey2Var = fy2Var;
            }
            ey2Var.d(i == 16908322 ? 0 : 1);
            aqc.j(this, ey2Var.build());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        cy4 cy4Var = this.a;
        if (cy4Var != null) {
            cy4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        cy4 cy4Var = this.a;
        if (cy4Var != null) {
            cy4Var.j(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        or orVar = this.b;
        if (orVar != null) {
            orVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        or orVar = this.b;
        if (orVar != null) {
            orVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(r9f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.e.Q(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.e.G(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        cy4 cy4Var = this.a;
        if (cy4Var != null) {
            cy4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        cy4 cy4Var = this.a;
        if (cy4Var != null) {
            cy4Var.q(mode);
        }
    }

    @Override // o1c
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        or orVar = this.b;
        orVar.l(colorStateList);
        orVar.b();
    }

    @Override // o1c
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        or orVar = this.b;
        orVar.m(mode);
        orVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        or orVar = this.b;
        if (orVar != null) {
            orVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        gr grVar;
        if (Build.VERSION.SDK_INT >= 28 || (grVar = this.c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            grVar.b = textClassifier;
        }
    }
}
