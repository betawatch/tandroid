// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hw0 implements qhe {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hw0(int i, long j, qhe qheVar, TLRPC.WallPaper wallPaper) {
        this.d = qheVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qhe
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
                u3e u3eVar = (u3e) obj3;
                zp3 zp3Var = (zp3) obj2;
                Boolean bool = (Boolean) obj;
                if (u3eVar != null) {
                    u3eVar.finishFragment();
                    zp3Var.removeSelfFromStack();
                } else {
                    zp3Var.finishFragment();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    if (j >= 0) {
                        TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j));
                        str = zfe.l(b2);
                        chat = b2;
                    } else {
                        TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
                        if (O0 == null) {
                            str = "";
                            chat = O0;
                        } else {
                            str = O0.title;
                            chat = O0;
                        }
                    }
                    x51 b0 = x51.b0(T);
                    SpannableStringBuilder X2 = an.X2(qo6.a0(null, null, bool.booleanValue() ? 2131752931 : 2131752930, str));
                    b0.getClass();
                    b0.V(Arrays.asList(chat), X2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                qhe qheVar = (qhe) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                f2f f2fVar = (f2f) obj;
                if (f2fVar == null) {
                    oz5 b3 = oz5.b(wallPaper.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.C1 = false;
                    Point point = an.q;
                    imageReceiver.c0(b3, (Math.min(point.x, point.y) / an.p) + "_" + (Math.max(point.x, point.y) / an.p) + "_f", null, ".jpg", wallPaper, 1);
                    imageReceiver.k1 = new fh((Object) qheVar, this.b, this.c, (byte) 3);
                    nz5.z().J(imageReceiver, null);
                    break;
                } else {
                    qheVar.a(f2fVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    b98.g(j);
                    b98.d.remove(b98.a(i, j));
                    b98.c();
                    b98.s(2131749432, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                } else {
                    q51 G = b98.h().G(R.raw.contact_check, 3, qo6.a0(null, null, 2131749472, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ hw0(u3e u3eVar, zp3 zp3Var, long j, int i) {
        this.d = u3eVar;
        this.e = zp3Var;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ hw0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
