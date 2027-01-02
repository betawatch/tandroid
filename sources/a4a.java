// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class a4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h4a b;

    public /* synthetic */ a4a(h4a h4aVar, byte b) {
        this.a = b;
        this.b = h4aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h4a h4aVar = this.b;
        switch (b) {
            case 0:
                h4aVar.W0(false);
                break;
            case 1:
                h4aVar.W0(true);
                break;
            case 2:
                h4aVar.dismiss();
                break;
            case 3:
                bta btaVar = new bta(h4aVar.getContext(), h4aVar.S1, h4aVar.T1, h4aVar.K0, null);
                long j = h4aVar.W1.id;
                String str = h4aVar.Z1;
                btaVar.r3 = true;
                nva.v(btaVar.a, false).H(j, new qe9(btaVar, str, (byte) 13));
                break;
            case 4:
                Context context = h4aVar.getContext();
                z00.X0(h4aVar.W1, h4aVar.K0, context);
                break;
            default:
                new exa(h4aVar.getContext(), h4aVar.K0).show();
                break;
        }
    }
}
