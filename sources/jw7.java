// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class jw7 extends c4 {
    public static final Parcelable.Creator<jw7> CREATOR = new zyf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public jw7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        ucf.l(parcel, 4, this.c);
        ucf.s(parcel, r);
    }
}
