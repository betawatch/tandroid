package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        bs2 b = cs2.b(izg.class);
        b.a(ci3.b(do7.class));
        b.f = jbi.r;
        cs2 b2 = b.b();
        bs2 b3 = cs2.b(jtg.class);
        b3.a(ci3.b(izg.class));
        b3.a(ci3.b(x84.class));
        b3.f = wki.s;
        cs2 b4 = b3.b();
        bs2 b5 = cs2.b(iq7.class);
        b5.e = true;
        b5.a(new ci3(1, 1, jtg.class));
        b5.f = ll2.w;
        cs2 b6 = b5.b();
        eig eigVar = nig.f;
        Object[] objArr = {b2, b4, b6};
        u7i.b(3, objArr);
        return new hlg(3, objArr);
    }
}
