// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class to3 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ to3(k61 k61Var, boolean z, int i, x71 x71Var, Runnable runnable, Context context, wue wueVar) {
        this.d = k61Var;
        this.b = z;
        this.c = i;
        this.e = x71Var;
        this.f = runnable;
        this.h = context;
        this.n = wueVar;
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
                xo3 xo3Var = (xo3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                d05 d05Var = (d05) obj;
                xo3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String M0 = DictationAsr.M0((io3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    arrayList.add(new m7(xo3Var.h, xo3.S(str2), null, this.c, (z2 && str2.equals(M0)) ? true : z));
                    arrayList2.add(new ov2(xo3Var, str, str2, (byte) 10));
                    i++;
                    z = false;
                }
                d05Var.h(arrayList, arrayList2);
                break;
            default:
                k61 k61Var = (k61) obj5;
                x71 x71Var = (x71) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context = (Context) obj2;
                wue wueVar = (wue) obj;
                k61Var.setLoading(true);
                int i2 = this.c;
                if (!z2) {
                    lyd lydVar = new lyd();
                    qyb qybVar = uv2.r(i2).b0;
                    lydVar.settings = qybVar;
                    if (qybVar == null) {
                        qybVar = new ryb();
                        lydVar.settings = qybVar;
                    }
                    qybVar.hide_read_marks = false;
                    ConnectionsManager.getInstance(i2).sendRequest(lydVar, new zo0(context, wueVar, k61Var, x71Var, runnable, (byte) 8));
                    break;
                } else {
                    nyd nydVar = new nyd();
                    nydVar.key = y4c.y;
                    nydVar.rules.add(new a5c());
                    ConnectionsManager.getInstance(i2).sendRequest(nydVar, new ub5(k61Var, x71Var, runnable, (byte) 16));
                    break;
                }
        }
    }

    public /* synthetic */ to3(xo3 xo3Var, io3 io3Var, String str, String[] strArr, int i, boolean z, d05 d05Var) {
        this.d = xo3Var;
        this.e = io3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = d05Var;
    }
}
