package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ur2 b = vr2.b(t4e.class);
        b.a(pg3.b(pk7.class));
        b.f = raf.r;
        vr2 b2 = b.b();
        ur2 b3 = vr2.b(uyd.class);
        b3.a(pg3.b(t4e.class));
        b3.a(pg3.b(r74.class));
        b3.f = xgf.s;
        vr2 b4 = b3.b();
        ur2 b5 = vr2.b(sm7.class);
        b5.e = true;
        b5.a(new pg3(1, 1, uyd.class));
        b5.f = mpf.s;
        vr2 b6 = b5.b();
        ond ondVar = znd.f;
        Object[] objArr = {b2, b4, b6};
        dcf.a(3, objArr);
        return new sqd(3, objArr);
    }
}
