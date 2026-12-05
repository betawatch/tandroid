// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class v36 extends c4 {
    public static final Parcelable.Creator<v36> CREATOR = new tsf((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final a0e e;

    public v36(long j, int i, boolean z, String str, a0e a0eVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = a0eVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v36)) {
            return false;
        }
        v36 v36Var = (v36) obj;
        return this.a == v36Var.a && this.b == v36Var.b && this.c == v36Var.c && k3f.a(this.d, v36Var.d) && k3f.a(this.e, v36Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder s = tg4.s("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            s.append("maxAge=");
            q2e.a(j, s);
        }
        int i = this.b;
        if (i != 0) {
            s.append(", ");
            if (i == 0) {
                str = "GRANULARITY_PERMISSION_LEVEL";
            } else if (i == 1) {
                str = "GRANULARITY_COARSE";
            } else {
                if (i != 2) {
                    ab8.i();
                    return null;
                }
                str = "GRANULARITY_FINE";
            }
            s.append(str);
        }
        if (this.c) {
            s.append(", bypass");
        }
        String str2 = this.d;
        if (str2 != null) {
            s.append(", moduleId=");
            s.append(str2);
        }
        a0e a0eVar = this.e;
        if (a0eVar != null) {
            s.append(", impersonation=");
            s.append(a0eVar);
        }
        s.append(']');
        return s.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        q6f.l(parcel, 4, this.d);
        q6f.k(parcel, 5, this.e, i);
        q6f.s(parcel, r);
    }
}
