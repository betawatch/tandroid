// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class o06 extends c4 {
    public static final Parcelable.Creator<o06> CREATOR = new ejf((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.h(parcel, 2, this.a);
        ucf.l(parcel, 4, this.b);
        ucf.l(parcel, 5, this.c);
        ucf.h(parcel, 6, this.d);
        boolean z = this.e;
        ucf.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        ucf.l(parcel, 8, this.f);
        ucf.s(parcel, r);
    }
}
