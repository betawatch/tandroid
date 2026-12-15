// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u71 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ u71(int i, c1 c1Var, qi7 qi7Var) {
        this.a = (byte) 6;
        this.b = i;
        this.c = c1Var;
        this.d = qi7Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                p pVar = (p) this.c;
                int[] iArr = (int[]) this.d;
                float f = this.b;
                pVar.a(Float.valueOf((q4f.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (iArr[0] / f)), Boolean.FALSE);
                break;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new vp2(eVar.getContext(), chat, -chat2.id, new kr2(eVar, this.b, chat2, chat, (byte) 0)));
                break;
            case 2:
                nr4 nr4Var = (nr4) this.c;
                cnc cncVar = (cnc) this.d;
                int i = this.b;
                nr4Var.r2 = ((Boolean) obj).booleanValue();
                nr4Var.dismiss();
                cncVar.a(Integer.valueOf(i));
                break;
            case 3:
                m39 m39Var = (m39) this.c;
                int i2 = this.b;
                i39 i39Var = (i39) this.d;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = m39Var.a;
                w6b w6bVar = m39Var.e;
                w6bVar.a(i2, arrayList);
                i39Var.g(true);
                m39Var.f(true);
                m39Var.r();
                TL_stars.TL_starGiftCollection c = w6bVar.c(i2);
                if (c != null) {
                    if (arrayList.size() <= 1) {
                        if (arrayList.size() == 1) {
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                            e41 R = m41.b0(eVar2).R(savedStarGift.gift.getDocument(), bm.V2(ki6.a0(null, null, 2131750344, v4b.p1(savedStarGift.gift), c.title)));
                            R.s = false;
                            R.j();
                            break;
                        }
                    } else {
                        e41 R2 = m41.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), bm.V2(ki6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R2.s = false;
                        R2.j();
                        break;
                    }
                }
                break;
            case 4:
                bm.f3(new sla(obj, this.c, this.b, this.d, (byte) 0));
                break;
            case 5:
                Utilities.i.b(new de7(this.c, this.b, obj, (Object) new ArrayList(), this.d, (byte) 29));
                break;
            case 6:
                bm.f3(new sla(this.b, this.c, obj, this.d, (byte) 13));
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
