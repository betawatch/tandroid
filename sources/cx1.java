// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx1 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ cx1(zk7 zk7Var, long j, ArrayList arrayList, boolean z, int i, int i2) {
        this.f = zk7Var;
        this.b = j;
        this.h = arrayList;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = null;
        Object obj = this.h;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                CharSequence charSequence = (CharSequence) obj;
                int i = ChatActivityEnterView.W7;
                chatActivityEnterView.g0 = null;
                chatActivityEnterView.Q0(true);
                az1 az1Var = chatActivityEnterView.F0;
                if (az1Var != null) {
                    az1Var.setText("");
                }
                e02 e02Var = chatActivityEnterView.O3;
                if (e02Var != null) {
                    e02Var.v(charSequence, this.c, this.d, this.e, this.b);
                    break;
                }
                break;
            case 1:
                ((zk7) obj2).R0(this.d, this.e, this.b, (ArrayList) obj, this.c);
                break;
            default:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof TL_stars.TL_payments_uniqueStarGift;
                int i2 = this.d;
                if (z) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    li7.s1(i2).k4(tL_payments_uniqueStarGift.users, false);
                    li7.s1(i2).d4(tL_payments_uniqueStarGift.chats, false);
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    }
                }
                boolean z2 = this.c;
                long j = this.b;
                if (tL_starGiftUnique == null || q08.p(tL_starGiftUnique) != z2 || (z2 && j != 0 && tL_starGiftUnique.getResellAmount(ik.b).b != j)) {
                    int i3 = this.e + 1;
                    if (i3 < q08.b.length) {
                        am.g3(new bx1(i2, i3, j, str, z2), r14[i3]);
                        break;
                    }
                }
                if (tL_starGiftUnique != null) {
                    c.D(i2).B().i(tL_starGiftUnique);
                    o5b.v(i2, false).b0(tL_starGiftUnique);
                    bl9.q0(i2, tL_starGiftUnique);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cx1(TLObject tLObject, int i, boolean z, long j, int i2, String str) {
        this.f = tLObject;
        this.d = i;
        this.c = z;
        this.b = j;
        this.e = i2;
        this.h = str;
    }

    public /* synthetic */ cx1(ChatActivityEnterView chatActivityEnterView, CharSequence charSequence, boolean z, int i, int i2, long j) {
        this.f = chatActivityEnterView;
        this.h = charSequence;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = j;
    }
}
