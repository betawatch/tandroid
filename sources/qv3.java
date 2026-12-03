// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class qv3 extends FrameLayout implements otb {
    public boolean E;
    public boolean a;
    public final nv3 b;
    public final rtb c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final sl w;
    public int x;
    public final tn y;

    public qv3(Context context, osa osaVar, String str, boolean z, int i, rtb rtbVar) {
        super(context);
        this.f = -1;
        this.r = true;
        byte b = 0;
        tn tnVar = new tn(false, true, true);
        this.y = tnVar;
        tnVar.n(0.2f, 160L, j63.h);
        tnVar.w(ol.M(15.33f));
        tnVar.b = 5;
        this.d = i;
        nv3 nv3Var = new nv3(this, context, osaVar, rtbVar, z);
        this.b = nv3Var;
        zv3 editText = nv3Var.getEditText();
        editText.setDelegate(new m17(this, editText, (byte) 23));
        nv3Var.setWillNotDraw(false);
        this.w = new sl(nv3Var);
        tnVar.setCallback(nv3Var);
        editText.setTextSize(1, 17.0f);
        uub.D(editText, wtb.H6, rtbVar);
        int i2 = wtb.G6;
        uub.X(editText, i2, rtbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), ol.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((of6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        uub.l(editText, 30, i2, rtbVar);
        this.c = rtbVar;
        editText.setCursorSize(ol.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new ov3(this, i, editText, z));
        editText.setOnFocusChangeListener(new pv3(this, b));
        addView(nv3Var, sye.e(-1, -1, 48));
        c();
    }

    public int a() {
        return dm.f();
    }

    public final void c() {
        int i;
        nv3 nv3Var = this.b;
        if (nv3Var == null || nv3Var.getEditText() == null) {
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
            canvas.drawLine(of6.a0 ? 0.0f : ol.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (of6.a0 ? ol.M(22.0f) : 0), getMeasuredHeight() - 1, wtb.j0);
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
        nv3 nv3Var = this.b;
        nv3Var.setText(charSequence);
        nv3Var.setSelection(nv3Var.getText().length());
        this.a = false;
    }

    @Override // otb
    public final void updateColors() {
        nv3 nv3Var = this.b;
        if (nv3Var != null) {
            try {
                if (nv3Var.getEditText() != null) {
                    nv3Var.getEditText().setCursorColor(wtb.v0(wtb.G6, this.c));
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
