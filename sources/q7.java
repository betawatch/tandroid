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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class q7 extends FrameLayout implements y94, xsb {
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
    public final atb n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public co2 y;

    public q7(Context context, atb atbVar) {
        super(context);
        this.a = new qm0(0, this, q53.h, 380L, false);
        this.h = new c1(this, (byte) 4);
        this.n = atbVar;
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        addView(ne0Var, vxe.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(R.drawable.ic_close_white);
        addView(imageView, vxe.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, vxe.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = gl.M(28.0f);
        updateColors();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        int i = this.x;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, etb.l0(this.w));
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
            str = ue6.M0(qj4Var.b, null);
        }
        this.e.setText(str);
        co2 M = etb.M(gl.M(32.0f), qj4Var.a);
        this.b = M;
        int i = etb.Fi;
        atb atbVar = this.n;
        etb.z1(M, etb.v0(i, atbVar), false);
        co2 co2Var = this.b;
        int i2 = etb.Ji;
        etb.z1(co2Var, etb.v0(i2, atbVar), true);
        byte b = qj4Var.d;
        ne0 ne0Var = this.c;
        if (b != 4) {
            if (b != 7) {
                ne0Var.setImageDrawable(this.b);
                return;
            }
            co2 M2 = etb.M(gl.M(32.0f), R.drawable.chats_archive);
            int M3 = gl.M(16.0f);
            int M4 = gl.M(16.0f);
            M2.e = M3;
            M2.f = M4;
            etb.z1(M2, etb.v0(i, atbVar), false);
            etb.z1(M2, etb.v0(i2, atbVar), true);
            ne0Var.setImageDrawable(M2);
            this.y = M2;
            this.E = etb.v0(i, atbVar);
            this.F = etb.v0(i2, atbVar);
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
        if (dgc.h(dgc.t0).f().id != user.id) {
            ne0Var.getImageReceiver().q0(gl.M(16.0f));
            ne0Var.getImageReceiver().U(user, this.b, null);
            return;
        }
        co2 M6 = etb.M(gl.M(32.0f), R.drawable.chats_saved);
        int M7 = gl.M(16.0f);
        int M8 = gl.M(16.0f);
        M6.e = M7;
        M6.f = M8;
        etb.z1(M6, etb.v0(i, atbVar), false);
        etb.z1(M6, etb.v0(i2, atbVar), true);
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

    @Override // xsb
    public final void updateColors() {
        float f = this.a.e;
        boolean z = this.r;
        atb atbVar = this.n;
        int p1 = z ? etb.p1(0.075f, etb.v0(etb.G6, atbVar)) : etb.v0(etb.Ti, atbVar);
        int i = etb.Fi;
        int v0 = etb.v0(i, atbVar);
        int v02 = etb.v0(etb.G6, atbVar);
        int i2 = etb.Ji;
        int v03 = etb.v0(i2, atbVar);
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
        int v04 = etb.v0(i, atbVar);
        int v05 = etb.v0(i2, atbVar);
        co2 co2Var = this.b;
        if (co2Var != null && (co2Var != this.G || v04 != this.H || v05 != this.I)) {
            etb.z1(co2Var, v04, false);
            etb.z1(this.b, v05, true);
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
                etb.z1(co2Var2, v04, false);
                etb.z1(this.y, v05, true);
                this.E = v04;
                this.F = v05;
                ne0Var.invalidate();
            }
        }
        invalidate();
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 0) {
            updateColors();
            invalidate();
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
