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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hd extends FrameLayout {
    public final z6c a;
    public final yg0 b;
    public final le0 c;
    public final pn d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final ImageView n;
    public boolean r;

    public hd(int i, z6c z6cVar, Context context) {
        super(context);
        le0 le0Var = new le0((z6c) null);
        this.c = le0Var;
        this.a = z6cVar;
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(8.0f));
        le0Var.r = cn.M(8.0f);
        addView(yg0Var, eff.d(28, 28.0f, (uo6.a0 ? 5 : 3) | 16, 15.0f, 0.0f, 15.0f, 0.0f));
        pn pnVar = new pn(cn.M(28.0f), 7, yg0Var, false);
        this.d = pnVar;
        pnVar.y = Integer.valueOf(i);
        LinearLayout j = hd9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(d7c.u0(d7c.A6, z6cVar));
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity(uo6.a0 ? 5 : 3);
        j.addView(textView, eff.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(d7c.u0(d7c.s6, z6cVar));
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(uo6.a0 ? 5 : 3);
        j.addView(textView2, eff.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        boolean z = uo6.a0;
        addView(j, eff.d(-1, -2.0f, 23, z ? 56.0f : 61.0f, 0.0f, z ? 61.0f : 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.checkbig);
        int u0 = d7c.u0(d7c.vi, z6cVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(u0, mode));
        addView(imageView, eff.d(24, 24.0f, (uo6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_arrowright);
        imageView2.setColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.g6, z6cVar), mode));
        if (uo6.a0) {
            imageView2.setScaleX(-1.0f);
        }
        addView(imageView2, eff.d(24, 24.0f, (uo6.a0 ? 3 : 5) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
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
            textView.setText(uo6.M0(2131754274, null));
        }
        yg0 yg0Var = this.b;
        pn pnVar = this.d;
        if (agentprovider != null && (agentprovider.flags & 2) != 0) {
            long j = agentprovider.icon_emoji_id;
            if (j != 0) {
                pnVar.j(j, false);
                yg0Var.setImageDrawable(pnVar);
                this.h.setVisibility(!z2 ? 0 : 8);
                this.n.setVisibility(z3 ? 0 : 8);
                this.r = z4;
                invalidate();
            }
        }
        pnVar.i(null, false);
        long hashCode = str2 != null ? str2.hashCode() : 0L;
        le0 le0Var = this.c;
        le0Var.j(hashCode, str2, null, null);
        yg0Var.setImageDrawable(le0Var);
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
            canvas.drawLine(uo6.a0 ? 0.0f : cn.M(61.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (uo6.a0 ? cn.M(61.0f) : 0), getMeasuredHeight() - 1, d7c.V0(this.a));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(60.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }
}
