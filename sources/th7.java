// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class th7 extends e4 {
    public static final Parcelable.Creator<th7> CREATOR = new ty6((byte) 29);
    public final boolean a;
    public final int b;

    public th7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        c9i.s(parcel, r);
    }
}
