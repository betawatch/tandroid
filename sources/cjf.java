// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class cjf extends c4 {
    public static final Parcelable.Creator<cjf> CREATOR = new ejf((byte) 4);
    public final byte[] a;

    public cjf(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.c(parcel, 1, this.a);
        ucf.s(parcel, r);
    }
}
