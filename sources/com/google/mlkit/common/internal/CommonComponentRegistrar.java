package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ds2 b = es2.b(hm7.class);
        b.a(zg3.b(zl7.class));
        b.f = new pid((byte) 0);
        es2 b2 = b.b();
        ds2 b3 = es2.b(bm7.class);
        b3.f = new dpd((byte) 0);
        es2 b4 = b3.b();
        ds2 b5 = es2.b(sh9.class);
        b5.a(new zg3(2, 0, rh9.class));
        b5.f = new pid((byte) 1);
        es2 b6 = b5.b();
        ds2 b7 = es2.b(y74.class);
        b7.a(new zg3(1, 1, bm7.class));
        b7.f = new imd();
        es2 b8 = b7.b();
        ds2 b9 = es2.b(nk2.class);
        b9.f = new dpd((byte) 1);
        es2 b10 = b9.b();
        ds2 b11 = es2.b(pl2.class);
        b11.a(zg3.b(nk2.class));
        b11.f = new zpd();
        es2 b12 = b11.b();
        ds2 b13 = es2.b(rje.class);
        b13.a(zg3.b(zl7.class));
        b13.f = new vjd((byte) 2);
        es2 b14 = b13.b();
        ds2 b15 = es2.b(rh9.class);
        b15.e = true;
        b15.a(new zg3(1, 1, rje.class));
        b15.f = new fid();
        es2 b16 = b15.b();
        rjd rjdVar = hkd.n;
        Object[] objArr = {jra.b, b2, b4, b6, b8, b10, b12, b14, b16};
        gdf.a(9, objArr);
        return new sld(9, objArr);
    }
}
