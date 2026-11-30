// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j61 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j61(int i, c1 c1Var, vd7 vd7Var) {
        this.a = (byte) 6;
        this.b = i;
        this.c = c1Var;
        this.d = vd7Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                p pVar = (p) this.c;
                int[] iArr = (int[]) this.d;
                float f = this.b;
                pVar.a(Float.valueOf((xxe.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (iArr[0] / f)), Boolean.FALSE);
                break;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new un2(eVar.getContext(), chat, -chat2.id, new jp2(eVar, this.b, chat2, chat, (byte) 0)));
                break;
            case 2:
                so4 so4Var = (so4) this.c;
                ngc ngcVar = (ngc) this.d;
                int i = this.b;
                so4Var.v2 = ((Boolean) obj).booleanValue();
                so4Var.dismiss();
                ngcVar.a(Integer.valueOf(i));
                break;
            case 3:
                tx8 tx8Var = (tx8) this.c;
                int i2 = this.b;
                px8 px8Var = (px8) this.d;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = tx8Var.a;
                t0b t0bVar = tx8Var.e;
                t0bVar.a(i2, arrayList);
                px8Var.f(true);
                tx8Var.f(true);
                tx8Var.o();
                TL_stars.TL_starGiftCollection c = t0bVar.c(i2);
                if (c != null) {
                    if (arrayList.size() <= 1) {
                        if (arrayList.size() == 1) {
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                            w21 R = e31.b0(eVar2).R(savedStarGift.gift.getDocument(), hl.T2(xd6.a0(null, null, 2131750346, sya.u1(savedStarGift.gift), c.title)));
                            R.s = false;
                            R.j();
                            break;
                        }
                    } else {
                        w21 R2 = e31.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), hl.T2(xd6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R2.s = false;
                        R2.j();
                        break;
                    }
                }
                break;
            case 4:
                hl.d3(new d66(obj, this.c, this.b, this.d, (byte) 26));
                break;
            case 5:
                Utilities.i.c(new u97(this.c, this.b, obj, (Object) new ArrayList(), this.d, (byte) 28));
                break;
            case 6:
                hl.d3(new lja(this.b, this.c, obj, this.d, (byte) 8));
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
