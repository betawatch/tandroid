// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class swe implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oxe b;

    public /* synthetic */ swe(oxe oxeVar, byte b) {
        this.a = b;
        this.b = oxeVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        final oxe oxeVar = this.b;
        switch (b) {
            case 0:
                oxeVar.getClass();
                final byte b2 = 1;
                pm.h3(new Runnable() { // from class: rwe
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        oxe oxeVar2 = oxeVar;
                        switch (b3) {
                            case 0:
                                oxeVar2.i1(tLObject2);
                                break;
                            default:
                                oxeVar2.getClass();
                                if (tLObject2 instanceof qbd) {
                                    qbd qbdVar = (qbd) tLObject2;
                                    if (qbdVar.pattern) {
                                        oxeVar2.b1 = qbdVar;
                                        oxeVar2.o1(false);
                                        oxeVar2.x1();
                                        oxeVar2.Z0.add(0, oxeVar2.b1);
                                        mxe mxeVar = oxeVar2.V0;
                                        if (mxeVar != null) {
                                            mxeVar.f();
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                pm.h3(new Runnable() { // from class: rwe
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        oxe oxeVar2 = oxeVar;
                        switch (b32) {
                            case 0:
                                oxeVar2.i1(tLObject2);
                                break;
                            default:
                                oxeVar2.getClass();
                                if (tLObject2 instanceof qbd) {
                                    qbd qbdVar = (qbd) tLObject2;
                                    if (qbdVar.pattern) {
                                        oxeVar2.b1 = qbdVar;
                                        oxeVar2.o1(false);
                                        oxeVar2.x1();
                                        oxeVar2.Z0.add(0, oxeVar2.b1);
                                        mxe mxeVar = oxeVar2.V0;
                                        if (mxeVar != null) {
                                            mxeVar.f();
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
