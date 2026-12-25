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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fb8 extends FrameLayout implements r28 {
    public static final List x = Arrays.asList(new cb8(0, 1, 20, 0), new cb8(0, 2, 20, 40), new cb8(1, 0, 0, 20), new cb8(1, 2, 60, 40), new cb8(2, 0, 40, 20), new cb8(2, 1, 40, 60));
    public int a;
    public final yi9 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final eb8 f;
    public db8 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public fb8(Context context) {
        super(context);
        final byte b = 0;
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: bb8
            public final /* synthetic */ fb8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b2 = b;
                fb8 fb8Var = this.b;
                switch (b2) {
                    case 0:
                        fb8Var.h.a();
                        break;
                    case 1:
                        fb8Var.d((fb8Var.a + 1) % 3, true);
                        break;
                    case 2:
                        fb8Var.h.b();
                        break;
                    case 3:
                        fb8Var.h.t();
                        break;
                    default:
                        fb8Var.h.D();
                        break;
                }
            }
        });
        addView(view, eff.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        yi9 yi9Var = new yi9(context);
        this.b = yi9Var;
        yi9Var.f(R.raw.photo_text_allign, 24, 24, null);
        vi9 animatedDrawable = yi9Var.getAnimatedDrawable();
        final byte b2 = 1;
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        yi9Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        yi9Var.setOnClickListener(new View.OnClickListener(this) { // from class: bb8
            public final /* synthetic */ fb8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b2;
                fb8 fb8Var = this.b;
                switch (b22) {
                    case 0:
                        fb8Var.h.a();
                        break;
                    case 1:
                        fb8Var.d((fb8Var.a + 1) % 3, true);
                        break;
                    case 2:
                        fb8Var.h.b();
                        break;
                    case 3:
                        fb8Var.h.t();
                        break;
                    default:
                        fb8Var.h.D();
                        break;
                }
            }
        });
        yi9Var.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
        addView(yi9Var, eff.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_text_outlined);
        imageView.setPadding(cn.M(1.0f), cn.M(1.0f), cn.M(1.0f), cn.M(1.0f));
        final byte b3 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: bb8
            public final /* synthetic */ fb8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b3;
                fb8 fb8Var = this.b;
                switch (b22) {
                    case 0:
                        fb8Var.h.a();
                        break;
                    case 1:
                        fb8Var.d((fb8Var.a + 1) % 3, true);
                        break;
                    case 2:
                        fb8Var.h.b();
                        break;
                    case 3:
                        fb8Var.h.t();
                        break;
                    default:
                        fb8Var.h.D();
                        break;
                }
            }
        });
        addView(imageView, eff.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setImageResource(R.drawable.msg_add);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(d7c.d0(1090519039, 1, -1));
        final byte b4 = 3;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: bb8
            public final /* synthetic */ fb8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b4;
                fb8 fb8Var = this.b;
                switch (b22) {
                    case 0:
                        fb8Var.h.a();
                        break;
                    case 1:
                        fb8Var.d((fb8Var.a + 1) % 3, true);
                        break;
                    case 2:
                        fb8Var.h.b();
                        break;
                    case 3:
                        fb8Var.h.t();
                        break;
                    default:
                        fb8Var.h.D();
                        break;
                }
            }
        });
        imageView2.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
        addView(imageView2, eff.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        eb8 eb8Var = new eb8(context);
        this.f = eb8Var;
        eb8Var.setCurrent(true);
        final byte b5 = 4;
        eb8Var.setOnClickListener(new View.OnClickListener(this) { // from class: bb8
            public final /* synthetic */ fb8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                fb8 fb8Var = this.b;
                switch (b22) {
                    case 0:
                        fb8Var.h.a();
                        break;
                    case 1:
                        fb8Var.d((fb8Var.a + 1) % 3, true);
                        break;
                    case 2:
                        fb8Var.h.b();
                        break;
                    case 3:
                        fb8Var.h.t();
                        break;
                    default:
                        fb8Var.h.D();
                        break;
                }
            }
        });
        addView(eb8Var, eff.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = R.drawable.msg_add;
        }
        if (this.s != i) {
            this.s = i;
            cn.P3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        eb8 eb8Var = this.f;
        rectF.set(cn.M(8.0f) + eb8Var.getLeft(), eb8Var.getTop(), cn.M(8.0f) + eb8Var.getRight(), eb8Var.getBottom());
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
        yi9 yi9Var = this.b;
        if (i2 == i) {
            vi9 animatedDrawable = yi9Var.getAnimatedDrawable();
            cb8 cb8Var = (cb8) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                cb8 cb8Var2 = (cb8) it.next();
                if (this.a == cb8Var2.b) {
                    cb8Var = cb8Var2;
                    break;
                }
            }
            animatedDrawable.I(cb8Var.d);
            animatedDrawable.L(cb8Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        cb8 cb8Var3 = (cb8) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            cb8 cb8Var4 = (cb8) it2.next();
            if (i2 == cb8Var4.a && this.a == cb8Var4.b) {
                cb8Var3 = cb8Var4;
                break;
            }
        }
        vi9 animatedDrawable2 = yi9Var.getAnimatedDrawable();
        animatedDrawable2.I(cb8Var3.c);
        animatedDrawable2.L(cb8Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i != v28.L5 || (str = this.w) == null) {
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
            cn.P3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public m22 getEmojiButton() {
        return null;
    }

    public eb8 getTypefaceCell() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.e().b(this, v28.L5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.e().n(this, v28.L5);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        eb8 eb8Var = this.f;
        eb8Var.layout(measuredWidth - eb8Var.getMeasuredWidth(), (getMeasuredHeight() - eb8Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (eb8Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            eb8 eb8Var = this.f;
            if (childAt == eb8Var) {
                eb8Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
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

    public void setDelegate(db8 db8Var) {
        this.h = db8Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        eb8 eb8Var = this.f;
        if (eb8Var != null) {
            for (ob8 ob8Var : ob8.a()) {
                if (ob8Var.a.equals(str)) {
                    eb8Var.setTypeface(ob8Var.b());
                    String str2 = ob8Var.c;
                    if (str2 == null) {
                        str2 = uo6.N0(ob8Var.b);
                    }
                    eb8Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(qb8 qb8Var) {
    }
}
