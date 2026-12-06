// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class j5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qy0[] b;
    public final /* synthetic */ Context c;

    public /* synthetic */ j5b(Context context, qy0[] qy0VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = qy0VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qy0 qy0Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        qy0[] qy0VarArr = this.b;
        switch (b) {
            case 0:
                kya kyaVar = new kya(context);
                if (!ul.Q1() && !ul.u1(qy0VarArr[0].f1) && (qy0Var = qy0VarArr[0]) != null && (eVar = qy0Var.f1) != null) {
                    kyaVar.U(eVar);
                }
                kyaVar.show();
                break;
            case 1:
                qy0VarArr[0].dismiss();
                q11.u(context, fg6.M0(2131751993, null));
                break;
            case 2:
                qy0VarArr[0].dismiss();
                q11.w(context, fg6.M0(2131751988, null), false);
                break;
            default:
                qy0VarArr[0].dismiss();
                q11.u(context, fg6.M0(2131751985, null));
                break;
        }
    }

    public /* synthetic */ j5b(qy0[] qy0VarArr, Context context, byte b) {
        this.a = b;
        this.b = qy0VarArr;
        this.c = context;
    }
}
