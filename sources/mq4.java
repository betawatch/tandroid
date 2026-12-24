// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mq4 extends FrameLayout implements e8c {
    public final h8c a;
    public final yg0 b;
    public final TextView c;
    public sr2 d;
    public nq4 e;

    public mq4(Context context, h8c h8cVar) {
        super(context);
        this.a = h8cVar;
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        addView(yg0Var, mgf.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, mgf.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(nq4 nq4Var) {
        this.e = nq4Var;
        yg0 yg0Var = this.b;
        yg0Var.getImageReceiver().f();
        byte b = nq4Var.d;
        String str = nq4Var.c;
        TextView textView = this.c;
        h8c h8cVar = this.a;
        if (b == 7) {
            sr2 K = l8c.K(cn.M(32.0f), R.drawable.chats_archive);
            this.d = K;
            int M = cn.M(16.0f);
            int M2 = cn.M(16.0f);
            K.e = M;
            K.f = M2;
            l8c.A1(this.d, l8c.u0(l8c.xi, h8cVar), false);
            l8c.A1(this.d, l8c.u0(l8c.Bi, h8cVar), true);
            yg0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        sr2 K2 = l8c.K(cn.M(32.0f), nq4Var.a);
        this.d = K2;
        int i = l8c.xi;
        l8c.A1(K2, l8c.u0(i, h8cVar), false);
        sr2 sr2Var = this.d;
        int i2 = l8c.Bi;
        l8c.A1(sr2Var, l8c.u0(i2, h8cVar), true);
        if (nq4Var.d == 4) {
            TLObject tLObject = nq4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (hwc.h(hwc.w0).f().id == user.id) {
                    sr2 K3 = l8c.K(cn.M(32.0f), R.drawable.chats_saved);
                    int M3 = cn.M(16.0f);
                    int M4 = cn.M(16.0f);
                    K3.e = M3;
                    K3.f = M4;
                    l8c.A1(K3, l8c.u0(i, h8cVar), false);
                    l8c.A1(K3, l8c.u0(i2, h8cVar), true);
                    yg0Var.setImageDrawable(K3);
                } else {
                    yg0Var.getImageReceiver().p0(cn.M(16.0f));
                    yg0Var.getImageReceiver().T(user, this.d, null);
                }
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                yg0Var.getImageReceiver().p0(cn.M(hh2.Y(chat) ? 10.0f : 16.0f));
                yg0Var.getImageReceiver().T(chat, this.d, null);
            }
        } else {
            yg0Var.setImageDrawable(this.d);
        }
        textView.setText(str);
    }

    @Override // e8c
    public final void updateColors() {
        nq4 nq4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        h8c h8cVar = this.a;
        if (z) {
            l8c.B1(l8c.u0(l8c.Li, h8cVar), getBackground());
            invalidate();
        } else {
            setBackground(l8c.Z(cn.M(28.0f), l8c.u0(l8c.Li, h8cVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(l8c.u0(l8c.A6, h8cVar));
        }
        sr2 sr2Var = this.d;
        if (sr2Var == null || (nq4Var = this.e) == null) {
            return;
        }
        if (nq4Var.d == 7) {
            l8c.A1(sr2Var, l8c.u0(l8c.xi, h8cVar), false);
            l8c.A1(this.d, l8c.u0(l8c.Bi, h8cVar), true);
        } else {
            l8c.A1(sr2Var, l8c.u0(l8c.xi, h8cVar), false);
            l8c.A1(this.d, l8c.u0(l8c.Bi, h8cVar), true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
