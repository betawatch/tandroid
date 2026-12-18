package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ut2 b = vt2.b(lje.class);
        b.a(ak3.b(ts7.class));
        b.f = pvf.r;
        vt2 b2 = b.b();
        ut2 b3 = vt2.b(kde.class);
        b3.a(ak3.b(lje.class));
        b3.a(ak3.b(mb4.class));
        b3.f = c5g.s;
        vt2 b4 = b3.b();
        ut2 b5 = vt2.b(av7.class);
        b5.e = true;
        b5.a(new ak3(1, 1, kde.class));
        b5.f = en2.w;
        vt2 b6 = b5.b();
        h2e h2eVar = q2e.f;
        Object[] objArr = {b2, b4, b6};
        nrf.a(3, objArr);
        return new j5e(3, objArr);
    }
}
