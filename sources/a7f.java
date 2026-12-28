// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a7f implements w7f {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ String b;
    public final /* synthetic */ wie c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;

    public /* synthetic */ a7f(Activity activity, String str, wie wieVar, boolean z, int i) {
        this.a = activity;
        this.b = str;
        this.c = wieVar;
        this.d = z;
        this.e = i;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        j8d j8dVar = (j8d) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (j8dVar == null) {
            f7f.j(u41.Y(), tL_error == null ? null : tL_error.text);
            return;
        }
        Activity activity = this.a;
        String str = this.b;
        wie wieVar = this.c;
        wv4 b = bw4.b(activity, str, j8dVar, wieVar);
        if (this.d) {
            f7f.g(activity, this.e, b, str, j8dVar, wieVar);
        }
    }
}
