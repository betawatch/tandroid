// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f91 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f91(int i, b1 b1Var, np7 np7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = b1Var;
        this.d = np7Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                o oVar = (o) this.c;
                int[] iArr = (int[]) this.d;
                float f = this.b;
                oVar.a(Float.valueOf((x0h.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (iArr[0] / f)), Boolean.FALSE);
                break;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new ur2(eVar.getContext(), chat, -chat2.id, new kt2(eVar, this.b, chat2, chat, (byte) 0)));
                break;
            case 2:
                hw4 hw4Var = (hw4) this.c;
                qhe qheVar = (qhe) this.d;
                int i = this.b;
                hw4Var.u2 = ((Boolean) obj).booleanValue();
                hw4Var.dismiss();
                qheVar.a(Integer.valueOf(i));
                break;
            case 3:
                ((y08) this.c).o1((u08) this.d, this.b, (vs7) obj);
                break;
            case 4:
                ob9 ob9Var = (ob9) this.c;
                int i2 = this.b;
                kb9 kb9Var = (kb9) this.d;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = ob9Var.a;
                igb igbVar = ob9Var.e;
                igbVar.a(i2, arrayList);
                kb9Var.g(true);
                ob9Var.f(true);
                ob9Var.r();
                TL_stars.TL_starGiftCollection c = igbVar.c(i2);
                if (c != null) {
                    if (arrayList.size() <= 1) {
                        if (arrayList.size() == 1) {
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                            q51 R = x51.b0(eVar2).R(savedStarGift.gift.getDocument(), an.X2(qo6.a0(null, null, 2131750273, geb.s1(savedStarGift.gift), c.title)));
                            R.s = false;
                            R.j();
                            break;
                        }
                    } else {
                        q51 R2 = x51.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), an.X2(qo6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R2.s = false;
                        R2.j();
                        break;
                    }
                }
                break;
            case 5:
                an.h3(new wg6(obj, this.c, this.b, this.d, (byte) 28));
                break;
            case 6:
                Utilities.i.b(new lmb(this.c, this.b, obj, (Object) new ArrayList(), this.d, (byte) 0));
                break;
            case 7:
                an.h3(new ixa(this.b, this.c, obj, this.d, (byte) 12));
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

    public /* synthetic */ f91(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ f91(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
