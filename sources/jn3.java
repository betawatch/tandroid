// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn3 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ jn3(e61 e61Var, boolean z, int i, r71 r71Var, Runnable runnable, Context context, ave aveVar) {
        this.d = e61Var;
        this.b = z;
        this.c = i;
        this.e = r71Var;
        this.f = runnable;
        this.h = context;
        this.n = aveVar;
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
                on3 on3Var = (on3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                iy4 iy4Var = (iy4) obj;
                on3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String K0 = DictationAsr.K0((ym3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    arrayList.add(new m7(on3Var.h, on3.S(str2), null, this.c, (z2 && str2.equals(K0)) ? true : z));
                    arrayList2.add(new qu2(on3Var, str, str2, (byte) 10));
                    i++;
                    z = false;
                }
                iy4Var.h(arrayList, arrayList2);
                break;
            default:
                e61 e61Var = (e61) obj5;
                r71 r71Var = (r71) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context = (Context) obj2;
                ave aveVar = (ave) obj;
                e61Var.setLoading(true);
                int i2 = this.c;
                if (!z2) {
                    qyd qydVar = new qyd();
                    iwb iwbVar = wu2.r(i2).b0;
                    qydVar.settings = iwbVar;
                    if (iwbVar == null) {
                        iwbVar = new jwb();
                        qydVar.settings = iwbVar;
                    }
                    iwbVar.hide_read_marks = false;
                    ConnectionsManager.getInstance(i2).sendRequest(qydVar, new wo0(context, aveVar, e61Var, r71Var, runnable, (byte) 9));
                    break;
                } else {
                    syd sydVar = new syd();
                    sydVar.key = i3c.y;
                    sydVar.rules.add(new k3c());
                    ConnectionsManager.getInstance(i2).sendRequest(sydVar, new y95(e61Var, r71Var, runnable, (byte) 16));
                    break;
                }
        }
    }

    public /* synthetic */ jn3(on3 on3Var, ym3 ym3Var, String str, String[] strArr, int i, boolean z, iy4 iy4Var) {
        this.d = on3Var;
        this.e = ym3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = iy4Var;
    }
}
