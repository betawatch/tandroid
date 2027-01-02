// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class t8h extends e4 {
    public static final Parcelable.Creator<t8h> CREATOR = new w2h((byte) 24);
    public final int a;
    public final p2h b;

    public t8h(int i, p2h p2hVar) {
        this.a = i;
        this.b = p2hVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9i.k(parcel, 3, this.b, i);
        c9i.s(parcel, r);
    }
}
