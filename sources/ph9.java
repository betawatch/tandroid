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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ph9 extends jh9 implements hqb {
    public final ArrayList E;
    public nh9 F;
    public int G;
    public int H;
    public final uj7 I;
    public final int n;
    public final kqb r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final cj9 x;
    public final TextView y;

    public ph9(int i, kqb kqbVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new uj7(this, (byte) 17);
        this.n = i;
        this.r = kqbVar;
        f(gl.M(16.0f), gl.M(4.0f), gl.M(16.0f), gl.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        final byte b = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, que.e(-1, -1, 23));
        cj9 cj9Var = new cj9(R.drawable.msg_add, kqbVar, context);
        cj9Var.e = (byte) 19;
        cj9Var.updateColors();
        this.x = cj9Var;
        final byte b2 = 1;
        cj9Var.setSelected(true);
        cj9Var.setContentDescription(sc6.M0(2131754479, null));
        cj9Var.setOnClickListener(new View.OnClickListener(this) { // from class: lh9
            public final /* synthetic */ ph9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                mk0 mk0Var;
                mk0 mk0Var2;
                byte b3 = b;
                ph9 ph9Var = this.b;
                switch (b3) {
                    case 0:
                        nh9 nh9Var = ph9Var.F;
                        if (nh9Var != null && (mk0Var = ph9Var.a) != null) {
                            xk9 xk9Var = ((pk9) nh9Var).a;
                            xk9Var.n3(false);
                            xk9Var.p3.S(new uk9(xk9Var, mk0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        nh9 nh9Var2 = ph9Var.F;
                        if (nh9Var2 != null && (mk0Var2 = ph9Var.a) != null) {
                            xk9 xk9Var2 = ((pk9) nh9Var2).a;
                            xk9Var2.n3(false);
                            xk9Var2.p3.S(new uk9(xk9Var2, mk0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(cj9Var, que.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(sc6.M0(2131745731, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(gl.M(7.0f));
        textView.setPadding(gl.M(15.0f), 0, gl.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: lh9
            public final /* synthetic */ ph9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                mk0 mk0Var;
                mk0 mk0Var2;
                byte b3 = b2;
                ph9 ph9Var = this.b;
                switch (b3) {
                    case 0:
                        nh9 nh9Var = ph9Var.F;
                        if (nh9Var != null && (mk0Var = ph9Var.a) != null) {
                            xk9 xk9Var = ((pk9) nh9Var).a;
                            xk9Var.n3(false);
                            xk9Var.p3.S(new uk9(xk9Var, mk0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        nh9 nh9Var2 = ph9Var.F;
                        if (nh9Var2 != null && (mk0Var2 = ph9Var.a) != null) {
                            xk9 xk9Var2 = ((pk9) nh9Var2).a;
                            xk9Var2.n3(false);
                            xk9Var2.p3.S(new uk9(xk9Var2, mk0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(textView, que.e(-2, 38, 17));
        int i2 = pqb.Fi;
        int v0 = pqb.v0(i2, kqbVar);
        int v = pqb.v(pqb.v0(pqb.d6, kqbVar), pqb.p1(0.1f, v0));
        nrb.X(textView, i2, kqbVar);
        textView.setBackground(pqb.Z(v, pqb.p1(0.16f, v0), gl.M(19.0f), gl.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_add).mutate();
        nrb.x(this, mutate, i2, kqbVar, PorterDuff.Mode.SRC_IN);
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

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.d6));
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
        ArrayList arrayList2 = this.E;
        arrayList2.clear();
        mk0 mk0Var = this.a;
        if (mk0Var != null) {
            TL_iv.PageBlock pageBlock = mk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                size = (pageblockbuttonrow != null || (arrayList = pageblockbuttonrow.buttons) == null) ? 0 : arrayList.size();
                i = 0;
                while (i < size) {
                    mh9 mh9Var = new mh9(this, getContext(), pageblockbuttonrow.buttons.get(i), i);
                    arrayList2.add(mh9Var);
                    linearLayout.addView(mh9Var, que.t(-2, -1, 16, i == 0 ? 0 : 7, 0, 0, 0));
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
                    mh9 mh9Var = (mh9) arrayList.get(i8);
                    mh9Var.getClass();
                    int max3 = Math.max(gl.M(34.0f), mh9Var.a.h());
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
                        mh9 mh9Var2 = (mh9) arrayList.get(i18);
                        mh9Var2.getClass();
                        i17 += i19 - Math.max(gl.M(34.0f), mh9Var2.a.e());
                    }
                    if (i17 <= 0) {
                        for (int i20 = 0; i20 < size3; i20++) {
                            mh9 mh9Var3 = (mh9) arrayList.get(i20);
                            mh9Var3.getClass();
                            iArr[i20] = Math.max(gl.M(34.0f), mh9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i7 - max2, i17);
                        int i21 = 0;
                        int i22 = 0;
                        while (i21 < size3) {
                            int i23 = iArr[i21];
                            mh9 mh9Var4 = (mh9) arrayList.get(i21);
                            mh9Var4.getClass();
                            int max4 = i23 - Math.max(gl.M(34.0f), mh9Var4.a.e());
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
                    mh9 mh9Var5 = (mh9) arrayList.get(i24);
                    int i25 = iArr[i24];
                    mm9 mm9Var = mh9Var5.a;
                    mm9Var.e = Math.max(gl.M(34.0f), i25);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) mh9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i26 = layoutParams2.width;
                        int i27 = mm9Var.e;
                        if (i26 != i27) {
                            layoutParams2.width = i27;
                            mh9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((mh9) arrayList.get(0)).a.c();
            M2 = gl.M(8.0f);
        } else {
            M = gl.M(kha.S0 + 18);
            M2 = gl.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override // hqb
    public final void updateColors() {
        this.x.updateColors();
        int i = pqb.Fi;
        kqb kqbVar = this.r;
        int v0 = pqb.v0(i, kqbVar);
        int i2 = pqb.d6;
        int v02 = pqb.v0(i2, kqbVar);
        if (v0 == this.G && v02 == this.H) {
            return;
        }
        this.G = v0;
        this.H = v02;
        TextView textView = this.y;
        Drawable background = textView.getBackground();
        pqb.F1(background, pqb.v(v02, pqb.p1(0.1f, v0)), false);
        pqb.F1(background, pqb.p1(0.16f, v0), true);
        textView.invalidate();
        uj7 uj7Var = this.I;
        removeCallbacks(uj7Var);
        postDelayed(uj7Var, 100L);
        try {
            if (getBackground() instanceof dj9) {
                ((dj9) getBackground()).a(pqb.v0(i2, kqbVar));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
