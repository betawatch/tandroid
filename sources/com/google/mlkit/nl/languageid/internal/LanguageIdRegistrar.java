package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(zle.class);
        b.a(lh3.b(Context.class));
        b.a(new lh3(2, 0, qjd.class));
        b.f = cif.e;
        qs2 b2 = b.b();
        ps2 b3 = qs2.b(x56.class);
        b3.a(lh3.b(zle.class));
        b3.a(lh3.b(p84.class));
        b3.f = wuf.f;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            msf msfVar = dvf.f;
            if (objArr[i] == null) {
                bbd.f(ss9.j(i, "at index "));
                return null;
            }
        }
        msf msfVar2 = dvf.f;
        return new mxf(2, objArr);
    }
}
