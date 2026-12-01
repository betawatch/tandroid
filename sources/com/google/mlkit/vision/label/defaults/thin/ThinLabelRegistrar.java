package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        hr2 b = ir2.b(t3e.class);
        b.a(wf3.b(vj7.class));
        b.f = r9f.r;
        ir2 b2 = b.b();
        hr2 b3 = ir2.b(uxd.class);
        b3.a(wf3.b(t3e.class));
        b3.a(wf3.b(w64.class));
        b3.f = xff.s;
        ir2 b4 = b3.b();
        hr2 b5 = ir2.b(cm7.class);
        b5.e = true;
        b5.a(new wf3(1, 1, uxd.class));
        b5.f = mof.s;
        ir2 b6 = b5.b();
        omd omdVar = zmd.f;
        Object[] objArr = {b2, b4, b6};
        dbf.a(3, objArr);
        return new spd(3, objArr);
    }
}
