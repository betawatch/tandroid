// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class qx3 extends FrameLayout implements rle {
    public boolean H;
    public final ule a;
    public int b;
    public boolean c;
    public final px3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final rm w;
    public int x;
    public final uo y;

    public qx3(Context context, String str, boolean z, boolean z2, int i, ule uleVar) {
        super(context);
        this.h = -1;
        this.w = new rm(this);
        byte b = 1;
        uo uoVar = new uo(false, true, true);
        this.y = uoVar;
        uoVar.n(0.2f, 160L, i63.h);
        uoVar.w(nm.M(15.33f));
        uoVar.b = 5;
        this.e = i;
        px3 px3Var = new px3(this, context, uleVar, i, uleVar, z2);
        this.d = px3Var;
        uoVar.setCallback(px3Var);
        px3Var.setTextSize(1, 17.0f);
        ane.D(px3Var, yle.B6, uleVar);
        int i2 = yle.A6;
        ane.X(px3Var, i2, uleVar);
        px3Var.setBackground(null);
        if (z) {
            px3Var.setMaxLines(5);
            px3Var.setSingleLine(false);
        } else {
            px3Var.setMaxLines(1);
            px3Var.setSingleLine(true);
        }
        px3Var.setPadding(nm.M(21.0f), nm.M(15.0f), nm.M((i > 0 ? 42 : 0) + 21), nm.M(15.0f));
        px3Var.setGravity((fj6.a0 ? 5 : 3) | 48);
        px3Var.setInputType((z ? 131072 : 0) | 573441);
        px3Var.setRawInputType((z ? 131072 : 0) | 573441);
        px3Var.setHint(str);
        this.a = uleVar;
        int u0 = yle.u0(i2, uleVar);
        this.b = u0;
        px3Var.setCursorColor(u0);
        px3Var.setCursorSize(nm.M(19.0f));
        px3Var.setCursorWidth(1.5f);
        px3Var.addTextChangedListener(new rj(this, i, z));
        px3Var.setOnFocusChangeListener(new dx3(this, b));
        addView(px3Var, euh.e(-1, -1, 48));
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
        px3 px3Var = this.d;
        px3Var.setImeOptions(6);
        px3Var.setOnEditorActionListener(new xy1(runnable, (byte) 2));
    }

    public CharSequence getText() {
        return this.d.getText();
    }

    public TLRPC.TL_textWithEntities getTextWithEntities() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {getText()};
        tL_textWithEntities.entities = zz6.e0(t9f.w0).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.H) {
            canvas.drawLine(fj6.a0 ? 0.0f : nm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(22.0f) : 0), getMeasuredHeight() - 1, yle.h0);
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

    public void setText(TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.c = true;
        CharSequence i0 = dc7.i0(tL_textWithEntities, false);
        px3 px3Var = this.d;
        px3Var.setText(i0);
        px3Var.setSelection(px3Var.getText().length());
        this.c = false;
    }

    @Override // rle
    public final void updateColors() {
        px3 px3Var = this.d;
        if (px3Var != null) {
            try {
                int u0 = yle.u0(yle.A6, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    px3Var.setCursorColor(u0);
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public void a(boolean z) {
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }

    public void setText(CharSequence charSequence) {
        this.c = true;
        px3 px3Var = this.d;
        px3Var.setText(charSequence);
        px3Var.setSelection(px3Var.getText().length());
        this.c = false;
    }
}
