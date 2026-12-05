// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                rj.D((Context) obj3, (hvb) obj2, new eh(this.b, (de2) obj, (byte) 4));
                break;
            case 1:
                dp3 dp3Var = (dp3) obj4;
                String str = (String) obj3;
                zn3 zn3Var = (zn3) obj2;
                rz4 rz4Var = (rz4) obj;
                dp3Var.getClass();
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
                ArrayList o = ncc.o(null);
                int size = o.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = o.get(i);
                    i++;
                    fcc fccVar = (fcc) obj5;
                    if (fccVar != null && hashSet.add(fccVar.a)) {
                        arrayList3.add(fccVar.a);
                        arrayList4.add(fccVar.b);
                    }
                }
                ArrayList n = ncc.n();
                int size2 = n.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = n.get(i2);
                    i2++;
                    fcc fccVar2 = (fcc) obj6;
                    if (fccVar2 != null && hashSet.add(fccVar2.a)) {
                        arrayList3.add(fccVar2.a);
                        arrayList4.add(fccVar2.b);
                    }
                }
                zn3 zn3Var2 = dp3Var.K;
                boolean z = (zn3Var2 == null || zn3Var2.e == null || dp3Var.J == null) ? false : true;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    arrayList.add(new l7(dp3Var.h, (CharSequence) arrayList4.get(i3), null, this.b, z && str2.equals(dp3Var.K.e)));
                    arrayList2.add(new xo3(dp3Var, str2, (byte) 1));
                }
                rz4Var.h(arrayList, arrayList2);
                break;
            default:
                di2 di2Var = (di2) obj2;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = (TLRPC.TL_inputGroupCallSlug) obj;
                ((ly0) obj4).dismiss();
                Activity X = pl.X((Activity) obj3);
                if (X != null) {
                    kh7.e1().edit().putBoolean("callmiconstart", di2Var.a.q).apply();
                    psc.g(X, this.b, tL_inputGroupCallSlug, false, null, null);
                    break;
                }
                break;
        }
    }
}
