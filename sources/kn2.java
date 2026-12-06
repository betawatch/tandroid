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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class kn2 extends FrameLayout implements kvb {
    public final nvb a;
    public final gf0 b;
    public final TextView c;
    public final TextView d;
    public boolean e;
    public boolean f;
    public Drawable h;
    public ShapeDrawable n;
    public int r;

    public kn2(Context context, nvb nvbVar) {
        super(context);
        this.a = nvbVar;
        setWillNotDraw(false);
        gf0 gf0Var = new gf0(context);
        this.b = gf0Var;
        gf0Var.setRoundRadius(ul.M(8.0f));
        addView(gf0Var, n0f.d(46, 46.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        addView(linearLayout, n0f.d(-1, -1.0f, yt7.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(ul.p1("fonts/rmedium.ttf"));
        linearLayout.addView(textView, n0f.o(-1, 20));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setIncludeFontPadding(false);
        textView2.setGravity(16);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, n0f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 18));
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

    public static sr5 c(TL_wallet.nftItem nftitem, boolean z) {
        TLRPC.WebDocument webDocument;
        if ((!z || (webDocument = nftitem.image_small) == null) && (webDocument = nftitem.image) == null) {
            webDocument = nftitem.image_small;
        }
        if (webDocument == null) {
            return null;
        }
        return sr5.p(x5d.c(webDocument));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGrid(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        FrameLayout.LayoutParams d = z ? n0f.d(-1, -1.0f, yt7.D1, 3.33f, 4.0f, 3.33f, 4.0f) : n0f.d(46, 46.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f);
        gf0 gf0Var = this.b;
        gf0Var.setLayoutParams(d);
        gf0Var.setRoundRadius(ul.M(z ? 11.0f : 8.0f));
        ((View) this.c.getParent()).setVisibility(z ? 8 : 0);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.z6));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int w0;
        super.onDraw(canvas);
        if (this.h != null && this.n != null && (w0 = svb.w0(svb.y6, this.a)) != this.r) {
            this.r = w0;
            this.h.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            svb.C1(svb.r1(0.1f, w0), this.n);
            gf0 gf0Var = this.b;
            if (gf0Var != null) {
                gf0Var.invalidate();
            }
        }
        if (this.e) {
            canvas.drawRect(fg6.a0 ? 0.0f : ul.M(71.0f), getHeight() - 1, getWidth() - (fg6.a0 ? ul.M(71.0f) : 0), getHeight(), svb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(this.f ? 112.0f : 58.0f), TLObject.FLAG_30));
    }

    @Override // kvb
    public final void updateColors() {
        setBackgroundColor(0);
        int i = svb.G6;
        nvb nvbVar = this.a;
        this.c.setTextColor(svb.w0(i, nvbVar));
        this.d.setTextColor(svb.w0(svb.z6, nvbVar));
    }
}
