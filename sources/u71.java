// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u71 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ u71(int i, c1 c1Var, ni7 ni7Var) {
        this.a = (byte) 6;
        this.b = i;
        this.c = c1Var;
        this.d = ni7Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                p pVar = (p) this.c;
                int[] iArr = (int[]) this.d;
                float f = this.b;
                pVar.a(Float.valueOf((m4f.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (iArr[0] / f)), Boolean.FALSE);
                break;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new vp2(eVar.getContext(), chat, -chat2.id, new kr2(eVar, this.b, chat2, chat, (byte) 0)));
                break;
            case 2:
                mr4 mr4Var = (mr4) this.c;
                xmc xmcVar = (xmc) this.d;
                int i = this.b;
                mr4Var.r2 = ((Boolean) obj).booleanValue();
                mr4Var.dismiss();
                xmcVar.a(Integer.valueOf(i));
                break;
            case 3:
                j39 j39Var = (j39) this.c;
                int i2 = this.b;
                f39 f39Var = (f39) this.d;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = j39Var.a;
                t6b t6bVar = j39Var.e;
                t6bVar.a(i2, arrayList);
                f39Var.g(true);
                j39Var.f(true);
                j39Var.r();
                TL_stars.TL_starGiftCollection c = t6bVar.c(i2);
                if (c != null) {
                    if (arrayList.size() <= 1) {
                        if (arrayList.size() == 1) {
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                            e41 R = m41.b0(eVar2).R(savedStarGift.gift.getDocument(), bm.V2(hi6.a0(null, null, 2131750344, s4b.p1(savedStarGift.gift), c.title)));
                            R.s = false;
                            R.j();
                            break;
                        }
                    } else {
                        e41 R2 = m41.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), bm.V2(hi6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R2.s = false;
                        R2.j();
                        break;
                    }
                }
                break;
            case 4:
                bm.f3(new pla(obj, this.c, this.b, this.d, (byte) 0));
                break;
            case 5:
                Utilities.i.b(new ae7(this.c, this.b, obj, (Object) new ArrayList(), this.d, (byte) 29));
                break;
            case 6:
                bm.f3(new pla(this.b, this.c, obj, this.d, (byte) 12));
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

    public /* synthetic */ u71(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ u71(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
