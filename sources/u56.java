// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class u56 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ u56(int i, long j, mkc mkcVar, boolean z) {
        this.b = z;
        this.c = i;
        this.d = j;
        this.e = mkcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                ul.e3(new qp3((LaunchActivity) obj, tLObject, this.c, this.d, this.b));
                break;
            default:
                ul.e3(new qp3(tL_error, this.b, this.c, this.d, (mkc) obj));
                break;
        }
    }

    public /* synthetic */ u56(LaunchActivity launchActivity, int i, long j, boolean z) {
        this.e = launchActivity;
        this.c = i;
        this.d = j;
        this.b = z;
    }
}
