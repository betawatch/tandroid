// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p5 extends e11 {
    public final List R1;
    public final c55 S1;
    public kce T1;

    public p5(Context context, bqd bqdVar, c55 c55Var, List list) {
        super(context, null, false, false, 2, bqdVar);
        this.S1 = c55Var;
        this.R1 = list;
        this.t1 = 0.2f;
        this.E1 = false;
        this.D1 = an.M(12.0f);
        this.n1.setTitle(F0());
        D();
        this.m1.setPadding(this.v0, an.M(9.0f), this.v0, an.M(64.0f));
        this.m1.setOnItemClickListener(new m5((byte) 0));
        this.m1.setOverScrollMode(2);
        y71 y71Var = new y71(bqdVar, context, true);
        y71Var.setOnClickListener(new j1(this, (byte) 2));
        y71Var.i(oo6.M0(2131747396, null), false, true);
        FrameLayout.LayoutParams d = hyg.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(y71Var, d);
        this.T1.O(false);
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 3), this.K0);
        this.T1 = kceVar;
        kceVar.r = false;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        List list = this.R1;
        if (list == null) {
            return null;
        }
        return oo6.G(list.size(), "Gift2AuctionsAcquiredGifts", new Object[0]);
    }
}
