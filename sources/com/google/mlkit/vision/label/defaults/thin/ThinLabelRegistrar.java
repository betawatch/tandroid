package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        xu2 b = yu2.b(bme.class);
        b.a(fl3.b(fu7.class));
        b.f = cyf.r;
        yu2 b2 = b.b();
        xu2 b3 = yu2.b(bge.class);
        b3.a(fl3.b(bme.class));
        b3.a(fl3.b(sc4.class));
        b3.f = o7g.s;
        yu2 b4 = b3.b();
        xu2 b5 = yu2.b(lw7.class);
        b5.e = true;
        b5.a(new fl3(1, 1, bge.class));
        b5.f = ho2.w;
        yu2 b6 = b5.b();
        v4e v4eVar = e5e.f;
        Object[] objArr = {b2, b4, b6};
        auf.a(3, objArr);
        return new y7e(3, objArr);
    }
}
