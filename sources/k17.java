// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class k17 implements Parcelable {
    public static final Parcelable.Creator<k17> CREATOR = new i17((byte) 0);
    public final jw6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public k17(jw6 jw6Var, long j) {
        if (j == -1) {
            nf6.i("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = jw6Var;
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
        return my6.p(sb, this.b, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public k17(Parcel parcel) {
        this.a = jw6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
