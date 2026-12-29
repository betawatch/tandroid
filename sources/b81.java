// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class b81 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b81(int i, b1 b1Var, pj7 pj7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = b1Var;
        this.d = pj7Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                p pVar = (p) this.c;
                int[] iArr = (int[]) this.d;
                float f = this.b;
                pVar.a(Float.valueOf((mvh.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (iArr[0] / f)), Boolean.FALSE);
                break;
            case 1:
                e eVar = (e) this.c;
                bxb bxbVar = (bxb) this.d;
                bxb bxbVar2 = (bxb) obj;
                eVar.showDialog(new gp2(eVar.getContext(), bxbVar, -bxbVar2.id, new wq2((Object) eVar, this.b, (Object) bxbVar2, (Object) bxbVar, (byte) 0)));
                break;
            case 2:
                js4 js4Var = (js4) this.c;
                ubf ubfVar = (ubf) this.d;
                int i = this.b;
                js4Var.u2 = ((Boolean) obj).booleanValue();
                js4Var.dismiss();
                ubfVar.a(Integer.valueOf(i));
                break;
            case 3:
                ((xu7) this.c).o1((tu7) this.d, this.b, (xm7) obj);
                break;
            case 4:
                l49 l49Var = (l49) this.c;
                int i2 = this.b;
                i49 i49Var = (i49) this.d;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = l49Var.a;
                x6b x6bVar = l49Var.e;
                x6bVar.a(i2, arrayList);
                i49Var.g(true);
                l49Var.f(true);
                l49Var.r();
                atc c = x6bVar.c(i2);
                if (c != null) {
                    if (arrayList.size() <= 1) {
                        if (arrayList.size() == 1) {
                            voc vocVar = (voc) arrayList.get(0);
                            o41 R = v41.b0(eVar2).R(vocVar.gift.getDocument(), nm.X2(fj6.a0(null, null, 2131750273, v4b.s1(vocVar.gift), c.title)));
                            R.s = false;
                            R.j();
                            break;
                        }
                    } else {
                        o41 R2 = v41.b0(eVar2).R(((voc) arrayList.get(0)).gift.getDocument(), nm.X2(fj6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R2.s = false;
                        R2.j();
                        break;
                    }
                }
                break;
            case 5:
                nm.h3(new ya6(obj, this.c, this.b, this.d, (byte) 29));
                break;
            case 6:
                Utilities.i.b(new wcb(this.c, this.b, obj, (Object) new ArrayList(), this.d, (byte) 0));
                break;
            case 7:
                nm.h3(new xma(this.b, this.c, obj, this.d, (byte) 13));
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

    public /* synthetic */ b81(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ b81(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
