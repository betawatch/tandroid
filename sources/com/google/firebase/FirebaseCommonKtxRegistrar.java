package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<vt2> getComponents() {
        ut2 a = vt2.a(new kg9(if0.class, l13.class));
        a.a(new ak3(new kg9(if0.class, Executor.class), 1, 0));
        a.f = jsf.c;
        vt2 b = a.b();
        ut2 a2 = vt2.a(new kg9(if6.class, l13.class));
        a2.a(new ak3(new kg9(if6.class, Executor.class), 1, 0));
        a2.f = pvf.c;
        vt2 b2 = a2.b();
        ut2 a3 = vt2.a(new kg9(om0.class, l13.class));
        a3.a(new ak3(new kg9(om0.class, Executor.class), 1, 0));
        a3.f = e4g.c;
        vt2 b3 = a3.b();
        ut2 a4 = vt2.a(new kg9(krc.class, l13.class));
        a4.a(new ak3(new kg9(krc.class, Executor.class), 1, 0));
        a4.f = c5g.c;
        return ip2.b(b, b2, b3, a4.b());
    }
}
