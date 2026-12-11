package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ds2 b = es2.b(sje.class);
        b.a(zg3.b(Context.class));
        b.a(new zg3(2, 0, jhd.class));
        b.f = wff.e;
        es2 b2 = b.b();
        ds2 b3 = es2.b(w46.class);
        b3.a(zg3.b(sje.class));
        b3.a(zg3.b(y74.class));
        b3.f = psf.f;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            fqf fqfVar = wsf.f;
            if (objArr[i] == null) {
                t8d.i(gp9.k(i, "at index "));
                return null;
            }
        }
        fqf fqfVar2 = wsf.f;
        return new gvf(2, objArr);
    }
}
