// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class q7 extends FrameLayout implements kc4, tie {
    public int H;
    public int I;
    public vo2 J;
    public int K;
    public int L;
    public ColorFilter M;
    public int N;
    public final fo0 a;
    public vo2 b;
    public final cg0 c;
    public final ImageView d;
    public final TextView e;
    public km4 f;
    public final b1 h;
    public final wie n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public vo2 y;

    public q7(Context context, wie wieVar) {
        super(context);
        this.a = new fo0(0, this, h63.h, 380L, false);
        this.h = new b1(this, (byte) 4);
        this.n = wieVar;
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        addView(cg0Var, nqh.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(R.drawable.ic_close_white);
        addView(imageView, nqh.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, nqh.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = nm.M(28.0f);
        updateColors();
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 0) {
            updateColors();
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        int i = this.x;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, aje.k0(this.w));
        super.dispatchDraw(canvas);
    }

    public km4 getFilter() {
        return this.f;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(135.0f), TLObject.FLAG_31), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setData(km4 km4Var) {
        this.f = km4Var;
        this.s = false;
        String str = km4Var.c;
        if (str == null) {
            str = ki6.M0(km4Var.b, null);
        }
        this.e.setText(str);
        vo2 K = aje.K(nm.M(32.0f), km4Var.a);
        this.b = K;
        int i = aje.xi;
        wie wieVar = this.n;
        aje.A1(K, aje.u0(i, wieVar), false);
        vo2 vo2Var = this.b;
        int i2 = aje.Bi;
        aje.A1(vo2Var, aje.u0(i2, wieVar), true);
        byte b = km4Var.d;
        cg0 cg0Var = this.c;
        if (b != 4) {
            if (b != 7) {
                cg0Var.setImageDrawable(this.b);
                return;
            }
            vo2 K2 = aje.K(nm.M(32.0f), R.drawable.chats_archive);
            int M = nm.M(16.0f);
            int M2 = nm.M(16.0f);
            K2.e = M;
            K2.f = M2;
            aje.A1(K2, aje.u0(i, wieVar), false);
            aje.A1(K2, aje.u0(i2, wieVar), true);
            cg0Var.setImageDrawable(K2);
            this.y = K2;
            this.H = aje.u0(i, wieVar);
            this.I = aje.u0(i2, wieVar);
            return;
        }
        TLObject tLObject = km4Var.f;
        if (!(tLObject instanceof qzc)) {
            if (tLObject instanceof tub) {
                tub tubVar = (tub) tLObject;
                this.s = pe2.Y(tubVar);
                ImageReceiver imageReceiver = cg0Var.getImageReceiver();
                int M3 = nm.M(this.s ? 10.0f : 16.0f);
                this.x = M3;
                imageReceiver.o0(M3);
                cg0Var.getImageReceiver().S(tubVar, this.b, null);
                return;
            }
            return;
        }
        qzc qzcVar = (qzc) tLObject;
        if (b6f.h(b6f.w0).f().id != qzcVar.id) {
            cg0Var.getImageReceiver().o0(nm.M(16.0f));
            cg0Var.getImageReceiver().S(qzcVar, this.b, null);
            return;
        }
        vo2 K3 = aje.K(nm.M(32.0f), R.drawable.chats_saved);
        int M4 = nm.M(16.0f);
        int M5 = nm.M(16.0f);
        K3.e = M4;
        K3.f = M5;
        aje.A1(K3, aje.u0(i, wieVar), false);
        aje.A1(K3, aje.u0(i2, wieVar), true);
        cg0Var.setImageDrawable(K3);
    }

    public void setExpanded(boolean z) {
        TextView textView = this.e;
        if (z) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
            setSelectedForDelete(false);
        }
    }

    public void setSelectedForDelete(boolean z) {
        fo0 fo0Var = this.a;
        if (fo0Var.f != z) {
            b1 b1Var = this.h;
            nm.r(b1Var);
            fo0Var.a(z, true);
            if (z) {
                nm.i3(b1Var, 2000L);
            }
        }
    }

    @Override // tie
    public final void updateColors() {
        float f = this.a.e;
        boolean z = this.r;
        wie wieVar = this.n;
        int q1 = z ? aje.q1(0.075f, aje.u0(aje.A6, wieVar)) : aje.u0(aje.Li, wieVar);
        int i = aje.xi;
        int u0 = aje.u0(i, wieVar);
        int u02 = aje.u0(aje.A6, wieVar);
        int i2 = aje.Bi;
        int u03 = aje.u0(i2, wieVar);
        this.w = ro2.f(f, q1, u0);
        this.e.setTextColor(ro2.f(f, u02, u03));
        ImageView imageView = this.d;
        if (imageView.getColorFilter() != this.M || this.N != u03) {
            imageView.setColorFilter(u03);
            this.M = imageView.getColorFilter();
            this.N = u03;
        }
        imageView.setAlpha(f);
        float f2 = 0.82f * f;
        imageView.setScaleX(f2);
        imageView.setScaleY(f2);
        int u04 = aje.u0(i, wieVar);
        int u05 = aje.u0(i2, wieVar);
        vo2 vo2Var = this.b;
        if (vo2Var != null && (vo2Var != this.J || u04 != this.K || u05 != this.L)) {
            aje.A1(vo2Var, u04, false);
            aje.A1(this.b, u05, true);
            this.J = this.b;
            this.K = u04;
            this.L = u05;
        }
        float f3 = 1.0f - f;
        cg0 cg0Var = this.c;
        cg0Var.setAlpha(f3);
        km4 km4Var = this.f;
        if (km4Var != null && km4Var.d == 7) {
            vo2 vo2Var2 = this.y;
            if (vo2Var2 == null) {
                setData(km4Var);
            } else if (u04 != this.H || u05 != this.I) {
                aje.A1(vo2Var2, u04, false);
                aje.A1(this.y, u05, true);
                this.H = u04;
                this.I = u05;
                cg0Var.invalidate();
            }
        }
        invalidate();
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }
}
