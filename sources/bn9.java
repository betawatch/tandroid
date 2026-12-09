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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class bn9 extends vm9 implements fwb {
    public final ArrayList E;
    public zm9 F;
    public int G;
    public int H;
    public final va7 I;
    public final int n;
    public final iwb r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final oo9 x;
    public final TextView y;

    public bn9(int i, iwb iwbVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new va7(this, (byte) 19);
        this.n = i;
        this.r = iwbVar;
        f(bm.M(16.0f), bm.M(4.0f), bm.M(16.0f), bm.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        final byte b = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, k1f.e(-1, -1, 23));
        oo9 oo9Var = new oo9(R.drawable.msg_add, iwbVar, context);
        oo9Var.e = (byte) 19;
        oo9Var.updateColors();
        this.x = oo9Var;
        final byte b2 = 1;
        oo9Var.setSelected(true);
        oo9Var.setContentDescription(kh6.M0(2131754479, null));
        oo9Var.setOnClickListener(new View.OnClickListener(this) { // from class: xm9
            public final /* synthetic */ bn9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                vl0 vl0Var;
                vl0 vl0Var2;
                byte b3 = b;
                bn9 bn9Var = this.b;
                switch (b3) {
                    case 0:
                        zm9 zm9Var = bn9Var.F;
                        if (zm9Var != null && (vl0Var = bn9Var.a) != null) {
                            jq9 jq9Var = ((bq9) zm9Var).a;
                            jq9Var.r3(false);
                            jq9Var.q3.H(new gq9(jq9Var, vl0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        zm9 zm9Var2 = bn9Var.F;
                        if (zm9Var2 != null && (vl0Var2 = bn9Var.a) != null) {
                            jq9 jq9Var2 = ((bq9) zm9Var2).a;
                            jq9Var2.r3(false);
                            jq9Var2.q3.H(new gq9(jq9Var2, vl0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(oo9Var, k1f.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(kh6.M0(2131745675, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(bm.M(7.0f));
        textView.setPadding(bm.M(15.0f), 0, bm.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: xm9
            public final /* synthetic */ bn9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                vl0 vl0Var;
                vl0 vl0Var2;
                byte b3 = b2;
                bn9 bn9Var = this.b;
                switch (b3) {
                    case 0:
                        zm9 zm9Var = bn9Var.F;
                        if (zm9Var != null && (vl0Var = bn9Var.a) != null) {
                            jq9 jq9Var = ((bq9) zm9Var).a;
                            jq9Var.r3(false);
                            jq9Var.q3.H(new gq9(jq9Var, vl0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        zm9 zm9Var2 = bn9Var.F;
                        if (zm9Var2 != null && (vl0Var2 = bn9Var.a) != null) {
                            jq9 jq9Var2 = ((bq9) zm9Var2).a;
                            jq9Var2.r3(false);
                            jq9Var2.q3.H(new gq9(jq9Var2, vl0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(textView, k1f.e(-2, 38, 17));
        int i2 = nwb.Di;
        int w0 = nwb.w0(i2, iwbVar);
        int v = nwb.v(nwb.w0(nwb.d6, iwbVar), nwb.r1(0.1f, w0));
        lxb.X(textView, i2, iwbVar);
        textView.setBackground(nwb.Z(v, nwb.r1(0.16f, w0), bm.M(19.0f), bm.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_add).mutate();
        lxb.x(this, mutate, i2, iwbVar, PorterDuff.Mode.SRC_IN);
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

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.d6));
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
        vl0 vl0Var = this.a;
        if (vl0Var != null) {
            TL_iv.PageBlock pageBlock = vl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                size = (pageblockbuttonrow != null || (arrayList = pageblockbuttonrow.buttons) == null) ? 0 : arrayList.size();
                i = 0;
                while (i < size) {
                    ym9 ym9Var = new ym9(this, getContext(), pageblockbuttonrow.buttons.get(i), i);
                    arrayList2.add(ym9Var);
                    linearLayout.addView(ym9Var, k1f.t(-2, -1, 16, i == 0 ? 0 : 7, 0, 0, 0));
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
        int M3 = (size2 <= 0 || size2 >= 8) ? 0 : bm.M(45.0f);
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
                int max2 = Math.max(0, max - (bm.M(7.0f) * i6));
                int[] iArr = new int[size3];
                int i7 = 0;
                for (int i8 = 0; i8 < size3; i8++) {
                    ym9 ym9Var = (ym9) arrayList.get(i8);
                    ym9Var.getClass();
                    int max3 = Math.max(bm.M(34.0f), ym9Var.a.i());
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
                        ym9 ym9Var2 = (ym9) arrayList.get(i18);
                        ym9Var2.getClass();
                        i17 += i19 - Math.max(bm.M(34.0f), ym9Var2.a.f());
                    }
                    if (i17 <= 0) {
                        for (int i20 = 0; i20 < size3; i20++) {
                            ym9 ym9Var3 = (ym9) arrayList.get(i20);
                            ym9Var3.getClass();
                            iArr[i20] = Math.max(bm.M(34.0f), ym9Var3.a.f());
                        }
                    } else {
                        int min = Math.min(i7 - max2, i17);
                        int i21 = 0;
                        int i22 = 0;
                        while (i21 < size3) {
                            int i23 = iArr[i21];
                            ym9 ym9Var4 = (ym9) arrayList.get(i21);
                            ym9Var4.getClass();
                            int max4 = i23 - Math.max(bm.M(34.0f), ym9Var4.a.f());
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
                    ym9 ym9Var5 = (ym9) arrayList.get(i24);
                    int i25 = iArr[i24];
                    yr9 yr9Var = ym9Var5.a;
                    yr9Var.e = Math.max(bm.M(34.0f), i25);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) ym9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i26 = layoutParams2.width;
                        int i27 = yr9Var.e;
                        if (i26 != i27) {
                            layoutParams2.width = i27;
                            ym9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((ym9) arrayList.get(0)).a.d();
            M2 = bm.M(8.0f);
        } else {
            M = bm.M(bna.R0 + 18);
            M2 = bm.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override // fwb
    public final void updateColors() {
        this.x.updateColors();
        int i = nwb.Di;
        iwb iwbVar = this.r;
        int w0 = nwb.w0(i, iwbVar);
        int i2 = nwb.d6;
        int w02 = nwb.w0(i2, iwbVar);
        if (w0 == this.G && w02 == this.H) {
            return;
        }
        this.G = w0;
        this.H = w02;
        TextView textView = this.y;
        Drawable background = textView.getBackground();
        nwb.H1(background, nwb.v(w02, nwb.r1(0.1f, w0)), false);
        nwb.H1(background, nwb.r1(0.16f, w0), true);
        textView.invalidate();
        va7 va7Var = this.I;
        removeCallbacks(va7Var);
        postDelayed(va7Var, 100L);
        try {
            if (getBackground() instanceof po9) {
                ((po9) getBackground()).a(nwb.w0(i2, iwbVar));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
