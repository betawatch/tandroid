package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(xle.class);
        b.a(lh3.b(Context.class));
        b.a(new lh3(2, 0, ojd.class));
        b.f = aif.e;
        qs2 b2 = b.b();
        ps2 b3 = qs2.b(v56.class);
        b3.a(lh3.b(xle.class));
        b3.a(lh3.b(p84.class));
        b3.f = uuf.f;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            ksf ksfVar = bvf.f;
            if (objArr[i] == null) {
                zad.f(qs9.j(i, "at index "));
                return null;
            }
        }
        ksf ksfVar2 = bvf.f;
        return new kxf(2, objArr);
    }
}
