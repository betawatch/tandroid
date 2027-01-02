// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class enf extends e4 {
    public final int a;
    public final int b;
    public final int c;
    public static final dg6 d = new dg6("VideoInfo", null);
    public static final Parcelable.Creator<enf> CREATOR = new w2h((byte) 9);

    public enf(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof enf)) {
            return false;
        }
        enf enfVar = (enf) obj;
        return this.b == enfVar.b && this.a == enfVar.a && this.c == enfVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        c9i.s(parcel, r);
    }
}
