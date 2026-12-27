package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ou2 b = pu2.b(vt7.class);
        b.a(wk3.b(nt7.class));
        b.f = new mme((byte) 1);
        pu2 b2 = b.b();
        ou2 b3 = pu2.b(pt7.class);
        b3.f = new rdf((byte) 1);
        pu2 b4 = b3.b();
        ou2 b5 = pu2.b(jq9.class);
        b5.a(new wk3(2, 0, iq9.class));
        b5.f = new mme((byte) 2);
        pu2 b6 = b5.b();
        ou2 b7 = pu2.b(kc4.class);
        b7.a(new wk3(1, 1, pt7.class));
        b7.f = new d7f();
        pu2 b8 = b7.b();
        ou2 b9 = pu2.b(wm2.class);
        b9.f = new rdf((byte) 2);
        pu2 b10 = b9.b();
        ou2 b11 = pu2.b(yn2.class);
        b11.a(wk3.b(wm2.class));
        b11.f = new bef((byte) 2);
        pu2 b12 = b11.b();
        ou2 b13 = pu2.b(jgg.class);
        b13.a(wk3.b(nt7.class));
        b13.f = new b6f((byte) 3);
        pu2 b14 = b13.b();
        ou2 b15 = pu2.b(iq9.class);
        b15.e = true;
        b15.a(new wk3(1, 1, jgg.class));
        b15.f = new gff();
        pu2 b16 = b15.b();
        qgf qgfVar = ehf.n;
        Object[] objArr = {y0b.b, b2, b4, b6, b8, b10, b12, b14, b16};
        cbh.a(9, objArr);
        return new oif(9, objArr);
    }
}
