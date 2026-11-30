// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn3 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ kn3(d51 d51Var, boolean z, int i, r61 r61Var, Runnable runnable, Context context, trb trbVar) {
        this.d = d51Var;
        this.b = z;
        this.c = i;
        this.e = r61Var;
        this.f = runnable;
        this.h = context;
        this.n = trbVar;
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
                rx4 rx4Var = (rx4) obj;
                on3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String j0 = DictationAsr.j0((an3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    arrayList.add(new k7(on3Var.h, on3.R(str2), null, this.c, (z2 && str2.equals(j0)) ? true : z));
                    arrayList2.add(new nv2(on3Var, str, str2, (byte) 11));
                    i++;
                    z = false;
                }
                rx4Var.h(arrayList, arrayList2);
                break;
            default:
                d51 d51Var = (d51) obj5;
                r61 r61Var = (r61) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context = (Context) obj2;
                trb trbVar = (trb) obj;
                d51Var.setLoading(true);
                int i2 = this.c;
                if (!z2) {
                    TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
                    TLRPC.GlobalPrivacySettings globalPrivacySettings = wv2.r(i2).Y;
                    setglobalprivacysettings.settings = globalPrivacySettings;
                    if (globalPrivacySettings == null) {
                        globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                        setglobalprivacysettings.settings = globalPrivacySettings;
                    }
                    globalPrivacySettings.hide_read_marks = false;
                    ConnectionsManager.getInstance(i2).sendRequest(setglobalprivacysettings, new in0(context, trbVar, d51Var, r61Var, runnable, (byte) 9));
                    break;
                } else {
                    TL_account.setPrivacy setprivacy = new TL_account.setPrivacy();
                    setprivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    setprivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(setprivacy, new n85(d51Var, r61Var, runnable, (byte) 13));
                    break;
                }
        }
    }

    public /* synthetic */ kn3(on3 on3Var, an3 an3Var, String str, String[] strArr, int i, boolean z, rx4 rx4Var) {
        this.d = on3Var;
        this.e = an3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = rx4Var;
    }
}
