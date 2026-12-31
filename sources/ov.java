// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.Layout;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ov extends FrameLayout implements zse, tue {
    public AnimatorSet H;
    public final boolean I;
    public ikc J;
    public int a;
    public final gm5 b;
    public final iy c;
    public final ex2 d;
    public final TextView e;
    public final ImageView f;
    public byte h;
    public gx n;
    public int r;
    public final int s;
    public final int w;
    public int x;
    public final Paint y;

    /* JADX WARN: Multi-variable type inference failed */
    public ov(Context context, gm5 gm5Var, iy iyVar, int i) {
        super(context);
        this.s = pm.M(18.0f);
        this.w = pm.M(11.0f);
        this.b = gm5Var;
        this.c = iyVar;
        setWillNotDraw(false);
        this.y = new Paint();
        this.I = i;
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setText(rf6.M0(2131752328, null));
        textView.setGravity(19);
        addView(textView, g2i.e(-2, 39, 53));
        textView.setOnClickListener(new s(this, gm5Var, (byte) 18));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.list_check);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, g2i.e(39, 39, 53));
        ex2 ex2Var = new ex2(context, 0);
        this.d = ex2Var;
        addView(ex2Var, g2i.e(39, 39, 53));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, boolean z) {
        AnimatorSet animatorSet = this.H;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.h = i;
        ImageView imageView = this.f;
        ex2 ex2Var = this.d;
        TextView textView = this.e;
        if (!z) {
            textView.setAlpha(i == 0 ? 1.0f : 0.0f);
            textView.setScaleX(i == 0 ? 1.0f : 0.1f);
            textView.setScaleY(i == 0 ? 1.0f : 0.1f);
            ex2Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ex2Var.setScaleX(i == 1 ? 1.0f : 0.1f);
            ex2Var.setScaleY(i == 1 ? 1.0f : 0.1f);
            imageView.setAlpha(i == 2 ? 1.0f : 0.0f);
            imageView.setScaleX(i == 2 ? 1.0f : 0.1f);
            imageView.setScaleY(i == 2 ? 1.0f : 0.1f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.H = animatorSet2;
        float[] fArr = {i == 0 ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, fArr);
        float[] fArr2 = {i == 0 ? 1.0f : 0.1f};
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, fArr2);
        float f = i == 0 ? 1.0f : 0.1f;
        Property property3 = View.SCALE_Y;
        animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, f), ObjectAnimator.ofFloat(ex2Var, (Property<ex2, Float>) property, i == 1 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(ex2Var, (Property<ex2, Float>) property2, i == 1 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(ex2Var, (Property<ex2, Float>) property3, i == 1 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, i == 2 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, i == 2 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property3, i == 2 ? 1.0f : 0.1f));
        this.H.setDuration(150L);
        this.H.start();
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.G6));
        hashSet.add(Integer.valueOf(ave.D6));
        hashSet.add(Integer.valueOf(ave.s6));
    }

    @Override // zse
    public final void f(ArrayList arrayList) {
        gx gxVar = this.n;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.n;
        if (gxVar != null) {
            gxVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.n;
        if (gxVar != null) {
            gxVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.J != null) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), pm.M(39.0f), this.y);
            gx gxVar = this.n;
            if (gxVar == null || gxVar.d.getLineCount() <= 0) {
                return;
            }
            canvas.save();
            int i = this.w;
            int i2 = this.s;
            iy iyVar = this.c;
            if (iyVar == null || !iyVar.K) {
                canvas.translate(i2, i);
            } else {
                canvas.translate((getMeasuredWidth() - this.n.d.getLineWidth(0)) - i2, i);
            }
            if (!this.I) {
                l.s(this.b, canvas, this, 0);
            }
            this.n.d(canvas, this);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        gx gxVar = this.n;
        if (gxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.f(2131754900, l.g(this.b, this.c, gxVar)));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f.layout(((this.r / 2) + this.x) - pm.M(19.0f), 0, pm.M(20.0f) + (this.r / 2) + this.x, pm.M(39.0f));
        this.d.layout(((this.r / 2) + this.x) - pm.M(19.0f), 0, pm.M(20.0f) + (this.r / 2) + this.x, pm.M(39.0f));
        int i5 = this.x;
        TextView textView = this.e;
        textView.layout(i5, 0, textView.getMeasuredWidth() + i5, textView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        setMeasuredDimension(size, pm.M(48.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(pm.M(39.0f), TLObject.FLAG_30);
        TextView textView = this.e;
        textView.measure(makeMeasureSpec, makeMeasureSpec2);
        this.r = textView.getMeasuredWidth();
        this.d.measure(View.MeasureSpec.makeMeasureSpec(pm.M(39.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(39.0f), TLObject.FLAG_30));
        this.f.measure(View.MeasureSpec.makeMeasureSpec(pm.M(39.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(39.0f), TLObject.FLAG_30));
        ikc ikcVar = this.J;
        if (ikcVar != null) {
            String str = ikcVar.channel.title;
            int M = (size - pm.M(52.0f)) - this.r;
            ikc ikcVar2 = this.J;
            Layout.Alignment[] alignmentArr = o3b.a;
            this.n = l.n(this.b, this, str, null, M, this.w, ikcVar2, alignmentArr.length >= 5 ? alignmentArr[3] : Layout.Alignment.ALIGN_NORMAL, 1, this.c);
            int i3 = this.s;
            iy iyVar = this.c;
            if (iyVar == null || !iyVar.K) {
                this.x = (getMeasuredWidth() - i3) - this.r;
            } else {
                this.x = i3;
            }
            gx gxVar = this.n;
            if (gxVar != null) {
                gxVar.s = i3;
                gxVar.w = this.w;
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.I) {
            return super.onTouchEvent(motionEvent);
        }
        return l.i(this.b, this.c, motionEvent, this, this.n, this.s, this.w) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(ikc ikcVar) {
        ov ovVar;
        this.J = ikcVar;
        boolean z = this.I;
        ImageView imageView = this.f;
        Paint paint = this.y;
        TextView textView = this.e;
        gm5 gm5Var = this.b;
        if (z) {
            textView.setTextColor(-1);
            paint.setColor(2130706432);
            imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        } else {
            int i = ave.G6;
            l lVar = (l) gm5Var;
            lVar.getClass();
            int v0 = ave.v0(null, i, false);
            int red = Color.red(v0);
            int green = Color.green(v0);
            int blue = Color.blue(v0);
            lVar.getClass();
            textView.setTextColor(ave.v0(null, ave.D6, false));
            paint.setColor(Color.argb(34, red, green, blue));
            lVar.getClass();
            this.a = ave.v0(null, ave.s6, false);
            imageView.setColorFilter(new PorterDuffColorFilter(this.a, PorterDuff.Mode.MULTIPLY));
        }
        iqb O0 = gg7.w1(((l) gm5Var).b0).O0(Long.valueOf(ikcVar.channel.id));
        if (O0 == null || O0.min) {
            iqb iqbVar = ikcVar.channel;
            if (gm5Var.r || !gd2.t0(iqbVar)) {
                ovVar = this;
            } else {
                gm5Var.r = true;
                int i2 = ((l) gm5Var).b0;
                n5e n5eVar = new n5e();
                n5eVar.username = iqbVar.username;
                ovVar = this;
                ConnectionsManager.getInstance(i2).sendRequest(n5eVar, new xi((Object) gm5Var, (Object) this.c, i2, (Object) ovVar, (byte) 1));
            }
            ovVar.a(1, false);
        } else {
            gm5Var.n = O0;
            if (!O0.left || O0.kicked) {
                a(4, false);
            } else {
                a(0, false);
            }
            ovVar = this;
        }
        ovVar.requestLayout();
    }

    @Override // tue
    public final void updateColors() {
        TextView textView;
        ImageView imageView;
        Paint paint;
        try {
            if (this.I || this.J == null || this.b == null || (textView = this.e) == null || (imageView = this.f) == null || (paint = this.y) == null) {
                return;
            }
            int v0 = ave.v0(null, ave.G6, false);
            textView.setTextColor(ave.v0(null, ave.D6, false));
            paint.setColor(Color.argb(34, Color.red(v0), Color.green(v0), Color.blue(v0)));
            int v02 = ave.v0(null, ave.s6, false);
            if (v02 != this.a) {
                this.a = v02;
                imageView.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
