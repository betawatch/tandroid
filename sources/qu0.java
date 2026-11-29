// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qu0 implements rfc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qu0(int i, long j, rfc rfcVar, TLRPC.WallPaper wallPaper) {
        this.d = rfcVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rfc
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
                u2c u2cVar = (u2c) obj3;
                bl3 bl3Var = (bl3) obj2;
                Boolean bool = (Boolean) obj;
                if (u2cVar != null) {
                    u2cVar.finishFragment();
                    bl3Var.removeSelfFromStack();
                } else {
                    bl3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j));
                        str = nec.l(Y1);
                        chat = Y1;
                    } else {
                        TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
                        if (N0 == null) {
                            str = "";
                            chat = N0;
                        } else {
                            str = N0.title;
                            chat = N0;
                        }
                    }
                    d41 b0 = d41.b0(S);
                    SpannableStringBuilder S2 = hm.S2(nd6.a0(null, null, bool.booleanValue() ? 2131752937 : 2131752936, str));
                    b0.getClass();
                    b0.V(Arrays.asList(chat), S2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                rfc rfcVar = (rfc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                fyc fycVar = (fyc) obj;
                if (fycVar == null) {
                    ep5 b2 = ep5.b(wallPaper.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.A1 = false;
                    Point point = hm.q;
                    imageReceiver.d0(b2, (Math.min(point.x, point.y) / hm.p) + "_" + (Math.max(point.x, point.y) / hm.p) + "_f", null, ".jpg", wallPaper, 1);
                    imageReceiver.h1 = new lg((Object) rfcVar, this.b, this.c, (byte) 3);
                    dp5.z().I(imageReceiver, null);
                    break;
                } else {
                    rfcVar.a(fycVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    av7.g(j);
                    av7.d.remove(av7.a(i, j));
                    av7.c();
                    av7.s(2131749500, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                } else {
                    v31 G = av7.h().G(R.raw.contact_check, 3, nd6.a0(null, null, 2131749540, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ qu0(u2c u2cVar, bl3 bl3Var, long j, int i) {
        this.d = u2cVar;
        this.e = bl3Var;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ qu0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
