// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nv0 implements yvc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ nv0(int i, long j, yvc yvcVar, TLRPC.WallPaper wallPaper) {
        this.d = yvcVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yvc
    public final void a(Object obj) {
        String str;
        TLRPC.Chat chat;
        byte b = this.a;
        int i = this.b;
        long j = this.c;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                lic licVar = (lic) obj3;
                bp3 bp3Var = (bp3) obj2;
                Boolean bool = (Boolean) obj;
                if (licVar != null) {
                    licVar.finishFragment();
                    bp3Var.removeSelfFromStack();
                } else {
                    bp3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j));
                        str = muc.l(X1);
                        chat = X1;
                    } else {
                        TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            chat = M0;
                        } else {
                            str = M0.title;
                            chat = M0;
                        }
                    }
                    d51 b0 = d51.b0(S);
                    SpannableStringBuilder V2 = cm.V2(on6.a0(null, null, bool.booleanValue() ? 2131752963 : 2131752962, str));
                    b0.getClass();
                    b0.V(Arrays.asList(chat), V2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                yvc yvcVar = (yvc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                jgd jgdVar = (jgd) obj;
                if (jgdVar == null) {
                    qy5 b2 = qy5.b(wallPaper.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.C1 = false;
                    Point point = cm.q;
                    imageReceiver.c0(b2, (Math.min(point.x, point.y) / cm.p) + "_" + (Math.max(point.x, point.y) / cm.p) + "_f", null, ".jpg", wallPaper, 1);
                    imageReceiver.k1 = new gg((Object) yvcVar, this.b, this.c, (byte) 3);
                    py5.z().J(imageReceiver, null);
                    break;
                } else {
                    yvcVar.a(jgdVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    r78.g(j);
                    r78.d.remove(r78.a(i, j));
                    r78.c();
                    r78.s(2131749475, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                } else {
                    w41 G = r78.h().G(R.raw.contact_check, 3, on6.a0(null, null, 2131749515, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ nv0(lic licVar, bp3 bp3Var, long j, int i) {
        this.d = licVar;
        this.e = bp3Var;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ nv0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
