// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class g37 implements Parcelable {
    public static final Parcelable.Creator<g37> CREATOR = new e37((byte) 0);
    public final gy6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public g37(gy6 gy6Var, long j) {
        if (j == -1) {
            jh6.j("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = gy6Var;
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
        return j07.p(sb, this.b, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public g37(Parcel parcel) {
        this.a = gy6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
