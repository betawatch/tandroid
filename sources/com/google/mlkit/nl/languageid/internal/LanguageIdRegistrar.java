package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ou2 b = pu2.b(kgg.class);
        b.a(wk3.b(Context.class));
        b.a(new wk3(2, 0, jef.class));
        b.f = hoh.e;
        pu2 b2 = b.b();
        ou2 b3 = pu2.b(ac6.class);
        b3.a(wk3.b(kgg.class));
        b3.a(wk3.b(kc4.class));
        b3.f = qr5.d;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            vmh vmhVar = nph.f;
            if (objArr[i] == null) {
                j9f.i(uwb.i(i, "at index "));
                return null;
            }
        }
        vmh vmhVar2 = nph.f;
        return new wrh(2, objArr);
    }
}
