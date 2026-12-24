// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class k04 extends FrameLayout implements e8c {
    public boolean H;
    public boolean a;
    public final h04 b;
    public final h8c c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final gn w;
    public int x;
    public final jp y;

    public k04(Context context, i6b i6bVar, String str, boolean z, int i, h8c h8cVar) {
        super(context);
        this.f = -1;
        this.r = true;
        byte b = 0;
        jp jpVar = new jp(false, true, true);
        this.y = jpVar;
        jpVar.n(0.2f, 160L, m93.h);
        jpVar.w(cn.M(15.33f));
        jpVar.b = 5;
        this.d = i;
        h04 h04Var = new h04(this, context, i6bVar, h8cVar, z);
        this.b = h04Var;
        t04 editText = h04Var.getEditText();
        editText.setDelegate(new bm2(this, editText, (byte) 24));
        h04Var.setWillNotDraw(false);
        this.w = new gn(h04Var);
        jpVar.setCallback(h04Var);
        editText.setTextSize(1, 17.0f);
        n9c.D(editText, l8c.B6, h8cVar);
        int i2 = l8c.A6;
        n9c.X(editText, i2, h8cVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), cn.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((xo6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        n9c.l(editText, 30, i2, h8cVar);
        this.c = h8cVar;
        editText.setCursorSize(cn.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new i04(this, i, editText, z));
        editText.setOnFocusChangeListener(new j04(this, b));
        addView(h04Var, mgf.e(-1, -1, 48));
        c();
    }

    public int a() {
        return rn.f();
    }

    public final void c() {
        int i;
        h04 h04Var = this.b;
        if (h04Var == null || h04Var.getEditText() == null) {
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
        if (this.H) {
            canvas.drawLine(xo6.a0 ? 0.0f : cn.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xo6.a0 ? cn.M(22.0f) : 0), getMeasuredHeight() - 1, l8c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setDivider(boolean z) {
        this.H = z;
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
        h04 h04Var = this.b;
        h04Var.setText(charSequence);
        h04Var.setSelection(h04Var.getText().length());
        this.a = false;
    }

    @Override // e8c
    public final void updateColors() {
        h04 h04Var = this.b;
        if (h04Var != null) {
            try {
                if (h04Var.getEditText() != null) {
                    h04Var.getEditText().setCursorColor(l8c.u0(l8c.A6, this.c));
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
