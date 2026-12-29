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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nv extends FrameLayout implements xje, rle {
    public AnimatorSet H;
    public final boolean I;
    public TL_iv.pageBlockChannel J;
    public int a;
    public final mp5 b;
    public final my c;
    public final ty2 d;
    public final TextView e;
    public final ImageView f;
    public byte h;
    public kx n;
    public int r;
    public final int s;
    public final int w;
    public int x;
    public final Paint y;

    /* JADX WARN: Multi-variable type inference failed */
    public nv(Context context, mp5 mp5Var, my myVar, int i) {
        super(context);
        this.s = nm.M(18.0f);
        this.w = nm.M(11.0f);
        this.b = mp5Var;
        this.c = myVar;
        setWillNotDraw(false);
        this.y = new Paint();
        this.I = i;
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        textView.setText(fj6.M0(2131752328, null));
        textView.setGravity(19);
        addView(textView, euh.e(-2, 39, 53));
        textView.setOnClickListener(new s(this, mp5Var, (byte) 18));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.list_check);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, euh.e(39, 39, 53));
        ty2 ty2Var = new ty2(context, 0);
        this.d = ty2Var;
        addView(ty2Var, euh.e(39, 39, 53));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, boolean z) {
        AnimatorSet animatorSet = this.H;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.h = i;
        ImageView imageView = this.f;
        ty2 ty2Var = this.d;
        TextView textView = this.e;
        if (!z) {
            textView.setAlpha(i == 0 ? 1.0f : 0.0f);
            textView.setScaleX(i == 0 ? 1.0f : 0.1f);
            textView.setScaleY(i == 0 ? 1.0f : 0.1f);
            ty2Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ty2Var.setScaleX(i == 1 ? 1.0f : 0.1f);
            ty2Var.setScaleY(i == 1 ? 1.0f : 0.1f);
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
        animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, f), ObjectAnimator.ofFloat(ty2Var, (Property<ty2, Float>) property, i == 1 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(ty2Var, (Property<ty2, Float>) property2, i == 1 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(ty2Var, (Property<ty2, Float>) property3, i == 1 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, i == 2 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, i == 2 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property3, i == 2 ? 1.0f : 0.1f));
        this.H.setDuration(150L);
        this.H.start();
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.G6));
        hashSet.add(Integer.valueOf(yle.D6));
        hashSet.add(Integer.valueOf(yle.s6));
    }

    @Override // xje
    public final void h(ArrayList arrayList) {
        kx kxVar = this.n;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.n;
        if (kxVar != null) {
            kxVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.n;
        if (kxVar != null) {
            kxVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.J != null) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), nm.M(39.0f), this.y);
            kx kxVar = this.n;
            if (kxVar == null || kxVar.d.getLineCount() <= 0) {
                return;
            }
            canvas.save();
            int i = this.w;
            int i2 = this.s;
            my myVar = this.c;
            if (myVar == null || !myVar.K) {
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
        kx kxVar = this.n;
        if (kxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.f(2131754900, l.g(this.b, this.c, kxVar)));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f.layout(((this.r / 2) + this.x) - nm.M(19.0f), 0, nm.M(20.0f) + (this.r / 2) + this.x, nm.M(39.0f));
        this.d.layout(((this.r / 2) + this.x) - nm.M(19.0f), 0, nm.M(20.0f) + (this.r / 2) + this.x, nm.M(39.0f));
        int i5 = this.x;
        TextView textView = this.e;
        textView.layout(i5, 0, textView.getMeasuredWidth() + i5, textView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        setMeasuredDimension(size, nm.M(48.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(nm.M(39.0f), TLObject.FLAG_30);
        TextView textView = this.e;
        textView.measure(makeMeasureSpec, makeMeasureSpec2);
        this.r = textView.getMeasuredWidth();
        this.d.measure(View.MeasureSpec.makeMeasureSpec(nm.M(39.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(39.0f), TLObject.FLAG_30));
        this.f.measure(View.MeasureSpec.makeMeasureSpec(nm.M(39.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(39.0f), TLObject.FLAG_30));
        TL_iv.pageBlockChannel pageblockchannel = this.J;
        if (pageblockchannel != null) {
            String str = pageblockchannel.channel.title;
            int M = (size - nm.M(52.0f)) - this.r;
            TL_iv.pageBlockChannel pageblockchannel2 = this.J;
            Layout.Alignment[] alignmentArr = mab.a;
            this.n = l.n(this.b, this, str, null, M, this.w, pageblockchannel2, alignmentArr.length >= 5 ? alignmentArr[3] : Layout.Alignment.ALIGN_NORMAL, 1, this.c);
            int i3 = this.s;
            my myVar = this.c;
            if (myVar == null || !myVar.K) {
                this.x = (getMeasuredWidth() - i3) - this.r;
            } else {
                this.x = i3;
            }
            kx kxVar = this.n;
            if (kxVar != null) {
                kxVar.s = i3;
                kxVar.w = this.w;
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

    public void setBlock(TL_iv.pageBlockChannel pageblockchannel) {
        nv nvVar;
        this.J = pageblockchannel;
        boolean z = this.I;
        ImageView imageView = this.f;
        Paint paint = this.y;
        TextView textView = this.e;
        mp5 mp5Var = this.b;
        if (z) {
            textView.setTextColor(-1);
            paint.setColor(2130706432);
            imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        } else {
            int i = yle.G6;
            l lVar = (l) mp5Var;
            lVar.getClass();
            int v0 = yle.v0(null, i, false);
            int red = Color.red(v0);
            int green = Color.green(v0);
            int blue = Color.blue(v0);
            lVar.getClass();
            textView.setTextColor(yle.v0(null, yle.D6, false));
            paint.setColor(Color.argb(34, red, green, blue));
            lVar.getClass();
            this.a = yle.v0(null, yle.s6, false);
            imageView.setColorFilter(new PorterDuffColorFilter(this.a, PorterDuff.Mode.MULTIPLY));
        }
        bxb O0 = mk7.w1(((l) mp5Var).b0).O0(Long.valueOf(pageblockchannel.channel.id));
        if (O0 == null || O0.min) {
            bxb bxbVar = pageblockchannel.channel;
            if (mp5Var.r || !qe2.t0(bxbVar)) {
                nvVar = this;
            } else {
                mp5Var.r = true;
                int i2 = ((l) mp5Var).b0;
                lwd lwdVar = new lwd();
                lwdVar.username = bxbVar.username;
                nvVar = this;
                ConnectionsManager.getInstance(i2).sendRequest(lwdVar, new vi((Object) mp5Var, (Object) this.c, i2, (Object) nvVar, (byte) 1));
            }
            nvVar.a(1, false);
        } else {
            mp5Var.n = O0;
            if (!O0.left || O0.kicked) {
                a(4, false);
            } else {
                a(0, false);
            }
            nvVar = this;
        }
        nvVar.requestLayout();
    }

    @Override // rle
    public final void updateColors() {
        TextView textView;
        ImageView imageView;
        Paint paint;
        try {
            if (this.I || this.J == null || this.b == null || (textView = this.e) == null || (imageView = this.f) == null || (paint = this.y) == null) {
                return;
            }
            int v0 = yle.v0(null, yle.G6, false);
            textView.setTextColor(yle.v0(null, yle.D6, false));
            paint.setColor(Color.argb(34, Color.red(v0), Color.green(v0), Color.blue(v0)));
            int v02 = yle.v0(null, yle.s6, false);
            if (v02 != this.a) {
                this.a = v02;
                imageView.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
