// default package

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class fwf extends c4 {
    public static final Parcelable.Creator<fwf> CREATOR = new grf((byte) 13);
    public final PendingIntent a;

    public fwf(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 1, this.a, i);
        nlf.s(parcel, r);
    }
}
