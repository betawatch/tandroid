// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class gf9 extends c4 {
    public static final Parcelable.Creator<gf9> CREATOR = new k17((byte) 17);
    public final Bundle a;
    public ct b;

    public gf9(Bundle bundle) {
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.b(parcel, 2, this.a);
        v4f.s(parcel, r);
    }
}
