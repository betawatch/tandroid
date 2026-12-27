// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e91 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e91(int i, b1 b1Var, zo7 zo7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = b1Var;
        this.d = zo7Var;
    }

    @Override // ege
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                o oVar = (o) this.c;
                int[] iArr = (int[]) this.d;
                float f = this.b;
                oVar.a(Float.valueOf((lzg.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (iArr[0] / f)), Boolean.FALSE);
                break;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new tr2(eVar.getContext(), chat, -chat2.id, new jt2(eVar, this.b, chat2, chat, (byte) 0)));
                break;
            case 2:
                gw4 gw4Var = (gw4) this.c;
                ege egeVar = (ege) this.d;
                int i = this.b;
                gw4Var.u2 = ((Boolean) obj).booleanValue();
                gw4Var.dismiss();
                egeVar.a(Integer.valueOf(i));
                break;
            case 3:
                ((k08) this.c).o1((g08) this.d, this.b, (hs7) obj);
                break;
            case 4:
                pa9 pa9Var = (pa9) this.c;
                int i2 = this.b;
                la9 la9Var = (la9) this.d;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = pa9Var.a;
                jfb jfbVar = pa9Var.e;
                jfbVar.a(i2, arrayList);
                la9Var.g(true);
                pa9Var.f(true);
                pa9Var.r();
                TL_stars.TL_starGiftCollection c = jfbVar.c(i2);
                if (c != null) {
                    if (arrayList.size() <= 1) {
                        if (arrayList.size() == 1) {
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                            p51 R = w51.b0(eVar2).R(savedStarGift.gift.getDocument(), an.X2(oo6.a0(null, null, 2131750273, hdb.s1(savedStarGift.gift), c.title)));
                            R.s = false;
                            R.j();
                            break;
                        }
                    } else {
                        p51 R2 = w51.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), an.X2(oo6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R2.s = false;
                        R2.j();
                        break;
                    }
                }
                break;
            case 5:
                an.h3(new ug6(obj, this.c, this.b, this.d, (byte) 28));
                break;
            case 6:
                Utilities.i.b(new mlb(this.c, this.b, obj, (Object) new ArrayList(), this.d, (byte) 0));
                break;
            case 7:
                an.h3(new iwa(this.b, this.c, obj, this.d, (byte) 12));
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

    public /* synthetic */ e91(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ e91(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
