// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r71 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ r71(int i, c1 c1Var, sj7 sj7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = c1Var;
        this.d = sj7Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                p pVar = (p) this.c;
                int[] iArr = (int[]) this.d;
                float f = this.b;
                pVar.a(Float.valueOf((u7f.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (iArr[0] / f)), Boolean.FALSE);
                break;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new tp2(eVar.getContext(), chat, -chat2.id, new ir2(eVar, this.b, chat2, chat, (byte) 0)));
                break;
            case 2:
                mr4 mr4Var = (mr4) this.c;
                cqc cqcVar = (cqc) this.d;
                int i = this.b;
                mr4Var.r2 = ((Boolean) obj).booleanValue();
                mr4Var.dismiss();
                cqcVar.a(Integer.valueOf(i));
                break;
            case 3:
                ((su7) this.c).h1((ou7) this.d, this.b, (zm7) obj);
                break;
            case 4:
                b59 b59Var = (b59) this.c;
                int i2 = this.b;
                x49 x49Var = (x49) this.d;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = b59Var.a;
                q8b q8bVar = b59Var.e;
                q8bVar.a(i2, arrayList);
                x49Var.g(true);
                b59Var.f(true);
                b59Var.r();
                TL_stars.TL_starGiftCollection c = q8bVar.c(i2);
                if (c != null) {
                    if (arrayList.size() <= 1) {
                        if (arrayList.size() == 1) {
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                            b41 R = j41.b0(eVar2).R(savedStarGift.gift.getDocument(), bm.W2(wi6.a0(null, null, 2131750307, o6b.s1(savedStarGift.gift), c.title)));
                            R.s = false;
                            R.j();
                            break;
                        }
                    } else {
                        b41 R2 = j41.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), bm.W2(wi6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R2.s = false;
                        R2.j();
                        break;
                    }
                }
                break;
            case 5:
                bm.g3(new cb6(obj, this.c, this.b, this.d, (byte) 28));
                break;
            case 6:
                Utilities.i.b(new xeb(this.c, this.b, obj, (Object) new ArrayList(), this.d, (byte) 0));
                break;
            case 7:
                bm.g3(new aqa(this.b, this.c, obj, this.d, (byte) 12));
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
