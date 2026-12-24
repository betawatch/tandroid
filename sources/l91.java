// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l91 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ l91(int i, b1 b1Var, sp7 sp7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = b1Var;
        this.d = sp7Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                o oVar = (o) this.c;
                int[] iArr = (int[]) this.d;
                float f = this.b;
                oVar.a(Float.valueOf((qhf.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (iArr[0] / f)), Boolean.FALSE);
                break;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new cs2(eVar.getContext(), chat, -chat2.id, new st2(eVar, this.b, chat2, chat, (byte) 0)));
                break;
            case 2:
                nw4 nw4Var = (nw4) this.c;
                kyc kycVar = (kyc) this.d;
                int i = this.b;
                nw4Var.u2 = ((Boolean) obj).booleanValue();
                nw4Var.dismiss();
                kycVar.a(Integer.valueOf(i));
                break;
            case 3:
                ((c18) this.c).o1((y08) this.d, this.b, (zs7) obj);
                break;
            case 4:
                sb9 sb9Var = (sb9) this.c;
                int i2 = this.b;
                ob9 ob9Var = (ob9) this.d;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = sb9Var.a;
                ogb ogbVar = sb9Var.e;
                ogbVar.a(i2, arrayList);
                ob9Var.g(true);
                sb9Var.f(true);
                sb9Var.r();
                TL_stars.TL_starGiftCollection c = ogbVar.c(i2);
                if (c != null) {
                    if (arrayList.size() <= 1) {
                        if (arrayList.size() == 1) {
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                            w51 R = d61.b0(eVar2).R(savedStarGift.gift.getDocument(), cn.W2(xo6.a0(null, null, 2131750274, meb.s1(savedStarGift.gift), c.title)));
                            R.s = false;
                            R.j();
                            break;
                        }
                    } else {
                        w51 R2 = d61.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), cn.W2(xo6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R2.s = false;
                        R2.j();
                        break;
                    }
                }
                break;
            case 5:
                cn.g3(new dh6(obj, this.c, this.b, this.d, (byte) 28));
                break;
            case 6:
                Utilities.i.b(new smb(this.c, this.b, obj, (Object) new ArrayList(), this.d, (byte) 0));
                break;
            case 7:
                cn.g3(new qxa(this.b, this.c, obj, this.d, (byte) 12));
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

    public /* synthetic */ l91(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ l91(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
