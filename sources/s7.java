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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class s7 extends FrameLayout implements pb4, vxb {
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
    public pl4 f;
    public final c1 h;
    public final yxb n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public lp2 y;

    public s7(Context context, yxb yxbVar) {
        super(context);
        this.a = new on0(0, this, f73.h, 380L, false);
        this.h = new c1(this, (byte) 4);
        this.n = yxbVar;
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        addView(mf0Var, h3f.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(R.drawable.ic_close_white);
        addView(imageView, h3f.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, h3f.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = bm.M(28.0f);
        updateColors();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        int i = this.x;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, cyb.j0(this.w));
        super.dispatchDraw(canvas);
    }

    public pl4 getFilter() {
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

    public void setData(pl4 pl4Var) {
        this.f = pl4Var;
        this.s = false;
        String str = pl4Var.c;
        if (str == null) {
            str = hi6.M0(pl4Var.b, null);
        }
        this.e.setText(str);
        lp2 J = cyb.J(bm.M(32.0f), pl4Var.a);
        this.b = J;
        int i = cyb.xi;
        yxb yxbVar = this.n;
        cyb.z1(J, cyb.u0(i, yxbVar), false);
        lp2 lp2Var = this.b;
        int i2 = cyb.Bi;
        cyb.z1(lp2Var, cyb.u0(i2, yxbVar), true);
        byte b = pl4Var.d;
        mf0 mf0Var = this.c;
        if (b != 4) {
            if (b != 7) {
                mf0Var.setImageDrawable(this.b);
                return;
            }
            lp2 J2 = cyb.J(bm.M(32.0f), R.drawable.chats_archive);
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            J2.e = M;
            J2.f = M2;
            cyb.z1(J2, cyb.u0(i, yxbVar), false);
            cyb.z1(J2, cyb.u0(i2, yxbVar), true);
            mf0Var.setImageDrawable(J2);
            this.y = J2;
            this.E = cyb.u0(i, yxbVar);
            this.F = cyb.u0(i2, yxbVar);
            return;
        }
        TLObject tLObject = pl4Var.f;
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
        if (dlc.h(dlc.t0).f().id != user.id) {
            mf0Var.getImageReceiver().q0(bm.M(16.0f));
            mf0Var.getImageReceiver().U(user, this.b, null);
            return;
        }
        lp2 J3 = cyb.J(bm.M(32.0f), R.drawable.chats_saved);
        int M4 = bm.M(16.0f);
        int M5 = bm.M(16.0f);
        J3.e = M4;
        J3.f = M5;
        cyb.z1(J3, cyb.u0(i, yxbVar), false);
        cyb.z1(J3, cyb.u0(i2, yxbVar), true);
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

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        if (i == 0) {
            updateColors();
            invalidate();
        }
    }

    @Override // vxb
    public final void updateColors() {
        float f = this.a.e;
        boolean z = this.r;
        yxb yxbVar = this.n;
        int p1 = z ? cyb.p1(0.075f, cyb.u0(cyb.A6, yxbVar)) : cyb.u0(cyb.Li, yxbVar);
        int i = cyb.xi;
        int u0 = cyb.u0(i, yxbVar);
        int u02 = cyb.u0(cyb.A6, yxbVar);
        int i2 = cyb.Bi;
        int u03 = cyb.u0(i2, yxbVar);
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
        int u04 = cyb.u0(i, yxbVar);
        int u05 = cyb.u0(i2, yxbVar);
        lp2 lp2Var = this.b;
        if (lp2Var != null && (lp2Var != this.G || u04 != this.H || u05 != this.I)) {
            cyb.z1(lp2Var, u04, false);
            cyb.z1(this.b, u05, true);
            this.G = this.b;
            this.H = u04;
            this.I = u05;
        }
        float f3 = 1.0f - f;
        mf0 mf0Var = this.c;
        mf0Var.setAlpha(f3);
        pl4 pl4Var = this.f;
        if (pl4Var != null && pl4Var.d == 7) {
            lp2 lp2Var2 = this.y;
            if (lp2Var2 == null) {
                setData(pl4Var);
            } else if (u04 != this.E || u05 != this.F) {
                cyb.z1(lp2Var2, u04, false);
                cyb.z1(this.y, u05, true);
                this.E = u04;
                this.F = u05;
                mf0Var.invalidate();
            }
        }
        invalidate();
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // pb4
    public final void E(float f, int i) {
    }
}
