package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        pu2 b = qu2.b(zhg.class);
        b.a(xk3.b(Context.class));
        b.a(new xk3(2, 0, yff.class));
        b.f = wph.e;
        qu2 b2 = b.b();
        pu2 b3 = qu2.b(cc6.class);
        b3.a(xk3.b(zhg.class));
        b3.a(xk3.b(lc4.class));
        b3.f = sr5.d;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            koh kohVar = crh.f;
            if (objArr[i] == null) {
                yaf.i(ayb.i(i, "at index "));
                return null;
            }
        }
        koh kohVar2 = crh.f;
        return new lth(2, objArr);
    }
}
