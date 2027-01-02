// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class suh extends e4 {
    public static final Parcelable.Creator<suh> CREATOR = new tuh((byte) 6);
    public final byte[] a;

    public suh(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.c(parcel, 2, this.a);
        c9i.s(parcel, r);
    }
}
