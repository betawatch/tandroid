// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class up7 extends e4 {
    public static final Parcelable.Creator<up7> CREATOR = new vsi((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public up7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 2, this.a);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        c9i.l(parcel, 4, this.c);
        c9i.s(parcel, r);
    }
}
