package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(d9e.class);
        b.a(lh3.b(an7.class));
        b.f = aff.r;
        qs2 b2 = b.b();
        ps2 b3 = qs2.b(d3e.class);
        b3.a(lh3.b(d9e.class));
        b3.a(lh3.b(p84.class));
        b3.f = glf.s;
        qs2 b4 = b3.b();
        ps2 b5 = qs2.b(dp7.class);
        b5.e = true;
        b5.a(new lh3(1, 1, d3e.class));
        b5.f = wtf.s;
        qs2 b6 = b5.b();
        yrd yrdVar = jsd.f;
        Object[] objArr = {b2, b4, b6};
        sgf.a(3, objArr);
        return new bvd(3, objArr);
    }
}
