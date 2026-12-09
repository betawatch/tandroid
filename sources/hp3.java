// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hp3 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ hp3(l61 l61Var, boolean z, int i, z71 z71Var, Runnable runnable, Context context, iwb iwbVar) {
        this.d = l61Var;
        this.b = z;
        this.c = i;
        this.e = z71Var;
        this.f = runnable;
        this.h = context;
        this.n = iwbVar;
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
                lp3 lp3Var = (lp3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                w05 w05Var = (w05) obj;
                lp3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String v0 = DictationAsr.v0((vo3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    arrayList.add(new m7(lp3Var.h, lp3.R(str2), null, this.c, (z2 && str2.equals(v0)) ? true : z));
                    arrayList2.add(new nx2(lp3Var, str, str2, (byte) 10));
                    i++;
                    z = false;
                }
                w05Var.h(arrayList, arrayList2);
                break;
            default:
                l61 l61Var = (l61) obj5;
                z71 z71Var = (z71) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context = (Context) obj2;
                iwb iwbVar = (iwb) obj;
                l61Var.setLoading(true);
                int i2 = this.c;
                if (!z2) {
                    TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
                    TLRPC.GlobalPrivacySettings globalPrivacySettings = sx2.r(i2).Y;
                    setglobalprivacysettings.settings = globalPrivacySettings;
                    if (globalPrivacySettings == null) {
                        globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                        setglobalprivacysettings.settings = globalPrivacySettings;
                    }
                    globalPrivacySettings.hide_read_marks = false;
                    ConnectionsManager.getInstance(i2).sendRequest(setglobalprivacysettings, new qo0(context, iwbVar, l61Var, z71Var, runnable, (byte) 9));
                    break;
                } else {
                    TL_account.setPrivacy setprivacy = new TL_account.setPrivacy();
                    setprivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    setprivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(setprivacy, new zb5(l61Var, z71Var, runnable, (byte) 13));
                    break;
                }
        }
    }

    public /* synthetic */ hp3(lp3 lp3Var, vo3 vo3Var, String str, String[] strArr, int i, boolean z, w05 w05Var) {
        this.d = lp3Var;
        this.e = vo3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = w05Var;
    }
}
