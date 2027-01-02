// default package

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pk8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s67 b;
    public final /* synthetic */ ku1 c;
    public final /* synthetic */ a89 d;
    public final /* synthetic */ LinearLayout e;
    public final /* synthetic */ uv5 f;
    public final /* synthetic */ uv5 h;
    public final /* synthetic */ Dialog n;

    public /* synthetic */ pk8(Dialog dialog, s67 s67Var, ku1 ku1Var, a89 a89Var, LinearLayout linearLayout, uv5 uv5Var, uv5 uv5Var2, byte b) {
        this.a = b;
        this.n = dialog;
        this.b = s67Var;
        this.c = ku1Var;
        this.d = a89Var;
        this.e = linearLayout;
        this.f = uv5Var;
        this.h = uv5Var2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        uv5 uv5Var = this.h;
        uv5 uv5Var2 = this.f;
        LinearLayout linearLayout = this.e;
        s67 s67Var = this.b;
        ku1 ku1Var = this.c;
        Dialog dialog = this.n;
        a89 a89Var = this.d;
        switch (b) {
            case 0:
                tk8 tk8Var = (tk8) dialog;
                ArrayList arrayList = s67Var.b;
                ArrayList arrayList2 = s67Var.c;
                if (!arrayList2.isEmpty()) {
                    if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
                        TLObject tLObject = (TLObject) arrayList2.get(0);
                        if (tLObject != null) {
                            Bundle bundle = new Bundle();
                            if (tLObject instanceof w8d) {
                                bundle.putLong("user_id", ((w8d) tLObject).id);
                            } else if (tLObject instanceof jlb) {
                                bundle.putLong("chat_id", ((jlb) tLObject).id);
                            }
                            ku1Var.presentFragment(new ProfileActivity(bundle, null));
                            tk8Var.b(false);
                            break;
                        }
                    } else {
                        if (yda.Y0 > 0 && ku1Var.q1.getKeyboardHeight() < pm.M(20.0f)) {
                            w31 t = new d41(r21.a(tk8Var.getContext()), tk8Var.b).t(pm.X2(md6.M0(2131748094, null)), null);
                            ku1Var.G1 = t;
                            t.j = 4000;
                            t.j();
                            yda.Q(yda.Y0 - 1);
                        }
                        a89Var.requestLayout();
                        linearLayout.requestLayout();
                        a89Var.getAdapter().f();
                        uv5Var2.N(uv5Var);
                        break;
                    }
                }
                break;
            default:
                p0f p0fVar = (p0f) dialog;
                ArrayList arrayList3 = s67Var.b;
                ArrayList arrayList4 = s67Var.c;
                if (!arrayList4.isEmpty()) {
                    if (arrayList4.size() == 1 && (arrayList3.size() <= 0 || ((Integer) arrayList3.get(0)).intValue() <= 0)) {
                        TLObject tLObject2 = (TLObject) arrayList4.get(0);
                        if (tLObject2 != null) {
                            Bundle bundle2 = new Bundle();
                            if (tLObject2 instanceof w8d) {
                                bundle2.putLong("user_id", ((w8d) tLObject2).id);
                            } else if (tLObject2 instanceof jlb) {
                                bundle2.putLong("chat_id", ((jlb) tLObject2).id);
                            }
                            ku1Var.presentFragment(new ProfileActivity(bundle2, null));
                            p0fVar.b(false);
                            break;
                        }
                    } else {
                        if (yda.Y0 > 0 && ku1Var.q1.getKeyboardHeight() < pm.M(20.0f)) {
                            w31 t2 = new d41(r21.a(p0fVar.getContext()), p0fVar.a).t(pm.X2(md6.M0(2131748094, null)), null);
                            ku1Var.G1 = t2;
                            t2.j = 4000;
                            t2.j();
                            yda.Q(yda.Y0 - 1);
                        }
                        a89Var.requestLayout();
                        linearLayout.requestLayout();
                        a89Var.getAdapter().f();
                        uv5Var2.N(uv5Var);
                        break;
                    }
                }
                break;
        }
    }
}
