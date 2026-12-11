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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class s7 extends FrameLayout implements za4, bwb {
    public int E;
    public int F;
    public zo2 G;
    public int H;
    public int I;
    public ColorFilter J;
    public int K;
    public final on0 a;
    public zo2 b;
    public final lf0 c;
    public final ImageView d;
    public final TextView e;
    public bl4 f;
    public final c1 h;
    public final ewb n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public zo2 y;

    public s7(Context context, ewb ewbVar) {
        super(context);
        this.a = new on0(0, this, r63.h, 380L, false);
        this.h = new c1(this, (byte) 4);
        this.n = ewbVar;
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        addView(lf0Var, b1f.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(R.drawable.ic_close_white);
        addView(imageView, b1f.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, b1f.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = am.M(28.0f);
        updateColors();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        int i = this.x;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, jwb.l0(this.w));
        super.dispatchDraw(canvas);
    }

    public bl4 getFilter() {
        return this.f;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(am.M(135.0f), TLObject.FLAG_31), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        if (i == 0) {
            updateColors();
            invalidate();
        }
    }

    public void setData(bl4 bl4Var) {
        this.f = bl4Var;
        this.s = false;
        String str = bl4Var.c;
        if (str == null) {
            str = jh6.M0(bl4Var.b, null);
        }
        this.e.setText(str);
        zo2 M = jwb.M(am.M(32.0f), bl4Var.a);
        this.b = M;
        int i = jwb.Di;
        ewb ewbVar = this.n;
        jwb.B1(M, jwb.w0(i, ewbVar), false);
        zo2 zo2Var = this.b;
        int i2 = jwb.Hi;
        jwb.B1(zo2Var, jwb.w0(i2, ewbVar), true);
        byte b = bl4Var.d;
        lf0 lf0Var = this.c;
        if (b != 4) {
            if (b != 7) {
                lf0Var.setImageDrawable(this.b);
                return;
            }
            zo2 M2 = jwb.M(am.M(32.0f), R.drawable.chats_archive);
            int M3 = am.M(16.0f);
            int M4 = am.M(16.0f);
            M2.e = M3;
            M2.f = M4;
            jwb.B1(M2, jwb.w0(i, ewbVar), false);
            jwb.B1(M2, jwb.w0(i2, ewbVar), true);
            lf0Var.setImageDrawable(M2);
            this.y = M2;
            this.E = jwb.w0(i, ewbVar);
            this.F = jwb.w0(i2, ewbVar);
            return;
        }
        TLObject tLObject = bl4Var.f;
        if (!(tLObject instanceof TLRPC.User)) {
            if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                this.s = ve2.Y(chat);
                ImageReceiver imageReceiver = lf0Var.getImageReceiver();
                int M5 = am.M(this.s ? 10.0f : 16.0f);
                this.x = M5;
                imageReceiver.q0(M5);
                lf0Var.getImageReceiver().U(chat, this.b, null);
                return;
            }
            return;
        }
        TLRPC.User user = (TLRPC.User) tLObject;
        if (djc.h(djc.t0).f().id != user.id) {
            lf0Var.getImageReceiver().q0(am.M(16.0f));
            lf0Var.getImageReceiver().U(user, this.b, null);
            return;
        }
        zo2 M6 = jwb.M(am.M(32.0f), R.drawable.chats_saved);
        int M7 = am.M(16.0f);
        int M8 = am.M(16.0f);
        M6.e = M7;
        M6.f = M8;
        jwb.B1(M6, jwb.w0(i, ewbVar), false);
        jwb.B1(M6, jwb.w0(i2, ewbVar), true);
        lf0Var.setImageDrawable(M6);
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
            am.r(c1Var);
            on0Var.a(z, true);
            if (z) {
                am.g3(c1Var, 2000L);
            }
        }
    }

    @Override // bwb
    public final void updateColors() {
        float f = this.a.e;
        boolean z = this.r;
        ewb ewbVar = this.n;
        int r1 = z ? jwb.r1(0.075f, jwb.w0(jwb.G6, ewbVar)) : jwb.w0(jwb.Ri, ewbVar);
        int i = jwb.Di;
        int w0 = jwb.w0(i, ewbVar);
        int w02 = jwb.w0(jwb.G6, ewbVar);
        int i2 = jwb.Hi;
        int w03 = jwb.w0(i2, ewbVar);
        this.w = vo2.f(f, r1, w0);
        this.e.setTextColor(vo2.f(f, w02, w03));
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
        int w04 = jwb.w0(i, ewbVar);
        int w05 = jwb.w0(i2, ewbVar);
        zo2 zo2Var = this.b;
        if (zo2Var != null && (zo2Var != this.G || w04 != this.H || w05 != this.I)) {
            jwb.B1(zo2Var, w04, false);
            jwb.B1(this.b, w05, true);
            this.G = this.b;
            this.H = w04;
            this.I = w05;
        }
        float f3 = 1.0f - f;
        lf0 lf0Var = this.c;
        lf0Var.setAlpha(f3);
        bl4 bl4Var = this.f;
        if (bl4Var != null && bl4Var.d == 7) {
            zo2 zo2Var2 = this.y;
            if (zo2Var2 == null) {
                setData(bl4Var);
            } else if (w04 != this.E || w05 != this.F) {
                jwb.B1(zo2Var2, w04, false);
                jwb.B1(this.y, w05, true);
                this.E = w04;
                this.F = w05;
                lf0Var.invalidate();
            }
        }
        invalidate();
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // za4
    public final void I(float f, int i) {
    }
}
