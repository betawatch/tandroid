// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ss9 implements ut9 {
    public final /* synthetic */ us9 a;

    public ss9(us9 us9Var) {
        this.a = us9Var;
    }

    @Override // ut9
    public final void onRejoinRequested() {
        gl.d3(new d89(this, (byte) 21));
    }

    @Override // ut9
    public final void onStreamChannels(ArrayList arrayList) {
        gl.d3(new ep9(this, arrayList, (byte) 13));
    }
}
