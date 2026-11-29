// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class iv3 extends FrameLayout implements tqb {
    public boolean E;
    public final wqb a;
    public int b;
    public boolean c;
    public final hv3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final lm w;
    public int x;
    public final io y;

    public iv3(Context context, String str, boolean z, boolean z2, int i, wqb wqbVar) {
        super(context);
        this.h = -1;
        this.w = new lm(this);
        byte b = 1;
        io ioVar = new io(false, true, true);
        this.y = ioVar;
        ioVar.n(0.2f, 160L, r53.h);
        ioVar.w(hm.L(15.33f));
        ioVar.b = 5;
        this.e = i;
        hv3 hv3Var = new hv3(this, context, wqbVar, i, wqbVar, z2);
        this.d = hv3Var;
        ioVar.setCallback(hv3Var);
        hv3Var.setTextSize(1, 17.0f);
        asb.D(hv3Var, brb.H6, wqbVar);
        int i2 = brb.G6;
        asb.X(hv3Var, i2, wqbVar);
        hv3Var.setBackground(null);
        if (z) {
            hv3Var.setMaxLines(5);
            hv3Var.setSingleLine(false);
        } else {
            hv3Var.setMaxLines(1);
            hv3Var.setSingleLine(true);
        }
        hv3Var.setPadding(hm.L(21.0f), hm.L(15.0f), hm.L((i > 0 ? 42 : 0) + 21), hm.L(15.0f));
        hv3Var.setGravity((nd6.a0 ? 5 : 3) | 48);
        hv3Var.setInputType((z ? 131072 : 0) | 573441);
        hv3Var.setRawInputType((z ? 131072 : 0) | 573441);
        hv3Var.setHint(str);
        this.a = wqbVar;
        int v0 = brb.v0(i2, wqbVar);
        this.b = v0;
        hv3Var.setCursorColor(v0);
        hv3Var.setCursorSize(hm.L(19.0f));
        hv3Var.setCursorWidth(1.5f);
        hv3Var.addTextChangedListener(new gj(this, i, z));
        hv3Var.setOnFocusChangeListener(new wu3(this, b));
        addView(hv3Var, dve.e(-1, -1, 48));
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
        hv3 hv3Var = this.d;
        hv3Var.setImeOptions(6);
        hv3Var.setOnEditorActionListener(new vy1(runnable, (byte) 2));
    }

    public CharSequence getText() {
        return this.d.getText();
    }

    public TLRPC.TL_textWithEntities getTextWithEntities() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {getText()};
        tL_textWithEntities.entities = iu6.d0(aec.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawLine(nd6.a0 ? 0.0f : hm.L(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(22.0f) : 0), getMeasuredHeight() - 1, brb.j0);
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
        CharSequence h0 = s67.h0(tL_textWithEntities, false);
        hv3 hv3Var = this.d;
        hv3Var.setText(h0);
        hv3Var.setSelection(hv3Var.getText().length());
        this.c = false;
    }

    @Override // tqb
    public final void updateColors() {
        hv3 hv3Var = this.d;
        if (hv3Var != null) {
            try {
                int v0 = brb.v0(brb.G6, this.a);
                if (v0 != this.b) {
                    this.b = v0;
                    hv3Var.setCursorColor(v0);
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    public void a(boolean z) {
    }

    @Override // tqb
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
