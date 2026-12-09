// default package

import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class acc extends FrameLayout {
    public final ImageView a;
    public final ny0 b;
    public final bxb c;
    public final TextView d;
    public final ybc e;
    public final View f;
    public final View h;
    public final /* synthetic */ dcc n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public acc(dcc dccVar, Context context) {
        super(context);
        this.n = dccVar;
        View view = new View(context);
        this.f = view;
        int i = nwb.h5;
        iwb iwbVar = dccVar.H0;
        String str = dccVar.p1;
        lxb.h(i, iwbVar, view);
        addView(view, k1f.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_back);
        int i2 = nwb.j5;
        iwb iwbVar2 = dccVar.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        lxb.s(imageView, i2, iwbVar2, mode);
        int i3 = nwb.i6;
        final byte b = 1;
        pg0 f0 = nwb.f0(nwb.w0(i3, dccVar.H0), 1, -1);
        hxb M = lxb.M(i3);
        iwb iwbVar3 = dccVar.H0;
        imageView.setBackground(f0);
        lxb.j(imageView, f0, null, M, iwbVar3);
        imageView.setAlpha(0.0f);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: xbc
            public final /* synthetic */ acc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b2;
                acc accVar = this.b;
                switch (b3) {
                    case 0:
                        accVar.n.dismiss();
                        break;
                    default:
                        ybc ybcVar = accVar.e;
                        zbc zbcVar = new zbc(accVar.getContext(), null);
                        Drawable mutate = accVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i4 = nwb.G8;
                        dcc dccVar2 = accVar.n;
                        lxb.x(accVar, mutate, i4, dccVar2.H0, PorterDuff.Mode.MULTIPLY);
                        zbcVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = ndc.O;
                        ArrayList arrayList = new ArrayList(kh6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            hh6 hh6Var = (hh6) arrayList.get(i5);
                            if (hh6Var == null || (((str2 = hh6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(hh6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new c56(kh6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            hh6 hh6Var2 = (hh6) arrayList.get(i6);
                            if (!hh6Var2.f.equals(dccVar2.p1) && "remote".equals(hh6Var2.d)) {
                                TextUtils.equals(dccVar2.q1, hh6Var2.f);
                                c8 c8Var = new c8(2, dccVar2.H0, accVar.getContext(), z, i6 == arrayList.size() - 1);
                                c8Var.setText(dcc.A0(dcc.F0(hh6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(dccVar2.q1, hh6Var2.f));
                                c8Var.setOnClickListener(new n15(accVar, runnableArr, hh6Var2, (byte) 24));
                                zbcVar.addView(c8Var);
                                z = false;
                            }
                            i6++;
                        }
                        o8 o8Var = new o8(zbcVar, -2, -2);
                        runnableArr[0] = new wp1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        ybcVar.getLocationInWindow(iArr);
                        Point point = bm.q;
                        zbcVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = zbcVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        o8Var.showAtLocation(dccVar2.b, 51, iArr[0] - bm.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? bm.M(8.0f) + (i7 - measuredHeight) : (ybcVar.getMeasuredHeight() + i7) - bm.M(8.0f));
                        break;
                }
            }
        });
        addView(imageView, k1f.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        ny0 ny0Var = new ny0((byte) 8, context, this);
        this.b = ny0Var;
        lxb.X(ny0Var, i2, dccVar.H0);
        ny0Var.setTextSize(1, 20.0f);
        ny0Var.setTypeface(bm.o());
        ny0Var.setText(kh6.M0(2131753751, null));
        ny0Var.setPivotX(0.0f);
        ny0Var.setPivotY(0.0f);
        addView(ny0Var, k1f.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        bxb bxbVar = new bxb((byte) 21, context, this);
        this.c = bxbVar;
        if (kh6.a0) {
            bxbVar.setGravity(5);
        }
        bxbVar.setPivotX(0.0f);
        bxbVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            lxb.X(textView, nwb.Ej, dccVar.H0);
            textView.setTextSize(1, 14.0f);
            textView.setText(dcc.A0(dcc.F0(str, null, null, false)));
            textView.setPadding(0, bm.M(2.0f), 0, bm.M(2.0f));
        }
        ImageView k = bh4.k(context, R.drawable.search_arrow);
        int i4 = nwb.Ej;
        lxb.s(k, i4, dccVar.H0, mode);
        if (kh6.a0) {
            k.setScaleX(-1.0f);
        }
        ybc ybcVar = new ybc(this, context);
        this.e = ybcVar;
        if (kh6.a0) {
            ybcVar.setGravity(5);
        }
        ybcVar.b(0.25f, 350L, t63.h);
        lxb.U(ybcVar, i4, dccVar.H0);
        ybcVar.setTextSize(bm.M(14.0f));
        ybcVar.setText(dcc.A0(dcc.F0(dccVar.q1, null, null, false)));
        ybcVar.setPadding(bm.M(4.0f), bm.M(2.0f), bm.M(4.0f), bm.M(2.0f));
        ybcVar.setOnClickListener(new View.OnClickListener(this) { // from class: xbc
            public final /* synthetic */ acc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b;
                acc accVar = this.b;
                switch (b3) {
                    case 0:
                        accVar.n.dismiss();
                        break;
                    default:
                        ybc ybcVar2 = accVar.e;
                        zbc zbcVar = new zbc(accVar.getContext(), null);
                        Drawable mutate = accVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i42 = nwb.G8;
                        dcc dccVar2 = accVar.n;
                        lxb.x(accVar, mutate, i42, dccVar2.H0, PorterDuff.Mode.MULTIPLY);
                        zbcVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = ndc.O;
                        ArrayList arrayList = new ArrayList(kh6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            hh6 hh6Var = (hh6) arrayList.get(i5);
                            if (hh6Var == null || (((str2 = hh6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(hh6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new c56(kh6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            hh6 hh6Var2 = (hh6) arrayList.get(i6);
                            if (!hh6Var2.f.equals(dccVar2.p1) && "remote".equals(hh6Var2.d)) {
                                TextUtils.equals(dccVar2.q1, hh6Var2.f);
                                c8 c8Var = new c8(2, dccVar2.H0, accVar.getContext(), z, i6 == arrayList.size() - 1);
                                c8Var.setText(dcc.A0(dcc.F0(hh6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(dccVar2.q1, hh6Var2.f));
                                c8Var.setOnClickListener(new n15(accVar, runnableArr, hh6Var2, (byte) 24));
                                zbcVar.addView(c8Var);
                                z = false;
                            }
                            i6++;
                        }
                        o8 o8Var = new o8(zbcVar, -2, -2);
                        runnableArr[0] = new wp1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        ybcVar2.getLocationInWindow(iArr);
                        Point point = bm.q;
                        zbcVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = zbcVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        o8Var.showAtLocation(dccVar2.b, 51, iArr[0] - bm.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? bm.M(8.0f) + (i7 - measuredHeight) : (ybcVar2.getMeasuredHeight() + i7) - bm.M(8.0f));
                        break;
                }
            }
        });
        boolean z = kh6.a0;
        TextView textView2 = this.d;
        if (z) {
            bxbVar.addView(ybcVar, k1f.t(-2, -2, 16, 0, 0, textView2 != null ? 3 : 0, 0));
            if (this.d != null) {
                bxbVar.addView(k, k1f.t(-2, -2, 16, 0, 1, 0, 0));
                bxbVar.addView(this.d, k1f.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                bxbVar.addView(textView2, k1f.t(-2, -2, 16, 0, 0, 4, 0));
                bxbVar.addView(k, k1f.t(-2, -2, 16, 0, 1, 0, 0));
            }
            bxbVar.addView(ybcVar, k1f.t(-2, -2, 16, this.d != null ? 3 : 0, 0, 0, 0));
        }
        addView(bxbVar, k1f.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        lxb.h(nwb.V5, dccVar.H0, view2);
        view2.setAlpha(0.0f);
        addView(view2, k1f.d(-1, bm.h1() / bm.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(78.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = r2f.a((f - bm.m) / bm.M(64.0f), 0.0f, 1.0f);
        if (!this.n.E0()) {
            a = 1.0f;
        }
        float interpolation = t63.g.getInterpolation(a);
        float U1 = bm.U1(0.85f, 1.0f, interpolation);
        ny0 ny0Var = this.b;
        ny0Var.setScaleX(U1);
        ny0Var.setScaleY(bm.U1(0.85f, 1.0f, interpolation));
        ny0Var.setTranslationY(bm.U1(bm.O(-12.0f), 0.0f, interpolation));
        boolean z = kh6.a0;
        bxb bxbVar = this.c;
        if (!z) {
            ny0Var.setTranslationX(bm.U1(bm.O(50.0f), 0.0f, interpolation));
            bxbVar.setTranslationX(bm.U1(bm.O(50.0f), 0.0f, interpolation));
        }
        bxbVar.setTranslationY(bm.U1(bm.O(-22.0f), 0.0f, interpolation));
        float U12 = bm.U1(0.0f, bm.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(U12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float U13 = bm.U1(0.0f, bm.O(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(U13);
        view.setAlpha(f2);
    }
}
