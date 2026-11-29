// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_agent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dd extends FrameLayout {
    public final wqb a;
    public final df0 b;
    public final rc0 c;
    public final um d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final ImageView n;
    public boolean r;

    public dd(int i, wqb wqbVar, Context context) {
        super(context);
        rc0 rc0Var = new rc0((wqb) null);
        this.c = rc0Var;
        this.a = wqbVar;
        df0 df0Var = new df0(context);
        this.b = df0Var;
        df0Var.setRoundRadius(hm.L(8.0f));
        rc0Var.r = hm.L(8.0f);
        addView(df0Var, dve.d(28, 28.0f, (nd6.a0 ? 5 : 3) | 16, 15.0f, 0.0f, 15.0f, 0.0f));
        um umVar = new um(hm.L(28.0f), 7, df0Var, false);
        this.d = umVar;
        umVar.y = Integer.valueOf(i);
        LinearLayout j = mk9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(brb.v0(brb.G6, wqbVar));
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity(nd6.a0 ? 5 : 3);
        j.addView(textView, dve.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(brb.v0(brb.y6, wqbVar));
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(nd6.a0 ? 5 : 3);
        j.addView(textView2, dve.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        boolean z = nd6.a0;
        addView(j, dve.d(-1, -2.0f, 23, z ? 56.0f : 61.0f, 0.0f, z ? 61.0f : 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.checkbig);
        int v0 = brb.v0(brb.Di, wqbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(v0, mode));
        addView(imageView, dve.d(24, 24.0f, (nd6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_arrowright);
        imageView2.setColorFilter(new PorterDuffColorFilter(brb.v0(brb.m6, wqbVar), mode));
        if (nd6.a0) {
            imageView2.setScaleX(-1.0f);
        }
        addView(imageView2, dve.d(24, 24.0f, (nd6.a0 ? 3 : 5) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
        setWillNotDraw(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(TL_agent.agentProvider agentprovider, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        if (agentprovider != null) {
            str = agentprovider.title;
        }
        String str2 = str;
        this.e.setText(str2);
        TextView textView = this.f;
        if (agentprovider == null) {
            textView.setText("");
        } else if (z || !agentprovider.models_searchable) {
            textView.setText(agentprovider.vendor);
        } else {
            textView.setText(nd6.M0(2131754282, null));
        }
        df0 df0Var = this.b;
        um umVar = this.d;
        if (agentprovider != null && (agentprovider.flags & 2) != 0) {
            long j = agentprovider.icon_emoji_id;
            if (j != 0) {
                umVar.j(j, false);
                df0Var.setImageDrawable(umVar);
                this.h.setVisibility(!z2 ? 0 : 8);
                this.n.setVisibility(z3 ? 0 : 8);
                this.r = z4;
                invalidate();
            }
        }
        umVar.i(null, false);
        long hashCode = str2 != null ? str2.hashCode() : 0L;
        rc0 rc0Var = this.c;
        rc0Var.j(hashCode, str2, null, null);
        df0Var.setImageDrawable(rc0Var);
        this.h.setVisibility(!z2 ? 0 : 8);
        this.n.setVisibility(z3 ? 0 : 8);
        this.r = z4;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.b();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.r) {
            canvas.drawLine(nd6.a0 ? 0.0f : hm.L(61.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(61.0f) : 0), getMeasuredHeight() - 1, brb.U0("paintDivider", this.a));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(60.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }
}
