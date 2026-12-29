// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jq3 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ jq3(w61 w61Var, boolean z, int i, j81 j81Var, Runnable runnable, Context context, ule uleVar) {
        this.d = w61Var;
        this.b = z;
        this.c = i;
        this.e = j81Var;
        this.f = runnable;
        this.h = context;
        this.n = uleVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = false;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        boolean z2 = this.b;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                nq3 nq3Var = (nq3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                t25 t25Var = (t25) obj;
                nq3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String M0 = DictationAsr.M0((yp3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    arrayList.add(new k7(nq3Var.h, nq3.S(str2), null, this.c, (z2 && str2.equals(M0)) ? true : z));
                    arrayList2.add(new ex2(nq3Var, str, str2, (byte) 10));
                    i++;
                    z = false;
                }
                t25Var.h(arrayList, arrayList2);
                break;
            default:
                w61 w61Var = (w61) obj5;
                j81 j81Var = (j81) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context = (Context) obj2;
                ule uleVar = (ule) obj;
                w61Var.setLoading(true);
                int i2 = this.c;
                if (!z2) {
                    jpd jpdVar = new jpd();
                    o3c o3cVar = jx2.r(i2).b0;
                    jpdVar.settings = o3cVar;
                    if (o3cVar == null) {
                        o3cVar = new p3c();
                        jpdVar.settings = o3cVar;
                    }
                    o3cVar.hide_read_marks = false;
                    ConnectionsManager.getInstance(i2).sendRequest(jpdVar, new hp0(context, uleVar, w61Var, j81Var, runnable, (byte) 8));
                    break;
                } else {
                    lpd lpdVar = new lpd();
                    lpdVar.key = x8c.y;
                    lpdVar.rules.add(new z8c());
                    ConnectionsManager.getInstance(i2).sendRequest(lpdVar, new oe5(w61Var, j81Var, runnable, (byte) 16));
                    break;
                }
        }
    }

    public /* synthetic */ jq3(nq3 nq3Var, yp3 yp3Var, String str, String[] strArr, int i, boolean z, t25 t25Var) {
        this.d = nq3Var;
        this.e = yp3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = t25Var;
    }
}
