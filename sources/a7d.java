// default package

import android.graphics.Bitmap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a7d implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a7d(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                b7d b7dVar = (b7d) obj3;
                c cVar = (c) obj2;
                String str = (String) obj;
                b7dVar.d.setLoading(false);
                if (str != null) {
                    j41.b0(b7dVar).f0(str, false);
                    break;
                } else {
                    b7dVar.finishFragment();
                    cVar.Z();
                    break;
                }
            case 1:
                h7d h7dVar = (h7d) obj3;
                e eVar = (e) obj2;
                String str2 = (String) obj;
                if (str2 != null) {
                    j41.b0(h7dVar).f0(str2, false);
                    break;
                } else {
                    h7dVar.finishFragment();
                    if (eVar instanceof s4d) {
                        bm.h3(new w29(eVar, (byte) 10), 300L);
                        break;
                    }
                }
                break;
            case 2:
                m8d m8dVar = (m8d) obj3;
                String str3 = (String) obj;
                m8dVar.getClass();
                ((cqc) obj2).a(str3);
                if (str3 == null && !m8dVar.r) {
                    if (m8dVar.getParentLayout() != null) {
                        for (e eVar2 : m8dVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof s4d) {
                                ((s4d) eVar2).X0();
                            }
                        }
                    }
                    m8dVar.finishFragment();
                    break;
                }
                break;
            case 3:
                ((d9d) obj3).d0((TL_wallet.tonConnectSession) obj2, (cqc) obj);
                break;
            case 4:
                ubd ubdVar = (ubd) obj3;
                t11 t11Var = (t11) obj;
                ((ln5[]) obj2)[0].finishFragment();
                ut utVar = ubdVar.f;
                if (utVar != null) {
                    ubdVar.finishFragment();
                    utVar.a(t11Var);
                    break;
                } else {
                    s11.u(ubdVar.getParentActivity(), t11Var.c);
                    break;
                }
            default:
                dcd dcdVar = (dcd) obj3;
                dcdVar.getClass();
                bm.g3(new ptc(dcdVar, (ccd) obj2, (Bitmap) obj, (byte) 22));
                break;
        }
    }
}
