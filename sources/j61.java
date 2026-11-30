// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j61 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j61(int i, c1 c1Var, tc7 tc7Var) {
        this.a = (byte) 6;
        this.b = i;
        this.c = c1Var;
        this.d = tc7Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                p pVar = (p) this.c;
                int[] iArr = (int[]) this.d;
                float f = this.b;
                pVar.a(Float.valueOf((bwe.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (iArr[0] / f)), Boolean.FALSE);
                break;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new tn2(eVar.getContext(), chat, -chat2.id, new ip2(eVar, this.b, chat2, chat, (byte) 0)));
                break;
            case 2:
                no4 no4Var = (no4) this.c;
                gfc gfcVar = (gfc) this.d;
                int i = this.b;
                no4Var.v2 = ((Boolean) obj).booleanValue();
                no4Var.dismiss();
                gfcVar.a(Integer.valueOf(i));
                break;
            case 3:
                kw8 kw8Var = (kw8) this.c;
                int i2 = this.b;
                gw8 gw8Var = (gw8) this.d;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = kw8Var.a;
                mza mzaVar = kw8Var.e;
                mzaVar.a(i2, arrayList);
                gw8Var.f(true);
                kw8Var.f(true);
                kw8Var.o();
                TL_stars.TL_starGiftCollection c = mzaVar.c(i2);
                if (c != null) {
                    if (arrayList.size() <= 1) {
                        if (arrayList.size() == 1) {
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                            w21 R = e31.b0(eVar2).R(savedStarGift.gift.getDocument(), gl.T2(sc6.a0(null, null, 2131750346, kxa.u1(savedStarGift.gift), c.title)));
                            R.s = false;
                            R.j();
                            break;
                        }
                    } else {
                        w21 R2 = e31.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), gl.T2(sc6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R2.s = false;
                        R2.j();
                        break;
                    }
                }
                break;
            case 4:
                gl.d3(new a56(obj, this.c, this.b, this.d, (byte) 26));
                break;
            case 5:
                Utilities.i.c(new s87(this.c, this.b, obj, (Object) new ArrayList(), this.d, (byte) 27));
                break;
            case 6:
                gl.d3(new fia(this.b, this.c, obj, this.d, (byte) 8));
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

    public /* synthetic */ j61(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ j61(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
