// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo3 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ eo3(c61 c61Var, boolean z, int i, q71 q71Var, Runnable runnable, Context context, wqb wqbVar) {
        this.d = c61Var;
        this.b = z;
        this.c = i;
        this.e = q71Var;
        this.f = runnable;
        this.h = context;
        this.n = wqbVar;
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
                io3 io3Var = (io3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                rx4 rx4Var = (rx4) obj;
                io3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String i0 = DictationAsr.i0((un3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    arrayList.add(new k7(io3Var.h, io3.R(str2), null, this.c, (z2 && str2.equals(i0)) ? true : z));
                    arrayList2.add(new iw2(io3Var, str, str2, (byte) 11));
                    i++;
                    z = false;
                }
                rx4Var.h(arrayList, arrayList2);
                break;
            default:
                c61 c61Var = (c61) obj5;
                q71 q71Var = (q71) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context = (Context) obj2;
                wqb wqbVar = (wqb) obj;
                c61Var.setLoading(true);
                int i2 = this.c;
                if (!z2) {
                    TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
                    TLRPC.GlobalPrivacySettings globalPrivacySettings = rw2.r(i2).Y;
                    setglobalprivacysettings.settings = globalPrivacySettings;
                    if (globalPrivacySettings == null) {
                        globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                        setglobalprivacysettings.settings = globalPrivacySettings;
                    }
                    globalPrivacySettings.hide_read_marks = false;
                    ConnectionsManager.getInstance(i2).sendRequest(setglobalprivacysettings, new io0(context, wqbVar, c61Var, q71Var, runnable, (byte) 9));
                    break;
                } else {
                    TL_account.setPrivacy setprivacy = new TL_account.setPrivacy();
                    setprivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    setprivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(setprivacy, new e85(c61Var, q71Var, runnable, (byte) 13));
                    break;
                }
        }
    }

    public /* synthetic */ eo3(io3 io3Var, un3 un3Var, String str, String[] strArr, int i, boolean z, rx4 rx4Var) {
        this.d = io3Var;
        this.e = un3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = rx4Var;
    }
}
