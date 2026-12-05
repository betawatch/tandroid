package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        vr2 b = wr2.b(bje.class);
        b.a(pg3.b(Context.class));
        b.a(new pg3(2, 0, sgd.class));
        b.f = fff.e;
        wr2 b2 = b.b();
        vr2 b3 = wr2.b(o36.class);
        b3.a(pg3.b(bje.class));
        b3.a(pg3.b(r74.class));
        b3.f = yrf.f;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            opf opfVar = fsf.f;
            if (objArr[i] == null) {
                b8d.i(io9.j(i, "at index "));
                return null;
            }
        }
        opf opfVar2 = fsf.f;
        return new puf(2, objArr);
    }
}
