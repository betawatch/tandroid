// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ex3 extends FrameLayout implements rle {
    public boolean H;
    public boolean a;
    public final bx3 b;
    public final ule c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final rm w;
    public int x;
    public final uo y;

    /* JADX WARN: Multi-variable type inference failed */
    public ex3(Context context, uwa uwaVar, String str, boolean z, int i, ule uleVar) {
        super(context);
        this.f = -1;
        this.r = true;
        Object[] objArr = 0;
        uo uoVar = new uo(false, true, true);
        this.y = uoVar;
        uoVar.n(0.2f, 160L, i63.h);
        uoVar.w(nm.M(15.33f));
        uoVar.b = 5;
        this.d = i;
        bx3 bx3Var = new bx3(this, context, uwaVar, uleVar, z);
        this.b = bx3Var;
        ox3 editText = bx3Var.getEditText();
        editText.setDelegate(new c57(this, editText, false, (byte) 26));
        bx3Var.setWillNotDraw(false);
        this.w = new rm(bx3Var);
        uoVar.setCallback(bx3Var);
        editText.setTextSize(1, 17.0f);
        ane.D(editText, yle.B6, uleVar);
        int i2 = yle.A6;
        ane.X(editText, i2, uleVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), nm.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((fj6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        ane.l(editText, 30, i2, uleVar);
        this.c = uleVar;
        editText.setCursorSize(nm.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new cx3(this, i, editText, z));
        editText.setOnFocusChangeListener(new dx3(this, objArr == true ? 1 : 0));
        addView(bx3Var, euh.e(-1, -1, 48));
        c();
    }

    public int a() {
        return cn.f();
    }

    public final void c() {
        int i;
        bx3 bx3Var = this.b;
        if (bx3Var == null || bx3Var.getEditText() == null) {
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
            canvas.drawLine(fj6.a0 ? 0.0f : nm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(22.0f) : 0), getMeasuredHeight() - 1, yle.h0);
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
        bx3 bx3Var = this.b;
        bx3Var.setText(charSequence);
        bx3Var.setSelection(bx3Var.getText().length());
        this.a = false;
    }

    @Override // rle
    public final void updateColors() {
        bx3 bx3Var = this.b;
        if (bx3Var != null) {
            try {
                if (bx3Var.getEditText() != null) {
                    bx3Var.getEditText().setCursorColor(yle.u0(yle.A6, this.c));
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
