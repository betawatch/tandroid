// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class taf implements nbf {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ule c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;

    public /* synthetic */ taf(Activity activity, String str, ule uleVar, boolean z, int i) {
        this.a = activity;
        this.b = str;
        this.c = uleVar;
        this.d = z;
        this.e = i;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        dbd dbdVar = (dbd) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (dbdVar == null) {
            yaf.j(v41.Y(), tL_error == null ? null : tL_error.text);
            return;
        }
        Activity activity = this.a;
        String str = this.b;
        ule uleVar = this.c;
        xv4 b = cw4.b(activity, str, dbdVar, uleVar);
        if (this.d) {
            yaf.g(activity, this.e, b, str, dbdVar, uleVar);
        }
    }
}
