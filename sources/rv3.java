// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class rv3 extends FrameLayout implements ptb {
    public boolean E;
    public boolean a;
    public final ov3 b;
    public final stb c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final tl w;
    public int x;
    public final un y;

    public rv3(Context context, psa psaVar, String str, boolean z, int i, stb stbVar) {
        super(context);
        this.f = -1;
        this.r = true;
        byte b = 0;
        un unVar = new un(false, true, true);
        this.y = unVar;
        unVar.n(0.2f, 160L, k63.h);
        unVar.w(pl.M(15.33f));
        unVar.b = 5;
        this.d = i;
        ov3 ov3Var = new ov3(this, context, psaVar, stbVar, z);
        this.b = ov3Var;
        aw3 editText = ov3Var.getEditText();
        editText.setDelegate(new o17(this, editText, (byte) 23));
        ov3Var.setWillNotDraw(false);
        this.w = new tl(ov3Var);
        unVar.setCallback(ov3Var);
        editText.setTextSize(1, 17.0f);
        uub.D(editText, wtb.H6, stbVar);
        int i2 = wtb.G6;
        uub.X(editText, i2, stbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), pl.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((qf6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        uub.l(editText, 30, i2, stbVar);
        this.c = stbVar;
        editText.setCursorSize(pl.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new pv3(this, i, editText, z));
        editText.setOnFocusChangeListener(new qv3(this, b));
        addView(ov3Var, sye.e(-1, -1, 48));
        c();
    }

    public int a() {
        return em.f();
    }

    public final void c() {
        int i;
        ov3 ov3Var = this.b;
        if (ov3Var == null || ov3Var.getEditText() == null) {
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
            canvas.drawLine(qf6.a0 ? 0.0f : pl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qf6.a0 ? pl.M(22.0f) : 0), getMeasuredHeight() - 1, wtb.j0);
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
        ov3 ov3Var = this.b;
        ov3Var.setText(charSequence);
        ov3Var.setSelection(ov3Var.getText().length());
        this.a = false;
    }

    @Override // ptb
    public final void updateColors() {
        ov3 ov3Var = this.b;
        if (ov3Var != null) {
            try {
                if (ov3Var.getEditText() != null) {
                    ov3Var.getEditText().setCursorColor(wtb.v0(wtb.G6, this.c));
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
