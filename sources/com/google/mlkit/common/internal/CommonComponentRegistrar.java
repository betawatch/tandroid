package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ns2 b = os2.b(mo7.class);
        b.a(ih3.b(eo7.class));
        b.f = new eod((byte) 0);
        os2 b2 = b.b();
        ns2 b3 = os2.b(go7.class);
        b3.f = new rud((byte) 0);
        os2 b4 = b3.b();
        ns2 b5 = os2.b(vk9.class);
        b5.a(new ih3(2, 0, uk9.class));
        b5.f = new eod((byte) 1);
        os2 b6 = b5.b();
        ns2 b7 = os2.b(m84.class);
        b7.a(new ih3(1, 1, go7.class));
        b7.f = new wrd();
        os2 b8 = b7.b();
        ns2 b9 = os2.b(zk2.class);
        b9.f = new rud((byte) 1);
        os2 b10 = b9.b();
        ns2 b11 = os2.b(bm2.class);
        b11.a(ih3.b(zk2.class));
        b11.f = new nvd();
        os2 b12 = b11.b();
        ns2 b13 = os2.b(gpe.class);
        b13.a(ih3.b(eo7.class));
        b13.f = new kpd((byte) 2);
        os2 b14 = b13.b();
        ns2 b15 = os2.b(uk9.class);
        b15.e = true;
        b15.a(new ih3(1, 1, gpe.class));
        b15.f = new und();
        os2 b16 = b15.b();
        gpd gpdVar = wpd.n;
        Object[] objArr = {pua.b, b2, b4, b6, b8, b10, b12, b14, b16};
        uif.a(9, objArr);
        return new grd(9, objArr);
    }
}
