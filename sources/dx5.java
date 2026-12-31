// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class dx5 extends e4 {
    public static final Parcelable.Creator<dx5> CREATOR = new kdi((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.h(parcel, 2, this.a);
        o8i.l(parcel, 4, this.b);
        o8i.l(parcel, 5, this.c);
        o8i.h(parcel, 6, this.d);
        boolean z = this.e;
        o8i.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        o8i.l(parcel, 8, this.f);
        o8i.s(parcel, r);
    }
}
