// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_setGlobalPrivacySettings;
import org.telegram.tlgen.TLMethod_account_setPrivacy;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt3 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ qt3(f81 f81Var, boolean z, int i, t91 t91Var, Runnable runnable, Context context, h8c h8cVar) {
        this.d = f81Var;
        this.b = z;
        this.c = i;
        this.e = t91Var;
        this.f = runnable;
        this.h = context;
        this.n = h8cVar;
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
                ut3 ut3Var = (ut3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                z65 z65Var = (z65) obj;
                ut3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String M0 = DictationAsr.M0((ft3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    arrayList.add(new m7(ut3Var.h, ut3.R(str2), null, this.c, (z2 && str2.equals(M0)) ? true : z));
                    arrayList2.add(new x33(ut3Var, str, str2, (byte) 9));
                    i++;
                    z = false;
                }
                z65Var.h(arrayList, arrayList2);
                break;
            default:
                f81 f81Var = (f81) obj5;
                t91 t91Var = (t91) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context = (Context) obj2;
                h8c h8cVar = (h8c) obj;
                f81Var.setLoading(true);
                int i2 = this.c;
                if (!z2) {
                    TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings = new TLMethod_account_setGlobalPrivacySettings();
                    TLRPC.GlobalPrivacySettings globalPrivacySettings = j03.r(i2).b0;
                    tLMethod_account_setGlobalPrivacySettings.settings = globalPrivacySettings;
                    if (globalPrivacySettings == null) {
                        globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                        tLMethod_account_setGlobalPrivacySettings.settings = globalPrivacySettings;
                    }
                    globalPrivacySettings.hide_read_marks = false;
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_setGlobalPrivacySettings, new hq0(context, h8cVar, f81Var, t91Var, runnable, (byte) 8));
                    break;
                } else {
                    TLMethod_account_setPrivacy tLMethod_account_setPrivacy = new TLMethod_account_setPrivacy();
                    tLMethod_account_setPrivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    tLMethod_account_setPrivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_setPrivacy, new zi5(f81Var, t91Var, runnable, (byte) 16));
                    break;
                }
        }
    }

    public /* synthetic */ qt3(ut3 ut3Var, ft3 ft3Var, String str, String[] strArr, int i, boolean z, z65 z65Var) {
        this.d = ut3Var;
        this.e = ft3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = z65Var;
    }
}
