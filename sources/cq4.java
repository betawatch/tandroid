// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cq4 extends FrameLayout implements ypd {
    public final bqd a;
    public final vg0 b;
    public final TextView c;
    public jr2 d;
    public dq4 e;

    public cq4(Context context, bqd bqdVar) {
        super(context);
        this.a = bqdVar;
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        addView(vg0Var, hyg.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, hyg.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(dq4 dq4Var) {
        this.e = dq4Var;
        vg0 vg0Var = this.b;
        vg0Var.getImageReceiver().f();
        byte b = dq4Var.d;
        String str = dq4Var.c;
        TextView textView = this.c;
        bqd bqdVar = this.a;
        if (b == 7) {
            jr2 K = fqd.K(an.M(32.0f), R.drawable.chats_archive);
            this.d = K;
            int M = an.M(16.0f);
            int M2 = an.M(16.0f);
            K.e = M;
            K.f = M2;
            fqd.A1(this.d, fqd.u0(fqd.xi, bqdVar), false);
            fqd.A1(this.d, fqd.u0(fqd.Bi, bqdVar), true);
            vg0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        jr2 K2 = fqd.K(an.M(32.0f), dq4Var.a);
        this.d = K2;
        int i = fqd.xi;
        fqd.A1(K2, fqd.u0(i, bqdVar), false);
        jr2 jr2Var = this.d;
        int i2 = fqd.Bi;
        fqd.A1(jr2Var, fqd.u0(i2, bqdVar), true);
        if (dq4Var.d == 4) {
            TLObject tLObject = dq4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (aee.h(aee.w0).f().id == user.id) {
                    jr2 K3 = fqd.K(an.M(32.0f), R.drawable.chats_saved);
                    int M3 = an.M(16.0f);
                    int M4 = an.M(16.0f);
                    K3.e = M3;
                    K3.f = M4;
                    fqd.A1(K3, fqd.u0(i, bqdVar), false);
                    fqd.A1(K3, fqd.u0(i2, bqdVar), true);
                    vg0Var.setImageDrawable(K3);
                } else {
                    vg0Var.getImageReceiver().p0(an.M(16.0f));
                    vg0Var.getImageReceiver().T(user, this.d, null);
                }
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                vg0Var.getImageReceiver().p0(an.M(xg2.Y(chat) ? 10.0f : 16.0f));
                vg0Var.getImageReceiver().T(chat, this.d, null);
            }
        } else {
            vg0Var.setImageDrawable(this.d);
        }
        textView.setText(str);
    }

    @Override // ypd
    public final void updateColors() {
        dq4 dq4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        bqd bqdVar = this.a;
        if (z) {
            fqd.B1(fqd.u0(fqd.Li, bqdVar), getBackground());
            invalidate();
        } else {
            setBackground(fqd.Z(an.M(28.0f), fqd.u0(fqd.Li, bqdVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(fqd.u0(fqd.A6, bqdVar));
        }
        jr2 jr2Var = this.d;
        if (jr2Var == null || (dq4Var = this.e) == null) {
            return;
        }
        if (dq4Var.d == 7) {
            fqd.A1(jr2Var, fqd.u0(fqd.xi, bqdVar), false);
            fqd.A1(this.d, fqd.u0(fqd.Bi, bqdVar), true);
        } else {
            fqd.A1(jr2Var, fqd.u0(fqd.xi, bqdVar), false);
            fqd.A1(this.d, fqd.u0(fqd.Bi, bqdVar), true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
