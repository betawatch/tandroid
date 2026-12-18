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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class av9 extends uu9 implements c6c {
    public final ArrayList H;
    public yu9 I;
    public int J;
    public int K;
    public final zi7 L;
    public final int n;
    public final f6c r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final pw9 x;
    public final TextView y;

    public av9(int i, f6c f6cVar, Context context) {
        super(context);
        this.H = new ArrayList();
        this.L = new zi7(this, (byte) 18);
        this.n = i;
        this.r = f6cVar;
        f(cm.M(16.0f), cm.M(4.0f), cm.M(16.0f), cm.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        final byte b = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, zdf.e(-1, -1, 23));
        pw9 pw9Var = new pw9(R.drawable.msg_add, f6cVar, context);
        pw9Var.e = (byte) 19;
        pw9Var.updateColors();
        this.x = pw9Var;
        final byte b2 = 1;
        pw9Var.setSelected(true);
        pw9Var.setContentDescription(on6.M0(2131754479, null));
        pw9Var.setOnClickListener(new View.OnClickListener(this) { // from class: wu9
            public final /* synthetic */ av9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                mm0 mm0Var;
                mm0 mm0Var2;
                byte b3 = b;
                av9 av9Var = this.b;
                switch (b3) {
                    case 0:
                        yu9 yu9Var = av9Var.I;
                        if (yu9Var != null && (mm0Var = av9Var.a) != null) {
                            ky9 ky9Var = ((cy9) yu9Var).a;
                            ky9Var.r3(false);
                            ky9Var.t3.S(new hy9(ky9Var, mm0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        yu9 yu9Var2 = av9Var.I;
                        if (yu9Var2 != null && (mm0Var2 = av9Var.a) != null) {
                            ky9 ky9Var2 = ((cy9) yu9Var2).a;
                            ky9Var2.r3(false);
                            ky9Var2.t3.S(new hy9(ky9Var2, mm0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(pw9Var, zdf.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(on6.M0(2131745615, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cm.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(cm.M(7.0f));
        textView.setPadding(cm.M(15.0f), 0, cm.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: wu9
            public final /* synthetic */ av9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                mm0 mm0Var;
                mm0 mm0Var2;
                byte b3 = b2;
                av9 av9Var = this.b;
                switch (b3) {
                    case 0:
                        yu9 yu9Var = av9Var.I;
                        if (yu9Var != null && (mm0Var = av9Var.a) != null) {
                            ky9 ky9Var = ((cy9) yu9Var).a;
                            ky9Var.r3(false);
                            ky9Var.t3.S(new hy9(ky9Var, mm0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        yu9 yu9Var2 = av9Var.I;
                        if (yu9Var2 != null && (mm0Var2 = av9Var.a) != null) {
                            ky9 ky9Var2 = ((cy9) yu9Var2).a;
                            ky9Var2.r3(false);
                            ky9Var2.t3.S(new hy9(ky9Var2, mm0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(textView, zdf.e(-2, 38, 17));
        int i2 = j6c.xi;
        int u0 = j6c.u0(i2, f6cVar);
        int s = j6c.s(j6c.u0(j6c.X5, f6cVar), j6c.p1(0.1f, u0));
        m7c.X(textView, i2, f6cVar);
        textView.setBackground(j6c.W(s, j6c.p1(0.16f, u0), cm.M(19.0f), cm.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_add).mutate();
        m7c.x(this, mutate, i2, f6cVar, PorterDuff.Mode.SRC_IN);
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

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.X5));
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
    public final void h() {
        TL_iv.pageBlockButtonRow pageblockbuttonrow;
        int size;
        int i;
        ArrayList<TL_keyboard.PageButton> arrayList;
        LinearLayout linearLayout = this.w;
        linearLayout.removeAllViews();
        ArrayList arrayList2 = this.H;
        arrayList2.clear();
        mm0 mm0Var = this.a;
        if (mm0Var != null) {
            TL_iv.PageBlock pageBlock = mm0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                size = (pageblockbuttonrow != null || (arrayList = pageblockbuttonrow.buttons) == null) ? 0 : arrayList.size();
                i = 0;
                while (i < size) {
                    xu9 xu9Var = new xu9(this, getContext(), pageblockbuttonrow.buttons.get(i), i);
                    arrayList2.add(xu9Var);
                    linearLayout.addView(xu9Var, zdf.t(-2, -1, 16, i == 0 ? 0 : 7, 0, 0, 0));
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
        int M3 = (size2 <= 0 || size2 >= 8) ? 0 : cm.M(45.0f);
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
                int max2 = Math.max(0, max - (cm.M(7.0f) * i6));
                int[] iArr = new int[size3];
                int i7 = 0;
                for (int i8 = 0; i8 < size3; i8++) {
                    xu9 xu9Var = (xu9) arrayList.get(i8);
                    xu9Var.getClass();
                    int max3 = Math.max(cm.M(34.0f), xu9Var.a.h());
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
                        xu9 xu9Var2 = (xu9) arrayList.get(i18);
                        xu9Var2.getClass();
                        i17 += i19 - Math.max(cm.M(34.0f), xu9Var2.a.e());
                    }
                    if (i17 <= 0) {
                        for (int i20 = 0; i20 < size3; i20++) {
                            xu9 xu9Var3 = (xu9) arrayList.get(i20);
                            xu9Var3.getClass();
                            iArr[i20] = Math.max(cm.M(34.0f), xu9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i7 - max2, i17);
                        int i21 = 0;
                        int i22 = 0;
                        while (i21 < size3) {
                            int i23 = iArr[i21];
                            xu9 xu9Var4 = (xu9) arrayList.get(i21);
                            xu9Var4.getClass();
                            int max4 = i23 - Math.max(cm.M(34.0f), xu9Var4.a.e());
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
                    xu9 xu9Var5 = (xu9) arrayList.get(i24);
                    int i25 = iArr[i24];
                    zz9 zz9Var = xu9Var5.a;
                    zz9Var.e = Math.max(cm.M(34.0f), i25);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) xu9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i26 = layoutParams2.width;
                        int i27 = zz9Var.e;
                        if (i26 != i27) {
                            layoutParams2.width = i27;
                            xu9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((xu9) arrayList.get(0)).a.c();
            M2 = cm.M(8.0f);
        } else {
            M = cm.M(hwa.S0 + 18);
            M2 = cm.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override // c6c
    public final void updateColors() {
        this.x.updateColors();
        int i = j6c.xi;
        f6c f6cVar = this.r;
        int u0 = j6c.u0(i, f6cVar);
        int i2 = j6c.X5;
        int u02 = j6c.u0(i2, f6cVar);
        if (u0 == this.J && u02 == this.K) {
            return;
        }
        this.J = u0;
        this.K = u02;
        TextView textView = this.y;
        Drawable background = textView.getBackground();
        j6c.F1(background, j6c.s(u02, j6c.p1(0.1f, u0)), false);
        j6c.F1(background, j6c.p1(0.16f, u0), true);
        textView.invalidate();
        zi7 zi7Var = this.L;
        removeCallbacks(zi7Var);
        postDelayed(zi7Var, 100L);
        try {
            if (getBackground() instanceof qw9) {
                ((qw9) getBackground()).a(j6c.u0(i2, f6cVar));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
