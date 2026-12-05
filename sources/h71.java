// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h71 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ h71(int i, c1 c1Var, ag7 ag7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = c1Var;
        this.d = ag7Var;
    }

    @Override // fkc
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                p pVar = (p) this.c;
                int[] iArr = (int[]) this.d;
                float f = this.b;
                pVar.a(Float.valueOf((p1f.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (iArr[0] / f)), Boolean.FALSE);
                break;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new ap2(eVar.getContext(), chat, -chat2.id, new qq2(eVar, this.b, chat2, chat, (byte) 0)));
                break;
            case 2:
                rq4 rq4Var = (rq4) this.c;
                fkc fkcVar = (fkc) this.d;
                int i = this.b;
                rq4Var.r2 = ((Boolean) obj).booleanValue();
                rq4Var.dismiss();
                fkcVar.a(Integer.valueOf(i));
                break;
            case 3:
                lr7 lr7Var = (lr7) this.c;
                hr7 hr7Var = (hr7) this.d;
                int i2 = this.b;
                vj7 vj7Var = (vj7) obj;
                if (!lr7Var.h) {
                    hr7Var.A = false;
                    hr7Var.B = true;
                    if (vj7Var != null) {
                        ArrayList arrayList = vj7Var.a;
                        ArrayList arrayList2 = vj7Var.c;
                        ArrayList arrayList3 = vj7Var.b;
                        if (!arrayList3.isEmpty()) {
                            lr7Var.getMessagesController().k4(arrayList3, true);
                        }
                        if (!arrayList2.isEmpty()) {
                            lr7Var.getMessagesController().d4(arrayList2, true);
                        }
                        if (hr7Var.a.isEmpty() && !arrayList.isEmpty()) {
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj2 = arrayList.get(i3);
                                i3++;
                                lr7Var.i0(hr7Var, (TLRPC.Message) obj2, -1);
                            }
                            hr7Var.G = vj7Var.d;
                            hr7Var.H = vj7Var.e;
                            hr7Var.t = true;
                            gr7 gr7Var = hr7Var.g;
                            if (gr7Var != null) {
                                gr7Var.g3.O(false);
                                hr7Var.g.post(new kq7(lr7Var, i2, (byte) 4));
                            }
                            lr7Var.p1(i2);
                            break;
                        }
                    }
                    if (!hr7Var.t) {
                        lr7Var.n1(i2, false);
                        break;
                    } else if (hr7Var.D) {
                        lr7Var.p1(i2);
                        break;
                    }
                }
                break;
            case 4:
                w09 w09Var = (w09) this.c;
                int i4 = this.b;
                s09 s09Var = (s09) this.d;
                ArrayList arrayList4 = (ArrayList) obj;
                e eVar2 = w09Var.a;
                e4b e4bVar = w09Var.e;
                e4bVar.a(i4, arrayList4);
                s09Var.g(true);
                w09Var.f(true);
                w09Var.q();
                TL_stars.TL_starGiftCollection c = e4bVar.c(i4);
                if (c != null) {
                    if (arrayList4.size() <= 1) {
                        if (arrayList4.size() == 1) {
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList4.get(0);
                            u31 R = c41.b0(eVar2).R(savedStarGift.gift.getDocument(), pl.U2(ag6.a0(null, null, 2131750346, d2b.o1(savedStarGift.gift), c.title)));
                            R.s = false;
                            R.j();
                            break;
                        }
                    } else {
                        u31 R2 = c41.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList4.get(0)).gift.getDocument(), pl.U2(ag6.K("Gift2AddedToCollectionMany", arrayList4.size(), ',', c.title)));
                        R2.s = false;
                        R2.j();
                        break;
                    }
                }
                break;
            case 5:
                pl.e3(new g86(obj, this.c, this.b, this.d, (byte) 27));
                break;
            case 6:
                Utilities.i.b(new zb7(this.c, this.b, obj, (Object) new ArrayList(), this.d, (byte) 29));
                break;
            case 7:
                pl.e3(new ama(this.b, this.c, obj, this.d, (byte) 9));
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

    public /* synthetic */ h71(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ h71(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
