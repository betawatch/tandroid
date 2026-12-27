// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pxb extends mr5 {
    public final ip r;

    public pxb(Context context, bqd bqdVar) {
        super(context, bqdVar);
        ip ipVar = new ip(context, true, true, true);
        this.r = ipVar;
        ipVar.b(0.45f, 240L, c93.h);
        ipVar.setGravity(oo6.a0 ? 3 : 5);
        ipVar.setTextSize(an.M(15.0f));
        ipVar.setTypeface(an.o());
        hrd.U(ipVar, fqd.F6, bqdVar);
        addView(ipVar, hyg.d(-2, 24.0f, (oo6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        hrd.h(fqd.b5, bqdVar, this);
    }
}
