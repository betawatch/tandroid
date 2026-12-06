// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class m71 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ m71(int i, c1 c1Var, hg7 hg7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = c1Var;
        this.d = hg7Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                p pVar = (p) this.c;
                int[] iArr = (int[]) this.d;
                float f = this.b;
                pVar.a(Float.valueOf((t1f.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (iArr[0] / f)), Boolean.FALSE);
                break;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new ep2(eVar.getContext(), chat, -chat2.id, new uq2(eVar, this.b, chat2, chat, (byte) 0)));
                break;
            case 2:
                tq4 tq4Var = (tq4) this.c;
                mkc mkcVar = (mkc) this.d;
                int i = this.b;
                tq4Var.r2 = ((Boolean) obj).booleanValue();
                tq4Var.dismiss();
                mkcVar.a(Integer.valueOf(i));
                break;
            case 3:
                rr7 rr7Var = (rr7) this.c;
                nr7 nr7Var = (nr7) this.d;
                int i2 = this.b;
                bk7 bk7Var = (bk7) obj;
                if (!rr7Var.h) {
                    nr7Var.A = false;
                    nr7Var.B = true;
                    if (bk7Var != null) {
                        ArrayList arrayList = bk7Var.a;
                        ArrayList arrayList2 = bk7Var.c;
                        ArrayList arrayList3 = bk7Var.b;
                        if (!arrayList3.isEmpty()) {
                            rr7Var.getMessagesController().k4(arrayList3, true);
                        }
                        if (!arrayList2.isEmpty()) {
                            rr7Var.getMessagesController().d4(arrayList2, true);
                        }
                        if (nr7Var.a.isEmpty() && !arrayList.isEmpty()) {
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj2 = arrayList.get(i3);
                                i3++;
                                rr7Var.i0(nr7Var, (TLRPC.Message) obj2, -1);
                            }
                            nr7Var.G = bk7Var.d;
                            nr7Var.H = bk7Var.e;
                            nr7Var.t = true;
                            mr7 mr7Var = nr7Var.g;
                            if (mr7Var != null) {
                                mr7Var.h3.O(false);
                                nr7Var.g.post(new qq7(rr7Var, i2, (byte) 4));
                            }
                            rr7Var.s1(i2);
                            break;
                        }
                    }
                    if (!nr7Var.t) {
                        rr7Var.q1(i2, false);
                        break;
                    } else if (nr7Var.D) {
                        rr7Var.s1(i2);
                        break;
                    }
                }
                break;
            case 4:
                f19 f19Var = (f19) this.c;
                int i4 = this.b;
                b19 b19Var = (b19) this.d;
                ArrayList arrayList4 = (ArrayList) obj;
                e eVar2 = f19Var.a;
                n4b n4bVar = f19Var.e;
                n4bVar.a(i4, arrayList4);
                b19Var.g(true);
                f19Var.f(true);
                f19Var.r();
                TL_stars.TL_starGiftCollection c = n4bVar.c(i4);
                if (c != null) {
                    if (arrayList4.size() <= 1) {
                        if (arrayList4.size() == 1) {
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList4.get(0);
                            z31 R = h41.b0(eVar2).R(savedStarGift.gift.getDocument(), ul.U2(fg6.a0(null, null, 2131750347, m2b.o1(savedStarGift.gift), c.title)));
                            R.s = false;
                            R.j();
                            break;
                        }
                    } else {
                        z31 R2 = h41.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList4.get(0)).gift.getDocument(), ul.U2(fg6.K("Gift2AddedToCollectionMany", arrayList4.size(), ',', c.title)));
                        R2.s = false;
                        R2.j();
                        break;
                    }
                }
                break;
            case 5:
                ul.e3(new l86(obj, this.c, this.b, this.d, (byte) 28));
                break;
            case 6:
                Utilities.i.b(new hc7(this.c, this.b, obj, (Object) new ArrayList(), this.d, (byte) 29));
                break;
            case 7:
                ul.e3(new xla(this.b, this.c, obj, this.d, (byte) 10));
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

    public /* synthetic */ m71(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ m71(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
