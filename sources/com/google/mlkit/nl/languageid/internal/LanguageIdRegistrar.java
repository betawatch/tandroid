package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        oq2 b = pq2.b(kfe.class);
        b.a(cf3.b(Context.class));
        b.a(new cf3(2, 0, bdd.class));
        b.f = obf.e;
        pq2 b2 = b.b();
        oq2 b3 = pq2.b(m16.class);
        b3.a(cf3.b(kfe.class));
        b3.a(cf3.b(b64.class));
        b3.f = hof.f;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            xlf xlfVar = oof.f;
            if (objArr[i] == null) {
                p4d.j(jl9.j(i, "at index "));
                return null;
            }
        }
        xlf xlfVar2 = oof.f;
        return new xqf(2, objArr);
    }
}
