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
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class nj9 extends gj9 implements tue {
    public final ArrayList H;
    public lj9 I;
    public int J;
    public int K;
    public final js6 L;
    public final int n;
    public final wue r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final vk9 x;
    public final TextView y;

    public nj9(int i, wue wueVar, Context context) {
        super(context);
        this.H = new ArrayList();
        this.L = new js6(this, (byte) 22);
        this.n = i;
        this.r = wueVar;
        g(pm.M(16.0f), pm.M(4.0f), pm.M(16.0f), pm.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        final byte b = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, g2i.e(-1, -1, 23));
        vk9 vk9Var = new vk9(R.drawable.msg_add, wueVar, context);
        vk9Var.e = (byte) 19;
        vk9Var.updateColors();
        this.x = vk9Var;
        final byte b2 = 1;
        vk9Var.setSelected(true);
        vk9Var.setContentDescription(rf6.M0(2131754479, null));
        vk9Var.setOnClickListener(new View.OnClickListener(this) { // from class: ij9
            public final /* synthetic */ nj9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                hm0 hm0Var;
                hm0 hm0Var2;
                byte b3 = b;
                nj9 nj9Var = this.b;
                switch (b3) {
                    case 0:
                        lj9 lj9Var = nj9Var.I;
                        if (lj9Var != null && (hm0Var = nj9Var.a) != null) {
                            om9 om9Var = ((gm9) lj9Var).a;
                            om9Var.t3(false);
                            om9Var.s3.f0(new lm9(om9Var, hm0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        lj9 lj9Var2 = nj9Var.I;
                        if (lj9Var2 != null && (hm0Var2 = nj9Var.a) != null) {
                            om9 om9Var2 = ((gm9) lj9Var2).a;
                            om9Var2.t3(false);
                            om9Var2.s3.f0(new lm9(om9Var2, hm0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(vk9Var, g2i.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(rf6.M0(2131745540, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(pm.M(7.0f));
        textView.setPadding(pm.M(15.0f), 0, pm.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: ij9
            public final /* synthetic */ nj9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                hm0 hm0Var;
                hm0 hm0Var2;
                byte b3 = b2;
                nj9 nj9Var = this.b;
                switch (b3) {
                    case 0:
                        lj9 lj9Var = nj9Var.I;
                        if (lj9Var != null && (hm0Var = nj9Var.a) != null) {
                            om9 om9Var = ((gm9) lj9Var).a;
                            om9Var.t3(false);
                            om9Var.s3.f0(new lm9(om9Var, hm0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        lj9 lj9Var2 = nj9Var.I;
                        if (lj9Var2 != null && (hm0Var2 = nj9Var.a) != null) {
                            om9 om9Var2 = ((gm9) lj9Var2).a;
                            om9Var2.t3(false);
                            om9Var2.s3.f0(new lm9(om9Var2, hm0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(textView, g2i.e(-2, 38, 17));
        int i2 = ave.xi;
        int u0 = ave.u0(i2, wueVar);
        int s = ave.s(ave.u0(ave.X5, wueVar), ave.q1(0.1f, u0));
        bwe.X(textView, i2, wueVar);
        textView.setBackground(ave.X(s, ave.q1(0.16f, u0), pm.M(19.0f), pm.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_add).mutate();
        bwe.x(this, mutate, i2, wueVar, PorterDuff.Mode.SRC_IN);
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

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.X5));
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
        hkc hkcVar;
        int size;
        int i;
        ArrayList<TL_keyboard.PageButton> arrayList;
        LinearLayout linearLayout = this.w;
        linearLayout.removeAllViews();
        ArrayList arrayList2 = this.H;
        arrayList2.clear();
        hm0 hm0Var = this.a;
        if (hm0Var != null) {
            wjc wjcVar = hm0Var.b;
            if (wjcVar instanceof hkc) {
                hkcVar = (hkc) wjcVar;
                size = (hkcVar != null || (arrayList = hkcVar.buttons) == null) ? 0 : arrayList.size();
                i = 0;
                while (i < size) {
                    kj9 kj9Var = new kj9(this, getContext(), hkcVar.buttons.get(i), i);
                    arrayList2.add(kj9Var);
                    linearLayout.addView(kj9Var, g2i.t(-2, -1, 16, i == 0 ? 0 : 7, 0, 0, 0));
                    i++;
                }
                boolean z = size >= 8;
                this.s.setVisibility(size <= 0 ? 0 : 8);
                this.y.setVisibility(size != 0 ? 0 : 8);
                this.x.setVisibility((size > 0 || !z) ? 8 : 0);
                requestLayout();
            }
        }
        hkcVar = null;
        if (hkcVar != null) {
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
        int M3 = (size2 <= 0 || size2 >= 8) ? 0 : pm.M(45.0f);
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
                int max2 = Math.max(0, max - (pm.M(7.0f) * i6));
                int[] iArr = new int[size3];
                int i7 = 0;
                for (int i8 = 0; i8 < size3; i8++) {
                    kj9 kj9Var = (kj9) arrayList.get(i8);
                    kj9Var.getClass();
                    int max3 = Math.max(pm.M(34.0f), kj9Var.a.h());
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
                        kj9 kj9Var2 = (kj9) arrayList.get(i18);
                        kj9Var2.getClass();
                        i17 += i19 - Math.max(pm.M(34.0f), kj9Var2.a.e());
                    }
                    if (i17 <= 0) {
                        for (int i20 = 0; i20 < size3; i20++) {
                            kj9 kj9Var3 = (kj9) arrayList.get(i20);
                            kj9Var3.getClass();
                            iArr[i20] = Math.max(pm.M(34.0f), kj9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i7 - max2, i17);
                        int i21 = 0;
                        int i22 = 0;
                        while (i21 < size3) {
                            int i23 = iArr[i21];
                            kj9 kj9Var4 = (kj9) arrayList.get(i21);
                            kj9Var4.getClass();
                            int max4 = i23 - Math.max(pm.M(34.0f), kj9Var4.a.e());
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
                    kj9 kj9Var5 = (kj9) arrayList.get(i24);
                    int i25 = iArr[i24];
                    co9 co9Var = kj9Var5.a;
                    co9Var.e = Math.max(pm.M(34.0f), i25);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) kj9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i26 = layoutParams2.width;
                        int i27 = co9Var.e;
                        if (i26 != i27) {
                            layoutParams2.width = i27;
                            kj9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((kj9) arrayList.get(0)).a.c();
            M2 = pm.M(8.0f);
        } else {
            M = pm.M(oia.S0 + 18);
            M2 = pm.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override // tue
    public final void updateColors() {
        this.x.updateColors();
        int i = ave.xi;
        wue wueVar = this.r;
        int u0 = ave.u0(i, wueVar);
        int i2 = ave.X5;
        int u02 = ave.u0(i2, wueVar);
        if (u0 == this.J && u02 == this.K) {
            return;
        }
        this.J = u0;
        this.K = u02;
        TextView textView = this.y;
        Drawable background = textView.getBackground();
        ave.G1(background, ave.s(u02, ave.q1(0.1f, u0)), false);
        ave.G1(background, ave.q1(0.16f, u0), true);
        textView.invalidate();
        js6 js6Var = this.L;
        removeCallbacks(js6Var);
        postDelayed(js6Var, 100L);
        try {
            if (getBackground() instanceof wk9) {
                ((wk9) getBackground()).a(ave.u0(i2, wueVar));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
