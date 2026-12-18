// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mb1 extends FrameLayout implements c6c {
    public final cb9 a;
    public final ub9 b;
    public TLRPC.Chat c;

    public mb1(Context context) {
        super(context);
        String M0 = on6.M0(2131742960, null);
        ub9 ub9Var = new ub9(context);
        this.b = ub9Var;
        int ceil = (int) Math.ceil(ub9Var.getPaint().measureText(M0));
        cb9 cb9Var = new cb9(context, null);
        this.a = cb9Var;
        cb9Var.Q0 = true;
        cb9Var.I0 = true;
        cb9Var.setPadding(on6.a0 ? cm.M(44.0f) + ceil : 0, 0, on6.a0 ? 0 : cm.M(44.0f) + ceil, 0);
        int i = -cm.M(4.0f);
        cb9Var.e0 = 0;
        cb9Var.f0 = i;
        addView(cb9Var, zdf.c(-1.0f, -1));
        ub9Var.setText(M0);
        ub9Var.setTextSize(1, 14.0f);
        m7c.X(ub9Var, j6c.Bi, null);
        ub9Var.setProgressColor(j6c.v0(null, j6c.wi, false));
        int i2 = j6c.Ql;
        int v0 = j6c.v0(null, i2, false);
        j6c.v0(null, j6c.zi, false);
        ub9Var.setBackground(b6c.e(v0, 16.0f));
        Drawable background = ub9Var.getBackground();
        i7c M = m7c.M(i2);
        ub9Var.setBackground(background);
        m7c.j(ub9Var, background, M, null, null);
        ub9Var.setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
        addView(ub9Var, zdf.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override // c6c
    public final void updateColors() {
        try {
            this.b.setProgressColor(j6c.v0(null, j6c.wi, false));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
