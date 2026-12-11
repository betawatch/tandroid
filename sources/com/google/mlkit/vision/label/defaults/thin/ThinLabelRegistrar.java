package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ds2 b = es2.b(z6e.class);
        b.a(zg3.b(zl7.class));
        b.f = wcf.r;
        es2 b2 = b.b();
        ds2 b3 = es2.b(z0e.class);
        b3.a(zg3.b(z6e.class));
        b3.a(zg3.b(y74.class));
        b3.f = cjf.s;
        es2 b4 = b3.b();
        ds2 b5 = es2.b(do7.class);
        b5.e = true;
        b5.a(new zg3(1, 1, z0e.class));
        b5.f = rrf.s;
        es2 b6 = b5.b();
        upd updVar = fqd.f;
        Object[] objArr = {b2, b4, b6};
        mef.a(3, objArr);
        return new ysd(3, objArr);
    }
}
