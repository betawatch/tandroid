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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jx7 extends FrameLayout implements ap7 {
    public static final List x = Arrays.asList(new gx7(0, 1, 20, 0), new gx7(0, 2, 20, 40), new gx7(1, 0, 0, 20), new gx7(1, 2, 60, 40), new gx7(2, 0, 40, 20), new gx7(2, 1, 40, 60));
    public int a;
    public final m49 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final ix7 f;
    public hx7 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public jx7(Context context) {
        super(context);
        final byte b = 0;
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: fx7
            public final /* synthetic */ jx7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b2 = b;
                jx7 jx7Var = this.b;
                switch (b2) {
                    case 0:
                        jx7Var.h.a();
                        break;
                    case 1:
                        jx7Var.d((jx7Var.a + 1) % 3, true);
                        break;
                    case 2:
                        jx7Var.h.b();
                        break;
                    case 3:
                        jx7Var.h.t();
                        break;
                    default:
                        jx7Var.h.D();
                        break;
                }
            }
        });
        addView(view, que.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        m49 m49Var = new m49(context);
        this.b = m49Var;
        m49Var.f(R.raw.photo_text_allign, 24, 24, null);
        j49 animatedDrawable = m49Var.getAnimatedDrawable();
        final byte b2 = 1;
        animatedDrawable.h = true;
        animatedDrawable.K(20);
        animatedDrawable.H(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        m49Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        m49Var.setOnClickListener(new View.OnClickListener(this) { // from class: fx7
            public final /* synthetic */ jx7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b2;
                jx7 jx7Var = this.b;
                switch (b22) {
                    case 0:
                        jx7Var.h.a();
                        break;
                    case 1:
                        jx7Var.d((jx7Var.a + 1) % 3, true);
                        break;
                    case 2:
                        jx7Var.h.b();
                        break;
                    case 3:
                        jx7Var.h.t();
                        break;
                    default:
                        jx7Var.h.D();
                        break;
                }
            }
        });
        m49Var.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
        addView(m49Var, que.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_text_outlined);
        imageView.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
        final byte b3 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: fx7
            public final /* synthetic */ jx7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b3;
                jx7 jx7Var = this.b;
                switch (b22) {
                    case 0:
                        jx7Var.h.a();
                        break;
                    case 1:
                        jx7Var.d((jx7Var.a + 1) % 3, true);
                        break;
                    case 2:
                        jx7Var.h.b();
                        break;
                    case 3:
                        jx7Var.h.t();
                        break;
                    default:
                        jx7Var.h.D();
                        break;
                }
            }
        });
        addView(imageView, que.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setImageResource(R.drawable.msg_add);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(pqb.f0(1090519039, 1, -1));
        final byte b4 = 3;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: fx7
            public final /* synthetic */ jx7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b4;
                jx7 jx7Var = this.b;
                switch (b22) {
                    case 0:
                        jx7Var.h.a();
                        break;
                    case 1:
                        jx7Var.d((jx7Var.a + 1) % 3, true);
                        break;
                    case 2:
                        jx7Var.h.b();
                        break;
                    case 3:
                        jx7Var.h.t();
                        break;
                    default:
                        jx7Var.h.D();
                        break;
                }
            }
        });
        imageView2.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
        addView(imageView2, que.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ix7 ix7Var = new ix7(context);
        this.f = ix7Var;
        ix7Var.setCurrent(true);
        final byte b5 = 4;
        ix7Var.setOnClickListener(new View.OnClickListener(this) { // from class: fx7
            public final /* synthetic */ jx7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                jx7 jx7Var = this.b;
                switch (b22) {
                    case 0:
                        jx7Var.h.a();
                        break;
                    case 1:
                        jx7Var.d((jx7Var.a + 1) % 3, true);
                        break;
                    case 2:
                        jx7Var.h.b();
                        break;
                    case 3:
                        jx7Var.h.t();
                        break;
                    default:
                        jx7Var.h.D();
                        break;
                }
            }
        });
        addView(ix7Var, que.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = R.drawable.msg_add;
        }
        if (this.s != i) {
            this.s = i;
            gl.M3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        ix7 ix7Var = this.f;
        rectF.set(gl.M(8.0f) + ix7Var.getLeft(), ix7Var.getTop(), gl.M(8.0f) + ix7Var.getRight(), ix7Var.getBottom());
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
        m49 m49Var = this.b;
        if (i2 == i) {
            j49 animatedDrawable = m49Var.getAnimatedDrawable();
            gx7 gx7Var = (gx7) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                gx7 gx7Var2 = (gx7) it.next();
                if (this.a == gx7Var2.b) {
                    gx7Var = gx7Var2;
                    break;
                }
            }
            animatedDrawable.H(gx7Var.d);
            animatedDrawable.K(gx7Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        gx7 gx7Var3 = (gx7) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            gx7 gx7Var4 = (gx7) it2.next();
            if (i2 == gx7Var4.a && this.a == gx7Var4.b) {
                gx7Var3 = gx7Var4;
                break;
            }
        }
        j49 animatedDrawable2 = m49Var.getAnimatedDrawable();
        animatedDrawable2.H(gx7Var3.c);
        animatedDrawable2.K(gx7Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i != ep7.F5 || (str = this.w) == null) {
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
            gl.M3(imageView, i2);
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

    public ix7 getTypefaceCell() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.e().b(this, ep7.F5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.e().n(this, ep7.F5);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        ix7 ix7Var = this.f;
        ix7Var.layout(measuredWidth - ix7Var.getMeasuredWidth(), (getMeasuredHeight() - ix7Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (ix7Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            ix7 ix7Var = this.f;
            if (childAt == ix7Var) {
                ix7Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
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

    public void setDelegate(hx7 hx7Var) {
        this.h = hx7Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        ix7 ix7Var = this.f;
        if (ix7Var != null) {
            for (sx7 sx7Var : sx7.a()) {
                if (sx7Var.a.equals(str)) {
                    ix7Var.setTypeface(sx7Var.b());
                    String str2 = sx7Var.c;
                    if (str2 == null) {
                        str2 = sc6.N0(sx7Var.b);
                    }
                    ix7Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(ux7 ux7Var) {
    }
}
