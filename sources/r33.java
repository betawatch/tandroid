// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class r33 extends c4 {
    public static final Parcelable.Creator<r33> CREATOR = new m41((byte) 12);
    public final String a;
    public final Bundle b;

    public r33(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 1, this.a);
        ucf.b(parcel, 2, this.b);
        ucf.s(parcel, r);
    }
}
