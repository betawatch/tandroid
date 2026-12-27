// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ lg2(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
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
                ((og2) obj4).a();
                dl.D((Context) obj3, (bqd) obj2, new qi(this.b, (ng2) obj, (byte) 4));
                break;
            case 1:
                mt3 mt3Var = (mt3) obj4;
                String str = (String) obj3;
                gs3 gs3Var = (gs3) obj2;
                s65 s65Var = (s65) obj;
                mt3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                    arrayList3.add(str);
                    arrayList4.add(gs3Var.a());
                }
                ArrayList o = z7e.o(null);
                int size = o.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = o.get(i);
                    i++;
                    r7e r7eVar = (r7e) obj5;
                    if (r7eVar != null && hashSet.add(r7eVar.a)) {
                        arrayList3.add(r7eVar.a);
                        arrayList4.add(r7eVar.b);
                    }
                }
                ArrayList n = z7e.n();
                int size2 = n.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = n.get(i2);
                    i2++;
                    r7e r7eVar2 = (r7e) obj6;
                    if (r7eVar2 != null && hashSet.add(r7eVar2.a)) {
                        arrayList3.add(r7eVar2.a);
                        arrayList4.add(r7eVar2.b);
                    }
                }
                gs3 gs3Var2 = mt3Var.N;
                boolean z = (gs3Var2 == null || gs3Var2.e == null || mt3Var.M == null) ? false : true;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    arrayList.add(new m7(mt3Var.h, (CharSequence) arrayList4.get(i3), null, this.b, z && str2.equals(mt3Var.N.e)));
                    arrayList2.add(new ht3(mt3Var, str2, (byte) 1));
                }
                s65Var.h(arrayList, arrayList2);
                break;
            default:
                vk2 vk2Var = (vk2) obj2;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = (TLRPC.TL_inputGroupCallSlug) obj;
                ((d01) obj4).dismiss();
                Activity X = an.X((Activity) obj3);
                if (X != null) {
                    wp7.g1().edit().putBoolean("callmiconstart", vk2Var.a.q).apply();
                    wpe.g(X, this.b, tL_inputGroupCallSlug, false, null, null);
                    break;
                }
                break;
        }
    }
}
