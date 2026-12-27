// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qa7 implements Parcelable {
    public static final Parcelable.Creator<qa7> CREATOR = new oa7((byte) 0);
    public final t57 a;
    public final long b;
    public MediaSession.QueueItem c;

    public qa7(t57 t57Var, long j) {
        if (j == -1) {
            po6.j("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = t57Var;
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
        return qz6.q(sb, this.b, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public qa7(Parcel parcel) {
        this.a = t57.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
