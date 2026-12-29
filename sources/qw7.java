// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qw7 extends c4 {
    public static final Parcelable.Creator<qw7> CREATOR = new rli((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public qw7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        n0i.l(parcel, 4, this.c);
        n0i.s(parcel, r);
    }
}
