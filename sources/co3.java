// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co3 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ co3(o51 o51Var, boolean z, int i, c71 c71Var, Runnable runnable, Context context, atb atbVar) {
        this.d = o51Var;
        this.b = z;
        this.c = i;
        this.e = c71Var;
        this.f = runnable;
        this.h = context;
        this.n = atbVar;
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
                ho3 ho3Var = (ho3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                ny4 ny4Var = (ny4) obj;
                ho3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String j0 = DictationAsr.j0((sn3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    arrayList.add(new k7(ho3Var.h, ho3.R(str2), null, this.c, (z2 && str2.equals(j0)) ? true : z));
                    arrayList2.add(new kw2(ho3Var, str, str2, (byte) 10));
                    i++;
                    z = false;
                }
                ny4Var.h(arrayList, arrayList2);
                break;
            default:
                o51 o51Var = (o51) obj5;
                c71 c71Var = (c71) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context = (Context) obj2;
                atb atbVar = (atb) obj;
                o51Var.setLoading(true);
                int i2 = this.c;
                if (!z2) {
                    TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
                    TLRPC.GlobalPrivacySettings globalPrivacySettings = pw2.r(i2).Y;
                    setglobalprivacysettings.settings = globalPrivacySettings;
                    if (globalPrivacySettings == null) {
                        globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                        setglobalprivacysettings.settings = globalPrivacySettings;
                    }
                    globalPrivacySettings.hide_read_marks = false;
                    ConnectionsManager.getInstance(i2).sendRequest(setglobalprivacysettings, new tn0(context, atbVar, o51Var, c71Var, runnable, (byte) 9));
                    break;
                } else {
                    TL_account.setPrivacy setprivacy = new TL_account.setPrivacy();
                    setprivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    setprivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(setprivacy, new k95(o51Var, c71Var, runnable, (byte) 13));
                    break;
                }
        }
    }

    public /* synthetic */ co3(ho3 ho3Var, sn3 sn3Var, String str, String[] strArr, int i, boolean z, ny4 ny4Var) {
        this.d = ho3Var;
        this.e = sn3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = ny4Var;
    }
}
