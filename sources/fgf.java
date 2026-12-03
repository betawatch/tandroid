// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class fgf extends c4 implements tj9 {
    public static final Parcelable.Creator<fgf> CREATOR = new lbf(12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override // tj9
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 1, this.a, i);
        w4f.p(parcel, 2, this.b);
        w4f.m(parcel, 3, this.c);
        w4f.s(parcel, r);
    }
}
