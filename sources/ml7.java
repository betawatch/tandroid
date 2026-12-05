// default package

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ml7 extends c4 {
    public static final Parcelable.Creator<ml7> CREATOR = new ydd((byte) 1);
    public final PendingIntent a;

    public ml7(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 1, this.a, i);
        q6f.s(parcel, r);
    }
}
