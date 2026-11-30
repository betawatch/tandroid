// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class cu3 extends FrameLayout implements qrb {
    public boolean E;
    public boolean a;
    public final zt3 b;
    public final trb c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final ll w;
    public int x;
    public final hn y;

    /* JADX WARN: Multi-variable type inference failed */
    public cu3(Context context, rqa rqaVar, String str, boolean z, int i, trb trbVar) {
        super(context);
        this.f = -1;
        this.r = true;
        Object[] objArr = 0;
        hn hnVar = new hn(false, true, true);
        this.y = hnVar;
        hnVar.n(0.2f, 160L, v43.h);
        hnVar.w(hl.M(15.33f));
        hnVar.b = 5;
        this.d = i;
        zt3 zt3Var = new zt3(this, context, rqaVar, trbVar, z);
        this.b = zt3Var;
        lu3 editText = zt3Var.getEditText();
        editText.setDelegate(new uh2(this, editText, false, (byte) 24));
        zt3Var.setWillNotDraw(false);
        this.w = new ll(zt3Var);
        hnVar.setCallback(zt3Var);
        editText.setTextSize(1, 17.0f);
        vsb.D(editText, xrb.H6, trbVar);
        int i2 = xrb.G6;
        vsb.X(editText, i2, trbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), hl.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((xd6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        vsb.l(editText, 30, i2, trbVar);
        this.c = trbVar;
        editText.setCursorSize(hl.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new au3(this, i, editText, z));
        editText.setOnFocusChangeListener(new bu3(this, objArr == true ? 1 : 0));
        addView(zt3Var, rwe.e(-1, -1, 48));
        c();
    }

    public int a() {
        return wl.f();
    }

    public final void c() {
        int i;
        zt3 zt3Var = this.b;
        if (zt3Var == null || zt3Var.getEditText() == null) {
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
            canvas.drawLine(xd6.a0 ? 0.0f : hl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xd6.a0 ? hl.M(22.0f) : 0), getMeasuredHeight() - 1, xrb.j0);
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
        zt3 zt3Var = this.b;
        zt3Var.setText(charSequence);
        zt3Var.setSelection(zt3Var.getText().length());
        this.a = false;
    }

    @Override // qrb
    public final void updateColors() {
        zt3 zt3Var = this.b;
        if (zt3Var != null) {
            try {
                if (zt3Var.getEditText() != null) {
                    zt3Var.getEditText().setCursorColor(xrb.v0(xrb.G6, this.c));
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
