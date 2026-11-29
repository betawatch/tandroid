// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i71 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ i71(int i, c1 c1Var, pd7 pd7Var) {
        this.a = (byte) 6;
        this.b = i;
        this.c = c1Var;
        this.d = pd7Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                p pVar = (p) this.c;
                int[] iArr = (int[]) this.d;
                float f = this.b;
                pVar.a(Float.valueOf((owe.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (iArr[0] / f)), Boolean.FALSE);
                break;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new qo2(eVar.getContext(), chat, -chat2.id, new fq2(eVar, this.b, chat2, chat, (byte) 0)));
                break;
            case 2:
                so4 so4Var = (so4) this.c;
                rfc rfcVar = (rfc) this.d;
                int i = this.b;
                so4Var.v2 = ((Boolean) obj).booleanValue();
                so4Var.dismiss();
                rfcVar.a(Integer.valueOf(i));
                break;
            case 3:
                uw8 uw8Var = (uw8) this.c;
                int i2 = this.b;
                qw8 qw8Var = (qw8) this.d;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = uw8Var.a;
                uza uzaVar = uw8Var.e;
                uzaVar.a(i2, arrayList);
                qw8Var.f(true);
                uw8Var.f(true);
                uw8Var.o();
                TL_stars.TL_starGiftCollection c = uzaVar.c(i2);
                if (c != null) {
                    if (arrayList.size() <= 1) {
                        if (arrayList.size() == 1) {
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                            v31 R = d41.b0(eVar2).R(savedStarGift.gift.getDocument(), hm.S2(nd6.a0(null, null, 2131750322, sxa.u1(savedStarGift.gift), c.title)));
                            R.s = false;
                            R.j();
                            break;
                        }
                    } else {
                        v31 R2 = d41.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), hm.S2(nd6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R2.s = false;
                        R2.j();
                        break;
                    }
                }
                break;
            case 4:
                hm.c3(new v56(obj, this.c, this.b, this.d, (byte) 27));
                break;
            case 5:
                Utilities.i.c(new o97(this.c, this.b, obj, (Object) new ArrayList(), this.d, (byte) 28));
                break;
            case 6:
                hm.c3(new yha(this.b, this.c, obj, this.d, (byte) 9));
                break;
            default:
                boolean[] zArr = (boolean[]) this.c;
                int i3 = this.b;
                Runnable runnable = (Runnable) this.d;
                zArr[i3] = ((Boolean) obj).booleanValue();
                runnable.run();
                break;
        }
    }

    public /* synthetic */ i71(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ i71(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
