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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class q7 extends FrameLayout implements sa4, otb {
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
    public jk4 f;
    public final c1 h;
    public final rtb n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public po2 y;

    public q7(Context context, rtb rtbVar) {
        super(context);
        this.a = new cn0(0, this, j63.h, 380L, false);
        this.h = new c1(this, (byte) 4);
        this.n = rtbVar;
        af0 af0Var = new af0(context);
        this.c = af0Var;
        addView(af0Var, sye.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(R.drawable.ic_close_white);
        addView(imageView, sye.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, sye.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = ol.M(28.0f);
        updateColors();
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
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
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, wtb.l0(this.w));
        super.dispatchDraw(canvas);
    }

    public jk4 getFilter() {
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

    public void setData(jk4 jk4Var) {
        this.f = jk4Var;
        this.s = false;
        String str = jk4Var.c;
        if (str == null) {
            str = of6.M0(jk4Var.b, null);
        }
        this.e.setText(str);
        po2 M = wtb.M(ol.M(32.0f), jk4Var.a);
        this.b = M;
        int i = wtb.Fi;
        rtb rtbVar = this.n;
        wtb.z1(M, wtb.v0(i, rtbVar), false);
        po2 po2Var = this.b;
        int i2 = wtb.Ji;
        wtb.z1(po2Var, wtb.v0(i2, rtbVar), true);
        byte b = jk4Var.d;
        af0 af0Var = this.c;
        if (b != 4) {
            if (b != 7) {
                af0Var.setImageDrawable(this.b);
                return;
            }
            po2 M2 = wtb.M(ol.M(32.0f), R.drawable.chats_archive);
            int M3 = ol.M(16.0f);
            int M4 = ol.M(16.0f);
            M2.e = M3;
            M2.f = M4;
            wtb.z1(M2, wtb.v0(i, rtbVar), false);
            wtb.z1(M2, wtb.v0(i2, rtbVar), true);
            af0Var.setImageDrawable(M2);
            this.y = M2;
            this.E = wtb.v0(i, rtbVar);
            this.F = wtb.v0(i2, rtbVar);
            return;
        }
        TLObject tLObject = jk4Var.f;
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
        if (xgc.h(xgc.t0).f().id != user.id) {
            af0Var.getImageReceiver().q0(ol.M(16.0f));
            af0Var.getImageReceiver().U(user, this.b, null);
            return;
        }
        po2 M6 = wtb.M(ol.M(32.0f), R.drawable.chats_saved);
        int M7 = ol.M(16.0f);
        int M8 = ol.M(16.0f);
        M6.e = M7;
        M6.f = M8;
        wtb.z1(M6, wtb.v0(i, rtbVar), false);
        wtb.z1(M6, wtb.v0(i2, rtbVar), true);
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

    @Override // otb
    public final void updateColors() {
        float f = this.a.e;
        boolean z = this.r;
        rtb rtbVar = this.n;
        int p1 = z ? wtb.p1(0.075f, wtb.v0(wtb.G6, rtbVar)) : wtb.v0(wtb.Ti, rtbVar);
        int i = wtb.Fi;
        int v0 = wtb.v0(i, rtbVar);
        int v02 = wtb.v0(wtb.G6, rtbVar);
        int i2 = wtb.Ji;
        int v03 = wtb.v0(i2, rtbVar);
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
        int v04 = wtb.v0(i, rtbVar);
        int v05 = wtb.v0(i2, rtbVar);
        po2 po2Var = this.b;
        if (po2Var != null && (po2Var != this.G || v04 != this.H || v05 != this.I)) {
            wtb.z1(po2Var, v04, false);
            wtb.z1(this.b, v05, true);
            this.G = this.b;
            this.H = v04;
            this.I = v05;
        }
        float f3 = 1.0f - f;
        af0 af0Var = this.c;
        af0Var.setAlpha(f3);
        jk4 jk4Var = this.f;
        if (jk4Var != null && jk4Var.d == 7) {
            po2 po2Var2 = this.y;
            if (po2Var2 == null) {
                setData(jk4Var);
            } else if (v04 != this.E || v05 != this.F) {
                wtb.z1(po2Var2, v04, false);
                wtb.z1(this.y, v05, true);
                this.E = v04;
                this.F = v05;
                af0Var.invalidate();
            }
        }
        invalidate();
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // sa4
    public final void G(float f, int i) {
    }
}
