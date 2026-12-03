// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class sv9 implements vw9 {
    public final /* synthetic */ uv9 a;

    public sv9(uv9 uv9Var) {
        this.a = uv9Var;
    }

    @Override // vw9
    public final void onRejoinRequested() {
        ol.d3(new ua9(this, (byte) 24));
    }

    @Override // vw9
    public final void onStreamChannels(ArrayList arrayList) {
        ol.d3(new ap9(this, arrayList, (byte) 15));
    }
}
