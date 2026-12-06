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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class up2 extends FrameLayout implements kvb {
    public final nvb a;
    public final gf0 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;

    public up2(Context context, nvb nvbVar) {
        super(context);
        this.a = nvbVar;
        gf0 gf0Var = new gf0(context);
        this.b = gf0Var;
        gf0Var.setRoundRadius(ul.M(7.3125f));
        addView(gf0Var, n0f.d(26, 26.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, n0f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, n0f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        addView(linearLayout, n0f.d(-1, -2.0f, 19, 58.0f, 0.0f, 48.0f, 1.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.msg_inputarrow);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, n0f.d(24, 24.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        updateColors();
    }

    public final void a(int i, TLRPC.Chat chat) {
        if (chat == null) {
            return;
        }
        TLRPC.ChatFull N0 = qh7.s1(i).N0(chat.id);
        setTitle(ai3.t(chat));
        setSubtitle(fg6.G(N0 != null ? N0.linked_peers.size() : 0, "CommunityWithChats", new Object[0]));
        this.b.g(chat, new uc0(chat));
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.G6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable drawable = svb.R0;
        gf0 gf0Var = this.b;
        it3.a(canvas, drawable, (gf0Var.getWidth() / 2.0f) + gf0Var.getLeft(), (gf0Var.getHeight() / 2.0f) + gf0Var.getTop(), gf0Var.getHeight());
        super.dispatchDraw(canvas);
        nvb nvbVar = this.a;
        Paint e = nvbVar != null ? nvbVar.e("paintDivider") : null;
        if (e == null) {
            e = svb.j0;
        }
        canvas.drawLine(ul.M(58.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, e);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(56.0f), TLObject.FLAG_30));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override // kvb
    public final void updateColors() {
        int i = svb.z6;
        nvb nvbVar = this.a;
        this.e.setColorFilter(svb.w0(i, nvbVar));
        this.c.setTextColor(svb.w0(svb.G6, nvbVar));
        this.d.setTextColor(svb.w0(i, nvbVar));
    }
}
