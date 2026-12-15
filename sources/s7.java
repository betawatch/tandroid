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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class s7 extends FrameLayout implements qb4, xxb {
    public int E;
    public int F;
    public lp2 G;
    public int H;
    public int I;
    public ColorFilter J;
    public int K;
    public final on0 a;
    public lp2 b;
    public final mf0 c;
    public final ImageView d;
    public final TextView e;
    public ql4 f;
    public final c1 h;
    public final ayb n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public lp2 y;

    public s7(Context context, ayb aybVar) {
        super(context);
        this.a = new on0(0, this, f73.h, 380L, false);
        this.h = new c1(this, (byte) 4);
        this.n = aybVar;
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        addView(mf0Var, j3f.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(R.drawable.ic_close_white);
        addView(imageView, j3f.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, j3f.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = bm.M(28.0f);
        updateColors();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        int i = this.x;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, eyb.j0(this.w));
        super.dispatchDraw(canvas);
    }

    public ql4 getFilter() {
        return this.f;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(135.0f), TLObject.FLAG_31), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setData(ql4 ql4Var) {
        this.f = ql4Var;
        this.s = false;
        String str = ql4Var.c;
        if (str == null) {
            str = ii6.M0(ql4Var.b, null);
        }
        this.e.setText(str);
        lp2 J = eyb.J(bm.M(32.0f), ql4Var.a);
        this.b = J;
        int i = eyb.xi;
        ayb aybVar = this.n;
        eyb.z1(J, eyb.u0(i, aybVar), false);
        lp2 lp2Var = this.b;
        int i2 = eyb.Bi;
        eyb.z1(lp2Var, eyb.u0(i2, aybVar), true);
        byte b = ql4Var.d;
        mf0 mf0Var = this.c;
        if (b != 4) {
            if (b != 7) {
                mf0Var.setImageDrawable(this.b);
                return;
            }
            lp2 J2 = eyb.J(bm.M(32.0f), R.drawable.chats_archive);
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            J2.e = M;
            J2.f = M2;
            eyb.z1(J2, eyb.u0(i, aybVar), false);
            eyb.z1(J2, eyb.u0(i2, aybVar), true);
            mf0Var.setImageDrawable(J2);
            this.y = J2;
            this.E = eyb.u0(i, aybVar);
            this.F = eyb.u0(i2, aybVar);
            return;
        }
        TLObject tLObject = ql4Var.f;
        if (!(tLObject instanceof TLRPC.User)) {
            if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                this.s = bf2.Y(chat);
                ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                int M3 = bm.M(this.s ? 10.0f : 16.0f);
                this.x = M3;
                imageReceiver.q0(M3);
                mf0Var.getImageReceiver().U(chat, this.b, null);
                return;
            }
            return;
        }
        TLRPC.User user = (TLRPC.User) tLObject;
        if (glc.h(glc.t0).f().id != user.id) {
            mf0Var.getImageReceiver().q0(bm.M(16.0f));
            mf0Var.getImageReceiver().U(user, this.b, null);
            return;
        }
        lp2 J3 = eyb.J(bm.M(32.0f), R.drawable.chats_saved);
        int M4 = bm.M(16.0f);
        int M5 = bm.M(16.0f);
        J3.e = M4;
        J3.f = M5;
        eyb.z1(J3, eyb.u0(i, aybVar), false);
        eyb.z1(J3, eyb.u0(i2, aybVar), true);
        mf0Var.setImageDrawable(J3);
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
        on0 on0Var = this.a;
        if (on0Var.f != z) {
            c1 c1Var = this.h;
            bm.r(c1Var);
            on0Var.a(z, true);
            if (z) {
                bm.g3(c1Var, 2000L);
            }
        }
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 0) {
            updateColors();
            invalidate();
        }
    }

    @Override // xxb
    public final void updateColors() {
        float f = this.a.e;
        boolean z = this.r;
        ayb aybVar = this.n;
        int p1 = z ? eyb.p1(0.075f, eyb.u0(eyb.A6, aybVar)) : eyb.u0(eyb.Li, aybVar);
        int i = eyb.xi;
        int u0 = eyb.u0(i, aybVar);
        int u02 = eyb.u0(eyb.A6, aybVar);
        int i2 = eyb.Bi;
        int u03 = eyb.u0(i2, aybVar);
        this.w = hp2.f(f, p1, u0);
        this.e.setTextColor(hp2.f(f, u02, u03));
        ImageView imageView = this.d;
        if (imageView.getColorFilter() != this.J || this.K != u03) {
            imageView.setColorFilter(u03);
            this.J = imageView.getColorFilter();
            this.K = u03;
        }
        imageView.setAlpha(f);
        float f2 = 0.82f * f;
        imageView.setScaleX(f2);
        imageView.setScaleY(f2);
        int u04 = eyb.u0(i, aybVar);
        int u05 = eyb.u0(i2, aybVar);
        lp2 lp2Var = this.b;
        if (lp2Var != null && (lp2Var != this.G || u04 != this.H || u05 != this.I)) {
            eyb.z1(lp2Var, u04, false);
            eyb.z1(this.b, u05, true);
            this.G = this.b;
            this.H = u04;
            this.I = u05;
        }
        float f3 = 1.0f - f;
        mf0 mf0Var = this.c;
        mf0Var.setAlpha(f3);
        ql4 ql4Var = this.f;
        if (ql4Var != null && ql4Var.d == 7) {
            lp2 lp2Var2 = this.y;
            if (lp2Var2 == null) {
                setData(ql4Var);
            } else if (u04 != this.E || u05 != this.F) {
                eyb.z1(lp2Var2, u04, false);
                eyb.z1(this.y, u05, true);
                this.E = u04;
                this.F = u05;
                mf0Var.invalidate();
            }
        }
        invalidate();
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // qb4
    public final void E(float f, int i) {
    }
}
