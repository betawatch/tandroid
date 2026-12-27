// default package

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hm8 extends c4 {
    public static final Parcelable.Creator<hm8> CREATOR = new aa7((byte) 8);
    public final PendingIntent a;

    public hm8(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = s4h.r(parcel, 20293);
        s4h.k(parcel, 1, this.a, i);
        s4h.s(parcel, r);
    }
}
