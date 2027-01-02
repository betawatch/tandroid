// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mn2 extends FrameLayout implements xue {
    public final ave a;
    public final vf0 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;

    public mn2(Context context, ave aveVar) {
        super(context);
        this.a = aveVar;
        vf0 vf0Var = new vf0(context);
        this.b = vf0Var;
        vf0Var.setRoundRadius(pm.M(7.3125f));
        addView(vf0Var, f2i.d(26, 26.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, f2i.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, f2i.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        addView(linearLayout, f2i.d(-1, -2.0f, 19, 58.0f, 0.0f, 48.0f, 1.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.msg_inputarrow);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, f2i.d(24, 24.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        updateColors();
    }

    public final void a(int i, jlb jlbVar) {
        if (jlbVar == null) {
            return;
        }
        nlb P0 = rd7.w1(i).P0(jlbVar.id);
        setTitle(pth.t(jlbVar));
        setSubtitle(md6.G(P0 != null ? P0.linked_peers.size() : 0, "CommunityWithChats", new Object[0]));
        this.b.h(jlbVar, new md0(jlbVar));
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.A6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable drawable = eve.P0;
        vf0 vf0Var = this.b;
        sr3.a(canvas, drawable, (vf0Var.getWidth() / 2.0f) + vf0Var.getLeft(), (vf0Var.getHeight() / 2.0f) + vf0Var.getTop(), vf0Var.getHeight());
        super.dispatchDraw(canvas);
        ave aveVar = this.a;
        Paint c = aveVar != null ? aveVar.c("paintDivider") : null;
        if (c == null) {
            c = eve.h0;
        }
        canvas.drawLine(pm.M(58.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, c);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), TLObject.FLAG_30));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override // xue
    public final void updateColors() {
        int i = eve.t6;
        ave aveVar = this.a;
        this.e.setColorFilter(eve.u0(i, aveVar));
        this.c.setTextColor(eve.u0(eve.A6, aveVar));
        this.d.setTextColor(eve.u0(i, aveVar));
    }
}
