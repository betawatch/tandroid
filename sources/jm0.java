// default package

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jm0 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ km0 b;

    public /* synthetic */ jm0(km0 km0Var) {
        this.b = km0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        km0 km0Var = this.b;
        switch (b) {
            case 0:
                int i = km0Var.w + 1;
                km0Var.w = i;
                if (i >= 10) {
                    km0Var.setVisibility(8);
                    yda.f1 = null;
                    yda.z();
                    break;
                }
                break;
            default:
                a.t();
                boolean z = i21.a;
                if (a.a.b(km0Var.getContext())) {
                    pjd pjdVar = km0Var.n;
                    if (!(pjdVar.document instanceof rsb)) {
                        if (pjdVar.url != null) {
                            i4h.u(km0Var.getContext(), km0Var.n.url);
                            break;
                        }
                    } else if (!a.a.u((Activity) km0Var.getContext(), km0Var.n.document)) {
                        sc4.I(km0Var.s).a0(km0Var.n.document, "update", 3, 1);
                        km0Var.a(true);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ jm0(km0 km0Var, LaunchActivity launchActivity) {
        this.b = km0Var;
    }
}
