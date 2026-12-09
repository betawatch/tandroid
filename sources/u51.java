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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class u51 extends FrameLayout {
    public final qua a;
    public final dya b;
    public final qua c;
    public final iwb d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public u51(Context context, iwb iwbVar) {
        super(context);
        this.d = iwbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setPadding(bm.M(9.0f), bm.M(9.0f), bm.M(9.0f), bm.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = bm.M(36.0f);
        int i = nwb.Di;
        ShapeDrawable K = nwb.K(M, nwb.x0(null, i, false));
        hxb M2 = lxb.M(i);
        imageView.setBackground(K);
        lxb.j(imageView, K, M2, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 27));
        addView(imageView, k1f.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        qua quaVar = new qua(context);
        this.a = quaVar;
        quaVar.setTextSize(15);
        lxb.W(quaVar, nwb.G6, null);
        quaVar.setGravity(kh6.a0 ? 5 : 3);
        addView(quaVar, k1f.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        qua quaVar2 = new qua(context);
        this.c = quaVar2;
        quaVar2.setTextSize(14);
        int i2 = nwb.z6;
        lxb.W(quaVar2, i2, null);
        quaVar2.setGravity(kh6.a0 ? 3 : 5);
        addView(quaVar2, k1f.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        dya dyaVar = new dya(context);
        this.b = dyaVar;
        dyaVar.setTextSize(1, 13.0f);
        dyaVar.setMaxLines(1);
        dyaVar.setEllipsize(TextUtils.TruncateAt.END);
        lxb.X(dyaVar, i2, iwbVar);
        dyaVar.setGravity(kh6.a0 ? 5 : 3);
        dyaVar.r = false;
        dyaVar.setUseAlphaForEmoji(false);
        dv7.i(dyaVar);
        addView(dyaVar, k1f.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = nwb.V0("paintDivider", this.d);
            if (V0 == null) {
                V0 = nwb.j0;
            }
            canvas.drawRect(bm.M(kh6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - bm.M(kh6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = kh6.a0;
        qua quaVar = this.c;
        qua quaVar2 = this.a;
        if (z2) {
            quaVar2.setPadding(quaVar.getTextWidth(), 0, 0, 0);
        } else {
            quaVar2.setPadding(0, 0, quaVar.getTextWidth(), 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }
}
