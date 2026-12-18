package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ut2 b = vt2.b(fwe.class);
        b.a(ak3.b(Context.class));
        b.a(new ak3(2, 0, eud.class));
        b.f = e4g.e;
        vt2 b2 = b.b();
        ut2 b3 = vt2.b(cb6.class);
        b3.a(ak3.b(fwe.class));
        b3.a(ak3.b(mb4.class));
        b3.f = uq5.d;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            s2g s2gVar = j5g.f;
            if (objArr[i] == null) {
                ild.c(le9.l(i, "at index "));
                return null;
            }
        }
        s2g s2gVar2 = j5g.f;
        return new s7g(2, objArr);
    }
}
