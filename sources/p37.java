// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class p37 implements Parcelable {
    public static final Parcelable.Creator<p37> CREATOR = new n37((byte) 0);
    public final py6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public p37(py6 py6Var, long j) {
        if (j == -1) {
            ei6.j("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = py6Var;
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
        return a37.p(sb, this.b, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public p37(Parcel parcel) {
        this.a = py6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
