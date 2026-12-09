// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r71 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ r71(int i, c1 c1Var, nh7 nh7Var) {
        this.a = (byte) 6;
        this.b = i;
        this.c = c1Var;
        this.d = nh7Var;
    }

    @Override // glc
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                p pVar = (p) this.c;
                int[] iArr = (int[]) this.d;
                float f = this.b;
                pVar.a(Float.valueOf((r2f.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (iArr[0] / f)), Boolean.FALSE);
                break;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new jp2(eVar.getContext(), chat, -chat2.id, new zq2(eVar, this.b, chat2, chat, (byte) 0)));
                break;
            case 2:
                zq4 zq4Var = (zq4) this.c;
                glc glcVar = (glc) this.d;
                int i = this.b;
                zq4Var.r2 = ((Boolean) obj).booleanValue();
                zq4Var.dismiss();
                glcVar.a(Integer.valueOf(i));
                break;
            case 3:
                o29 o29Var = (o29) this.c;
                int i2 = this.b;
                k29 k29Var = (k29) this.d;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = o29Var.a;
                i5b i5bVar = o29Var.e;
                i5bVar.a(i2, arrayList);
                k29Var.g(true);
                o29Var.f(true);
                o29Var.r();
                TL_stars.TL_starGiftCollection c = i5bVar.c(i2);
                if (c != null) {
                    if (arrayList.size() <= 1) {
                        if (arrayList.size() == 1) {
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                            e41 R = m41.b0(eVar2).R(savedStarGift.gift.getDocument(), bm.V2(kh6.a0(null, null, 2131750347, h3b.o1(savedStarGift.gift), c.title)));
                            R.s = false;
                            R.j();
                            break;
                        }
                    } else {
                        e41 R2 = m41.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), bm.V2(kh6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R2.s = false;
                        R2.j();
                        break;
                    }
                }
                break;
            case 4:
                bm.f3(new r96(obj, this.c, this.b, this.d, (byte) 29));
                break;
            case 5:
                Utilities.i.b(new md7(this.c, this.b, obj, (Object) new ArrayList(), this.d, (byte) 29));
                break;
            case 6:
                bm.f3(new wka(this.b, this.c, obj, this.d, (byte) 11));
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

    public /* synthetic */ r71(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ r71(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
