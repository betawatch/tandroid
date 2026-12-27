package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        pu2 b = qu2.b(h5g.class);
        b.a(xk3.b(bu7.class));
        b.f = ihh.r;
        qu2 b2 = b.b();
        pu2 b3 = qu2.b(hzf.class);
        b3.a(xk3.b(h5g.class));
        b3.a(xk3.b(lc4.class));
        b3.f = vqh.s;
        qu2 b4 = b3.b();
        pu2 b5 = qu2.b(hw7.class);
        b5.e = true;
        b5.a(new xk3(1, 1, hzf.class));
        b5.f = zn2.w;
        qu2 b6 = b5.b();
        cof cofVar = lof.f;
        Object[] objArr = {b2, b4, b6};
        kdh.a(3, objArr);
        return new frf(3, objArr);
    }
}
