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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class ak9 extends uj9 implements xsb {
    public final ArrayList E;
    public yj9 F;
    public int G;
    public int H;
    public final f87 I;
    public final int n;
    public final atb r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final nl9 x;
    public final TextView y;

    public ak9(int i, atb atbVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new f87(this, (byte) 19);
        this.n = i;
        this.r = atbVar;
        f(gl.M(16.0f), gl.M(4.0f), gl.M(16.0f), gl.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        final byte b = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, vxe.e(-1, -1, 23));
        nl9 nl9Var = new nl9(R.drawable.msg_add, atbVar, context);
        nl9Var.e = (byte) 19;
        nl9Var.updateColors();
        this.x = nl9Var;
        final byte b2 = 1;
        nl9Var.setSelected(true);
        nl9Var.setContentDescription(ue6.M0(2131754479, null));
        nl9Var.setOnClickListener(new View.OnClickListener(this) { // from class: wj9
            public final /* synthetic */ ak9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                xk0 xk0Var;
                xk0 xk0Var2;
                byte b3 = b;
                ak9 ak9Var = this.b;
                switch (b3) {
                    case 0:
                        yj9 yj9Var = ak9Var.F;
                        if (yj9Var != null && (xk0Var = ak9Var.a) != null) {
                            in9 in9Var = ((an9) yj9Var).a;
                            in9Var.q3(false);
                            in9Var.p3.F(new fn9(in9Var, xk0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        yj9 yj9Var2 = ak9Var.F;
                        if (yj9Var2 != null && (xk0Var2 = ak9Var.a) != null) {
                            in9 in9Var2 = ((an9) yj9Var2).a;
                            in9Var2.q3(false);
                            in9Var2.p3.F(new fn9(in9Var2, xk0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(nl9Var, vxe.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(ue6.M0(2131745729, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(gl.M(7.0f));
        textView.setPadding(gl.M(15.0f), 0, gl.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: wj9
            public final /* synthetic */ ak9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                xk0 xk0Var;
                xk0 xk0Var2;
                byte b3 = b2;
                ak9 ak9Var = this.b;
                switch (b3) {
                    case 0:
                        yj9 yj9Var = ak9Var.F;
                        if (yj9Var != null && (xk0Var = ak9Var.a) != null) {
                            in9 in9Var = ((an9) yj9Var).a;
                            in9Var.q3(false);
                            in9Var.p3.F(new fn9(in9Var, xk0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        yj9 yj9Var2 = ak9Var.F;
                        if (yj9Var2 != null && (xk0Var2 = ak9Var.a) != null) {
                            in9 in9Var2 = ((an9) yj9Var2).a;
                            in9Var2.q3(false);
                            in9Var2.p3.F(new fn9(in9Var2, xk0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(textView, vxe.e(-2, 38, 17));
        int i2 = etb.Fi;
        int v0 = etb.v0(i2, atbVar);
        int v = etb.v(etb.v0(etb.d6, atbVar), etb.p1(0.1f, v0));
        cub.X(textView, i2, atbVar);
        textView.setBackground(etb.Z(v, etb.p1(0.16f, v0), gl.M(19.0f), gl.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_add).mutate();
        cub.x(this, mutate, i2, atbVar, PorterDuff.Mode.SRC_IN);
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

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.d6));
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
        xk0 xk0Var = this.a;
        if (xk0Var != null) {
            TL_iv.PageBlock pageBlock = xk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                size = (pageblockbuttonrow != null || (arrayList = pageblockbuttonrow.buttons) == null) ? 0 : arrayList.size();
                i = 0;
                while (i < size) {
                    xj9 xj9Var = new xj9(this, getContext(), pageblockbuttonrow.buttons.get(i), i);
                    arrayList2.add(xj9Var);
                    linearLayout.addView(xj9Var, vxe.t(-2, -1, 16, i == 0 ? 0 : 7, 0, 0, 0));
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
        int M3 = (size2 <= 0 || size2 >= 8) ? 0 : gl.M(45.0f);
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
                int max2 = Math.max(0, max - (gl.M(7.0f) * i6));
                int[] iArr = new int[size3];
                int i7 = 0;
                for (int i8 = 0; i8 < size3; i8++) {
                    xj9 xj9Var = (xj9) arrayList.get(i8);
                    xj9Var.getClass();
                    int max3 = Math.max(gl.M(34.0f), xj9Var.a.i());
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
                        xj9 xj9Var2 = (xj9) arrayList.get(i18);
                        xj9Var2.getClass();
                        i17 += i19 - Math.max(gl.M(34.0f), xj9Var2.a.f());
                    }
                    if (i17 <= 0) {
                        for (int i20 = 0; i20 < size3; i20++) {
                            xj9 xj9Var3 = (xj9) arrayList.get(i20);
                            xj9Var3.getClass();
                            iArr[i20] = Math.max(gl.M(34.0f), xj9Var3.a.f());
                        }
                    } else {
                        int min = Math.min(i7 - max2, i17);
                        int i21 = 0;
                        int i22 = 0;
                        while (i21 < size3) {
                            int i23 = iArr[i21];
                            xj9 xj9Var4 = (xj9) arrayList.get(i21);
                            xj9Var4.getClass();
                            int max4 = i23 - Math.max(gl.M(34.0f), xj9Var4.a.f());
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
                    xj9 xj9Var5 = (xj9) arrayList.get(i24);
                    int i25 = iArr[i24];
                    yo9 yo9Var = xj9Var5.a;
                    yo9Var.e = Math.max(gl.M(34.0f), i25);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) xj9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i26 = layoutParams2.width;
                        int i27 = yo9Var.e;
                        if (i26 != i27) {
                            layoutParams2.width = i27;
                            xj9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((xj9) arrayList.get(0)).a.d();
            M2 = gl.M(8.0f);
        } else {
            M = gl.M(wja.S0 + 18);
            M2 = gl.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override // xsb
    public final void updateColors() {
        this.x.updateColors();
        int i = etb.Fi;
        atb atbVar = this.r;
        int v0 = etb.v0(i, atbVar);
        int i2 = etb.d6;
        int v02 = etb.v0(i2, atbVar);
        if (v0 == this.G && v02 == this.H) {
            return;
        }
        this.G = v0;
        this.H = v02;
        TextView textView = this.y;
        Drawable background = textView.getBackground();
        etb.F1(background, etb.v(v02, etb.p1(0.1f, v0)), false);
        etb.F1(background, etb.p1(0.16f, v0), true);
        textView.invalidate();
        f87 f87Var = this.I;
        removeCallbacks(f87Var);
        postDelayed(f87Var, 100L);
        try {
            if (getBackground() instanceof ol9) {
                ((ol9) getBackground()).a(etb.v0(i2, atbVar));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
