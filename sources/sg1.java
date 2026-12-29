// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh1 b;

    public /* synthetic */ sg1(kh1 kh1Var, byte b) {
        this.a = b;
        this.b = kh1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final kh1 kh1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final d9d d9dVar = (d9d) tLObject;
                    final byte b3 = 1;
                    nm.h3(new Runnable() { // from class: qg1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            d9d d9dVar2 = d9dVar;
                            kh1 kh1Var2 = kh1Var;
                            switch (b4) {
                                case 0:
                                    kh1Var2.d1(d9dVar2);
                                    break;
                                default:
                                    kh1Var2.e1(d9dVar2);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 1:
                kh1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof k2d) {
                            arrayList2.add((k2d) arrayList.get(i));
                        }
                    }
                    kh1Var.getMessagesController().o4(arrayList2, false);
                    break;
                }
                break;
            case 2:
                kh1Var.getClass();
                nm.h3(new a21(kh1Var, tLObject, (byte) 22));
                break;
            case 3:
                if (tLObject != null) {
                    final d9d d9dVar2 = (d9d) tLObject;
                    nm.h3(new Runnable() { // from class: qg1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            d9d d9dVar22 = d9dVar2;
                            kh1 kh1Var2 = kh1Var;
                            switch (b4) {
                                case 0:
                                    kh1Var2.d1(d9dVar22);
                                    break;
                                default:
                                    kh1Var2.e1(d9dVar22);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            default:
                nm.h3(new kw0(kh1Var, tL_error, tLObject, (byte) 16));
                break;
        }
    }
}
