// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o63 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q63 b;
    public final /* synthetic */ z71 c;

    public /* synthetic */ o63(q63 q63Var, z71 z71Var, byte b) {
        this.a = b;
        this.b = q63Var;
        this.c = z71Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final z71 z71Var = this.c;
        final q63 q63Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                an.h3(new Runnable() { // from class: n63
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        z71 z71Var2 = z71Var;
                        q63 q63Var2 = q63Var;
                        switch (b3) {
                            case 0:
                                z71Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof ipc)) {
                                    ipc ipcVar = (ipc) tLObject2;
                                    q63Var2.V1 = ipcVar.url;
                                    q63Var2.W1 = ipcVar.key;
                                    q63Var2.X1 = new SpannableStringBuilder(q63Var2.W1);
                                    q63Var2.Y1.O(true);
                                    break;
                                }
                                break;
                            default:
                                z71Var2.setLoading(false);
                                if (tLObject2 instanceof ipc) {
                                    ipc ipcVar2 = (ipc) tLObject2;
                                    q63Var2.V1 = ipcVar2.url;
                                    q63Var2.W1 = ipcVar2.key;
                                    q63Var2.X1 = new SpannableStringBuilder(q63Var2.W1);
                                    q63Var2.Y1.O(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: n63
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        z71 z71Var2 = z71Var;
                        q63 q63Var2 = q63Var;
                        switch (b32) {
                            case 0:
                                z71Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof ipc)) {
                                    ipc ipcVar = (ipc) tLObject2;
                                    q63Var2.V1 = ipcVar.url;
                                    q63Var2.W1 = ipcVar.key;
                                    q63Var2.X1 = new SpannableStringBuilder(q63Var2.W1);
                                    q63Var2.Y1.O(true);
                                    break;
                                }
                                break;
                            default:
                                z71Var2.setLoading(false);
                                if (tLObject2 instanceof ipc) {
                                    ipc ipcVar2 = (ipc) tLObject2;
                                    q63Var2.V1 = ipcVar2.url;
                                    q63Var2.W1 = ipcVar2.key;
                                    q63Var2.X1 = new SpannableStringBuilder(q63Var2.W1);
                                    q63Var2.Y1.O(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
