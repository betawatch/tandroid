// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kpf implements pj9 {
    public final String[] a;

    @Override // pj9
    public final void accept(Object obj, Object obj2) {
        xxh xxhVar = new xxh((TaskCompletionSource) obj2, (byte) 1);
        qdg qdgVar = (qdg) ((zai) obj).k();
        Parcel R = qdgVar.R();
        jmg.d(R, xxhVar);
        R.writeStringArray(this.a);
        qdgVar.W(R, 6);
    }

    public kpf(String[] strArr) {
        this.a = strArr;
    }
}
