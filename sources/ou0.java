// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ou0 implements qic {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ou0(int i, long j, qic qicVar, TLRPC.WallPaper wallPaper) {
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
                rl3 rl3Var = (rl3) obj2;
                Boolean bool = (Boolean) obj;
                if (r5cVar != null) {
                    r5cVar.finishFragment();
                    rl3Var.removeSelfFromStack();
                } else {
                    rl3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(j));
                        str = mhc.l(X1);
                        chat = X1;
                    } else {
                        TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            chat = M0;
                        } else {
                            str = M0.title;
                            chat = M0;
                        }
                    }
                    b41 b0 = b41.b0(S);
                    SpannableStringBuilder T2 = ol.T2(pf6.a0(null, null, bool.booleanValue() ? 2131752961 : 2131752960, str));
                    b0.getClass();
                    b0.V(Arrays.asList(chat), T2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                qic qicVar = (qic) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                m1d m1dVar = (m1d) obj;
                if (m1dVar == null) {
                    dr5 b2 = dr5.b(wallPaper.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.A1 = false;
                    Point point = ol.q;
                    imageReceiver.d0(b2, (Math.min(point.x, point.y) / ol.p) + "_" + (Math.max(point.x, point.y) / ol.p) + "_f", null, ".jpg", wallPaper, 1);
                    imageReceiver.h1 = new sf((Object) qicVar, this.b, this.c, (byte) 3);
                    cr5.z().J(imageReceiver, null);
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
                    t31 G = tx7.h().G(R.raw.contact_check, 3, pf6.a0(null, null, 2131749564, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ ou0(r5c r5cVar, rl3 rl3Var, long j, int i) {
        this.d = r5cVar;
        this.e = rl3Var;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ ou0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
