// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tg2(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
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
                ((wg2) obj4).a();
                el.D((Context) obj3, (z6c) obj2, new ri(this.b, (vg2) obj, (byte) 4));
                break;
            case 1:
                st3 st3Var = (st3) obj4;
                String str = (String) obj3;
                ls3 ls3Var = (ls3) obj2;
                w65 w65Var = (w65) obj;
                st3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                    arrayList3.add(str);
                    arrayList4.add(ls3Var.a());
                }
                ArrayList o = yoc.o(null);
                int size = o.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = o.get(i);
                    i++;
                    qoc qocVar = (qoc) obj5;
                    if (qocVar != null && hashSet.add(qocVar.a)) {
                        arrayList3.add(qocVar.a);
                        arrayList4.add(qocVar.b);
                    }
                }
                ArrayList n = yoc.n();
                int size2 = n.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = n.get(i2);
                    i2++;
                    qoc qocVar2 = (qoc) obj6;
                    if (qocVar2 != null && hashSet.add(qocVar2.a)) {
                        arrayList3.add(qocVar2.a);
                        arrayList4.add(qocVar2.b);
                    }
                }
                ls3 ls3Var2 = st3Var.N;
                boolean z = (ls3Var2 == null || ls3Var2.e == null || st3Var.M == null) ? false : true;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    arrayList.add(new m7(st3Var.h, (CharSequence) arrayList4.get(i3), null, this.b, z && str2.equals(st3Var.N.e)));
                    arrayList2.add(new nt3(st3Var, str2, (byte) 1));
                }
                w65Var.h(arrayList, arrayList2);
                break;
            default:
                dl2 dl2Var = (dl2) obj2;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = (TLRPC.TL_inputGroupCallSlug) obj;
                ((h01) obj4).dismiss();
                Activity X = cn.X((Activity) obj3);
                if (X != null) {
                    cq7.g1().edit().putBoolean("callmiconstart", dl2Var.a.q).apply();
                    t6d.g(X, this.b, tL_inputGroupCallSlug, false, null, null);
                    break;
                }
                break;
        }
    }
}
