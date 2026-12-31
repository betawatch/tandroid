package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        lq2 b = mq2.b(pjh.class);
        b.a(kg3.b(Context.class));
        b.a(new kg3(2, 0, phg.class));
        b.f = jri.e;
        mq2 b2 = b.b();
        lq2 b3 = mq2.b(w26.class);
        b3.a(kg3.b(pjh.class));
        b3.a(kg3.b(w64.class));
        b3.f = bj5.e;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            xpi xpiVar = osi.f;
            if (objArr[i] == null) {
                scg.i(loa.k(i, "at index "));
                return null;
            }
        }
        return osi.m(2, objArr);
    }
}
