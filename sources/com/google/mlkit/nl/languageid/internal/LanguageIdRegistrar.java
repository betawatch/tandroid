package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(vle.class);
        b.a(lh3.b(Context.class));
        b.a(new lh3(2, 0, mjd.class));
        b.f = yhf.e;
        qs2 b2 = b.b();
        ps2 b3 = qs2.b(u56.class);
        b3.a(lh3.b(vle.class));
        b3.a(lh3.b(o84.class));
        b3.f = suf.f;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            isf isfVar = zuf.f;
            if (objArr[i] == null) {
                xad.f(ps9.j(i, "at index "));
                return null;
            }
        }
        isf isfVar2 = zuf.f;
        return new ixf(2, objArr);
    }
}
