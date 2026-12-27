// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jt3 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ jt3(z71 z71Var, boolean z, int i, n91 n91Var, Runnable runnable, Context context, krd krdVar) {
        this.d = z71Var;
        this.b = z;
        this.c = i;
        this.e = n91Var;
        this.f = runnable;
        this.h = context;
        this.n = krdVar;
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
                nt3 nt3Var = (nt3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                t65 t65Var = (t65) obj;
                nt3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String M0 = DictationAsr.M0((ys3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    arrayList.add(new m7(nt3Var.h, nt3.R(str2), null, this.c, (z2 && str2.equals(M0)) ? true : z));
                    arrayList2.add(new p33(nt3Var, str, str2, (byte) 9));
                    i++;
                    z = false;
                }
                t65Var.h(arrayList, arrayList2);
                break;
            default:
                z71 z71Var = (z71) obj5;
                n91 n91Var = (n91) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context = (Context) obj2;
                krd krdVar = (krd) obj;
                z71Var.setLoading(true);
                int i2 = this.c;
                if (!z2) {
                    juc jucVar = new juc();
                    TLRPC.GlobalPrivacySettings globalPrivacySettings = b03.r(i2).b0;
                    jucVar.settings = globalPrivacySettings;
                    if (globalPrivacySettings == null) {
                        globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                        jucVar.settings = globalPrivacySettings;
                    }
                    globalPrivacySettings.hide_read_marks = false;
                    ConnectionsManager.getInstance(i2).sendRequest(jucVar, new dq0(context, krdVar, z71Var, n91Var, runnable, (byte) 8));
                    break;
                } else {
                    luc lucVar = new luc();
                    lucVar.key = p4c.y;
                    lucVar.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(lucVar, new qi5(z71Var, n91Var, runnable, (byte) 16));
                    break;
                }
        }
    }

    public /* synthetic */ jt3(nt3 nt3Var, ys3 ys3Var, String str, String[] strArr, int i, boolean z, t65 t65Var) {
        this.d = nt3Var;
        this.e = ys3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = t65Var;
    }
}
