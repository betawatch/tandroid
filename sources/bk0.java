// default package

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bk0 extends c4 {
    public static final Parcelable.Creator<bk0> CREATOR = new mbf((byte) 18);
    public final PendingIntent a;

    public bk0(PendingIntent pendingIntent) {
        t2h.h(pendingIntent);
        this.a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.k(parcel, 1, this.a, i);
        s4h.s(parcel, r);
    }
}
