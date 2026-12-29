package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        bs2 b = cs2.b(bch.class);
        b.a(ci3.b(Context.class));
        b.a(new ci3(2, 0, aag.class));
        b.f = yji.e;
        cs2 b2 = b.b();
        bs2 b3 = cs2.b(h66.class);
        b3.a(ci3.b(bch.class));
        b3.a(ci3.b(x84.class));
        b3.f = fm5.e;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            mii miiVar = dli.f;
            if (objArr[i] == null) {
                i3g.j(mob.j(i, "at index "));
                return null;
            }
        }
        return dli.m(2, objArr);
    }
}
