// default package

import android.view.KeyEvent;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ui1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ui1(rw3 rw3Var, boolean z, TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults, String str) {
        this.a = (byte) 4;
        this.c = rw3Var;
        this.b = z;
        this.d = tL_messages_getInlineBotResults;
        this.e = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                hl.d3(new qaa((KeyEvent.Callback) obj3, tL_error, obj, obj2, this.b, tLObject, (byte) 2));
                break;
            case 1:
                hl.d3(new fd7(obj3, obj, (Object) tLObject, obj2, this.b, (byte) 7));
                break;
            case 2:
                hl.d3(new qaa((z92) obj3, (TLRPC.TL_channels_toggleUsername) obj, tLObject, (TLRPC.TL_username) obj2, this.b, tL_error));
                break;
            case 3:
                hl.d3(new qaa((t13) obj3, tLObject, (d51) obj, this.b, (HashSet) obj2, tL_error));
                break;
            case 4:
                hl.d3(new fd7(obj3, (Object) tLObject, this.b, obj, obj2, (byte) 11));
                break;
            case 5:
                hl.d3(new fd7(obj3, obj, this.b, obj2, (Object) tLObject, (byte) 12));
                break;
            case 6:
                hl.d3(new fd7(obj3, (Object) tLObject, obj, this.b, obj2, (byte) 13));
                break;
            default:
                hl.d3(new qaa((KeyEvent.Callback) obj3, tL_error, obj2, obj, this.b, tLObject, (byte) 13));
                break;
        }
    }

    public /* synthetic */ ui1(sya syaVar, s65 s65Var, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.a = (byte) 7;
        this.c = syaVar;
        this.e = s65Var;
        this.d = twoStepVerificationActivity;
        this.b = z;
    }

    public /* synthetic */ ui1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ ui1(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
