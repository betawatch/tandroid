// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bog extends c4 {
    public static final Parcelable.Creator<bog> CREATOR = new y8g((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public bog(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        s4h.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        s4h.p(parcel, 4, this.c);
        s4h.s(parcel, r);
    }
}
