// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u61 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ u61(int i, c1 c1Var, we7 we7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = c1Var;
        this.d = we7Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                p pVar = (p) this.c;
                int[] iArr = (int[]) this.d;
                float f = this.b;
                pVar.a(Float.valueOf((bze.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (iArr[0] / f)), Boolean.FALSE);
                break;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new mo2(eVar.getContext(), chat, -chat2.id, new cq2(eVar, this.b, chat2, chat, (byte) 0)));
                break;
            case 2:
                op4 op4Var = (op4) this.c;
                vhc vhcVar = (vhc) this.d;
                int i = this.b;
                op4Var.r2 = ((Boolean) obj).booleanValue();
                op4Var.dismiss();
                vhcVar.a(Integer.valueOf(i));
                break;
            case 3:
                hq7 hq7Var = (hq7) this.c;
                eq7 eq7Var = (eq7) this.d;
                int i2 = this.b;
                qi7 qi7Var = (qi7) obj;
                if (!hq7Var.h) {
                    eq7Var.z = false;
                    eq7Var.A = true;
                    if (qi7Var != null) {
                        ArrayList arrayList = qi7Var.a;
                        ArrayList arrayList2 = qi7Var.c;
                        ArrayList arrayList3 = qi7Var.b;
                        if (!arrayList3.isEmpty()) {
                            hq7Var.getMessagesController().j4(arrayList3, true);
                        }
                        if (!arrayList2.isEmpty()) {
                            hq7Var.getMessagesController().c4(arrayList2, true);
                        }
                        if (eq7Var.a.isEmpty() && !arrayList.isEmpty()) {
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj2 = arrayList.get(i3);
                                i3++;
                                hq7Var.g0(eq7Var, (TLRPC.Message) obj2, -1);
                            }
                            eq7Var.F = qi7Var.d;
                            eq7Var.G = qi7Var.e;
                            eq7Var.t = true;
                            dq7 dq7Var = eq7Var.g;
                            if (dq7Var != null) {
                                dq7Var.g3.O(false);
                                eq7Var.g.post(new lp7(hq7Var, i2, (byte) 3));
                            }
                            hq7Var.S0(i2);
                            break;
                        }
                    }
                    if (!eq7Var.t) {
                        hq7Var.Q0(i2, false);
                        break;
                    } else if (eq7Var.C) {
                        hq7Var.S0(i2);
                        break;
                    }
                }
                break;
            case 4:
                xy8 xy8Var = (xy8) this.c;
                int i4 = this.b;
                ty8 ty8Var = (ty8) this.d;
                ArrayList arrayList4 = (ArrayList) obj;
                e eVar2 = xy8Var.a;
                z1b z1bVar = xy8Var.e;
                z1bVar.a(i4, arrayList4);
                ty8Var.f(true);
                xy8Var.f(true);
                xy8Var.o();
                TL_stars.TL_starGiftCollection c = z1bVar.c(i4);
                if (c != null) {
                    if (arrayList4.size() <= 1) {
                        if (arrayList4.size() == 1) {
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList4.get(0);
                            h31 R = p31.b0(eVar2).R(savedStarGift.gift.getDocument(), gl.T2(ue6.a0(null, null, 2131750346, xza.o1(savedStarGift.gift), c.title)));
                            R.s = false;
                            R.j();
                            break;
                        }
                    } else {
                        h31 R2 = p31.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList4.get(0)).gift.getDocument(), gl.T2(ue6.K("Gift2AddedToCollectionMany", arrayList4.size(), ',', c.title)));
                        R2.s = false;
                        R2.j();
                        break;
                    }
                }
                break;
            case 5:
                gl.d3(new a76(obj, this.c, this.b, this.d, (byte) 27));
                break;
            case 6:
                Utilities.i.c(new va7(this.c, this.b, obj, (Object) new ArrayList(), this.d, (byte) 29));
                break;
            case 7:
                gl.d3(new dka(this.b, this.c, obj, this.d, (byte) 9));
                break;
            default:
                boolean[] zArr = (boolean[]) this.c;
                int i5 = this.b;
                Runnable runnable = (Runnable) this.d;
                zArr[i5] = ((Boolean) obj).booleanValue();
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
