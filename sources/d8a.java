// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class d8a implements m9a {
    public final /* synthetic */ e8a a;

    public d8a(e8a e8aVar) {
        this.a = e8aVar;
    }

    @Override // m9a
    public final void onRejoinRequested() {
        cn.g3(new hy9(this, (byte) 12));
    }

    @Override // m9a
    public final void onStreamChannels(ArrayList arrayList) {
        cn.g3(new hw9(this, arrayList, (byte) 19));
    }
}
