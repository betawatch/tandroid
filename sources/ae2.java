// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ae2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ae2(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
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
                ((ee2) obj4).a();
                qj.D((Context) obj3, (stb) obj2, new dh(this.b, (de2) obj, (byte) 4));
                break;
            case 1:
                cp3 cp3Var = (cp3) obj4;
                String str = (String) obj3;
                zn3 zn3Var = (zn3) obj2;
                iz4 iz4Var = (iz4) obj;
                cp3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                    arrayList3.add(str);
                    arrayList4.add(zn3Var.a());
                }
                ArrayList n = zac.n(null);
                int size = n.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = n.get(i);
                    i++;
                    sac sacVar = (sac) obj5;
                    if (sacVar != null && hashSet.add(sacVar.a)) {
                        arrayList3.add(sacVar.a);
                        arrayList4.add(sacVar.b);
                    }
                }
                ArrayList m = zac.m();
                int size2 = m.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = m.get(i2);
                    i2++;
                    sac sacVar2 = (sac) obj6;
                    if (sacVar2 != null && hashSet.add(sacVar2.a)) {
                        arrayList3.add(sacVar2.a);
                        arrayList4.add(sacVar2.b);
                    }
                }
                zn3 zn3Var2 = cp3Var.K;
                boolean z = (zn3Var2 == null || zn3Var2.e == null || cp3Var.J == null) ? false : true;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    arrayList.add(new k7(cp3Var.h, (CharSequence) arrayList4.get(i3), null, this.b, z && str2.equals(cp3Var.K.e)));
                    arrayList2.add(new wo3(cp3Var, str2, (byte) 1));
                }
                iz4Var.h(arrayList, arrayList2);
                break;
            default:
                di2 di2Var = (di2) obj2;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = (TLRPC.TL_inputGroupCallSlug) obj;
                ((ky0) obj4).dismiss();
                Activity X = ol.X((Activity) obj3);
                if (X != null) {
                    zg7.e1().edit().putBoolean("callmiconstart", di2Var.a.q).apply();
                    brc.g(X, this.b, tL_inputGroupCallSlug, false, null, null);
                    break;
                }
                break;
        }
    }
}
