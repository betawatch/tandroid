package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ur2 b = vr2.b(lhe.class);
        b.a(pg3.b(Context.class));
        b.a(new pg3(2, 0, dfd.class));
        b.f = qdf.e;
        vr2 b2 = b.b();
        ur2 b3 = vr2.b(d36.class);
        b3.a(pg3.b(lhe.class));
        b3.a(pg3.b(r74.class));
        b3.f = jqf.f;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            znf znfVar = qqf.f;
            if (objArr[i] == null) {
                g7d.j(cn9.k(i, "at index "));
                return null;
            }
        }
        znf znfVar2 = qqf.f;
        return new zsf(2, objArr);
    }
}
