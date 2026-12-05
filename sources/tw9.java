// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tw9 implements dy9 {
    public final /* synthetic */ uw9 a;

    public tw9(uw9 uw9Var) {
        this.a = uw9Var;
    }

    @Override // dy9
    public final void onRejoinRequested() {
        pl.e3(new l79(this, (byte) 28));
    }

    @Override // dy9
    public final void onStreamChannels(ArrayList arrayList) {
        pl.e3(new hi9(this, arrayList, (byte) 23));
    }
}
