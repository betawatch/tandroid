// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class bw3 extends FrameLayout implements ptb {
    public boolean E;
    public final stb a;
    public int b;
    public boolean c;
    public final aw3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final sl w;
    public int x;
    public final tn y;

    public bw3(Context context, String str, boolean z, boolean z2, int i, stb stbVar) {
        super(context);
        this.h = -1;
        this.w = new sl(this);
        byte b = 1;
        tn tnVar = new tn(false, true, true);
        this.y = tnVar;
        tnVar.n(0.2f, 160L, j63.h);
        tnVar.w(ol.M(15.33f));
        tnVar.b = 5;
        this.e = i;
        aw3 aw3Var = new aw3(this, context, stbVar, i, stbVar, z2);
        this.d = aw3Var;
        tnVar.setCallback(aw3Var);
        aw3Var.setTextSize(1, 17.0f);
        vub.D(aw3Var, xtb.H6, stbVar);
        int i2 = xtb.G6;
        vub.X(aw3Var, i2, stbVar);
        aw3Var.setBackground(null);
        if (z) {
            aw3Var.setMaxLines(5);
            aw3Var.setSingleLine(false);
        } else {
            aw3Var.setMaxLines(1);
            aw3Var.setSingleLine(true);
        }
        aw3Var.setPadding(ol.M(21.0f), ol.M(15.0f), ol.M((i > 0 ? 42 : 0) + 21), ol.M(15.0f));
        aw3Var.setGravity((pf6.a0 ? 5 : 3) | 48);
        aw3Var.setInputType((z ? 131072 : 0) | 573441);
        aw3Var.setRawInputType((z ? 131072 : 0) | 573441);
        aw3Var.setHint(str);
        this.a = stbVar;
        int v0 = xtb.v0(i2, stbVar);
        this.b = v0;
        aw3Var.setCursorColor(v0);
        aw3Var.setCursorSize(ol.M(19.0f));
        aw3Var.setCursorWidth(1.5f);
        aw3Var.addTextChangedListener(new ni(this, i, z));
        aw3Var.setOnFocusChangeListener(new pv3(this, b));
        addView(aw3Var, tye.e(-1, -1, 48));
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
        tL_textWithEntities.entities = hw6.d0(ygc.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawLine(pf6.a0 ? 0.0f : ol.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (pf6.a0 ? ol.M(22.0f) : 0), getMeasuredHeight() - 1, xtb.j0);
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
        CharSequence h0 = t87.h0(tL_textWithEntities, false);
        aw3 aw3Var = this.d;
        aw3Var.setText(h0);
        aw3Var.setSelection(aw3Var.getText().length());
        this.c = false;
    }

    @Override // ptb
    public final void updateColors() {
        aw3 aw3Var = this.d;
        if (aw3Var != null) {
            try {
                int v0 = xtb.v0(xtb.G6, this.a);
                if (v0 != this.b) {
                    this.b = v0;
                    aw3Var.setCursorColor(v0);
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public void a(boolean z) {
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }

    public void setText(CharSequence charSequence) {
        this.c = true;
        aw3 aw3Var = this.d;
        aw3Var.setText(charSequence);
        aw3Var.setSelection(aw3Var.getText().length());
        this.c = false;
    }
}
