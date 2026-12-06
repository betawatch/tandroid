// default package

import android.os.Bundle;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class tr4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l7c b;

    public /* synthetic */ tr4(l7c l7cVar, byte b) {
        this.a = b;
        this.b = l7cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l7c l7cVar = this.b;
        switch (b) {
            case 0:
                if (l7cVar.getParentLayout() != null) {
                    l7cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", l7cVar.a);
                    gw1 gw1Var = new gw1(bundle);
                    gw1Var.Ia = true;
                    l7cVar.presentFragment(gw1Var);
                    break;
                }
                break;
            case 1:
                l7cVar.y0();
                l7cVar.C0();
                break;
            case 2:
                l7cVar.y0();
                break;
            case 3:
                l7cVar.S0(true);
                break;
            case 4:
                l7cVar.B0 = null;
                l7cVar.Z0(true, false);
                break;
            case 5:
                l7cVar.finishPreviewFragment();
                break;
            default:
                l7cVar.O.postOnAnimation(new tr4(l7cVar, (byte) 2));
                break;
        }
    }
}
