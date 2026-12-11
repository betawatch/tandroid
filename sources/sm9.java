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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class sm9 extends mm9 implements bwb {
    public final ArrayList E;
    public qm9 F;
    public int G;
    public int H;
    public final ic7 I;
    public final int n;
    public final ewb r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final go9 x;
    public final TextView y;

    public sm9(int i, ewb ewbVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new ic7(this, (byte) 18);
        this.n = i;
        this.r = ewbVar;
        f(am.M(16.0f), am.M(4.0f), am.M(16.0f), am.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        final byte b = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, b1f.e(-1, -1, 23));
        go9 go9Var = new go9(R.drawable.msg_add, ewbVar, context);
        go9Var.e = (byte) 19;
        go9Var.updateColors();
        this.x = go9Var;
        final byte b2 = 1;
        go9Var.setSelected(true);
        go9Var.setContentDescription(jh6.M0(2131754479, null));
        go9Var.setOnClickListener(new View.OnClickListener(this) { // from class: om9
            public final /* synthetic */ sm9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                wl0 wl0Var;
                wl0 wl0Var2;
                byte b3 = b;
                sm9 sm9Var = this.b;
                switch (b3) {
                    case 0:
                        qm9 qm9Var = sm9Var.F;
                        if (qm9Var != null && (wl0Var = sm9Var.a) != null) {
                            cq9 cq9Var = ((up9) qm9Var).a;
                            cq9Var.r3(false);
                            cq9Var.q3.R(new zp9(cq9Var, wl0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        qm9 qm9Var2 = sm9Var.F;
                        if (qm9Var2 != null && (wl0Var2 = sm9Var.a) != null) {
                            cq9 cq9Var2 = ((up9) qm9Var2).a;
                            cq9Var2.r3(false);
                            cq9Var2.q3.R(new zp9(cq9Var2, wl0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(go9Var, b1f.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(jh6.M0(2131745667, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(am.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(am.M(7.0f));
        textView.setPadding(am.M(15.0f), 0, am.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: om9
            public final /* synthetic */ sm9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                wl0 wl0Var;
                wl0 wl0Var2;
                byte b3 = b2;
                sm9 sm9Var = this.b;
                switch (b3) {
                    case 0:
                        qm9 qm9Var = sm9Var.F;
                        if (qm9Var != null && (wl0Var = sm9Var.a) != null) {
                            cq9 cq9Var = ((up9) qm9Var).a;
                            cq9Var.r3(false);
                            cq9Var.q3.R(new zp9(cq9Var, wl0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        qm9 qm9Var2 = sm9Var.F;
                        if (qm9Var2 != null && (wl0Var2 = sm9Var.a) != null) {
                            cq9 cq9Var2 = ((up9) qm9Var2).a;
                            cq9Var2.r3(false);
                            cq9Var2.q3.R(new zp9(cq9Var2, wl0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(textView, b1f.e(-2, 38, 17));
        int i2 = jwb.Di;
        int w0 = jwb.w0(i2, ewbVar);
        int v = jwb.v(jwb.w0(jwb.d6, ewbVar), jwb.r1(0.1f, w0));
        hxb.X(textView, i2, ewbVar);
        textView.setBackground(jwb.Z(v, jwb.r1(0.16f, w0), am.M(19.0f), am.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_add).mutate();
        hxb.x(this, mutate, i2, ewbVar, PorterDuff.Mode.SRC_IN);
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

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.d6));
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
        wl0 wl0Var = this.a;
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                size = (pageblockbuttonrow != null || (arrayList = pageblockbuttonrow.buttons) == null) ? 0 : arrayList.size();
                i = 0;
                while (i < size) {
                    pm9 pm9Var = new pm9(this, getContext(), pageblockbuttonrow.buttons.get(i), i);
                    arrayList2.add(pm9Var);
                    linearLayout.addView(pm9Var, b1f.t(-2, -1, 16, i == 0 ? 0 : 7, 0, 0, 0));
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
        int M3 = (size2 <= 0 || size2 >= 8) ? 0 : am.M(45.0f);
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
                int max2 = Math.max(0, max - (am.M(7.0f) * i6));
                int[] iArr = new int[size3];
                int i7 = 0;
                for (int i8 = 0; i8 < size3; i8++) {
                    pm9 pm9Var = (pm9) arrayList.get(i8);
                    pm9Var.getClass();
                    int max3 = Math.max(am.M(34.0f), pm9Var.a.h());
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
                        pm9 pm9Var2 = (pm9) arrayList.get(i18);
                        pm9Var2.getClass();
                        i17 += i19 - Math.max(am.M(34.0f), pm9Var2.a.e());
                    }
                    if (i17 <= 0) {
                        for (int i20 = 0; i20 < size3; i20++) {
                            pm9 pm9Var3 = (pm9) arrayList.get(i20);
                            pm9Var3.getClass();
                            iArr[i20] = Math.max(am.M(34.0f), pm9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i7 - max2, i17);
                        int i21 = 0;
                        int i22 = 0;
                        while (i21 < size3) {
                            int i23 = iArr[i21];
                            pm9 pm9Var4 = (pm9) arrayList.get(i21);
                            pm9Var4.getClass();
                            int max4 = i23 - Math.max(am.M(34.0f), pm9Var4.a.e());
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
                    pm9 pm9Var5 = (pm9) arrayList.get(i24);
                    int i25 = iArr[i24];
                    rr9 rr9Var = pm9Var5.a;
                    rr9Var.e = Math.max(am.M(34.0f), i25);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) pm9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i26 = layoutParams2.width;
                        int i27 = rr9Var.e;
                        if (i26 != i27) {
                            layoutParams2.width = i27;
                            pm9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((pm9) arrayList.get(0)).a.c();
            M2 = am.M(8.0f);
        } else {
            M = am.M(uma.R0 + 18);
            M2 = am.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override // bwb
    public final void updateColors() {
        this.x.updateColors();
        int i = jwb.Di;
        ewb ewbVar = this.r;
        int w0 = jwb.w0(i, ewbVar);
        int i2 = jwb.d6;
        int w02 = jwb.w0(i2, ewbVar);
        if (w0 == this.G && w02 == this.H) {
            return;
        }
        this.G = w0;
        this.H = w02;
        TextView textView = this.y;
        Drawable background = textView.getBackground();
        jwb.H1(background, jwb.v(w02, jwb.r1(0.1f, w0)), false);
        jwb.H1(background, jwb.r1(0.16f, w0), true);
        textView.invalidate();
        ic7 ic7Var = this.I;
        removeCallbacks(ic7Var);
        postDelayed(ic7Var, 100L);
        try {
            if (getBackground() instanceof ho9) {
                ((ho9) getBackground()).a(jwb.w0(i2, ewbVar));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
