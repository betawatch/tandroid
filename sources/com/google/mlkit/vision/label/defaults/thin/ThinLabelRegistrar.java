package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        lq2 b = mq2.b(w6h.class);
        b.a(kg3.b(xj7.class));
        b.f = wii.r;
        mq2 b2 = b.b();
        lq2 b3 = mq2.b(x0h.class);
        b3.a(kg3.b(w6h.class));
        b3.a(kg3.b(w64.class));
        b3.f = hsi.s;
        mq2 b4 = b3.b();
        lq2 b5 = mq2.b(cm7.class);
        b5.e = true;
        b5.a(new kg3(1, 1, x0h.class));
        b5.f = yj2.w;
        mq2 b6 = b5.b();
        upg upgVar = dqg.f;
        Object[] objArr = {b2, b4, b6};
        khi.a(3, objArr);
        return new wsg(3, objArr);
    }
}
