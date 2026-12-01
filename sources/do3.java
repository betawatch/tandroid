// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class do3 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ do3(o51 o51Var, boolean z, int i, c71 c71Var, Runnable runnable, Context context, ysb ysbVar) {
        this.d = o51Var;
        this.b = z;
        this.c = i;
        this.e = c71Var;
        this.f = runnable;
        this.h = context;
        this.n = ysbVar;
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
                oy4 oy4Var = (oy4) obj;
                io3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String j0 = DictationAsr.j0((tn3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    arrayList.add(new k7(io3Var.h, io3.R(str2), null, this.c, (z2 && str2.equals(j0)) ? true : z));
                    arrayList2.add(new kw2(io3Var, str, str2, (byte) 10));
                    i++;
                    z = false;
                }
                oy4Var.h(arrayList, arrayList2);
                break;
            default:
                o51 o51Var = (o51) obj5;
                c71 c71Var = (c71) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context = (Context) obj2;
                ysb ysbVar = (ysb) obj;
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
                    ConnectionsManager.getInstance(i2).sendRequest(setglobalprivacysettings, new tn0(context, ysbVar, o51Var, c71Var, runnable, (byte) 9));
                    break;
                } else {
                    TL_account.setPrivacy setprivacy = new TL_account.setPrivacy();
                    setprivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    setprivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(setprivacy, new l95(o51Var, c71Var, runnable, (byte) 13));
                    break;
                }
        }
    }

    public /* synthetic */ do3(io3 io3Var, tn3 tn3Var, String str, String[] strArr, int i, boolean z, oy4 oy4Var) {
        this.d = io3Var;
        this.e = tn3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = oy4Var;
    }
}
