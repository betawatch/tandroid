package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ur2 b = vr2.b(s4e.class);
        b.a(pg3.b(ok7.class));
        b.f = qaf.r;
        vr2 b2 = b.b();
        ur2 b3 = vr2.b(tyd.class);
        b3.a(pg3.b(s4e.class));
        b3.a(pg3.b(r74.class));
        b3.f = wgf.s;
        vr2 b4 = b3.b();
        ur2 b5 = vr2.b(rm7.class);
        b5.e = true;
        b5.a(new pg3(1, 1, tyd.class));
        b5.f = lpf.s;
        vr2 b6 = b5.b();
        nnd nndVar = ynd.f;
        Object[] objArr = {b2, b4, b6};
        ccf.a(3, objArr);
        return new rqd(3, objArr);
    }
}
