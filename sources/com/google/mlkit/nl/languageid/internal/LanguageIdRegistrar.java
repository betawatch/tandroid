package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        xu2 b = yu2.b(tye.class);
        b.a(fl3.b(Context.class));
        b.a(new fl3(2, 0, rwd.class));
        b.f = q6g.e;
        yu2 b2 = b.b();
        xu2 b3 = yu2.b(kc6.class);
        b3.a(fl3.b(tye.class));
        b3.a(fl3.b(sc4.class));
        b3.f = bs5.d;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            e5g e5gVar = v7g.f;
            if (objArr[i] == null) {
                uod.j(dg9.m(i, "at index "));
                return null;
            }
        }
        e5g e5gVar2 = v7g.f;
        return new eag(2, objArr);
    }
}
