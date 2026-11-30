// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ms9 implements ut9 {
    public final /* synthetic */ ns9 a;

    public ms9(ns9 ns9Var) {
        this.a = ns9Var;
    }

    @Override // ut9
    public final void onRejoinRequested() {
        gl.d3(new d89(this, (byte) 20));
    }

    @Override // ut9
    public final void onStreamChannels(ArrayList arrayList) {
        gl.d3(new ep9(this, arrayList, (byte) 11));
    }
}
