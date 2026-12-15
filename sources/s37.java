// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class s37 implements Parcelable {
    public static final Parcelable.Creator<s37> CREATOR = new q37((byte) 0);
    public final sy6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public s37(sy6 sy6Var, long j) {
        if (j == -1) {
            gi6.j("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = sy6Var;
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
        return d37.p(sb, this.b, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public s37(Parcel parcel) {
        this.a = sy6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
