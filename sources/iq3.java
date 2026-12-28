// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iq3 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ iq3(v61 v61Var, boolean z, int i, i81 i81Var, Runnable runnable, Context context, wie wieVar) {
        this.d = v61Var;
        this.b = z;
        this.c = i;
        this.e = i81Var;
        this.f = runnable;
        this.h = context;
        this.n = wieVar;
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
                mq3 mq3Var = (mq3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                s25 s25Var = (s25) obj;
                mq3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String M0 = DictationAsr.M0((xp3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    arrayList.add(new k7(mq3Var.h, mq3.Q(str2), null, this.c, (z2 && str2.equals(M0)) ? true : z));
                    arrayList2.add(new u03(mq3Var, str, str2, (byte) 9));
                    i++;
                    z = false;
                }
                s25Var.h(arrayList, arrayList2);
                break;
            default:
                v61 v61Var = (v61) obj5;
                i81 i81Var = (i81) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context = (Context) obj2;
                wie wieVar = (wie) obj;
                v61Var.setLoading(true);
                int i2 = this.c;
                if (!z2) {
                    omd omdVar = new omd();
                    x0c x0cVar = hx2.r(i2).b0;
                    omdVar.settings = x0cVar;
                    if (x0cVar == null) {
                        x0cVar = new y0c();
                        omdVar.settings = x0cVar;
                    }
                    x0cVar.hide_read_marks = false;
                    ConnectionsManager.getInstance(i2).sendRequest(omdVar, new hp0(context, wieVar, v61Var, i81Var, runnable, (byte) 8));
                    break;
                } else {
                    qmd qmdVar = new qmd();
                    qmdVar.key = g6c.y;
                    qmdVar.rules.add(new i6c());
                    ConnectionsManager.getInstance(i2).sendRequest(qmdVar, new me5(v61Var, i81Var, runnable, (byte) 13));
                    break;
                }
        }
    }

    public /* synthetic */ iq3(mq3 mq3Var, xp3 xp3Var, String str, String[] strArr, int i, boolean z, s25 s25Var) {
        this.d = mq3Var;
        this.e = xp3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = s25Var;
    }
}
