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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class cp2 extends FrameLayout implements xsb {
    public final atb a;
    public final ne0 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;

    public cp2(Context context, atb atbVar) {
        super(context);
        this.a = atbVar;
        ne0 ne0Var = new ne0(context);
        this.b = ne0Var;
        ne0Var.setRoundRadius(gl.M(7.3125f));
        addView(ne0Var, vxe.d(26, 26.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, vxe.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, vxe.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        addView(linearLayout, vxe.d(-1, -2.0f, 19, 58.0f, 0.0f, 48.0f, 1.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.msg_inputarrow);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, vxe.d(24, 24.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        updateColors();
    }

    public final void a(int i, TLRPC.Chat chat) {
        if (chat == null) {
            return;
        }
        TLRPC.ChatFull N0 = fg7.s1(i).N0(chat.id);
        setTitle(bh3.t(chat));
        setSubtitle(ue6.G(N0 != null ? N0.linked_peers.size() : 0, "CommunityWithChats", new Object[0]));
        this.b.g(chat, new bc0(chat));
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.z6));
        hashSet.add(Integer.valueOf(etb.G6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable drawable = etb.R0;
        ne0 ne0Var = this.b;
        is3.a(canvas, drawable, (ne0Var.getWidth() / 2.0f) + ne0Var.getLeft(), (ne0Var.getHeight() / 2.0f) + ne0Var.getTop(), ne0Var.getHeight());
        super.dispatchDraw(canvas);
        atb atbVar = this.a;
        Paint e = atbVar != null ? atbVar.e("paintDivider") : null;
        if (e == null) {
            e = etb.j0;
        }
        canvas.drawLine(gl.M(58.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, e);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), TLObject.FLAG_30));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override // xsb
    public final void updateColors() {
        int i = etb.z6;
        atb atbVar = this.a;
        this.e.setColorFilter(etb.v0(i, atbVar));
        this.c.setTextColor(etb.v0(etb.G6, atbVar));
        this.d.setTextColor(etb.v0(i, atbVar));
    }
}
