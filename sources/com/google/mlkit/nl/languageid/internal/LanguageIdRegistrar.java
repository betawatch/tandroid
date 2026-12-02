package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        hr2 b = ir2.b(oge.class);
        b.a(wf3.b(Context.class));
        b.a(new wf3(2, 0, eed.class));
        b.f = rcf.e;
        ir2 b2 = b.b();
        hr2 b3 = ir2.b(j26.class);
        b3.a(wf3.b(oge.class));
        b3.a(wf3.b(w64.class));
        b3.f = kpf.f;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            anf anfVar = rpf.f;
            if (objArr[i] == null) {
                u5d.j(nm9.j(i, "at index "));
                return null;
            }
        }
        anf anfVar2 = rpf.f;
        return new asf(2, objArr);
    }
}
