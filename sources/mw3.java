// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class mw3 extends FrameLayout implements oxb {
    public boolean E;
    public boolean a;
    public final jw3 b;
    public final rxb c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final fm w;
    public int x;
    public final io y;

    public mw3(Context context, jwa jwaVar, String str, boolean z, int i, rxb rxbVar) {
        super(context);
        this.f = -1;
        this.r = true;
        byte b = 0;
        io ioVar = new io(false, true, true);
        this.y = ioVar;
        ioVar.n(0.2f, 160L, f73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.b = 5;
        this.d = i;
        jw3 jw3Var = new jw3(this, context, jwaVar, rxbVar, z);
        this.b = jw3Var;
        vw3 editText = jw3Var.getEditText();
        editText.setDelegate(new r37(this, editText, (byte) 22));
        jw3Var.setWillNotDraw(false);
        this.w = new fm(jw3Var);
        ioVar.setCallback(jw3Var);
        editText.setTextSize(1, 17.0f);
        xyb.D(editText, vxb.B6, rxbVar);
        int i2 = vxb.A6;
        xyb.X(editText, i2, rxbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), bm.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((fi6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        xyb.l(editText, 30, i2, rxbVar);
        this.c = rxbVar;
        editText.setCursorSize(bm.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new kw3(this, i, editText, z));
        editText.setOnFocusChangeListener(new lw3(this, b));
        addView(jw3Var, x2f.e(-1, -1, 48));
        c();
    }

    public int a() {
        return qm.f();
    }

    public final void c() {
        int i;
        jw3 jw3Var = this.b;
        if (jw3Var == null || jw3Var.getEditText() == null) {
            return;
        }
        this.x = this.d - getText().length();
        this.y.t(((!TextUtils.isEmpty(getText()) || this.e) && (!this.h || this.n) && ((i = this.f) == -1 || this.x <= i)) ? String.valueOf(this.x) : "", true, true);
    }

    public CharSequence getText() {
        return this.b.getText();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawLine(fi6.a0 ? 0.0f : bm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fi6.a0 ? bm.M(22.0f) : 0), getMeasuredHeight() - 1, vxb.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setDivider(boolean z) {
        this.E = z;
        setWillNotDraw(!z);
    }

    public void setEmojiViewCacheType(int i) {
        this.b.setEmojiViewCacheType(i);
    }

    public void setShowLimitOnFocus(boolean z) {
        this.h = z;
    }

    public void setShowLimitWhenEmpty(boolean z) {
        this.e = z;
        if (z) {
            c();
        }
    }

    public void setShowLimitWhenNear(int i) {
        this.f = i;
        c();
    }

    public void setText(CharSequence charSequence) {
        this.a = true;
        jw3 jw3Var = this.b;
        jw3Var.setText(charSequence);
        jw3Var.setSelection(jw3Var.getText().length());
        this.a = false;
    }

    @Override // oxb
    public final void updateColors() {
        jw3 jw3Var = this.b;
        if (jw3Var != null) {
            try {
                if (jw3Var.getEditText() != null) {
                    jw3Var.getEditText().setCursorColor(vxb.u0(vxb.A6, this.c));
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
