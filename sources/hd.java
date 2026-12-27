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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hd extends FrameLayout {
    public final bqd a;
    public final vg0 b;
    public final je0 c;
    public final nn d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final ImageView n;
    public boolean r;

    public hd(int i, bqd bqdVar, Context context) {
        super(context);
        je0 je0Var = new je0((bqd) null);
        this.c = je0Var;
        this.a = bqdVar;
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.setRoundRadius(an.M(8.0f));
        je0Var.r = an.M(8.0f);
        addView(vg0Var, hyg.d(28, 28.0f, (oo6.a0 ? 5 : 3) | 16, 15.0f, 0.0f, 15.0f, 0.0f));
        nn nnVar = new nn(an.M(28.0f), 7, vg0Var, false);
        this.d = nnVar;
        nnVar.y = Integer.valueOf(i);
        LinearLayout j = dd9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(fqd.u0(fqd.A6, bqdVar));
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity(oo6.a0 ? 5 : 3);
        j.addView(textView, hyg.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(fqd.u0(fqd.s6, bqdVar));
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(oo6.a0 ? 5 : 3);
        j.addView(textView2, hyg.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        boolean z = oo6.a0;
        addView(j, hyg.d(-1, -2.0f, 23, z ? 56.0f : 61.0f, 0.0f, z ? 61.0f : 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.checkbig);
        int u0 = fqd.u0(fqd.vi, bqdVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(u0, mode));
        addView(imageView, hyg.d(24, 24.0f, (oo6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_arrowright);
        imageView2.setColorFilter(new PorterDuffColorFilter(fqd.u0(fqd.g6, bqdVar), mode));
        if (oo6.a0) {
            imageView2.setScaleX(-1.0f);
        }
        addView(imageView2, hyg.d(24, 24.0f, (oo6.a0 ? 3 : 5) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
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
            textView.setText(oo6.M0(2131754274, null));
        }
        vg0 vg0Var = this.b;
        nn nnVar = this.d;
        if (agentprovider != null && (agentprovider.flags & 2) != 0) {
            long j = agentprovider.icon_emoji_id;
            if (j != 0) {
                nnVar.j(j, false);
                vg0Var.setImageDrawable(nnVar);
                this.h.setVisibility(!z2 ? 0 : 8);
                this.n.setVisibility(z3 ? 0 : 8);
                this.r = z4;
                invalidate();
            }
        }
        nnVar.i(null, false);
        long hashCode = str2 != null ? str2.hashCode() : 0L;
        je0 je0Var = this.c;
        je0Var.j(hashCode, str2, null, null);
        vg0Var.setImageDrawable(je0Var);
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
            canvas.drawLine(oo6.a0 ? 0.0f : an.M(61.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(61.0f) : 0), getMeasuredHeight() - 1, fqd.V0(this.a));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(60.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }
}
