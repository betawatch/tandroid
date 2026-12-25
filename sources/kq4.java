// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kq4 extends FrameLayout implements w6c {
    public final z6c a;
    public final yg0 b;
    public final TextView c;
    public qr2 d;
    public lq4 e;

    public kq4(Context context, z6c z6cVar) {
        super(context);
        this.a = z6cVar;
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        addView(yg0Var, eff.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, eff.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(lq4 lq4Var) {
        this.e = lq4Var;
        yg0 yg0Var = this.b;
        yg0Var.getImageReceiver().f();
        byte b = lq4Var.d;
        String str = lq4Var.c;
        TextView textView = this.c;
        z6c z6cVar = this.a;
        if (b == 7) {
            qr2 K = d7c.K(cn.M(32.0f), R.drawable.chats_archive);
            this.d = K;
            int M = cn.M(16.0f);
            int M2 = cn.M(16.0f);
            K.e = M;
            K.f = M2;
            d7c.A1(this.d, d7c.u0(d7c.xi, z6cVar), false);
            d7c.A1(this.d, d7c.u0(d7c.Bi, z6cVar), true);
            yg0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        qr2 K2 = d7c.K(cn.M(32.0f), lq4Var.a);
        this.d = K2;
        int i = d7c.xi;
        d7c.A1(K2, d7c.u0(i, z6cVar), false);
        qr2 qr2Var = this.d;
        int i2 = d7c.Bi;
        d7c.A1(qr2Var, d7c.u0(i2, z6cVar), true);
        if (lq4Var.d == 4) {
            TLObject tLObject = lq4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (yuc.h(yuc.w0).f().id == user.id) {
                    qr2 K3 = d7c.K(cn.M(32.0f), R.drawable.chats_saved);
                    int M3 = cn.M(16.0f);
                    int M4 = cn.M(16.0f);
                    K3.e = M3;
                    K3.f = M4;
                    d7c.A1(K3, d7c.u0(i, z6cVar), false);
                    d7c.A1(K3, d7c.u0(i2, z6cVar), true);
                    yg0Var.setImageDrawable(K3);
                } else {
                    yg0Var.getImageReceiver().p0(cn.M(16.0f));
                    yg0Var.getImageReceiver().T(user, this.d, null);
                }
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                yg0Var.getImageReceiver().p0(cn.M(fh2.Y(chat) ? 10.0f : 16.0f));
                yg0Var.getImageReceiver().T(chat, this.d, null);
            }
        } else {
            yg0Var.setImageDrawable(this.d);
        }
        textView.setText(str);
    }

    @Override // w6c
    public final void updateColors() {
        lq4 lq4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        z6c z6cVar = this.a;
        if (z) {
            d7c.B1(d7c.u0(d7c.Li, z6cVar), getBackground());
            invalidate();
        } else {
            setBackground(d7c.Z(cn.M(28.0f), d7c.u0(d7c.Li, z6cVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(d7c.u0(d7c.A6, z6cVar));
        }
        qr2 qr2Var = this.d;
        if (qr2Var == null || (lq4Var = this.e) == null) {
            return;
        }
        if (lq4Var.d == 7) {
            d7c.A1(qr2Var, d7c.u0(d7c.xi, z6cVar), false);
            d7c.A1(this.d, d7c.u0(d7c.Bi, z6cVar), true);
        } else {
            d7c.A1(qr2Var, d7c.u0(d7c.xi, z6cVar), false);
            d7c.A1(this.d, d7c.u0(d7c.Bi, z6cVar), true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
