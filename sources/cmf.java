// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class cmf extends c4 {
    public static final Parcelable.Creator<cmf> CREATOR = new zcf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.m(parcel, 1, this.a);
        q6f.g(parcel, 2, this.b);
        q6f.k(parcel, 3, this.c, i);
        q6f.c(parcel, 4, this.d);
        q6f.s(parcel, r);
    }
}
