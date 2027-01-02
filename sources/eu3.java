// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class eu3 extends FrameLayout implements xue {
    public boolean H;
    public boolean a;
    public final bu3 b;
    public final ave c;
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

    public eu3(Context context, gla glaVar, String str, boolean z, int i, ave aveVar) {
        super(context);
        this.f = -1;
        this.r = true;
        byte b = 0;
        wo woVar = new wo(false, true, true);
        this.y = woVar;
        woVar.n(0.2f, 160L, q33.h);
        woVar.w(pm.M(15.33f));
        woVar.b = 5;
        this.d = i;
        bu3 bu3Var = new bu3(this, context, glaVar, aveVar, z);
        this.b = bu3Var;
        ou3 editText = bu3Var.getEditText();
        editText.setDelegate(new cu3(this, editText, b));
        bu3Var.setWillNotDraw(false);
        this.w = new tm(bu3Var);
        woVar.setCallback(bu3Var);
        editText.setTextSize(1, 17.0f);
        fwe.D(editText, eve.B6, aveVar);
        int i2 = eve.A6;
        fwe.X(editText, i2, aveVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), pm.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((md6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        fwe.l(editText, 30, i2, aveVar);
        this.c = aveVar;
        editText.setCursorSize(pm.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new xu0(this, i, editText, z));
        editText.setOnFocusChangeListener(new du3(this, b));
        addView(bu3Var, f2i.e(-1, -1, 48));
        c();
    }

    public int a() {
        return en.f();
    }

    public final void c() {
        int i;
        bu3 bu3Var = this.b;
        if (bu3Var == null || bu3Var.getEditText() == null) {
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
            canvas.drawLine(md6.a0 ? 0.0f : pm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? pm.M(22.0f) : 0), getMeasuredHeight() - 1, eve.h0);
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
        bu3 bu3Var = this.b;
        bu3Var.setText(charSequence);
        bu3Var.setSelection(bu3Var.getText().length());
        this.a = false;
    }

    @Override // xue
    public final void updateColors() {
        bu3 bu3Var = this.b;
        if (bu3Var != null) {
            try {
                if (bu3Var.getEditText() != null) {
                    bu3Var.getEditText().setCursorColor(eve.u0(eve.A6, this.c));
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
