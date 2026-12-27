// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class h9b extends FrameLayout implements zf4, ypd {
    public final bqd a;
    public final FrameLayout b;
    public final n85 c;
    public final vg0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public TLRPC.Document n;
    public final bp0 r;
    public boolean s;
    public f9b w;

    public h9b(Context context, bqd bqdVar) {
        super(context);
        this.r = new bp0(0, this, c93.h, 320L, false);
        this.a = bqdVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        n85 n85Var = new n85(bqdVar, frameLayout, true);
        this.c = n85Var;
        frameLayout.setBackground(n85Var);
        n85Var.x = true;
        addView(frameLayout, hyg.e(-1, -1, q28.D1));
        vg0 vg0Var = new vg0(context);
        this.d = vg0Var;
        vg0Var.getImageReceiver().L(0);
        addView(vg0Var, hyg.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(an.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, hyg.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(an.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(an.M(5.0f), an.M(1.0f), an.M(5.0f), an.M(1.0f));
        textView2.setBackground(fqd.Z(an.M(10.0f), 285212671));
        addView(textView2, hyg.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        a();
    }

    public final void a() {
        int f;
        n85 n85Var = this.c;
        n85Var.B = null;
        Integer num = this.h;
        bp0 bp0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = fqd.s(fqd.v0(null, fqd.X5, false), fqd.q1(an.V1(0.15f, 1.0f, bp0Var.e), this.h.intValue()));
            n85Var.B = this.h;
            this.b.invalidate();
            textView.setTextColor(fr2.f(bp0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = fqd.X5;
            int v0 = fqd.v0(null, i, false);
            int i2 = fqd.A6;
            int f2 = fr2.f(bp0Var.e, fr2.f(0.05f, v0, fqd.v0(null, i2, false)), fqd.v0(null, fqd.xi, false));
            textView.setTextColor(fr2.f(bp0Var.e, fr2.f(0.5f, fqd.v0(null, i, false), fqd.v0(null, i2, false)), -1));
            f = f2;
        } else {
            f = fr2.f(0.5f, fr2.p(this.w.a.center_color, q28.d4), fr2.p(this.w.a.pattern_color, q28.d4));
            textView.setTextColor(-1);
        }
        if (textView.getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) textView.getBackground()).getPaint().setColor(f);
            textView.invalidate();
        } else if (fqd.G1(textView.getBackground(), f, false)) {
            textView.invalidate();
        }
    }

    public final void b(int i, Object obj, TLRPC.Document document, boolean z) {
        vg0 vg0Var = this.d;
        if (document == null) {
            vg0Var.c();
            this.n = null;
            return;
        }
        if (this.n == document) {
            return;
        }
        this.n = document;
        TLRPC.PhotoSize y = gk4.y(document.thumbs, an.M(100.0f), false, null, false);
        czb f = aw3.f(document, fqd.U6, 0.3f, null);
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append("_");
        sb.append(i);
        sb.append(z ? "_nolimit_pcache" : "");
        String sb2 = sb.toString();
        vg0Var.setLayoutParams(hyg.d(i, i, 49, 0.0f, r0 + 17, 0.0f, (80 - i) / 2));
        vg0Var.k(mz5.b(document), sb2, mz5.c(y, document), sb2, f, obj);
    }

    @Override // ypd
    public final void updateColors() {
        f9b f9bVar;
        try {
            if (this.f == null || this.b == null || this.c == null) {
                return;
            }
            if (this.h == null && !this.s && ((f9bVar = this.w) == null || f9bVar.a == null)) {
                return;
            }
            a();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
