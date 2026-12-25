// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class d7a implements m8a {
    public final /* synthetic */ e7a a;

    public d7a(e7a e7aVar) {
        this.a = e7aVar;
    }

    @Override // m8a
    public final void onRejoinRequested() {
        cn.g3(new ov9(this, (byte) 14));
    }

    @Override // m8a
    public final void onStreamChannels(ArrayList arrayList) {
        cn.g3(new qy9(this, arrayList, (byte) 15));
    }
}
