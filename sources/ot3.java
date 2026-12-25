// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_setGlobalPrivacySettings;
import org.telegram.tlgen.TLMethod_account_setPrivacy;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ot3 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ot3(d81 d81Var, boolean z, int i, r91 r91Var, Runnable runnable, Context context, z6c z6cVar) {
        this.d = d81Var;
        this.b = z;
        this.c = i;
        this.e = r91Var;
        this.f = runnable;
        this.h = context;
        this.n = z6cVar;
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
                st3 st3Var = (st3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                w65 w65Var = (w65) obj;
                st3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String M0 = DictationAsr.M0((dt3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    arrayList.add(new m7(st3Var.h, st3.R(str2), null, this.c, (z2 && str2.equals(M0)) ? true : z));
                    arrayList2.add(new v33(st3Var, str, str2, (byte) 9));
                    i++;
                    z = false;
                }
                w65Var.h(arrayList, arrayList2);
                break;
            default:
                d81 d81Var = (d81) obj5;
                r91 r91Var = (r91) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context = (Context) obj2;
                z6c z6cVar = (z6c) obj;
                d81Var.setLoading(true);
                int i2 = this.c;
                if (!z2) {
                    TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings = new TLMethod_account_setGlobalPrivacySettings();
                    TLRPC.GlobalPrivacySettings globalPrivacySettings = h03.r(i2).b0;
                    tLMethod_account_setGlobalPrivacySettings.settings = globalPrivacySettings;
                    if (globalPrivacySettings == null) {
                        globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                        tLMethod_account_setGlobalPrivacySettings.settings = globalPrivacySettings;
                    }
                    globalPrivacySettings.hide_read_marks = false;
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_setGlobalPrivacySettings, new gq0(context, z6cVar, d81Var, r91Var, runnable, (byte) 8));
                    break;
                } else {
                    TLMethod_account_setPrivacy tLMethod_account_setPrivacy = new TLMethod_account_setPrivacy();
                    tLMethod_account_setPrivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    tLMethod_account_setPrivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_setPrivacy, new vi5(d81Var, r91Var, runnable, (byte) 13));
                    break;
                }
        }
    }

    public /* synthetic */ ot3(st3 st3Var, dt3 dt3Var, String str, String[] strArr, int i, boolean z, w65 w65Var) {
        this.d = st3Var;
        this.e = dt3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = w65Var;
    }
}
