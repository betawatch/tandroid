package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ns2 b = os2.b(nce.class);
        b.a(ih3.b(eo7.class));
        b.f = kif.r;
        os2 b2 = b.b();
        ns2 b3 = os2.b(o6e.class);
        b3.a(ih3.b(nce.class));
        b3.a(ih3.b(m84.class));
        b3.f = qof.s;
        os2 b4 = b3.b();
        ns2 b5 = os2.b(hq7.class);
        b5.e = true;
        b5.a(new ih3(1, 1, o6e.class));
        b5.f = gxf.s;
        os2 b6 = b5.b();
        ivd ivdVar = tvd.f;
        Object[] objArr = {b2, b4, b6};
        zjf.a(3, objArr);
        return new myd(3, objArr);
    }
}
