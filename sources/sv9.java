// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
