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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class qk9 extends kk9 implements ptb {
    public final ArrayList E;
    public ok9 F;
    public int G;
    public int H;
    public final z87 I;
    public final int n;
    public final stb r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final dm9 x;
    public final TextView y;

    public qk9(int i, stb stbVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new z87(this, (byte) 19);
        this.n = i;
        this.r = stbVar;
        f(ol.M(16.0f), ol.M(4.0f), ol.M(16.0f), ol.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        final byte b = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, tye.e(-1, -1, 23));
        dm9 dm9Var = new dm9(R.drawable.msg_add, stbVar, context);
        dm9Var.e = (byte) 19;
        dm9Var.updateColors();
        this.x = dm9Var;
        final byte b2 = 1;
        dm9Var.setSelected(true);
        dm9Var.setContentDescription(pf6.M0(2131754479, null));
        dm9Var.setOnClickListener(new View.OnClickListener(this) { // from class: mk9
            public final /* synthetic */ qk9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jl0 jl0Var;
                jl0 jl0Var2;
                byte b3 = b;
                qk9 qk9Var = this.b;
                switch (b3) {
                    case 0:
                        ok9 ok9Var = qk9Var.F;
                        if (ok9Var != null && (jl0Var = qk9Var.a) != null) {
                            yn9 yn9Var = ((qn9) ok9Var).a;
                            yn9Var.r3(false);
                            yn9Var.p3.U(new vn9(yn9Var, jl0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        ok9 ok9Var2 = qk9Var.F;
                        if (ok9Var2 != null && (jl0Var2 = qk9Var.a) != null) {
                            yn9 yn9Var2 = ((qn9) ok9Var2).a;
                            yn9Var2.r3(false);
                            yn9Var2.p3.U(new vn9(yn9Var2, jl0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(dm9Var, tye.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(pf6.M0(2131745726, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(ol.M(7.0f));
        textView.setPadding(ol.M(15.0f), 0, ol.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: mk9
            public final /* synthetic */ qk9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jl0 jl0Var;
                jl0 jl0Var2;
                byte b3 = b2;
                qk9 qk9Var = this.b;
                switch (b3) {
                    case 0:
                        ok9 ok9Var = qk9Var.F;
                        if (ok9Var != null && (jl0Var = qk9Var.a) != null) {
                            yn9 yn9Var = ((qn9) ok9Var).a;
                            yn9Var.r3(false);
                            yn9Var.p3.U(new vn9(yn9Var, jl0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        ok9 ok9Var2 = qk9Var.F;
                        if (ok9Var2 != null && (jl0Var2 = qk9Var.a) != null) {
                            yn9 yn9Var2 = ((qn9) ok9Var2).a;
                            yn9Var2.r3(false);
                            yn9Var2.p3.U(new vn9(yn9Var2, jl0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(textView, tye.e(-2, 38, 17));
        int i2 = xtb.Fi;
        int v0 = xtb.v0(i2, stbVar);
        int v = xtb.v(xtb.v0(xtb.d6, stbVar), xtb.p1(0.1f, v0));
        vub.X(textView, i2, stbVar);
        textView.setBackground(xtb.Z(v, xtb.p1(0.16f, v0), ol.M(19.0f), ol.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_add).mutate();
        vub.x(this, mutate, i2, stbVar, PorterDuff.Mode.SRC_IN);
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

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.d6));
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
        jl0 jl0Var = this.a;
        if (jl0Var != null) {
            TL_iv.PageBlock pageBlock = jl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                size = (pageblockbuttonrow != null || (arrayList = pageblockbuttonrow.buttons) == null) ? 0 : arrayList.size();
                i = 0;
                while (i < size) {
                    nk9 nk9Var = new nk9(this, getContext(), pageblockbuttonrow.buttons.get(i), i);
                    arrayList2.add(nk9Var);
                    linearLayout.addView(nk9Var, tye.t(-2, -1, 16, i == 0 ? 0 : 7, 0, 0, 0));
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
        int M3 = (size2 <= 0 || size2 >= 8) ? 0 : ol.M(45.0f);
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
                int max2 = Math.max(0, max - (ol.M(7.0f) * i6));
                int[] iArr = new int[size3];
                int i7 = 0;
                for (int i8 = 0; i8 < size3; i8++) {
                    nk9 nk9Var = (nk9) arrayList.get(i8);
                    nk9Var.getClass();
                    int max3 = Math.max(ol.M(34.0f), nk9Var.a.h());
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
                        nk9 nk9Var2 = (nk9) arrayList.get(i18);
                        nk9Var2.getClass();
                        i17 += i19 - Math.max(ol.M(34.0f), nk9Var2.a.e());
                    }
                    if (i17 <= 0) {
                        for (int i20 = 0; i20 < size3; i20++) {
                            nk9 nk9Var3 = (nk9) arrayList.get(i20);
                            nk9Var3.getClass();
                            iArr[i20] = Math.max(ol.M(34.0f), nk9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i7 - max2, i17);
                        int i21 = 0;
                        int i22 = 0;
                        while (i21 < size3) {
                            int i23 = iArr[i21];
                            nk9 nk9Var4 = (nk9) arrayList.get(i21);
                            nk9Var4.getClass();
                            int max4 = i23 - Math.max(ol.M(34.0f), nk9Var4.a.e());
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
                    nk9 nk9Var5 = (nk9) arrayList.get(i24);
                    int i25 = iArr[i24];
                    op9 op9Var = nk9Var5.a;
                    op9Var.e = Math.max(ol.M(34.0f), i25);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) nk9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i26 = layoutParams2.width;
                        int i27 = op9Var.e;
                        if (i26 != i27) {
                            layoutParams2.width = i27;
                            nk9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((nk9) arrayList.get(0)).a.c();
            M2 = ol.M(8.0f);
        } else {
            M = ol.M(mka.R0 + 18);
            M2 = ol.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override // ptb
    public final void updateColors() {
        this.x.updateColors();
        int i = xtb.Fi;
        stb stbVar = this.r;
        int v0 = xtb.v0(i, stbVar);
        int i2 = xtb.d6;
        int v02 = xtb.v0(i2, stbVar);
        if (v0 == this.G && v02 == this.H) {
            return;
        }
        this.G = v0;
        this.H = v02;
        TextView textView = this.y;
        Drawable background = textView.getBackground();
        xtb.F1(background, xtb.v(v02, xtb.p1(0.1f, v0)), false);
        xtb.F1(background, xtb.p1(0.16f, v0), true);
        textView.invalidate();
        z87 z87Var = this.I;
        removeCallbacks(z87Var);
        postDelayed(z87Var, 100L);
        try {
            if (getBackground() instanceof em9) {
                ((em9) getBackground()).a(xtb.v0(i2, stbVar));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
