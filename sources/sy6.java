// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class sy6 implements Parcelable {
    public static final Parcelable.Creator<sy6> CREATOR = new qy6((byte) 0);
    public final rt6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public sy6(rt6 rt6Var, long j) {
        if (j == -1) {
            kr5.i("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = rt6Var;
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
        return uv6.p(sb, this.b, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public sy6(Parcel parcel) {
        this.a = rt6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
