// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class f99 extends zc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r99 b;

    public /* synthetic */ f99(r99 r99Var, byte b) {
        this.a = b;
        this.b = r99Var;
    }

    @Override // zc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        byte b = this.a;
        r99 r99Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, md9Var);
                if (!r99Var.n()) {
                    int S = RecyclerView.S(view);
                    if (S == 0) {
                        rect.left = ol.M(6.0f);
                    }
                    rect.right = ol.M(4.0f);
                    if (S == r99Var.b0.b() - 1) {
                        if ((!r99Var.V.isEmpty() && !zg7.s1(r99Var.K).L3()) || r99Var.n()) {
                            rect.right = ol.M(2.0f);
                            break;
                        } else {
                            rect.right = ol.M(6.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = 0;
                    rect.right = 0;
                    break;
                }
                break;
            default:
                int S2 = RecyclerView.S(view);
                if (S2 == 0) {
                    rect.left = ol.M(8.0f);
                }
                if (S2 == r99Var.b0.b() - 1) {
                    rect.right = ol.M(8.0f);
                    break;
                }
                break;
        }
    }
}
