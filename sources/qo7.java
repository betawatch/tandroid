// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qo7 extends c4 {
    public static final Parcelable.Creator<qo7> CREATOR = new knf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public qo7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        a1f.l(parcel, 4, this.c);
        a1f.s(parcel, r);
    }
}
