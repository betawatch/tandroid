// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class d7a implements f8a {
    public final /* synthetic */ f7a a;

    public d7a(f7a f7aVar) {
        this.a = f7aVar;
    }

    @Override // f8a
    public final void onRejoinRequested() {
        an.h3(new bx9(this, (byte) 13));
    }

    @Override // f8a
    public final void onStreamChannels(ArrayList arrayList) {
        an.h3(new wz9(this, arrayList, (byte) 16));
    }
}
