package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        es2 b = fs2.b(zje.class);
        b.a(ah3.b(Context.class));
        b.a(new ah3(2, 0, rhd.class));
        b.f = egf.e;
        fs2 b2 = b.b();
        es2 b3 = fs2.b(z46.class);
        b3.a(ah3.b(zje.class));
        b3.a(ah3.b(z74.class));
        b3.f = xsf.f;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            nqf nqfVar = etf.f;
            if (objArr[i] == null) {
                c9d.i(op9.k(i, "at index "));
                return null;
            }
        }
        nqf nqfVar2 = etf.f;
        return new ovf(2, objArr);
    }
}
