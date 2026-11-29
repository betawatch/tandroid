package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        kr2 b = lr2.b(vi7.class);
        b.a(zf3.b(ni7.class));
        b.f = new bdd((byte) 0);
        lr2 b2 = b.b();
        kr2 b3 = lr2.b(pi7.class);
        b3.f = new njd((byte) 0);
        lr2 b4 = b3.b();
        kr2 b5 = lr2.b(qc9.class);
        b5.a(new zf3(2, 0, pc9.class));
        b5.f = new bdd((byte) 1);
        lr2 b6 = b5.b();
        kr2 b7 = lr2.b(u64.class);
        b7.a(new zf3(1, 1, pi7.class));
        b7.f = new tgd();
        lr2 b8 = b7.b();
        kr2 b9 = lr2.b(wj2.class);
        b9.f = new njd((byte) 1);
        lr2 b10 = b9.b();
        kr2 b11 = lr2.b(yk2.class);
        b11.a(zf3.b(wj2.class));
        b11.f = new jkd();
        lr2 b12 = b11.b();
        kr2 b13 = lr2.b(dee.class);
        b13.a(zf3.b(ni7.class));
        b13.f = new hed((byte) 2);
        lr2 b14 = b13.b();
        kr2 b15 = lr2.b(pc9.class);
        b15.e = true;
        b15.a(new zf3(1, 1, dee.class));
        b15.f = new rcd();
        lr2 b16 = b15.b();
        ded dedVar = ted.n;
        Object[] objArr = {fma.b, b2, b4, b6, b8, b10, b12, b14, b16};
        k7f.a(9, objArr);
        return new dgd(9, objArr);
    }
}
