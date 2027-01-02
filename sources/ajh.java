// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ajh extends e4 {
    public static final Parcelable.Creator<ajh> CREATOR = new vbh(19);
    public final h5i[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public ajh(h5i[] h5iVarArr, String str, boolean z, Account account) {
        this.a = h5iVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ajh) {
            ajh ajhVar = (ajh) obj;
            if (y5i.a(this.b, ajhVar.b) && y5i.a(Boolean.valueOf(this.c), Boolean.valueOf(ajhVar.c)) && y5i.a(this.d, ajhVar.d) && Arrays.equals(this.a, ajhVar.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, Boolean.valueOf(this.c), this.d, Integer.valueOf(Arrays.hashCode(this.a))});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.o(parcel, 1, this.a, i);
        c9i.l(parcel, 2, this.b);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        c9i.k(parcel, 4, this.d, i);
        c9i.s(parcel, r);
    }
}
