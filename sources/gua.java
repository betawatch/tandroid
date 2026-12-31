// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gua extends FrameLayout implements ka4, tue {
    public final wue a;
    public final FrameLayout b;
    public final u15 c;
    public final wf0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public TLRPC.Document n;
    public final zn0 r;
    public boolean s;
    public eua w;

    public gua(Context context, wue wueVar) {
        super(context);
        this.r = new zn0(0, this, t43.h, 320L, false);
        this.a = wueVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        u15 u15Var = new u15(wueVar, frameLayout, true);
        this.c = u15Var;
        frameLayout.setBackground(u15Var);
        u15Var.x = true;
        addView(frameLayout, g2i.e(-1, -1, ws7.D1));
        wf0 wf0Var = new wf0(context);
        this.d = wf0Var;
        wf0Var.getImageReceiver().L(0);
        addView(wf0Var, g2i.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, g2i.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(pm.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(pm.M(5.0f), pm.M(1.0f), pm.M(5.0f), pm.M(1.0f));
        textView2.setBackground(ave.Z(pm.M(10.0f), 285212671));
        addView(textView2, g2i.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        a();
    }

    public final void a() {
        int f;
        u15 u15Var = this.c;
        u15Var.B = null;
        Integer num = this.h;
        zn0 zn0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = ave.s(ave.v0(null, ave.X5, false), ave.q1(pm.V1(0.15f, 1.0f, zn0Var.e), this.h.intValue()));
            u15Var.B = this.h;
            this.b.invalidate();
            textView.setTextColor(en2.f(zn0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = ave.X5;
            int v0 = ave.v0(null, i, false);
            int i2 = ave.A6;
            int f2 = en2.f(zn0Var.e, en2.f(0.05f, v0, ave.v0(null, i2, false)), ave.v0(null, ave.xi, false));
            textView.setTextColor(en2.f(zn0Var.e, en2.f(0.5f, ave.v0(null, i, false), ave.v0(null, i2, false)), -1));
            f = f2;
        } else {
            f = en2.f(0.5f, en2.p(this.w.a.center_color, ws7.d4), en2.p(this.w.a.pattern_color, ws7.d4));
            textView.setTextColor(-1);
        }
        if (textView.getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) textView.getBackground()).getPaint().setColor(f);
            textView.invalidate();
        } else if (ave.G1(textView.getBackground(), f, false)) {
            textView.invalidate();
        }
    }

    public final void b(int i, Object obj, TLRPC.Document document, boolean z) {
        wf0 wf0Var = this.d;
        if (document == null) {
            wf0Var.c();
            this.n = null;
            return;
        }
        if (this.n == document) {
            return;
        }
        this.n = document;
        TLRPC.PhotoSize y = le4.y(document.thumbs, pm.M(100.0f), false, null, false);
        ijb f = lr3.f(document, ave.U6, 0.3f, null);
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append("_");
        sb.append(i);
        sb.append(z ? "_nolimit_pcache" : "");
        String sb2 = sb.toString();
        wf0Var.setLayoutParams(g2i.d(i, i, 49, 0.0f, r0 + 17, 0.0f, (80 - i) / 2));
        wf0Var.k(tq5.c(document), sb2, tq5.d(y, document), sb2, f, obj);
    }

    @Override // tue
    public final void updateColors() {
        eua euaVar;
        try {
            if (this.f == null || this.b == null || this.c == null) {
                return;
            }
            if (this.h == null && !this.s && ((euaVar = this.w) == null || euaVar.a == null)) {
                return;
            }
            a();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }
}
