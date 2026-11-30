// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tc2(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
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
                ((wc2) obj4).a();
                ij.D((Context) obj3, (kqb) obj2, new vg(this.b, (vc2) obj, (byte) 4));
                break;
            case 1:
                ln3 ln3Var = (ln3) obj4;
                String str = (String) obj3;
                mm3 mm3Var = (mm3) obj2;
                ww4 ww4Var = (ww4) obj;
                ln3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                    arrayList3.add(str);
                    arrayList4.add(mm3Var.a());
                }
                ArrayList n = r7c.n(null);
                int size = n.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = n.get(i);
                    i++;
                    k7c k7cVar = (k7c) obj5;
                    if (k7cVar != null && hashSet.add(k7cVar.a)) {
                        arrayList3.add(k7cVar.a);
                        arrayList4.add(k7cVar.b);
                    }
                }
                ArrayList m = r7c.m();
                int size2 = m.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = m.get(i2);
                    i2++;
                    k7c k7cVar2 = (k7c) obj6;
                    if (k7cVar2 != null && hashSet.add(k7cVar2.a)) {
                        arrayList3.add(k7cVar2.a);
                        arrayList4.add(k7cVar2.b);
                    }
                }
                mm3 mm3Var2 = ln3Var.K;
                boolean z = (mm3Var2 == null || mm3Var2.e == null || ln3Var.J == null) ? false : true;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    arrayList.add(new k7(ln3Var.h, (CharSequence) arrayList4.get(i3), null, this.b, z && str2.equals(ln3Var.K.e)));
                    arrayList2.add(new gn3(ln3Var, str2, (byte) 1));
                }
                ww4Var.h(arrayList, arrayList2);
                break;
            default:
                xg2 xg2Var = (xg2) obj2;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = (TLRPC.TL_inputGroupCallSlug) obj;
                ((nx0) obj4).dismiss();
                Activity X = gl.X((Activity) obj3);
                if (X != null) {
                    ce7.e1().edit().putBoolean("callmiconstart", xg2Var.a.q).apply();
                    pnc.g(X, this.b, tL_inputGroupCallSlug, false, null, null);
                    break;
                }
                break;
        }
    }
}
