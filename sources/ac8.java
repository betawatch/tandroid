// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ac8 extends FrameLayout implements a38 {
    public static final List x = Arrays.asList(new xb8(0, 1, 20, 0), new xb8(0, 2, 20, 40), new xb8(1, 0, 0, 20), new xb8(1, 2, 60, 40), new xb8(2, 0, 40, 20), new xb8(2, 1, 40, 60));
    public int a;
    public final tj9 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final zb8 f;
    public yb8 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public ac8(Context context) {
        super(context);
        final byte b = 0;
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: wb8
            public final /* synthetic */ ac8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b2 = b;
                ac8 ac8Var = this.b;
                switch (b2) {
                    case 0:
                        ac8Var.h.a();
                        break;
                    case 1:
                        ac8Var.d((ac8Var.a + 1) % 3, true);
                        break;
                    case 2:
                        ac8Var.h.b();
                        break;
                    case 3:
                        ac8Var.h.t();
                        break;
                    default:
                        ac8Var.h.D();
                        break;
                }
            }
        });
        addView(view, tzg.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        tj9 tj9Var = new tj9(context);
        this.b = tj9Var;
        tj9Var.f(R.raw.photo_text_allign, 24, 24, null);
        qj9 animatedDrawable = tj9Var.getAnimatedDrawable();
        final byte b2 = 1;
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        tj9Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        tj9Var.setOnClickListener(new View.OnClickListener(this) { // from class: wb8
            public final /* synthetic */ ac8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b2;
                ac8 ac8Var = this.b;
                switch (b22) {
                    case 0:
                        ac8Var.h.a();
                        break;
                    case 1:
                        ac8Var.d((ac8Var.a + 1) % 3, true);
                        break;
                    case 2:
                        ac8Var.h.b();
                        break;
                    case 3:
                        ac8Var.h.t();
                        break;
                    default:
                        ac8Var.h.D();
                        break;
                }
            }
        });
        tj9Var.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
        addView(tj9Var, tzg.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_text_outlined);
        imageView.setPadding(an.M(1.0f), an.M(1.0f), an.M(1.0f), an.M(1.0f));
        final byte b3 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: wb8
            public final /* synthetic */ ac8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b3;
                ac8 ac8Var = this.b;
                switch (b22) {
                    case 0:
                        ac8Var.h.a();
                        break;
                    case 1:
                        ac8Var.d((ac8Var.a + 1) % 3, true);
                        break;
                    case 2:
                        ac8Var.h.b();
                        break;
                    case 3:
                        ac8Var.h.t();
                        break;
                    default:
                        ac8Var.h.D();
                        break;
                }
            }
        });
        addView(imageView, tzg.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setImageResource(R.drawable.msg_add);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(ord.d0(1090519039, 1, -1));
        final byte b4 = 3;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: wb8
            public final /* synthetic */ ac8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b4;
                ac8 ac8Var = this.b;
                switch (b22) {
                    case 0:
                        ac8Var.h.a();
                        break;
                    case 1:
                        ac8Var.d((ac8Var.a + 1) % 3, true);
                        break;
                    case 2:
                        ac8Var.h.b();
                        break;
                    case 3:
                        ac8Var.h.t();
                        break;
                    default:
                        ac8Var.h.D();
                        break;
                }
            }
        });
        imageView2.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
        addView(imageView2, tzg.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        zb8 zb8Var = new zb8(context);
        this.f = zb8Var;
        zb8Var.setCurrent(true);
        final byte b5 = 4;
        zb8Var.setOnClickListener(new View.OnClickListener(this) { // from class: wb8
            public final /* synthetic */ ac8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                ac8 ac8Var = this.b;
                switch (b22) {
                    case 0:
                        ac8Var.h.a();
                        break;
                    case 1:
                        ac8Var.d((ac8Var.a + 1) % 3, true);
                        break;
                    case 2:
                        ac8Var.h.b();
                        break;
                    case 3:
                        ac8Var.h.t();
                        break;
                    default:
                        ac8Var.h.D();
                        break;
                }
            }
        });
        addView(zb8Var, tzg.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = R.drawable.msg_add;
        }
        if (this.s != i) {
            this.s = i;
            an.Q3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        zb8 zb8Var = this.f;
        rectF.set(an.M(8.0f) + zb8Var.getLeft(), zb8Var.getTop(), an.M(8.0f) + zb8Var.getRight(), zb8Var.getBottom());
    }

    public final void c(View view) {
        if (view.getVisibility() != 8) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int i = this.r + layoutParams.leftMargin;
            this.r = i;
            view.layout(i, (getMeasuredHeight() - layoutParams.height) / 2, this.r + layoutParams.width, (getMeasuredHeight() + layoutParams.height) / 2);
            this.r = layoutParams.width + layoutParams.rightMargin + this.r;
        }
    }

    public final void d(int i, boolean z) {
        int i2 = this.a;
        this.a = i;
        List list = x;
        tj9 tj9Var = this.b;
        if (i2 == i) {
            qj9 animatedDrawable = tj9Var.getAnimatedDrawable();
            xb8 xb8Var = (xb8) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                xb8 xb8Var2 = (xb8) it.next();
                if (this.a == xb8Var2.b) {
                    xb8Var = xb8Var2;
                    break;
                }
            }
            animatedDrawable.I(xb8Var.d);
            animatedDrawable.L(xb8Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        xb8 xb8Var3 = (xb8) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            xb8 xb8Var4 = (xb8) it2.next();
            if (i2 == xb8Var4.a && this.a == xb8Var4.b) {
                xb8Var3 = xb8Var4;
                break;
            }
        }
        qj9 animatedDrawable2 = tj9Var.getAnimatedDrawable();
        animatedDrawable2.I(xb8Var3.c);
        animatedDrawable2.L(xb8Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i != e38.L5 || (str = this.w) == null) {
            return;
        }
        setTypeface(str);
        this.w = null;
    }

    public final void e(int i, boolean z) {
        if (this.n == i) {
            return;
        }
        this.n = i;
        int i2 = i != 1 ? i != 2 ? i != 3 ? R.drawable.msg_photo_text_framed : R.drawable.msg_photo_text_regular : R.drawable.msg_photo_text_framed3 : R.drawable.msg_photo_text_framed2;
        ImageView imageView = this.c;
        if (z) {
            an.Q3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public h22 getEmojiButton() {
        return null;
    }

    public zb8 getTypefaceCell() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.e().b(this, e38.L5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.e().n(this, e38.L5);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        zb8 zb8Var = this.f;
        zb8Var.layout(measuredWidth - zb8Var.getMeasuredWidth(), (getMeasuredHeight() - zb8Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (zb8Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            zb8 zb8Var = this.f;
            if (childAt == zb8Var) {
                zb8Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
            } else {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                childAt.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                paddingLeft -= (childAt.getMeasuredWidth() + layoutParams.leftMargin) + layoutParams.rightMargin;
            }
        }
        setMeasuredDimension(size, size2);
    }

    public void setAlignment(int i) {
        d(i, false);
    }

    public void setDelegate(yb8 yb8Var) {
        this.h = yb8Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        zb8 zb8Var = this.f;
        if (zb8Var != null) {
            for (jc8 jc8Var : jc8.a()) {
                if (jc8Var.a.equals(str)) {
                    zb8Var.setTypeface(jc8Var.b());
                    String str2 = jc8Var.c;
                    if (str2 == null) {
                        str2 = qo6.N0(jc8Var.b);
                    }
                    zb8Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(lc8 lc8Var) {
    }
}
