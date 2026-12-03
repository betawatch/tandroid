// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l91 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ja1 b;

    public /* synthetic */ l91(ja1 ja1Var, byte b) {
        this.a = b;
        this.b = ja1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                ja1 ja1Var = this.b;
                me2 g1 = ja1Var.getMessagesController().g1(l.longValue(), false, null);
                TLRPC.Chat M0 = ja1Var.getMessagesController().M0(l);
                ja1Var.M = M0;
                if (g1 == null) {
                    ja1Var.N = l;
                    ja1Var.getMessagesController().e3(0, l.longValue(), true);
                    break;
                } else {
                    brc.l(M0, null, false, null, ja1Var.getParentActivity(), ja1Var, ja1Var.getAccountInstance());
                    break;
                }
            default:
                ja1.k0(this.b);
                break;
        }
    }
}
