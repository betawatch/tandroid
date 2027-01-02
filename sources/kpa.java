// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kpa extends FrameLayout implements s84, xue {
    public final ave a;
    public final FrameLayout b;
    public final yz4 c;
    public final vf0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public dsb n;
    public final wn0 r;
    public boolean s;
    public ipa w;

    public kpa(Context context, ave aveVar) {
        super(context);
        this.r = new wn0(0, this, q33.h, 320L, false);
        this.a = aveVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        yz4 yz4Var = new yz4(aveVar, frameLayout, true);
        this.c = yz4Var;
        frameLayout.setBackground(yz4Var);
        yz4Var.x = true;
        addView(frameLayout, f2i.e(-1, -1, jq7.D1));
        vf0 vf0Var = new vf0(context);
        this.d = vf0Var;
        vf0Var.getImageReceiver().L(0);
        addView(vf0Var, f2i.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, f2i.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(pm.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(pm.M(5.0f), pm.M(1.0f), pm.M(5.0f), pm.M(1.0f));
        textView2.setBackground(eve.Z(pm.M(10.0f), 285212671));
        addView(textView2, f2i.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        a();
    }

    public final void a() {
        int f;
        yz4 yz4Var = this.c;
        yz4Var.B = null;
        Integer num = this.h;
        wn0 wn0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = eve.s(eve.v0(null, eve.X5, false), eve.q1(pm.V1(0.15f, 1.0f, wn0Var.e), this.h.intValue()));
            yz4Var.B = this.h;
            this.b.invalidate();
            textView.setTextColor(im2.f(wn0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = eve.X5;
            int v0 = eve.v0(null, i, false);
            int i2 = eve.A6;
            int f2 = im2.f(wn0Var.e, im2.f(0.05f, v0, eve.v0(null, i2, false)), eve.v0(null, eve.xi, false));
            textView.setTextColor(im2.f(wn0Var.e, im2.f(0.5f, eve.v0(null, i, false), eve.v0(null, i2, false)), -1));
            f = f2;
        } else {
            f = im2.f(0.5f, im2.p(this.w.a.center_color, jq7.d4), im2.p(this.w.a.pattern_color, jq7.d4));
            textView.setTextColor(-1);
        }
        if (textView.getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) textView.getBackground()).getPaint().setColor(f);
            textView.invalidate();
        } else if (eve.G1(textView.getBackground(), f, false)) {
            textView.invalidate();
        }
    }

    public final void b(int i, dsb dsbVar, Object obj, boolean z) {
        vf0 vf0Var = this.d;
        if (dsbVar == null) {
            vf0Var.c();
            this.n = null;
            return;
        }
        if (this.n == dsbVar) {
            return;
        }
        this.n = dsbVar;
        qnc y = sc4.y(dsbVar.thumbs, pm.M(100.0f), false, null, false);
        aeb e = iuh.e(dsbVar, eve.U6, 0.3f, null);
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append("_");
        sb.append(i);
        sb.append(z ? "_nolimit_pcache" : "");
        String sb2 = sb.toString();
        vf0Var.setLayoutParams(f2i.d(i, i, 49, 0.0f, r0 + 17, 0.0f, (80 - i) / 2));
        vf0Var.k(vo5.b(dsbVar), sb2, vo5.c(y, dsbVar), sb2, e, obj);
    }

    @Override // xue
    public final void updateColors() {
        ipa ipaVar;
        try {
            if (this.f == null || this.b == null || this.c == null) {
                return;
            }
            if (this.h == null && !this.s && ((ipaVar = this.w) == null || ipaVar.a == null)) {
                return;
            }
            a();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
