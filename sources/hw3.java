// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class hw3 extends FrameLayout implements kvb {
    public boolean E;
    public final nvb a;
    public int b;
    public boolean c;
    public final gw3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final yl w;
    public int x;
    public final zn y;

    public hw3(Context context, String str, boolean z, boolean z2, int i, nvb nvbVar) {
        super(context);
        this.h = -1;
        this.w = new yl(this);
        byte b = 1;
        zn znVar = new zn(false, true, true);
        this.y = znVar;
        znVar.n(0.2f, 160L, n63.h);
        znVar.w(ul.M(15.33f));
        znVar.b = 5;
        this.e = i;
        gw3 gw3Var = new gw3(this, context, nvbVar, i, nvbVar, z2);
        this.d = gw3Var;
        znVar.setCallback(gw3Var);
        gw3Var.setTextSize(1, 17.0f);
        qwb.D(gw3Var, svb.H6, nvbVar);
        int i2 = svb.G6;
        qwb.X(gw3Var, i2, nvbVar);
        gw3Var.setBackground(null);
        if (z) {
            gw3Var.setMaxLines(5);
            gw3Var.setSingleLine(false);
        } else {
            gw3Var.setMaxLines(1);
            gw3Var.setSingleLine(true);
        }
        gw3Var.setPadding(ul.M(21.0f), ul.M(15.0f), ul.M((i > 0 ? 42 : 0) + 21), ul.M(15.0f));
        gw3Var.setGravity((fg6.a0 ? 5 : 3) | 48);
        gw3Var.setInputType((z ? 131072 : 0) | 573441);
        gw3Var.setRawInputType((z ? 131072 : 0) | 573441);
        gw3Var.setHint(str);
        this.a = nvbVar;
        int w0 = svb.w0(i2, nvbVar);
        this.b = w0;
        gw3Var.setCursorColor(w0);
        gw3Var.setCursorSize(ul.M(19.0f));
        gw3Var.setCursorWidth(1.5f);
        gw3Var.addTextChangedListener(new ui(this, i, z));
        gw3Var.setOnFocusChangeListener(new vv3(this, b));
        addView(gw3Var, n0f.e(-1, -1, 48));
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
        tL_textWithEntities.entities = yw6.d0(uic.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawLine(fg6.a0 ? 0.0f : ul.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fg6.a0 ? ul.M(22.0f) : 0), getMeasuredHeight() - 1, svb.j0);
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
        CharSequence h0 = k97.h0(tL_textWithEntities, false);
        gw3 gw3Var = this.d;
        gw3Var.setText(h0);
        gw3Var.setSelection(gw3Var.getText().length());
        this.c = false;
    }

    @Override // kvb
    public final void updateColors() {
        gw3 gw3Var = this.d;
        if (gw3Var != null) {
            try {
                int w0 = svb.w0(svb.G6, this.a);
                if (w0 != this.b) {
                    this.b = w0;
                    gw3Var.setCursorColor(w0);
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    public void a(boolean z) {
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }

    public void setText(CharSequence charSequence) {
        this.c = true;
        gw3 gw3Var = this.d;
        gw3Var.setText(charSequence);
        gw3Var.setSelection(gw3Var.getText().length());
        this.c = false;
    }
}
