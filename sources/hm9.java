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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class hm9 extends bm9 implements kvb {
    public final ArrayList E;
    public fm9 F;
    public int G;
    public int H;
    public final q97 I;
    public final int n;
    public final nvb r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final un9 x;
    public final TextView y;

    public hm9(int i, nvb nvbVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new q97(this, (byte) 19);
        this.n = i;
        this.r = nvbVar;
        f(ul.M(16.0f), ul.M(4.0f), ul.M(16.0f), ul.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        final byte b = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, n0f.e(-1, -1, 23));
        un9 un9Var = new un9(R.drawable.msg_add, nvbVar, context);
        un9Var.e = (byte) 19;
        un9Var.updateColors();
        this.x = un9Var;
        final byte b2 = 1;
        un9Var.setSelected(true);
        un9Var.setContentDescription(fg6.M0(2131754479, null));
        un9Var.setOnClickListener(new View.OnClickListener(this) { // from class: dm9
            public final /* synthetic */ hm9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ql0 ql0Var;
                ql0 ql0Var2;
                byte b3 = b;
                hm9 hm9Var = this.b;
                switch (b3) {
                    case 0:
                        fm9 fm9Var = hm9Var.F;
                        if (fm9Var != null && (ql0Var = hm9Var.a) != null) {
                            op9 op9Var = ((gp9) fm9Var).a;
                            op9Var.r3(false);
                            op9Var.q3.L(new lp9(op9Var, ql0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        fm9 fm9Var2 = hm9Var.F;
                        if (fm9Var2 != null && (ql0Var2 = hm9Var.a) != null) {
                            op9 op9Var2 = ((gp9) fm9Var2).a;
                            op9Var2.r3(false);
                            op9Var2.q3.L(new lp9(op9Var2, ql0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(un9Var, n0f.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(fg6.M0(2131745684, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ul.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(ul.M(7.0f));
        textView.setPadding(ul.M(15.0f), 0, ul.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: dm9
            public final /* synthetic */ hm9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ql0 ql0Var;
                ql0 ql0Var2;
                byte b3 = b2;
                hm9 hm9Var = this.b;
                switch (b3) {
                    case 0:
                        fm9 fm9Var = hm9Var.F;
                        if (fm9Var != null && (ql0Var = hm9Var.a) != null) {
                            op9 op9Var = ((gp9) fm9Var).a;
                            op9Var.r3(false);
                            op9Var.q3.L(new lp9(op9Var, ql0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        fm9 fm9Var2 = hm9Var.F;
                        if (fm9Var2 != null && (ql0Var2 = hm9Var.a) != null) {
                            op9 op9Var2 = ((gp9) fm9Var2).a;
                            op9Var2.r3(false);
                            op9Var2.q3.L(new lp9(op9Var2, ql0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(textView, n0f.e(-2, 38, 17));
        int i2 = svb.Di;
        int w0 = svb.w0(i2, nvbVar);
        int v = svb.v(svb.w0(svb.d6, nvbVar), svb.r1(0.1f, w0));
        qwb.X(textView, i2, nvbVar);
        textView.setBackground(svb.Z(v, svb.r1(0.16f, w0), ul.M(19.0f), ul.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_add).mutate();
        qwb.x(this, mutate, i2, nvbVar, PorterDuff.Mode.SRC_IN);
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

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.d6));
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
        ArrayList arrayList2 = this.E;
        arrayList2.clear();
        ql0 ql0Var = this.a;
        if (ql0Var != null) {
            TL_iv.PageBlock pageBlock = ql0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                size = (pageblockbuttonrow != null || (arrayList = pageblockbuttonrow.buttons) == null) ? 0 : arrayList.size();
                i = 0;
                while (i < size) {
                    em9 em9Var = new em9(this, getContext(), pageblockbuttonrow.buttons.get(i), i);
                    arrayList2.add(em9Var);
                    linearLayout.addView(em9Var, n0f.t(-2, -1, 16, i == 0 ? 0 : 7, 0, 0, 0));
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
        ArrayList arrayList = this.E;
        int size2 = arrayList.size();
        int M3 = (size2 <= 0 || size2 >= 8) ? 0 : ul.M(45.0f);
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
                int max2 = Math.max(0, max - (ul.M(7.0f) * i6));
                int[] iArr = new int[size3];
                int i7 = 0;
                for (int i8 = 0; i8 < size3; i8++) {
                    em9 em9Var = (em9) arrayList.get(i8);
                    em9Var.getClass();
                    int max3 = Math.max(ul.M(34.0f), em9Var.a.h());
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
                        em9 em9Var2 = (em9) arrayList.get(i18);
                        em9Var2.getClass();
                        i17 += i19 - Math.max(ul.M(34.0f), em9Var2.a.e());
                    }
                    if (i17 <= 0) {
                        for (int i20 = 0; i20 < size3; i20++) {
                            em9 em9Var3 = (em9) arrayList.get(i20);
                            em9Var3.getClass();
                            iArr[i20] = Math.max(ul.M(34.0f), em9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i7 - max2, i17);
                        int i21 = 0;
                        int i22 = 0;
                        while (i21 < size3) {
                            int i23 = iArr[i21];
                            em9 em9Var4 = (em9) arrayList.get(i21);
                            em9Var4.getClass();
                            int max4 = i23 - Math.max(ul.M(34.0f), em9Var4.a.e());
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
                    em9 em9Var5 = (em9) arrayList.get(i24);
                    int i25 = iArr[i24];
                    dr9 dr9Var = em9Var5.a;
                    dr9Var.e = Math.max(ul.M(34.0f), i25);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) em9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i26 = layoutParams2.width;
                        int i27 = dr9Var.e;
                        if (i26 != i27) {
                            layoutParams2.width = i27;
                            em9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((em9) arrayList.get(0)).a.c();
            M2 = ul.M(8.0f);
        } else {
            M = ul.M(fma.R0 + 18);
            M2 = ul.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override // kvb
    public final void updateColors() {
        this.x.updateColors();
        int i = svb.Di;
        nvb nvbVar = this.r;
        int w0 = svb.w0(i, nvbVar);
        int i2 = svb.d6;
        int w02 = svb.w0(i2, nvbVar);
        if (w0 == this.G && w02 == this.H) {
            return;
        }
        this.G = w0;
        this.H = w02;
        TextView textView = this.y;
        Drawable background = textView.getBackground();
        svb.H1(background, svb.v(w02, svb.r1(0.1f, w0)), false);
        svb.H1(background, svb.r1(0.16f, w0), true);
        textView.invalidate();
        q97 q97Var = this.I;
        removeCallbacks(q97Var);
        postDelayed(q97Var, 100L);
        try {
            if (getBackground() instanceof vn9) {
                ((vn9) getBackground()).a(svb.w0(i2, nvbVar));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
