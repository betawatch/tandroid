// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt0 implements gfc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qt0(int i, long j, gfc gfcVar, TLRPC.WallPaper wallPaper) {
        this.d = gfcVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gfc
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
                k2c k2cVar = (k2c) obj3;
                dk3 dk3Var = (dk3) obj2;
                Boolean bool = (Boolean) obj;
                if (k2cVar != null) {
                    k2cVar.finishFragment();
                    dk3Var.removeSelfFromStack();
                } else {
                    dk3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(j));
                        str = cec.l(X1);
                        chat = X1;
                    } else {
                        TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            chat = M0;
                        } else {
                            str = M0.title;
                            chat = M0;
                        }
                    }
                    e31 b0 = e31.b0(S);
                    SpannableStringBuilder T2 = gl.T2(sc6.a0(null, null, bool.booleanValue() ? 2131752961 : 2131752960, str));
                    b0.getClass();
                    b0.V(Arrays.asList(chat), T2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                gfc gfcVar = (gfc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                vxc vxcVar = (vxc) obj;
                if (vxcVar == null) {
                    io5 b2 = io5.b(wallPaper.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.A1 = false;
                    Point point = gl.q;
                    imageReceiver.d0(b2, (Math.min(point.x, point.y) / gl.p) + "_" + (Math.max(point.x, point.y) / gl.p) + "_f", null, ".jpg", wallPaper, 1);
                    imageReceiver.h1 = new kf((Object) gfcVar, this.b, this.c, (byte) 3);
                    ho5.z().I(imageReceiver, null);
                    break;
                } else {
                    gfcVar.a(vxcVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    qu7.g(j);
                    qu7.d.remove(qu7.a(i, j));
                    qu7.c();
                    qu7.s(2131749524, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                } else {
                    w21 G = qu7.h().G(R.raw.contact_check, 3, sc6.a0(null, null, 2131749564, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ qt0(k2c k2cVar, dk3 dk3Var, long j, int i) {
        this.d = k2cVar;
        this.e = dk3Var;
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
