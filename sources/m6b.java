// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class m6b extends LinearLayout {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public m6b(Context context, ave aveVar, eyf eyfVar, eyf eyfVar2) {
        super(context);
        this.b = aveVar;
        this.f = eyfVar2;
        setOrientation(1);
        setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = eve.X5;
        int u0 = eve.u0(i, aveVar);
        int u02 = eve.u0(i, aveVar);
        int i2 = eve.c6;
        Drawable X = eve.X(u0, eve.s(u02, eve.u0(i2, aveVar)), 20, 20);
        bwe M = fwe.M(i);
        bwe p = fwe.p(i, i2);
        frameLayout.setBackground(X);
        fwe.j(frameLayout, X, M, p, aveVar);
        addView(frameLayout, f2i.o(-1, 72));
        frameLayout.addView(mfi.g(context, 44), f2i.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, f2i.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(pm.o());
        fwe.X(textView, eve.A6, aveVar);
        linearLayout.addView(textView, f2i.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, f2i.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        fwe.s(imageView, eve.t6, aveVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, f2i.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        x76 x76Var = new x76(context, aveVar);
        this.e = x76Var;
        x76Var.setTextSize(1, 14.0f);
        fwe.X(x76Var, eve.v6, aveVar);
        fwe.G(x76Var, eve.xi, aveVar);
        addView(x76Var, f2i.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new t4f(eyfVar, (byte) 10));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(fvd fvdVar, long j, boolean z) {
        int i;
        x76 x76Var = (x76) this.e;
        ave aveVar = (ave) this.b;
        TextView textView = (TextView) this.d;
        String b = mfi.b(fvdVar.apr);
        long j2 = fvdVar.staked;
        boolean z2 = j2 > 0;
        TextView textView2 = (TextView) this.c;
        CharSequence charSequence = null;
        if (z2) {
            textView2.setText(md6.V(null, null, 2131742281, c.z(mfi.d(j2))));
            if (!z) {
                fwe.X(textView, eve.dk, aveVar);
                i = 0;
                textView.setText(md6.V(null, null, 2131742321, b, mfi.c(mfi.l(fvdVar.apr, fvdVar.staked))));
                if (!fvdVar.halted) {
                    charSequence = md6.M0(2131742306, null);
                } else if (z2) {
                    if (fvdVar.deposits_closed) {
                        charSequence = md6.M0(2131742317, null);
                    } else if (!z) {
                        long max = Math.max(0L, j - 1060000000);
                        if (max >= 1000000000) {
                            charSequence = pm.L2(pm.S2(md6.M0(2131742307, null), eve.xi, i, (eyf) this.f, aveVar), mfi.c(mfi.l(fvdVar.apr, max)), "%1$s");
                        }
                    }
                }
                x76Var.setText(charSequence);
                x76Var.setVisibility(charSequence == null ? i : 8);
            }
            qm8.y(textView, eve.t6, aveVar, null, 2131742274);
        } else {
            textView2.setText(md6.a0(null, null, 2131742320, b));
            qm8.y(textView, eve.t6, aveVar, null, 2131742319);
        }
        i = 0;
        if (!fvdVar.halted) {
        }
        x76Var.setText(charSequence);
        x76Var.setVisibility(charSequence == null ? i : 8);
    }

    public final void b(RectF rectF, int i) {
        n6b n6bVar = (n6b) this.f;
        FrameLayout frameLayout = i <= -1 ? n6bVar.b : i >= 1 ? n6bVar.f : n6bVar.d;
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - pm.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                n6b n6bVar = (n6b) this.f;
                int floor = (int) Math.floor(n6bVar.r);
                RectF rectF = (RectF) this.b;
                b(rectF, floor);
                int ceil = (int) Math.ceil(n6bVar.r);
                RectF rectF2 = (RectF) this.c;
                b(rectF2, ceil);
                float f = n6bVar.r;
                float floor2 = f - ((float) Math.floor(f));
                RectF rectF3 = (RectF) this.d;
                pm.Z1(floor2, rectF, rectF2, rectF3);
                Paint paint = (Paint) this.e;
                paint.setColor(eve.q1(0.15f, im2.f(n6bVar.n, -1, -16777216)));
                canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6b(n6b n6bVar, Activity activity) {
        super(activity);
        this.f = n6bVar;
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Paint(1);
    }
}
