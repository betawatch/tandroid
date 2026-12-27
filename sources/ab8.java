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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ab8 extends FrameLayout implements m28 {
    public static final List x = Arrays.asList(new xa8(0, 1, 20, 0), new xa8(0, 2, 20, 40), new xa8(1, 0, 0, 20), new xa8(1, 2, 60, 40), new xa8(2, 0, 40, 20), new xa8(2, 1, 40, 60));
    public int a;
    public final ti9 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final za8 f;
    public ya8 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public ab8(Context context) {
        super(context);
        final byte b = 0;
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: wa8
            public final /* synthetic */ ab8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b2 = b;
                ab8 ab8Var = this.b;
                switch (b2) {
                    case 0:
                        ab8Var.h.a();
                        break;
                    case 1:
                        ab8Var.d((ab8Var.a + 1) % 3, true);
                        break;
                    case 2:
                        ab8Var.h.b();
                        break;
                    case 3:
                        ab8Var.h.t();
                        break;
                    default:
                        ab8Var.h.D();
                        break;
                }
            }
        });
        addView(view, hyg.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        ti9 ti9Var = new ti9(context);
        this.b = ti9Var;
        ti9Var.f(R.raw.photo_text_allign, 24, 24, null);
        qi9 animatedDrawable = ti9Var.getAnimatedDrawable();
        final byte b2 = 1;
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ti9Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        ti9Var.setOnClickListener(new View.OnClickListener(this) { // from class: wa8
            public final /* synthetic */ ab8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b2;
                ab8 ab8Var = this.b;
                switch (b22) {
                    case 0:
                        ab8Var.h.a();
                        break;
                    case 1:
                        ab8Var.d((ab8Var.a + 1) % 3, true);
                        break;
                    case 2:
                        ab8Var.h.b();
                        break;
                    case 3:
                        ab8Var.h.t();
                        break;
                    default:
                        ab8Var.h.D();
                        break;
                }
            }
        });
        ti9Var.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
        addView(ti9Var, hyg.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_text_outlined);
        imageView.setPadding(an.M(1.0f), an.M(1.0f), an.M(1.0f), an.M(1.0f));
        final byte b3 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: wa8
            public final /* synthetic */ ab8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b3;
                ab8 ab8Var = this.b;
                switch (b22) {
                    case 0:
                        ab8Var.h.a();
                        break;
                    case 1:
                        ab8Var.d((ab8Var.a + 1) % 3, true);
                        break;
                    case 2:
                        ab8Var.h.b();
                        break;
                    case 3:
                        ab8Var.h.t();
                        break;
                    default:
                        ab8Var.h.D();
                        break;
                }
            }
        });
        addView(imageView, hyg.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setImageResource(R.drawable.msg_add);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(fqd.d0(1090519039, 1, -1));
        final byte b4 = 3;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: wa8
            public final /* synthetic */ ab8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b4;
                ab8 ab8Var = this.b;
                switch (b22) {
                    case 0:
                        ab8Var.h.a();
                        break;
                    case 1:
                        ab8Var.d((ab8Var.a + 1) % 3, true);
                        break;
                    case 2:
                        ab8Var.h.b();
                        break;
                    case 3:
                        ab8Var.h.t();
                        break;
                    default:
                        ab8Var.h.D();
                        break;
                }
            }
        });
        imageView2.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
        addView(imageView2, hyg.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        za8 za8Var = new za8(context);
        this.f = za8Var;
        za8Var.setCurrent(true);
        final byte b5 = 4;
        za8Var.setOnClickListener(new View.OnClickListener(this) { // from class: wa8
            public final /* synthetic */ ab8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                ab8 ab8Var = this.b;
                switch (b22) {
                    case 0:
                        ab8Var.h.a();
                        break;
                    case 1:
                        ab8Var.d((ab8Var.a + 1) % 3, true);
                        break;
                    case 2:
                        ab8Var.h.b();
                        break;
                    case 3:
                        ab8Var.h.t();
                        break;
                    default:
                        ab8Var.h.D();
                        break;
                }
            }
        });
        addView(za8Var, hyg.p(-2, -2, 0.0f, 21));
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
        za8 za8Var = this.f;
        rectF.set(an.M(8.0f) + za8Var.getLeft(), za8Var.getTop(), an.M(8.0f) + za8Var.getRight(), za8Var.getBottom());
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
        ti9 ti9Var = this.b;
        if (i2 == i) {
            qi9 animatedDrawable = ti9Var.getAnimatedDrawable();
            xa8 xa8Var = (xa8) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                xa8 xa8Var2 = (xa8) it.next();
                if (this.a == xa8Var2.b) {
                    xa8Var = xa8Var2;
                    break;
                }
            }
            animatedDrawable.I(xa8Var.d);
            animatedDrawable.L(xa8Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        xa8 xa8Var3 = (xa8) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            xa8 xa8Var4 = (xa8) it2.next();
            if (i2 == xa8Var4.a && this.a == xa8Var4.b) {
                xa8Var3 = xa8Var4;
                break;
            }
        }
        qi9 animatedDrawable2 = ti9Var.getAnimatedDrawable();
        animatedDrawable2.I(xa8Var3.c);
        animatedDrawable2.L(xa8Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i != q28.L5 || (str = this.w) == null) {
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

    public g22 getEmojiButton() {
        return null;
    }

    public za8 getTypefaceCell() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.e().b(this, q28.L5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.e().n(this, q28.L5);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        za8 za8Var = this.f;
        za8Var.layout(measuredWidth - za8Var.getMeasuredWidth(), (getMeasuredHeight() - za8Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (za8Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            za8 za8Var = this.f;
            if (childAt == za8Var) {
                za8Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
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

    public void setDelegate(ya8 ya8Var) {
        this.h = ya8Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        za8 za8Var = this.f;
        if (za8Var != null) {
            for (jb8 jb8Var : jb8.a()) {
                if (jb8Var.a.equals(str)) {
                    za8Var.setTypeface(jb8Var.b());
                    String str2 = jb8Var.c;
                    if (str2 == null) {
                        str2 = oo6.N0(jb8Var.b);
                    }
                    za8Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(lb8 lb8Var) {
    }
}
