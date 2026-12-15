// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class t37 implements Parcelable {
    public static final Parcelable.Creator<t37> CREATOR = new r37((byte) 0);
    public final ty6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public t37(ty6 ty6Var, long j) {
        if (j == -1) {
            hi6.j("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = ty6Var;
        this.b = j;
        this.c = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSession.QueueItem { Description=");
        sb.append(this.a);
        sb.append(", Id=");
        return e37.p(sb, this.b, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public t37(Parcel parcel) {
        this.a = ty6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
