// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sv5 extends c4 {
    public static final Parcelable.Creator<sv5> CREATOR = new i9f((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.h(parcel, 2, this.a);
        u2f.l(parcel, 4, this.b);
        u2f.l(parcel, 5, this.c);
        u2f.h(parcel, 6, this.d);
        boolean z = this.e;
        u2f.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        u2f.l(parcel, 8, this.f);
        u2f.s(parcel, r);
    }
}
