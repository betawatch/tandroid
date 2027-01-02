// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class if6 extends e4 {
    public static final Parcelable.Creator<if6> CREATOR = new vsi((byte) 15);
    public final ArrayList a;
    public final boolean b;
    public final boolean c;

    public if6(ArrayList arrayList, boolean z, boolean z2) {
        this.a = arrayList;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.p(parcel, 1, DesugarCollections.unmodifiableList(this.a));
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        c9i.s(parcel, r);
    }
}
