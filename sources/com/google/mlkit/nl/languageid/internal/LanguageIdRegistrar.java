package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        zr2 b = as2.b(gje.class);
        b.a(vg3.b(Context.class));
        b.a(new vg3(2, 0, ygd.class));
        b.f = lff.e;
        as2 b2 = b.b();
        zr2 b3 = as2.b(t36.class);
        b3.a(vg3.b(gje.class));
        b3.a(vg3.b(v74.class));
        b3.f = esf.f;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            upf upfVar = lsf.f;
            if (objArr[i] == null) {
                i8d.i(to9.k(i, "at index "));
                return null;
            }
        }
        upf upfVar2 = lsf.f;
        return new vuf(2, objArr);
    }
}
