// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ac2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ac2(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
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
                ((dc2) obj4).a();
                sk.D((Context) obj3, (ave) obj2, new ri(this.b, obj, (byte) 4));
                break;
            case 1:
                on3 on3Var = (on3) obj4;
                String str = (String) obj3;
                jm3 jm3Var = (jm3) obj2;
                iy4 iy4Var = (iy4) obj;
                on3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                    arrayList3.add(str);
                    arrayList4.add(jm3Var.a());
                }
                ArrayList q = fcf.q(null);
                int size = q.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = q.get(i);
                    i++;
                    ybf ybfVar = (ybf) obj5;
                    if (ybfVar != null && hashSet.add(ybfVar.a)) {
                        arrayList3.add(ybfVar.a);
                        arrayList4.add(ybfVar.b);
                    }
                }
                ArrayList p = fcf.p();
                int size2 = p.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = p.get(i2);
                    i2++;
                    ybf ybfVar2 = (ybf) obj6;
                    if (ybfVar2 != null && hashSet.add(ybfVar2.a)) {
                        arrayList3.add(ybfVar2.a);
                        arrayList4.add(ybfVar2.b);
                    }
                }
                jm3 jm3Var2 = on3Var.N;
                boolean z = (jm3Var2 == null || jm3Var2.e == null || on3Var.M == null) ? false : true;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    arrayList.add(new m7(on3Var.h, (CharSequence) arrayList4.get(i3), null, this.b, z && str2.equals(on3Var.N.e)));
                    arrayList2.add(new in3(on3Var, str2, (byte) 1));
                }
                iy4Var.h(arrayList, arrayList2);
                break;
            default:
                cg2 cg2Var = (cg2) obj2;
                m0c m0cVar = (m0c) obj;
                ((ny0) obj4).dismiss();
                Activity X = pm.X((Activity) obj3);
                if (X != null) {
                    rd7.g1().edit().putBoolean("callmiconstart", cg2Var.a.q).apply();
                    efi.g(X, this.b, m0cVar, false, null, null);
                    break;
                }
                break;
        }
    }
}
