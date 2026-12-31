// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg1 b;

    public /* synthetic */ cg1(vg1 vg1Var, byte b) {
        this.a = b;
        this.b = vg1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final byte b2 = 0;
        final vg1 vg1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final fhd fhdVar = (fhd) tLObject;
                    final byte b3 = 1;
                    pm.h3(new Runnable() { // from class: eg1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            fhd fhdVar2 = fhdVar;
                            vg1 vg1Var2 = vg1Var;
                            switch (b4) {
                                case 0:
                                    vg1Var2.d1(fhdVar2);
                                    break;
                                default:
                                    vg1Var2.e1(fhdVar2);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 1:
                vg1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof s8d) {
                            arrayList2.add((s8d) arrayList.get(i));
                        }
                    }
                    vg1Var.getMessagesController().o4(arrayList2, false);
                    break;
                }
                break;
            case 2:
                vg1Var.getClass();
                pm.h3(new p11(vg1Var, tLObject, (byte) 22));
                break;
            case 3:
                if (tLObject != null) {
                    final fhd fhdVar2 = (fhd) tLObject;
                    pm.h3(new Runnable() { // from class: eg1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            fhd fhdVar22 = fhdVar2;
                            vg1 vg1Var2 = vg1Var;
                            switch (b4) {
                                case 0:
                                    vg1Var2.d1(fhdVar22);
                                    break;
                                default:
                                    vg1Var2.e1(fhdVar22);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            default:
                pm.h3(new zv0(vg1Var, jxbVar, tLObject, (byte) 16));
                break;
        }
    }
}
