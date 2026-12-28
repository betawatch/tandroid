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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class gn9 extends an9 implements tie {
    public final ArrayList H;
    public en9 I;
    public int J;
    public int K;
    public final bv6 L;
    public final int n;
    public final wie r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final to9 x;
    public final TextView y;

    public gn9(int i, wie wieVar, Context context) {
        super(context);
        this.H = new ArrayList();
        this.L = new bv6(this, (byte) 22);
        this.n = i;
        this.r = wieVar;
        f(nm.M(16.0f), nm.M(4.0f), nm.M(16.0f), nm.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        final byte b = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, nqh.e(-1, -1, 23));
        to9 to9Var = new to9(R.drawable.msg_add, wieVar, context);
        to9Var.e = (byte) 19;
        to9Var.updateColors();
        this.x = to9Var;
        final byte b2 = 1;
        to9Var.setSelected(true);
        to9Var.setContentDescription(ki6.M0(2131754479, null));
        to9Var.setOnClickListener(new View.OnClickListener(this) { // from class: cn9
            public final /* synthetic */ gn9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                nm0 nm0Var;
                nm0 nm0Var2;
                byte b3 = b;
                gn9 gn9Var = this.b;
                switch (b3) {
                    case 0:
                        en9 en9Var = gn9Var.I;
                        if (en9Var != null && (nm0Var = gn9Var.a) != null) {
                            mq9 mq9Var = ((eq9) en9Var).a;
                            mq9Var.t3(false);
                            mq9Var.s3.i0(new jq9(mq9Var, nm0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        en9 en9Var2 = gn9Var.I;
                        if (en9Var2 != null && (nm0Var2 = gn9Var.a) != null) {
                            mq9 mq9Var2 = ((eq9) en9Var2).a;
                            mq9Var2.t3(false);
                            mq9Var2.s3.i0(new jq9(mq9Var2, nm0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(to9Var, nqh.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(ki6.M0(2131745573, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(nm.M(7.0f));
        textView.setPadding(nm.M(15.0f), 0, nm.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: cn9
            public final /* synthetic */ gn9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                nm0 nm0Var;
                nm0 nm0Var2;
                byte b3 = b2;
                gn9 gn9Var = this.b;
                switch (b3) {
                    case 0:
                        en9 en9Var = gn9Var.I;
                        if (en9Var != null && (nm0Var = gn9Var.a) != null) {
                            mq9 mq9Var = ((eq9) en9Var).a;
                            mq9Var.t3(false);
                            mq9Var.s3.i0(new jq9(mq9Var, nm0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        en9 en9Var2 = gn9Var.I;
                        if (en9Var2 != null && (nm0Var2 = gn9Var.a) != null) {
                            mq9 mq9Var2 = ((eq9) en9Var2).a;
                            mq9Var2.t3(false);
                            mq9Var2.s3.i0(new jq9(mq9Var2, nm0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(textView, nqh.e(-2, 38, 17));
        int i2 = aje.xi;
        int u0 = aje.u0(i2, wieVar);
        int s = aje.s(aje.u0(aje.X5, wieVar), aje.q1(0.1f, u0));
        cke.X(textView, i2, wieVar);
        textView.setBackground(aje.X(s, aje.q1(0.16f, u0), nm.M(19.0f), nm.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_add).mutate();
        cke.x(this, mutate, i2, wieVar, PorterDuff.Mode.SRC_IN);
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public static boolean g(View view, float f, float f2) {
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

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.X5));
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
    public final void i() {
        TL_iv.pageBlockButtonRow pageblockbuttonrow;
        int size;
        int i;
        ArrayList<TL_keyboard.PageButton> arrayList;
        LinearLayout linearLayout = this.w;
        linearLayout.removeAllViews();
        ArrayList arrayList2 = this.H;
        arrayList2.clear();
        nm0 nm0Var = this.a;
        if (nm0Var != null) {
            TL_iv.PageBlock pageBlock = nm0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                size = (pageblockbuttonrow != null || (arrayList = pageblockbuttonrow.buttons) == null) ? 0 : arrayList.size();
                i = 0;
                while (i < size) {
                    dn9 dn9Var = new dn9(this, getContext(), pageblockbuttonrow.buttons.get(i), i);
                    arrayList2.add(dn9Var);
                    linearLayout.addView(dn9Var, nqh.t(-2, -1, 16, i == 0 ? 0 : 7, 0, 0, 0));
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
        int M3 = (size2 <= 0 || size2 >= 8) ? 0 : nm.M(45.0f);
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
                int max2 = Math.max(0, max - (nm.M(7.0f) * i6));
                int[] iArr = new int[size3];
                int i7 = 0;
                for (int i8 = 0; i8 < size3; i8++) {
                    dn9 dn9Var = (dn9) arrayList.get(i8);
                    dn9Var.getClass();
                    int max3 = Math.max(nm.M(34.0f), dn9Var.a.h());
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
                        dn9 dn9Var2 = (dn9) arrayList.get(i18);
                        dn9Var2.getClass();
                        i17 += i19 - Math.max(nm.M(34.0f), dn9Var2.a.e());
                    }
                    if (i17 <= 0) {
                        for (int i20 = 0; i20 < size3; i20++) {
                            dn9 dn9Var3 = (dn9) arrayList.get(i20);
                            dn9Var3.getClass();
                            iArr[i20] = Math.max(nm.M(34.0f), dn9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i7 - max2, i17);
                        int i21 = 0;
                        int i22 = 0;
                        while (i21 < size3) {
                            int i23 = iArr[i21];
                            dn9 dn9Var4 = (dn9) arrayList.get(i21);
                            dn9Var4.getClass();
                            int max4 = i23 - Math.max(nm.M(34.0f), dn9Var4.a.e());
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
                    dn9 dn9Var5 = (dn9) arrayList.get(i24);
                    int i25 = iArr[i24];
                    cs9 cs9Var = dn9Var5.a;
                    cs9Var.e = Math.max(nm.M(34.0f), i25);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) dn9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i26 = layoutParams2.width;
                        int i27 = cs9Var.e;
                        if (i26 != i27) {
                            layoutParams2.width = i27;
                            dn9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((dn9) arrayList.get(0)).a.c();
            M2 = nm.M(8.0f);
        } else {
            M = nm.M(fna.S0 + 18);
            M2 = nm.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override // tie
    public final void updateColors() {
        this.x.updateColors();
        int i = aje.xi;
        wie wieVar = this.r;
        int u0 = aje.u0(i, wieVar);
        int i2 = aje.X5;
        int u02 = aje.u0(i2, wieVar);
        if (u0 == this.J && u02 == this.K) {
            return;
        }
        this.J = u0;
        this.K = u02;
        TextView textView = this.y;
        Drawable background = textView.getBackground();
        aje.G1(background, aje.s(u02, aje.q1(0.1f, u0)), false);
        aje.G1(background, aje.q1(0.16f, u0), true);
        textView.invalidate();
        bv6 bv6Var = this.L;
        removeCallbacks(bv6Var);
        postDelayed(bv6Var, 100L);
        try {
            if (getBackground() instanceof uo9) {
                ((uo9) getBackground()).a(aje.u0(i2, wieVar));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
