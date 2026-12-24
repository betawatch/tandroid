// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ pt3(ut3 ut3Var, String str, byte b) {
        this.a = b;
        this.b = ut3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ut3 ut3Var = this.b;
        switch (b) {
            case 0:
                ut3Var.D(str);
                break;
            default:
                ut3Var.O = str;
                ns3 ns3Var = new ns3(voc.B0(voc.G0(str, null, null)), 0L, null, false);
                ns3Var.e = str;
                ns3Var.f = R.drawable.outline_ai_translate2;
                ut3Var.b(ns3Var);
                break;
        }
    }
}
