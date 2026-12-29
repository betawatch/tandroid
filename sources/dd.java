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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dd extends FrameLayout {
    public final ule a;
    public final cg0 b;
    public final sd0 c;
    public final an d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final ImageView n;
    public boolean r;

    public dd(int i, ule uleVar, Context context) {
        super(context);
        sd0 sd0Var = new sd0((ule) null);
        this.c = sd0Var;
        this.a = uleVar;
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(8.0f));
        sd0Var.r = nm.M(8.0f);
        addView(cg0Var, euh.d(28, 28.0f, (fj6.a0 ? 5 : 3) | 16, 15.0f, 0.0f, 15.0f, 0.0f));
        an anVar = new an(nm.M(28.0f), 7, cg0Var, false);
        this.d = anVar;
        anVar.y = Integer.valueOf(i);
        LinearLayout j = y69.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(yle.u0(yle.A6, uleVar));
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity(fj6.a0 ? 5 : 3);
        j.addView(textView, euh.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(yle.u0(yle.s6, uleVar));
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(fj6.a0 ? 5 : 3);
        j.addView(textView2, euh.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        boolean z = fj6.a0;
        addView(j, euh.d(-1, -2.0f, 23, z ? 56.0f : 61.0f, 0.0f, z ? 61.0f : 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.checkbig);
        int u0 = yle.u0(yle.vi, uleVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(u0, mode));
        addView(imageView, euh.d(24, 24.0f, (fj6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_arrowright);
        imageView2.setColorFilter(new PorterDuffColorFilter(yle.u0(yle.g6, uleVar), mode));
        if (fj6.a0) {
            imageView2.setScaleX(-1.0f);
        }
        addView(imageView2, euh.d(24, 24.0f, (fj6.a0 ? 3 : 5) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
        setWillNotDraw(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(t7d t7dVar, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        if (t7dVar != null) {
            str = t7dVar.title;
        }
        String str2 = str;
        this.e.setText(str2);
        TextView textView = this.f;
        if (t7dVar == null) {
            textView.setText("");
        } else if (z || !t7dVar.models_searchable) {
            textView.setText(t7dVar.vendor);
        } else {
            textView.setText(fj6.M0(2131754274, null));
        }
        cg0 cg0Var = this.b;
        an anVar = this.d;
        if (t7dVar != null) {
            long j = t7dVar.icon_emoji_id;
            if (j != 0) {
                anVar.j(j, false);
                cg0Var.setImageDrawable(anVar);
                this.h.setVisibility(!z2 ? 0 : 8);
                this.n.setVisibility(z3 ? 0 : 8);
                this.r = z4;
                invalidate();
            }
        }
        anVar.i(null, false);
        long hashCode = str2 != null ? str2.hashCode() : 0L;
        sd0 sd0Var = this.c;
        sd0Var.j(hashCode, str2, null, null);
        cg0Var.setImageDrawable(sd0Var);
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
            canvas.drawLine(fj6.a0 ? 0.0f : nm.M(61.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(61.0f) : 0), getMeasuredHeight() - 1, yle.V0(this.a));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(60.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }
}
