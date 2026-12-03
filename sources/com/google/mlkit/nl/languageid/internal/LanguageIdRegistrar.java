package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        vr2 b = wr2.b(lhe.class);
        b.a(qg3.b(Context.class));
        b.a(new qg3(2, 0, dfd.class));
        b.f = qdf.e;
        wr2 b2 = b.b();
        vr2 b3 = wr2.b(f36.class);
        b3.a(qg3.b(lhe.class));
        b3.a(qg3.b(s74.class));
        b3.f = jqf.f;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            znf znfVar = qqf.f;
            if (objArr[i] == null) {
                h7d.j(ep9.j(i, "at index "));
                return null;
            }
        }
        znf znfVar2 = qqf.f;
        return new zsf(2, objArr);
    }
}
