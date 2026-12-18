// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class m97 implements Parcelable {
    public static final Parcelable.Creator<m97> CREATOR = new k97((byte) 0);
    public final o47 a;
    public final long b;
    public MediaSession.QueueItem c;

    public m97(o47 o47Var, long j) {
        if (j == -1) {
            nn6.k("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = o47Var;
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
        return ny6.p(sb, this.b, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public m97(Parcel parcel) {
        this.a = o47.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
