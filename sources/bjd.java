// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class bjd extends c4 {
    public static final Parcelable.Creator<bjd> CREATOR = new w47((byte) 21);
    public final String a;

    public bjd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 1, this.a);
        ucf.s(parcel, r);
    }
}
