// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class rv9 implements uw9 {
    public final /* synthetic */ tv9 a;

    public rv9(tv9 tv9Var) {
        this.a = tv9Var;
    }

    @Override // uw9
    public final void onRejoinRequested() {
        ol.d3(new ta9(this, (byte) 24));
    }

    @Override // uw9
    public final void onStreamChannels(ArrayList arrayList) {
        ol.d3(new zo9(this, arrayList, (byte) 15));
    }
}
