// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ded extends c4 implements tj9 {
    public static final Parcelable.Creator<ded> CREATOR = new kcd((byte) 10);
    public final ArrayList a;
    public final String b;

    public ded(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // tj9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.n(parcel, 1, this.a);
        w4f.l(parcel, 2, this.b);
        w4f.s(parcel, r);
    }
}
