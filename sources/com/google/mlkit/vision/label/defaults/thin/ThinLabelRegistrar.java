package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        as2 b = bs2.b(ovg.class);
        b.a(bi3.b(ym7.class));
        b.f = q7i.r;
        bs2 b2 = b.b();
        as2 b3 = bs2.b(opg.class);
        b3.a(bi3.b(ovg.class));
        b3.a(bi3.b(w84.class));
        b3.f = chi.s;
        bs2 b4 = b3.b();
        as2 b5 = bs2.b(dp7.class);
        b5.e = true;
        b5.a(new bi3(1, 1, opg.class));
        b5.f = kl2.w;
        bs2 b6 = b5.b();
        keg kegVar = teg.f;
        Object[] objArr = {b2, b4, b6};
        c4i.a(3, objArr);
        return new nhg(3, objArr);
    }
}
