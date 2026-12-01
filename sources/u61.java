// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u61 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ u61(int i, c1 c1Var, we7 we7Var) {
        this.a = (byte) 6;
        this.b = i;
        this.c = c1Var;
        this.d = we7Var;
    }

    @Override // shc
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                p pVar = (p) this.c;
                int[] iArr = (int[]) this.d;
                float f = this.b;
                pVar.a(Float.valueOf((aze.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (iArr[0] / f)), Boolean.FALSE);
                break;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new mo2(eVar.getContext(), chat, -chat2.id, new cq2(eVar, this.b, chat2, chat, (byte) 0)));
                break;
            case 2:
                pp4 pp4Var = (pp4) this.c;
                shc shcVar = (shc) this.d;
                int i = this.b;
                pp4Var.r2 = ((Boolean) obj).booleanValue();
                pp4Var.dismiss();
                shcVar.a(Integer.valueOf(i));
                break;
            case 3:
                wy8 wy8Var = (wy8) this.c;
                int i2 = this.b;
                sy8 sy8Var = (sy8) this.d;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = wy8Var.a;
                x1b x1bVar = wy8Var.e;
                x1bVar.a(i2, arrayList);
                sy8Var.f(true);
                wy8Var.f(true);
                wy8Var.o();
                TL_stars.TL_starGiftCollection c = x1bVar.c(i2);
                if (c != null) {
                    if (arrayList.size() <= 1) {
                        if (arrayList.size() == 1) {
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                            h31 R = p31.b0(eVar2).R(savedStarGift.gift.getDocument(), gl.T2(ve6.a0(null, null, 2131750346, wza.o1(savedStarGift.gift), c.title)));
                            R.s = false;
                            R.j();
                            break;
                        }
                    } else {
                        h31 R2 = p31.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), gl.T2(ve6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R2.s = false;
                        R2.j();
                        break;
                    }
                }
                break;
            case 4:
                gl.d3(new b76(obj, this.c, this.b, this.d, (byte) 26));
                break;
            case 5:
                Utilities.i.c(new va7(this.c, this.b, obj, (Object) new ArrayList(), this.d, (byte) 28));
                break;
            case 6:
                gl.d3(new qka(this.b, this.c, obj, this.d, (byte) 8));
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

    public /* synthetic */ u61(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ u61(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
