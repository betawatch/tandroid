// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class r07 implements Parcelable {
    public static final Parcelable.Creator<r07> CREATOR = new p07((byte) 0);
    public final qv6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public r07(qv6 qv6Var, long j) {
        if (j == -1) {
            te6.i("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = qv6Var;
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
        return rw6.q(sb, this.b, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public r07(Parcel parcel) {
        this.a = qv6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
