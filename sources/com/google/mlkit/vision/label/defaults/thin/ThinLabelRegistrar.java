package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ns2 b = os2.b(nce.class);
        b.a(ih3.b(eo7.class));
        b.f = lif.r;
        os2 b2 = b.b();
        ns2 b3 = os2.b(o6e.class);
        b3.a(ih3.b(nce.class));
        b3.a(ih3.b(m84.class));
        b3.f = rof.s;
        os2 b4 = b3.b();
        ns2 b5 = os2.b(hq7.class);
        b5.e = true;
        b5.a(new ih3(1, 1, o6e.class));
        b5.f = gxf.s;
        os2 b6 = b5.b();
        ivd ivdVar = tvd.f;
        Object[] objArr = {b2, b4, b6};
        akf.a(3, objArr);
        return new myd(3, objArr);
    }
}
