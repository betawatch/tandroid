package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        pu2 b = qu2.b(ju7.class);
        b.a(xk3.b(bu7.class));
        b.f = new boe((byte) 1);
        qu2 b2 = b.b();
        pu2 b3 = qu2.b(du7.class);
        b3.f = new gff((byte) 1);
        qu2 b4 = b3.b();
        pu2 b5 = qu2.b(ir9.class);
        b5.a(new xk3(2, 0, hr9.class));
        b5.f = new boe((byte) 2);
        qu2 b6 = b5.b();
        pu2 b7 = qu2.b(lc4.class);
        b7.a(new xk3(1, 1, du7.class));
        b7.f = new s8f();
        qu2 b8 = b7.b();
        pu2 b9 = qu2.b(xm2.class);
        b9.f = new gff((byte) 2);
        qu2 b10 = b9.b();
        pu2 b11 = qu2.b(zn2.class);
        b11.a(xk3.b(xm2.class));
        b11.f = new qff((byte) 2);
        qu2 b12 = b11.b();
        pu2 b13 = qu2.b(yhg.class);
        b13.a(xk3.b(bu7.class));
        b13.f = new q7f((byte) 3);
        qu2 b14 = b13.b();
        pu2 b15 = qu2.b(hr9.class);
        b15.e = true;
        b15.a(new xk3(1, 1, yhg.class));
        b15.f = new vgf();
        qu2 b16 = b15.b();
        fif fifVar = tif.n;
        Object[] objArr = {x1b.b, b2, b4, b6, b8, b10, b12, b14, b16};
        pch.a(9, objArr);
        return new dkf(9, objArr);
    }
}
