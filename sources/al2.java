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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class al2 extends FrameLayout implements xue {
    public final ave a;
    public final vf0 b;
    public final TextView c;
    public final TextView d;
    public boolean e;
    public boolean f;
    public Drawable h;
    public ShapeDrawable n;
    public int r;

    public al2(Context context, ave aveVar) {
        super(context);
        this.a = aveVar;
        setWillNotDraw(false);
        vf0 vf0Var = new vf0(context);
        this.b = vf0Var;
        vf0Var.setRoundRadius(pm.M(8.0f));
        addView(vf0Var, f2i.d(46, 46.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        addView(linearLayout, f2i.d(-1, -1.0f, jq7.D1, 71.0f, 0.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(pm.r1("fonts/rmedium.ttf"));
        linearLayout.addView(textView, f2i.o(-1, 20));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setIncludeFontPadding(false);
        textView2.setGravity(16);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, f2i.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 18));
        updateColors();
    }

    public static String b(bvd bvdVar, String str) {
        ArrayList<avd> arrayList = bvdVar.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            avd avdVar = arrayList.get(i);
            i++;
            avd avdVar2 = avdVar;
            if (TextUtils.equals(avdVar2.trait_type, str)) {
                return avdVar2.value;
            }
        }
        return null;
    }

    public static vo5 c(bvd bvdVar, boolean z) {
        scd scdVar;
        if ((!z || (scdVar = bvdVar.image_small) == null) && (scdVar = bvdVar.image) == null) {
            scdVar = bvdVar.image_small;
        }
        if (scdVar == null) {
            return null;
        }
        return vo5.p(k6g.c(scdVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGrid(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        FrameLayout.LayoutParams d = z ? f2i.d(-1, -1.0f, jq7.D1, 3.33f, 4.0f, 3.33f, 4.0f) : f2i.d(46, 46.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f);
        vf0 vf0Var = this.b;
        vf0Var.setLayoutParams(d);
        vf0Var.setRoundRadius(pm.M(z ? 11.0f : 8.0f));
        ((View) this.c.getParent()).setVisibility(z ? 8 : 0);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.t6));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int u0;
        super.onDraw(canvas);
        if (this.h != null && this.n != null && (u0 = eve.u0(eve.s6, this.a)) != this.r) {
            this.r = u0;
            this.h.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            eve.B1(eve.q1(0.1f, u0), this.n);
            vf0 vf0Var = this.b;
            if (vf0Var != null) {
                vf0Var.invalidate();
            }
        }
        if (this.e) {
            canvas.drawRect(md6.a0 ? 0.0f : pm.M(71.0f), getHeight() - 1, getWidth() - (md6.a0 ? pm.M(71.0f) : 0), getHeight(), eve.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(!this.f ? pm.M(58.0f) : View.MeasureSpec.getMode(i2) == 1073741824 ? View.MeasureSpec.getSize(i2) : Math.max(pm.M(112.0f), cl2.g(this)), TLObject.FLAG_30));
    }

    @Override // xue
    public final void updateColors() {
        setBackgroundColor(0);
        int i = eve.A6;
        ave aveVar = this.a;
        this.c.setTextColor(eve.u0(i, aveVar));
        this.d.setTextColor(eve.u0(eve.t6, aveVar));
    }
}
