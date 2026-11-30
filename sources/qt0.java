// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt0 implements ngc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qt0(int i, long j, ngc ngcVar, TLRPC.WallPaper wallPaper) {
        this.d = ngcVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ngc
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
                r3c r3cVar = (r3c) obj3;
                gk3 gk3Var = (gk3) obj2;
                Boolean bool = (Boolean) obj;
                if (r3cVar != null) {
                    r3cVar.finishFragment();
                    gk3Var.removeSelfFromStack();
                } else {
                    gk3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(j));
                        str = jfc.l(X1);
                        chat = X1;
                    } else {
                        TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            chat = M0;
                        } else {
                            str = M0.title;
                            chat = M0;
                        }
                    }
                    e31 b0 = e31.b0(S);
                    SpannableStringBuilder T2 = hl.T2(xd6.a0(null, null, bool.booleanValue() ? 2131752961 : 2131752960, str));
                    b0.getClass();
                    b0.V(Arrays.asList(chat), T2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                ngc ngcVar = (ngc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                nzc nzcVar = (nzc) obj;
                if (nzcVar == null) {
                    mp5 b2 = mp5.b(wallPaper.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.A1 = false;
                    Point point = hl.q;
                    imageReceiver.d0(b2, (Math.min(point.x, point.y) / hl.p) + "_" + (Math.max(point.x, point.y) / hl.p) + "_f", null, ".jpg", wallPaper, 1);
                    imageReceiver.h1 = new lf((Object) ngcVar, this.b, this.c, (byte) 3);
                    lp5.z().I(imageReceiver, null);
                    break;
                } else {
                    ngcVar.a(nzcVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    yv7.g(j);
                    yv7.d.remove(yv7.a(i, j));
                    yv7.c();
                    yv7.s(2131749524, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                } else {
                    w21 G = yv7.h().G(R.raw.contact_check, 3, xd6.a0(null, null, 2131749564, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ qt0(r3c r3cVar, gk3 gk3Var, long j, int i) {
        this.d = r3cVar;
        this.e = gk3Var;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ qt0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
