// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class bo2 extends FrameLayout implements zxb {
    public final cyb a;
    public final mf0 b;
    public final TextView c;
    public final TextView d;
    public boolean e;
    public boolean f;
    public Drawable h;
    public ShapeDrawable n;
    public int r;

    public bo2(Context context, cyb cybVar) {
        super(context);
        this.a = cybVar;
        setWillNotDraw(false);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(8.0f));
        addView(mf0Var, l3f.d(46, 46.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        addView(linearLayout, l3f.d(-1, -1.0f, uv7.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(bm.q1("fonts/rmedium.ttf"));
        linearLayout.addView(textView, l3f.o(-1, 20));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setIncludeFontPadding(false);
        textView2.setGravity(16);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, l3f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 18));
        updateColors();
    }

    public static String b(TL_wallet.nftItem nftitem, String str) {
        ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TL_wallet.nftAttribute nftattribute = arrayList.get(i);
            i++;
            TL_wallet.nftAttribute nftattribute2 = nftattribute;
            if (TextUtils.equals(nftattribute2.trait_type, str)) {
                return nftattribute2.value;
            }
        }
        return null;
    }

    public static vt5 c(TL_wallet.nftItem nftitem, boolean z) {
        TLRPC.WebDocument webDocument;
        if ((!z || (webDocument = nftitem.image_small) == null) && (webDocument = nftitem.image) == null) {
            webDocument = nftitem.image_small;
        }
        if (webDocument == null) {
            return null;
        }
        return vt5.p(p8d.c(webDocument));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGrid(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        FrameLayout.LayoutParams d = z ? l3f.d(-1, -1.0f, uv7.D1, 3.33f, 4.0f, 3.33f, 4.0f) : l3f.d(46, 46.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f);
        mf0 mf0Var = this.b;
        mf0Var.setLayoutParams(d);
        mf0Var.setRoundRadius(bm.M(z ? 11.0f : 8.0f));
        ((View) this.c.getParent()).setVisibility(z ? 8 : 0);
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.t6));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int u0;
        super.onDraw(canvas);
        if (this.h != null && this.n != null && (u0 = gyb.u0(gyb.s6, this.a)) != this.r) {
            this.r = u0;
            this.h.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            gyb.A1(gyb.p1(0.1f, u0), this.n);
            mf0 mf0Var = this.b;
            if (mf0Var != null) {
                mf0Var.invalidate();
            }
        }
        if (this.e) {
            canvas.drawRect(ki6.a0 ? 0.0f : bm.M(71.0f), getHeight() - 1, getWidth() - (ki6.a0 ? bm.M(71.0f) : 0), getHeight(), gyb.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(this.f ? 112.0f : 58.0f), TLObject.FLAG_30));
    }

    @Override // zxb
    public final void updateColors() {
        setBackgroundColor(0);
        int i = gyb.A6;
        cyb cybVar = this.a;
        this.c.setTextColor(gyb.u0(i, cybVar));
        this.d.setTextColor(gyb.u0(gyb.t6, cybVar));
    }
}
