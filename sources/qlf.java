// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qlf implements xh9 {
    public final String[] a;

    @Override // xh9
    public final void accept(Object obj, Object obj2) {
        duh duhVar = new duh((TaskCompletionSource) obj2, (byte) 1);
        w9g w9gVar = (w9g) ((g7i) obj).k();
        Parcel R = w9gVar.R();
        pig.d(R, duhVar);
        R.writeStringArray(this.a);
        w9gVar.W(R, 6);
    }

    public qlf(String[] strArr) {
        this.a = strArr;
    }
}
