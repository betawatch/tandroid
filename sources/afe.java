// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class afe implements xfe {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ String b;
    public final /* synthetic */ bqd c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;

    public /* synthetic */ afe(Activity activity, String str, bqd bqdVar, boolean z, int i) {
        this.a = activity;
        this.b = str;
        this.c = bqdVar;
        this.d = z;
        this.e = i;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (tL_collectibleInfo == null) {
            gfe.j(w51.Y(), tL_error == null ? null : tL_error.text);
            return;
        }
        Activity activity = this.a;
        String str = this.b;
        bqd bqdVar = this.c;
        vz4 b = a05.b(activity, str, tL_collectibleInfo, bqdVar);
        if (this.d) {
            gfe.g(activity, this.e, b, str, tL_collectibleInfo, bqdVar);
        }
    }
}
