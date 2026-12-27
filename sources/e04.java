// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class e04 extends FrameLayout implements hrd {
    public boolean H;
    public boolean a;
    public final b04 b;
    public final krd c;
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

    public e04(Context context, b6b b6bVar, String str, boolean z, int i, krd krdVar) {
        super(context);
        this.f = -1;
        this.r = true;
        byte b = 0;
        hp hpVar = new hp(false, true, true);
        this.y = hpVar;
        hpVar.n(0.2f, 160L, d93.h);
        hpVar.w(an.M(15.33f));
        hpVar.b = 5;
        this.d = i;
        b04 b04Var = new b04(this, context, b6bVar, krdVar, z);
        this.b = b04Var;
        o04 editText = b04Var.getEditText();
        editText.setDelegate(new sl2(this, editText, (byte) 24));
        b04Var.setWillNotDraw(false);
        this.w = new en(b04Var);
        hpVar.setCallback(b04Var);
        editText.setTextSize(1, 17.0f);
        qsd.D(editText, ord.B6, krdVar);
        int i2 = ord.A6;
        qsd.X(editText, i2, krdVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), an.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((qo6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        qsd.l(editText, 30, i2, krdVar);
        this.c = krdVar;
        editText.setCursorSize(an.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new c04(this, i, editText, z));
        editText.setOnFocusChangeListener(new d04(this, b));
        addView(b04Var, tzg.e(-1, -1, 48));
        c();
    }

    public int a() {
        return pn.f();
    }

    public final void c() {
        int i;
        b04 b04Var = this.b;
        if (b04Var == null || b04Var.getEditText() == null) {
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
            canvas.drawLine(qo6.a0 ? 0.0f : an.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qo6.a0 ? an.M(22.0f) : 0), getMeasuredHeight() - 1, ord.h0);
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
        b04 b04Var = this.b;
        b04Var.setText(charSequence);
        b04Var.setSelection(b04Var.getText().length());
        this.a = false;
    }

    @Override // hrd
    public final void updateColors() {
        b04 b04Var = this.b;
        if (b04Var != null) {
            try {
                if (b04Var.getEditText() != null) {
                    b04Var.getEditText().setCursorColor(ord.u0(ord.A6, this.c));
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
