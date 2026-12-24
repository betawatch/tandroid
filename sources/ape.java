// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ape extends c4 implements cp9 {
    public static final Parcelable.Creator<ape> CREATOR = new uhe(20);
    public final Status a;

    public ape(Status status) {
        this.a = status;
    }

    @Override // cp9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.k(parcel, 1, this.a, i);
        ucf.s(parcel, r);
    }
}
