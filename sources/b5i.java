// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class b5i extends e4 {
    public static final Parcelable.Creator<b5i> CREATOR = new tuh((byte) 5);
    public int a;
    public boolean b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        int i2 = this.a;
        c9i.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        c9i.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        c9i.s(parcel, r);
    }
}
