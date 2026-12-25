package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        vu2 b = wu2.b(kxe.class);
        b.a(dl3.b(Context.class));
        b.a(new dl3(2, 0, ivd.class));
        b.f = h5g.e;
        wu2 b2 = b.b();
        vu2 b3 = wu2.b(hc6.class);
        b3.a(dl3.b(kxe.class));
        b3.a(dl3.b(qc4.class));
        b3.f = xr5.d;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            v3g v3gVar = m6g.f;
            if (objArr[i] == null) {
                pod.j(bxb.i(i, "at index "));
                return null;
            }
        }
        v3g v3gVar2 = m6g.f;
        return new v8g(2, objArr);
    }
}
