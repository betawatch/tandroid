// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class dw3 extends FrameLayout implements evb {
    public boolean E;
    public final hvb a;
    public int b;
    public boolean c;
    public final cw3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final tl w;
    public int x;
    public final un y;

    public dw3(Context context, String str, boolean z, boolean z2, int i, hvb hvbVar) {
        super(context);
        this.h = -1;
        this.w = new tl(this);
        byte b = 1;
        un unVar = new un(false, true, true);
        this.y = unVar;
        unVar.n(0.2f, 160L, j63.h);
        unVar.w(pl.M(15.33f));
        unVar.b = 5;
        this.e = i;
        cw3 cw3Var = new cw3(this, context, hvbVar, i, hvbVar, z2);
        this.d = cw3Var;
        unVar.setCallback(cw3Var);
        cw3Var.setTextSize(1, 17.0f);
        jwb.D(cw3Var, lvb.H6, hvbVar);
        int i2 = lvb.G6;
        jwb.X(cw3Var, i2, hvbVar);
        cw3Var.setBackground(null);
        if (z) {
            cw3Var.setMaxLines(5);
            cw3Var.setSingleLine(false);
        } else {
            cw3Var.setMaxLines(1);
            cw3Var.setSingleLine(true);
        }
        cw3Var.setPadding(pl.M(21.0f), pl.M(15.0f), pl.M((i > 0 ? 42 : 0) + 21), pl.M(15.0f));
        cw3Var.setGravity((ag6.a0 ? 5 : 3) | 48);
        cw3Var.setInputType((z ? 131072 : 0) | 573441);
        cw3Var.setRawInputType((z ? 131072 : 0) | 573441);
        cw3Var.setHint(str);
        this.a = hvbVar;
        int v0 = lvb.v0(i2, hvbVar);
        this.b = v0;
        cw3Var.setCursorColor(v0);
        cw3Var.setCursorSize(pl.M(19.0f));
        cw3Var.setCursorWidth(1.5f);
        cw3Var.addTextChangedListener(new oi(this, i, z));
        cw3Var.setOnFocusChangeListener(new rv3(this, b));
        addView(cw3Var, j0f.e(-1, -1, 48));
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
        tL_textWithEntities.entities = sw6.d0(nic.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawLine(ag6.a0 ? 0.0f : pl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ag6.a0 ? pl.M(22.0f) : 0), getMeasuredHeight() - 1, lvb.j0);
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
        CharSequence h0 = e97.h0(tL_textWithEntities, false);
        cw3 cw3Var = this.d;
        cw3Var.setText(h0);
        cw3Var.setSelection(cw3Var.getText().length());
        this.c = false;
    }

    @Override // evb
    public final void updateColors() {
        cw3 cw3Var = this.d;
        if (cw3Var != null) {
            try {
                int v0 = lvb.v0(lvb.G6, this.a);
                if (v0 != this.b) {
                    this.b = v0;
                    cw3Var.setCursorColor(v0);
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    public void a(boolean z) {
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }

    public void setText(CharSequence charSequence) {
        this.c = true;
        cw3 cw3Var = this.d;
        cw3Var.setText(charSequence);
        cw3Var.setSelection(cw3Var.getText().length());
        this.c = false;
    }
}
