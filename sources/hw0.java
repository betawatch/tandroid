// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hw0 implements ege {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hw0(int i, long j, ege egeVar, TLRPC.WallPaper wallPaper) {
        this.d = egeVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ege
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
                h2e h2eVar = (h2e) obj3;
                yp3 yp3Var = (yp3) obj2;
                Boolean bool = (Boolean) obj;
                if (h2eVar != null) {
                    h2eVar.finishFragment();
                    yp3Var.removeSelfFromStack();
                } else {
                    yp3Var.finishFragment();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    if (j >= 0) {
                        TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(j));
                        str = nee.l(b2);
                        chat = b2;
                    } else {
                        TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-j));
                        if (O0 == null) {
                            str = "";
                            chat = O0;
                        } else {
                            str = O0.title;
                            chat = O0;
                        }
                    }
                    w51 b0 = w51.b0(T);
                    SpannableStringBuilder X2 = an.X2(oo6.a0(null, null, bool.booleanValue() ? 2131752931 : 2131752930, str));
                    b0.getClass();
                    b0.V(Arrays.asList(chat), X2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                ege egeVar = (ege) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                q0f q0fVar = (q0f) obj;
                if (q0fVar == null) {
                    mz5 b3 = mz5.b(wallPaper.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.C1 = false;
                    Point point = an.q;
                    imageReceiver.c0(b3, (Math.min(point.x, point.y) / an.p) + "_" + (Math.max(point.x, point.y) / an.p) + "_f", null, ".jpg", wallPaper, 1);
                    imageReceiver.k1 = new fh((Object) egeVar, this.b, this.c, (byte) 3);
                    lz5.z().J(imageReceiver, null);
                    break;
                } else {
                    egeVar.a(q0fVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    e88.g(j);
                    e88.d.remove(e88.a(i, j));
                    e88.c();
                    e88.s(2131749432, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                } else {
                    p51 G = e88.h().G(R.raw.contact_check, 3, oo6.a0(null, null, 2131749472, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ hw0(h2e h2eVar, yp3 yp3Var, long j, int i) {
        this.d = h2eVar;
        this.e = yp3Var;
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
