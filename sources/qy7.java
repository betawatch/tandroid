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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qy7 extends FrameLayout implements hq7 {
    public static final List x = Arrays.asList(new ny7(0, 1, 20, 0), new ny7(0, 2, 20, 40), new ny7(1, 0, 0, 20), new ny7(1, 2, 60, 40), new ny7(2, 0, 40, 20), new ny7(2, 1, 40, 60));
    public int a;
    public final s59 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final py7 f;
    public oy7 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public qy7(Context context) {
        super(context);
        final byte b = 0;
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: my7
            public final /* synthetic */ qy7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b2 = b;
                qy7 qy7Var = this.b;
                switch (b2) {
                    case 0:
                        qy7Var.h.a();
                        break;
                    case 1:
                        qy7Var.d((qy7Var.a + 1) % 3, true);
                        break;
                    case 2:
                        qy7Var.h.b();
                        break;
                    case 3:
                        qy7Var.h.t();
                        break;
                    default:
                        qy7Var.h.D();
                        break;
                }
            }
        });
        addView(view, rwe.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        s59 s59Var = new s59(context);
        this.b = s59Var;
        s59Var.f(R.raw.photo_text_allign, 24, 24, null);
        p59 animatedDrawable = s59Var.getAnimatedDrawable();
        final byte b2 = 1;
        animatedDrawable.h = true;
        animatedDrawable.K(20);
        animatedDrawable.H(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        s59Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        s59Var.setOnClickListener(new View.OnClickListener(this) { // from class: my7
            public final /* synthetic */ qy7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b2;
                qy7 qy7Var = this.b;
                switch (b22) {
                    case 0:
                        qy7Var.h.a();
                        break;
                    case 1:
                        qy7Var.d((qy7Var.a + 1) % 3, true);
                        break;
                    case 2:
                        qy7Var.h.b();
                        break;
                    case 3:
                        qy7Var.h.t();
                        break;
                    default:
                        qy7Var.h.D();
                        break;
                }
            }
        });
        s59Var.setPadding(hl.M(2.0f), hl.M(2.0f), hl.M(2.0f), hl.M(2.0f));
        addView(s59Var, rwe.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_text_outlined);
        imageView.setPadding(hl.M(1.0f), hl.M(1.0f), hl.M(1.0f), hl.M(1.0f));
        final byte b3 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: my7
            public final /* synthetic */ qy7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b3;
                qy7 qy7Var = this.b;
                switch (b22) {
                    case 0:
                        qy7Var.h.a();
                        break;
                    case 1:
                        qy7Var.d((qy7Var.a + 1) % 3, true);
                        break;
                    case 2:
                        qy7Var.h.b();
                        break;
                    case 3:
                        qy7Var.h.t();
                        break;
                    default:
                        qy7Var.h.D();
                        break;
                }
            }
        });
        addView(imageView, rwe.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setImageResource(R.drawable.msg_add);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(xrb.f0(1090519039, 1, -1));
        final byte b4 = 3;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: my7
            public final /* synthetic */ qy7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b4;
                qy7 qy7Var = this.b;
                switch (b22) {
                    case 0:
                        qy7Var.h.a();
                        break;
                    case 1:
                        qy7Var.d((qy7Var.a + 1) % 3, true);
                        break;
                    case 2:
                        qy7Var.h.b();
                        break;
                    case 3:
                        qy7Var.h.t();
                        break;
                    default:
                        qy7Var.h.D();
                        break;
                }
            }
        });
        imageView2.setPadding(hl.M(2.0f), hl.M(2.0f), hl.M(2.0f), hl.M(2.0f));
        addView(imageView2, rwe.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        py7 py7Var = new py7(context);
        this.f = py7Var;
        py7Var.setCurrent(true);
        final byte b5 = 4;
        py7Var.setOnClickListener(new View.OnClickListener(this) { // from class: my7
            public final /* synthetic */ qy7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                qy7 qy7Var = this.b;
                switch (b22) {
                    case 0:
                        qy7Var.h.a();
                        break;
                    case 1:
                        qy7Var.d((qy7Var.a + 1) % 3, true);
                        break;
                    case 2:
                        qy7Var.h.b();
                        break;
                    case 3:
                        qy7Var.h.t();
                        break;
                    default:
                        qy7Var.h.D();
                        break;
                }
            }
        });
        addView(py7Var, rwe.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = R.drawable.msg_add;
        }
        if (this.s != i) {
            this.s = i;
            hl.M3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        py7 py7Var = this.f;
        rectF.set(hl.M(8.0f) + py7Var.getLeft(), py7Var.getTop(), hl.M(8.0f) + py7Var.getRight(), py7Var.getBottom());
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
        s59 s59Var = this.b;
        if (i2 == i) {
            p59 animatedDrawable = s59Var.getAnimatedDrawable();
            ny7 ny7Var = (ny7) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ny7 ny7Var2 = (ny7) it.next();
                if (this.a == ny7Var2.b) {
                    ny7Var = ny7Var2;
                    break;
                }
            }
            animatedDrawable.H(ny7Var.d);
            animatedDrawable.K(ny7Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        ny7 ny7Var3 = (ny7) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            ny7 ny7Var4 = (ny7) it2.next();
            if (i2 == ny7Var4.a && this.a == ny7Var4.b) {
                ny7Var3 = ny7Var4;
                break;
            }
        }
        p59 animatedDrawable2 = s59Var.getAnimatedDrawable();
        animatedDrawable2.H(ny7Var3.c);
        animatedDrawable2.K(ny7Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i != lq7.F5 || (str = this.w) == null) {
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
            hl.M3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public lz1 getEmojiButton() {
        return null;
    }

    public py7 getTypefaceCell() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.e().b(this, lq7.F5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.e().n(this, lq7.F5);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        py7 py7Var = this.f;
        py7Var.layout(measuredWidth - py7Var.getMeasuredWidth(), (getMeasuredHeight() - py7Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (py7Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            py7 py7Var = this.f;
            if (childAt == py7Var) {
                py7Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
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

    public void setDelegate(oy7 oy7Var) {
        this.h = oy7Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        py7 py7Var = this.f;
        if (py7Var != null) {
            for (zy7 zy7Var : zy7.a()) {
                if (zy7Var.a.equals(str)) {
                    py7Var.setTypeface(zy7Var.b());
                    String str2 = zy7Var.c;
                    if (str2 == null) {
                        str2 = xd6.N0(zy7Var.b);
                    }
                    py7Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(bz7 bz7Var) {
    }
}
