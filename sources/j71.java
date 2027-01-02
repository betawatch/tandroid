// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class j71 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j71(int i, b1 b1Var, uc7 uc7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = b1Var;
        this.d = uc7Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                p pVar = (p) this.c;
                int[] iArr = (int[]) this.d;
                float f = this.b;
                pVar.a(Float.valueOf((s3i.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (iArr[0] / f)), Boolean.FALSE);
                break;
            case 1:
                e eVar = (e) this.c;
                jlb jlbVar = (jlb) this.d;
                jlb jlbVar2 = (jlb) obj;
                eVar.showDialog(new wm2(eVar.getContext(), jlbVar, -jlbVar2.id, new lo2((Object) eVar, this.b, (Object) jlbVar2, (Object) jlbVar, (byte) 0)));
                break;
            case 2:
                bo4 bo4Var = (bo4) this.c;
                xjf xjfVar = (xjf) this.d;
                int i = this.b;
                bo4Var.u2 = ((Boolean) obj).booleanValue();
                bo4Var.dismiss();
                xjfVar.a(Integer.valueOf(i));
                break;
            case 3:
                ((eo7) this.c).o1((ao7) this.d, this.b, (cg7) obj);
                break;
            case 4:
                xv8 xv8Var = (xv8) this.c;
                int i2 = this.b;
                uv8 uv8Var = (uv8) this.d;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = xv8Var.a;
                dva dvaVar = xv8Var.e;
                dvaVar.a(i2, arrayList);
                uv8Var.g(true);
                xv8Var.f(true);
                xv8Var.r();
                hxc c = dvaVar.c(i2);
                if (c != null) {
                    if (arrayList.size() <= 1) {
                        if (arrayList.size() == 1) {
                            btc btcVar = (btc) arrayList.get(0);
                            w31 R = d41.b0(eVar2).R(vci.b(btcVar.gift), pm.X2(md6.a0(null, null, 2131750273, bta.t1(btcVar.gift), c.title)));
                            R.s = false;
                            R.j();
                            break;
                        }
                    } else {
                        w31 R2 = d41.b0(eVar2).R(vci.b(((btc) arrayList.get(0)).gift), pm.X2(md6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R2.s = false;
                        R2.j();
                        break;
                    }
                }
                break;
            case 5:
                pm.h3(new g56(obj, this.c, this.b, this.d, (byte) 29));
                break;
            case 6:
                Utilities.i.b(new v0b(this.c, this.b, obj, (Object) new ArrayList(), this.d, (byte) 0));
                break;
            case 7:
                pm.h3(new yba(this.b, this.c, obj, this.d, (byte) 13));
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

    public /* synthetic */ j71(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ j71(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
