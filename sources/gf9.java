// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class gf9 extends c4 {
    public static final Parcelable.Creator<gf9> CREATOR = new j17((byte) 17);
    public final Bundle a;
    public bt b;

    public gf9(Bundle bundle) {
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.b(parcel, 2, this.a);
        w4f.s(parcel, r);
    }
}
