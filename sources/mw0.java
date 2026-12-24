// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw0 implements kyc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mw0(int i, long j, kyc kycVar, TLRPC.WallPaper wallPaper) {
        this.d = kycVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kyc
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
                qkc qkcVar = (qkc) obj3;
                gq3 gq3Var = (gq3) obj2;
                Boolean bool = (Boolean) obj;
                if (qkcVar != null) {
                    qkcVar.finishFragment();
                    gq3Var.removeSelfFromStack();
                } else {
                    gq3Var.finishFragment();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    if (j >= 0) {
                        TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(j));
                        str = uwc.l(a2);
                        chat = a2;
                    } else {
                        TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
                        if (N0 == null) {
                            str = "";
                            chat = N0;
                        } else {
                            str = N0.title;
                            chat = N0;
                        }
                    }
                    d61 b0 = d61.b0(T);
                    SpannableStringBuilder W2 = cn.W2(xo6.a0(null, null, bool.booleanValue() ? 2131752931 : 2131752930, str));
                    b0.getClass();
                    b0.V(Arrays.asList(chat), W2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                kyc kycVar = (kyc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                xid xidVar = (xid) obj;
                if (xidVar == null) {
                    xz5 b2 = xz5.b(wallPaper.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.C1 = false;
                    Point point = cn.q;
                    imageReceiver.c0(b2, (Math.min(point.x, point.y) / cn.p) + "_" + (Math.max(point.x, point.y) / cn.p) + "_f", null, ".jpg", wallPaper, 1);
                    imageReceiver.k1 = new gh((Object) kycVar, this.b, this.c, (byte) 3);
                    wz5.z().J(imageReceiver, null);
                    break;
                } else {
                    kycVar.a(xidVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    g98.g(j);
                    g98.d.remove(g98.a(i, j));
                    g98.c();
                    g98.s(2131749429, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                } else {
                    w51 G = g98.h().G(R.raw.contact_check, 3, xo6.a0(null, null, 2131749469, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ mw0(qkc qkcVar, gq3 gq3Var, long j, int i) {
        this.d = qkcVar;
        this.e = gq3Var;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ mw0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
