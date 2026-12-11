// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class u27 implements Parcelable {
    public static final Parcelable.Creator<u27> CREATOR = new s27((byte) 0);
    public final ux6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public u27(ux6 ux6Var, long j) {
        if (j == -1) {
            ih6.i("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = ux6Var;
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
        return xz6.p(sb, this.b, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public u27(Parcel parcel) {
        this.a = ux6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
