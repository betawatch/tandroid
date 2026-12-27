// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ec1 extends FrameLayout implements ypd {
    public final qb9 a;
    public final ic9 b;
    public TLRPC.Chat c;

    public ec1(Context context) {
        super(context);
        String M0 = oo6.M0(2131742887, null);
        ic9 ic9Var = new ic9(context);
        this.b = ic9Var;
        int ceil = (int) Math.ceil(ic9Var.getPaint().measureText(M0));
        qb9 qb9Var = new qb9(context, null);
        this.a = qb9Var;
        qb9Var.Q0 = true;
        qb9Var.I0 = true;
        qb9Var.setPadding(oo6.a0 ? an.M(44.0f) + ceil : 0, 0, oo6.a0 ? 0 : an.M(44.0f) + ceil, 0);
        int i = -an.M(4.0f);
        qb9Var.e0 = 0;
        qb9Var.f0 = i;
        addView(qb9Var, hyg.c(-1.0f, -1));
        ic9Var.setText(M0);
        ic9Var.setTextSize(1, 14.0f);
        hrd.X(ic9Var, fqd.Bi, null);
        ic9Var.setProgressColor(fqd.v0(null, fqd.wi, false));
        int i2 = fqd.Ql;
        int v0 = fqd.v0(null, i2, false);
        fqd.v0(null, fqd.zi, false);
        ic9Var.setBackground(xpd.e(v0, 16.0f));
        Drawable background = ic9Var.getBackground();
        drd M = hrd.M(i2);
        ic9Var.setBackground(background);
        hrd.j(ic9Var, background, M, null, null);
        ic9Var.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
        addView(ic9Var, hyg.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override // ypd
    public final void updateColors() {
        try {
            this.b.setProgressColor(fqd.v0(null, fqd.wi, false));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
