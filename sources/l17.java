// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class l17 implements Parcelable {
    public static final Parcelable.Creator<l17> CREATOR = new j17((byte) 0);
    public final kw6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public l17(kw6 kw6Var, long j) {
        if (j == -1) {
            of6.i("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = kw6Var;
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

    public l17(Parcel parcel) {
        this.a = kw6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
