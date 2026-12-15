package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(r8e.class);
        b.a(lh3.b(wm7.class));
        b.f = oef.r;
        qs2 b2 = b.b();
        ps2 b3 = qs2.b(r2e.class);
        b3.a(lh3.b(r8e.class));
        b3.a(lh3.b(m84.class));
        b3.f = ukf.s;
        qs2 b4 = b3.b();
        ps2 b5 = qs2.b(zo7.class);
        b5.e = true;
        b5.a(new lh3(1, 1, r2e.class));
        b5.f = ktf.s;
        qs2 b6 = b5.b();
        mrd mrdVar = xrd.f;
        Object[] objArr = {b2, b4, b6};
        ggf.a(3, objArr);
        return new pud(3, objArr);
    }
}
