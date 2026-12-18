// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class go5 extends an9 {
    public final Context c;
    public final /* synthetic */ ho5 d;

    public go5(ho5 ho5Var, Context context) {
        this.d = ho5Var;
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int b = co9Var.b();
        ho5 ho5Var = this.d;
        return b == ho5Var.r || b == ho5Var.n || b == ho5Var.s || b == 0;
    }

    @Override // gn9
    public final int b() {
        ho5 ho5Var = this.d;
        if (ho5Var.e) {
            return 0;
        }
        return ho5Var.x;
    }

    @Override // gn9
    public final int d(int i) {
        ho5 ho5Var = this.d;
        if (i == ho5Var.n || i == ho5Var.s || i == ho5Var.r) {
            return 0;
        }
        if (i == ho5Var.w || i == ho5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        int i2 = co9Var.f;
        View view = co9Var.a;
        ho5 ho5Var = this.d;
        if (i2 == 0) {
            z4c z4cVar = (z4c) view;
            if (i == ho5Var.n) {
                z4cVar.b(on6.M0(2131751721, null), true);
                return;
            } else if (i == ho5Var.s) {
                z4cVar.b(on6.M0(2131745056, null), false);
                return;
            } else {
                if (i == ho5Var.r) {
                    z4cVar.b(on6.M0(2131745626, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                a3c a3cVar = (a3c) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = ho5Var.f;
                a3cVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                a3cVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        r3c r3cVar = (r3c) view;
        if (i == ho5Var.w) {
            r3cVar.setText("");
            return;
        }
        if (i == ho5Var.h) {
            TLRPC.Chat M0 = ho5Var.getMessagesController().M0(Long.valueOf(ho5Var.d));
            if (!dg2.T(M0) || M0.megagroup) {
                r3cVar.setText(on6.M0(2131748593, null));
            } else {
                r3cVar.setText(on6.M0(2131752352, null));
            }
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout z4cVar = new z4c(context);
            m7c.h(j6c.X5, null, z4cVar);
            frameLayout = z4cVar;
        } else if (i != 1) {
            a3c a3cVar = new a3c(context);
            TextView textView = new TextView(context);
            a3cVar.a = textView;
            m7c.X(textView, j6c.A6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((on6.a0 ? 5 : 3) | 16);
            a3cVar.addView(textView, zdf.d(-1, -2.0f, (on6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            m7c.h(j6c.X5, null, a3cVar);
            frameLayout = a3cVar;
        } else {
            frameLayout = new r3c(context);
        }
        return new lm9(frameLayout);
    }
}
