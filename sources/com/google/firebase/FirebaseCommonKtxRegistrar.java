package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<pu2> getComponents() {
        ou2 a = pu2.a(new zg9(fg0.class, e23.class));
        a.a(new wk3(new zg9(fg0.class, Executor.class), 1, 0));
        a.f = nch.c;
        pu2 b = a.b();
        ou2 a2 = pu2.a(new zg9(hg6.class, e23.class));
        a2.a(new wk3(new zg9(hg6.class, Executor.class), 1, 0));
        a2.f = tfh.c;
        pu2 b2 = a2.b();
        ou2 a3 = pu2.a(new zg9(ln0.class, e23.class));
        a3.a(new wk3(new zg9(ln0.class, Executor.class), 1, 0));
        a3.f = hoh.c;
        pu2 b3 = a3.b();
        ou2 a4 = pu2.a(new zg9(kbe.class, e23.class));
        a4.a(new wk3(new zg9(kbe.class, Executor.class), 1, 0));
        a4.f = gph.c;
        return bq2.b(b, b2, b3, a4.b());
    }
}
