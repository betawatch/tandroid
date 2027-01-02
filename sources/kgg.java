// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kgg extends e4 implements ve9 {
    public static final Parcelable.Creator<kgg> CREATOR = new reg((byte) 10);
    public final ArrayList a;
    public final String b;

    public kgg(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // ve9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.n(parcel, 1, this.a);
        c9i.l(parcel, 2, this.b);
        c9i.s(parcel, r);
    }
}
