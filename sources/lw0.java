// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class lw0 implements cxc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lw0(int i, long j, cxc cxcVar, TLRPC.WallPaper wallPaper) {
        this.d = cxcVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cxc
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
                gjc gjcVar = (gjc) obj3;
                eq3 eq3Var = (eq3) obj2;
                Boolean bool = (Boolean) obj;
                if (gjcVar != null) {
                    gjcVar.finishFragment();
                    eq3Var.removeSelfFromStack();
                } else {
                    eq3Var.finishFragment();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    if (j >= 0) {
                        TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(j));
                        str = lvc.l(b2);
                        chat = b2;
                    } else {
                        TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j));
                        if (O0 == null) {
                            str = "";
                            chat = O0;
                        } else {
                            str = O0.title;
                            chat = O0;
                        }
                    }
                    b61 b0 = b61.b0(T);
                    SpannableStringBuilder W2 = cn.W2(uo6.a0(null, null, bool.booleanValue() ? 2131752931 : 2131752930, str));
                    b0.getClass();
                    b0.V(Arrays.asList(chat), W2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                cxc cxcVar = (cxc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                ohd ohdVar = (ohd) obj;
                if (ohdVar == null) {
                    tz5 b3 = tz5.b(wallPaper.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.C1 = false;
                    Point point = cn.q;
                    imageReceiver.c0(b3, (Math.min(point.x, point.y) / cn.p) + "_" + (Math.max(point.x, point.y) / cn.p) + "_f", null, ".jpg", wallPaper, 1);
                    imageReceiver.k1 = new gh((Object) cxcVar, this.b, this.c, (byte) 3);
                    sz5.z().J(imageReceiver, null);
                    break;
                } else {
                    cxcVar.a(ohdVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    j88.g(j);
                    j88.d.remove(j88.a(i, j));
                    j88.c();
                    j88.s(2131749432, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                } else {
                    u51 G = j88.h().G(R.raw.contact_check, 3, uo6.a0(null, null, 2131749472, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ lw0(gjc gjcVar, eq3 eq3Var, long j, int i) {
        this.d = gjcVar;
        this.e = eq3Var;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ lw0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
