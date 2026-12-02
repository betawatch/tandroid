// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
