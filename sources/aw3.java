// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class aw3 extends FrameLayout implements fwb {
    public boolean E;
    public boolean a;
    public final xv3 b;
    public final iwb c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final fm w;
    public int x;
    public final ho y;

    public aw3(Context context, hva hvaVar, String str, boolean z, int i, iwb iwbVar) {
        super(context);
        this.f = -1;
        this.r = true;
        byte b = 0;
        ho hoVar = new ho(false, true, true);
        this.y = hoVar;
        hoVar.n(0.2f, 160L, t63.h);
        hoVar.w(bm.M(15.33f));
        hoVar.b = 5;
        this.d = i;
        xv3 xv3Var = new xv3(this, context, hvaVar, iwbVar, z);
        this.b = xv3Var;
        jw3 editText = xv3Var.getEditText();
        editText.setDelegate(new i37(this, editText, (byte) 22));
        xv3Var.setWillNotDraw(false);
        this.w = new fm(xv3Var);
        hoVar.setCallback(xv3Var);
        editText.setTextSize(1, 17.0f);
        lxb.D(editText, nwb.H6, iwbVar);
        int i2 = nwb.G6;
        lxb.X(editText, i2, iwbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), bm.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((kh6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        lxb.l(editText, 30, i2, iwbVar);
        this.c = iwbVar;
        editText.setCursorSize(bm.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new yv3(this, i, editText, z));
        editText.setOnFocusChangeListener(new zv3(this, b));
        addView(xv3Var, k1f.e(-1, -1, 48));
        c();
    }

    public int a() {
        return qm.f();
    }

    public final void c() {
        int i;
        xv3 xv3Var = this.b;
        if (xv3Var == null || xv3Var.getEditText() == null) {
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
            canvas.drawLine(kh6.a0 ? 0.0f : bm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (kh6.a0 ? bm.M(22.0f) : 0), getMeasuredHeight() - 1, nwb.j0);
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
        xv3 xv3Var = this.b;
        xv3Var.setText(charSequence);
        xv3Var.setSelection(xv3Var.getText().length());
        this.a = false;
    }

    @Override // fwb
    public final void updateColors() {
        xv3 xv3Var = this.b;
        if (xv3Var != null) {
            try {
                if (xv3Var.getEditText() != null) {
                    xv3Var.getEditText().setCursorColor(nwb.w0(nwb.G6, this.c));
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
