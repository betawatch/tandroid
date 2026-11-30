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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q7 extends FrameLayout implements d94, qrb {
    public int E;
    public int F;
    public jn2 G;
    public int H;
    public int I;
    public ColorFilter J;
    public int K;
    public final fm0 a;
    public jn2 b;
    public final de0 c;
    public final ImageView d;
    public final TextView e;
    public ti4 f;
    public final c1 h;
    public final trb n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public jn2 y;

    public q7(Context context, trb trbVar) {
        super(context);
        this.a = new fm0(0, this, v43.h, 380L, false);
        this.h = new c1(this, (byte) 4);
        this.n = trbVar;
        de0 de0Var = new de0(context);
        this.c = de0Var;
        addView(de0Var, rwe.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(R.drawable.ic_close_white);
        addView(imageView, rwe.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, rwe.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = hl.M(28.0f);
        updateColors();
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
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
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, xrb.l0(this.w));
        super.dispatchDraw(canvas);
    }

    public ti4 getFilter() {
        return this.f;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(hl.M(135.0f), TLObject.FLAG_31), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setData(ti4 ti4Var) {
        this.f = ti4Var;
        this.s = false;
        String str = ti4Var.c;
        if (str == null) {
            str = xd6.M0(ti4Var.b, null);
        }
        this.e.setText(str);
        jn2 M = xrb.M(hl.M(32.0f), ti4Var.a);
        this.b = M;
        int i = xrb.Fi;
        trb trbVar = this.n;
        xrb.z1(M, xrb.v0(i, trbVar), false);
        jn2 jn2Var = this.b;
        int i2 = xrb.Ji;
        xrb.z1(jn2Var, xrb.v0(i2, trbVar), true);
        byte b = ti4Var.d;
        de0 de0Var = this.c;
        if (b != 4) {
            if (b != 7) {
                de0Var.setImageDrawable(this.b);
                return;
            }
            jn2 M2 = xrb.M(hl.M(32.0f), R.drawable.chats_archive);
            int M3 = hl.M(16.0f);
            int M4 = hl.M(16.0f);
            M2.e = M3;
            M2.f = M4;
            xrb.z1(M2, xrb.v0(i, trbVar), false);
            xrb.z1(M2, xrb.v0(i2, trbVar), true);
            de0Var.setImageDrawable(M2);
            this.y = M2;
            this.E = xrb.v0(i, trbVar);
            this.F = xrb.v0(i2, trbVar);
            return;
        }
        TLObject tLObject = ti4Var.f;
        if (!(tLObject instanceof TLRPC.User)) {
            if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                this.s = gd2.Y(chat);
                ImageReceiver imageReceiver = de0Var.getImageReceiver();
                int M5 = hl.M(this.s ? 10.0f : 16.0f);
                this.x = M5;
                imageReceiver.q0(M5);
                de0Var.getImageReceiver().U(chat, this.b, null);
                return;
            }
            return;
        }
        TLRPC.User user = (TLRPC.User) tLObject;
        if (wec.h(wec.t0).f().id != user.id) {
            de0Var.getImageReceiver().q0(hl.M(16.0f));
            de0Var.getImageReceiver().U(user, this.b, null);
            return;
        }
        jn2 M6 = xrb.M(hl.M(32.0f), R.drawable.chats_saved);
        int M7 = hl.M(16.0f);
        int M8 = hl.M(16.0f);
        M6.e = M7;
        M6.f = M8;
        xrb.z1(M6, xrb.v0(i, trbVar), false);
        xrb.z1(M6, xrb.v0(i2, trbVar), true);
        de0Var.setImageDrawable(M6);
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
        fm0 fm0Var = this.a;
        if (fm0Var.f != z) {
            c1 c1Var = this.h;
            hl.r(c1Var);
            fm0Var.a(z, true);
            if (z) {
                hl.e3(c1Var, 2000L);
            }
        }
    }

    @Override // qrb
    public final void updateColors() {
        float f = this.a.e;
        boolean z = this.r;
        trb trbVar = this.n;
        int p1 = z ? xrb.p1(0.075f, xrb.v0(xrb.G6, trbVar)) : xrb.v0(xrb.Ti, trbVar);
        int i = xrb.Fi;
        int v0 = xrb.v0(i, trbVar);
        int v02 = xrb.v0(xrb.G6, trbVar);
        int i2 = xrb.Ji;
        int v03 = xrb.v0(i2, trbVar);
        this.w = fn2.f(f, p1, v0);
        this.e.setTextColor(fn2.f(f, v02, v03));
        ImageView imageView = this.d;
        if (imageView.getColorFilter() != this.J || this.K != v03) {
            imageView.setColorFilter(v03);
            this.J = imageView.getColorFilter();
            this.K = v03;
        }
        imageView.setAlpha(f);
        float f2 = 0.82f * f;
        imageView.setScaleX(f2);
        imageView.setScaleY(f2);
        int v04 = xrb.v0(i, trbVar);
        int v05 = xrb.v0(i2, trbVar);
        jn2 jn2Var = this.b;
        if (jn2Var != null && (jn2Var != this.G || v04 != this.H || v05 != this.I)) {
            xrb.z1(jn2Var, v04, false);
            xrb.z1(this.b, v05, true);
            this.G = this.b;
            this.H = v04;
            this.I = v05;
        }
        float f3 = 1.0f - f;
        de0 de0Var = this.c;
        de0Var.setAlpha(f3);
        ti4 ti4Var = this.f;
        if (ti4Var != null && ti4Var.d == 7) {
            jn2 jn2Var2 = this.y;
            if (jn2Var2 == null) {
                setData(ti4Var);
            } else if (v04 != this.E || v05 != this.F) {
                xrb.z1(jn2Var2, v04, false);
                xrb.z1(this.y, v05, true);
                this.E = v04;
                this.F = v05;
                de0Var.invalidate();
            }
        }
        invalidate();
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // d94
    public final void X(float f, int i) {
    }
}
