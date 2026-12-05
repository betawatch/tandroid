// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pu0 implements fkc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pu0(int i, long j, fkc fkcVar, TLRPC.WallPaper wallPaper) {
        this.d = fkcVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fkc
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
                f7c f7cVar = (f7c) obj3;
                rl3 rl3Var = (rl3) obj2;
                Boolean bool = (Boolean) obj;
                if (f7cVar != null) {
                    f7cVar.finishFragment();
                    rl3Var.removeSelfFromStack();
                } else {
                    rl3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(j));
                        str = bjc.l(X1);
                        chat = X1;
                    } else {
                        TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            chat = M0;
                        } else {
                            str = M0.title;
                            chat = M0;
                        }
                    }
                    c41 b0 = c41.b0(S);
                    SpannableStringBuilder U2 = pl.U2(ag6.a0(null, null, bool.booleanValue() ? 2131752961 : 2131752960, str));
                    b0.getClass();
                    b0.V(Arrays.asList(chat), U2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                fkc fkcVar = (fkc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                c3d c3dVar = (c3d) obj;
                if (c3dVar == null) {
                    lr5 b2 = lr5.b(wallPaper.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.A1 = false;
                    Point point = pl.q;
                    imageReceiver.d0(b2, (Math.min(point.x, point.y) / pl.p) + "_" + (Math.max(point.x, point.y) / pl.p) + "_f", null, ".jpg", wallPaper, 1);
                    imageReceiver.h1 = new tf((Object) fkcVar, this.b, this.c, (byte) 3);
                    kr5.z().J(imageReceiver, null);
                    break;
                } else {
                    fkcVar.a(c3dVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    cz7.g(j);
                    cz7.d.remove(cz7.a(i, j));
                    cz7.c();
                    cz7.s(2131749524, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                } else {
                    u31 G = cz7.h().G(R.raw.contact_check, 3, ag6.a0(null, null, 2131749564, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ pu0(f7c f7cVar, rl3 rl3Var, long j, int i) {
        this.d = f7cVar;
        this.e = rl3Var;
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
