// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lmb extends vj5 {
    public final ao r;

    public lmb(Context context, nvb nvbVar) {
        super(context, nvbVar);
        ao aoVar = new ao(context, true, true, true);
        this.r = aoVar;
        aoVar.b(0.45f, 240L, n63.h);
        aoVar.setGravity(fg6.a0 ? 3 : 5);
        aoVar.setTextSize(ul.M(15.0f));
        aoVar.setTypeface(ul.o());
        qwb.U(aoVar, svb.L6, nvbVar);
        addView(aoVar, n0f.d(-2, 24.0f, (fg6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        qwb.h(svb.h5, nvbVar, this);
    }
}
