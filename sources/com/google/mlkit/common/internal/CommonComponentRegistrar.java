package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        nq2 b = oq2.b(zh7.class);
        b.a(ze3.b(rh7.class));
        b.f = new pcd((byte) 0);
        oq2 b2 = b.b();
        nq2 b3 = oq2.b(th7.class);
        b3.f = new bjd((byte) 0);
        oq2 b4 = b3.b();
        nq2 b5 = oq2.b(gc9.class);
        b5.a(new ze3(2, 0, fc9.class));
        b5.f = new pcd((byte) 1);
        oq2 b6 = b5.b();
        nq2 b7 = oq2.b(z54.class);
        b7.a(new ze3(1, 1, th7.class));
        b7.f = new hgd();
        oq2 b8 = b7.b();
        nq2 b9 = oq2.b(xi2.class);
        b9.f = new bjd((byte) 1);
        oq2 b10 = b9.b();
        nq2 b11 = oq2.b(zj2.class);
        b11.a(ze3.b(xi2.class));
        b11.f = new xjd();
        oq2 b12 = b11.b();
        nq2 b13 = oq2.b(pde.class);
        b13.a(ze3.b(rh7.class));
        b13.f = new vdd((byte) 2);
        oq2 b14 = b13.b();
        nq2 b15 = oq2.b(fc9.class);
        b15.e = true;
        b15.a(new ze3(1, 1, pde.class));
        b15.f = new fcd();
        oq2 b16 = b15.b();
        rdd rddVar = hed.n;
        Object[] objArr = {xla.b, b2, b4, b6, b8, b10, b12, b14, b16};
        y6f.a(9, objArr);
        return new rfd(9, objArr);
    }
}
