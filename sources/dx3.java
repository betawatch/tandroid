// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class dx3 extends FrameLayout implements tie {
    public boolean H;
    public boolean a;
    public final ax3 b;
    public final wie c;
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
    public dx3(Context context, zua zuaVar, String str, boolean z, int i, wie wieVar) {
        super(context);
        this.f = -1;
        this.r = true;
        Object[] objArr = 0;
        uo uoVar = new uo(false, true, true);
        this.y = uoVar;
        uoVar.n(0.2f, 160L, h63.h);
        uoVar.w(nm.M(15.33f));
        uoVar.b = 5;
        this.d = i;
        ax3 ax3Var = new ax3(this, context, zuaVar, wieVar, z);
        this.b = ax3Var;
        nx3 editText = ax3Var.getEditText();
        editText.setDelegate(new v37(this, editText, false, (byte) 26));
        ax3Var.setWillNotDraw(false);
        this.w = new rm(ax3Var);
        uoVar.setCallback(ax3Var);
        editText.setTextSize(1, 17.0f);
        cke.D(editText, aje.B6, wieVar);
        int i2 = aje.A6;
        cke.X(editText, i2, wieVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), nm.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((ki6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        cke.l(editText, 30, i2, wieVar);
        this.c = wieVar;
        editText.setCursorSize(nm.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new bx3(this, i, editText, z));
        editText.setOnFocusChangeListener(new cx3(this, objArr == true ? 1 : 0));
        addView(ax3Var, nqh.e(-1, -1, 48));
        c();
    }

    public int a() {
        return cn.f();
    }

    public final void c() {
        int i;
        ax3 ax3Var = this.b;
        if (ax3Var == null || ax3Var.getEditText() == null) {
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
            canvas.drawLine(ki6.a0 ? 0.0f : nm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? nm.M(22.0f) : 0), getMeasuredHeight() - 1, aje.h0);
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
        ax3 ax3Var = this.b;
        ax3Var.setText(charSequence);
        ax3Var.setSelection(ax3Var.getText().length());
        this.a = false;
    }

    @Override // tie
    public final void updateColors() {
        ax3 ax3Var = this.b;
        if (ax3Var != null) {
            try {
                if (ax3Var.getEditText() != null) {
                    ax3Var.getEditText().setCursorColor(aje.u0(aje.A6, this.c));
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
