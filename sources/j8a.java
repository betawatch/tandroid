// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class j8a implements m9a {
    public final /* synthetic */ l8a a;

    public j8a(l8a l8aVar) {
        this.a = l8aVar;
    }

    @Override // m9a
    public final void onRejoinRequested() {
        cn.g3(new hy9(this, (byte) 13));
    }

    @Override // m9a
    public final void onStreamChannels(ArrayList arrayList) {
        cn.g3(new hw9(this, arrayList, (byte) 21));
    }
}
