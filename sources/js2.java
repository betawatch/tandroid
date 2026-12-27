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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class js2 extends FrameLayout implements ypd {
    public final bqd a;
    public final vg0 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;

    public js2(Context context, bqd bqdVar) {
        super(context);
        this.a = bqdVar;
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.setRoundRadius(an.M(7.3125f));
        addView(vg0Var, hyg.d(26, 26.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, hyg.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, hyg.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        addView(linearLayout, hyg.d(-1, -2.0f, 19, 58.0f, 0.0f, 48.0f, 1.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.msg_inputarrow);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, hyg.d(24, 24.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        updateColors();
    }

    public final void a(int i, TLRPC.Chat chat) {
        if (chat == null) {
            return;
        }
        TLRPC.ChatFull P0 = wp7.w1(i).P0(chat.id);
        setTitle(cm3.t(chat));
        setSubtitle(oo6.G(P0 != null ? P0.linked_peers.size() : 0, "CommunityWithChats", new Object[0]));
        this.b.g(chat, new je0(chat));
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.A6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable drawable = fqd.P0;
        vg0 vg0Var = this.b;
        rx3.a(canvas, drawable, (vg0Var.getWidth() / 2.0f) + vg0Var.getLeft(), (vg0Var.getHeight() / 2.0f) + vg0Var.getTop(), vg0Var.getHeight());
        super.dispatchDraw(canvas);
        bqd bqdVar = this.a;
        Paint c = bqdVar != null ? bqdVar.c("paintDivider") : null;
        if (c == null) {
            c = fqd.h0;
        }
        canvas.drawLine(an.M(58.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, c);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(56.0f), TLObject.FLAG_30));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override // ypd
    public final void updateColors() {
        int i = fqd.t6;
        bqd bqdVar = this.a;
        this.e.setColorFilter(fqd.u0(i, bqdVar));
        this.c.setTextColor(fqd.u0(fqd.A6, bqdVar));
        this.d.setTextColor(fqd.u0(i, bqdVar));
    }
}
