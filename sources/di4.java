// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class di4 extends FrameLayout implements xue {
    public final ave a;
    public final vf0 b;
    public final TextView c;
    public mm2 d;
    public ei4 e;

    public di4(Context context, ave aveVar) {
        super(context);
        this.a = aveVar;
        vf0 vf0Var = new vf0(context);
        this.b = vf0Var;
        addView(vf0Var, f2i.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, f2i.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(ei4 ei4Var) {
        this.e = ei4Var;
        vf0 vf0Var = this.b;
        vf0Var.getImageReceiver().f();
        byte b = ei4Var.d;
        String str = ei4Var.c;
        TextView textView = this.c;
        ave aveVar = this.a;
        if (b == 7) {
            mm2 K = eve.K(pm.M(32.0f), R.drawable.chats_archive);
            this.d = K;
            int M = pm.M(16.0f);
            int M2 = pm.M(16.0f);
            K.e = M;
            K.f = M2;
            eve.A1(this.d, eve.u0(eve.xi, aveVar), false);
            eve.A1(this.d, eve.u0(eve.Bi, aveVar), true);
            vf0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        mm2 K2 = eve.K(pm.M(32.0f), ei4Var.a);
        this.d = K2;
        int i = eve.xi;
        eve.A1(K2, eve.u0(i, aveVar), false);
        mm2 mm2Var = this.d;
        int i2 = eve.Bi;
        eve.A1(mm2Var, eve.u0(i2, aveVar), true);
        if (ei4Var.d == 4) {
            TLObject tLObject = ei4Var.f;
            if (tLObject instanceof w8d) {
                w8d w8dVar = (w8d) tLObject;
                if (yhf.h(yhf.w0).f().id == w8dVar.id) {
                    mm2 K3 = eve.K(pm.M(32.0f), R.drawable.chats_saved);
                    int M3 = pm.M(16.0f);
                    int M4 = pm.M(16.0f);
                    K3.e = M3;
                    K3.f = M4;
                    eve.A1(K3, eve.u0(i, aveVar), false);
                    eve.A1(K3, eve.u0(i2, aveVar), true);
                    vf0Var.setImageDrawable(K3);
                } else {
                    vf0Var.getImageReceiver().o0(pm.M(16.0f));
                    vf0Var.getImageReceiver().S(w8dVar, this.d, null);
                }
            } else if (tLObject instanceof jlb) {
                jlb jlbVar = (jlb) tLObject;
                vf0Var.getImageReceiver().o0(pm.M(lc2.Y(jlbVar) ? 10.0f : 16.0f));
                vf0Var.getImageReceiver().S(jlbVar, this.d, null);
            }
        } else {
            vf0Var.setImageDrawable(this.d);
        }
        textView.setText(str);
    }

    @Override // xue
    public final void updateColors() {
        ei4 ei4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        ave aveVar = this.a;
        if (z) {
            eve.B1(eve.u0(eve.Li, aveVar), getBackground());
            invalidate();
        } else {
            setBackground(eve.Z(pm.M(28.0f), eve.u0(eve.Li, aveVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(eve.u0(eve.A6, aveVar));
        }
        mm2 mm2Var = this.d;
        if (mm2Var == null || (ei4Var = this.e) == null) {
            return;
        }
        if (ei4Var.d == 7) {
            eve.A1(mm2Var, eve.u0(eve.xi, aveVar), false);
            eve.A1(this.d, eve.u0(eve.Bi, aveVar), true);
        } else {
            eve.A1(mm2Var, eve.u0(eve.xi, aveVar), false);
            eve.A1(this.d, eve.u0(eve.Bi, aveVar), true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
