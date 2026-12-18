package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ut2 b = vt2.b(bt7.class);
        b.a(ak3.b(ts7.class));
        b.f = new l2d((byte) 1);
        vt2 b2 = b.b();
        ut2 b3 = vt2.b(vs7.class);
        b3.f = new ntd((byte) 1);
        vt2 b4 = b3.b();
        ut2 b5 = vt2.b(wp9.class);
        b5.a(new ak3(2, 0, vp9.class));
        b5.f = new l2d((byte) 2);
        vt2 b6 = b5.b();
        ut2 b7 = vt2.b(mb4.class);
        b7.a(new ak3(1, 1, vs7.class));
        b7.f = new ymd();
        vt2 b8 = b7.b();
        ut2 b9 = vt2.b(cm2.class);
        b9.f = new ntd((byte) 2);
        vt2 b10 = b9.b();
        ut2 b11 = vt2.b(en2.class);
        b11.a(ak3.b(cm2.class));
        b11.f = new xtd((byte) 2);
        vt2 b12 = b11.b();
        ut2 b13 = vt2.b(ewe.class);
        b13.a(ak3.b(ts7.class));
        b13.f = new wld((byte) 3);
        vt2 b14 = b13.b();
        ut2 b15 = vt2.b(vp9.class);
        b15.e = true;
        b15.a(new ak3(1, 1, ewe.class));
        b15.f = new avd();
        vt2 b16 = b15.b();
        kwd kwdVar = ywd.n;
        Object[] objArr = {r0b.b, b2, b4, b6, b8, b10, b12, b14, b16};
        sqf.a(9, objArr);
        return new iyd(9, objArr);
    }
}
