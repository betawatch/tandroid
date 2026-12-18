// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class cz3 extends FrameLayout implements c6c {
    public boolean H;
    public boolean a;
    public final zy3 b;
    public final f6c c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final gm w;
    public int x;
    public final jo y;

    public cz3(Context context, l4b l4bVar, String str, boolean z, int i, f6c f6cVar) {
        super(context);
        this.f = -1;
        this.r = true;
        byte b = 0;
        jo joVar = new jo(false, true, true);
        this.y = joVar;
        joVar.n(0.2f, 160L, i83.h);
        joVar.w(cm.M(15.33f));
        joVar.b = 5;
        this.d = i;
        zy3 zy3Var = new zy3(this, context, l4bVar, f6cVar, z);
        this.b = zy3Var;
        lz3 editText = zy3Var.getEditText();
        editText.setDelegate(new o97(this, editText));
        zy3Var.setWillNotDraw(false);
        this.w = new gm(zy3Var);
        joVar.setCallback(zy3Var);
        editText.setTextSize(1, 17.0f);
        m7c.D(editText, j6c.B6, f6cVar);
        int i2 = j6c.A6;
        m7c.X(editText, i2, f6cVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), cm.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((on6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        m7c.l(editText, 30, i2, f6cVar);
        this.c = f6cVar;
        editText.setCursorSize(cm.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new az3(this, i, editText, z));
        editText.setOnFocusChangeListener(new bz3(this, b));
        addView(zy3Var, zdf.e(-1, -1, 48));
        c();
    }

    public int a() {
        return rm.f();
    }

    public final void c() {
        int i;
        zy3 zy3Var = this.b;
        if (zy3Var == null || zy3Var.getEditText() == null) {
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
            canvas.drawLine(on6.a0 ? 0.0f : cm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (on6.a0 ? cm.M(22.0f) : 0), getMeasuredHeight() - 1, j6c.h0);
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
        zy3 zy3Var = this.b;
        zy3Var.setText(charSequence);
        zy3Var.setSelection(zy3Var.getText().length());
        this.a = false;
    }

    @Override // c6c
    public final void updateColors() {
        zy3 zy3Var = this.b;
        if (zy3Var != null) {
            try {
                if (zy3Var.getEditText() != null) {
                    zy3Var.getEditText().setCursorColor(j6c.u0(j6c.A6, this.c));
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
