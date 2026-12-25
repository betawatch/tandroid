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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class j71 extends FrameLayout {
    public final q4b a;
    public final f8b b;
    public final q4b c;
    public final z6c d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public j71(Context context, z6c z6cVar) {
        super(context);
        this.d = z6cVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setPadding(cn.M(9.0f), cn.M(9.0f), cn.M(9.0f), cn.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = cn.M(36.0f);
        int i = d7c.xi;
        ShapeDrawable I = d7c.I(M, d7c.v0(null, i, false));
        b8c M2 = f8c.M(i);
        imageView.setBackground(I);
        f8c.j(imageView, I, M2, null, null);
        imageView.setOnClickListener(new j1(this, (byte) 28));
        addView(imageView, eff.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        q4b q4bVar = new q4b(context);
        this.a = q4bVar;
        q4bVar.setTextSize(15);
        f8c.W(q4bVar, d7c.A6, null);
        q4bVar.setGravity(uo6.a0 ? 5 : 3);
        addView(q4bVar, eff.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        q4b q4bVar2 = new q4b(context);
        this.c = q4bVar2;
        q4bVar2.setTextSize(14);
        int i2 = d7c.t6;
        f8c.W(q4bVar2, i2, null);
        q4bVar2.setGravity(uo6.a0 ? 3 : 5);
        addView(q4bVar2, eff.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        f8b f8bVar = new f8b(context);
        this.b = f8bVar;
        f8bVar.setTextSize(1, 13.0f);
        f8bVar.setMaxLines(1);
        f8bVar.setEllipsize(TextUtils.TruncateAt.END);
        f8c.X(f8bVar, i2, z6cVar);
        f8bVar.setGravity(uo6.a0 ? 5 : 3);
        f8bVar.r = false;
        f8bVar.setUseAlphaForEmoji(false);
        v28.i(f8bVar);
        addView(f8bVar, eff.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = d7c.V0(this.d);
            if (V0 == null) {
                V0 = d7c.h0;
            }
            canvas.drawRect(cn.M(uo6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - cn.M(uo6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = uo6.a0;
        q4b q4bVar = this.c;
        q4b q4bVar2 = this.a;
        if (z2) {
            q4bVar2.setPadding(q4bVar.getTextWidth(), 0, 0, 0);
        } else {
            q4bVar2.setPadding(0, 0, q4bVar.getTextWidth(), 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }
}
