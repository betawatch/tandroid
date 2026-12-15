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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class v38 extends FrameLayout implements kv7 {
    public static final List x = Arrays.asList(new s38(0, 1, 20, 0), new s38(0, 2, 20, 40), new s38(1, 0, 0, 20), new s38(1, 2, 60, 40), new s38(2, 0, 40, 20), new s38(2, 1, 40, 60));
    public int a;
    public final db9 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final u38 f;
    public t38 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public v38(Context context) {
        super(context);
        final byte b = 0;
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: r38
            public final /* synthetic */ v38 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b2 = b;
                v38 v38Var = this.b;
                switch (b2) {
                    case 0:
                        v38Var.h.a();
                        break;
                    case 1:
                        v38Var.d((v38Var.a + 1) % 3, true);
                        break;
                    case 2:
                        v38Var.h.b();
                        break;
                    case 3:
                        v38Var.h.t();
                        break;
                    default:
                        v38Var.h.D();
                        break;
                }
            }
        });
        addView(view, x2f.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        db9 db9Var = new db9(context);
        this.b = db9Var;
        db9Var.f(R.raw.photo_text_allign, 24, 24, null);
        ab9 animatedDrawable = db9Var.getAnimatedDrawable();
        final byte b2 = 1;
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        db9Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        db9Var.setOnClickListener(new View.OnClickListener(this) { // from class: r38
            public final /* synthetic */ v38 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b2;
                v38 v38Var = this.b;
                switch (b22) {
                    case 0:
                        v38Var.h.a();
                        break;
                    case 1:
                        v38Var.d((v38Var.a + 1) % 3, true);
                        break;
                    case 2:
                        v38Var.h.b();
                        break;
                    case 3:
                        v38Var.h.t();
                        break;
                    default:
                        v38Var.h.D();
                        break;
                }
            }
        });
        db9Var.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        addView(db9Var, x2f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_text_outlined);
        imageView.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
        final byte b3 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: r38
            public final /* synthetic */ v38 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b3;
                v38 v38Var = this.b;
                switch (b22) {
                    case 0:
                        v38Var.h.a();
                        break;
                    case 1:
                        v38Var.d((v38Var.a + 1) % 3, true);
                        break;
                    case 2:
                        v38Var.h.b();
                        break;
                    case 3:
                        v38Var.h.t();
                        break;
                    default:
                        v38Var.h.D();
                        break;
                }
            }
        });
        addView(imageView, x2f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setImageResource(R.drawable.msg_add);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(vxb.c0(1090519039, 1, -1));
        final byte b4 = 3;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: r38
            public final /* synthetic */ v38 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b4;
                v38 v38Var = this.b;
                switch (b22) {
                    case 0:
                        v38Var.h.a();
                        break;
                    case 1:
                        v38Var.d((v38Var.a + 1) % 3, true);
                        break;
                    case 2:
                        v38Var.h.b();
                        break;
                    case 3:
                        v38Var.h.t();
                        break;
                    default:
                        v38Var.h.D();
                        break;
                }
            }
        });
        imageView2.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        addView(imageView2, x2f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        u38 u38Var = new u38(context);
        this.f = u38Var;
        u38Var.setCurrent(true);
        final byte b5 = 4;
        u38Var.setOnClickListener(new View.OnClickListener(this) { // from class: r38
            public final /* synthetic */ v38 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                v38 v38Var = this.b;
                switch (b22) {
                    case 0:
                        v38Var.h.a();
                        break;
                    case 1:
                        v38Var.d((v38Var.a + 1) % 3, true);
                        break;
                    case 2:
                        v38Var.h.b();
                        break;
                    case 3:
                        v38Var.h.t();
                        break;
                    default:
                        v38Var.h.D();
                        break;
                }
            }
        });
        addView(u38Var, x2f.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = R.drawable.msg_add;
        }
        if (this.s != i) {
            this.s = i;
            bm.O3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        u38 u38Var = this.f;
        rectF.set(bm.M(8.0f) + u38Var.getLeft(), u38Var.getTop(), bm.M(8.0f) + u38Var.getRight(), u38Var.getBottom());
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
        db9 db9Var = this.b;
        if (i2 == i) {
            ab9 animatedDrawable = db9Var.getAnimatedDrawable();
            s38 s38Var = (s38) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                s38 s38Var2 = (s38) it.next();
                if (this.a == s38Var2.b) {
                    s38Var = s38Var2;
                    break;
                }
            }
            animatedDrawable.I(s38Var.d);
            animatedDrawable.L(s38Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        s38 s38Var3 = (s38) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            s38 s38Var4 = (s38) it2.next();
            if (i2 == s38Var4.a && this.a == s38Var4.b) {
                s38Var3 = s38Var4;
                break;
            }
        }
        ab9 animatedDrawable2 = db9Var.getAnimatedDrawable();
        animatedDrawable2.I(s38Var3.c);
        animatedDrawable2.L(s38Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i != ov7.H5 || (str = this.w) == null) {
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
            bm.O3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public p02 getEmojiButton() {
        return null;
    }

    public u38 getTypefaceCell() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov7.e().b(this, ov7.H5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.e().n(this, ov7.H5);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        u38 u38Var = this.f;
        u38Var.layout(measuredWidth - u38Var.getMeasuredWidth(), (getMeasuredHeight() - u38Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (u38Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            u38 u38Var = this.f;
            if (childAt == u38Var) {
                u38Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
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

    public void setDelegate(t38 t38Var) {
        this.h = t38Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        u38 u38Var = this.f;
        if (u38Var != null) {
            for (f48 f48Var : f48.a()) {
                if (f48Var.a.equals(str)) {
                    u38Var.setTypeface(f48Var.b());
                    String str2 = f48Var.c;
                    if (str2 == null) {
                        str2 = fi6.N0(f48Var.b);
                    }
                    u38Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(h48 h48Var) {
    }
}
