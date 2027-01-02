// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class kl3 extends LinearLayout implements fq7 {
    public final int a;
    public final vf0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public kl3(Context context) {
        super(context);
        this.a = yhf.w0;
        final byte b = 1;
        setOrientation(1);
        fwe.h(eve.U6, null, this);
        jl3 jl3Var = new jl3(context);
        jl3Var.a = new Path();
        Paint paint = new Paint(1);
        jl3Var.b = paint;
        final byte b2 = 0;
        paint.setColor(eve.v0(null, eve.X5, false));
        paint.setShadowLayer(pm.M(1.33f), 0.0f, pm.M(0.33f), 503316480);
        jl3Var.setWillNotDraw(false);
        jl3Var.setOrientation(1);
        jl3Var.setPadding(pm.M(32.0f), pm.M(16.0f), pm.M(32.0f), pm.M(32.0f));
        vf0 vf0Var = new vf0(context);
        this.b = vf0Var;
        final jk3 jk3Var = (jk3) this;
        vf0Var.setOnClickListener(new View.OnClickListener() { // from class: il3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                jk3 jk3Var2 = jk3Var;
                switch (b3) {
                    case 0:
                        jk3Var2.b.getImageReceiver().u0(false);
                        break;
                    default:
                        jk3Var2.f.L();
                        break;
                }
            }
        });
        a();
        jl3Var.addView(vf0Var, f2i.r(jq7.N1, jq7.N1, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        fwe.X(textView, eve.A6, null);
        textView.setTypeface(pm.o());
        jl3Var.addView(textView, f2i.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        fwe.X(textView2, eve.s6, null);
        jl3Var.addView(textView2, f2i.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(wue.f(eve.xi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        fwe.X(textView3, eve.Bi, null);
        textView3.setTypeface(pm.o());
        textView3.setPadding(pm.M(14.0f), pm.M(14.0f), pm.M(14.0f), pm.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: il3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                jk3 jk3Var2 = jk3Var;
                switch (b3) {
                    case 0:
                        jk3Var2.b.getImageReceiver().u0(false);
                        break;
                    default:
                        jk3Var2.f.L();
                        break;
                }
            }
        });
        jl3Var.addView(textView3, f2i.t(-1, -2, 49, 0, 18, 0, 0));
        addView(jl3Var, f2i.o(-1, -2));
        set(null);
    }

    public final void a() {
        int i = this.a;
        jpd r0 = ut6.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = ut6.e0(i).p0("tg_placeholders_android");
        }
        jpd jpdVar = r0;
        dsb dsbVar = (jpdVar == null || 1 >= jpdVar.documents.size()) ? null : jpdVar.documents.get(1);
        vf0 vf0Var = this.b;
        if (dsbVar == null) {
            ut6.e0(i).f1("tg_placeholders_android", false, jpdVar == null);
            vf0Var.getImageReceiver().f();
            return;
        }
        aeb f = iuh.f(dsbVar.thumbs, eve.U6, 0.2f, false);
        if (f != null) {
            f.d = 512;
            f.e = 512;
        }
        this.b.n(vo5.b(dsbVar), "130_130", "tgs", f, jpdVar);
        vf0Var.getImageReceiver().L(2);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.f(this.a).b(this, jq7.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.a).n(this, jq7.A0);
    }

    public void set(erc ercVar) {
        boolean z = ercVar instanceof frc;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(md6.M0(2131747680, null));
            textView2.setText(md6.M0(2131747679, null));
            textView3.setVisibility(0);
            textView3.setText(md6.M0(2131751675, null));
            return;
        }
        if (!(ercVar instanceof grc)) {
            textView.setText(md6.M0(2131747676, null));
            textView2.setText(md6.M0(2131747675, null));
            textView3.setVisibility(8);
        } else {
            textView.setText(md6.M0(2131747678, null));
            textView2.setText(md6.M0(2131747677, null));
            textView3.setVisibility(0);
            textView3.setText(md6.M0(2131751669, null));
        }
    }
}
