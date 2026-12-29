// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class a57 implements Parcelable {
    public static final Parcelable.Creator<a57> CREATOR = new y47((byte) 0);
    public final c07 a;
    public final long b;
    public MediaSession.QueueItem c;

    public a57(c07 c07Var, long j) {
        if (j == -1) {
            ej6.j("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = c07Var;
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
        return zt6.r(sb, this.b, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public a57(Parcel parcel) {
        this.a = c07.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
