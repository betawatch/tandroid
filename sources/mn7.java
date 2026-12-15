// default package

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mn7 extends c4 {
    public static final Parcelable.Creator<mn7> CREATOR = new tgd((byte) 1);
    public final PendingIntent a;

    public mn7(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.k(parcel, 1, this.a, i);
        o9f.s(parcel, r);
    }
}
