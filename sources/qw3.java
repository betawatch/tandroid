// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class qw3 extends FrameLayout implements h0c {
    public boolean E;
    public boolean a;
    public final nw3 b;
    public final k0c c;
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

    /* JADX WARN: Multi-variable type inference failed */
    public qw3(Context context, oya oyaVar, String str, boolean z, int i, k0c k0cVar) {
        super(context);
        this.f = -1;
        this.r = true;
        Object[] objArr = 0;
        io ioVar = new io(false, true, true);
        this.y = ioVar;
        ioVar.n(0.2f, 160L, a73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.b = 5;
        this.d = i;
        nw3 nw3Var = new nw3(this, context, oyaVar, k0cVar, z);
        this.b = nw3Var;
        zw3 editText = nw3Var.getEditText();
        editText.setDelegate(new vj2(this, editText, false, (byte) 24));
        nw3Var.setWillNotDraw(false);
        this.w = new fm(nw3Var);
        ioVar.setCallback(nw3Var);
        editText.setTextSize(1, 17.0f);
        r1c.D(editText, p0c.B6, k0cVar);
        int i2 = p0c.A6;
        r1c.X(editText, i2, k0cVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), bm.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((wi6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        r1c.l(editText, 30, i2, k0cVar);
        this.c = k0cVar;
        editText.setCursorSize(bm.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new ow3(this, i, editText, z));
        editText.setOnFocusChangeListener(new pw3(this, objArr == true ? 1 : 0));
        addView(nw3Var, n6f.e(-1, -1, 48));
        c();
    }

    public int a() {
        return qm.f();
    }

    public final void c() {
        int i;
        nw3 nw3Var = this.b;
        if (nw3Var == null || nw3Var.getEditText() == null) {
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
            canvas.drawLine(wi6.a0 ? 0.0f : bm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (wi6.a0 ? bm.M(22.0f) : 0), getMeasuredHeight() - 1, p0c.h0);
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
        nw3 nw3Var = this.b;
        nw3Var.setText(charSequence);
        nw3Var.setSelection(nw3Var.getText().length());
        this.a = false;
    }

    @Override // h0c
    public final void updateColors() {
        nw3 nw3Var = this.b;
        if (nw3Var != null) {
            try {
                if (nw3Var.getEditText() != null) {
                    nw3Var.getEditText().setCursorColor(p0c.u0(p0c.A6, this.c));
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
