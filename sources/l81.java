// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l81 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ l81(int i, b1 b1Var, ho7 ho7Var) {
        this.a = (byte) 6;
        this.b = i;
        this.c = b1Var;
        this.d = ho7Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                o oVar = (o) this.c;
                int[] iArr = (int[]) this.d;
                float f = this.b;
                oVar.a(Float.valueOf((dff.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (iArr[0] / f)), Boolean.FALSE);
                break;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new zq2(eVar.getContext(), chat, -chat2.id, new ps2(eVar, this.b, chat2, chat, (byte) 0)));
                break;
            case 2:
                jv4 jv4Var = (jv4) this.c;
                yvc yvcVar = (yvc) this.d;
                int i = this.b;
                jv4Var.u2 = ((Boolean) obj).booleanValue();
                jv4Var.dismiss();
                yvcVar.a(Integer.valueOf(i));
                break;
            case 3:
                ea9 ea9Var = (ea9) this.c;
                int i2 = this.b;
                aa9 aa9Var = (aa9) this.d;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = ea9Var.a;
                qeb qebVar = ea9Var.e;
                qebVar.a(i2, arrayList);
                aa9Var.g(true);
                ea9Var.f(true);
                ea9Var.r();
                TL_stars.TL_starGiftCollection c = qebVar.c(i2);
                if (c != null) {
                    if (arrayList.size() <= 1) {
                        if (arrayList.size() == 1) {
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                            w41 R = d51.b0(eVar2).R(savedStarGift.gift.getDocument(), cm.V2(on6.a0(null, null, 2131750320, pcb.q1(savedStarGift.gift), c.title)));
                            R.s = false;
                            R.j();
                            break;
                        }
                    } else {
                        w41 R2 = d51.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), cm.V2(on6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R2.s = false;
                        R2.j();
                        break;
                    }
                }
                break;
            case 4:
                cm.f3(new qta(obj, this.c, this.b, this.d, (byte) 0));
                break;
            case 5:
                Utilities.i.b(new tj7(this.c, this.b, obj, (Object) new ArrayList(), this.d, (byte) 29));
                break;
            case 6:
                cm.f3(new qta(this.b, this.c, obj, this.d, (byte) 13));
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

    public /* synthetic */ l81(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ l81(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
