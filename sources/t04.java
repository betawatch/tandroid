// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class t04 extends FrameLayout implements w6c {
    public boolean H;
    public final z6c a;
    public int b;
    public boolean c;
    public final s04 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final gn w;
    public int x;
    public final jp y;

    public t04(Context context, String str, boolean z, boolean z2, int i, z6c z6cVar) {
        super(context);
        this.h = -1;
        this.w = new gn(this);
        byte b = 1;
        jp jpVar = new jp(false, true, true);
        this.y = jpVar;
        jpVar.n(0.2f, 160L, k93.h);
        jpVar.w(cn.M(15.33f));
        jpVar.b = 5;
        this.e = i;
        s04 s04Var = new s04(this, context, z6cVar, i, z6cVar, z2);
        this.d = s04Var;
        jpVar.setCallback(s04Var);
        s04Var.setTextSize(1, 17.0f);
        f8c.D(s04Var, d7c.B6, z6cVar);
        int i2 = d7c.A6;
        f8c.X(s04Var, i2, z6cVar);
        s04Var.setBackground(null);
        if (z) {
            s04Var.setMaxLines(5);
            s04Var.setSingleLine(false);
        } else {
            s04Var.setMaxLines(1);
            s04Var.setSingleLine(true);
        }
        s04Var.setPadding(cn.M(21.0f), cn.M(15.0f), cn.M((i > 0 ? 42 : 0) + 21), cn.M(15.0f));
        s04Var.setGravity((uo6.a0 ? 5 : 3) | 48);
        s04Var.setInputType((z ? 131072 : 0) | 573441);
        s04Var.setRawInputType((z ? 131072 : 0) | 573441);
        s04Var.setHint(str);
        this.a = z6cVar;
        int u0 = d7c.u0(i2, z6cVar);
        this.b = u0;
        s04Var.setCursorColor(u0);
        s04Var.setCursorSize(cn.M(19.0f));
        s04Var.setCursorWidth(1.5f);
        s04Var.addTextChangedListener(new bk(this, i, z));
        s04Var.setOnFocusChangeListener(new h04(this, b));
        addView(s04Var, eff.e(-1, -1, 48));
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
        s04 s04Var = this.d;
        s04Var.setImeOptions(6);
        s04Var.setOnEditorActionListener(new w02(runnable, (byte) 2));
    }

    public CharSequence getText() {
        return this.d.getText();
    }

    public TLRPC.TL_textWithEntities getTextWithEntities() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {getText()};
        tL_textWithEntities.entities = i57.e0(yuc.w0).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.H) {
            canvas.drawLine(uo6.a0 ? 0.0f : cn.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (uo6.a0 ? cn.M(22.0f) : 0), getMeasuredHeight() - 1, d7c.h0);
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
        CharSequence i0 = qh7.i0(tL_textWithEntities, false);
        s04 s04Var = this.d;
        s04Var.setText(i0);
        s04Var.setSelection(s04Var.getText().length());
        this.c = false;
    }

    @Override // w6c
    public final void updateColors() {
        s04 s04Var = this.d;
        if (s04Var != null) {
            try {
                int u0 = d7c.u0(d7c.A6, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    s04Var.setCursorColor(u0);
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    public void a(boolean z) {
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }

    public void setText(CharSequence charSequence) {
        this.c = true;
        s04 s04Var = this.d;
        s04Var.setText(charSequence);
        s04Var.setSelection(s04Var.getText().length());
        this.c = false;
    }
}
