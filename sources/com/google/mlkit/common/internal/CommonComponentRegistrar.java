package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(in7.class);
        b.a(lh3.b(an7.class));
        b.f = new ukd((byte) 0);
        qs2 b2 = b.b();
        ps2 b3 = qs2.b(cn7.class);
        b3.f = new hrd((byte) 0);
        qs2 b4 = b3.b();
        ps2 b5 = qs2.b(yi9.class);
        b5.a(new lh3(2, 0, xi9.class));
        b5.f = new ukd((byte) 1);
        qs2 b6 = b5.b();
        ps2 b7 = qs2.b(p84.class);
        b7.a(new lh3(1, 1, cn7.class));
        b7.f = new mod();
        qs2 b8 = b7.b();
        ps2 b9 = qs2.b(zk2.class);
        b9.f = new hrd((byte) 1);
        qs2 b10 = b9.b();
        ps2 b11 = qs2.b(bm2.class);
        b11.a(lh3.b(zk2.class));
        b11.f = new dsd();
        qs2 b12 = b11.b();
        ps2 b13 = qs2.b(wle.class);
        b13.a(lh3.b(an7.class));
        b13.f = new amd((byte) 2);
        qs2 b14 = b13.b();
        ps2 b15 = qs2.b(xi9.class);
        b15.e = true;
        b15.a(new lh3(1, 1, wle.class));
        b15.f = new kkd();
        qs2 b16 = b15.b();
        wld wldVar = mmd.n;
        Object[] objArr = {wsa.b, b2, b4, b6, b8, b10, b12, b14, b16};
        lff.a(9, objArr);
        return new wnd(9, objArr);
    }
}
