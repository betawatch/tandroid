// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jh1 b;

    public /* synthetic */ rg1(jh1 jh1Var, byte b) {
        this.a = b;
        this.b = jh1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final jh1 jh1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final j6d j6dVar = (j6d) tLObject;
                    final byte b3 = 1;
                    nm.h3(new Runnable() { // from class: pg1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            j6d j6dVar2 = j6dVar;
                            jh1 jh1Var2 = jh1Var;
                            switch (b4) {
                                case 0:
                                    jh1Var2.d1(j6dVar2);
                                    break;
                                default:
                                    jh1Var2.e1(j6dVar2);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 1:
                jh1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof qzc) {
                            arrayList2.add((qzc) arrayList.get(i));
                        }
                    }
                    jh1Var.getMessagesController().q4(arrayList2, false);
                    break;
                }
                break;
            case 2:
                jh1Var.getClass();
                nm.h3(new z11(jh1Var, tLObject, (byte) 22));
                break;
            case 3:
                if (tLObject != null) {
                    final j6d j6dVar2 = (j6d) tLObject;
                    nm.h3(new Runnable() { // from class: pg1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            j6d j6dVar22 = j6dVar2;
                            jh1 jh1Var2 = jh1Var;
                            switch (b4) {
                                case 0:
                                    jh1Var2.d1(j6dVar22);
                                    break;
                                default:
                                    jh1Var2.e1(j6dVar22);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            default:
                nm.h3(new fx0(jh1Var, tL_error, tLObject, (byte) 15));
                break;
        }
    }
}
