// default package

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r7 b;

    public /* synthetic */ s6(r7 r7Var, byte b) {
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
                ArrayList arrayList = r7Var.h0;
                if (r7Var.e.length() != 0) {
                    r7Var.e.setText("");
                } else if (r7Var.s()) {
                    r7Var.e.m();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (r7Var.I != null && ((mi4) arrayList.get(i)).h) {
                            r7Var.I.j((mi4) arrayList.get(i));
                        }
                    }
                    r7Var.n();
                } else {
                    TextView textView = r7Var.h;
                    if (textView != null && textView.getVisibility() == 0 && ((n7Var = r7Var.I) == null || n7Var.a())) {
                        r7Var.h.setVisibility(8);
                        n7 n7Var2 = r7Var.I;
                        if (n7Var2 != null) {
                            n7Var2.f();
                        }
                    }
                }
                r7Var.e.requestFocus();
                gl.F3(r7Var.e);
                break;
            case 1:
                if (r7Var.y()) {
                    if (!r7Var.U) {
                        r7Var.U = true;
                        r7Var.r();
                    }
                }
                r6 r6Var = r7Var.c;
                if (r6Var != null) {
                    r6Var.o(((Integer) view.getTag()).intValue());
                    break;
                } else {
                    m7 m7Var = r7Var.Q;
                    if (m7Var != null) {
                        m7Var.g(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
            case 2:
                if (r7Var.y()) {
                    if (!r7Var.U) {
                        r7Var.U = true;
                        if (!r7Var.S && (m8Var = r7Var.d) != null) {
                            m8Var.setAnimationStyle(R.style.PopupAnimation);
                        }
                        r7Var.r();
                    }
                }
                r6 r6Var2 = r7Var.c;
                if (r6Var2 != null) {
                    r6Var2.o(((Integer) view.getTag()).intValue());
                    break;
                } else {
                    m7 m7Var2 = r7Var.Q;
                    if (m7Var2 != null) {
                        m7Var2.g(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
            default:
                r6 r6Var3 = r7Var.c;
                if (r6Var3 != null) {
                    r6Var3.o(((Integer) view.getTag()).intValue());
                    break;
                } else {
                    m7 m7Var3 = r7Var.Q;
                    if (m7Var3 != null) {
                        m7Var3.g(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
        }
    }
}
