// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class c5f extends c4 {
    public static final Parcelable.Creator<c5f> CREATOR = new tue((byte) 20);
    public final byte[] a;

    public c5f(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.c(parcel, 2, this.a);
        u6f.s(parcel, r);
    }
}
