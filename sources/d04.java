// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class d04 extends FrameLayout implements ypd {
    public boolean H;
    public boolean a;
    public final a04 b;
    public final bqd c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final en w;
    public int x;
    public final hp y;

    public d04(Context context, c5b c5bVar, String str, boolean z, int i, bqd bqdVar) {
        super(context);
        this.f = -1;
        this.r = true;
        byte b = 0;
        hp hpVar = new hp(false, true, true);
        this.y = hpVar;
        hpVar.n(0.2f, 160L, c93.h);
        hpVar.w(an.M(15.33f));
        hpVar.b = 5;
        this.d = i;
        a04 a04Var = new a04(this, context, c5bVar, bqdVar, z);
        this.b = a04Var;
        n04 editText = a04Var.getEditText();
        editText.setDelegate(new rl2(this, editText, (byte) 24));
        a04Var.setWillNotDraw(false);
        this.w = new en(a04Var);
        hpVar.setCallback(a04Var);
        editText.setTextSize(1, 17.0f);
        hrd.D(editText, fqd.B6, bqdVar);
        int i2 = fqd.A6;
        hrd.X(editText, i2, bqdVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), an.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((oo6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        hrd.l(editText, 30, i2, bqdVar);
        this.c = bqdVar;
        editText.setCursorSize(an.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new b04(this, i, editText, z));
        editText.setOnFocusChangeListener(new c04(this, b));
        addView(a04Var, hyg.e(-1, -1, 48));
        c();
    }

    public int a() {
        return pn.f();
    }

    public final void c() {
        int i;
        a04 a04Var = this.b;
        if (a04Var == null || a04Var.getEditText() == null) {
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
            canvas.drawLine(oo6.a0 ? 0.0f : an.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(22.0f) : 0), getMeasuredHeight() - 1, fqd.h0);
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
        a04 a04Var = this.b;
        a04Var.setText(charSequence);
        a04Var.setSelection(a04Var.getText().length());
        this.a = false;
    }

    @Override // ypd
    public final void updateColors() {
        a04 a04Var = this.b;
        if (a04Var != null) {
            try {
                if (a04Var.getEditText() != null) {
                    a04Var.getEditText().setCursorColor(fqd.u0(fqd.A6, this.c));
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
