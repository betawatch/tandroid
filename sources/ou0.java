// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ou0 implements pic {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ou0(int i, long j, pic picVar, TLRPC.WallPaper wallPaper) {
        this.d = picVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pic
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
                q5c q5cVar = (q5c) obj3;
                rl3 rl3Var = (rl3) obj2;
                Boolean bool = (Boolean) obj;
                if (q5cVar != null) {
                    q5cVar.finishFragment();
                    rl3Var.removeSelfFromStack();
                } else {
                    rl3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(j));
                        str = lhc.l(X1);
                        chat = X1;
                    } else {
                        TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            chat = M0;
                        } else {
                            str = M0.title;
                            chat = M0;
                        }
                    }
                    b41 b0 = b41.b0(S);
                    SpannableStringBuilder T2 = ol.T2(of6.a0(null, null, bool.booleanValue() ? 2131752961 : 2131752960, str));
                    b0.getClass();
                    b0.V(Arrays.asList(chat), T2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                pic picVar = (pic) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                l1d l1dVar = (l1d) obj;
                if (l1dVar == null) {
                    cr5 b2 = cr5.b(wallPaper.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.A1 = false;
                    Point point = ol.q;
                    imageReceiver.d0(b2, (Math.min(point.x, point.y) / ol.p) + "_" + (Math.max(point.x, point.y) / ol.p) + "_f", null, ".jpg", wallPaper, 1);
                    imageReceiver.h1 = new sf((Object) picVar, this.b, this.c, (byte) 3);
                    br5.z().J(imageReceiver, null);
                    break;
                } else {
                    picVar.a(l1dVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    sx7.g(j);
                    sx7.d.remove(sx7.a(i, j));
                    sx7.c();
                    sx7.s(2131749524, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                } else {
                    t31 G = sx7.h().G(R.raw.contact_check, 3, of6.a0(null, null, 2131749564, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ ou0(q5c q5cVar, rl3 rl3Var, long j, int i) {
        this.d = q5cVar;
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
