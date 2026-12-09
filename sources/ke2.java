// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ke2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ke2(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((ne2) obj4).a();
                dk.D((Context) obj3, (iwb) obj2, new qh(this.b, (me2) obj, (byte) 4));
                break;
            case 1:
                lp3 lp3Var = (lp3) obj4;
                String str = (String) obj3;
                io3 io3Var = (io3) obj2;
                w05 w05Var = (w05) obj;
                lp3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                    arrayList3.add(str);
                    arrayList4.add(io3Var.a());
                }
                ArrayList o = ndc.o(null);
                int size = o.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = o.get(i);
                    i++;
                    fdc fdcVar = (fdc) obj5;
                    if (fdcVar != null && hashSet.add(fdcVar.a)) {
                        arrayList3.add(fdcVar.a);
                        arrayList4.add(fdcVar.b);
                    }
                }
                ArrayList n = ndc.n();
                int size2 = n.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = n.get(i2);
                    i2++;
                    fdc fdcVar2 = (fdc) obj6;
                    if (fdcVar2 != null && hashSet.add(fdcVar2.a)) {
                        arrayList3.add(fdcVar2.a);
                        arrayList4.add(fdcVar2.b);
                    }
                }
                io3 io3Var2 = lp3Var.K;
                boolean z = (io3Var2 == null || io3Var2.e == null || lp3Var.J == null) ? false : true;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    arrayList.add(new m7(lp3Var.h, (CharSequence) arrayList4.get(i3), null, this.b, z && str2.equals(lp3Var.K.e)));
                    arrayList2.add(new gp3(lp3Var, str2, (byte) 1));
                }
                w05Var.h(arrayList, arrayList2);
                break;
            default:
                mi2 mi2Var = (mi2) obj2;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = (TLRPC.TL_inputGroupCallSlug) obj;
                ((vy0) obj4).dismiss();
                Activity X = bm.X((Activity) obj3);
                if (X != null) {
                    xi7.e1().edit().putBoolean("callmiconstart", mi2Var.a.q).apply();
                    ptc.g(X, this.b, tL_inputGroupCallSlug, false, null, null);
                    break;
                }
                break;
        }
    }
}
