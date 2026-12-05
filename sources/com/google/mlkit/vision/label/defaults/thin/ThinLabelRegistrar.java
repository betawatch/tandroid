package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        vr2 b = wr2.b(i6e.class);
        b.a(pg3.b(al7.class));
        b.f = fcf.r;
        wr2 b2 = b.b();
        vr2 b3 = wr2.b(j0e.class);
        b3.a(pg3.b(i6e.class));
        b3.a(pg3.b(r74.class));
        b3.f = lif.s;
        wr2 b4 = b3.b();
        vr2 b5 = wr2.b(dn7.class);
        b5.e = true;
        b5.a(new pg3(1, 1, j0e.class));
        b5.f = arf.s;
        wr2 b6 = b5.b();
        dpd dpdVar = opd.f;
        Object[] objArr = {b2, b4, b6};
        udf.a(3, objArr);
        return new hsd(3, objArr);
    }
}
