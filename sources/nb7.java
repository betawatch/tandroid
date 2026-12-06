// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class nb7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tb7 b;

    public /* synthetic */ nb7(tb7 tb7Var, byte b) {
        this.a = b;
        this.b = tb7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final tb7 tb7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                ul.e3(new Runnable() { // from class: mb7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        tb7 tb7Var2 = tb7Var;
                        switch (b3) {
                            case 0:
                                tb7Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                tb7Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                tb7Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                ul.e3(new Runnable() { // from class: mb7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        tb7 tb7Var2 = tb7Var;
                        switch (b32) {
                            case 0:
                                tb7Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                tb7Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                tb7Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                ul.e3(new Runnable() { // from class: mb7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        tb7 tb7Var2 = tb7Var;
                        switch (b32) {
                            case 0:
                                tb7Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                tb7Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                tb7Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
