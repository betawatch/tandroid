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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class g48 extends FrameLayout implements uv7 {
    public static final List x = Arrays.asList(new d48(0, 1, 20, 0), new d48(0, 2, 20, 40), new d48(1, 0, 0, 20), new d48(1, 2, 60, 40), new d48(2, 0, 40, 20), new d48(2, 1, 40, 60));
    public int a;
    public final sa9 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final f48 f;
    public e48 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public g48(Context context) {
        super(context);
        final byte b = 0;
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: c48
            public final /* synthetic */ g48 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b2 = b;
                g48 g48Var = this.b;
                switch (b2) {
                    case 0:
                        g48Var.h.a();
                        break;
                    case 1:
                        g48Var.d((g48Var.a + 1) % 3, true);
                        break;
                    case 2:
                        g48Var.h.b();
                        break;
                    case 3:
                        g48Var.h.t();
                        break;
                    default:
                        g48Var.h.D();
                        break;
                }
            }
        });
        addView(view, nqh.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        sa9 sa9Var = new sa9(context);
        this.b = sa9Var;
        sa9Var.f(R.raw.photo_text_allign, 24, 24, null);
        pa9 animatedDrawable = sa9Var.getAnimatedDrawable();
        final byte b2 = 1;
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        sa9Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        sa9Var.setOnClickListener(new View.OnClickListener(this) { // from class: c48
            public final /* synthetic */ g48 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b2;
                g48 g48Var = this.b;
                switch (b22) {
                    case 0:
                        g48Var.h.a();
                        break;
                    case 1:
                        g48Var.d((g48Var.a + 1) % 3, true);
                        break;
                    case 2:
                        g48Var.h.b();
                        break;
                    case 3:
                        g48Var.h.t();
                        break;
                    default:
                        g48Var.h.D();
                        break;
                }
            }
        });
        sa9Var.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
        addView(sa9Var, nqh.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_text_outlined);
        imageView.setPadding(nm.M(1.0f), nm.M(1.0f), nm.M(1.0f), nm.M(1.0f));
        final byte b3 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: c48
            public final /* synthetic */ g48 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b3;
                g48 g48Var = this.b;
                switch (b22) {
                    case 0:
                        g48Var.h.a();
                        break;
                    case 1:
                        g48Var.d((g48Var.a + 1) % 3, true);
                        break;
                    case 2:
                        g48Var.h.b();
                        break;
                    case 3:
                        g48Var.h.t();
                        break;
                    default:
                        g48Var.h.D();
                        break;
                }
            }
        });
        addView(imageView, nqh.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setImageResource(R.drawable.msg_add);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(aje.d0(1090519039, 1, -1));
        final byte b4 = 3;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: c48
            public final /* synthetic */ g48 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b4;
                g48 g48Var = this.b;
                switch (b22) {
                    case 0:
                        g48Var.h.a();
                        break;
                    case 1:
                        g48Var.d((g48Var.a + 1) % 3, true);
                        break;
                    case 2:
                        g48Var.h.b();
                        break;
                    case 3:
                        g48Var.h.t();
                        break;
                    default:
                        g48Var.h.D();
                        break;
                }
            }
        });
        imageView2.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
        addView(imageView2, nqh.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        f48 f48Var = new f48(context);
        this.f = f48Var;
        f48Var.setCurrent(true);
        final byte b5 = 4;
        f48Var.setOnClickListener(new View.OnClickListener(this) { // from class: c48
            public final /* synthetic */ g48 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                g48 g48Var = this.b;
                switch (b22) {
                    case 0:
                        g48Var.h.a();
                        break;
                    case 1:
                        g48Var.d((g48Var.a + 1) % 3, true);
                        break;
                    case 2:
                        g48Var.h.b();
                        break;
                    case 3:
                        g48Var.h.t();
                        break;
                    default:
                        g48Var.h.D();
                        break;
                }
            }
        });
        addView(f48Var, nqh.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = R.drawable.msg_add;
        }
        if (this.s != i) {
            this.s = i;
            nm.Q3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        f48 f48Var = this.f;
        rectF.set(nm.M(8.0f) + f48Var.getLeft(), f48Var.getTop(), nm.M(8.0f) + f48Var.getRight(), f48Var.getBottom());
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
        sa9 sa9Var = this.b;
        if (i2 == i) {
            pa9 animatedDrawable = sa9Var.getAnimatedDrawable();
            d48 d48Var = (d48) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                d48 d48Var2 = (d48) it.next();
                if (this.a == d48Var2.b) {
                    d48Var = d48Var2;
                    break;
                }
            }
            animatedDrawable.I(d48Var.d);
            animatedDrawable.L(d48Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        d48 d48Var3 = (d48) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            d48 d48Var4 = (d48) it2.next();
            if (i2 == d48Var4.a && this.a == d48Var4.b) {
                d48Var3 = d48Var4;
                break;
            }
        }
        pa9 animatedDrawable2 = sa9Var.getAnimatedDrawable();
        animatedDrawable2.I(d48Var3.c);
        animatedDrawable2.L(d48Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i != yv7.L5 || (str = this.w) == null) {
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
            nm.Q3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public m02 getEmojiButton() {
        return null;
    }

    public f48 getTypefaceCell() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.e().b(this, yv7.L5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.e().n(this, yv7.L5);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        f48 f48Var = this.f;
        f48Var.layout(measuredWidth - f48Var.getMeasuredWidth(), (getMeasuredHeight() - f48Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (f48Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            f48 f48Var = this.f;
            if (childAt == f48Var) {
                f48Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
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

    public void setDelegate(e48 e48Var) {
        this.h = e48Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        f48 f48Var = this.f;
        if (f48Var != null) {
            for (p48 p48Var : p48.a()) {
                if (p48Var.a.equals(str)) {
                    f48Var.setTypeface(p48Var.b());
                    String str2 = p48Var.c;
                    if (str2 == null) {
                        str2 = ki6.N0(p48Var.b);
                    }
                    f48Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(r48 r48Var) {
    }
}
