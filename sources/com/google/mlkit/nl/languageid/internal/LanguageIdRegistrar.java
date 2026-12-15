package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(lle.class);
        b.a(lh3.b(Context.class));
        b.a(new lh3(2, 0, djd.class));
        b.f = ohf.e;
        qs2 b2 = b.b();
        ps2 b3 = qs2.b(s56.class);
        b3.a(lh3.b(lle.class));
        b3.a(lh3.b(m84.class));
        b3.f = iuf.f;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            yrf yrfVar = puf.f;
            if (objArr[i] == null) {
                oad.f(ms9.j(i, "at index "));
                return null;
            }
        }
        yrf yrfVar2 = puf.f;
        return new ywf(2, objArr);
    }
}
