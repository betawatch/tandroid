// default package

import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kb1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc1 b;
    public final /* synthetic */ df c;
    public final /* synthetic */ HashSet d;
    public final /* synthetic */ TLRPC.TL_inputGroupCallInviteMessage e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ kb1(fc1 fc1Var, df dfVar, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, byte b) {
        this.a = b;
        this.b = fc1Var;
        this.c = dfVar;
        this.d = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.f = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final fc1 fc1Var = this.b;
                fc1Var.getClass();
                final byte b = 0;
                final df dfVar = this.c;
                final HashSet hashSet = this.d;
                final TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = this.e;
                final boolean z = this.f;
                an.h3(new Runnable() { // from class: mb1
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b) {
                            case 0:
                                fc1Var.q0(dfVar, tLObject, hashSet, tL_inputGroupCallInviteMessage, z, tL_error);
                                break;
                            default:
                                fc1Var.p0(dfVar, tLObject, hashSet, tL_inputGroupCallInviteMessage, z, tL_error);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final fc1 fc1Var2 = this.b;
                final df dfVar2 = this.c;
                final HashSet hashSet2 = this.d;
                final TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage2 = this.e;
                final boolean z2 = this.f;
                an.h3(new Runnable() { // from class: mb1
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                fc1Var2.q0(dfVar2, tLObject, hashSet2, tL_inputGroupCallInviteMessage2, z2, tL_error);
                                break;
                            default:
                                fc1Var2.p0(dfVar2, tLObject, hashSet2, tL_inputGroupCallInviteMessage2, z2, tL_error);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
