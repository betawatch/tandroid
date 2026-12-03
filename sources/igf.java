// default package

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class igf extends c4 {
    public static final Parcelable.Creator<igf> CREATOR = new kbf((byte) 13);
    public final PendingIntent a;

    public igf(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 1, this.a, i);
        v4f.s(parcel, r);
    }
}
