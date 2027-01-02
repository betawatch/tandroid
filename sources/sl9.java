// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class sl9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wl9 b;

    public /* synthetic */ sl9(wl9 wl9Var, byte b) {
        this.a = b;
        this.b = wl9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Set set;
        byte b = this.a;
        wl9 wl9Var = this.b;
        switch (b) {
            case 0:
                em0 em0Var = wl9Var.y;
                if (em0Var != null && em0Var.e) {
                    boolean z = !em0Var.f;
                    em0Var.f = z;
                    ((CheckBoxBase) wl9Var.e.b).f(-1, z, true);
                    ai9 ai9Var = wl9Var.H;
                    if (ai9Var != null) {
                        em0 em0Var2 = wl9Var.y;
                        boolean z2 = em0Var2.f;
                        ni9 ni9Var = ai9Var.a;
                        em0Var2.f = z2;
                        gh9 gh9Var = ni9Var.U3;
                        if (gh9Var != null) {
                            gh9Var.d();
                            ni9Var.U3.h();
                            break;
                        }
                    }
                }
                break;
            default:
                ai9 ai9Var2 = wl9Var.H;
                if (ai9Var2 != null) {
                    em0 em0Var3 = wl9Var.y;
                    ni9 ni9Var2 = ai9Var2.a;
                    if (em0Var3 != null && (em0Var3.b instanceof dkc) && (set = xj2.a.r) != null) {
                        ArrayList arrayList = new ArrayList(set);
                        Collections.sort(arrayList);
                        dkc dkcVar = (dkc) em0Var3.b;
                        uv5 G = ni9Var2.s3.G(view);
                        G.Z(eve.Z(pm.M(3.0f), eve.u0(eve.X5, ni9Var2.r3)));
                        G.r0 = true;
                        G.p0 = pm.M(350.0f);
                        G.h(new mh9(ni9Var2, em0Var3, (byte) 22), md6.M0(2131753952, null), TextUtils.isEmpty(dkcVar.language));
                        if (!TextUtils.isEmpty(dkcVar.language)) {
                            G.h(null, k57.b(dkcVar.language), true);
                        }
                        G.k();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            String str = (String) obj;
                            G.h(new qv8(ni9Var2, em0Var3, str, (byte) 11), k57.b(str), TextUtils.equals(str, dkcVar.language));
                        }
                        G.c0();
                        break;
                    }
                }
                break;
        }
    }
}
