// default package

import android.view.KeyEvent;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class jk1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jk1(d04 d04Var, boolean z, r1e r1eVar, String str) {
        this.a = (byte) 4;
        this.c = d04Var;
        this.b = z;
        this.d = r1eVar;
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
                nm.h3(new jga((KeyEvent.Callback) obj3, tL_error, obj, obj2, this.b, tLObject, (byte) 2));
                break;
            case 1:
                nm.h3(new li7(obj3, obj, (Object) tLObject, obj2, this.b, (byte) 7));
                break;
            case 2:
                nm.h3(new jga((mb2) obj3, (uud) obj, tLObject, (a4d) obj2, this.b, tL_error));
                break;
            case 3:
                nm.h3(new jga((f33) obj3, tLObject, (w61) obj, this.b, (HashSet) obj2, tL_error));
                break;
            case 4:
                nm.h3(new li7(obj3, (Object) tLObject, this.b, obj, obj2, (byte) 11));
                break;
            case 5:
                nm.h3(new li7(obj3, obj, this.b, obj2, (Object) tLObject, (byte) 12));
                break;
            case 6:
                nm.h3(new li7(obj3, (Object) tLObject, obj, this.b, obj2, (byte) 13));
                break;
            default:
                nm.h3(new jga((KeyEvent.Callback) obj3, tL_error, obj2, obj, this.b, tLObject, (byte) 14));
                break;
        }
    }

    public /* synthetic */ jk1(v4b v4bVar, mc5 mc5Var, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.a = (byte) 7;
        this.c = v4bVar;
        this.e = mc5Var;
        this.d = twoStepVerificationActivity;
        this.b = z;
    }

    public /* synthetic */ jk1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ jk1(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
