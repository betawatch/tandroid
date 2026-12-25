// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class j91 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j91(int i, b1 b1Var, fp7 fp7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = b1Var;
        this.d = fp7Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                o oVar = (o) this.c;
                int[] iArr = (int[]) this.d;
                float f = this.b;
                oVar.a(Float.valueOf((igf.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (iArr[0] / f)), Boolean.FALSE);
                break;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new as2(eVar.getContext(), chat, -chat2.id, new qt2(eVar, this.b, chat2, chat, (byte) 0)));
                break;
            case 2:
                lw4 lw4Var = (lw4) this.c;
                cxc cxcVar = (cxc) this.d;
                int i = this.b;
                lw4Var.u2 = ((Boolean) obj).booleanValue();
                lw4Var.dismiss();
                cxcVar.a(Integer.valueOf(i));
                break;
            case 3:
                ((o08) this.c).o1((k08) this.d, this.b, (ls7) obj);
                break;
            case 4:
                ta9 ta9Var = (ta9) this.c;
                int i2 = this.b;
                pa9 pa9Var = (pa9) this.d;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = ta9Var.a;
                pfb pfbVar = ta9Var.e;
                pfbVar.a(i2, arrayList);
                pa9Var.g(true);
                ta9Var.f(true);
                ta9Var.r();
                TL_stars.TL_starGiftCollection c = pfbVar.c(i2);
                if (c != null) {
                    if (arrayList.size() <= 1) {
                        if (arrayList.size() == 1) {
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                            u51 R = b61.b0(eVar2).R(savedStarGift.gift.getDocument(), cn.W2(uo6.a0(null, null, 2131750273, ndb.s1(savedStarGift.gift), c.title)));
                            R.s = false;
                            R.j();
                            break;
                        }
                    } else {
                        u51 R2 = b61.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), cn.W2(uo6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R2.s = false;
                        R2.j();
                        break;
                    }
                }
                break;
            case 5:
                cn.g3(new bh6(obj, this.c, this.b, this.d, (byte) 28));
                break;
            case 6:
                Utilities.i.b(new tlb(this.c, this.b, obj, (Object) new ArrayList(), this.d, (byte) 0));
                break;
            case 7:
                cn.g3(new qwa(this.b, this.c, obj, this.d, (byte) 12));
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

    public /* synthetic */ j91(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ j91(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
