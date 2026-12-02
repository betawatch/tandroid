// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu0 implements vhc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cu0(int i, long j, vhc vhcVar, TLRPC.WallPaper wallPaper) {
        this.d = vhcVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vhc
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
                y4c y4cVar = (y4c) obj3;
                yk3 yk3Var = (yk3) obj2;
                Boolean bool = (Boolean) obj;
                if (y4cVar != null) {
                    y4cVar.finishFragment();
                    yk3Var.removeSelfFromStack();
                } else {
                    yk3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j));
                        str = rgc.l(X1);
                        chat = X1;
                    } else {
                        TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            chat = M0;
                        } else {
                            str = M0.title;
                            chat = M0;
                        }
                    }
                    p31 b0 = p31.b0(S);
                    SpannableStringBuilder T2 = gl.T2(ue6.a0(null, null, bool.booleanValue() ? 2131752961 : 2131752960, str));
                    b0.getClass();
                    b0.V(Arrays.asList(chat), T2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                vhc vhcVar = (vhc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                r0d r0dVar = (r0d) obj;
                if (r0dVar == null) {
                    iq5 b2 = iq5.b(wallPaper.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.A1 = false;
                    Point point = gl.q;
                    imageReceiver.d0(b2, (Math.min(point.x, point.y) / gl.p) + "_" + (Math.max(point.x, point.y) / gl.p) + "_f", null, ".jpg", wallPaper, 1);
                    imageReceiver.h1 = new kf((Object) vhcVar, this.b, this.c, (byte) 3);
                    hq5.z().I(imageReceiver, null);
                    break;
                } else {
                    vhcVar.a(r0dVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    dx7.g(j);
                    dx7.d.remove(dx7.a(i, j));
                    dx7.c();
                    dx7.s(2131749524, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                } else {
                    h31 G = dx7.h().G(R.raw.contact_check, 3, ue6.a0(null, null, 2131749564, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ cu0(y4c y4cVar, yk3 yk3Var, long j, int i) {
        this.d = y4cVar;
        this.e = yk3Var;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ cu0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
