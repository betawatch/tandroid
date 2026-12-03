// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ik4 extends FrameLayout implements otb {
    public final rtb a;
    public final af0 b;
    public final TextView c;
    public po2 d;
    public jk4 e;

    public ik4(Context context, rtb rtbVar) {
        super(context);
        this.a = rtbVar;
        af0 af0Var = new af0(context);
        this.b = af0Var;
        addView(af0Var, sye.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, sye.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(jk4 jk4Var) {
        this.e = jk4Var;
        af0 af0Var = this.b;
        af0Var.getImageReceiver().f();
        byte b = jk4Var.d;
        String str = jk4Var.c;
        TextView textView = this.c;
        rtb rtbVar = this.a;
        if (b == 7) {
            po2 M = wtb.M(ol.M(32.0f), R.drawable.chats_archive);
            this.d = M;
            int M2 = ol.M(16.0f);
            int M3 = ol.M(16.0f);
            M.e = M2;
            M.f = M3;
            wtb.z1(this.d, wtb.v0(wtb.Fi, rtbVar), false);
            wtb.z1(this.d, wtb.v0(wtb.Ji, rtbVar), true);
            af0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        po2 M4 = wtb.M(ol.M(32.0f), jk4Var.a);
        this.d = M4;
        int i = wtb.Fi;
        wtb.z1(M4, wtb.v0(i, rtbVar), false);
        po2 po2Var = this.d;
        int i2 = wtb.Ji;
        wtb.z1(po2Var, wtb.v0(i2, rtbVar), true);
        if (jk4Var.d == 4) {
            TLObject tLObject = jk4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (xgc.h(xgc.t0).f().id == user.id) {
                    po2 M5 = wtb.M(ol.M(32.0f), R.drawable.chats_saved);
                    int M6 = ol.M(16.0f);
                    int M7 = ol.M(16.0f);
                    M5.e = M6;
                    M5.f = M7;
                    wtb.z1(M5, wtb.v0(i, rtbVar), false);
                    wtb.z1(M5, wtb.v0(i2, rtbVar), true);
                    af0Var.setImageDrawable(M5);
                } else {
                    af0Var.getImageReceiver().q0(ol.M(16.0f));
                    af0Var.getImageReceiver().U(user, this.d, null);
                }
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                af0Var.getImageReceiver().q0(ol.M(ne2.Y(chat) ? 10.0f : 16.0f));
                af0Var.getImageReceiver().U(chat, this.d, null);
            }
        } else {
            af0Var.setImageDrawable(this.d);
        }
        textView.setText(str);
    }

    @Override // otb
    public final void updateColors() {
        jk4 jk4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        rtb rtbVar = this.a;
        if (z) {
            wtb.A1(wtb.v0(wtb.Ti, rtbVar), getBackground());
            invalidate();
        } else {
            setBackground(wtb.b0(ol.M(28.0f), wtb.v0(wtb.Ti, rtbVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(wtb.v0(wtb.G6, rtbVar));
        }
        po2 po2Var = this.d;
        if (po2Var == null || (jk4Var = this.e) == null) {
            return;
        }
        if (jk4Var.d == 7) {
            wtb.z1(po2Var, wtb.v0(wtb.Fi, rtbVar), false);
            wtb.z1(this.d, wtb.v0(wtb.Ji, rtbVar), true);
        } else {
            wtb.z1(po2Var, wtb.v0(wtb.Fi, rtbVar), false);
            wtb.z1(this.d, wtb.v0(wtb.Ji, rtbVar), true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
