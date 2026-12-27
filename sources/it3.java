// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class it3 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ it3(y71 y71Var, boolean z, int i, m91 m91Var, Runnable runnable, Context context, bqd bqdVar) {
        this.d = y71Var;
        this.b = z;
        this.c = i;
        this.e = m91Var;
        this.f = runnable;
        this.h = context;
        this.n = bqdVar;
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
                mt3 mt3Var = (mt3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                s65 s65Var = (s65) obj;
                mt3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String M0 = DictationAsr.M0((xs3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    arrayList.add(new m7(mt3Var.h, mt3.R(str2), null, this.c, (z2 && str2.equals(M0)) ? true : z));
                    arrayList2.add(new o33(mt3Var, str, str2, (byte) 9));
                    i++;
                    z = false;
                }
                s65Var.h(arrayList, arrayList2);
                break;
            default:
                y71 y71Var = (y71) obj5;
                m91 m91Var = (m91) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context = (Context) obj2;
                bqd bqdVar = (bqd) obj;
                y71Var.setLoading(true);
                int i2 = this.c;
                if (!z2) {
                    btc btcVar = new btc();
                    TLRPC.GlobalPrivacySettings globalPrivacySettings = a03.r(i2).b0;
                    btcVar.settings = globalPrivacySettings;
                    if (globalPrivacySettings == null) {
                        globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                        btcVar.settings = globalPrivacySettings;
                    }
                    globalPrivacySettings.hide_read_marks = false;
                    ConnectionsManager.getInstance(i2).sendRequest(btcVar, new dq0(context, bqdVar, y71Var, m91Var, runnable, (byte) 8));
                    break;
                } else {
                    dtc dtcVar = new dtc();
                    dtcVar.key = i3c.y;
                    dtcVar.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(dtcVar, new oi5(y71Var, m91Var, runnable, (byte) 13));
                    break;
                }
        }
    }

    public /* synthetic */ it3(mt3 mt3Var, xs3 xs3Var, String str, String[] strArr, int i, boolean z, s65 s65Var) {
        this.d = mt3Var;
        this.e = xs3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = s65Var;
    }
}
