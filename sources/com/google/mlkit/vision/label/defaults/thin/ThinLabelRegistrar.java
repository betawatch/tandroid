package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        vr2 b = wr2.b(s4e.class);
        b.a(qg3.b(pk7.class));
        b.f = qaf.r;
        wr2 b2 = b.b();
        vr2 b3 = wr2.b(tyd.class);
        b3.a(qg3.b(s4e.class));
        b3.a(qg3.b(s74.class));
        b3.f = wgf.s;
        wr2 b4 = b3.b();
        vr2 b5 = wr2.b(sm7.class);
        b5.e = true;
        b5.a(new qg3(1, 1, tyd.class));
        b5.f = lpf.s;
        wr2 b6 = b5.b();
        nnd nndVar = ynd.f;
        Object[] objArr = {b2, b4, b6};
        ccf.a(3, objArr);
        return new rqd(3, objArr);
    }
}
