package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        kr2 b = lr2.b(k1e.class);
        b.a(zf3.b(ni7.class));
        b.f = i7f.r;
        lr2 b2 = b.b();
        kr2 b3 = lr2.b(kvd.class);
        b3.a(zf3.b(k1e.class));
        b3.a(zf3.b(u64.class));
        b3.f = odf.s;
        lr2 b4 = b3.b();
        kr2 b5 = lr2.b(vk7.class);
        b5.e = true;
        b5.a(new zf3(1, 1, kvd.class));
        b5.f = dmf.s;
        lr2 b6 = b5.b();
        ekd ekdVar = pkd.f;
        Object[] objArr = {b2, b4, b6};
        s8f.a(3, objArr);
        return new hnd(3, objArr);
    }
}
