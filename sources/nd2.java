// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nd2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ nd2(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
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
                ((rd2) obj4).a();
                ij.D((Context) obj3, (atb) obj2, new vg(this.b, (qd2) obj, (byte) 4));
                break;
            case 1:
                ho3 ho3Var = (ho3) obj4;
                String str = (String) obj3;
                gn3 gn3Var = (gn3) obj2;
                ny4 ny4Var = (ny4) obj;
                ho3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                    arrayList3.add(str);
                    arrayList4.add(gn3Var.a());
                }
                ArrayList n = gac.n(null);
                int size = n.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = n.get(i);
                    i++;
                    z9c z9cVar = (z9c) obj5;
                    if (z9cVar != null && hashSet.add(z9cVar.a)) {
                        arrayList3.add(z9cVar.a);
                        arrayList4.add(z9cVar.b);
                    }
                }
                ArrayList m = gac.m();
                int size2 = m.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = m.get(i2);
                    i2++;
                    z9c z9cVar2 = (z9c) obj6;
                    if (z9cVar2 != null && hashSet.add(z9cVar2.a)) {
                        arrayList3.add(z9cVar2.a);
                        arrayList4.add(z9cVar2.b);
                    }
                }
                gn3 gn3Var2 = ho3Var.K;
                boolean z = (gn3Var2 == null || gn3Var2.e == null || ho3Var.J == null) ? false : true;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    arrayList.add(new k7(ho3Var.h, (CharSequence) arrayList4.get(i3), null, this.b, z && str2.equals(ho3Var.K.e)));
                    arrayList2.add(new bo3(ho3Var, str2, (byte) 1));
                }
                ny4Var.h(arrayList, arrayList2);
                break;
            default:
                qh2 qh2Var = (qh2) obj2;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = (TLRPC.TL_inputGroupCallSlug) obj;
                ((yx0) obj4).dismiss();
                Activity X = gl.X((Activity) obj3);
                if (X != null) {
                    fg7.e1().edit().putBoolean("callmiconstart", qh2Var.a.q).apply();
                    gqc.g(X, this.b, tL_inputGroupCallSlug, false, null, null);
                    break;
                }
                break;
        }
    }
}
