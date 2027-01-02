// default package

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g98 extends e4 {
    public static final Parcelable.Creator<g98> CREATOR = new ty6((byte) 7);
    public final PendingIntent a;

    public g98(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = c9i.r(parcel, 20293);
        c9i.k(parcel, 1, this.a, i);
        c9i.s(parcel, r);
    }
}
