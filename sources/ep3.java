// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep3 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ep3(g61 g61Var, boolean z, int i, u71 u71Var, Runnable runnable, Context context, nvb nvbVar) {
        this.d = g61Var;
        this.b = z;
        this.c = i;
        this.e = u71Var;
        this.f = runnable;
        this.h = context;
        this.n = nvbVar;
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
                ip3 ip3Var = (ip3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                xz4 xz4Var = (xz4) obj;
                ip3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String v0 = DictationAsr.v0((so3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    arrayList.add(new m7(ip3Var.h, ip3.R(str2), null, this.c, (z2 && str2.equals(v0)) ? true : z));
                    arrayList2.add(new ix2(ip3Var, str, str2, (byte) 10));
                    i++;
                    z = false;
                }
                xz4Var.h(arrayList, arrayList2);
                break;
            default:
                g61 g61Var = (g61) obj5;
                u71 u71Var = (u71) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context = (Context) obj2;
                nvb nvbVar = (nvb) obj;
                g61Var.setLoading(true);
                int i2 = this.c;
                if (!z2) {
                    TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
                    TLRPC.GlobalPrivacySettings globalPrivacySettings = nx2.r(i2).Y;
                    setglobalprivacysettings.settings = globalPrivacySettings;
                    if (globalPrivacySettings == null) {
                        globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                        setglobalprivacysettings.settings = globalPrivacySettings;
                    }
                    globalPrivacySettings.hide_read_marks = false;
                    ConnectionsManager.getInstance(i2).sendRequest(setglobalprivacysettings, new lo0(context, nvbVar, g61Var, u71Var, runnable, (byte) 9));
                    break;
                } else {
                    TL_account.setPrivacy setprivacy = new TL_account.setPrivacy();
                    setprivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    setprivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(setprivacy, new ua5(g61Var, u71Var, runnable, (byte) 13));
                    break;
                }
        }
    }

    public /* synthetic */ ep3(ip3 ip3Var, so3 so3Var, String str, String[] strArr, int i, boolean z, xz4 xz4Var) {
        this.d = ip3Var;
        this.e = so3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = xz4Var;
    }
}
