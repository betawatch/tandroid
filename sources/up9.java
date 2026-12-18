// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class up9 extends c4 {
    public static final Parcelable.Creator<up9> CREATOR = new k97((byte) 17);
    public final Bundle a;
    public rt b;

    public up9(Bundle bundle) {
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.b(parcel, 2, this.a);
        hkf.s(parcel, r);
    }
}
