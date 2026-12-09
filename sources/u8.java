// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class u8 extends ViewGroup {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u8(e eVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = eVar;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jq5 jq5Var;
        switch (this.a) {
            case 2:
                boolean drawChild = super.drawChild(canvas, view, j);
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (view == usersSelectActivity.d || view == usersSelectActivity.f) {
                    jq5Var = ((e) usersSelectActivity).parentLayout;
                    ((ActionBarLayout) jq5Var).o(canvas, usersSelectActivity.a.getMeasuredHeight());
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        float f;
        float f2;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                w8 w8Var = (w8) eVar;
                aVar = ((e) w8Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) w8Var).actionBar;
                    aVar3 = ((e) w8Var).actionBar;
                    aVar2.layout(0, 0, i3, aVar3.getMeasuredHeight());
                }
                int i5 = i3 - i;
                int i6 = i4 - i2;
                byte b2 = w8Var.w;
                if (b2 == 0) {
                    la9 la9Var = w8Var.a;
                    if (i3 <= i4) {
                        float f3 = i6;
                        int i7 = (int) (0.188f * f3);
                        la9Var.layout(0, i7, la9Var.getMeasuredWidth(), w8Var.a.getMeasuredHeight() + i7);
                        int i8 = (int) (0.651f * f3);
                        TextView textView = w8Var.e;
                        textView.layout(0, i8, textView.getMeasuredWidth(), w8Var.e.getMeasuredHeight() + i8);
                        int i9 = (int) (0.731f * f3);
                        TextView textView2 = w8Var.f;
                        textView2.layout(0, i9, textView2.getMeasuredWidth(), w8Var.f.getMeasuredHeight() + i9);
                        int measuredWidth = (i5 - w8Var.c.getMeasuredWidth()) / 2;
                        int i10 = (int) (f3 * 0.853f);
                        v8 v8Var = w8Var.c;
                        v8Var.layout(measuredWidth, i10, v8Var.getMeasuredWidth() + measuredWidth, w8Var.c.getMeasuredHeight() + i10);
                        break;
                    } else {
                        int measuredHeight = (i6 - la9Var.getMeasuredHeight()) / 2;
                        la9 la9Var2 = w8Var.a;
                        la9Var2.layout(0, measuredHeight, la9Var2.getMeasuredWidth(), w8Var.a.getMeasuredHeight() + measuredHeight);
                        float f4 = i5;
                        float f5 = 0.4f * f4;
                        int i11 = (int) f5;
                        float f6 = i6;
                        int i12 = (int) (0.22f * f6);
                        TextView textView3 = w8Var.e;
                        textView3.layout(i11, i12, textView3.getMeasuredWidth() + i11, w8Var.e.getMeasuredHeight() + i12);
                        int i13 = (int) (0.39f * f6);
                        TextView textView4 = w8Var.f;
                        textView4.layout(i11, i13, textView4.getMeasuredWidth() + i11, w8Var.f.getMeasuredHeight() + i13);
                        int y = (int) nq1.y(f4 * 0.6f, w8Var.c.getMeasuredWidth(), 2.0f, f5);
                        int i14 = (int) (f6 * 0.69f);
                        v8 v8Var2 = w8Var.c;
                        v8Var2.layout(y, i14, v8Var2.getMeasuredWidth() + y, w8Var.c.getMeasuredHeight() + i14);
                        break;
                    }
                } else if (b2 == 3) {
                    la9 la9Var3 = w8Var.a;
                    if (i3 <= i4) {
                        int i15 = (int) (i6 * 0.3f);
                        int measuredWidth2 = (i5 - la9Var3.getMeasuredWidth()) / 2;
                        la9 la9Var4 = w8Var.a;
                        la9Var4.layout(measuredWidth2, i15, la9Var4.getMeasuredWidth() + measuredWidth2, w8Var.a.getMeasuredHeight() + i15);
                        int w = op9.w(24.0f, w8Var.a.getMeasuredHeight(), i15);
                        TextView textView5 = w8Var.e;
                        textView5.layout(0, w, textView5.getMeasuredWidth(), w8Var.e.getMeasuredHeight() + w);
                        int textSize = (int) (w8Var.e.getTextSize() + bm.M(16.0f) + w);
                        TextView textView6 = w8Var.f;
                        textView6.layout(0, textSize, textView6.getMeasuredWidth(), w8Var.f.getMeasuredHeight() + textSize);
                        int measuredWidth3 = (i5 - w8Var.c.getMeasuredWidth()) / 2;
                        int measuredHeight2 = (i6 - w8Var.c.getMeasuredHeight()) - bm.M(48.0f);
                        v8 v8Var3 = w8Var.c;
                        v8Var3.layout(measuredWidth3, measuredHeight2, v8Var3.getMeasuredWidth() + measuredWidth3, w8Var.c.getMeasuredHeight() + measuredHeight2);
                        int measuredWidth4 = (i5 - w8Var.d.getMeasuredWidth()) / 2;
                        int D = js8.D(32.0f, w8Var.d.getMeasuredHeight(), measuredHeight2);
                        TextView textView7 = w8Var.d;
                        textView7.layout(measuredWidth4, D, textView7.getMeasuredWidth() + measuredWidth4, w8Var.d.getMeasuredHeight() + D);
                        break;
                    } else {
                        float f7 = i6;
                        int measuredHeight3 = ((int) ((0.95f * f7) - la9Var3.getMeasuredHeight())) / 2;
                        int width = (int) ((getWidth() * 0.35f) - w8Var.a.getMeasuredWidth());
                        la9 la9Var5 = w8Var.a;
                        la9Var5.layout(width, measuredHeight3, la9Var5.getMeasuredWidth() + width, w8Var.a.getMeasuredHeight() + measuredHeight3);
                        float f8 = i5;
                        float f9 = 0.4f * f8;
                        int i16 = (int) f9;
                        int i17 = (int) (0.12f * f7);
                        TextView textView8 = w8Var.e;
                        textView8.layout(i16, i17, textView8.getMeasuredWidth() + i16, w8Var.e.getMeasuredHeight() + i17);
                        int i18 = (int) (0.24f * f7);
                        TextView textView9 = w8Var.f;
                        textView9.layout(i16, i18, textView9.getMeasuredWidth() + i16, w8Var.f.getMeasuredHeight() + i18);
                        float f10 = f8 * 0.6f;
                        int y2 = (int) nq1.y(f10, w8Var.c.getMeasuredWidth(), 2.0f, f9);
                        int i19 = (int) (f7 * 0.8f);
                        v8 v8Var4 = w8Var.c;
                        v8Var4.layout(y2, i19, v8Var4.getMeasuredWidth() + y2, w8Var.c.getMeasuredHeight() + i19);
                        int y3 = (int) nq1.y(f10, w8Var.d.getMeasuredWidth(), 2.0f, f9);
                        int D2 = js8.D(16.0f, w8Var.d.getMeasuredHeight(), i19);
                        TextView textView10 = w8Var.d;
                        textView10.layout(y3, D2, textView10.getMeasuredWidth() + y3, w8Var.d.getMeasuredHeight() + D2);
                        break;
                    }
                } else if (b2 == 5) {
                    if (i3 <= i4) {
                        int i20 = bm.q.y;
                        la9 la9Var6 = w8Var.a;
                        if (i20 < 1800) {
                            f = i6;
                            int i21 = (int) (0.06f * f);
                            la9Var6.layout(0, i21, la9Var6.getMeasuredWidth(), w8Var.a.getMeasuredHeight() + i21);
                            int i22 = (int) (0.463f * f);
                            TextView textView11 = w8Var.e;
                            textView11.layout(0, i22, textView11.getMeasuredWidth(), w8Var.e.getMeasuredHeight() + i22);
                            f2 = 0.543f;
                        } else {
                            f = i6;
                            int i23 = (int) (0.148f * f);
                            la9Var6.layout(0, i23, la9Var6.getMeasuredWidth(), w8Var.a.getMeasuredHeight() + i23);
                            int i24 = (int) (0.551f * f);
                            TextView textView12 = w8Var.e;
                            textView12.layout(0, i24, textView12.getMeasuredWidth(), w8Var.e.getMeasuredHeight() + i24);
                            f2 = 0.631f;
                        }
                        int i25 = (int) (f * f2);
                        int measuredWidth5 = (getMeasuredWidth() - w8Var.h.getMeasuredWidth()) / 2;
                        LinearLayout linearLayout = w8Var.h;
                        linearLayout.layout(measuredWidth5, i25, linearLayout.getMeasuredWidth() + measuredWidth5, w8Var.h.getMeasuredHeight() + i25);
                        int measuredWidth6 = (i5 - w8Var.c.getMeasuredWidth()) / 2;
                        int i26 = (int) (i6 * 0.853f);
                        v8 v8Var5 = w8Var.c;
                        v8Var5.layout(measuredWidth6, i26, v8Var5.getMeasuredWidth() + measuredWidth6, w8Var.c.getMeasuredHeight() + i26);
                        break;
                    } else {
                        int measuredHeight4 = (i6 - w8Var.a.getMeasuredHeight()) / 2;
                        la9 la9Var7 = w8Var.a;
                        la9Var7.layout(0, measuredHeight4, la9Var7.getMeasuredWidth(), w8Var.a.getMeasuredHeight() + measuredHeight4);
                        float f11 = i5;
                        float f12 = 0.4f * f11;
                        int i27 = (int) f12;
                        float f13 = i6;
                        int i28 = (int) (0.08f * f13);
                        TextView textView13 = w8Var.e;
                        textView13.layout(i27, i28, textView13.getMeasuredWidth() + i27, w8Var.e.getMeasuredHeight() + i28);
                        float f14 = f11 * 0.6f;
                        int y4 = (int) nq1.y(f14, w8Var.h.getMeasuredWidth(), 2.0f, f12);
                        int i29 = (int) (0.25f * f13);
                        LinearLayout linearLayout2 = w8Var.h;
                        linearLayout2.layout(y4, i29, linearLayout2.getMeasuredWidth() + y4, w8Var.h.getMeasuredHeight() + i29);
                        int y5 = (int) nq1.y(f14, w8Var.c.getMeasuredWidth(), 2.0f, f12);
                        int i30 = (int) (f13 * 0.78f);
                        v8 v8Var6 = w8Var.c;
                        v8Var6.layout(y5, i30, v8Var6.getMeasuredWidth() + y5, w8Var.c.getMeasuredHeight() + i30);
                        break;
                    }
                } else if (b2 == 6) {
                    la9 la9Var8 = w8Var.a;
                    if (i3 <= i4) {
                        int i31 = (int) (i6 * 0.3f);
                        int measuredWidth7 = (i5 - la9Var8.getMeasuredWidth()) / 2;
                        la9 la9Var9 = w8Var.a;
                        la9Var9.layout(measuredWidth7, i31, la9Var9.getMeasuredWidth() + measuredWidth7, w8Var.a.getMeasuredHeight() + i31);
                        int w2 = op9.w(24.0f, w8Var.a.getMeasuredHeight(), i31);
                        TextView textView14 = w8Var.e;
                        textView14.layout(0, w2, textView14.getMeasuredWidth(), w8Var.e.getMeasuredHeight() + w2);
                        int textSize2 = (int) (w8Var.e.getTextSize() + bm.M(16.0f) + w2);
                        TextView textView15 = w8Var.f;
                        textView15.layout(0, textSize2, textView15.getMeasuredWidth(), w8Var.f.getMeasuredHeight() + textSize2);
                        int measuredWidth8 = (i5 - w8Var.c.getMeasuredWidth()) / 2;
                        int measuredHeight5 = (i6 - w8Var.c.getMeasuredHeight()) - bm.M(48.0f);
                        v8 v8Var7 = w8Var.c;
                        v8Var7.layout(measuredWidth8, measuredHeight5, v8Var7.getMeasuredWidth() + measuredWidth8, w8Var.c.getMeasuredHeight() + measuredHeight5);
                        break;
                    } else {
                        int measuredHeight6 = (i6 - la9Var8.getMeasuredHeight()) / 2;
                        float f15 = i5;
                        int measuredWidth9 = ((int) ((0.5f * f15) - w8Var.a.getMeasuredWidth())) / 2;
                        la9 la9Var10 = w8Var.a;
                        la9Var10.layout(measuredWidth9, measuredHeight6, la9Var10.getMeasuredWidth() + measuredWidth9, w8Var.a.getMeasuredHeight() + measuredHeight6);
                        float f16 = 0.4f * f15;
                        int i32 = (int) f16;
                        float f17 = i6;
                        int i33 = (int) (0.14f * f17);
                        TextView textView16 = w8Var.e;
                        textView16.layout(i32, i33, textView16.getMeasuredWidth() + i32, w8Var.e.getMeasuredHeight() + i33);
                        int i34 = (int) (0.31f * f17);
                        TextView textView17 = w8Var.f;
                        textView17.layout(i32, i34, textView17.getMeasuredWidth() + i32, w8Var.f.getMeasuredHeight() + i34);
                        int y6 = (int) nq1.y(f15 * 0.6f, w8Var.c.getMeasuredWidth(), 2.0f, f16);
                        int i35 = (int) (f17 * 0.78f);
                        v8 v8Var8 = w8Var.c;
                        v8Var8.layout(y6, i35, v8Var8.getMeasuredWidth() + y6, w8Var.c.getMeasuredHeight() + i35);
                        break;
                    }
                }
                break;
            case 1:
                fgc fgcVar = (fgc) eVar;
                aVar4 = ((e) fgcVar).actionBar;
                aVar5 = ((e) fgcVar).actionBar;
                aVar4.layout(0, 0, i3, aVar5.getMeasuredHeight());
                int i36 = i3 - i;
                int i37 = i4 - i2;
                la9 la9Var11 = fgcVar.a;
                if (i3 <= i4) {
                    int i38 = (int) (i37 * 0.3f);
                    int measuredWidth10 = (i36 - la9Var11.getMeasuredWidth()) / 2;
                    la9 la9Var12 = fgcVar.a;
                    la9Var12.layout(measuredWidth10, i38, la9Var12.getMeasuredWidth() + measuredWidth10, fgcVar.a.getMeasuredHeight() + i38);
                    int w3 = op9.w(16.0f, fgcVar.a.getMeasuredHeight(), i38);
                    TextView textView18 = fgcVar.c;
                    textView18.layout(0, w3, textView18.getMeasuredWidth(), fgcVar.c.getMeasuredHeight() + w3);
                    int w4 = op9.w(12.0f, fgcVar.c.getMeasuredHeight(), w3);
                    dya dyaVar = fgcVar.d;
                    dyaVar.layout(0, w4, dyaVar.getMeasuredWidth(), fgcVar.d.getMeasuredHeight() + w4);
                    int measuredWidth11 = (i36 - fgcVar.b.getMeasuredWidth()) / 2;
                    int measuredHeight7 = (i37 - fgcVar.b.getMeasuredHeight()) - bm.M(48.0f);
                    TextView textView19 = fgcVar.b;
                    textView19.layout(measuredWidth11, measuredHeight7, textView19.getMeasuredWidth() + measuredWidth11, fgcVar.b.getMeasuredHeight() + measuredHeight7);
                    break;
                } else {
                    int measuredHeight8 = (i37 - la9Var11.getMeasuredHeight()) / 2;
                    la9 la9Var13 = fgcVar.a;
                    la9Var13.layout(0, measuredHeight8, la9Var13.getMeasuredWidth(), fgcVar.a.getMeasuredHeight() + measuredHeight8);
                    float f18 = i36;
                    float f19 = 0.4f * f18;
                    int i39 = (int) f19;
                    float f20 = i37;
                    int i40 = (int) (0.22f * f20);
                    TextView textView20 = fgcVar.c;
                    textView20.layout(i39, i40, textView20.getMeasuredWidth() + i39, fgcVar.c.getMeasuredHeight() + i40);
                    int i41 = (int) (0.39f * f20);
                    dya dyaVar2 = fgcVar.d;
                    dyaVar2.layout(i39, i41, dyaVar2.getMeasuredWidth() + i39, fgcVar.d.getMeasuredHeight() + i41);
                    int y7 = (int) nq1.y(f18 * 0.6f, fgcVar.b.getMeasuredWidth(), 2.0f, f19);
                    int i42 = (int) (f20 * 0.64f);
                    TextView textView21 = fgcVar.b;
                    textView21.layout(y7, i42, textView21.getMeasuredWidth() + y7, fgcVar.b.getMeasuredHeight() + i42);
                    break;
                }
            default:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) eVar;
                jd jdVar = usersSelectActivity.a;
                jdVar.layout(0, 0, jdVar.getMeasuredWidth(), usersSelectActivity.a.getMeasuredHeight());
                usersSelectActivity.d.layout(0, usersSelectActivity.a.getMeasuredHeight(), usersSelectActivity.d.getMeasuredWidth(), usersSelectActivity.d.getMeasuredHeight() + usersSelectActivity.a.getMeasuredHeight());
                usersSelectActivity.f.layout(0, usersSelectActivity.a.getMeasuredHeight(), usersSelectActivity.f.getMeasuredWidth(), usersSelectActivity.f.getMeasuredHeight() + usersSelectActivity.a.getMeasuredHeight());
                usersSelectActivity.e.layout(0, usersSelectActivity.a.getMeasuredHeight(), usersSelectActivity.f.getMeasuredWidth(), usersSelectActivity.e.getMeasuredHeight() + usersSelectActivity.a.getMeasuredHeight());
                it4 it4Var = usersSelectActivity.r;
                if (it4Var != null) {
                    boolean z2 = kh6.a0;
                    FrameLayout.LayoutParams layoutParams = usersSelectActivity.s;
                    int measuredWidth12 = z2 ? layoutParams.leftMargin : ((i3 - i) - layoutParams.rightMargin) - it4Var.getMeasuredWidth();
                    int measuredHeight9 = ((i4 - i2) - usersSelectActivity.s.bottomMargin) - usersSelectActivity.r.getMeasuredHeight();
                    it4 it4Var2 = usersSelectActivity.r;
                    it4Var2.layout(measuredWidth12, measuredHeight9, it4Var2.getMeasuredWidth() + measuredWidth12, usersSelectActivity.r.getMeasuredHeight() + measuredHeight9);
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                w8 w8Var = (w8) eVar;
                byte b2 = w8Var.w;
                aVar = ((e) w8Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) w8Var).actionBar;
                    aVar2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
                }
                if (b2 == 0) {
                    la9 la9Var = w8Var.a;
                    if (size > size2) {
                        float f = size;
                        la9Var.measure(View.MeasureSpec.makeMeasureSpec((int) (0.45f * f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (size2 * 0.68f), TLObject.FLAG_30));
                        int i3 = (int) (f * 0.6f);
                        w8Var.e.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        w8Var.f.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        w8Var.c.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                    } else {
                        la9Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (size2 * 0.399f), TLObject.FLAG_30));
                        w8Var.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        w8Var.f.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        w8Var.c.measure(js8.f(72.0f, size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                    }
                } else if (b2 == 3) {
                    w8Var.a.measure(View.MeasureSpec.makeMeasureSpec(bm.M(150.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(150.0f), TLObject.FLAG_30));
                    if (size > size2) {
                        float f2 = size;
                        w8Var.d.measure(View.MeasureSpec.makeMeasureSpec((int) (0.45f * f2), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        int i4 = (int) (f2 * 0.6f);
                        w8Var.e.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        w8Var.f.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        w8Var.c.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                    } else {
                        w8Var.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        w8Var.f.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        w8Var.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        w8Var.c.measure(js8.f(48.0f, size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                    }
                } else if (b2 == 5) {
                    la9 la9Var2 = w8Var.a;
                    if (size > size2) {
                        float f3 = size;
                        la9Var2.measure(View.MeasureSpec.makeMeasureSpec((int) (0.45f * f3), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (size2 * 0.68f), TLObject.FLAG_30));
                        int i5 = (int) (f3 * 0.6f);
                        w8Var.e.measure(View.MeasureSpec.makeMeasureSpec(i5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        w8Var.h.measure(View.MeasureSpec.makeMeasureSpec(i5, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        w8Var.c.measure(View.MeasureSpec.makeMeasureSpec(i5, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                    } else {
                        la9Var2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (size2 * 0.399f), TLObject.FLAG_30));
                        w8Var.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        w8Var.h.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        w8Var.c.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                    }
                } else if (b2 == 6) {
                    la9 la9Var3 = w8Var.a;
                    if (b2 == 6) {
                        la9Var3.measure(View.MeasureSpec.makeMeasureSpec(bm.M(140.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(140.0f), TLObject.FLAG_30));
                    } else {
                        la9Var3.measure(View.MeasureSpec.makeMeasureSpec(bm.M(100.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(100.0f), TLObject.FLAG_30));
                    }
                    TextView textView = w8Var.e;
                    if (size > size2) {
                        int i6 = (int) (size * 0.6f);
                        textView.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        w8Var.f.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        w8Var.c.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                    } else {
                        textView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        w8Var.f.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, 0));
                        v8 v8Var = w8Var.c;
                        if (b2 == 6) {
                            v8Var.measure(js8.f(48.0f, size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                        } else {
                            v8Var.measure(js8.f(72.0f, size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                        }
                    }
                }
                setMeasuredDimension(size, size2);
                break;
            case 1:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                fgc fgcVar = (fgc) eVar;
                aVar3 = ((e) fgcVar).actionBar;
                aVar3.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), i2);
                if (size3 > size4) {
                    float f4 = size3;
                    fgcVar.a.measure(View.MeasureSpec.makeMeasureSpec((int) (0.45f * f4), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (size4 * 0.68f), TLObject.FLAG_30));
                    int i7 = (int) (f4 * 0.6f);
                    fgcVar.c.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size4, 0));
                    fgcVar.d.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size4, 0));
                    fgcVar.e.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size4, 0));
                    fgcVar.b.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), TLObject.FLAG_30));
                } else {
                    float f5 = fgcVar.P == 7 ? dv7.p2 : dv7.V1;
                    fgcVar.a.measure(View.MeasureSpec.makeMeasureSpec(bm.M(f5), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(f5), TLObject.FLAG_30));
                    fgcVar.c.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size4, 0));
                    fgcVar.d.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size4, 0));
                    fgcVar.e.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size4, 0));
                    fgcVar.b.measure(js8.f(48.0f, size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
                }
                setMeasuredDimension(size3, size4);
                break;
            default:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) eVar;
                int size5 = View.MeasureSpec.getSize(i);
                int size6 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size5, size6);
                usersSelectActivity.a.measure(View.MeasureSpec.makeMeasureSpec(size5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((bm.R1() || size6 > size5) ? bm.M(144.0f) : bm.M(56.0f), TLObject.FLAG_31));
                usersSelectActivity.d.measure(View.MeasureSpec.makeMeasureSpec(size5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size6 - usersSelectActivity.a.getMeasuredHeight(), TLObject.FLAG_30));
                usersSelectActivity.f.measure(View.MeasureSpec.makeMeasureSpec(size5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size6 - usersSelectActivity.a.getMeasuredHeight(), TLObject.FLAG_30));
                usersSelectActivity.e.measure(View.MeasureSpec.makeMeasureSpec(size5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size6 - usersSelectActivity.a.getMeasuredHeight(), TLObject.FLAG_30));
                it4 it4Var = usersSelectActivity.r;
                if (it4Var != null) {
                    int i8 = usersSelectActivity.s.width;
                    it4Var.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
                    break;
                }
                break;
        }
    }
}
