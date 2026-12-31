// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class nv3 extends FrameLayout implements tue {
    public boolean H;
    public boolean a;
    public final lv3 b;
    public final wue c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final tm w;
    public int x;
    public final wo y;

    public nv3(Context context, cqa cqaVar, String str, boolean z, int i, wue wueVar) {
        super(context);
        this.f = -1;
        this.r = true;
        byte b = 0;
        wo woVar = new wo(false, true, true);
        this.y = woVar;
        woVar.n(0.2f, 160L, t43.h);
        woVar.w(pm.M(15.33f));
        woVar.b = 5;
        this.d = i;
        lv3 lv3Var = new lv3(this, context, cqaVar, wueVar, z);
        this.b = lv3Var;
        xv3 editText = lv3Var.getEditText();
        editText.setDelegate(new oj3(this, editText, (byte) 1));
        lv3Var.setWillNotDraw(false);
        this.w = new tm(lv3Var);
        woVar.setCallback(lv3Var);
        editText.setTextSize(1, 17.0f);
        bwe.D(editText, ave.B6, wueVar);
        int i2 = ave.A6;
        bwe.X(editText, i2, wueVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), pm.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((rf6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        bwe.l(editText, 30, i2, wueVar);
        this.c = wueVar;
        editText.setCursorSize(pm.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new av0(this, i, editText, z));
        editText.setOnFocusChangeListener(new mv3(this, b));
        addView(lv3Var, g2i.e(-1, -1, 48));
        c();
    }

    public int a() {
        return en.f();
    }

    public final void c() {
        int i;
        lv3 lv3Var = this.b;
        if (lv3Var == null || lv3Var.getEditText() == null) {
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
            canvas.drawLine(rf6.a0 ? 0.0f : pm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(22.0f) : 0), getMeasuredHeight() - 1, ave.h0);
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
        lv3 lv3Var = this.b;
        lv3Var.setText(charSequence);
        lv3Var.setSelection(lv3Var.getText().length());
        this.a = false;
    }

    @Override // tue
    public final void updateColors() {
        lv3 lv3Var = this.b;
        if (lv3Var != null) {
            try {
                if (lv3Var.getEditText() != null) {
                    lv3Var.getEditText().setCursorColor(ave.u0(ave.A6, this.c));
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
