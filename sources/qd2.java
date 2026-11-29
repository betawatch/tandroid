// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qd2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qd2(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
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
                ((ud2) obj4).a();
                jk.D((Context) obj3, (wqb) obj2, new wh(this.b, (td2) obj, (byte) 4));
                break;
            case 1:
                io3 io3Var = (io3) obj4;
                String str = (String) obj3;
                jn3 jn3Var = (jn3) obj2;
                rx4 rx4Var = (rx4) obj;
                io3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                    arrayList3.add(str);
                    arrayList4.add(jn3Var.a());
                }
                ArrayList n = b8c.n(null);
                int size = n.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = n.get(i);
                    i++;
                    u7c u7cVar = (u7c) obj5;
                    if (u7cVar != null && hashSet.add(u7cVar.a)) {
                        arrayList3.add(u7cVar.a);
                        arrayList4.add(u7cVar.b);
                    }
                }
                ArrayList m = b8c.m();
                int size2 = m.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = m.get(i2);
                    i2++;
                    u7c u7cVar2 = (u7c) obj6;
                    if (u7cVar2 != null && hashSet.add(u7cVar2.a)) {
                        arrayList3.add(u7cVar2.a);
                        arrayList4.add(u7cVar2.b);
                    }
                }
                jn3 jn3Var2 = io3Var.K;
                boolean z = (jn3Var2 == null || jn3Var2.e == null || io3Var.J == null) ? false : true;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    arrayList.add(new k7(io3Var.h, (CharSequence) arrayList4.get(i3), null, this.b, z && str2.equals(io3Var.K.e)));
                    arrayList2.add(new do3(io3Var, str2, (byte) 1));
                }
                rx4Var.h(arrayList, arrayList2);
                break;
            default:
                vh2 vh2Var = (vh2) obj2;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = (TLRPC.TL_inputGroupCallSlug) obj;
                ((my0) obj4).dismiss();
                Activity W = hm.W((Activity) obj3);
                if (W != null) {
                    ye7.f1().edit().putBoolean("callmiconstart", vh2Var.a.q).apply();
                    aoc.g(W, this.b, tL_inputGroupCallSlug, false, null, null);
                    break;
                }
                break;
        }
    }
}
