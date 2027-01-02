// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lv1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ lv1(hg7 hg7Var, long j, ArrayList arrayList, boolean z, int i, int i2) {
        this.f = hg7Var;
        this.b = j;
        this.h = arrayList;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kxc kxcVar = null;
        Object obj = this.h;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                CharSequence charSequence = (CharSequence) obj;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.j0 = null;
                chatActivityEnterView.V0(true);
                hx1 hx1Var = chatActivityEnterView.I0;
                if (hx1Var != null) {
                    hx1Var.setText("");
                }
                iy1 iy1Var = chatActivityEnterView.R3;
                if (iy1Var != null) {
                    iy1Var.P(charSequence, this.c, this.d, this.e, this.b);
                    break;
                }
                break;
            case 1:
                ((hg7) obj2).V0(this.d, this.e, this.b, (ArrayList) obj, this.c);
                break;
            default:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof csd;
                int i = this.d;
                if (z) {
                    csd csdVar = (csd) tLObject;
                    rd7.w1(i).o4(csdVar.users, false);
                    rd7.w1(i).h4(csdVar.chats, false);
                    cwc cwcVar = csdVar.gift;
                    if (cwcVar instanceof kxc) {
                        kxcVar = (kxc) cwcVar;
                    }
                }
                boolean z2 = this.c;
                long j = this.b;
                if (kxcVar == null || ww7.p(kxcVar) != z2 || (z2 && j != 0 && vci.c(kxcVar, xk.b).b != j)) {
                    int i2 = this.e + 1;
                    if (i2 < ww7.b.length) {
                        pm.i3(new kv1(i, i2, j, str, z2), r14[i2]);
                        break;
                    }
                }
                if (kxcVar != null) {
                    c.F(i).D().j(kxcVar);
                    nva.v(i, false).b0(kxcVar);
                    zd9.u0(i, kxcVar);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ lv1(TLObject tLObject, int i, boolean z, long j, int i2, String str) {
        this.f = tLObject;
        this.d = i;
        this.c = z;
        this.b = j;
        this.e = i2;
        this.h = str;
    }

    public /* synthetic */ lv1(ChatActivityEnterView chatActivityEnterView, CharSequence charSequence, boolean z, int i, int i2, long j) {
        this.f = chatActivityEnterView;
        this.h = charSequence;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = j;
    }
}
