// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class kx9 implements oy9 {
    public final /* synthetic */ nx9 a;

    public kx9(nx9 nx9Var) {
        this.a = nx9Var;
    }

    @Override // oy9
    public final void onRejoinRequested() {
        ul.e3(new u79(this, (byte) 29));
    }

    @Override // oy9
    public final void onStreamChannels(ArrayList arrayList) {
        ul.e3(new si9(this, arrayList, (byte) 25));
    }
}
