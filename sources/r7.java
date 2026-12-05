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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class r7 extends FrameLayout implements sa4, evb {
    public int E;
    public int F;
    public qo2 G;
    public int H;
    public int I;
    public ColorFilter J;
    public int K;
    public final dn0 a;
    public qo2 b;
    public final bf0 c;
    public final ImageView d;
    public final TextView e;
    public vk4 f;
    public final c1 h;
    public final hvb n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public qo2 y;

    public r7(Context context, hvb hvbVar) {
        super(context);
        this.a = new dn0(0, this, j63.h, 380L, false);
        this.h = new c1(this, (byte) 4);
        this.n = hvbVar;
        bf0 bf0Var = new bf0(context);
        this.c = bf0Var;
        addView(bf0Var, j0f.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(R.drawable.ic_close_white);
        addView(imageView, j0f.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, j0f.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = pl.M(28.0f);
        updateColors();
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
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
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, lvb.l0(this.w));
        super.dispatchDraw(canvas);
    }

    public vk4 getFilter() {
        return this.f;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(135.0f), TLObject.FLAG_31), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setData(vk4 vk4Var) {
        this.f = vk4Var;
        this.s = false;
        String str = vk4Var.c;
        if (str == null) {
            str = ag6.M0(vk4Var.b, null);
        }
        this.e.setText(str);
        qo2 M = lvb.M(pl.M(32.0f), vk4Var.a);
        this.b = M;
        int i = lvb.Fi;
        hvb hvbVar = this.n;
        lvb.z1(M, lvb.v0(i, hvbVar), false);
        qo2 qo2Var = this.b;
        int i2 = lvb.Ji;
        lvb.z1(qo2Var, lvb.v0(i2, hvbVar), true);
        byte b = vk4Var.d;
        bf0 bf0Var = this.c;
        if (b != 4) {
            if (b != 7) {
                bf0Var.setImageDrawable(this.b);
                return;
            }
            qo2 M2 = lvb.M(pl.M(32.0f), R.drawable.chats_archive);
            int M3 = pl.M(16.0f);
            int M4 = pl.M(16.0f);
            M2.e = M3;
            M2.f = M4;
            lvb.z1(M2, lvb.v0(i, hvbVar), false);
            lvb.z1(M2, lvb.v0(i2, hvbVar), true);
            bf0Var.setImageDrawable(M2);
            this.y = M2;
            this.E = lvb.v0(i, hvbVar);
            this.F = lvb.v0(i2, hvbVar);
            return;
        }
        TLObject tLObject = vk4Var.f;
        if (!(tLObject instanceof TLRPC.User)) {
            if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                this.s = ne2.Y(chat);
                ImageReceiver imageReceiver = bf0Var.getImageReceiver();
                int M5 = pl.M(this.s ? 10.0f : 16.0f);
                this.x = M5;
                imageReceiver.q0(M5);
                bf0Var.getImageReceiver().U(chat, this.b, null);
                return;
            }
            return;
        }
        TLRPC.User user = (TLRPC.User) tLObject;
        if (nic.h(nic.t0).f().id != user.id) {
            bf0Var.getImageReceiver().q0(pl.M(16.0f));
            bf0Var.getImageReceiver().U(user, this.b, null);
            return;
        }
        qo2 M6 = lvb.M(pl.M(32.0f), R.drawable.chats_saved);
        int M7 = pl.M(16.0f);
        int M8 = pl.M(16.0f);
        M6.e = M7;
        M6.f = M8;
        lvb.z1(M6, lvb.v0(i, hvbVar), false);
        lvb.z1(M6, lvb.v0(i2, hvbVar), true);
        bf0Var.setImageDrawable(M6);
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
        dn0 dn0Var = this.a;
        if (dn0Var.f != z) {
            c1 c1Var = this.h;
            pl.r(c1Var);
            dn0Var.a(z, true);
            if (z) {
                pl.f3(c1Var, 2000L);
            }
        }
    }

    @Override // evb
    public final void updateColors() {
        float f = this.a.e;
        boolean z = this.r;
        hvb hvbVar = this.n;
        int p1 = z ? lvb.p1(0.075f, lvb.v0(lvb.G6, hvbVar)) : lvb.v0(lvb.Ti, hvbVar);
        int i = lvb.Fi;
        int v0 = lvb.v0(i, hvbVar);
        int v02 = lvb.v0(lvb.G6, hvbVar);
        int i2 = lvb.Ji;
        int v03 = lvb.v0(i2, hvbVar);
        this.w = mo2.f(f, p1, v0);
        this.e.setTextColor(mo2.f(f, v02, v03));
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
        int v04 = lvb.v0(i, hvbVar);
        int v05 = lvb.v0(i2, hvbVar);
        qo2 qo2Var = this.b;
        if (qo2Var != null && (qo2Var != this.G || v04 != this.H || v05 != this.I)) {
            lvb.z1(qo2Var, v04, false);
            lvb.z1(this.b, v05, true);
            this.G = this.b;
            this.H = v04;
            this.I = v05;
        }
        float f3 = 1.0f - f;
        bf0 bf0Var = this.c;
        bf0Var.setAlpha(f3);
        vk4 vk4Var = this.f;
        if (vk4Var != null && vk4Var.d == 7) {
            qo2 qo2Var2 = this.y;
            if (qo2Var2 == null) {
                setData(vk4Var);
            } else if (v04 != this.E || v05 != this.F) {
                lvb.z1(qo2Var2, v04, false);
                lvb.z1(this.y, v05, true);
                this.E = v04;
                this.F = v05;
                bf0Var.invalidate();
            }
        }
        invalidate();
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // sa4
    public final void J(float f, int i) {
    }
}
