// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class cw3 extends FrameLayout implements ptb {
    public boolean E;
    public final stb a;
    public int b;
    public boolean c;
    public final bw3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final tl w;
    public int x;
    public final un y;

    public cw3(Context context, String str, boolean z, boolean z2, int i, stb stbVar) {
        super(context);
        this.h = -1;
        this.w = new tl(this);
        byte b = 1;
        un unVar = new un(false, true, true);
        this.y = unVar;
        unVar.n(0.2f, 160L, k63.h);
        unVar.w(pl.M(15.33f));
        unVar.b = 5;
        this.e = i;
        bw3 bw3Var = new bw3(this, context, stbVar, i, stbVar, z2);
        this.d = bw3Var;
        unVar.setCallback(bw3Var);
        bw3Var.setTextSize(1, 17.0f);
        uub.D(bw3Var, wtb.H6, stbVar);
        int i2 = wtb.G6;
        uub.X(bw3Var, i2, stbVar);
        bw3Var.setBackground(null);
        if (z) {
            bw3Var.setMaxLines(5);
            bw3Var.setSingleLine(false);
        } else {
            bw3Var.setMaxLines(1);
            bw3Var.setSingleLine(true);
        }
        bw3Var.setPadding(pl.M(21.0f), pl.M(15.0f), pl.M((i > 0 ? 42 : 0) + 21), pl.M(15.0f));
        bw3Var.setGravity((qf6.a0 ? 5 : 3) | 48);
        bw3Var.setInputType((z ? 131072 : 0) | 573441);
        bw3Var.setRawInputType((z ? 131072 : 0) | 573441);
        bw3Var.setHint(str);
        this.a = stbVar;
        int v0 = wtb.v0(i2, stbVar);
        this.b = v0;
        bw3Var.setCursorColor(v0);
        bw3Var.setCursorSize(pl.M(19.0f));
        bw3Var.setCursorWidth(1.5f);
        bw3Var.addTextChangedListener(new oi(this, i, z));
        bw3Var.setOnFocusChangeListener(new qv3(this, b));
        addView(bw3Var, sye.e(-1, -1, 48));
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
        tL_textWithEntities.entities = iw6.d0(ygc.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawLine(qf6.a0 ? 0.0f : pl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qf6.a0 ? pl.M(22.0f) : 0), getMeasuredHeight() - 1, wtb.j0);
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
        CharSequence h0 = u87.h0(tL_textWithEntities, false);
        bw3 bw3Var = this.d;
        bw3Var.setText(h0);
        bw3Var.setSelection(bw3Var.getText().length());
        this.c = false;
    }

    @Override // ptb
    public final void updateColors() {
        bw3 bw3Var = this.d;
        if (bw3Var != null) {
            try {
                int v0 = wtb.v0(wtb.G6, this.a);
                if (v0 != this.b) {
                    this.b = v0;
                    bw3Var.setCursorColor(v0);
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
        bw3 bw3Var = this.d;
        bw3Var.setText(charSequence);
        bw3Var.setSelection(bw3Var.getText().length());
        this.c = false;
    }
}
