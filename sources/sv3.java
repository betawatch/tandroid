// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class sv3 extends FrameLayout implements evb {
    public boolean E;
    public boolean a;
    public final pv3 b;
    public final hvb c;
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

    public sv3(Context context, bua buaVar, String str, boolean z, int i, hvb hvbVar) {
        super(context);
        this.f = -1;
        this.r = true;
        byte b = 0;
        un unVar = new un(false, true, true);
        this.y = unVar;
        unVar.n(0.2f, 160L, j63.h);
        unVar.w(pl.M(15.33f));
        unVar.b = 5;
        this.d = i;
        pv3 pv3Var = new pv3(this, context, buaVar, hvbVar, z);
        this.b = pv3Var;
        bw3 editText = pv3Var.getEditText();
        editText.setDelegate(new y17(this, editText, (byte) 23));
        pv3Var.setWillNotDraw(false);
        this.w = new tl(pv3Var);
        unVar.setCallback(pv3Var);
        editText.setTextSize(1, 17.0f);
        jwb.D(editText, lvb.H6, hvbVar);
        int i2 = lvb.G6;
        jwb.X(editText, i2, hvbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), pl.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((ag6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        jwb.l(editText, 30, i2, hvbVar);
        this.c = hvbVar;
        editText.setCursorSize(pl.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new qv3(this, i, editText, z));
        editText.setOnFocusChangeListener(new rv3(this, b));
        addView(pv3Var, j0f.e(-1, -1, 48));
        c();
    }

    public int a() {
        return em.f();
    }

    public final void c() {
        int i;
        pv3 pv3Var = this.b;
        if (pv3Var == null || pv3Var.getEditText() == null) {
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
            canvas.drawLine(ag6.a0 ? 0.0f : pl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ag6.a0 ? pl.M(22.0f) : 0), getMeasuredHeight() - 1, lvb.j0);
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
        pv3 pv3Var = this.b;
        pv3Var.setText(charSequence);
        pv3Var.setSelection(pv3Var.getText().length());
        this.a = false;
    }

    @Override // evb
    public final void updateColors() {
        pv3 pv3Var = this.b;
        if (pv3Var != null) {
            try {
                if (pv3Var.getEditText() != null) {
                    pv3Var.getEditText().setCursorColor(lvb.v0(lvb.G6, this.c));
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
