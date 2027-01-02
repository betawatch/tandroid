package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        pp2 b = qp2.b(ijh.class);
        b.a(hf3.b(Context.class));
        b.a(new hf3(2, 0, khg.class));
        b.f = cri.e;
        qp2 b2 = b.b();
        pp2 b3 = qp2.b(t06.class);
        b3.a(hf3.b(ijh.class));
        b3.a(hf3.b(e54.class));
        b3.f = fh5.e;
        Object[] objArr = {b2, b3.b()};
        for (int i = 0; i < 2; i++) {
            qpi qpiVar = hsi.f;
            if (objArr[i] == null) {
                tag.j(dja.j(i, "at index "));
                return null;
            }
        }
        return hsi.m(2, objArr);
    }
}
