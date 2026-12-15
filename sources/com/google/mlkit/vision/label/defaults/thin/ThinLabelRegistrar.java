package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(f9e.class);
        b.a(lh3.b(cn7.class));
        b.f = cff.r;
        qs2 b2 = b.b();
        ps2 b3 = qs2.b(f3e.class);
        b3.a(lh3.b(f9e.class));
        b3.a(lh3.b(p84.class));
        b3.f = ilf.s;
        qs2 b4 = b3.b();
        ps2 b5 = qs2.b(fp7.class);
        b5.e = true;
        b5.a(new lh3(1, 1, f3e.class));
        b5.f = ytf.s;
        qs2 b6 = b5.b();
        asd asdVar = lsd.f;
        Object[] objArr = {b2, b4, b6};
        ugf.a(3, objArr);
        return new dvd(3, objArr);
    }
}
