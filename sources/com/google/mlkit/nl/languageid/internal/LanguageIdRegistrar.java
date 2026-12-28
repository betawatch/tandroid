package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        as2 b = bs2.b(h8h.class);
        b.a(bi3.b(Context.class));
        b.a(new bi3(2, 0, g6g.class));
        b.f = egi.e;
        bs2 b2 = b.b();
        as2 b3 = bs2.b(e66.class);
        b3.a(bi3.b(h8h.class));
        b3.a(bi3.b(w84.class));
        b3.f = dm5.e;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            sei seiVar = jhi.f;
            if (objArr[i] == null) {
                i1g.h(emb.j(i, "at index "));
                return null;
            }
        }
        sei seiVar2 = jhi.f;
        return new sji(2, objArr);
    }
}
