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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tlgen.TLMethod_contacts_resolveUsername;
import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dw extends FrameLayout implements e5c, w6c {
    public AnimatorSet H;
    public final boolean I;
    public TL_iv.pageBlockChannel J;
    public int a;
    public final ev5 b;
    public final dz c;
    public final s13 d;
    public final TextView e;
    public final ImageView f;
    public byte h;
    public ay n;
    public int r;
    public final int s;
    public final int w;
    public int x;
    public final Paint y;

    /* JADX WARN: Multi-variable type inference failed */
    public dw(Context context, ev5 ev5Var, dz dzVar, int i) {
        super(context);
        this.s = cn.M(18.0f);
        this.w = cn.M(11.0f);
        this.b = ev5Var;
        this.c = dzVar;
        setWillNotDraw(false);
        this.y = new Paint();
        this.I = i;
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        textView.setText(uo6.M0(2131752328, null));
        textView.setGravity(19);
        addView(textView, eff.e(-2, 39, 53));
        textView.setOnClickListener(new s(this, ev5Var, (byte) 18));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.list_check);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, eff.e(39, 39, 53));
        s13 s13Var = new s13(context, 0);
        this.d = s13Var;
        addView(s13Var, eff.e(39, 39, 53));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, boolean z) {
        AnimatorSet animatorSet = this.H;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.h = i;
        ImageView imageView = this.f;
        s13 s13Var = this.d;
        TextView textView = this.e;
        if (!z) {
            textView.setAlpha(i == 0 ? 1.0f : 0.0f);
            textView.setScaleX(i == 0 ? 1.0f : 0.1f);
            textView.setScaleY(i == 0 ? 1.0f : 0.1f);
            s13Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            s13Var.setScaleX(i == 1 ? 1.0f : 0.1f);
            s13Var.setScaleY(i == 1 ? 1.0f : 0.1f);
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
        animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, f), ObjectAnimator.ofFloat(s13Var, (Property<s13, Float>) property, i == 1 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(s13Var, (Property<s13, Float>) property2, i == 1 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(s13Var, (Property<s13, Float>) property3, i == 1 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, i == 2 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, i == 2 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property3, i == 2 ? 1.0f : 0.1f));
        this.H.setDuration(150L);
        this.H.start();
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.G6));
        hashSet.add(Integer.valueOf(d7c.D6));
        hashSet.add(Integer.valueOf(d7c.s6));
    }

    @Override // e5c
    public final void g(ArrayList arrayList) {
        ay ayVar = this.n;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.n;
        if (ayVar != null) {
            ayVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay ayVar = this.n;
        if (ayVar != null) {
            ayVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.J != null) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), cn.M(39.0f), this.y);
            ay ayVar = this.n;
            if (ayVar == null || ayVar.d.getLineCount() <= 0) {
                return;
            }
            canvas.save();
            int i = this.w;
            int i2 = this.s;
            dz dzVar = this.c;
            if (dzVar == null || !dzVar.K) {
                canvas.translate(i2, i);
            } else {
                canvas.translate((getMeasuredWidth() - this.n.d.getLineWidth(0)) - i2, i);
            }
            if (!this.I) {
                o.s(this.b, canvas, this, 0);
            }
            this.n.d(canvas, this);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        ay ayVar = this.n;
        if (ayVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754900, o.g(this.b, this.c, ayVar)));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f.layout(((this.r / 2) + this.x) - cn.M(19.0f), 0, cn.M(20.0f) + (this.r / 2) + this.x, cn.M(39.0f));
        this.d.layout(((this.r / 2) + this.x) - cn.M(19.0f), 0, cn.M(20.0f) + (this.r / 2) + this.x, cn.M(39.0f));
        int i5 = this.x;
        TextView textView = this.e;
        textView.layout(i5, 0, textView.getMeasuredWidth() + i5, textView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        setMeasuredDimension(size, cn.M(48.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(cn.M(39.0f), TLObject.FLAG_30);
        TextView textView = this.e;
        textView.measure(makeMeasureSpec, makeMeasureSpec2);
        this.r = textView.getMeasuredWidth();
        this.d.measure(View.MeasureSpec.makeMeasureSpec(cn.M(39.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(39.0f), TLObject.FLAG_30));
        this.f.measure(View.MeasureSpec.makeMeasureSpec(cn.M(39.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(39.0f), TLObject.FLAG_30));
        TL_iv.pageBlockChannel pageblockchannel = this.J;
        if (pageblockchannel != null) {
            String str = pageblockchannel.channel.title;
            int M = (size - cn.M(52.0f)) - this.r;
            TL_iv.pageBlockChannel pageblockchannel2 = this.J;
            Layout.Alignment[] alignmentArr = fjb.a;
            this.n = o.n(this.b, this, str, null, M, this.w, pageblockchannel2, alignmentArr.length >= 5 ? alignmentArr[3] : Layout.Alignment.ALIGN_NORMAL, 1, this.c);
            int i3 = this.s;
            dz dzVar = this.c;
            if (dzVar == null || !dzVar.K) {
                this.x = (getMeasuredWidth() - i3) - this.r;
            } else {
                this.x = i3;
            }
            ay ayVar = this.n;
            if (ayVar != null) {
                ayVar.s = i3;
                ayVar.w = this.w;
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.I) {
            return super.onTouchEvent(motionEvent);
        }
        return o.i(this.b, this.c, motionEvent, this, this.n, this.s, this.w) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockChannel pageblockchannel) {
        dw dwVar;
        this.J = pageblockchannel;
        boolean z = this.I;
        ImageView imageView = this.f;
        Paint paint = this.y;
        TextView textView = this.e;
        ev5 ev5Var = this.b;
        if (z) {
            textView.setTextColor(-1);
            paint.setColor(2130706432);
            imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        } else {
            int i = d7c.G6;
            o oVar = (o) ev5Var;
            oVar.getClass();
            int v0 = d7c.v0(null, i, false);
            int red = Color.red(v0);
            int green = Color.green(v0);
            int blue = Color.blue(v0);
            oVar.getClass();
            textView.setTextColor(d7c.v0(null, d7c.D6, false));
            paint.setColor(Color.argb(34, red, green, blue));
            oVar.getClass();
            this.a = d7c.v0(null, d7c.s6, false);
            imageView.setColorFilter(new PorterDuffColorFilter(this.a, PorterDuff.Mode.MULTIPLY));
        }
        TLRPC.Chat O0 = cq7.w1(((o) ev5Var).b0).O0(Long.valueOf(pageblockchannel.channel.id));
        if (O0 == null || O0.min) {
            TLRPC.Chat chat = pageblockchannel.channel;
            if (ev5Var.r || !fh2.t0(chat)) {
                dwVar = this;
            } else {
                ev5Var.r = true;
                int i2 = ((o) ev5Var).b0;
                TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
                tLMethod_contacts_resolveUsername.username = chat.username;
                dwVar = this;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_contacts_resolveUsername, new gj((Object) ev5Var, (Object) this.c, i2, (Object) dwVar, (byte) 1));
            }
            dwVar.a(1, false);
        } else {
            ev5Var.n = O0;
            if (!O0.left || O0.kicked) {
                a(4, false);
            } else {
                a(0, false);
            }
            dwVar = this;
        }
        dwVar.requestLayout();
    }

    @Override // w6c
    public final void updateColors() {
        TextView textView;
        ImageView imageView;
        Paint paint;
        try {
            if (this.I || this.J == null || this.b == null || (textView = this.e) == null || (imageView = this.f) == null || (paint = this.y) == null) {
                return;
            }
            int v0 = d7c.v0(null, d7c.G6, false);
            textView.setTextColor(d7c.v0(null, d7c.D6, false));
            paint.setColor(Color.argb(34, Color.red(v0), Color.green(v0), Color.blue(v0)));
            int v02 = d7c.v0(null, d7c.s6, false);
            if (v02 != this.a) {
                this.a = v02;
                imageView.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
