// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class ju3 extends FrameLayout implements hqb {
    public boolean E;
    public final kqb a;
    public int b;
    public boolean c;
    public final iu3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final kl w;
    public int x;
    public final gn y;

    public ju3(Context context, String str, boolean z, boolean z2, int i, kqb kqbVar) {
        super(context);
        this.h = -1;
        this.w = new kl(this);
        byte b = 1;
        gn gnVar = new gn(false, true, true);
        this.y = gnVar;
        gnVar.n(0.2f, 160L, t43.h);
        gnVar.w(gl.M(15.33f));
        gnVar.b = 5;
        this.e = i;
        iu3 iu3Var = new iu3(this, context, kqbVar, i, kqbVar, z2);
        this.d = iu3Var;
        gnVar.setCallback(iu3Var);
        iu3Var.setTextSize(1, 17.0f);
        nrb.D(iu3Var, pqb.H6, kqbVar);
        int i2 = pqb.G6;
        nrb.X(iu3Var, i2, kqbVar);
        iu3Var.setBackground(null);
        if (z) {
            iu3Var.setMaxLines(5);
            iu3Var.setSingleLine(false);
        } else {
            iu3Var.setMaxLines(1);
            iu3Var.setSingleLine(true);
        }
        iu3Var.setPadding(gl.M(21.0f), gl.M(15.0f), gl.M((i > 0 ? 42 : 0) + 21), gl.M(15.0f));
        iu3Var.setGravity((sc6.a0 ? 5 : 3) | 48);
        iu3Var.setInputType((z ? 131072 : 0) | 573441);
        iu3Var.setRawInputType((z ? 131072 : 0) | 573441);
        iu3Var.setHint(str);
        this.a = kqbVar;
        int v0 = pqb.v0(i2, kqbVar);
        this.b = v0;
        iu3Var.setCursorColor(v0);
        iu3Var.setCursorSize(gl.M(19.0f));
        iu3Var.setCursorWidth(1.5f);
        iu3Var.addTextChangedListener(new fi(this, i, z));
        iu3Var.setOnFocusChangeListener(new xt3(this, b));
        addView(iu3Var, que.e(-1, -1, 48));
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

    public CharSequence getText() {
        return this.d.getText();
    }

    public TLRPC.TL_textWithEntities getTextWithEntities() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {getText()};
        tL_textWithEntities.entities = ot6.d0(pdc.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawLine(sc6.a0 ? 0.0f : gl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (sc6.a0 ? gl.M(22.0f) : 0), getMeasuredHeight() - 1, pqb.j0);
        }
    }

    public void setDivider(boolean z) {
        this.E = z;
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
        CharSequence h0 = y57.h0(tL_textWithEntities, false);
        iu3 iu3Var = this.d;
        iu3Var.setText(h0);
        iu3Var.setSelection(iu3Var.getText().length());
        this.c = false;
    }

    @Override // hqb
    public final void updateColors() {
        iu3 iu3Var = this.d;
        if (iu3Var != null) {
            try {
                int v0 = pqb.v0(pqb.G6, this.a);
                if (v0 != this.b) {
                    this.b = v0;
                    iu3Var.setCursorColor(v0);
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    public void a(boolean z) {
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }

    public void setText(CharSequence charSequence) {
        this.c = true;
        iu3 iu3Var = this.d;
        iu3Var.setText(charSequence);
        iu3Var.setSelection(iu3Var.getText().length());
        this.c = false;
    }
}
