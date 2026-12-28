// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a81 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a81(int i, b1 b1Var, ki7 ki7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = b1Var;
        this.d = ki7Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                p pVar = (p) this.c;
                int[] iArr = (int[]) this.d;
                float f = this.b;
                pVar.a(Float.valueOf((trh.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (iArr[0] / f)), Boolean.FALSE);
                break;
            case 1:
                e eVar = (e) this.c;
                tub tubVar = (tub) this.d;
                tub tubVar2 = (tub) obj;
                eVar.showDialog(new fp2(eVar.getContext(), tubVar, -tubVar2.id, new vq2(eVar, this.b, tubVar2, tubVar, (byte) 0)));
                break;
            case 2:
                is4 is4Var = (is4) this.c;
                d8f d8fVar = (d8f) this.d;
                int i = this.b;
                is4Var.u2 = ((Boolean) obj).booleanValue();
                is4Var.dismiss();
                d8fVar.a(Integer.valueOf(i));
                break;
            case 3:
                ((st7) this.c).o1((ot7) this.d, this.b, (sl7) obj);
                break;
            case 4:
                t29 t29Var = (t29) this.c;
                int i2 = this.b;
                q29 q29Var = (q29) this.d;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = t29Var.a;
                e5b e5bVar = t29Var.e;
                e5bVar.a(i2, arrayList);
                q29Var.g(true);
                t29Var.f(true);
                t29Var.r();
                iqc c = e5bVar.c(i2);
                if (c != null) {
                    if (arrayList.size() <= 1) {
                        if (arrayList.size() == 1) {
                            dmc dmcVar = (dmc) arrayList.get(0);
                            n41 R = u41.b0(eVar2).R(dmcVar.gift.getDocument(), nm.X2(ki6.a0(null, null, 2131750273, c3b.s1(dmcVar.gift), c.title)));
                            R.s = false;
                            R.j();
                            break;
                        }
                    } else {
                        n41 R2 = u41.b0(eVar2).R(((dmc) arrayList.get(0)).gift.getDocument(), nm.X2(ki6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R2.s = false;
                        R2.j();
                        break;
                    }
                }
                break;
            case 5:
                nm.h3(new ua6(obj, this.c, this.b, this.d, (byte) 28));
                break;
            case 6:
                Utilities.i.b(new dbb(this.c, this.b, obj, (Object) new ArrayList(), this.d, (byte) 0));
                break;
            case 7:
                nm.h3(new yma(this.b, this.c, obj, this.d, (byte) 12));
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

    public /* synthetic */ a81(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ a81(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
