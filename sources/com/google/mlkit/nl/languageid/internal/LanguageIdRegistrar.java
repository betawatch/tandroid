package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ns2 b = os2.b(hpe.class);
        b.a(ih3.b(Context.class));
        b.a(new ih3(2, 0, ymd.class));
        b.f = klf.e;
        os2 b2 = b.b();
        ns2 b3 = os2.b(j66.class);
        b3.a(ih3.b(hpe.class));
        b3.a(ih3.b(m84.class));
        b3.f = eyf.f;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            uvf uvfVar = lyf.f;
            if (objArr[i] == null) {
                hed.f(nu9.k(i, "at index "));
                return null;
            }
        }
        uvf uvfVar2 = lyf.f;
        return new u0g(2, objArr);
    }
}
