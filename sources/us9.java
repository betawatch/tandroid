// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class us9 implements eu9 {
    public final /* synthetic */ vs9 a;

    public us9(vs9 vs9Var) {
        this.a = vs9Var;
    }

    @Override // eu9
    public final void onRejoinRequested() {
        hm.c3(new j89(this, (byte) 21));
    }

    @Override // eu9
    public final void onStreamChannels(ArrayList arrayList) {
        hm.c3(new op9(this, arrayList, (byte) 9));
    }
}
