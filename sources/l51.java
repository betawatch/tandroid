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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l51 extends FrameLayout {
    public final nka a;
    public final coa b;
    public final nka c;
    public final ave d;
    public boolean e;
    public cib f;

    public l51(Context context, ave aveVar) {
        super(context);
        this.d = aveVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setPadding(pm.M(9.0f), pm.M(9.0f), pm.M(9.0f), pm.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = pm.M(36.0f);
        int i = eve.xi;
        ShapeDrawable I = eve.I(M, eve.v0(null, i, false));
        bwe M2 = fwe.M(i);
        imageView.setBackground(I);
        fwe.j(imageView, I, M2, null, null);
        imageView.setOnClickListener(new j1(this, (byte) 28));
        addView(imageView, f2i.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        nka nkaVar = new nka(context);
        this.a = nkaVar;
        nkaVar.setTextSize(15);
        fwe.W(nkaVar, eve.A6, null);
        nkaVar.setGravity(md6.a0 ? 5 : 3);
        addView(nkaVar, f2i.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        nka nkaVar2 = new nka(context);
        this.c = nkaVar2;
        nkaVar2.setTextSize(14);
        int i2 = eve.t6;
        fwe.W(nkaVar2, i2, null);
        nkaVar2.setGravity(md6.a0 ? 3 : 5);
        addView(nkaVar2, f2i.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        coa coaVar = new coa(context);
        this.b = coaVar;
        coaVar.setTextSize(1, 13.0f);
        coaVar.setMaxLines(1);
        coaVar.setEllipsize(TextUtils.TruncateAt.END);
        fwe.X(coaVar, i2, aveVar);
        coaVar.setGravity(md6.a0 ? 5 : 3);
        coaVar.r = false;
        coaVar.setUseAlphaForEmoji(false);
        jq7.i(coaVar);
        addView(coaVar, f2i.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = eve.V0(this.d);
            if (V0 == null) {
                V0 = eve.h0;
            }
            canvas.drawRect(pm.M(md6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - pm.M(md6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = md6.a0;
        nka nkaVar = this.c;
        nka nkaVar2 = this.a;
        if (z2) {
            nkaVar2.setPadding(nkaVar.getTextWidth(), 0, 0, 0);
        } else {
            nkaVar2.setPadding(0, 0, nkaVar.getTextWidth(), 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }
}
