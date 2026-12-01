package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        hr2 b = ir2.b(s3e.class);
        b.a(wf3.b(vj7.class));
        b.f = q9f.r;
        ir2 b2 = b.b();
        hr2 b3 = ir2.b(txd.class);
        b3.a(wf3.b(s3e.class));
        b3.a(wf3.b(x64.class));
        b3.f = wff.s;
        ir2 b4 = b3.b();
        hr2 b5 = ir2.b(cm7.class);
        b5.e = true;
        b5.a(new wf3(1, 1, txd.class));
        b5.f = lof.s;
        ir2 b6 = b5.b();
        nmd nmdVar = ymd.f;
        Object[] objArr = {b2, b4, b6};
        cbf.a(3, objArr);
        return new rpd(3, objArr);
    }
}
