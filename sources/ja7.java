// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ja7 implements Parcelable {
    public static final Parcelable.Creator<ja7> CREATOR = new ha7((byte) 0);
    public final l57 a;
    public final long b;
    public MediaSession.QueueItem c;

    public ja7(l57 l57Var, long j) {
        if (j == -1) {
            to6.k("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = l57Var;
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
        return jz6.q(sb, this.b, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public ja7(Parcel parcel) {
        this.a = l57.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
