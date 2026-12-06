// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class e33 extends c4 {
    public static final Parcelable.Creator<e33> CREATOR = new k41((byte) 12);
    public final String a;
    public final Bundle b;

    public e33(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 1, this.a);
        u6f.b(parcel, 2, this.b);
        u6f.s(parcel, r);
    }
}
