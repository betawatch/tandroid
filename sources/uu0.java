// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class uu0 implements mkc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ uu0(int i, long j, mkc mkcVar, TLRPC.WallPaper wallPaper) {
        this.d = mkcVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mkc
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
                l7c l7cVar = (l7c) obj3;
                xl3 xl3Var = (xl3) obj2;
                Boolean bool = (Boolean) obj;
                if (l7cVar != null) {
                    l7cVar.finishFragment();
                    xl3Var.removeSelfFromStack();
                } else {
                    xl3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j));
                        str = ijc.l(X1);
                        chat = X1;
                    } else {
                        TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            chat = M0;
                        } else {
                            str = M0.title;
                            chat = M0;
                        }
                    }
                    h41 b0 = h41.b0(S);
                    SpannableStringBuilder U2 = ul.U2(fg6.a0(null, null, bool.booleanValue() ? 2131752962 : 2131752961, str));
                    b0.getClass();
                    b0.V(Arrays.asList(chat), U2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                mkc mkcVar = (mkc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                j3d j3dVar = (j3d) obj;
                if (j3dVar == null) {
                    sr5 b2 = sr5.b(wallPaper.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.A1 = false;
                    Point point = ul.q;
                    imageReceiver.d0(b2, (Math.min(point.x, point.y) / ul.p) + "_" + (Math.max(point.x, point.y) / ul.p) + "_f", null, ".jpg", wallPaper, 1);
                    imageReceiver.h1 = new zf((Object) mkcVar, this.b, this.c, (byte) 3);
                    rr5.z().J(imageReceiver, null);
                    break;
                } else {
                    mkcVar.a(j3dVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    jz7.g(j);
                    jz7.d.remove(jz7.a(i, j));
                    jz7.c();
                    jz7.s(2131749525, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                } else {
                    z31 G = jz7.h().G(R.raw.contact_check, 3, fg6.a0(null, null, 2131749565, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ uu0(l7c l7cVar, xl3 xl3Var, long j, int i) {
        this.d = l7cVar;
        this.e = xl3Var;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ uu0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
