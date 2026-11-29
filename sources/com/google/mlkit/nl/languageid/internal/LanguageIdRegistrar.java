package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        kr2 b = lr2.b(eee.class);
        b.a(zf3.b(Context.class));
        b.a(new zf3(2, 0, vbd.class));
        b.f = iaf.e;
        lr2 b2 = b.b();
        kr2 b3 = lr2.b(e16.class);
        b3.a(zf3.b(eee.class));
        b3.a(zf3.b(u64.class));
        b3.f = bnf.f;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            rkf rkfVar = inf.f;
            if (objArr[i] == null) {
                w3d.j(mk9.k(i, "at index "));
                return null;
            }
        }
        rkf rkfVar2 = inf.f;
        return new rpf(2, objArr);
    }
}
