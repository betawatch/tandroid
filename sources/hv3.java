// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class hv3 extends FrameLayout implements xsb {
    public boolean E;
    public final atb a;
    public int b;
    public boolean c;
    public final gv3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final kl w;
    public int x;
    public final gn y;

    public hv3(Context context, String str, boolean z, boolean z2, int i, atb atbVar) {
        super(context);
        this.h = -1;
        this.w = new kl(this);
        byte b = 1;
        gn gnVar = new gn(false, true, true);
        this.y = gnVar;
        gnVar.n(0.2f, 160L, q53.h);
        gnVar.w(gl.M(15.33f));
        gnVar.b = 5;
        this.e = i;
        gv3 gv3Var = new gv3(this, context, atbVar, i, atbVar, z2);
        this.d = gv3Var;
        gnVar.setCallback(gv3Var);
        gv3Var.setTextSize(1, 17.0f);
        cub.D(gv3Var, etb.H6, atbVar);
        int i2 = etb.G6;
        cub.X(gv3Var, i2, atbVar);
        gv3Var.setBackground(null);
        if (z) {
            gv3Var.setMaxLines(5);
            gv3Var.setSingleLine(false);
        } else {
            gv3Var.setMaxLines(1);
            gv3Var.setSingleLine(true);
        }
        gv3Var.setPadding(gl.M(21.0f), gl.M(15.0f), gl.M((i > 0 ? 42 : 0) + 21), gl.M(15.0f));
        gv3Var.setGravity((ue6.a0 ? 5 : 3) | 48);
        gv3Var.setInputType((z ? 131072 : 0) | 573441);
        gv3Var.setRawInputType((z ? 131072 : 0) | 573441);
        gv3Var.setHint(str);
        this.a = atbVar;
        int v0 = etb.v0(i2, atbVar);
        this.b = v0;
        gv3Var.setCursorColor(v0);
        gv3Var.setCursorSize(gl.M(19.0f));
        gv3Var.setCursorWidth(1.5f);
        gv3Var.addTextChangedListener(new fi(this, i, z));
        gv3Var.setOnFocusChangeListener(new vu3(this, b));
        addView(gv3Var, vxe.e(-1, -1, 48));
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
        tL_textWithEntities.entities = nv6.d0(dgc.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawLine(ue6.a0 ? 0.0f : gl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ue6.a0 ? gl.M(22.0f) : 0), getMeasuredHeight() - 1, etb.j0);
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
        CharSequence h0 = z77.h0(tL_textWithEntities, false);
        gv3 gv3Var = this.d;
        gv3Var.setText(h0);
        gv3Var.setSelection(gv3Var.getText().length());
        this.c = false;
    }

    @Override // xsb
    public final void updateColors() {
        gv3 gv3Var = this.d;
        if (gv3Var != null) {
            try {
                int v0 = etb.v0(etb.G6, this.a);
                if (v0 != this.b) {
                    this.b = v0;
                    gv3Var.setCursorColor(v0);
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    public void a(boolean z) {
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }

    public void setText(CharSequence charSequence) {
        this.c = true;
        gv3 gv3Var = this.d;
        gv3Var.setText(charSequence);
        gv3Var.setSelection(gv3Var.getText().length());
        this.c = false;
    }
}
