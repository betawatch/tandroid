// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class ow3 extends FrameLayout implements vxb {
    public boolean E;
    public boolean a;
    public final lw3 b;
    public final yxb c;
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

    public ow3(Context context, mwa mwaVar, String str, boolean z, int i, yxb yxbVar) {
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
        lw3 lw3Var = new lw3(this, context, mwaVar, yxbVar, z);
        this.b = lw3Var;
        xw3 editText = lw3Var.getEditText();
        editText.setDelegate(new u37(this, editText, (byte) 22));
        lw3Var.setWillNotDraw(false);
        this.w = new fm(lw3Var);
        ioVar.setCallback(lw3Var);
        editText.setTextSize(1, 17.0f);
        ezb.D(editText, cyb.B6, yxbVar);
        int i2 = cyb.A6;
        ezb.X(editText, i2, yxbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), bm.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((hi6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        ezb.l(editText, 30, i2, yxbVar);
        this.c = yxbVar;
        editText.setCursorSize(bm.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new mw3(this, i, editText, z));
        editText.setOnFocusChangeListener(new nw3(this, b));
        addView(lw3Var, h3f.e(-1, -1, 48));
        c();
    }

    public int a() {
        return qm.f();
    }

    public final void c() {
        int i;
        lw3 lw3Var = this.b;
        if (lw3Var == null || lw3Var.getEditText() == null) {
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
            canvas.drawLine(hi6.a0 ? 0.0f : bm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (hi6.a0 ? bm.M(22.0f) : 0), getMeasuredHeight() - 1, cyb.h0);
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
        lw3 lw3Var = this.b;
        lw3Var.setText(charSequence);
        lw3Var.setSelection(lw3Var.getText().length());
        this.a = false;
    }

    @Override // vxb
    public final void updateColors() {
        lw3 lw3Var = this.b;
        if (lw3Var != null) {
            try {
                if (lw3Var.getEditText() != null) {
                    lw3Var.getEditText().setCursorColor(cyb.u0(cyb.A6, this.c));
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
