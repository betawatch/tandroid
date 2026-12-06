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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s7 extends FrameLayout implements wa4, kvb {
    public int E;
    public int F;
    public uo2 G;
    public int H;
    public int I;
    public ColorFilter J;
    public int K;
    public final in0 a;
    public uo2 b;
    public final gf0 c;
    public final ImageView d;
    public final TextView e;
    public xk4 f;
    public final c1 h;
    public final nvb n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public uo2 y;

    public s7(Context context, nvb nvbVar) {
        super(context);
        this.a = new in0(0, this, n63.h, 380L, false);
        this.h = new c1(this, (byte) 4);
        this.n = nvbVar;
        gf0 gf0Var = new gf0(context);
        this.c = gf0Var;
        addView(gf0Var, n0f.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(R.drawable.ic_close_white);
        addView(imageView, n0f.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, n0f.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = ul.M(28.0f);
        updateColors();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        int i = this.x;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, svb.l0(this.w));
        super.dispatchDraw(canvas);
    }

    public xk4 getFilter() {
        return this.f;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(ul.M(135.0f), TLObject.FLAG_31), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 0) {
            updateColors();
            invalidate();
        }
    }

    public void setData(xk4 xk4Var) {
        this.f = xk4Var;
        this.s = false;
        String str = xk4Var.c;
        if (str == null) {
            str = fg6.M0(xk4Var.b, null);
        }
        this.e.setText(str);
        uo2 M = svb.M(ul.M(32.0f), xk4Var.a);
        this.b = M;
        int i = svb.Di;
        nvb nvbVar = this.n;
        svb.B1(M, svb.w0(i, nvbVar), false);
        uo2 uo2Var = this.b;
        int i2 = svb.Hi;
        svb.B1(uo2Var, svb.w0(i2, nvbVar), true);
        byte b = xk4Var.d;
        gf0 gf0Var = this.c;
        if (b != 4) {
            if (b != 7) {
                gf0Var.setImageDrawable(this.b);
                return;
            }
            uo2 M2 = svb.M(ul.M(32.0f), R.drawable.chats_archive);
            int M3 = ul.M(16.0f);
            int M4 = ul.M(16.0f);
            M2.e = M3;
            M2.f = M4;
            svb.B1(M2, svb.w0(i, nvbVar), false);
            svb.B1(M2, svb.w0(i2, nvbVar), true);
            gf0Var.setImageDrawable(M2);
            this.y = M2;
            this.E = svb.w0(i, nvbVar);
            this.F = svb.w0(i2, nvbVar);
            return;
        }
        TLObject tLObject = xk4Var.f;
        if (!(tLObject instanceof TLRPC.User)) {
            if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                this.s = se2.Y(chat);
                ImageReceiver imageReceiver = gf0Var.getImageReceiver();
                int M5 = ul.M(this.s ? 10.0f : 16.0f);
                this.x = M5;
                imageReceiver.q0(M5);
                gf0Var.getImageReceiver().U(chat, this.b, null);
                return;
            }
            return;
        }
        TLRPC.User user = (TLRPC.User) tLObject;
        if (uic.h(uic.t0).f().id != user.id) {
            gf0Var.getImageReceiver().q0(ul.M(16.0f));
            gf0Var.getImageReceiver().U(user, this.b, null);
            return;
        }
        uo2 M6 = svb.M(ul.M(32.0f), R.drawable.chats_saved);
        int M7 = ul.M(16.0f);
        int M8 = ul.M(16.0f);
        M6.e = M7;
        M6.f = M8;
        svb.B1(M6, svb.w0(i, nvbVar), false);
        svb.B1(M6, svb.w0(i2, nvbVar), true);
        gf0Var.setImageDrawable(M6);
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
        in0 in0Var = this.a;
        if (in0Var.f != z) {
            c1 c1Var = this.h;
            ul.r(c1Var);
            in0Var.a(z, true);
            if (z) {
                ul.f3(c1Var, 2000L);
            }
        }
    }

    @Override // kvb
    public final void updateColors() {
        float f = this.a.e;
        boolean z = this.r;
        nvb nvbVar = this.n;
        int r1 = z ? svb.r1(0.075f, svb.w0(svb.G6, nvbVar)) : svb.w0(svb.Ri, nvbVar);
        int i = svb.Di;
        int w0 = svb.w0(i, nvbVar);
        int w02 = svb.w0(svb.G6, nvbVar);
        int i2 = svb.Hi;
        int w03 = svb.w0(i2, nvbVar);
        this.w = qo2.f(f, r1, w0);
        this.e.setTextColor(qo2.f(f, w02, w03));
        ImageView imageView = this.d;
        if (imageView.getColorFilter() != this.J || this.K != w03) {
            imageView.setColorFilter(w03);
            this.J = imageView.getColorFilter();
            this.K = w03;
        }
        imageView.setAlpha(f);
        float f2 = 0.82f * f;
        imageView.setScaleX(f2);
        imageView.setScaleY(f2);
        int w04 = svb.w0(i, nvbVar);
        int w05 = svb.w0(i2, nvbVar);
        uo2 uo2Var = this.b;
        if (uo2Var != null && (uo2Var != this.G || w04 != this.H || w05 != this.I)) {
            svb.B1(uo2Var, w04, false);
            svb.B1(this.b, w05, true);
            this.G = this.b;
            this.H = w04;
            this.I = w05;
        }
        float f3 = 1.0f - f;
        gf0 gf0Var = this.c;
        gf0Var.setAlpha(f3);
        xk4 xk4Var = this.f;
        if (xk4Var != null && xk4Var.d == 7) {
            uo2 uo2Var2 = this.y;
            if (uo2Var2 == null) {
                setData(xk4Var);
            } else if (w04 != this.E || w05 != this.F) {
                svb.B1(uo2Var2, w04, false);
                svb.B1(this.y, w05, true);
                this.E = w04;
                this.F = w05;
                gf0Var.invalidate();
            }
        }
        invalidate();
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
