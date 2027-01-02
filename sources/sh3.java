// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class sh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ sh3(dk3 dk3Var, bf bfVar, TLObject tLObject, w8d w8dVar, jlb jlbVar, long j, bvb bvbVar, t7e t7eVar) {
        this.a = (byte) 0;
        this.c = dk3Var;
        this.d = bfVar;
        this.e = tLObject;
        this.f = w8dVar;
        this.h = jlbVar;
        this.b = j;
        this.n = bvbVar;
        this.r = t7eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.r;
        Object obj2 = this.n;
        Object obj3 = this.h;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        Object obj7 = this.c;
        switch (b) {
            case 0:
                ((dk3) obj7).a4((bf) obj6, (TLObject) obj5, (w8d) obj4, (jlb) obj3, this.b, (bvb) obj2, (t7e) obj);
                break;
            case 1:
                Context context = (Context) obj6;
                ave aveVar = (ave) obj5;
                ic9 ic9Var = new ic9(context, aveVar, this.b, (byte[]) obj4);
                ic9Var.F0((rhd) obj7);
                ic9Var.t1 = new ll2((Runnable) obj3, (d41) obj2, context, aveVar, (Runnable) obj, (byte) 14);
                ic9Var.show();
                break;
            case 2:
                bta btaVar = (bta) obj7;
                kxc kxcVar = (kxc) obj3;
                bvb bvbVar = (bvb) obj2;
                CharSequence charSequence = (CharSequence) obj;
                btaVar.getClass();
                byte b2 = 0;
                ((o11) obj4).c(false);
                ((bf) obj6).dismiss();
                if (!(((TLObject) obj5) instanceof uqd)) {
                    if (bvbVar != null) {
                        if (!"BALANCE_TOO_LOW".equalsIgnoreCase(bvbVar.text)) {
                            btaVar.j().f0(bvbVar, false);
                            break;
                        } else {
                            new dxa(btaVar.getContext(), btaVar.K0, this.b, 16, null, new npa((Object) btaVar, (Object) charSequence, (byte) 3), 0L).show();
                            break;
                        }
                    }
                } else {
                    int i = 0;
                    while (i < kxcVar.attributes.size()) {
                        if (kxcVar.attributes.get(i) instanceof uwc) {
                            kxcVar.attributes.remove(i);
                            i--;
                        }
                        i++;
                    }
                    btc btcVar = btaVar.C2;
                    btaVar.o2(kxcVar, btcVar != null ? btcVar.refunded : false, null, null);
                    pm.h3(new npa(btaVar, kxcVar, b2));
                    break;
                }
                break;
            case 3:
                fcf fcfVar = (fcf) obj7;
                n57 n57Var = (n57) obj6;
                y21 y21Var = (y21) obj2;
                fcfVar.getClass();
                a9c a9cVar = n57Var.k;
                a9cVar.translatedToLanguage = (String) obj5;
                a9cVar.translatedText = qaf.L0((h1d) obj4, (h1d) obj3);
                fcfVar.getMessagesStorage().e2(y21Var.a, n57Var.k);
                fcfVar.V.remove(y21Var);
                pm.i3((bd8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                break;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (sjf) obj);
                break;
        }
    }

    public /* synthetic */ sh3(bta btaVar, o11 o11Var, bf bfVar, TLObject tLObject, kxc kxcVar, bvb bvbVar, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = btaVar;
        this.f = o11Var;
        this.d = bfVar;
        this.e = tLObject;
        this.h = kxcVar;
        this.n = bvbVar;
        this.b = j;
        this.r = charSequence;
    }

    public /* synthetic */ sh3(fcf fcfVar, n57 n57Var, String str, h1d h1dVar, h1d h1dVar2, y21 y21Var, bd8 bd8Var, long j) {
        this.a = (byte) 3;
        this.c = fcfVar;
        this.d = n57Var;
        this.e = str;
        this.f = h1dVar;
        this.h = h1dVar2;
        this.n = y21Var;
        this.r = bd8Var;
        this.b = j;
    }

    public /* synthetic */ sh3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
        this.f = bArr;
        this.h = obj4;
        this.n = obj5;
        this.r = obj6;
    }
}
