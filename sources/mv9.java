// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class mv9 extends gv9 implements ypd {
    public final ArrayList H;
    public kv9 I;
    public int J;
    public int K;
    public final mj7 L;
    public final int n;
    public final bqd r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final ax9 x;
    public final TextView y;

    public mv9(int i, bqd bqdVar, Context context) {
        super(context);
        this.H = new ArrayList();
        this.L = new mj7(this, (byte) 18);
        this.n = i;
        this.r = bqdVar;
        f(an.M(16.0f), an.M(4.0f), an.M(16.0f), an.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        final byte b = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, hyg.e(-1, -1, 23));
        ax9 ax9Var = new ax9(R.drawable.msg_add, bqdVar, context);
        ax9Var.e = (byte) 19;
        ax9Var.updateColors();
        this.x = ax9Var;
        final byte b2 = 1;
        ax9Var.setSelected(true);
        ax9Var.setContentDescription(oo6.M0(2131754479, null));
        ax9Var.setOnClickListener(new View.OnClickListener(this) { // from class: iv9
            public final /* synthetic */ mv9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jn0 jn0Var;
                jn0 jn0Var2;
                byte b3 = b;
                mv9 mv9Var = this.b;
                switch (b3) {
                    case 0:
                        kv9 kv9Var = mv9Var.I;
                        if (kv9Var != null && (jn0Var = mv9Var.a) != null) {
                            uy9 uy9Var = ((my9) kv9Var).a;
                            uy9Var.t3(false);
                            uy9Var.s3.H0(new ry9(uy9Var, jn0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        kv9 kv9Var2 = mv9Var.I;
                        if (kv9Var2 != null && (jn0Var2 = mv9Var.a) != null) {
                            uy9 uy9Var2 = ((my9) kv9Var2).a;
                            uy9Var2.t3(false);
                            uy9Var2.s3.H0(new ry9(uy9Var2, jn0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(ax9Var, hyg.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(oo6.M0(2131745573, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(an.M(7.0f));
        textView.setPadding(an.M(15.0f), 0, an.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: iv9
            public final /* synthetic */ mv9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jn0 jn0Var;
                jn0 jn0Var2;
                byte b3 = b2;
                mv9 mv9Var = this.b;
                switch (b3) {
                    case 0:
                        kv9 kv9Var = mv9Var.I;
                        if (kv9Var != null && (jn0Var = mv9Var.a) != null) {
                            uy9 uy9Var = ((my9) kv9Var).a;
                            uy9Var.t3(false);
                            uy9Var.s3.H0(new ry9(uy9Var, jn0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        kv9 kv9Var2 = mv9Var.I;
                        if (kv9Var2 != null && (jn0Var2 = mv9Var.a) != null) {
                            uy9 uy9Var2 = ((my9) kv9Var2).a;
                            uy9Var2.t3(false);
                            uy9Var2.s3.H0(new ry9(uy9Var2, jn0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(textView, hyg.e(-2, 38, 17));
        int i2 = fqd.xi;
        int u0 = fqd.u0(i2, bqdVar);
        int s = fqd.s(fqd.u0(fqd.X5, bqdVar), fqd.q1(0.1f, u0));
        hrd.X(textView, i2, bqdVar);
        textView.setBackground(fqd.X(s, fqd.q1(0.16f, u0), an.M(19.0f), an.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_add).mutate();
        hrd.x(this, mutate, i2, bqdVar, PorterDuff.Mode.SRC_IN);
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public static boolean h(View view, float f, float f2) {
        if (view.getVisibility() != 0) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        if (f >= iArr[0] && f <= view.getWidth() + r2) {
            if (f2 >= iArr[1] && f2 <= view.getHeight() + r0) {
                return true;
            }
        }
        return false;
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.X5));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j() {
        TL_iv.pageBlockButtonRow pageblockbuttonrow;
        int size;
        int i;
        ArrayList<TL_keyboard.PageButton> arrayList;
        LinearLayout linearLayout = this.w;
        linearLayout.removeAllViews();
        ArrayList arrayList2 = this.H;
        arrayList2.clear();
        jn0 jn0Var = this.a;
        if (jn0Var != null) {
            TL_iv.PageBlock pageBlock = jn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                size = (pageblockbuttonrow != null || (arrayList = pageblockbuttonrow.buttons) == null) ? 0 : arrayList.size();
                i = 0;
                while (i < size) {
                    jv9 jv9Var = new jv9(this, getContext(), pageblockbuttonrow.buttons.get(i), i);
                    arrayList2.add(jv9Var);
                    linearLayout.addView(jv9Var, hyg.t(-2, -1, 16, i == 0 ? 0 : 7, 0, 0, 0));
                    i++;
                }
                boolean z = size >= 8;
                this.s.setVisibility(size <= 0 ? 0 : 8);
                this.y.setVisibility(size != 0 ? 0 : 8);
                this.x.setVisibility((size > 0 || !z) ? 8 : 0);
                requestLayout();
            }
        }
        pageblockbuttonrow = null;
        if (pageblockbuttonrow != null) {
        }
        i = 0;
        while (i < size) {
        }
        if (size >= 8) {
        }
        this.s.setVisibility(size <= 0 ? 0 : 8);
        this.y.setVisibility(size != 0 ? 0 : 8);
        this.x.setVisibility((size > 0 || !z) ? 8 : 0);
        requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int M2;
        int i3;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        ArrayList arrayList = this.H;
        int size2 = arrayList.size();
        int M3 = (size2 <= 0 || size2 >= 8) ? 0 : an.M(45.0f);
        HorizontalScrollView horizontalScrollView = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) horizontalScrollView.getLayoutParams();
        if (layoutParams.rightMargin != M3) {
            layoutParams.rightMargin = M3;
            horizontalScrollView.setLayoutParams(layoutParams);
        }
        if (size2 > 0) {
            int max = Math.max(0, ((size - getPaddingLeft()) - getPaddingRight()) - M3);
            int size3 = arrayList.size();
            if (size3 != 0) {
                int i6 = size3 - 1;
                int max2 = Math.max(0, max - (an.M(7.0f) * i6));
                int[] iArr = new int[size3];
                int i7 = 0;
                for (int i8 = 0; i8 < size3; i8++) {
                    jv9 jv9Var = (jv9) arrayList.get(i8);
                    jv9Var.getClass();
                    int max3 = Math.max(an.M(34.0f), jv9Var.a.h());
                    iArr[i8] = max3;
                    i7 += max3;
                }
                if (i7 <= max2) {
                    boolean[] zArr = new boolean[size3];
                    int i9 = size3;
                    boolean z = true;
                    while (z && i9 > 0) {
                        int i10 = max2 / i9;
                        int i11 = i9;
                        boolean z2 = false;
                        for (int i12 = 0; i12 < size3; i12++) {
                            if (!zArr[i12] && (i5 = iArr[i12]) > i10) {
                                zArr[i12] = true;
                                max2 -= i5;
                                i11--;
                                z2 = true;
                            }
                        }
                        z = z2;
                        i9 = i11;
                    }
                    if (i9 > 0) {
                        int i13 = max2 / i9;
                        int i14 = max2 - (i9 * i13);
                        for (int i15 = 0; i15 < size3; i15++) {
                            if (!zArr[i15]) {
                                int i16 = i14 - 1;
                                iArr[i15] = (i14 > 0 ? 1 : 0) + i13;
                                i14 = i16;
                            }
                        }
                    }
                } else {
                    int i17 = 0;
                    for (int i18 = 0; i18 < size3; i18++) {
                        int i19 = iArr[i18];
                        jv9 jv9Var2 = (jv9) arrayList.get(i18);
                        jv9Var2.getClass();
                        i17 += i19 - Math.max(an.M(34.0f), jv9Var2.a.e());
                    }
                    if (i17 <= 0) {
                        for (int i20 = 0; i20 < size3; i20++) {
                            jv9 jv9Var3 = (jv9) arrayList.get(i20);
                            jv9Var3.getClass();
                            iArr[i20] = Math.max(an.M(34.0f), jv9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i7 - max2, i17);
                        int i21 = 0;
                        int i22 = 0;
                        while (i21 < size3) {
                            int i23 = iArr[i21];
                            jv9 jv9Var4 = (jv9) arrayList.get(i21);
                            jv9Var4.getClass();
                            int max4 = i23 - Math.max(an.M(34.0f), jv9Var4.a.e());
                            if (i21 == i6) {
                                i4 = min - i22;
                                i3 = min;
                            } else {
                                i3 = min;
                                i4 = (int) ((min * max4) / i17);
                            }
                            int min2 = Math.min(i4, max4);
                            iArr[i21] = iArr[i21] - min2;
                            i22 += min2;
                            i21++;
                            min = i3;
                        }
                    }
                }
                for (int i24 = 0; i24 < size3; i24++) {
                    jv9 jv9Var5 = (jv9) arrayList.get(i24);
                    int i25 = iArr[i24];
                    k0a k0aVar = jv9Var5.a;
                    k0aVar.e = Math.max(an.M(34.0f), i25);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) jv9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i26 = layoutParams2.width;
                        int i27 = k0aVar.e;
                        if (i26 != i27) {
                            layoutParams2.width = i27;
                            jv9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((jv9) arrayList.get(0)).a.c();
            M2 = an.M(8.0f);
        } else {
            M = an.M(pwa.S0 + 18);
            M2 = an.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override // ypd
    public final void updateColors() {
        this.x.updateColors();
        int i = fqd.xi;
        bqd bqdVar = this.r;
        int u0 = fqd.u0(i, bqdVar);
        int i2 = fqd.X5;
        int u02 = fqd.u0(i2, bqdVar);
        if (u0 == this.J && u02 == this.K) {
            return;
        }
        this.J = u0;
        this.K = u02;
        TextView textView = this.y;
        Drawable background = textView.getBackground();
        fqd.G1(background, fqd.s(u02, fqd.q1(0.1f, u0)), false);
        fqd.G1(background, fqd.q1(0.16f, u0), true);
        textView.invalidate();
        mj7 mj7Var = this.L;
        removeCallbacks(mj7Var);
        postDelayed(mj7Var, 100L);
        try {
            if (getBackground() instanceof cx9) {
                ((cx9) getBackground()).a(fqd.u0(i2, bqdVar));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
