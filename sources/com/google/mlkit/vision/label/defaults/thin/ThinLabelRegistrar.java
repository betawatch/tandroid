package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        oq2 b = pq2.b(q2e.class);
        b.a(cf3.b(ui7.class));
        b.f = o8f.r;
        pq2 b2 = b.b();
        oq2 b3 = pq2.b(qwd.class);
        b3.a(cf3.b(q2e.class));
        b3.a(cf3.b(b64.class));
        b3.f = uef.s;
        pq2 b4 = b3.b();
        oq2 b5 = pq2.b(cl7.class);
        b5.e = true;
        b5.a(new cf3(1, 1, qwd.class));
        b5.f = jnf.s;
        pq2 b6 = b5.b();
        kld kldVar = vld.f;
        Object[] objArr = {b2, b4, b6};
        z9f.a(3, objArr);
        return new nod(3, objArr);
    }
}
