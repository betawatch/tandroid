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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fd extends FrameLayout {
    public final ave a;
    public final vf0 b;
    public final md0 c;
    public final cn d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final ImageView n;
    public boolean r;

    public fd(int i, ave aveVar, Context context) {
        super(context);
        md0 md0Var = new md0((ave) null);
        this.c = md0Var;
        this.a = aveVar;
        vf0 vf0Var = new vf0(context);
        this.b = vf0Var;
        vf0Var.setRoundRadius(pm.M(8.0f));
        md0Var.r = pm.M(8.0f);
        addView(vf0Var, f2i.d(28, 28.0f, (md6.a0 ? 5 : 3) | 16, 15.0f, 0.0f, 15.0f, 0.0f));
        cn cnVar = new cn(pm.M(28.0f), 7, vf0Var, false);
        this.d = cnVar;
        cnVar.y = Integer.valueOf(i);
        LinearLayout j = s98.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(eve.u0(eve.A6, aveVar));
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity(md6.a0 ? 5 : 3);
        j.addView(textView, f2i.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(eve.u0(eve.s6, aveVar));
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(md6.a0 ? 5 : 3);
        j.addView(textView2, f2i.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        boolean z = md6.a0;
        addView(j, f2i.d(-1, -2.0f, 23, z ? 56.0f : 61.0f, 0.0f, z ? 61.0f : 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.checkbig);
        int u0 = eve.u0(eve.vi, aveVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(u0, mode));
        addView(imageView, f2i.d(24, 24.0f, (md6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_arrowright);
        imageView2.setColorFilter(new PorterDuffColorFilter(eve.u0(eve.g6, aveVar), mode));
        if (md6.a0) {
            imageView2.setScaleX(-1.0f);
        }
        addView(imageView2, f2i.d(24, 24.0f, (md6.a0 ? 3 : 5) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
        setWillNotDraw(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(yfd yfdVar, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        if (yfdVar != null) {
            str = yfdVar.title;
        }
        String str2 = str;
        this.e.setText(str2);
        TextView textView = this.f;
        if (yfdVar == null) {
            textView.setText("");
        } else if (z || !yfdVar.models_searchable) {
            textView.setText(yfdVar.vendor);
        } else {
            textView.setText(md6.M0(2131754274, null));
        }
        vf0 vf0Var = this.b;
        cn cnVar = this.d;
        if (yfdVar != null) {
            long j = yfdVar.icon_emoji_id;
            if (j != 0) {
                cnVar.j(j, false);
                vf0Var.setImageDrawable(cnVar);
                this.h.setVisibility(!z2 ? 0 : 8);
                this.n.setVisibility(z3 ? 0 : 8);
                this.r = z4;
                invalidate();
            }
        }
        cnVar.h(null, false);
        long hashCode = str2 != null ? str2.hashCode() : 0L;
        md0 md0Var = this.c;
        md0Var.j(hashCode, str2, null, null);
        vf0Var.setImageDrawable(md0Var);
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
            canvas.drawLine(md6.a0 ? 0.0f : pm.M(61.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? pm.M(61.0f) : 0), getMeasuredHeight() - 1, eve.V0(this.a));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(60.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }
}
