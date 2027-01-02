// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class qu3 extends FrameLayout implements xue {
    public boolean H;
    public final ave a;
    public int b;
    public boolean c;
    public final pu3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final tm w;
    public int x;
    public final wo y;

    public qu3(Context context, String str, boolean z, boolean z2, int i, ave aveVar) {
        super(context);
        this.h = -1;
        this.w = new tm(this);
        byte b = 1;
        wo woVar = new wo(false, true, true);
        this.y = woVar;
        woVar.n(0.2f, 160L, q33.h);
        woVar.w(pm.M(15.33f));
        woVar.b = 5;
        this.e = i;
        pu3 pu3Var = new pu3(this, context, aveVar, i, aveVar, z2);
        this.d = pu3Var;
        woVar.setCallback(pu3Var);
        pu3Var.setTextSize(1, 17.0f);
        fwe.D(pu3Var, eve.B6, aveVar);
        int i2 = eve.A6;
        fwe.X(pu3Var, i2, aveVar);
        pu3Var.setBackground(null);
        if (z) {
            pu3Var.setMaxLines(5);
            pu3Var.setSingleLine(false);
        } else {
            pu3Var.setMaxLines(1);
            pu3Var.setSingleLine(true);
        }
        pu3Var.setPadding(pm.M(21.0f), pm.M(15.0f), pm.M((i > 0 ? 42 : 0) + 21), pm.M(15.0f));
        pu3Var.setGravity((md6.a0 ? 5 : 3) | 48);
        pu3Var.setInputType((z ? 131072 : 0) | 573441);
        pu3Var.setRawInputType((z ? 131072 : 0) | 573441);
        pu3Var.setHint(str);
        this.a = aveVar;
        int u0 = eve.u0(i2, aveVar);
        this.b = u0;
        pu3Var.setCursorColor(u0);
        pu3Var.setCursorSize(pm.M(19.0f));
        pu3Var.setCursorWidth(1.5f);
        pu3Var.addTextChangedListener(new tj(this, i, z));
        pu3Var.setOnFocusChangeListener(new du3(this, b));
        addView(pu3Var, f2i.e(-1, -1, 48));
        c();
    }

    public final void c() {
        int i;
        if (this.d == null) {
            return;
        }
        this.x = this.e - getText().length();
        this.y.t(((!TextUtils.isEmpty(getText()) || this.f) && (!this.n || (this.s && !this.r)) && ((i = this.h) == -1 || this.x <= i)) ? String.valueOf(this.x) : "", true, true);
    }

    public final void d(Runnable runnable) {
        pu3 pu3Var = this.d;
        pu3Var.setImeOptions(6);
        pu3Var.setOnEditorActionListener(new jx1(runnable, (byte) 2));
    }

    public CharSequence getText() {
        return this.d.getText();
    }

    public h1d getTextWithEntities() {
        h1d h1dVar = new h1d();
        CharSequence[] charSequenceArr = {getText()};
        h1dVar.entities = ut6.e0(yhf.w0).Z(charSequenceArr, true, true);
        h1dVar.text = charSequenceArr[0].toString();
        return h1dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.H) {
            canvas.drawLine(md6.a0 ? 0.0f : pm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? pm.M(22.0f) : 0), getMeasuredHeight() - 1, eve.h0);
        }
    }

    public void setDivider(boolean z) {
        this.H = z;
        setWillNotDraw(!z);
    }

    public void setShowLimitOnFocus(boolean z) {
        this.n = z;
    }

    public void setShowLimitWhenEmpty(boolean z) {
        this.f = z;
        if (z) {
            c();
        }
    }

    public void setShowLimitWhenNear(int i) {
        this.h = i;
        c();
    }

    public void setText(h1d h1dVar) {
        this.c = true;
        CharSequence i0 = n57.i0(h1dVar, false);
        pu3 pu3Var = this.d;
        pu3Var.setText(i0);
        pu3Var.setSelection(pu3Var.getText().length());
        this.c = false;
    }

    @Override // xue
    public final void updateColors() {
        pu3 pu3Var = this.d;
        if (pu3Var != null) {
            try {
                int u0 = eve.u0(eve.A6, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    pu3Var.setCursorColor(u0);
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    public void a(boolean z) {
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }

    public void setText(CharSequence charSequence) {
        this.c = true;
        pu3 pu3Var = this.d;
        pu3Var.setText(charSequence);
        pu3Var.setSelection(pu3Var.getText().length());
        this.c = false;
    }
}
