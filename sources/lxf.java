// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lxf implements ma9 {
    public final String[] a;

    public /* synthetic */ lxf(mb4 mb4Var, String[] strArr) {
        this.a = strArr;
    }

    @Override // ma9
    public final void accept(Object obj, Object obj2) {
        e5i e5iVar = new e5i((TaskCompletionSource) obj2, (byte) 1);
        zkg zkgVar = (zkg) ((gii) obj).k();
        Parcel R = zkgVar.R();
        rtg.d(R, e5iVar);
        R.writeStringArray(this.a);
        zkgVar.W(R, 6);
    }

    public lxf(String[] strArr) {
        this.a = strArr;
    }
}
