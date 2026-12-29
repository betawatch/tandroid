// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bb4 extends c4 {
    public static final Parcelable.Creator<bb4> CREATOR = new y41((byte) 17);
    public final Bundle a;

    public bb4(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = n0i.r(parcel, 20293);
        n0i.b(parcel, 1, this.a);
        n0i.s(parcel, r);
    }
}
