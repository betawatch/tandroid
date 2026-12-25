// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class j7a implements m8a {
    public final /* synthetic */ l7a a;

    public j7a(l7a l7aVar) {
        this.a = l7aVar;
    }

    @Override // m8a
    public final void onRejoinRequested() {
        cn.g3(new ov9(this, (byte) 15));
    }

    @Override // m8a
    public final void onStreamChannels(ArrayList arrayList) {
        cn.g3(new qy9(this, arrayList, (byte) 17));
    }
}
