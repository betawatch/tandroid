// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class v04 extends FrameLayout implements e8c {
    public boolean H;
    public final h8c a;
    public int b;
    public boolean c;
    public final u04 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final gn w;
    public int x;
    public final jp y;

    public v04(Context context, String str, boolean z, boolean z2, int i, h8c h8cVar) {
        super(context);
        this.h = -1;
        this.w = new gn(this);
        byte b = 1;
        jp jpVar = new jp(false, true, true);
        this.y = jpVar;
        jpVar.n(0.2f, 160L, m93.h);
        jpVar.w(cn.M(15.33f));
        jpVar.b = 5;
        this.e = i;
        u04 u04Var = new u04(this, context, h8cVar, i, h8cVar, z2);
        this.d = u04Var;
        jpVar.setCallback(u04Var);
        u04Var.setTextSize(1, 17.0f);
        n9c.D(u04Var, l8c.B6, h8cVar);
        int i2 = l8c.A6;
        n9c.X(u04Var, i2, h8cVar);
        u04Var.setBackground(null);
        if (z) {
            u04Var.setMaxLines(5);
            u04Var.setSingleLine(false);
        } else {
            u04Var.setMaxLines(1);
            u04Var.setSingleLine(true);
        }
        u04Var.setPadding(cn.M(21.0f), cn.M(15.0f), cn.M((i > 0 ? 42 : 0) + 21), cn.M(15.0f));
        u04Var.setGravity((xo6.a0 ? 5 : 3) | 48);
        u04Var.setInputType((z ? 131072 : 0) | 573441);
        u04Var.setRawInputType((z ? 131072 : 0) | 573441);
        u04Var.setHint(str);
        this.a = h8cVar;
        int u0 = l8c.u0(i2, h8cVar);
        this.b = u0;
        u04Var.setCursorColor(u0);
        u04Var.setCursorSize(cn.M(19.0f));
        u04Var.setCursorWidth(1.5f);
        u04Var.addTextChangedListener(new bk(this, i, z));
        u04Var.setOnFocusChangeListener(new j04(this, b));
        addView(u04Var, mgf.e(-1, -1, 48));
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
        u04 u04Var = this.d;
        u04Var.setImeOptions(6);
        u04Var.setOnEditorActionListener(new y02(runnable, (byte) 2));
    }

    public CharSequence getText() {
        return this.d.getText();
    }

    public TLRPC.TL_textWithEntities getTextWithEntities() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {getText()};
        tL_textWithEntities.entities = x57.e0(hwc.w0).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.H) {
            canvas.drawLine(xo6.a0 ? 0.0f : cn.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xo6.a0 ? cn.M(22.0f) : 0), getMeasuredHeight() - 1, l8c.h0);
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
        CharSequence i0 = fi7.i0(tL_textWithEntities, false);
        u04 u04Var = this.d;
        u04Var.setText(i0);
        u04Var.setSelection(u04Var.getText().length());
        this.c = false;
    }

    @Override // e8c
    public final void updateColors() {
        u04 u04Var = this.d;
        if (u04Var != null) {
            try {
                int u0 = l8c.u0(l8c.A6, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    u04Var.setCursorColor(u0);
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    public void a(boolean z) {
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }

    public void setText(CharSequence charSequence) {
        this.c = true;
        u04 u04Var = this.d;
        u04Var.setText(charSequence);
        u04Var.setSelection(u04Var.getText().length());
        this.c = false;
    }
}
