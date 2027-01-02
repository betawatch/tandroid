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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s7 extends FrameLayout implements s84, xue {
    public int H;
    public int I;
    public mm2 J;
    public int K;
    public int L;
    public ColorFilter M;
    public int N;
    public final wn0 a;
    public mm2 b;
    public final vf0 c;
    public final ImageView d;
    public final TextView e;
    public ei4 f;
    public final b1 h;
    public final ave n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public mm2 y;

    public s7(Context context, ave aveVar) {
        super(context);
        this.a = new wn0(0, this, q33.h, 380L, false);
        this.h = new b1(this, (byte) 4);
        this.n = aveVar;
        vf0 vf0Var = new vf0(context);
        this.c = vf0Var;
        addView(vf0Var, f2i.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(R.drawable.ic_close_white);
        addView(imageView, f2i.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, f2i.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = pm.M(28.0f);
        updateColors();
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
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
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, eve.k0(this.w));
        super.dispatchDraw(canvas);
    }

    public ei4 getFilter() {
        return this.f;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(135.0f), TLObject.FLAG_31), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setData(ei4 ei4Var) {
        this.f = ei4Var;
        this.s = false;
        String str = ei4Var.c;
        if (str == null) {
            str = md6.M0(ei4Var.b, null);
        }
        this.e.setText(str);
        mm2 K = eve.K(pm.M(32.0f), ei4Var.a);
        this.b = K;
        int i = eve.xi;
        ave aveVar = this.n;
        eve.A1(K, eve.u0(i, aveVar), false);
        mm2 mm2Var = this.b;
        int i2 = eve.Bi;
        eve.A1(mm2Var, eve.u0(i2, aveVar), true);
        byte b = ei4Var.d;
        vf0 vf0Var = this.c;
        if (b != 4) {
            if (b != 7) {
                vf0Var.setImageDrawable(this.b);
                return;
            }
            mm2 K2 = eve.K(pm.M(32.0f), R.drawable.chats_archive);
            int M = pm.M(16.0f);
            int M2 = pm.M(16.0f);
            K2.e = M;
            K2.f = M2;
            eve.A1(K2, eve.u0(i, aveVar), false);
            eve.A1(K2, eve.u0(i2, aveVar), true);
            vf0Var.setImageDrawable(K2);
            this.y = K2;
            this.H = eve.u0(i, aveVar);
            this.I = eve.u0(i2, aveVar);
            return;
        }
        TLObject tLObject = ei4Var.f;
        if (!(tLObject instanceof w8d)) {
            if (tLObject instanceof jlb) {
                jlb jlbVar = (jlb) tLObject;
                this.s = lc2.Y(jlbVar);
                ImageReceiver imageReceiver = vf0Var.getImageReceiver();
                int M3 = pm.M(this.s ? 10.0f : 16.0f);
                this.x = M3;
                imageReceiver.o0(M3);
                vf0Var.getImageReceiver().S(jlbVar, this.b, null);
                return;
            }
            return;
        }
        w8d w8dVar = (w8d) tLObject;
        if (yhf.h(yhf.w0).f().id != w8dVar.id) {
            vf0Var.getImageReceiver().o0(pm.M(16.0f));
            vf0Var.getImageReceiver().S(w8dVar, this.b, null);
            return;
        }
        mm2 K3 = eve.K(pm.M(32.0f), R.drawable.chats_saved);
        int M4 = pm.M(16.0f);
        int M5 = pm.M(16.0f);
        K3.e = M4;
        K3.f = M5;
        eve.A1(K3, eve.u0(i, aveVar), false);
        eve.A1(K3, eve.u0(i2, aveVar), true);
        vf0Var.setImageDrawable(K3);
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
        wn0 wn0Var = this.a;
        if (wn0Var.f != z) {
            b1 b1Var = this.h;
            pm.r(b1Var);
            wn0Var.a(z, true);
            if (z) {
                pm.i3(b1Var, 2000L);
            }
        }
    }

    @Override // xue
    public final void updateColors() {
        float f = this.a.e;
        boolean z = this.r;
        ave aveVar = this.n;
        int q1 = z ? eve.q1(0.075f, eve.u0(eve.A6, aveVar)) : eve.u0(eve.Li, aveVar);
        int i = eve.xi;
        int u0 = eve.u0(i, aveVar);
        int u02 = eve.u0(eve.A6, aveVar);
        int i2 = eve.Bi;
        int u03 = eve.u0(i2, aveVar);
        this.w = im2.f(f, q1, u0);
        this.e.setTextColor(im2.f(f, u02, u03));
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
        int u04 = eve.u0(i, aveVar);
        int u05 = eve.u0(i2, aveVar);
        mm2 mm2Var = this.b;
        if (mm2Var != null && (mm2Var != this.J || u04 != this.K || u05 != this.L)) {
            eve.A1(mm2Var, u04, false);
            eve.A1(this.b, u05, true);
            this.J = this.b;
            this.K = u04;
            this.L = u05;
        }
        float f3 = 1.0f - f;
        vf0 vf0Var = this.c;
        vf0Var.setAlpha(f3);
        ei4 ei4Var = this.f;
        if (ei4Var != null && ei4Var.d == 7) {
            mm2 mm2Var2 = this.y;
            if (mm2Var2 == null) {
                setData(ei4Var);
            } else if (u04 != this.H || u05 != this.I) {
                eve.A1(mm2Var2, u04, false);
                eve.A1(this.y, u05, true);
                this.H = u04;
                this.I = u05;
                vf0Var.invalidate();
            }
        }
        invalidate();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
