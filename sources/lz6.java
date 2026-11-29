// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lz6 implements Parcelable {
    public static final Parcelable.Creator<lz6> CREATOR = new jz6((byte) 0);
    public final lu6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public lz6(lu6 lu6Var, long j) {
        if (j == -1) {
            no5.i("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = lu6Var;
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
        return ow6.p(sb, this.b, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public lz6(Parcel parcel) {
        this.a = lu6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
