// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lc1 extends FrameLayout implements e8c {
    public final tc9 a;
    public final md9 b;
    public TLRPC.Chat c;

    public lc1(Context context) {
        super(context);
        String M0 = xo6.M0(2131742884, null);
        md9 md9Var = new md9(context);
        this.b = md9Var;
        int ceil = (int) Math.ceil(md9Var.getPaint().measureText(M0));
        tc9 tc9Var = new tc9(context, null);
        this.a = tc9Var;
        tc9Var.Q0 = true;
        tc9Var.I0 = true;
        tc9Var.setPadding(xo6.a0 ? cn.M(44.0f) + ceil : 0, 0, xo6.a0 ? 0 : cn.M(44.0f) + ceil, 0);
        int i = -cn.M(4.0f);
        tc9Var.e0 = 0;
        tc9Var.f0 = i;
        addView(tc9Var, mgf.c(-1.0f, -1));
        md9Var.setText(M0);
        md9Var.setTextSize(1, 14.0f);
        n9c.X(md9Var, l8c.Bi, null);
        md9Var.setProgressColor(l8c.v0(null, l8c.wi, false));
        int i2 = l8c.Ql;
        int v0 = l8c.v0(null, i2, false);
        l8c.v0(null, l8c.zi, false);
        md9Var.setBackground(d8c.e(v0, 16.0f));
        Drawable background = md9Var.getBackground();
        j9c M = n9c.M(i2);
        md9Var.setBackground(background);
        n9c.j(md9Var, background, M, null, null);
        md9Var.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        addView(md9Var, mgf.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override // e8c
    public final void updateColors() {
        try {
            this.b.setProgressColor(l8c.v0(null, l8c.wi, false));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
