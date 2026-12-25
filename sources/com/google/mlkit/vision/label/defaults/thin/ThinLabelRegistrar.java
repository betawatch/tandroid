package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        vu2 b = wu2.b(ske.class);
        b.a(dl3.b(rt7.class));
        b.f = twf.r;
        wu2 b2 = b.b();
        vu2 b3 = wu2.b(see.class);
        b3.a(dl3.b(ske.class));
        b3.a(dl3.b(qc4.class));
        b3.f = f6g.s;
        wu2 b4 = b3.b();
        vu2 b5 = wu2.b(xv7.class);
        b5.e = true;
        b5.a(new dl3(1, 1, see.class));
        b5.f = fo2.w;
        wu2 b6 = b5.b();
        m3e m3eVar = v3e.f;
        Object[] objArr = {b2, b4, b6};
        ssf.a(3, objArr);
        return new p6e(3, objArr);
    }
}
