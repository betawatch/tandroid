// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class tg6 extends c4 {
    public static final Parcelable.Creator<tg6> CREATOR = new fqf((byte) 15);
    public final ArrayList a;
    public final boolean b;
    public final boolean c;

    public tg6(ArrayList arrayList, boolean z, boolean z2) {
        this.a = arrayList;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.p(parcel, 1, DesugarCollections.unmodifiableList(this.a));
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        y3f.s(parcel, r);
    }
}
