// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ax1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ax1(cn7 cn7Var, long j, ArrayList arrayList, boolean z, int i, int i2) {
        this.f = cn7Var;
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
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.j0 = null;
                chatActivityEnterView.U0(true);
                vy1 vy1Var = chatActivityEnterView.I0;
                if (vy1Var != null) {
                    vy1Var.setText("");
                }
                zz1 zz1Var = chatActivityEnterView.R3;
                if (zz1Var != null) {
                    zz1Var.o(charSequence, this.c, this.d, this.e, this.b);
                    break;
                }
                break;
            case 1:
                ((cn7) obj2).V0(this.d, this.e, this.b, (ArrayList) obj, this.c);
                break;
            default:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof djd;
                int i = this.d;
                if (z) {
                    djd djdVar = (djd) tLObject;
                    mk7.w1(i).o4(djdVar.users, false);
                    mk7.w1(i).h4(djdVar.chats, false);
                    TL_stars.StarGift starGift = djdVar.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    }
                }
                boolean z2 = this.c;
                long j = this.b;
                if (tL_starGiftUnique == null || v38.p(tL_starGiftUnique) != z2 || (z2 && j != 0 && tL_starGiftUnique.getResellAmount(vk.b).b != j)) {
                    int i2 = this.e + 1;
                    if (i2 < v38.b.length) {
                        nm.i3(new zw1(i, i2, j, str, z2), r14[i2]);
                        break;
                    }
                }
                if (tL_starGiftUnique != null) {
                    c.F(i).D().j(tL_starGiftUnique);
                    h7b.v(i, false).b0(tL_starGiftUnique);
                    hn9.u0(i, tL_starGiftUnique);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ax1(TLObject tLObject, int i, boolean z, long j, int i2, String str) {
        this.f = tLObject;
        this.d = i;
        this.c = z;
        this.b = j;
        this.e = i2;
        this.h = str;
    }

    public /* synthetic */ ax1(ChatActivityEnterView chatActivityEnterView, CharSequence charSequence, boolean z, int i, int i2, long j) {
        this.f = chatActivityEnterView;
        this.h = charSequence;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = j;
    }
}
