package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(b9e.class);
        b.a(lh3.b(zm7.class));
        b.f = yef.r;
        qs2 b2 = b.b();
        ps2 b3 = qs2.b(b3e.class);
        b3.a(lh3.b(b9e.class));
        b3.a(lh3.b(o84.class));
        b3.f = elf.s;
        qs2 b4 = b3.b();
        ps2 b5 = qs2.b(cp7.class);
        b5.e = true;
        b5.a(new lh3(1, 1, b3e.class));
        b5.f = utf.s;
        qs2 b6 = b5.b();
        wrd wrdVar = hsd.f;
        Object[] objArr = {b2, b4, b6};
        qgf.a(3, objArr);
        return new zud(3, objArr);
    }
}
