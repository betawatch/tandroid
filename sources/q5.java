// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class q5 extends nz0 {
    public final List R1;
    public final tw4 S1;
    public jgf T1;

    public q5(Context context, ave aveVar, tw4 tw4Var, List list) {
        super(context, null, false, false, 2, aveVar);
        this.S1 = tw4Var;
        this.R1 = list;
        this.t1 = 0.2f;
        this.E1 = false;
        this.D1 = pm.M(12.0f);
        this.n1.setTitle(F0());
        D();
        this.m1.setPadding(this.v0, pm.M(9.0f), this.v0, pm.M(64.0f));
        this.m1.setOnItemClickListener(new n5((byte) 0));
        this.m1.setOverScrollMode(2);
        e61 e61Var = new e61(aveVar, context, true);
        e61Var.setOnClickListener(new j1(this, (byte) 2));
        e61Var.i(md6.M0(2131747363, null), false, true);
        FrameLayout.LayoutParams d = f2i.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(e61Var, d);
        this.T1.O(false);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 3), this.K0);
        this.T1 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        List list = this.R1;
        if (list == null) {
            return null;
        }
        return md6.G(list.size(), "Gift2AuctionsAcquiredGifts", new Object[0]);
    }
}
