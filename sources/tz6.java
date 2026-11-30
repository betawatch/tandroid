// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class tz6 implements Parcelable {
    public static final Parcelable.Creator<tz6> CREATOR = new rz6((byte) 0);
    public final tu6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public tz6(tu6 tu6Var, long j) {
        if (j == -1) {
            wd6.i("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = tu6Var;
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
        return uv6.q(sb, this.b, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public tz6(Parcel parcel) {
        this.a = tu6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
