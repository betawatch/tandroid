package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ou2 b = pu2.b(s3g.class);
        b.a(wk3.b(nt7.class));
        b.f = tfh.r;
        pu2 b2 = b.b();
        ou2 b3 = pu2.b(sxf.class);
        b3.a(wk3.b(s3g.class));
        b3.a(wk3.b(kc4.class));
        b3.f = gph.s;
        pu2 b4 = b3.b();
        ou2 b5 = pu2.b(tv7.class);
        b5.e = true;
        b5.a(new wk3(1, 1, sxf.class));
        b5.f = yn2.w;
        pu2 b6 = b5.b();
        nmf nmfVar = wmf.f;
        Object[] objArr = {b2, b4, b6};
        wbh.a(3, objArr);
        return new qpf(3, objArr);
    }
}
