// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gm4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vm4 b;

    public /* synthetic */ gm4(vm4 vm4Var, byte b) {
        this.a = b;
        this.b = vm4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final vm4 vm4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                an.h3(new Runnable() { // from class: hm4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vm4 vm4Var2 = vm4Var;
                        switch (b3) {
                            case 0:
                                vm4Var2.I = 0;
                                if (tL_error2 == null) {
                                    rw2.v(null, 2131750665, w51.b0(vm4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                vm4Var2.o0(tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                vm4Var.getClass();
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: hm4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vm4 vm4Var2 = vm4Var;
                        switch (b32) {
                            case 0:
                                vm4Var2.I = 0;
                                if (tL_error2 == null) {
                                    rw2.v(null, 2131750665, w51.b0(vm4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                vm4Var2.o0(tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
