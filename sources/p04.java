// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class p04 extends FrameLayout implements ypd {
    public boolean H;
    public final bqd a;
    public int b;
    public boolean c;
    public final o04 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final en w;
    public int x;
    public final hp y;

    public p04(Context context, String str, boolean z, boolean z2, int i, bqd bqdVar) {
        super(context);
        this.h = -1;
        this.w = new en(this);
        byte b = 1;
        hp hpVar = new hp(false, true, true);
        this.y = hpVar;
        hpVar.n(0.2f, 160L, c93.h);
        hpVar.w(an.M(15.33f));
        hpVar.b = 5;
        this.e = i;
        o04 o04Var = new o04(this, context, bqdVar, i, bqdVar, z2);
        this.d = o04Var;
        hpVar.setCallback(o04Var);
        o04Var.setTextSize(1, 17.0f);
        hrd.D(o04Var, fqd.B6, bqdVar);
        int i2 = fqd.A6;
        hrd.X(o04Var, i2, bqdVar);
        o04Var.setBackground(null);
        if (z) {
            o04Var.setMaxLines(5);
            o04Var.setSingleLine(false);
        } else {
            o04Var.setMaxLines(1);
            o04Var.setSingleLine(true);
        }
        o04Var.setPadding(an.M(21.0f), an.M(15.0f), an.M((i > 0 ? 42 : 0) + 21), an.M(15.0f));
        o04Var.setGravity((oo6.a0 ? 5 : 3) | 48);
        o04Var.setInputType((z ? 131072 : 0) | 573441);
        o04Var.setRawInputType((z ? 131072 : 0) | 573441);
        o04Var.setHint(str);
        this.a = bqdVar;
        int u0 = fqd.u0(i2, bqdVar);
        this.b = u0;
        o04Var.setCursorColor(u0);
        o04Var.setCursorSize(an.M(19.0f));
        o04Var.setCursorWidth(1.5f);
        o04Var.addTextChangedListener(new ak(this, i, z));
        o04Var.setOnFocusChangeListener(new c04(this, b));
        addView(o04Var, hyg.e(-1, -1, 48));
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
        o04 o04Var = this.d;
        o04Var.setImeOptions(6);
        o04Var.setOnEditorActionListener(new q02(runnable, (byte) 2));
    }

    public CharSequence getText() {
        return this.d.getText();
    }

    public TLRPC.TL_textWithEntities getTextWithEntities() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {getText()};
        tL_textWithEntities.entities = c57.e0(aee.w0).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.H) {
            canvas.drawLine(oo6.a0 ? 0.0f : an.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(22.0f) : 0), getMeasuredHeight() - 1, fqd.h0);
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
        CharSequence i0 = hh7.i0(tL_textWithEntities, false);
        o04 o04Var = this.d;
        o04Var.setText(i0);
        o04Var.setSelection(o04Var.getText().length());
        this.c = false;
    }

    @Override // ypd
    public final void updateColors() {
        o04 o04Var = this.d;
        if (o04Var != null) {
            try {
                int u0 = fqd.u0(fqd.A6, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    o04Var.setCursorColor(u0);
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }

    public void a(boolean z) {
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }

    public void setText(CharSequence charSequence) {
        this.c = true;
        o04 o04Var = this.d;
        o04Var.setText(charSequence);
        o04Var.setSelection(o04Var.getText().length());
        this.c = false;
    }
}
