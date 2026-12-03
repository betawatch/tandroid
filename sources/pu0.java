// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pu0 implements qic {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pu0(int i, long j, qic qicVar, TLRPC.WallPaper wallPaper) {
        this.d = qicVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qic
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
                r5c r5cVar = (r5c) obj3;
                sl3 sl3Var = (sl3) obj2;
                Boolean bool = (Boolean) obj;
                if (r5cVar != null) {
                    r5cVar.finishFragment();
                    sl3Var.removeSelfFromStack();
                } else {
                    sl3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(j));
                        str = mhc.l(X1);
                        chat = X1;
                    } else {
                        TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            chat = M0;
                        } else {
                            str = M0.title;
                            chat = M0;
                        }
                    }
                    c41 b0 = c41.b0(S);
                    SpannableStringBuilder U2 = pl.U2(qf6.a0(null, null, bool.booleanValue() ? 2131752961 : 2131752960, str));
                    b0.getClass();
                    b0.V(Arrays.asList(chat), U2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                qic qicVar = (qic) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                m1d m1dVar = (m1d) obj;
                if (m1dVar == null) {
                    er5 b2 = er5.b(wallPaper.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.A1 = false;
                    Point point = pl.q;
                    imageReceiver.d0(b2, (Math.min(point.x, point.y) / pl.p) + "_" + (Math.max(point.x, point.y) / pl.p) + "_f", null, ".jpg", wallPaper, 1);
                    imageReceiver.h1 = new tf((Object) qicVar, this.b, this.c, (byte) 3);
                    dr5.z().J(imageReceiver, null);
                    break;
                } else {
                    qicVar.a(m1dVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    tx7.g(j);
                    tx7.d.remove(tx7.a(i, j));
                    tx7.c();
                    tx7.s(2131749524, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                } else {
                    u31 G = tx7.h().G(R.raw.contact_check, 3, qf6.a0(null, null, 2131749564, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ pu0(r5c r5cVar, sl3 sl3Var, long j, int i) {
        this.d = r5cVar;
        this.e = sl3Var;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ pu0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
