// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class ax3 extends FrameLayout implements xxb {
    public boolean E;
    public final ayb a;
    public int b;
    public boolean c;
    public final zw3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final fm w;
    public int x;
    public final io y;

    public ax3(Context context, String str, boolean z, boolean z2, int i, ayb aybVar) {
        super(context);
        this.h = -1;
        this.w = new fm(this);
        byte b = 1;
        io ioVar = new io(false, true, true);
        this.y = ioVar;
        ioVar.n(0.2f, 160L, f73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.b = 5;
        this.e = i;
        zw3 zw3Var = new zw3(this, context, aybVar, i, aybVar, z2);
        this.d = zw3Var;
        ioVar.setCallback(zw3Var);
        zw3Var.setTextSize(1, 17.0f);
        gzb.D(zw3Var, eyb.B6, aybVar);
        int i2 = eyb.A6;
        gzb.X(zw3Var, i2, aybVar);
        zw3Var.setBackground(null);
        if (z) {
            zw3Var.setMaxLines(5);
            zw3Var.setSingleLine(false);
        } else {
            zw3Var.setMaxLines(1);
            zw3Var.setSingleLine(true);
        }
        zw3Var.setPadding(bm.M(21.0f), bm.M(15.0f), bm.M((i > 0 ? 42 : 0) + 21), bm.M(15.0f));
        zw3Var.setGravity((ii6.a0 ? 5 : 3) | 48);
        zw3Var.setInputType((z ? 131072 : 0) | 573441);
        zw3Var.setRawInputType((z ? 131072 : 0) | 573441);
        zw3Var.setHint(str);
        this.a = aybVar;
        int u0 = eyb.u0(i2, aybVar);
        this.b = u0;
        zw3Var.setCursorColor(u0);
        zw3Var.setCursorSize(bm.M(19.0f));
        zw3Var.setCursorWidth(1.5f);
        zw3Var.addTextChangedListener(new aj(this, i, z));
        zw3Var.setOnFocusChangeListener(new ow3(this, b));
        addView(zw3Var, j3f.e(-1, -1, 48));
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
        zw3 zw3Var = this.d;
        zw3Var.setImeOptions(6);
        zw3Var.setOnEditorActionListener(new cz1(runnable, (byte) 2));
    }

    public CharSequence getText() {
        return this.d.getText();
    }

    public TLRPC.TL_textWithEntities getTextWithEntities() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {getText()};
        tL_textWithEntities.entities = qy6.d0(glc.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawLine(ii6.a0 ? 0.0f : bm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ii6.a0 ? bm.M(22.0f) : 0), getMeasuredHeight() - 1, eyb.h0);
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
        CharSequence h0 = bb7.h0(tL_textWithEntities, false);
        zw3 zw3Var = this.d;
        zw3Var.setText(h0);
        zw3Var.setSelection(zw3Var.getText().length());
        this.c = false;
    }

    @Override // xxb
    public final void updateColors() {
        zw3 zw3Var = this.d;
        if (zw3Var != null) {
            try {
                int u0 = eyb.u0(eyb.A6, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    zw3Var.setCursorColor(u0);
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    public void a(boolean z) {
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }

    public void setText(CharSequence charSequence) {
        this.c = true;
        zw3 zw3Var = this.d;
        zw3Var.setText(charSequence);
        zw3Var.setSelection(zw3Var.getText().length());
        this.c = false;
    }
}
