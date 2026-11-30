package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        nq2 b = oq2.b(qde.class);
        b.a(ze3.b(Context.class));
        b.a(new ze3(2, 0, ibd.class));
        b.f = w9f.e;
        oq2 b2 = b.b();
        nq2 b3 = oq2.b(j06.class);
        b3.a(ze3.b(qde.class));
        b3.a(ze3.b(z54.class));
        b3.f = pmf.f;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            fkf fkfVar = wmf.f;
            if (objArr[i] == null) {
                m6d.h(ck9.k(i, "at index "));
                return null;
            }
        }
        fkf fkfVar2 = wmf.f;
        return new fpf(2, objArr);
    }
}
