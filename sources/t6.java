// default package

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class t6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r7 b;

    public /* synthetic */ t6(r7 r7Var, byte b) {
        this.a = b;
        this.b = r7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        n7 n7Var;
        m8 m8Var;
        byte b = this.a;
        r7 r7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = r7Var.k0;
                if (r7Var.e.length() != 0) {
                    r7Var.e.setText("");
                } else if (r7Var.s()) {
                    r7Var.e.m();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (r7Var.L != null && ((lm4) arrayList.get(i)).h) {
                            r7Var.L.j((lm4) arrayList.get(i));
                        }
                    }
                    r7Var.n();
                } else {
                    TextView textView = r7Var.h;
                    if (textView != null && textView.getVisibility() == 0 && ((n7Var = r7Var.L) == null || n7Var.a())) {
                        r7Var.h.setVisibility(8);
                        n7 n7Var2 = r7Var.L;
                        if (n7Var2 != null) {
                            n7Var2.f();
                        }
                    }
                }
                r7Var.e.requestFocus();
                nm.J3(r7Var.e);
                break;
            case 1:
                if (r7Var.z()) {
                    if (!r7Var.a0) {
                        r7Var.a0 = true;
                        r7Var.r();
                    }
                }
                r6 r6Var = r7Var.c;
                if (r6Var != null) {
                    r6Var.n(((Integer) view.getTag()).intValue());
                    break;
                } else {
                    m7 m7Var = r7Var.T;
                    if (m7Var != null) {
                        m7Var.h(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
            case 2:
                if (r7Var.z()) {
                    if (!r7Var.a0) {
                        r7Var.a0 = true;
                        if (!r7Var.V && (m8Var = r7Var.d) != null) {
                            m8Var.setAnimationStyle(R.style.PopupAnimation);
                        }
                        r7Var.r();
                    }
                }
                r6 r6Var2 = r7Var.c;
                if (r6Var2 != null) {
                    r6Var2.n(((Integer) view.getTag()).intValue());
                    break;
                } else {
                    m7 m7Var2 = r7Var.T;
                    if (m7Var2 != null) {
                        m7Var2.h(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
            default:
                r6 r6Var3 = r7Var.c;
                if (r6Var3 != null) {
                    r6Var3.n(((Integer) view.getTag()).intValue());
                    break;
                } else {
                    m7 m7Var3 = r7Var.T;
                    if (m7Var3 != null) {
                        m7Var3.h(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
        }
    }
}
