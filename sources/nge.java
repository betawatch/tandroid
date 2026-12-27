// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nge implements jhe {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ String b;
    public final /* synthetic */ krd c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;

    public /* synthetic */ nge(Activity activity, String str, krd krdVar, boolean z, int i) {
        this.a = activity;
        this.b = str;
        this.c = krdVar;
        this.d = z;
        this.e = i;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (tL_collectibleInfo == null) {
            tge.j(x51.Y(), tL_error == null ? null : tL_error.text);
            return;
        }
        Activity activity = this.a;
        String str = this.b;
        krd krdVar = this.c;
        wz4 b = b05.b(activity, str, tL_collectibleInfo, krdVar);
        if (this.d) {
            tge.g(activity, this.e, b, str, tL_collectibleInfo, krdVar);
        }
    }
}
