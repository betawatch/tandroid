package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        hr2 b = ir2.b(nge.class);
        b.a(wf3.b(Context.class));
        b.a(new wf3(2, 0, ded.class));
        b.f = qcf.e;
        ir2 b2 = b.b();
        hr2 b3 = ir2.b(k26.class);
        b3.a(wf3.b(nge.class));
        b3.a(wf3.b(x64.class));
        b3.f = jpf.f;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            zmf zmfVar = qpf.f;
            if (objArr[i] == null) {
                s5d.j(mm9.j(i, "at index "));
                return null;
            }
        }
        zmf zmfVar2 = qpf.f;
        return new zrf(2, objArr);
    }
}
