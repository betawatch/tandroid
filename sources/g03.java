// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g03 extends e4 {
    public static final Parcelable.Creator<g03> CREATOR = new g41((byte) 11);
    public final String a;
    public final Bundle b;
    public final Bundle c;
    public final String d;
    public final String e;
    public final ResultReceiver f;

    public g03(String str, Bundle bundle, Bundle bundle2, String str2, String str3, ResultReceiver resultReceiver) {
        str.getClass();
        bundle.getClass();
        bundle2.getClass();
        this.a = str;
        this.b = bundle;
        this.c = bundle2;
        this.d = str2;
        this.e = str3;
        this.f = resultReceiver;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 1, this.a);
        c9i.b(parcel, 2, this.b);
        c9i.b(parcel, 3, this.c);
        c9i.l(parcel, 4, this.d);
        c9i.l(parcel, 5, this.e);
        c9i.k(parcel, 6, this.f, i);
        c9i.s(parcel, r);
    }
}
