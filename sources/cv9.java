// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class cv9 implements gw9 {
    public final /* synthetic */ ev9 a;

    public cv9(ev9 ev9Var) {
        this.a = ev9Var;
    }

    @Override // gw9
    public final void onRejoinRequested() {
        gl.d3(new v89(this, (byte) 25));
    }

    @Override // gw9
    public final void onStreamChannels(ArrayList arrayList) {
        gl.d3(new ko9(this, arrayList, (byte) 15));
    }
}
