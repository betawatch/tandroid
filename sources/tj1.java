// default package

import android.view.KeyEvent;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class tj1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tj1(my3 my3Var, boolean z, sae saeVar, String str) {
        this.a = (byte) 4;
        this.c = my3Var;
        this.b = z;
        this.d = saeVar;
        this.e = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                pm.h3(new oaa((KeyEvent.Callback) obj3, jxbVar, obj, obj2, this.b, tLObject, (byte) 2));
                break;
            case 1:
                pm.h3(new sd7(obj3, obj, (Object) tLObject, obj2, this.b, (byte) 7));
                break;
            case 2:
                pm.h3(new oaa((qf1) obj3, (w3e) obj, tLObject, (sad) obj2, this.b, jxbVar));
                break;
            case 3:
                pm.h3(new oaa((r13) obj3, tLObject, (k61) obj, this.b, (HashSet) obj2, jxbVar));
                break;
            case 4:
                pm.h3(new sd7(obj3, (Object) tLObject, this.b, obj, obj2, (byte) 11));
                break;
            case 5:
                pm.h3(new sd7(obj3, obj, this.b, obj2, (Object) tLObject, (byte) 12));
                break;
            case 6:
                pm.h3(new sd7(obj3, (Object) tLObject, obj, this.b, obj2, (byte) 13));
                break;
            default:
                pm.h3(new oaa((KeyEvent.Callback) obj3, jxbVar, obj2, obj, this.b, tLObject, (byte) 14));
                break;
        }
    }

    public /* synthetic */ tj1(zxa zxaVar, s95 s95Var, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.a = (byte) 7;
        this.c = zxaVar;
        this.e = s95Var;
        this.d = twoStepVerificationActivity;
        this.b = z;
    }

    public /* synthetic */ tj1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ tj1(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
