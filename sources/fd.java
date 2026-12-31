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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fd extends FrameLayout {
    public final wue a;
    public final wf0 b;
    public final nd0 c;
    public final cn d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final ImageView n;
    public boolean r;

    public fd(int i, wue wueVar, Context context) {
        super(context);
        nd0 nd0Var = new nd0((wue) null);
        this.c = nd0Var;
        this.a = wueVar;
        wf0 wf0Var = new wf0(context);
        this.b = wf0Var;
        wf0Var.setRoundRadius(pm.M(8.0f));
        nd0Var.r = pm.M(8.0f);
        addView(wf0Var, g2i.d(28, 28.0f, (rf6.a0 ? 5 : 3) | 16, 15.0f, 0.0f, 15.0f, 0.0f));
        cn cnVar = new cn(pm.M(28.0f), 7, wf0Var, false);
        this.d = cnVar;
        cnVar.y = Integer.valueOf(i);
        LinearLayout j = dd8.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(ave.u0(ave.A6, wueVar));
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity(rf6.a0 ? 5 : 3);
        j.addView(textView, g2i.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(ave.u0(ave.s6, wueVar));
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(rf6.a0 ? 5 : 3);
        j.addView(textView2, g2i.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        boolean z = rf6.a0;
        addView(j, g2i.d(-1, -2.0f, 23, z ? 56.0f : 61.0f, 0.0f, z ? 61.0f : 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.checkbig);
        int u0 = ave.u0(ave.vi, wueVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(u0, mode));
        addView(imageView, g2i.d(24, 24.0f, (rf6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_arrowright);
        imageView2.setColorFilter(new PorterDuffColorFilter(ave.u0(ave.g6, wueVar), mode));
        if (rf6.a0) {
            imageView2.setScaleX(-1.0f);
        }
        addView(imageView2, g2i.d(24, 24.0f, (rf6.a0 ? 3 : 5) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
        setWillNotDraw(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(vfd vfdVar, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        if (vfdVar != null) {
            str = vfdVar.title;
        }
        String str2 = str;
        this.e.setText(str2);
        TextView textView = this.f;
        if (vfdVar == null) {
            textView.setText("");
        } else if (z || !vfdVar.models_searchable) {
            textView.setText(vfdVar.vendor);
        } else {
            textView.setText(rf6.M0(2131754274, null));
        }
        wf0 wf0Var = this.b;
        cn cnVar = this.d;
        if (vfdVar != null) {
            long j = vfdVar.icon_emoji_id;
            if (j != 0) {
                cnVar.j(j, false);
                wf0Var.setImageDrawable(cnVar);
                this.h.setVisibility(!z2 ? 0 : 8);
                this.n.setVisibility(z3 ? 0 : 8);
                this.r = z4;
                invalidate();
            }
        }
        cnVar.i(null, false);
        long hashCode = str2 != null ? str2.hashCode() : 0L;
        nd0 nd0Var = this.c;
        nd0Var.j(hashCode, str2, null, null);
        wf0Var.setImageDrawable(nd0Var);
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
            canvas.drawLine(rf6.a0 ? 0.0f : pm.M(61.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(61.0f) : 0), getMeasuredHeight() - 1, ave.V0(this.a));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(60.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }
}
