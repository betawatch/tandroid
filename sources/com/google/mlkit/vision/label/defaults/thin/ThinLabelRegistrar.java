package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        es2 b = fs2.b(g7e.class);
        b.a(ah3.b(mm7.class));
        b.f = edf.r;
        fs2 b2 = b.b();
        es2 b3 = fs2.b(g1e.class);
        b3.a(ah3.b(g7e.class));
        b3.a(ah3.b(z74.class));
        b3.f = kjf.s;
        fs2 b4 = b3.b();
        es2 b5 = fs2.b(qo7.class);
        b5.e = true;
        b5.a(new ah3(1, 1, g1e.class));
        b5.f = zrf.s;
        fs2 b6 = b5.b();
        bqd bqdVar = mqd.f;
        Object[] objArr = {b2, b4, b6};
        uef.a(3, objArr);
        return new etd(3, objArr);
    }
}
