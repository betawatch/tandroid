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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class sw9 extends mw9 implements e8c {
    public final ArrayList H;
    public qw9 I;
    public int J;
    public int K;
    public final kk7 L;
    public final int n;
    public final h8c r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final gy9 x;
    public final TextView y;

    public sw9(int i, h8c h8cVar, Context context) {
        super(context);
        this.H = new ArrayList();
        this.L = new kk7(this, (byte) 18);
        this.n = i;
        this.r = h8cVar;
        f(cn.M(16.0f), cn.M(4.0f), cn.M(16.0f), cn.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        final byte b = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, mgf.e(-1, -1, 23));
        gy9 gy9Var = new gy9(R.drawable.msg_add, h8cVar, context);
        gy9Var.e = (byte) 19;
        gy9Var.updateColors();
        this.x = gy9Var;
        final byte b2 = 1;
        gy9Var.setSelected(true);
        gy9Var.setContentDescription(xo6.M0(2131754479, null));
        gy9Var.setOnClickListener(new View.OnClickListener(this) { // from class: ow9
            public final /* synthetic */ sw9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                nn0 nn0Var;
                nn0 nn0Var2;
                byte b3 = b;
                sw9 sw9Var = this.b;
                switch (b3) {
                    case 0:
                        qw9 qw9Var = sw9Var.I;
                        if (qw9Var != null && (nn0Var = sw9Var.a) != null) {
                            b0a b0aVar = ((tz9) qw9Var).a;
                            b0aVar.s3(false);
                            b0aVar.s3.Z(new yz9(b0aVar, nn0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        qw9 qw9Var2 = sw9Var.I;
                        if (qw9Var2 != null && (nn0Var2 = sw9Var.a) != null) {
                            b0a b0aVar2 = ((tz9) qw9Var2).a;
                            b0aVar2.s3(false);
                            b0aVar2.s3.Z(new yz9(b0aVar2, nn0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(gy9Var, mgf.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(xo6.M0(2131745570, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(cn.M(7.0f));
        textView.setPadding(cn.M(15.0f), 0, cn.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: ow9
            public final /* synthetic */ sw9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                nn0 nn0Var;
                nn0 nn0Var2;
                byte b3 = b2;
                sw9 sw9Var = this.b;
                switch (b3) {
                    case 0:
                        qw9 qw9Var = sw9Var.I;
                        if (qw9Var != null && (nn0Var = sw9Var.a) != null) {
                            b0a b0aVar = ((tz9) qw9Var).a;
                            b0aVar.s3(false);
                            b0aVar.s3.Z(new yz9(b0aVar, nn0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        qw9 qw9Var2 = sw9Var.I;
                        if (qw9Var2 != null && (nn0Var2 = sw9Var.a) != null) {
                            b0a b0aVar2 = ((tz9) qw9Var2).a;
                            b0aVar2.s3(false);
                            b0aVar2.s3.Z(new yz9(b0aVar2, nn0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(textView, mgf.e(-2, 38, 17));
        int i2 = l8c.xi;
        int u0 = l8c.u0(i2, h8cVar);
        int s = l8c.s(l8c.u0(l8c.X5, h8cVar), l8c.q1(0.1f, u0));
        n9c.X(textView, i2, h8cVar);
        textView.setBackground(l8c.X(s, l8c.q1(0.16f, u0), cn.M(19.0f), cn.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_add).mutate();
        n9c.x(this, mutate, i2, h8cVar, PorterDuff.Mode.SRC_IN);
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

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.X5));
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
        nn0 nn0Var = this.a;
        if (nn0Var != null) {
            TL_iv.PageBlock pageBlock = nn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                size = (pageblockbuttonrow != null || (arrayList = pageblockbuttonrow.buttons) == null) ? 0 : arrayList.size();
                i = 0;
                while (i < size) {
                    pw9 pw9Var = new pw9(this, getContext(), pageblockbuttonrow.buttons.get(i), i);
                    arrayList2.add(pw9Var);
                    linearLayout.addView(pw9Var, mgf.t(-2, -1, 16, i == 0 ? 0 : 7, 0, 0, 0));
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
        int M3 = (size2 <= 0 || size2 >= 8) ? 0 : cn.M(45.0f);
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
                int max2 = Math.max(0, max - (cn.M(7.0f) * i6));
                int[] iArr = new int[size3];
                int i7 = 0;
                for (int i8 = 0; i8 < size3; i8++) {
                    pw9 pw9Var = (pw9) arrayList.get(i8);
                    pw9Var.getClass();
                    int max3 = Math.max(cn.M(34.0f), pw9Var.a.h());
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
                        pw9 pw9Var2 = (pw9) arrayList.get(i18);
                        pw9Var2.getClass();
                        i17 += i19 - Math.max(cn.M(34.0f), pw9Var2.a.e());
                    }
                    if (i17 <= 0) {
                        for (int i20 = 0; i20 < size3; i20++) {
                            pw9 pw9Var3 = (pw9) arrayList.get(i20);
                            pw9Var3.getClass();
                            iArr[i20] = Math.max(cn.M(34.0f), pw9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i7 - max2, i17);
                        int i21 = 0;
                        int i22 = 0;
                        while (i21 < size3) {
                            int i23 = iArr[i21];
                            pw9 pw9Var4 = (pw9) arrayList.get(i21);
                            pw9Var4.getClass();
                            int max4 = i23 - Math.max(cn.M(34.0f), pw9Var4.a.e());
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
                    pw9 pw9Var5 = (pw9) arrayList.get(i24);
                    int i25 = iArr[i24];
                    q1a q1aVar = pw9Var5.a;
                    q1aVar.e = Math.max(cn.M(34.0f), i25);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) pw9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i26 = layoutParams2.width;
                        int i27 = q1aVar.e;
                        if (i26 != i27) {
                            layoutParams2.width = i27;
                            pw9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((pw9) arrayList.get(0)).a.c();
            M2 = cn.M(8.0f);
        } else {
            M = cn.M(yxa.S0 + 18);
            M2 = cn.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override // e8c
    public final void updateColors() {
        this.x.updateColors();
        int i = l8c.xi;
        h8c h8cVar = this.r;
        int u0 = l8c.u0(i, h8cVar);
        int i2 = l8c.X5;
        int u02 = l8c.u0(i2, h8cVar);
        if (u0 == this.J && u02 == this.K) {
            return;
        }
        this.J = u0;
        this.K = u02;
        TextView textView = this.y;
        Drawable background = textView.getBackground();
        l8c.G1(background, l8c.s(u02, l8c.q1(0.1f, u0)), false);
        l8c.G1(background, l8c.q1(0.16f, u0), true);
        textView.invalidate();
        kk7 kk7Var = this.L;
        removeCallbacks(kk7Var);
        postDelayed(kk7Var, 100L);
        try {
            if (getBackground() instanceof iy9) {
                ((iy9) getBackground()).a(l8c.u0(i2, h8cVar));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
