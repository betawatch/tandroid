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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class hq extends EditText implements q08, m3c {
    public final ty4 a;
    public final pr b;
    public final hr c;
    public final dxb d;
    public final x37 e;
    public gq f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.editTextStyle);
        k3c.a(context);
        n1c.a(getContext(), this);
        ty4 ty4Var = new ty4(this);
        this.a = ty4Var;
        ty4Var.h(attributeSet, R.attr.editTextStyle);
        pr prVar = new pr(this);
        this.b = prVar;
        prVar.f(attributeSet, R.attr.editTextStyle);
        prVar.b();
        hr hrVar = new hr();
        hrVar.a = this;
        this.c = hrVar;
        this.d = new dxb();
        x37 x37Var = new x37(this, (byte) 4);
        this.e = x37Var;
        x37Var.D(attributeSet, R.attr.editTextStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = isFocusable();
        boolean isClickable = isClickable();
        boolean isLongClickable = isLongClickable();
        int inputType = getInputType();
        KeyListener C = x37Var.C(keyListener);
        if (C != keyListener) {
            super.setKeyListener(C);
            setRawInputType(inputType);
            setFocusable(isFocusable);
            setClickable(isClickable);
            setLongClickable(isLongClickable);
        }
    }

    private gq getSuperCaller() {
        gq gqVar = this.f;
        if (gqVar != null) {
            return gqVar;
        }
        gq gqVar2 = new gq(this);
        this.f = gqVar2;
        return gqVar2;
    }

    @Override // q08
    public final ry2 a(ry2 ry2Var) {
        this.d.getClass();
        return dxb.a(this, ry2Var);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ty4 ty4Var = this.a;
        if (ty4Var != null) {
            ty4Var.b();
        }
        pr prVar = this.b;
        if (prVar != null) {
            prVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return qbf.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        ty4 ty4Var = this.a;
        if (ty4Var != null) {
            return ty4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ty4 ty4Var = this.a;
        if (ty4Var != null) {
            return ty4Var.g();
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
        hr hrVar;
        if (Build.VERSION.SDK_INT >= 28 || (hrVar = this.c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = hrVar.b;
        return textClassifier == null ? gr.a(hrVar.a) : textClassifier;
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] g;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        pr.h(editorInfo, onCreateInputConnection, this);
        h2e.a(editorInfo, onCreateInputConnection, this);
        if (onCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (g = vrc.g(this)) != null) {
            vx3.b(editorInfo, g);
            onCreateInputConnection = d1f.a(onCreateInputConnection, editorInfo, new c65((Object) this, (byte) 12));
        }
        return this.e.I(onCreateInputConnection, editorInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i < 31 && i >= 24 && dragEvent.getLocalState() == null && vrc.g(this) != null) {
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
                z = qq.a(dragEvent, this, activity);
            }
        }
        if (z) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        ny2 ny2Var;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31 || vrc.g(this) == null || !(i == 16908322 || i == 16908337)) {
            return super.onTextContextMenuItem(i);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i2 >= 31) {
                ny2Var = new my2(primaryClip, 1);
            } else {
                oy2 oy2Var = new oy2();
                oy2Var.b = primaryClip;
                oy2Var.c = (byte) 1;
                ny2Var = oy2Var;
            }
            ny2Var.d(i == 16908322 ? 0 : 1);
            vrc.j(this, ny2Var.build());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ty4 ty4Var = this.a;
        if (ty4Var != null) {
            ty4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ty4 ty4Var = this.a;
        if (ty4Var != null) {
            ty4Var.j(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        pr prVar = this.b;
        if (prVar != null) {
            prVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        pr prVar = this.b;
        if (prVar != null) {
            prVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(qbf.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.e.Q(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.e.C(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ty4 ty4Var = this.a;
        if (ty4Var != null) {
            ty4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ty4 ty4Var = this.a;
        if (ty4Var != null) {
            ty4Var.q(mode);
        }
    }

    @Override // m3c
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        pr prVar = this.b;
        prVar.l(colorStateList);
        prVar.b();
    }

    @Override // m3c
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        pr prVar = this.b;
        prVar.m(mode);
        prVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        pr prVar = this.b;
        if (prVar != null) {
            prVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        hr hrVar;
        if (Build.VERSION.SDK_INT >= 28 || (hrVar = this.c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            hrVar.b = textClassifier;
        }
    }
}
