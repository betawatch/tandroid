// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e99 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r99 b;

    public /* synthetic */ e99(r99 r99Var, byte b) {
        this.a = b;
        this.b = r99Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        r99 r99Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = r99Var.d;
                r99Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof p99)) {
                    ((p99) view).f(((i99) arrayList.get(S)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof p99) {
                    p99 p99Var = (p99) view;
                    o99 o99Var = p99Var.b;
                    p99Var.O = false;
                    o99Var.setAlpha(1.0f);
                    if (!r99Var.O0) {
                        p99Var.c();
                        break;
                    } else {
                        o99Var.setScaleX(p99Var.J * (p99Var.x ? 0.76f : 1.0f));
                        o99Var.setScaleY(p99Var.J * (p99Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
