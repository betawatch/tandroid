// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class p51 extends FrameLayout {
    public final tta a;
    public final hxa b;
    public final tta c;
    public final nvb d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public p51(Context context, nvb nvbVar) {
        super(context);
        this.d = nvbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setPadding(ul.M(9.0f), ul.M(9.0f), ul.M(9.0f), ul.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = ul.M(36.0f);
        int i = svb.Di;
        ShapeDrawable K = svb.K(M, svb.x0(null, i, false));
        mwb M2 = qwb.M(i);
        imageView.setBackground(K);
        qwb.j(imageView, K, M2, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 26));
        addView(imageView, n0f.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        tta ttaVar = new tta(context);
        this.a = ttaVar;
        ttaVar.setTextSize(15);
        qwb.W(ttaVar, svb.G6, null);
        ttaVar.setGravity(fg6.a0 ? 5 : 3);
        addView(ttaVar, n0f.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        tta ttaVar2 = new tta(context);
        this.c = ttaVar2;
        ttaVar2.setTextSize(14);
        int i2 = svb.z6;
        qwb.W(ttaVar2, i2, null);
        ttaVar2.setGravity(fg6.a0 ? 3 : 5);
        addView(ttaVar2, n0f.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        hxa hxaVar = new hxa(context);
        this.b = hxaVar;
        hxaVar.setTextSize(1, 13.0f);
        hxaVar.setMaxLines(1);
        hxaVar.setEllipsize(TextUtils.TruncateAt.END);
        qwb.X(hxaVar, i2, nvbVar);
        hxaVar.setGravity(fg6.a0 ? 5 : 3);
        hxaVar.r = false;
        hxaVar.setUseAlphaForEmoji(false);
        yt7.i(hxaVar);
        addView(hxaVar, n0f.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = svb.V0("paintDivider", this.d);
            if (V0 == null) {
                V0 = svb.j0;
            }
            canvas.drawRect(ul.M(fg6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - ul.M(fg6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = fg6.a0;
        tta ttaVar = this.c;
        tta ttaVar2 = this.a;
        if (z2) {
            ttaVar2.setPadding(ttaVar.getTextWidth(), 0, 0, 0);
        } else {
            ttaVar2.setPadding(0, 0, ttaVar.getTextWidth(), 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(56.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }
}
