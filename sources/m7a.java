// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m7a implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p7a b;

    public /* synthetic */ m7a(p7a p7aVar, byte b) {
        this.a = b;
        this.b = p7aVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        p7a p7aVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = p7aVar.X1;
                f87 f87Var = p7aVar.m2;
                p7aVar.e2 = str;
                byte b2 = p7aVar.i2;
                if (b2 == 1) {
                    gl.r(f87Var);
                    gl.e3(f87Var, 350L);
                    break;
                } else if (b2 == 2) {
                    if (!TextUtils.isEmpty(str)) {
                        gl.r(f87Var);
                        gl.e3(f87Var, 350L);
                        break;
                    } else {
                        gl.r(f87Var);
                        arrayList.clear();
                        arrayList.addAll(zn0.f(p7aVar.h2.id));
                        p7aVar.c1(false, true);
                        p7aVar.Z0(true);
                        break;
                    }
                } else if (b2 == 3) {
                    p7aVar.c1(false, true);
                    p7aVar.Z0(true);
                    break;
                }
                break;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = p7aVar.X1;
                if (!TextUtils.isEmpty(p7aVar.e2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    p7aVar.d1(true, true);
                    p7aVar.Z0(true);
                    break;
                }
                break;
        }
    }
}
