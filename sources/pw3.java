// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class pw3 extends FrameLayout implements zxb {
    public boolean E;
    public boolean a;
    public final mw3 b;
    public final cyb c;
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

    public pw3(Context context, pwa pwaVar, String str, boolean z, int i, cyb cybVar) {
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
        mw3 mw3Var = new mw3(this, context, pwaVar, cybVar, z);
        this.b = mw3Var;
        yw3 editText = mw3Var.getEditText();
        editText.setDelegate(new x37(this, editText, (byte) 22));
        mw3Var.setWillNotDraw(false);
        this.w = new fm(mw3Var);
        ioVar.setCallback(mw3Var);
        editText.setTextSize(1, 17.0f);
        izb.D(editText, gyb.B6, cybVar);
        int i2 = gyb.A6;
        izb.X(editText, i2, cybVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), bm.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((ki6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        izb.l(editText, 30, i2, cybVar);
        this.c = cybVar;
        editText.setCursorSize(bm.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new nw3(this, i, editText, z));
        editText.setOnFocusChangeListener(new ow3(this, b));
        addView(mw3Var, l3f.e(-1, -1, 48));
        c();
    }

    public int a() {
        return qm.f();
    }

    public final void c() {
        int i;
        mw3 mw3Var = this.b;
        if (mw3Var == null || mw3Var.getEditText() == null) {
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
            canvas.drawLine(ki6.a0 ? 0.0f : bm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? bm.M(22.0f) : 0), getMeasuredHeight() - 1, gyb.h0);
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
        mw3 mw3Var = this.b;
        mw3Var.setText(charSequence);
        mw3Var.setSelection(mw3Var.getText().length());
        this.a = false;
    }

    @Override // zxb
    public final void updateColors() {
        mw3 mw3Var = this.b;
        if (mw3Var != null) {
            try {
                if (mw3Var.getEditText() != null) {
                    mw3Var.getEditText().setCursorColor(gyb.u0(gyb.A6, this.c));
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
