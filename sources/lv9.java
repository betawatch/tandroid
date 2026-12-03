// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class lv9 implements uw9 {
    public final /* synthetic */ mv9 a;

    public lv9(mv9 mv9Var) {
        this.a = mv9Var;
    }

    @Override // uw9
    public final void onRejoinRequested() {
        ol.d3(new ta9(this, (byte) 23));
    }

    @Override // uw9
    public final void onStreamChannels(ArrayList arrayList) {
        ol.d3(new zo9(this, arrayList, (byte) 13));
    }
}
