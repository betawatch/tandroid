// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oe2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ oe2(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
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
                ((se2) obj4).a();
                dk.D((Context) obj3, (yxb) obj2, new qh(this.b, (re2) obj, (byte) 4));
                break;
            case 1:
                zp3 zp3Var = (zp3) obj4;
                String str = (String) obj3;
                uo3 uo3Var = (uo3) obj2;
                o15 o15Var = (o15) obj;
                zp3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                    arrayList3.add(str);
                    arrayList4.add(uo3Var.a());
                }
                ArrayList o = hfc.o(null);
                int size = o.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = o.get(i);
                    i++;
                    zec zecVar = (zec) obj5;
                    if (zecVar != null && hashSet.add(zecVar.a)) {
                        arrayList3.add(zecVar.a);
                        arrayList4.add(zecVar.b);
                    }
                }
                ArrayList n = hfc.n();
                int size2 = n.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = n.get(i2);
                    i2++;
                    zec zecVar2 = (zec) obj6;
                    if (zecVar2 != null && hashSet.add(zecVar2.a)) {
                        arrayList3.add(zecVar2.a);
                        arrayList4.add(zecVar2.b);
                    }
                }
                uo3 uo3Var2 = zp3Var.K;
                boolean z = (uo3Var2 == null || uo3Var2.e == null || zp3Var.J == null) ? false : true;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    arrayList.add(new m7(zp3Var.h, (CharSequence) arrayList4.get(i3), null, this.b, z && str2.equals(zp3Var.K.e)));
                    arrayList2.add(new up3(zp3Var, str2, (byte) 1));
                }
                o15Var.h(arrayList, arrayList2);
                break;
            default:
                yi2 yi2Var = (yi2) obj2;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = (TLRPC.TL_inputGroupCallSlug) obj;
                ((vy0) obj4).dismiss();
                Activity X = bm.X((Activity) obj3);
                if (X != null) {
                    lj7.e1().edit().putBoolean("callmiconstart", yi2Var.a.q).apply();
                    hvc.g(X, this.b, tL_inputGroupCallSlug, false, null, null);
                    break;
                }
                break;
        }
    }
}
