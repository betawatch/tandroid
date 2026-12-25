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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class sv9 extends lv9 implements w6c {
    public final ArrayList H;
    public qv9 I;
    public int J;
    public int K;
    public final vj7 L;
    public final int n;
    public final z6c r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final gx9 x;
    public final TextView y;

    public sv9(int i, z6c z6cVar, Context context) {
        super(context);
        this.H = new ArrayList();
        this.L = new vj7(this, (byte) 18);
        this.n = i;
        this.r = z6cVar;
        f(cn.M(16.0f), cn.M(4.0f), cn.M(16.0f), cn.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        final byte b = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, eff.e(-1, -1, 23));
        gx9 gx9Var = new gx9(R.drawable.msg_add, z6cVar, context);
        gx9Var.e = (byte) 19;
        gx9Var.updateColors();
        this.x = gx9Var;
        final byte b2 = 1;
        gx9Var.setSelected(true);
        gx9Var.setContentDescription(uo6.M0(2131754479, null));
        gx9Var.setOnClickListener(new View.OnClickListener(this) { // from class: nv9
            public final /* synthetic */ sv9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                mn0 mn0Var;
                mn0 mn0Var2;
                byte b3 = b;
                sv9 sv9Var = this.b;
                switch (b3) {
                    case 0:
                        qv9 qv9Var = sv9Var.I;
                        if (qv9Var != null && (mn0Var = sv9Var.a) != null) {
                            az9 az9Var = ((sy9) qv9Var).a;
                            az9Var.t3(false);
                            az9Var.s3.a0(new xy9(az9Var, mn0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        qv9 qv9Var2 = sv9Var.I;
                        if (qv9Var2 != null && (mn0Var2 = sv9Var.a) != null) {
                            az9 az9Var2 = ((sy9) qv9Var2).a;
                            az9Var2.t3(false);
                            az9Var2.s3.a0(new xy9(az9Var2, mn0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(gx9Var, eff.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(uo6.M0(2131745573, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(cn.M(7.0f));
        textView.setPadding(cn.M(15.0f), 0, cn.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: nv9
            public final /* synthetic */ sv9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                mn0 mn0Var;
                mn0 mn0Var2;
                byte b3 = b2;
                sv9 sv9Var = this.b;
                switch (b3) {
                    case 0:
                        qv9 qv9Var = sv9Var.I;
                        if (qv9Var != null && (mn0Var = sv9Var.a) != null) {
                            az9 az9Var = ((sy9) qv9Var).a;
                            az9Var.t3(false);
                            az9Var.s3.a0(new xy9(az9Var, mn0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        qv9 qv9Var2 = sv9Var.I;
                        if (qv9Var2 != null && (mn0Var2 = sv9Var.a) != null) {
                            az9 az9Var2 = ((sy9) qv9Var2).a;
                            az9Var2.t3(false);
                            az9Var2.s3.a0(new xy9(az9Var2, mn0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(textView, eff.e(-2, 38, 17));
        int i2 = d7c.xi;
        int u0 = d7c.u0(i2, z6cVar);
        int s = d7c.s(d7c.u0(d7c.X5, z6cVar), d7c.q1(0.1f, u0));
        f8c.X(textView, i2, z6cVar);
        textView.setBackground(d7c.X(s, d7c.q1(0.16f, u0), cn.M(19.0f), cn.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_add).mutate();
        f8c.x(this, mutate, i2, z6cVar, PorterDuff.Mode.SRC_IN);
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

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.X5));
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
        mn0 mn0Var = this.a;
        if (mn0Var != null) {
            TL_iv.PageBlock pageBlock = mn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                size = (pageblockbuttonrow != null || (arrayList = pageblockbuttonrow.buttons) == null) ? 0 : arrayList.size();
                i = 0;
                while (i < size) {
                    pv9 pv9Var = new pv9(this, getContext(), pageblockbuttonrow.buttons.get(i), i);
                    arrayList2.add(pv9Var);
                    linearLayout.addView(pv9Var, eff.t(-2, -1, 16, i == 0 ? 0 : 7, 0, 0, 0));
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
                    pv9 pv9Var = (pv9) arrayList.get(i8);
                    pv9Var.getClass();
                    int max3 = Math.max(cn.M(34.0f), pv9Var.a.h());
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
                        pv9 pv9Var2 = (pv9) arrayList.get(i18);
                        pv9Var2.getClass();
                        i17 += i19 - Math.max(cn.M(34.0f), pv9Var2.a.e());
                    }
                    if (i17 <= 0) {
                        for (int i20 = 0; i20 < size3; i20++) {
                            pv9 pv9Var3 = (pv9) arrayList.get(i20);
                            pv9Var3.getClass();
                            iArr[i20] = Math.max(cn.M(34.0f), pv9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i7 - max2, i17);
                        int i21 = 0;
                        int i22 = 0;
                        while (i21 < size3) {
                            int i23 = iArr[i21];
                            pv9 pv9Var4 = (pv9) arrayList.get(i21);
                            pv9Var4.getClass();
                            int max4 = i23 - Math.max(cn.M(34.0f), pv9Var4.a.e());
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
                    pv9 pv9Var5 = (pv9) arrayList.get(i24);
                    int i25 = iArr[i24];
                    p0a p0aVar = pv9Var5.a;
                    p0aVar.e = Math.max(cn.M(34.0f), i25);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) pv9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i26 = layoutParams2.width;
                        int i27 = p0aVar.e;
                        if (i26 != i27) {
                            layoutParams2.width = i27;
                            pv9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((pv9) arrayList.get(0)).a.c();
            M2 = cn.M(8.0f);
        } else {
            M = cn.M(xwa.S0 + 18);
            M2 = cn.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override // w6c
    public final void updateColors() {
        this.x.updateColors();
        int i = d7c.xi;
        z6c z6cVar = this.r;
        int u0 = d7c.u0(i, z6cVar);
        int i2 = d7c.X5;
        int u02 = d7c.u0(i2, z6cVar);
        if (u0 == this.J && u02 == this.K) {
            return;
        }
        this.J = u0;
        this.K = u02;
        TextView textView = this.y;
        Drawable background = textView.getBackground();
        d7c.G1(background, d7c.s(u02, d7c.q1(0.1f, u0)), false);
        d7c.G1(background, d7c.q1(0.16f, u0), true);
        textView.invalidate();
        vj7 vj7Var = this.L;
        removeCallbacks(vj7Var);
        postDelayed(vj7Var, 100L);
        try {
            if (getBackground() instanceof hx9) {
                ((hx9) getBackground()).a(d7c.u0(i2, z6cVar));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
