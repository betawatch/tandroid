// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class iv3 extends FrameLayout implements vsb {
    public boolean E;
    public final ysb a;
    public int b;
    public boolean c;
    public final hv3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final kl w;
    public int x;
    public final gn y;

    public iv3(Context context, String str, boolean z, boolean z2, int i, ysb ysbVar) {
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
        hv3 hv3Var = new hv3(this, context, ysbVar, i, ysbVar, z2);
        this.d = hv3Var;
        gnVar.setCallback(hv3Var);
        hv3Var.setTextSize(1, 17.0f);
        aub.D(hv3Var, ctb.H6, ysbVar);
        int i2 = ctb.G6;
        aub.X(hv3Var, i2, ysbVar);
        hv3Var.setBackground(null);
        if (z) {
            hv3Var.setMaxLines(5);
            hv3Var.setSingleLine(false);
        } else {
            hv3Var.setMaxLines(1);
            hv3Var.setSingleLine(true);
        }
        hv3Var.setPadding(gl.M(21.0f), gl.M(15.0f), gl.M((i > 0 ? 42 : 0) + 21), gl.M(15.0f));
        hv3Var.setGravity((ve6.a0 ? 5 : 3) | 48);
        hv3Var.setInputType((z ? 131072 : 0) | 573441);
        hv3Var.setRawInputType((z ? 131072 : 0) | 573441);
        hv3Var.setHint(str);
        this.a = ysbVar;
        int v0 = ctb.v0(i2, ysbVar);
        this.b = v0;
        hv3Var.setCursorColor(v0);
        hv3Var.setCursorSize(gl.M(19.0f));
        hv3Var.setCursorWidth(1.5f);
        hv3Var.addTextChangedListener(new fi(this, i, z));
        hv3Var.setOnFocusChangeListener(new wu3(this, b));
        addView(hv3Var, uxe.e(-1, -1, 48));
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
        tL_textWithEntities.entities = ov6.d0(bgc.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawLine(ve6.a0 ? 0.0f : gl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ve6.a0 ? gl.M(22.0f) : 0), getMeasuredHeight() - 1, ctb.j0);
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
        CharSequence h0 = a87.h0(tL_textWithEntities, false);
        hv3 hv3Var = this.d;
        hv3Var.setText(h0);
        hv3Var.setSelection(hv3Var.getText().length());
        this.c = false;
    }

    @Override // vsb
    public final void updateColors() {
        hv3 hv3Var = this.d;
        if (hv3Var != null) {
            try {
                int v0 = ctb.v0(ctb.G6, this.a);
                if (v0 != this.b) {
                    this.b = v0;
                    hv3Var.setCursorColor(v0);
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    public void a(boolean z) {
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }

    public void setText(CharSequence charSequence) {
        this.c = true;
        hv3 hv3Var = this.d;
        hv3Var.setText(charSequence);
        hv3Var.setSelection(hv3Var.getText().length());
        this.c = false;
    }
}
