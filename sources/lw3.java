// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class lw3 extends FrameLayout implements fwb {
    public boolean E;
    public final iwb a;
    public int b;
    public boolean c;
    public final kw3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final fm w;
    public int x;
    public final ho y;

    public lw3(Context context, String str, boolean z, boolean z2, int i, iwb iwbVar) {
        super(context);
        this.h = -1;
        this.w = new fm(this);
        byte b = 1;
        ho hoVar = new ho(false, true, true);
        this.y = hoVar;
        hoVar.n(0.2f, 160L, t63.h);
        hoVar.w(bm.M(15.33f));
        hoVar.b = 5;
        this.e = i;
        kw3 kw3Var = new kw3(this, context, iwbVar, i, iwbVar, z2);
        this.d = kw3Var;
        hoVar.setCallback(kw3Var);
        kw3Var.setTextSize(1, 17.0f);
        lxb.D(kw3Var, nwb.H6, iwbVar);
        int i2 = nwb.G6;
        lxb.X(kw3Var, i2, iwbVar);
        kw3Var.setBackground(null);
        if (z) {
            kw3Var.setMaxLines(5);
            kw3Var.setSingleLine(false);
        } else {
            kw3Var.setMaxLines(1);
            kw3Var.setSingleLine(true);
        }
        kw3Var.setPadding(bm.M(21.0f), bm.M(15.0f), bm.M((i > 0 ? 42 : 0) + 21), bm.M(15.0f));
        kw3Var.setGravity((kh6.a0 ? 5 : 3) | 48);
        kw3Var.setInputType((z ? 131072 : 0) | 573441);
        kw3Var.setRawInputType((z ? 131072 : 0) | 573441);
        kw3Var.setHint(str);
        this.a = iwbVar;
        int w0 = nwb.w0(i2, iwbVar);
        this.b = w0;
        kw3Var.setCursorColor(w0);
        kw3Var.setCursorSize(bm.M(19.0f));
        kw3Var.setCursorWidth(1.5f);
        kw3Var.addTextChangedListener(new aj(this, i, z));
        kw3Var.setOnFocusChangeListener(new zv3(this, b));
        addView(kw3Var, k1f.e(-1, -1, 48));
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
        tL_textWithEntities.entities = dy6.d0(njc.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawLine(kh6.a0 ? 0.0f : bm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (kh6.a0 ? bm.M(22.0f) : 0), getMeasuredHeight() - 1, nwb.j0);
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
        CharSequence h0 = pa7.h0(tL_textWithEntities, false);
        kw3 kw3Var = this.d;
        kw3Var.setText(h0);
        kw3Var.setSelection(kw3Var.getText().length());
        this.c = false;
    }

    @Override // fwb
    public final void updateColors() {
        kw3 kw3Var = this.d;
        if (kw3Var != null) {
            try {
                int w0 = nwb.w0(nwb.G6, this.a);
                if (w0 != this.b) {
                    this.b = w0;
                    kw3Var.setCursorColor(w0);
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    public void a(boolean z) {
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }

    public void setText(CharSequence charSequence) {
        this.c = true;
        kw3 kw3Var = this.d;
        kw3Var.setText(charSequence);
        kw3Var.setSelection(kw3Var.getText().length());
        this.c = false;
    }
}
