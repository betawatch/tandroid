// default package

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gn8 extends c4 {
    public static final Parcelable.Creator<gn8> CREATOR = new oa7((byte) 7);
    public final PendingIntent a;

    public gn8(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 1, this.a, i);
        g6h.s(parcel, r);
    }
}
