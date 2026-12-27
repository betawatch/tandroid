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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class lw9 extends fw9 implements hrd {
    public final ArrayList H;
    public jw9 I;
    public int J;
    public int K;
    public final ak7 L;
    public final int n;
    public final krd r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final zx9 x;
    public final TextView y;

    public lw9(int i, krd krdVar, Context context) {
        super(context);
        this.H = new ArrayList();
        this.L = new ak7(this, (byte) 18);
        this.n = i;
        this.r = krdVar;
        f(an.M(16.0f), an.M(4.0f), an.M(16.0f), an.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        final byte b = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, tzg.e(-1, -1, 23));
        zx9 zx9Var = new zx9(R.drawable.msg_add, krdVar, context);
        zx9Var.e = (byte) 19;
        zx9Var.updateColors();
        this.x = zx9Var;
        final byte b2 = 1;
        zx9Var.setSelected(true);
        zx9Var.setContentDescription(qo6.M0(2131754479, null));
        zx9Var.setOnClickListener(new View.OnClickListener(this) { // from class: hw9
            public final /* synthetic */ lw9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jn0 jn0Var;
                jn0 jn0Var2;
                byte b3 = b;
                lw9 lw9Var = this.b;
                switch (b3) {
                    case 0:
                        jw9 jw9Var = lw9Var.I;
                        if (jw9Var != null && (jn0Var = lw9Var.a) != null) {
                            uz9 uz9Var = ((mz9) jw9Var).a;
                            uz9Var.t3(false);
                            uz9Var.s3.E0(new rz9(uz9Var, jn0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        jw9 jw9Var2 = lw9Var.I;
                        if (jw9Var2 != null && (jn0Var2 = lw9Var.a) != null) {
                            uz9 uz9Var2 = ((mz9) jw9Var2).a;
                            uz9Var2.t3(false);
                            uz9Var2.s3.E0(new rz9(uz9Var2, jn0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(zx9Var, tzg.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(qo6.M0(2131745573, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(an.M(7.0f));
        textView.setPadding(an.M(15.0f), 0, an.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: hw9
            public final /* synthetic */ lw9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jn0 jn0Var;
                jn0 jn0Var2;
                byte b3 = b2;
                lw9 lw9Var = this.b;
                switch (b3) {
                    case 0:
                        jw9 jw9Var = lw9Var.I;
                        if (jw9Var != null && (jn0Var = lw9Var.a) != null) {
                            uz9 uz9Var = ((mz9) jw9Var).a;
                            uz9Var.t3(false);
                            uz9Var.s3.E0(new rz9(uz9Var, jn0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        jw9 jw9Var2 = lw9Var.I;
                        if (jw9Var2 != null && (jn0Var2 = lw9Var.a) != null) {
                            uz9 uz9Var2 = ((mz9) jw9Var2).a;
                            uz9Var2.t3(false);
                            uz9Var2.s3.E0(new rz9(uz9Var2, jn0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(textView, tzg.e(-2, 38, 17));
        int i2 = ord.xi;
        int u0 = ord.u0(i2, krdVar);
        int s = ord.s(ord.u0(ord.X5, krdVar), ord.q1(0.1f, u0));
        qsd.X(textView, i2, krdVar);
        textView.setBackground(ord.X(s, ord.q1(0.16f, u0), an.M(19.0f), an.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_add).mutate();
        qsd.x(this, mutate, i2, krdVar, PorterDuff.Mode.SRC_IN);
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

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.X5));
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
                    iw9 iw9Var = new iw9(this, getContext(), pageblockbuttonrow.buttons.get(i), i);
                    arrayList2.add(iw9Var);
                    linearLayout.addView(iw9Var, tzg.t(-2, -1, 16, i == 0 ? 0 : 7, 0, 0, 0));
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
                    iw9 iw9Var = (iw9) arrayList.get(i8);
                    iw9Var.getClass();
                    int max3 = Math.max(an.M(34.0f), iw9Var.a.h());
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
                        iw9 iw9Var2 = (iw9) arrayList.get(i18);
                        iw9Var2.getClass();
                        i17 += i19 - Math.max(an.M(34.0f), iw9Var2.a.e());
                    }
                    if (i17 <= 0) {
                        for (int i20 = 0; i20 < size3; i20++) {
                            iw9 iw9Var3 = (iw9) arrayList.get(i20);
                            iw9Var3.getClass();
                            iArr[i20] = Math.max(an.M(34.0f), iw9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i7 - max2, i17);
                        int i21 = 0;
                        int i22 = 0;
                        while (i21 < size3) {
                            int i23 = iArr[i21];
                            iw9 iw9Var4 = (iw9) arrayList.get(i21);
                            iw9Var4.getClass();
                            int max4 = i23 - Math.max(an.M(34.0f), iw9Var4.a.e());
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
                    iw9 iw9Var5 = (iw9) arrayList.get(i24);
                    int i25 = iArr[i24];
                    j1a j1aVar = iw9Var5.a;
                    j1aVar.e = Math.max(an.M(34.0f), i25);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) iw9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i26 = layoutParams2.width;
                        int i27 = j1aVar.e;
                        if (i26 != i27) {
                            layoutParams2.width = i27;
                            iw9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((iw9) arrayList.get(0)).a.c();
            M2 = an.M(8.0f);
        } else {
            M = an.M(pxa.S0 + 18);
            M2 = an.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override // hrd
    public final void updateColors() {
        this.x.updateColors();
        int i = ord.xi;
        krd krdVar = this.r;
        int u0 = ord.u0(i, krdVar);
        int i2 = ord.X5;
        int u02 = ord.u0(i2, krdVar);
        if (u0 == this.J && u02 == this.K) {
            return;
        }
        this.J = u0;
        this.K = u02;
        TextView textView = this.y;
        Drawable background = textView.getBackground();
        ord.G1(background, ord.s(u02, ord.q1(0.1f, u0)), false);
        ord.G1(background, ord.q1(0.16f, u0), true);
        textView.invalidate();
        ak7 ak7Var = this.L;
        removeCallbacks(ak7Var);
        postDelayed(ak7Var, 100L);
        try {
            if (getBackground() instanceof by9) {
                ((by9) getBackground()).a(ord.u0(i2, krdVar));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
