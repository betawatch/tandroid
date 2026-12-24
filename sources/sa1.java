// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class sa1 extends FrameLayout implements h0c {
    public final d69 a;
    public final w69 b;
    public TLRPC.Chat c;

    public sa1(Context context) {
        super(context);
        String M0 = wi6.M0(2131742915, null);
        w69 w69Var = new w69(context);
        this.b = w69Var;
        int ceil = (int) Math.ceil(w69Var.getPaint().measureText(M0));
        d69 d69Var = new d69(context, null);
        this.a = d69Var;
        d69Var.N0 = true;
        d69Var.F0 = true;
        d69Var.setPadding(wi6.a0 ? bm.M(44.0f) + ceil : 0, 0, wi6.a0 ? 0 : bm.M(44.0f) + ceil, 0);
        int i = -bm.M(4.0f);
        d69Var.b0 = 0;
        d69Var.c0 = i;
        addView(d69Var, n6f.c(-1.0f, -1));
        w69Var.setText(M0);
        w69Var.setTextSize(1, 14.0f);
        r1c.X(w69Var, p0c.Bi, null);
        w69Var.setProgressColor(p0c.v0(null, p0c.wi, false));
        int i2 = p0c.Ql;
        int v0 = p0c.v0(null, i2, false);
        p0c.v0(null, p0c.zi, false);
        w69Var.setBackground(g0c.e(v0, 16.0f));
        Drawable background = w69Var.getBackground();
        n1c M = r1c.M(i2);
        w69Var.setBackground(background);
        r1c.j(w69Var, background, M, null, null);
        w69Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        addView(w69Var, n6f.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override // h0c
    public final void updateColors() {
        try {
            this.b.setProgressColor(p0c.v0(null, p0c.wi, false));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
