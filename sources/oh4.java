// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class oh4 extends FrameLayout implements tue {
    public oxb H;
    public final /* synthetic */ byte I;
    public final /* synthetic */ oa J;
    public final e a;
    public final int b;
    public final int c;
    public final Drawable d;
    public final Drawable e;
    public final xo f;
    public final xo h;
    public final Paint n;
    public final Paint r;
    public float s;
    public boolean w;
    public ValueAnimator x;
    public String y;

    public oh4(Context context, e eVar, int i, int i2) {
        super(context);
        this.a = eVar;
        this.b = i;
        this.c = i2;
        setImportantForAccessibility(1);
        xo xoVar = new xo(context, true, true, false);
        this.f = xoVar;
        xoVar.setTextSize(pm.M(15.66f));
        bwe.U(xoVar, ave.A6, null);
        xoVar.setGravity(rf6.a0 ? 5 : 3);
        xoVar.setEllipsizeByGradient(true);
        boolean z = rf6.a0;
        addView(xoVar, g2i.d(-1, 20.0f, 55, z ? 56.0f : 64.0f, 10.33f, z ? 64.0f : 56.0f, 0.0f));
        xo xoVar2 = new xo(context, false, false, false);
        this.h = xoVar2;
        xoVar2.setTextSize(pm.M(13.0f));
        bwe.U(xoVar2, ave.t6, null);
        xoVar2.setGravity(rf6.a0 ? 5 : 3);
        boolean z2 = rf6.a0;
        addView(xoVar2, g2i.d(-1, 16.0f, 55, z2 ? 56.0f : 64.0f, 33.33f, z2 ? 64.0f : 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(getContext().getResources().getDrawable(R.drawable.ic_ab_other));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = ave.c6;
        rq9 d0 = ave.d0(ave.v0(null, i3, false), 1, -1);
        xve M = bwe.M(i3);
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, M, null);
        int i4 = ave.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.s(imageView, i4, null, mode);
        imageView.setOnClickListener(new dg3(this, (byte) 16));
        imageView.setContentDescription(rf6.M0(2131754834, null));
        boolean z3 = rf6.a0;
        addView(imageView, g2i.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 8.0f : 4.0f, 4.0f, z3 ? 4.0f : 8.0f, 4.0f));
        Paint paint = new Paint();
        this.n = paint;
        paint.setColor(ave.v0(null, ave.xi, false));
        Paint paint2 = new Paint();
        this.r = paint2;
        paint2.setColor(ave.v0(null, ave.fk, false));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_link_1).mutate();
        this.d = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_link_2).mutate();
        this.e = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        setWillNotDraw(false);
    }

    public final void a() {
        String str = this.y;
        String substring = str == null ? null : str.substring(str.lastIndexOf(47) + 1);
        if (substring == null) {
            return;
        }
        d4e d4eVar = new d4e();
        q0c q0cVar = new q0c();
        d4eVar.chatlist = q0cVar;
        q0cVar.filter_id = this.c;
        d4eVar.slug = substring;
        uh4 uh4Var = new uh4(this, (byte) 2);
        ConnectionsManager.getInstance(this.b).sendRequest(d4eVar, new sy3(this, uh4Var, (byte) 4));
        pm.i3(uh4Var, 150L);
    }

    public final void b() {
        if (this.y == null) {
            return;
        }
        j39 j39Var = new j39(getContext(), rf6.M0(2131748812, null), this.y, rf6.M0(2131746037, null), false);
        j39Var.y0();
        j39Var.show();
    }

    public final void c(oxb oxbVar, boolean z) {
        boolean z2 = this.H == oxbVar;
        this.H = oxbVar;
        String str = oxbVar.url;
        this.y = str;
        if (str.startsWith("http://")) {
            str = str.substring(7);
        }
        if (str.startsWith("https://")) {
            str = str.substring(8);
        }
        boolean isEmpty = TextUtils.isEmpty(oxbVar.title);
        xo xoVar = this.f;
        if (isEmpty) {
            xoVar.c(str, z2, true);
        } else {
            xoVar.c(oxbVar.title, z2, true);
        }
        this.h.c(rf6.G(oxbVar.peers.size(), "FilterInviteChats", new Object[0]), z2, true);
        if (this.w != z) {
            this.w = z;
            invalidate();
        }
        boolean z3 = oxbVar.revoked;
        if ((z3 ? 1.0f : 0.0f) != this.s) {
            ValueAnimator valueAnimator = this.x;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.x = null;
            }
            if (!z2) {
                this.s = z3 ? 1.0f : 0.0f;
                invalidate();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, z3 ? 1.0f : 0.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new nb4(this, (byte) 5));
            this.x.addListener(new a8((Object) this, z3, (byte) 29));
            this.x.setInterpolator(t43.h);
            this.x.setDuration(350L);
            this.x.start();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int measuredWidth = rf6.a0 ? getMeasuredWidth() - pm.M(32.0f) : pm.M(32.0f);
        float f = measuredWidth;
        canvas.drawCircle(f, getMeasuredHeight() / 2.0f, pm.M(16.0f), this.n);
        if (this.s > 0.0f) {
            canvas.drawCircle(f, getMeasuredHeight() / 2.0f, pm.M(16.0f) * this.s, this.r);
        }
        float f2 = this.s;
        if (f2 < 1.0f) {
            Drawable drawable = this.d;
            drawable.setAlpha((int) ((1.0f - f2) * 255.0f));
            drawable.setBounds(measuredWidth - pm.M(14.0f), (getMeasuredHeight() / 2) - pm.M(14.0f), pm.M(14.0f) + measuredWidth, pm.M(14.0f) + (getMeasuredHeight() / 2));
            drawable.draw(canvas);
        }
        float f3 = this.s;
        if (f3 > 0.0f) {
            Drawable drawable2 = this.e;
            drawable2.setAlpha((int) (f3 * 255.0f));
            drawable2.setBounds(measuredWidth - pm.M(14.0f), (getMeasuredHeight() / 2) - pm.M(14.0f), pm.M(14.0f) + measuredWidth, pm.M(14.0f) + (getMeasuredHeight() / 2));
            drawable2.draw(canvas);
        }
        if (this.w) {
            canvas.drawRect(rf6.a0 ? 0.0f : pm.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(64.0f) : 0), getMeasuredHeight(), ave.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        oxb oxbVar = this.H;
        String str = "";
        StringBuilder sb = new StringBuilder((oxbVar == null || TextUtils.isEmpty(oxbVar.title)) ? "" : c50.k(new StringBuilder(), this.H.title, "\n "));
        sb.append(rf6.M0(2131748791, null));
        sb.append(", ");
        sb.append((Object) this.h.getText());
        oxb oxbVar2 = this.H;
        if (oxbVar2 != null && TextUtils.isEmpty(oxbVar2.title)) {
            str = "\n\n" + this.H.url;
        }
        sb.append(str);
        accessibilityNodeInfo.setContentDescription(sb.toString());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(60.0f), TLObject.FLAG_30));
    }

    @Override // tue
    public final void updateColors() {
        try {
            this.n.setColor(ave.v0(null, ave.xi, false));
            this.r.setColor(ave.v0(null, ave.fk, false));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public oh4(f81 f81Var, Context context, e eVar, int i, int i2) {
        this(context, eVar, i, i2);
        this.I = (byte) 1;
        this.J = f81Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public oh4(i93 i93Var, Context context, int i, int i2) {
        this(context, (e) null, i, i2);
        this.I = (byte) 0;
        this.J = i93Var;
    }
}
