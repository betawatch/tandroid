// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sx9 implements az9 {
    public final /* synthetic */ tx9 a;

    public sx9(tx9 tx9Var) {
        this.a = tx9Var;
    }

    @Override // az9
    public final void onRejoinRequested() {
        am.f3(new mw9(this, (byte) 2));
    }

    @Override // az9
    public final void onStreamChannels(ArrayList arrayList) {
        am.f3(new nx9(this, arrayList, (byte) 1));
    }
}
