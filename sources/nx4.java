// default package

import android.os.Bundle;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qkc b;

    public /* synthetic */ nx4(qkc qkcVar, byte b) {
        this.a = b;
        this.b = qkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qkc qkcVar = this.b;
        switch (b) {
            case 0:
                if (qkcVar.getParentLayout() != null) {
                    qkcVar.L = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", qkcVar.a);
                    yx1 yx1Var = new yx1(bundle);
                    yx1Var.Ra = true;
                    qkcVar.presentFragment(yx1Var);
                    break;
                }
                break;
            case 1:
                qkcVar.G0();
                qkcVar.K0();
                break;
            case 2:
                qkcVar.G0();
                break;
            case 3:
                qkcVar.a1(true);
                break;
            case 4:
                qkcVar.E0 = null;
                qkcVar.h1(true, false);
                break;
            case 5:
                qkcVar.finishPreviewFragment();
                break;
            default:
                qkcVar.R.postOnAnimation(new nx4(qkcVar, (byte) 2));
                break;
        }
    }
}
