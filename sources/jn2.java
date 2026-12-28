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
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class jn2 extends FrameLayout implements tie {
    public final wie a;
    public final cg0 b;
    public final TextView c;
    public final TextView d;
    public boolean e;
    public boolean f;
    public Drawable h;
    public ShapeDrawable n;
    public int r;

    public jn2(Context context, wie wieVar) {
        super(context);
        this.a = wieVar;
        setWillNotDraw(false);
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(8.0f));
        addView(cg0Var, nqh.d(46, 46.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        addView(linearLayout, nqh.d(-1, -1.0f, yv7.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(nm.r1("fonts/rmedium.ttf"));
        linearLayout.addView(textView, nqh.o(-1, 20));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setIncludeFontPadding(false);
        textView2.setGravity(16);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, nqh.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 18));
        updateColors();
    }

    public static String b(TL_wallet.nftItem nftitem, String str) {
        ArrayList<djd> arrayList = nftitem.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            djd djdVar = arrayList.get(i);
            i++;
            djd djdVar2 = djdVar;
            if (TextUtils.equals(djdVar2.trait_type, str)) {
                return djdVar2.value;
            }
        }
        return null;
    }

    public static yt5 c(TL_wallet.nftItem nftitem, boolean z) {
        f2d f2dVar;
        if ((!z || (f2dVar = nftitem.image_small) == null) && (f2dVar = nftitem.image) == null) {
            f2dVar = nftitem.image_small;
        }
        if (f2dVar == null) {
            return null;
        }
        return yt5.p(zuf.c(f2dVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGrid(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        FrameLayout.LayoutParams d = z ? nqh.d(-1, -1.0f, yv7.D1, 3.33f, 4.0f, 3.33f, 4.0f) : nqh.d(46, 46.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f);
        cg0 cg0Var = this.b;
        cg0Var.setLayoutParams(d);
        cg0Var.setRoundRadius(nm.M(z ? 11.0f : 8.0f));
        ((View) this.c.getParent()).setVisibility(z ? 8 : 0);
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.t6));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int u0;
        super.onDraw(canvas);
        if (this.h != null && this.n != null && (u0 = aje.u0(aje.s6, this.a)) != this.r) {
            this.r = u0;
            this.h.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            aje.B1(aje.q1(0.1f, u0), this.n);
            cg0 cg0Var = this.b;
            if (cg0Var != null) {
                cg0Var.invalidate();
            }
        }
        if (this.e) {
            canvas.drawRect(ki6.a0 ? 0.0f : nm.M(71.0f), getHeight() - 1, getWidth() - (ki6.a0 ? nm.M(71.0f) : 0), getHeight(), aje.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(!this.f ? nm.M(58.0f) : View.MeasureSpec.getMode(i2) == 1073741824 ? View.MeasureSpec.getSize(i2) : Math.max(nm.M(112.0f), ln2.g(this)), TLObject.FLAG_30));
    }

    @Override // tie
    public final void updateColors() {
        setBackgroundColor(0);
        int i = aje.A6;
        wie wieVar = this.a;
        this.c.setTextColor(aje.u0(i, wieVar));
        this.d.setTextColor(aje.u0(aje.t6, wieVar));
    }
}
