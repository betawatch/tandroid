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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class iq2 extends FrameLayout implements h0c {
    public final k0c a;
    public final mf0 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;

    public iq2(Context context, k0c k0cVar) {
        super(context);
        this.a = k0cVar;
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(7.3125f));
        addView(mf0Var, n6f.d(26, 26.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, n6f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, n6f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        addView(linearLayout, n6f.d(-1, -2.0f, 19, 58.0f, 0.0f, 48.0f, 1.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.msg_inputarrow);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, n6f.d(24, 24.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        updateColors();
    }

    public final void a(int i, TLRPC.Chat chat) {
        if (chat == null) {
            return;
        }
        TLRPC.ChatFull N0 = pk7.u1(i).N0(chat.id);
        setTitle(qi3.t(chat));
        setSubtitle(wi6.G(N0 != null ? N0.linked_peers.size() : 0, "CommunityWithChats", new Object[0]));
        this.b.g(chat, new ad0(chat));
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.A6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable drawable = p0c.P0;
        mf0 mf0Var = this.b;
        eu3.a(canvas, drawable, (mf0Var.getWidth() / 2.0f) + mf0Var.getLeft(), (mf0Var.getHeight() / 2.0f) + mf0Var.getTop(), mf0Var.getHeight());
        super.dispatchDraw(canvas);
        k0c k0cVar = this.a;
        Paint c = k0cVar != null ? k0cVar.c("paintDivider") : null;
        if (c == null) {
            c = p0c.h0;
        }
        canvas.drawLine(bm.M(58.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, c);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), TLObject.FLAG_30));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override // h0c
    public final void updateColors() {
        int i = p0c.t6;
        k0c k0cVar = this.a;
        this.e.setColorFilter(p0c.u0(i, k0cVar));
        this.c.setTextColor(p0c.u0(p0c.A6, k0cVar));
        this.d.setTextColor(p0c.u0(i, k0cVar));
    }
}
