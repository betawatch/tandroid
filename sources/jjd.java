// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class jjd extends c4 {
    public static final Parcelable.Creator<jjd> CREATOR = new w47((byte) 24);
    public final ArrayList a;

    public jjd(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = ucf.r(parcel, 20293);
        ucf.p(parcel, 1, this.a);
        ucf.s(parcel, r);
    }
}
