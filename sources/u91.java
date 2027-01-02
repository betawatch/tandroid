// default package

import android.view.KeyEvent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class u91 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ u91(int i, j0c j0cVar, String[] strArr, FrameLayout frameLayout, x76 x76Var, ny0 ny0Var, ave aveVar) {
        this.a = (byte) 0;
        this.b = i;
        this.c = j0cVar;
        this.d = strArr;
        this.e = frameLayout;
        this.f = x76Var;
        this.g = ny0Var;
        this.h = aveVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                j0c j0cVar = (j0c) obj6;
                String[] strArr = (String[]) obj5;
                FrameLayout frameLayout = (FrameLayout) obj4;
                x76 x76Var = (x76) obj3;
                ny0 ny0Var = (ny0) obj2;
                ave aveVar = (ave) obj;
                boolean z = tLObject instanceof k8d;
                int i = this.b;
                if (z) {
                    rd7.w1(i).d4((k8d) tLObject, false);
                }
                dke dkeVar = new dke();
                dkeVar.call = j0cVar;
                ConnectionsManager.getInstance(i).sendRequest(dkeVar, new wo0((Object) strArr, (Object) frameLayout, (Object) x76Var, (Object) ny0Var, (Object) aveVar, (byte) 2));
                break;
            case 1:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj6;
                int[] iArr = (int[]) obj5;
                bf bfVar = (bf) obj4;
                nwd nwdVar = (nwd) obj3;
                String str = (String) obj2;
                String str2 = (String) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                wdd wddVar = (wdd) tLObject;
                if (wddVar == null) {
                    pm.h3(new qu2(externalActionActivity, bfVar, bvbVar, (byte) 22));
                    break;
                } else {
                    ywd ywdVar = new ywd();
                    int i2 = this.b;
                    iArr[0] = ConnectionsManager.getInstance(i2).sendRequest(ywdVar, new u91(externalActionActivity, bfVar, i2, wddVar, nwdVar, str, str2, (byte) 2));
                    break;
                }
            case 2:
                String str3 = (String) obj2;
                String str4 = (String) obj;
                ArrayList arrayList2 = ExternalActionActivity.y;
                pm.h3(new rl0((ExternalActionActivity) obj6, (bf) obj5, tLObject, this.b, (wdd) obj4, (nwd) obj3, str3, str4));
                break;
            default:
                pm.h3(new rx1((zi6) obj6, tLObject, bvbVar, (tq8) obj5, this.b, (wq8) obj4, (s5c) obj3, (String) obj2, (xge) obj));
                break;
        }
    }

    public /* synthetic */ u91(KeyEvent.Callback callback, Object obj, int i, Object obj2, TLObject tLObject, String str, Object obj3, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = tLObject;
        this.g = str;
        this.h = obj3;
    }
}
