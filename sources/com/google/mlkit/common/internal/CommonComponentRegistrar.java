package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        vr2 b = wr2.b(il7.class);
        b.a(pg3.b(al7.class));
        b.f = new yhd((byte) 0);
        wr2 b2 = b.b();
        vr2 b3 = wr2.b(cl7.class);
        b3.f = new mod((byte) 0);
        wr2 b4 = b3.b();
        vr2 b5 = wr2.b(ng9.class);
        b5.a(new pg3(2, 0, mg9.class));
        b5.f = new yhd((byte) 1);
        wr2 b6 = b5.b();
        vr2 b7 = wr2.b(r74.class);
        b7.a(new pg3(1, 1, cl7.class));
        b7.f = new rld();
        wr2 b8 = b7.b();
        vr2 b9 = wr2.b(ek2.class);
        b9.f = new mod((byte) 1);
        wr2 b10 = b9.b();
        vr2 b11 = wr2.b(gl2.class);
        b11.a(pg3.b(ek2.class));
        b11.f = new ipd();
        wr2 b12 = b11.b();
        vr2 b13 = wr2.b(aje.class);
        b13.a(pg3.b(al7.class));
        b13.f = new ejd((byte) 2);
        wr2 b14 = b13.b();
        vr2 b15 = wr2.b(mg9.class);
        b15.e = true;
        b15.a(new pg3(1, 1, aje.class));
        b15.f = new ohd();
        wr2 b16 = b15.b();
        ajd ajdVar = qjd.n;
        Object[] objArr = {hqa.b, b2, b4, b6, b8, b10, b12, b14, b16};
        ocf.a(9, objArr);
        return new bld(9, objArr);
    }
}
