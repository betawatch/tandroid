package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        nq2 b = oq2.b(x0e.class);
        b.a(ze3.b(rh7.class));
        b.f = w6f.r;
        oq2 b2 = b.b();
        nq2 b3 = oq2.b(xud.class);
        b3.a(ze3.b(x0e.class));
        b3.a(ze3.b(z54.class));
        b3.f = cdf.s;
        oq2 b4 = b3.b();
        nq2 b5 = oq2.b(ak7.class);
        b5.e = true;
        b5.a(new ze3(1, 1, xud.class));
        b5.f = rlf.s;
        oq2 b6 = b5.b();
        sjd sjdVar = dkd.f;
        Object[] objArr = {b2, b4, b6};
        g8f.a(3, objArr);
        return new vmd(3, objArr);
    }
}
