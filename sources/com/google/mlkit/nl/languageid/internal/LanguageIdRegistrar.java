package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ur2 b = vr2.b(mhe.class);
        b.a(pg3.b(Context.class));
        b.a(new pg3(2, 0, efd.class));
        b.f = rdf.e;
        vr2 b2 = b.b();
        ur2 b3 = vr2.b(e36.class);
        b3.a(pg3.b(mhe.class));
        b3.a(pg3.b(r74.class));
        b3.f = kqf.f;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            aof aofVar = rqf.f;
            if (objArr[i] == null) {
                h7d.j(dn9.k(i, "at index "));
                return null;
            }
        }
        aof aofVar2 = rqf.f;
        return new atf(2, objArr);
    }
}
