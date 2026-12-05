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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class s18 extends FrameLayout implements nt7 {
    public static final List x = Arrays.asList(new p18(0, 1, 20, 0), new p18(0, 2, 20, 40), new p18(1, 0, 0, 20), new p18(1, 2, 60, 40), new p18(2, 0, 40, 20), new p18(2, 1, 40, 60));
    public int a;
    public final x89 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final r18 f;
    public q18 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public s18(Context context) {
        super(context);
        final byte b = 0;
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: o18
            public final /* synthetic */ s18 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b2 = b;
                s18 s18Var = this.b;
                switch (b2) {
                    case 0:
                        s18Var.h.a();
                        break;
                    case 1:
                        s18Var.d((s18Var.a + 1) % 3, true);
                        break;
                    case 2:
                        s18Var.h.b();
                        break;
                    case 3:
                        s18Var.h.t();
                        break;
                    default:
                        s18Var.h.D();
                        break;
                }
            }
        });
        addView(view, j0f.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        x89 x89Var = new x89(context);
        this.b = x89Var;
        x89Var.f(R.raw.photo_text_allign, 24, 24, null);
        u89 animatedDrawable = x89Var.getAnimatedDrawable();
        final byte b2 = 1;
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        x89Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        x89Var.setOnClickListener(new View.OnClickListener(this) { // from class: o18
            public final /* synthetic */ s18 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b2;
                s18 s18Var = this.b;
                switch (b22) {
                    case 0:
                        s18Var.h.a();
                        break;
                    case 1:
                        s18Var.d((s18Var.a + 1) % 3, true);
                        break;
                    case 2:
                        s18Var.h.b();
                        break;
                    case 3:
                        s18Var.h.t();
                        break;
                    default:
                        s18Var.h.D();
                        break;
                }
            }
        });
        x89Var.setPadding(pl.M(2.0f), pl.M(2.0f), pl.M(2.0f), pl.M(2.0f));
        addView(x89Var, j0f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_text_outlined);
        imageView.setPadding(pl.M(1.0f), pl.M(1.0f), pl.M(1.0f), pl.M(1.0f));
        final byte b3 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: o18
            public final /* synthetic */ s18 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b3;
                s18 s18Var = this.b;
                switch (b22) {
                    case 0:
                        s18Var.h.a();
                        break;
                    case 1:
                        s18Var.d((s18Var.a + 1) % 3, true);
                        break;
                    case 2:
                        s18Var.h.b();
                        break;
                    case 3:
                        s18Var.h.t();
                        break;
                    default:
                        s18Var.h.D();
                        break;
                }
            }
        });
        addView(imageView, j0f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setImageResource(R.drawable.msg_add);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(lvb.f0(1090519039, 1, -1));
        final byte b4 = 3;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: o18
            public final /* synthetic */ s18 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b4;
                s18 s18Var = this.b;
                switch (b22) {
                    case 0:
                        s18Var.h.a();
                        break;
                    case 1:
                        s18Var.d((s18Var.a + 1) % 3, true);
                        break;
                    case 2:
                        s18Var.h.b();
                        break;
                    case 3:
                        s18Var.h.t();
                        break;
                    default:
                        s18Var.h.D();
                        break;
                }
            }
        });
        imageView2.setPadding(pl.M(2.0f), pl.M(2.0f), pl.M(2.0f), pl.M(2.0f));
        addView(imageView2, j0f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        r18 r18Var = new r18(context);
        this.f = r18Var;
        r18Var.setCurrent(true);
        final byte b5 = 4;
        r18Var.setOnClickListener(new View.OnClickListener(this) { // from class: o18
            public final /* synthetic */ s18 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                s18 s18Var = this.b;
                switch (b22) {
                    case 0:
                        s18Var.h.a();
                        break;
                    case 1:
                        s18Var.d((s18Var.a + 1) % 3, true);
                        break;
                    case 2:
                        s18Var.h.b();
                        break;
                    case 3:
                        s18Var.h.t();
                        break;
                    default:
                        s18Var.h.D();
                        break;
                }
            }
        });
        addView(r18Var, j0f.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = R.drawable.msg_add;
        }
        if (this.s != i) {
            this.s = i;
            pl.N3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        r18 r18Var = this.f;
        rectF.set(pl.M(8.0f) + r18Var.getLeft(), r18Var.getTop(), pl.M(8.0f) + r18Var.getRight(), r18Var.getBottom());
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
        x89 x89Var = this.b;
        if (i2 == i) {
            u89 animatedDrawable = x89Var.getAnimatedDrawable();
            p18 p18Var = (p18) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                p18 p18Var2 = (p18) it.next();
                if (this.a == p18Var2.b) {
                    p18Var = p18Var2;
                    break;
                }
            }
            animatedDrawable.I(p18Var.d);
            animatedDrawable.L(p18Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        p18 p18Var3 = (p18) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            p18 p18Var4 = (p18) it2.next();
            if (i2 == p18Var4.a && this.a == p18Var4.b) {
                p18Var3 = p18Var4;
                break;
            }
        }
        u89 animatedDrawable2 = x89Var.getAnimatedDrawable();
        animatedDrawable2.I(p18Var3.c);
        animatedDrawable2.L(p18Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i != rt7.H5 || (str = this.w) == null) {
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
            pl.N3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public j02 getEmojiButton() {
        return null;
    }

    public r18 getTypefaceCell() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.e().b(this, rt7.H5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.e().n(this, rt7.H5);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        r18 r18Var = this.f;
        r18Var.layout(measuredWidth - r18Var.getMeasuredWidth(), (getMeasuredHeight() - r18Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (r18Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            r18 r18Var = this.f;
            if (childAt == r18Var) {
                r18Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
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

    public void setDelegate(q18 q18Var) {
        this.h = q18Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        r18 r18Var = this.f;
        if (r18Var != null) {
            for (b28 b28Var : b28.a()) {
                if (b28Var.a.equals(str)) {
                    r18Var.setTypeface(b28Var.b());
                    String str2 = b28Var.c;
                    if (str2 == null) {
                        str2 = ag6.N0(b28Var.b);
                    }
                    r18Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(d28 d28Var) {
    }
}
