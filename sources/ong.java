// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ong extends e4 {
    public static final Parcelable.Creator<ong> CREATOR = new wmg(6);
    public final zmg a;
    public final zmg b;

    public ong(zmg zmgVar, zmg zmgVar2) {
        this.a = zmgVar;
        this.b = zmgVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ong)) {
            return false;
        }
        ong ongVar = (ong) obj;
        return me1.d(this.a, ongVar.a) && me1.d(this.b, ongVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.k(parcel, 2, this.a, i);
        c9i.k(parcel, 3, this.b, i);
        c9i.s(parcel, r);
    }
}
