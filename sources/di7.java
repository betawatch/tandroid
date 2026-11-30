// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class di7 extends c4 {
    public static final Parcelable.Creator<di7> CREATOR = new qy6((byte) 29);
    public final boolean a;
    public final int b;

    public di7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        a1f.s(parcel, r);
    }
}
