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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pp2 extends FrameLayout implements otb {
    public final rtb a;
    public final af0 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;

    public pp2(Context context, rtb rtbVar) {
        super(context);
        this.a = rtbVar;
        af0 af0Var = new af0(context);
        this.b = af0Var;
        af0Var.setRoundRadius(ol.M(7.3125f));
        addView(af0Var, sye.d(26, 26.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, sye.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, sye.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        addView(linearLayout, sye.d(-1, -2.0f, 19, 58.0f, 0.0f, 48.0f, 1.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.msg_inputarrow);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, sye.d(24, 24.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        updateColors();
    }

    public final void a(int i, TLRPC.Chat chat) {
        if (chat == null) {
            return;
        }
        TLRPC.ChatFull N0 = yg7.s1(i).N0(chat.id);
        setTitle(uh3.t(chat));
        setSubtitle(of6.G(N0 != null ? N0.linked_peers.size() : 0, "CommunityWithChats", new Object[0]));
        this.b.g(chat, new oc0(chat));
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.G6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable drawable = wtb.R0;
        af0 af0Var = this.b;
        ct3.a(canvas, drawable, (af0Var.getWidth() / 2.0f) + af0Var.getLeft(), (af0Var.getHeight() / 2.0f) + af0Var.getTop(), af0Var.getHeight());
        super.dispatchDraw(canvas);
        rtb rtbVar = this.a;
        Paint e = rtbVar != null ? rtbVar.e("paintDivider") : null;
        if (e == null) {
            e = wtb.j0;
        }
        canvas.drawLine(ol.M(58.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, e);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(56.0f), TLObject.FLAG_30));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override // otb
    public final void updateColors() {
        int i = wtb.z6;
        rtb rtbVar = this.a;
        this.e.setColorFilter(wtb.v0(i, rtbVar));
        this.c.setTextColor(wtb.v0(wtb.G6, rtbVar));
        this.d.setTextColor(wtb.v0(i, rtbVar));
    }
}
