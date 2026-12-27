// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ca7 implements Parcelable {
    public static final Parcelable.Creator<ca7> CREATOR = new aa7((byte) 0);
    public final f57 a;
    public final long b;
    public MediaSession.QueueItem c;

    public ca7(f57 f57Var, long j) {
        if (j == -1) {
            no6.j("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = f57Var;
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
        return cz6.q(sb, this.b, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public ca7(Parcel parcel) {
        this.a = f57.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
