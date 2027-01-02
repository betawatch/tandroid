// default package

import android.view.KeyEvent;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class mj1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mj1(zw3 zw3Var, boolean z, xae xaeVar, String str) {
        this.a = (byte) 4;
        this.c = zw3Var;
        this.b = z;
        this.d = xaeVar;
        this.e = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                pm.h3(new d6a((KeyEvent.Callback) obj3, bvbVar, obj, obj2, this.b, tLObject, (byte) 2));
                break;
            case 1:
                pm.h3(new fb7(obj3, obj, (Object) tLObject, obj2, this.b, (byte) 7));
                break;
            case 2:
                pm.h3(new d6a((kf1) obj3, (b4e) obj, tLObject, (wad) obj2, this.b, bvbVar));
                break;
            case 3:
                pm.h3(new d6a((o03) obj3, tLObject, (e61) obj, this.b, (HashSet) obj2, bvbVar));
                break;
            case 4:
                pm.h3(new fb7(obj3, (Object) tLObject, this.b, obj, obj2, (byte) 11));
                break;
            case 5:
                pm.h3(new fb7(obj3, obj, this.b, obj2, (Object) tLObject, (byte) 12));
                break;
            case 6:
                pm.h3(new fb7(obj3, (Object) tLObject, obj, this.b, obj2, (byte) 13));
                break;
            default:
                pm.h3(new d6a((KeyEvent.Callback) obj3, bvbVar, obj2, obj, this.b, tLObject, (byte) 14));
                break;
        }
    }

    public /* synthetic */ mj1(bta btaVar, w75 w75Var, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.a = (byte) 7;
        this.c = btaVar;
        this.e = w75Var;
        this.d = twoStepVerificationActivity;
        this.b = z;
    }

    public /* synthetic */ mj1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ mj1(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
