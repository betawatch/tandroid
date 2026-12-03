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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class q7 extends FrameLayout implements ta4, ptb {
    public int E;
    public int F;
    public po2 G;
    public int H;
    public int I;
    public ColorFilter J;
    public int K;
    public final cn0 a;
    public po2 b;
    public final af0 c;
    public final ImageView d;
    public final TextView e;
    public kk4 f;
    public final c1 h;
    public final stb n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public po2 y;

    public q7(Context context, stb stbVar) {
        super(context);
        this.a = new cn0(0, this, j63.h, 380L, false);
        this.h = new c1(this, (byte) 4);
        this.n = stbVar;
        af0 af0Var = new af0(context);
        this.c = af0Var;
        addView(af0Var, tye.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(R.drawable.ic_close_white);
        addView(imageView, tye.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, tye.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = ol.M(28.0f);
        updateColors();
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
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
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, xtb.l0(this.w));
        super.dispatchDraw(canvas);
    }

    public kk4 getFilter() {
        return this.f;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(135.0f), TLObject.FLAG_31), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setData(kk4 kk4Var) {
        this.f = kk4Var;
        this.s = false;
        String str = kk4Var.c;
        if (str == null) {
            str = pf6.M0(kk4Var.b, null);
        }
        this.e.setText(str);
        po2 M = xtb.M(ol.M(32.0f), kk4Var.a);
        this.b = M;
        int i = xtb.Fi;
        stb stbVar = this.n;
        xtb.z1(M, xtb.v0(i, stbVar), false);
        po2 po2Var = this.b;
        int i2 = xtb.Ji;
        xtb.z1(po2Var, xtb.v0(i2, stbVar), true);
        byte b = kk4Var.d;
        af0 af0Var = this.c;
        if (b != 4) {
            if (b != 7) {
                af0Var.setImageDrawable(this.b);
                return;
            }
            po2 M2 = xtb.M(ol.M(32.0f), R.drawable.chats_archive);
            int M3 = ol.M(16.0f);
            int M4 = ol.M(16.0f);
            M2.e = M3;
            M2.f = M4;
            xtb.z1(M2, xtb.v0(i, stbVar), false);
            xtb.z1(M2, xtb.v0(i2, stbVar), true);
            af0Var.setImageDrawable(M2);
            this.y = M2;
            this.E = xtb.v0(i, stbVar);
            this.F = xtb.v0(i2, stbVar);
            return;
        }
        TLObject tLObject = kk4Var.f;
        if (!(tLObject instanceof TLRPC.User)) {
            if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                this.s = ne2.Y(chat);
                ImageReceiver imageReceiver = af0Var.getImageReceiver();
                int M5 = ol.M(this.s ? 10.0f : 16.0f);
                this.x = M5;
                imageReceiver.q0(M5);
                af0Var.getImageReceiver().U(chat, this.b, null);
                return;
            }
            return;
        }
        TLRPC.User user = (TLRPC.User) tLObject;
        if (ygc.h(ygc.t0).f().id != user.id) {
            af0Var.getImageReceiver().q0(ol.M(16.0f));
            af0Var.getImageReceiver().U(user, this.b, null);
            return;
        }
        po2 M6 = xtb.M(ol.M(32.0f), R.drawable.chats_saved);
        int M7 = ol.M(16.0f);
        int M8 = ol.M(16.0f);
        M6.e = M7;
        M6.f = M8;
        xtb.z1(M6, xtb.v0(i, stbVar), false);
        xtb.z1(M6, xtb.v0(i2, stbVar), true);
        af0Var.setImageDrawable(M6);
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
        cn0 cn0Var = this.a;
        if (cn0Var.f != z) {
            c1 c1Var = this.h;
            ol.r(c1Var);
            cn0Var.a(z, true);
            if (z) {
                ol.e3(c1Var, 2000L);
            }
        }
    }

    @Override // ptb
    public final void updateColors() {
        float f = this.a.e;
        boolean z = this.r;
        stb stbVar = this.n;
        int p1 = z ? xtb.p1(0.075f, xtb.v0(xtb.G6, stbVar)) : xtb.v0(xtb.Ti, stbVar);
        int i = xtb.Fi;
        int v0 = xtb.v0(i, stbVar);
        int v02 = xtb.v0(xtb.G6, stbVar);
        int i2 = xtb.Ji;
        int v03 = xtb.v0(i2, stbVar);
        this.w = lo2.f(f, p1, v0);
        this.e.setTextColor(lo2.f(f, v02, v03));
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
        int v04 = xtb.v0(i, stbVar);
        int v05 = xtb.v0(i2, stbVar);
        po2 po2Var = this.b;
        if (po2Var != null && (po2Var != this.G || v04 != this.H || v05 != this.I)) {
            xtb.z1(po2Var, v04, false);
            xtb.z1(this.b, v05, true);
            this.G = this.b;
            this.H = v04;
            this.I = v05;
        }
        float f3 = 1.0f - f;
        af0 af0Var = this.c;
        af0Var.setAlpha(f3);
        kk4 kk4Var = this.f;
        if (kk4Var != null && kk4Var.d == 7) {
            po2 po2Var2 = this.y;
            if (po2Var2 == null) {
                setData(kk4Var);
            } else if (v04 != this.E || v05 != this.F) {
                xtb.z1(po2Var2, v04, false);
                xtb.z1(this.y, v05, true);
                this.E = v04;
                this.F = v05;
                af0Var.invalidate();
            }
        }
        invalidate();
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
