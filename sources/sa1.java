// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sa1 extends FrameLayout implements bwb {
    public final b39 a;
    public final u39 b;
    public TLRPC.Chat c;

    public sa1(Context context) {
        super(context);
        String M0 = jh6.M0(2131743013, null);
        u39 u39Var = new u39(context);
        this.b = u39Var;
        int ceil = (int) Math.ceil(u39Var.getPaint().measureText(M0));
        b39 b39Var = new b39(context, null);
        this.a = b39Var;
        b39Var.N0 = true;
        b39Var.F0 = true;
        b39Var.setPadding(jh6.a0 ? am.M(44.0f) + ceil : 0, 0, jh6.a0 ? 0 : am.M(44.0f) + ceil, 0);
        int i = -am.M(4.0f);
        b39Var.b0 = 0;
        b39Var.c0 = i;
        addView(b39Var, b1f.c(-1.0f, -1));
        u39Var.setText(M0);
        u39Var.setTextSize(1, 14.0f);
        hxb.X(u39Var, jwb.Hi, null);
        u39Var.setProgressColor(jwb.x0(null, jwb.Ci, false));
        int i2 = jwb.Wl;
        int x0 = jwb.x0(null, i2, false);
        jwb.x0(null, jwb.Fi, false);
        u39Var.setBackground(awb.e(x0, 16.0f));
        Drawable background = u39Var.getBackground();
        dxb M = hxb.M(i2);
        u39Var.setBackground(background);
        hxb.j(u39Var, background, M, null, null);
        u39Var.setPadding(am.M(14.0f), 0, am.M(14.0f), 0);
        addView(u39Var, b1f.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override // bwb
    public final void updateColors() {
        try {
            this.b.setProgressColor(jwb.x0(null, jwb.Ci, false));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
