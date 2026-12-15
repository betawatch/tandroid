// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class v37 implements Parcelable {
    public static final Parcelable.Creator<v37> CREATOR = new t37((byte) 0);
    public final vy6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public v37(vy6 vy6Var, long j) {
        if (j == -1) {
            ji6.j("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = vy6Var;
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
        return g37.p(sb, this.b, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public v37(Parcel parcel) {
        this.a = vy6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
