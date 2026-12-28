package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        as2 b = bs2.b(gn7.class);
        b.a(bi3.b(ym7.class));
        b.f = new pef((byte) 1);
        bs2 b2 = b.b();
        as2 b3 = bs2.b(an7.class);
        b3.f = new q5g((byte) 1);
        bs2 b4 = b3.b();
        as2 b5 = bs2.b(di9.class);
        b5.a(new bi3(2, 0, ci9.class));
        b5.f = new pef((byte) 2);
        bs2 b6 = b5.b();
        as2 b7 = bs2.b(w84.class);
        b7.a(new bi3(1, 1, an7.class));
        b7.f = new czf();
        bs2 b8 = b7.b();
        as2 b9 = bs2.b(jk2.class);
        b9.f = new q5g((byte) 2);
        bs2 b10 = b9.b();
        as2 b11 = bs2.b(kl2.class);
        b11.a(bi3.b(jk2.class));
        b11.f = new zcf((byte) 3);
        bs2 b12 = b11.b();
        as2 b13 = bs2.b(g8h.class);
        b13.a(bi3.b(ym7.class));
        b13.f = new byf((byte) 3);
        bs2 b14 = b13.b();
        as2 b15 = bs2.b(ci9.class);
        b15.e = true;
        b15.a(new bi3(1, 1, g8h.class));
        b15.f = new mef();
        bs2 b16 = b15.b();
        m8g m8gVar = a9g.n;
        Object[] objArr = {zqa.b, b2, b4, b6, b8, b10, b12, b14, b16};
        l3i.a(9, objArr);
        return new kag(9, objArr);
    }
}
