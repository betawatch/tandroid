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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s7 extends FrameLayout implements zf4, ypd {
    public int H;
    public int I;
    public jr2 J;
    public int K;
    public int L;
    public ColorFilter M;
    public int N;
    public final bp0 a;
    public jr2 b;
    public final vg0 c;
    public final ImageView d;
    public final TextView e;
    public dq4 f;
    public final b1 h;
    public final bqd n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public jr2 y;

    public s7(Context context, bqd bqdVar) {
        super(context);
        this.a = new bp0(0, this, c93.h, 380L, false);
        this.h = new b1(this, (byte) 4);
        this.n = bqdVar;
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        addView(vg0Var, hyg.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(R.drawable.ic_close_white);
        addView(imageView, hyg.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, hyg.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = an.M(28.0f);
        updateColors();
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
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
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, fqd.k0(this.w));
        super.dispatchDraw(canvas);
    }

    public dq4 getFilter() {
        return this.f;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(135.0f), TLObject.FLAG_31), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setData(dq4 dq4Var) {
        this.f = dq4Var;
        this.s = false;
        String str = dq4Var.c;
        if (str == null) {
            str = oo6.M0(dq4Var.b, null);
        }
        this.e.setText(str);
        jr2 K = fqd.K(an.M(32.0f), dq4Var.a);
        this.b = K;
        int i = fqd.xi;
        bqd bqdVar = this.n;
        fqd.A1(K, fqd.u0(i, bqdVar), false);
        jr2 jr2Var = this.b;
        int i2 = fqd.Bi;
        fqd.A1(jr2Var, fqd.u0(i2, bqdVar), true);
        byte b = dq4Var.d;
        vg0 vg0Var = this.c;
        if (b != 4) {
            if (b != 7) {
                vg0Var.setImageDrawable(this.b);
                return;
            }
            jr2 K2 = fqd.K(an.M(32.0f), R.drawable.chats_archive);
            int M = an.M(16.0f);
            int M2 = an.M(16.0f);
            K2.e = M;
            K2.f = M2;
            fqd.A1(K2, fqd.u0(i, bqdVar), false);
            fqd.A1(K2, fqd.u0(i2, bqdVar), true);
            vg0Var.setImageDrawable(K2);
            this.y = K2;
            this.H = fqd.u0(i, bqdVar);
            this.I = fqd.u0(i2, bqdVar);
            return;
        }
        TLObject tLObject = dq4Var.f;
        if (!(tLObject instanceof TLRPC.User)) {
            if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                this.s = xg2.Y(chat);
                ImageReceiver imageReceiver = vg0Var.getImageReceiver();
                int M3 = an.M(this.s ? 10.0f : 16.0f);
                this.x = M3;
                imageReceiver.p0(M3);
                vg0Var.getImageReceiver().T(chat, this.b, null);
                return;
            }
            return;
        }
        TLRPC.User user = (TLRPC.User) tLObject;
        if (aee.h(aee.w0).f().id != user.id) {
            vg0Var.getImageReceiver().p0(an.M(16.0f));
            vg0Var.getImageReceiver().T(user, this.b, null);
            return;
        }
        jr2 K3 = fqd.K(an.M(32.0f), R.drawable.chats_saved);
        int M4 = an.M(16.0f);
        int M5 = an.M(16.0f);
        K3.e = M4;
        K3.f = M5;
        fqd.A1(K3, fqd.u0(i, bqdVar), false);
        fqd.A1(K3, fqd.u0(i2, bqdVar), true);
        vg0Var.setImageDrawable(K3);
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
        bp0 bp0Var = this.a;
        if (bp0Var.f != z) {
            b1 b1Var = this.h;
            an.r(b1Var);
            bp0Var.a(z, true);
            if (z) {
                an.i3(b1Var, 2000L);
            }
        }
    }

    @Override // ypd
    public final void updateColors() {
        float f = this.a.e;
        boolean z = this.r;
        bqd bqdVar = this.n;
        int q1 = z ? fqd.q1(0.075f, fqd.u0(fqd.A6, bqdVar)) : fqd.u0(fqd.Li, bqdVar);
        int i = fqd.xi;
        int u0 = fqd.u0(i, bqdVar);
        int u02 = fqd.u0(fqd.A6, bqdVar);
        int i2 = fqd.Bi;
        int u03 = fqd.u0(i2, bqdVar);
        this.w = fr2.f(f, q1, u0);
        this.e.setTextColor(fr2.f(f, u02, u03));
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
        int u04 = fqd.u0(i, bqdVar);
        int u05 = fqd.u0(i2, bqdVar);
        jr2 jr2Var = this.b;
        if (jr2Var != null && (jr2Var != this.J || u04 != this.K || u05 != this.L)) {
            fqd.A1(jr2Var, u04, false);
            fqd.A1(this.b, u05, true);
            this.J = this.b;
            this.K = u04;
            this.L = u05;
        }
        float f3 = 1.0f - f;
        vg0 vg0Var = this.c;
        vg0Var.setAlpha(f3);
        dq4 dq4Var = this.f;
        if (dq4Var != null && dq4Var.d == 7) {
            jr2 jr2Var2 = this.y;
            if (jr2Var2 == null) {
                setData(dq4Var);
            } else if (u04 != this.H || u05 != this.I) {
                fqd.A1(jr2Var2, u04, false);
                fqd.A1(this.y, u05, true);
                this.H = u04;
                this.I = u05;
                vg0Var.invalidate();
            }
        }
        invalidate();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
