package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(en7.class);
        b.a(lh3.b(wm7.class));
        b.f = new jkd((byte) 0);
        qs2 b2 = b.b();
        ps2 b3 = qs2.b(ym7.class);
        b3.f = new vqd((byte) 0);
        qs2 b4 = b3.b();
        ps2 b5 = qs2.b(ui9.class);
        b5.a(new lh3(2, 0, ti9.class));
        b5.f = new jkd((byte) 1);
        qs2 b6 = b5.b();
        ps2 b7 = qs2.b(m84.class);
        b7.a(new lh3(1, 1, ym7.class));
        b7.f = new bod();
        qs2 b8 = b7.b();
        ps2 b9 = qs2.b(zk2.class);
        b9.f = new vqd((byte) 1);
        qs2 b10 = b9.b();
        ps2 b11 = qs2.b(bm2.class);
        b11.a(lh3.b(zk2.class));
        b11.f = new rrd();
        qs2 b12 = b11.b();
        ps2 b13 = qs2.b(kle.class);
        b13.a(lh3.b(wm7.class));
        b13.f = new pld((byte) 2);
        qs2 b14 = b13.b();
        ps2 b15 = qs2.b(ti9.class);
        b15.e = true;
        b15.a(new lh3(1, 1, kle.class));
        b15.f = new zjd();
        qs2 b16 = b15.b();
        lld lldVar = bmd.n;
        Object[] objArr = {ssa.b, b2, b4, b6, b8, b10, b12, b14, b16};
        zef.a(9, objArr);
        return new lnd(9, objArr);
    }
}
