// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i2a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q2a b;

    public /* synthetic */ i2a(q2a q2aVar, byte b) {
        this.a = b;
        this.b = q2aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        q2a q2aVar = this.b;
        switch (b) {
            case 0:
                jn0 jn0Var = q2aVar.y;
                if (jn0Var != null && jn0Var.e) {
                    boolean z = !jn0Var.f;
                    jn0Var.f = z;
                    ((CheckBoxBase) q2aVar.e.b).f(-1, z, true);
                    n2a n2aVar = q2aVar.H;
                    if (n2aVar != null) {
                        jn0 jn0Var2 = q2aVar.y;
                        boolean z2 = jn0Var2.f;
                        uy9 uy9Var = ((ey9) n2aVar).a;
                        jn0Var2.f = z2;
                        jx9 jx9Var = uy9Var.U3;
                        if (jx9Var != null) {
                            jx9Var.d();
                            uy9Var.U3.h();
                            break;
                        }
                    }
                }
                break;
            default:
                n2a n2aVar2 = q2aVar.H;
                if (n2aVar2 != null) {
                    jn0 jn0Var3 = q2aVar.y;
                    uy9 uy9Var2 = ((ey9) n2aVar2).a;
                    if (jn0Var3 != null && (jn0Var3.b instanceof TL_iv.pageBlockPreformatted) && (set = to2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) jn0Var3.b;
                        w66 z0 = uy9Var2.s3.z0(view);
                        z0.Z(fqd.Z(an.M(3.0f), fqd.u0(fqd.X5, uy9Var2.r3)));
                        z0.r0 = true;
                        z0.p0 = an.M(350.0f);
                        z0.h(new qx9(uy9Var2, jn0Var3, (byte) 22), oo6.M0(2131753952, null), TextUtils.isEmpty(pageblockpreformatted.language));
                        if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                            z0.h(null, eh7.b(pageblockpreformatted.language), true);
                        }
                        z0.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            z0.h(new dg9(uy9Var2, jn0Var3, str, (byte) 9), eh7.b(str), TextUtils.equals(str, pageblockpreformatted.language));
                        }
                        z0.c0();
                        break;
                    }
                }
                break;
        }
    }
}
