// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bv5 extends e4 {
    public static final Parcelable.Creator<bv5> CREATOR = new edi((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.h(parcel, 2, this.a);
        c9i.l(parcel, 4, this.b);
        c9i.l(parcel, 5, this.c);
        c9i.h(parcel, 6, this.d);
        boolean z = this.e;
        c9i.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        c9i.l(parcel, 8, this.f);
        c9i.s(parcel, r);
    }
}
