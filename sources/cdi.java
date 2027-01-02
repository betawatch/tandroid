// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cdi extends e4 {
    public static final Parcelable.Creator<cdi> CREATOR = new edi((byte) 4);
    public final byte[] a;

    public cdi(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.c(parcel, 1, this.a);
        c9i.s(parcel, r);
    }
}
