// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ez4 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mz4 b;

    public /* synthetic */ ez4(mz4 mz4Var, byte b) {
        this.a = b;
        this.b = mz4Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        wfb wfbVar;
        byte b = this.a;
        mz4 mz4Var = this.b;
        switch (b) {
            case 0:
                wfb wfbVar2 = (wfb) obj;
                azd azdVar = new azd();
                azdVar.birthday = wfbVar2;
                x8d c2 = rd7.w1(mz4Var.a).c2(yhf.h(mz4Var.a).e());
                if (c2 != null) {
                    wfbVar = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = wfbVar2;
                } else {
                    wfbVar = null;
                }
                ConnectionsManager.getInstance(mz4Var.a).sendRequest(azdVar, new to0((Object) mz4Var, (Object) c2, (Object) wfbVar, (byte) 27), 1024);
                rd7.w1(mz4Var.a).n2();
                rd7.w1(mz4Var.a).A4(0L, "BIRTHDAY_SETUP");
                jq7.f(mz4Var.a).k(jq7.u1, new Object[0]);
                mz4Var.h2.O(true);
                break;
            case 1:
                ArrayList arrayList = mz4Var.g2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                break;
            default:
                ((Boolean) obj).getClass();
                mz4Var.dismiss();
                break;
        }
    }
}
