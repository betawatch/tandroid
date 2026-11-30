package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        oq2 b = pq2.b(cj7.class);
        b.a(cf3.b(ui7.class));
        b.f = new hed((byte) 0);
        pq2 b2 = b.b();
        oq2 b3 = pq2.b(wi7.class);
        b3.f = new tkd((byte) 0);
        pq2 b4 = b3.b();
        oq2 b5 = pq2.b(nd9.class);
        b5.a(new cf3(2, 0, md9.class));
        b5.f = new hed((byte) 1);
        pq2 b6 = b5.b();
        oq2 b7 = pq2.b(b64.class);
        b7.a(new cf3(1, 1, wi7.class));
        b7.f = new zhd();
        pq2 b8 = b7.b();
        oq2 b9 = pq2.b(yi2.class);
        b9.f = new tkd((byte) 1);
        pq2 b10 = b9.b();
        oq2 b11 = pq2.b(ak2.class);
        b11.a(cf3.b(yi2.class));
        b11.f = new pld();
        pq2 b12 = b11.b();
        oq2 b13 = pq2.b(jfe.class);
        b13.a(cf3.b(ui7.class));
        b13.f = new nfd((byte) 2);
        pq2 b14 = b13.b();
        oq2 b15 = pq2.b(md9.class);
        b15.e = true;
        b15.a(new cf3(1, 1, jfe.class));
        b15.f = new xdd();
        pq2 b16 = b15.b();
        jfd jfdVar = zfd.n;
        Object[] objArr = {ena.b, b2, b4, b6, b8, b10, b12, b14, b16};
        t8f.a(9, objArr);
        return new jhd(9, objArr);
    }
}
