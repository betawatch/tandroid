// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class av7 extends c4 {
    public static final Parcelable.Creator<av7> CREATOR = new dvf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public av7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        c9f.l(parcel, 4, this.c);
        c9f.s(parcel, r);
    }
}
