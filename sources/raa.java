// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class raa implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ waa b;

    public /* synthetic */ raa(waa waaVar, byte b) {
        this.a = b;
        this.b = waaVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        waa waaVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = waaVar.a2;
                uaa uaaVar = waaVar.p2;
                waaVar.h2 = str;
                byte b2 = waaVar.l2;
                if (b2 == 1) {
                    nm.r(uaaVar);
                    nm.i3(uaaVar, 350L);
                    break;
                } else if (b2 == 2) {
                    if (!TextUtils.isEmpty(str)) {
                        nm.r(uaaVar);
                        nm.i3(uaaVar, 350L);
                        break;
                    } else {
                        nm.r(uaaVar);
                        arrayList.clear();
                        arrayList.addAll(mp0.f(waaVar.k2.id));
                        waaVar.d1(false, true);
                        waaVar.a1(true);
                        break;
                    }
                } else if (b2 == 3) {
                    waaVar.d1(false, true);
                    waaVar.a1(true);
                    break;
                }
                break;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = waaVar.a2;
                if (!TextUtils.isEmpty(waaVar.h2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    waaVar.e1(true, true);
                    waaVar.a1(true);
                    break;
                }
                break;
        }
    }
}
