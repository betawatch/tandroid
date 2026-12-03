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
import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qu extends FrameLayout implements xrb, otb {
    public AnimatorSet E;
    public final boolean F;
    public TL_iv.pageBlockChannel G;
    public int a;
    public final rm5 b;
    public final px c;
    public final ty2 d;
    public final TextView e;
    public final ImageView f;
    public byte h;
    public nw n;
    public int r;
    public final int s;
    public final int w;
    public int x;
    public final Paint y;

    /* JADX WARN: Multi-variable type inference failed */
    public qu(Context context, rm5 rm5Var, px pxVar, int i) {
        super(context);
        this.s = ol.M(18.0f);
        this.w = ol.M(11.0f);
        this.b = rm5Var;
        this.c = pxVar;
        setWillNotDraw(false);
        this.y = new Paint();
        this.F = i;
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ol.o());
        textView.setText(of6.M0(2131752361, null));
        textView.setGravity(19);
        addView(textView, sye.e(-2, 39, 53));
        textView.setOnClickListener(new t(this, rm5Var, (byte) 18));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.list_check);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, sye.e(39, 39, 53));
        ty2 ty2Var = new ty2(context, 0);
        this.d = ty2Var;
        addView(ty2Var, sye.e(39, 39, 53));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, boolean z) {
        AnimatorSet animatorSet = this.E;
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
        this.E = animatorSet2;
        float[] fArr = {i == 0 ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, fArr);
        float[] fArr2 = {i == 0 ? 1.0f : 0.1f};
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, fArr2);
        float f = i == 0 ? 1.0f : 0.1f;
        Property property3 = View.SCALE_Y;
        animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, f), ObjectAnimator.ofFloat(ty2Var, (Property<ty2, Float>) property, i == 1 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(ty2Var, (Property<ty2, Float>) property2, i == 1 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(ty2Var, (Property<ty2, Float>) property3, i == 1 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, i == 2 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, i == 2 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property3, i == 2 ? 1.0f : 0.1f));
        this.E.setDuration(150L);
        this.E.start();
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.M6));
        hashSet.add(Integer.valueOf(wtb.J6));
        hashSet.add(Integer.valueOf(wtb.y6));
    }

    @Override // xrb
    public final void k(ArrayList arrayList) {
        nw nwVar = this.n;
        if (nwVar != null) {
            arrayList.add(nwVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw nwVar = this.n;
        if (nwVar != null) {
            nwVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw nwVar = this.n;
        if (nwVar != null) {
            nwVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.G != null) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), ol.M(39.0f), this.y);
            nw nwVar = this.n;
            if (nwVar == null || nwVar.d.getLineCount() <= 0) {
                return;
            }
            canvas.save();
            int i = this.w;
            int i2 = this.s;
            px pxVar = this.c;
            if (pxVar == null || !pxVar.H) {
                canvas.translate(i2, i);
            } else {
                canvas.translate((getMeasuredWidth() - this.n.d.getLineWidth(0)) - i2, i);
            }
            if (!this.F) {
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
        nw nwVar = this.n;
        if (nwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754900, o.g(this.b, this.c, nwVar)));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f.layout(((this.r / 2) + this.x) - ol.M(19.0f), 0, ol.M(20.0f) + (this.r / 2) + this.x, ol.M(39.0f));
        this.d.layout(((this.r / 2) + this.x) - ol.M(19.0f), 0, ol.M(20.0f) + (this.r / 2) + this.x, ol.M(39.0f));
        int i5 = this.x;
        TextView textView = this.e;
        textView.layout(i5, 0, textView.getMeasuredWidth() + i5, textView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        setMeasuredDimension(size, ol.M(48.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(ol.M(39.0f), TLObject.FLAG_30);
        TextView textView = this.e;
        textView.measure(makeMeasureSpec, makeMeasureSpec2);
        this.r = textView.getMeasuredWidth();
        this.d.measure(View.MeasureSpec.makeMeasureSpec(ol.M(39.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(39.0f), TLObject.FLAG_30));
        this.f.measure(View.MeasureSpec.makeMeasureSpec(ol.M(39.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(39.0f), TLObject.FLAG_30));
        TL_iv.pageBlockChannel pageblockchannel = this.G;
        if (pageblockchannel != null) {
            String str = pageblockchannel.channel.title;
            int M = (size - ol.M(52.0f)) - this.r;
            TL_iv.pageBlockChannel pageblockchannel2 = this.G;
            Layout.Alignment[] alignmentArr = f6b.a;
            this.n = o.n(this.b, this, str, null, M, this.w, pageblockchannel2, alignmentArr.length >= 5 ? alignmentArr[3] : Layout.Alignment.ALIGN_NORMAL, 1, this.c);
            int i3 = this.s;
            px pxVar = this.c;
            if (pxVar == null || !pxVar.H) {
                this.x = (getMeasuredWidth() - i3) - this.r;
            } else {
                this.x = i3;
            }
            nw nwVar = this.n;
            if (nwVar != null) {
                nwVar.s = i3;
                nwVar.w = this.w;
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.F) {
            return super.onTouchEvent(motionEvent);
        }
        return o.i(this.b, this.c, motionEvent, this, this.n, this.s, this.w) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockChannel pageblockchannel) {
        qu quVar;
        this.G = pageblockchannel;
        boolean z = this.F;
        ImageView imageView = this.f;
        Paint paint = this.y;
        TextView textView = this.e;
        rm5 rm5Var = this.b;
        if (z) {
            textView.setTextColor(-1);
            paint.setColor(2130706432);
            imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        } else {
            int i = wtb.M6;
            o oVar = (o) rm5Var;
            oVar.getClass();
            int w0 = wtb.w0(null, i, false);
            int red = Color.red(w0);
            int green = Color.green(w0);
            int blue = Color.blue(w0);
            oVar.getClass();
            textView.setTextColor(wtb.w0(null, wtb.J6, false));
            paint.setColor(Color.argb(34, red, green, blue));
            oVar.getClass();
            this.a = wtb.w0(null, wtb.y6, false);
            imageView.setColorFilter(new PorterDuffColorFilter(this.a, PorterDuff.Mode.MULTIPLY));
        }
        TLRPC.Chat M0 = yg7.s1(((o) rm5Var).Y).M0(Long.valueOf(pageblockchannel.channel.id));
        if (M0 == null || M0.min) {
            TLRPC.Chat chat = pageblockchannel.channel;
            if (rm5Var.r || !ne2.t0(chat)) {
                quVar = this;
            } else {
                rm5Var.r = true;
                int i2 = ((o) rm5Var).Y;
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                tL_contacts_resolveUsername.username = chat.username;
                quVar = this;
                ConnectionsManager.getInstance(i2).sendRequest(tL_contacts_resolveUsername, new sh((Object) rm5Var, (Object) this.c, i2, (Object) quVar, (byte) 1));
            }
            quVar.a(1, false);
        } else {
            rm5Var.n = M0;
            if (!M0.left || M0.kicked) {
                a(4, false);
            } else {
                a(0, false);
            }
            quVar = this;
        }
        quVar.requestLayout();
    }

    @Override // otb
    public final void updateColors() {
        TextView textView;
        ImageView imageView;
        Paint paint;
        try {
            if (this.F || this.G == null || this.b == null || (textView = this.e) == null || (imageView = this.f) == null || (paint = this.y) == null) {
                return;
            }
            int w0 = wtb.w0(null, wtb.M6, false);
            textView.setTextColor(wtb.w0(null, wtb.J6, false));
            paint.setColor(Color.argb(34, Color.red(w0), Color.green(w0), Color.blue(w0)));
            int w02 = wtb.w0(null, wtb.y6, false);
            if (w02 != this.a) {
                this.a = w02;
                imageView.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
