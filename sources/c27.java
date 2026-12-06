// default package

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class c27 implements Parcelable {
    public static final Parcelable.Creator<c27> CREATOR = new a27((byte) 0);
    public final bx6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public c27(bx6 bx6Var, long j) {
        if (j == -1) {
            eg6.i("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.a = bx6Var;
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
        return ez6.p(sb, this.b, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public c27(Parcel parcel) {
        this.a = bx6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
