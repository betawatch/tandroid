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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class q7 extends FrameLayout implements z94, vsb {
    public int E;
    public int F;
    public co2 G;
    public int H;
    public int I;
    public ColorFilter J;
    public int K;
    public final qm0 a;
    public co2 b;
    public final ne0 c;
    public final ImageView d;
    public final TextView e;
    public qj4 f;
    public final c1 h;
    public final ysb n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public co2 y;

    public q7(Context context, ysb ysbVar) {
        super(context);
        this.a = new qm0(0, this, q53.h, 380L, false);
        this.h = new c1(this, (byte) 4);
        this.n = ysbVar;
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        addView(ne0Var, uxe.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(R.drawable.ic_close_white);
        addView(imageView, uxe.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, uxe.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = gl.M(28.0f);
        updateColors();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        int i = this.x;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, ctb.l0(this.w));
        super.dispatchDraw(canvas);
    }

    public qj4 getFilter() {
        return this.f;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(135.0f), TLObject.FLAG_31), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setData(qj4 qj4Var) {
        this.f = qj4Var;
        this.s = false;
        String str = qj4Var.c;
        if (str == null) {
            str = ve6.M0(qj4Var.b, null);
        }
        this.e.setText(str);
        co2 M = ctb.M(gl.M(32.0f), qj4Var.a);
        this.b = M;
        int i = ctb.Fi;
        ysb ysbVar = this.n;
        ctb.z1(M, ctb.v0(i, ysbVar), false);
        co2 co2Var = this.b;
        int i2 = ctb.Ji;
        ctb.z1(co2Var, ctb.v0(i2, ysbVar), true);
        byte b = qj4Var.d;
        ne0 ne0Var = this.c;
        if (b != 4) {
            if (b != 7) {
                ne0Var.setImageDrawable(this.b);
                return;
            }
            co2 M2 = ctb.M(gl.M(32.0f), R.drawable.chats_archive);
            int M3 = gl.M(16.0f);
            int M4 = gl.M(16.0f);
            M2.e = M3;
            M2.f = M4;
            ctb.z1(M2, ctb.v0(i, ysbVar), false);
            ctb.z1(M2, ctb.v0(i2, ysbVar), true);
            ne0Var.setImageDrawable(M2);
            this.y = M2;
            this.E = ctb.v0(i, ysbVar);
            this.F = ctb.v0(i2, ysbVar);
            return;
        }
        TLObject tLObject = qj4Var.f;
        if (!(tLObject instanceof TLRPC.User)) {
            if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                this.s = ae2.Y(chat);
                ImageReceiver imageReceiver = ne0Var.getImageReceiver();
                int M5 = gl.M(this.s ? 10.0f : 16.0f);
                this.x = M5;
                imageReceiver.q0(M5);
                ne0Var.getImageReceiver().U(chat, this.b, null);
                return;
            }
            return;
        }
        TLRPC.User user = (TLRPC.User) tLObject;
        if (bgc.h(bgc.t0).f().id != user.id) {
            ne0Var.getImageReceiver().q0(gl.M(16.0f));
            ne0Var.getImageReceiver().U(user, this.b, null);
            return;
        }
        co2 M6 = ctb.M(gl.M(32.0f), R.drawable.chats_saved);
        int M7 = gl.M(16.0f);
        int M8 = gl.M(16.0f);
        M6.e = M7;
        M6.f = M8;
        ctb.z1(M6, ctb.v0(i, ysbVar), false);
        ctb.z1(M6, ctb.v0(i2, ysbVar), true);
        ne0Var.setImageDrawable(M6);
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
        qm0 qm0Var = this.a;
        if (qm0Var.f != z) {
            c1 c1Var = this.h;
            gl.r(c1Var);
            qm0Var.a(z, true);
            if (z) {
                gl.e3(c1Var, 2000L);
            }
        }
    }

    @Override // vsb
    public final void updateColors() {
        float f = this.a.e;
        boolean z = this.r;
        ysb ysbVar = this.n;
        int p1 = z ? ctb.p1(0.075f, ctb.v0(ctb.G6, ysbVar)) : ctb.v0(ctb.Ti, ysbVar);
        int i = ctb.Fi;
        int v0 = ctb.v0(i, ysbVar);
        int v02 = ctb.v0(ctb.G6, ysbVar);
        int i2 = ctb.Ji;
        int v03 = ctb.v0(i2, ysbVar);
        this.w = yn2.f(f, p1, v0);
        this.e.setTextColor(yn2.f(f, v02, v03));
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
        int v04 = ctb.v0(i, ysbVar);
        int v05 = ctb.v0(i2, ysbVar);
        co2 co2Var = this.b;
        if (co2Var != null && (co2Var != this.G || v04 != this.H || v05 != this.I)) {
            ctb.z1(co2Var, v04, false);
            ctb.z1(this.b, v05, true);
            this.G = this.b;
            this.H = v04;
            this.I = v05;
        }
        float f3 = 1.0f - f;
        ne0 ne0Var = this.c;
        ne0Var.setAlpha(f3);
        qj4 qj4Var = this.f;
        if (qj4Var != null && qj4Var.d == 7) {
            co2 co2Var2 = this.y;
            if (co2Var2 == null) {
                setData(qj4Var);
            } else if (v04 != this.E || v05 != this.F) {
                ctb.z1(co2Var2, v04, false);
                ctb.z1(this.y, v05, true);
                this.E = v04;
                this.F = v05;
                ne0Var.invalidate();
            }
        }
        invalidate();
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        if (i == 0) {
            updateColors();
            invalidate();
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // z94
    public final void D(float f, int i) {
    }
}
