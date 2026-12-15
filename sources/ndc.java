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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ndc extends FrameLayout {
    public final ImageView a;
    public final ny0 b;
    public final jyb c;
    public final TextView d;
    public final ldc e;
    public final View f;
    public final View h;
    public final /* synthetic */ qdc n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ndc(qdc qdcVar, Context context) {
        super(context);
        this.n = qdcVar;
        View view = new View(context);
        this.f = view;
        int i = vxb.b5;
        rxb rxbVar = qdcVar.H0;
        String str = qdcVar.p1;
        xyb.h(i, rxbVar, view);
        addView(view, x2f.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_back);
        int i2 = vxb.d5;
        rxb rxbVar2 = qdcVar.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        xyb.s(imageView, i2, rxbVar2, mode);
        int i3 = vxb.c6;
        final byte b = 1;
        tv9 c0 = vxb.c0(vxb.u0(i3, qdcVar.H0), 1, -1);
        tyb M = xyb.M(i3);
        rxb rxbVar3 = qdcVar.H0;
        imageView.setBackground(c0);
        xyb.j(imageView, c0, null, M, rxbVar3);
        imageView.setAlpha(0.0f);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: kdc
            public final /* synthetic */ ndc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b2;
                ndc ndcVar = this.b;
                switch (b3) {
                    case 0:
                        ndcVar.n.dismiss();
                        break;
                    default:
                        ldc ldcVar = ndcVar.e;
                        mdc mdcVar = new mdc(ndcVar.getContext(), null);
                        Drawable mutate = ndcVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i4 = vxb.A8;
                        qdc qdcVar2 = ndcVar.n;
                        xyb.x(ndcVar, mutate, i4, qdcVar2.H0, PorterDuff.Mode.MULTIPLY);
                        mdcVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = afc.O;
                        ArrayList arrayList = new ArrayList(fi6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            ci6 ci6Var = (ci6) arrayList.get(i5);
                            if (ci6Var == null || (((str2 = ci6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(ci6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new v56(fi6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            ci6 ci6Var2 = (ci6) arrayList.get(i6);
                            if (!ci6Var2.f.equals(qdcVar2.p1) && "remote".equals(ci6Var2.d)) {
                                TextUtils.equals(qdcVar2.q1, ci6Var2.f);
                                c8 c8Var = new c8(2, qdcVar2.H0, ndcVar.getContext(), z, i6 == arrayList.size() - 1);
                                c8Var.setText(qdc.A0(qdc.F0(ci6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(qdcVar2.q1, ci6Var2.f));
                                c8Var.setOnClickListener(new rx4(ndcVar, runnableArr, ci6Var2, (byte) 25));
                                mdcVar.addView(c8Var);
                                z = false;
                            }
                            i6++;
                        }
                        o8 o8Var = new o8(mdcVar, -2, -2);
                        runnableArr[0] = new tp1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        ldcVar.getLocationInWindow(iArr);
                        Point point = bm.q;
                        mdcVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = mdcVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        o8Var.showAtLocation(qdcVar2.b, 51, iArr[0] - bm.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? bm.M(8.0f) + (i7 - measuredHeight) : (ldcVar.getMeasuredHeight() + i7) - bm.M(8.0f));
                        break;
                }
            }
        });
        addView(imageView, x2f.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        ny0 ny0Var = new ny0((byte) 8, context, this);
        this.b = ny0Var;
        xyb.X(ny0Var, i2, qdcVar.H0);
        ny0Var.setTextSize(1, 20.0f);
        ny0Var.setTypeface(bm.o());
        ny0Var.setText(fi6.M0(2131753752, null));
        ny0Var.setPivotX(0.0f);
        ny0Var.setPivotY(0.0f);
        addView(ny0Var, x2f.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        jyb jybVar = new jyb((byte) 20, context, this);
        this.c = jybVar;
        if (fi6.a0) {
            jybVar.setGravity(5);
        }
        jybVar.setPivotX(0.0f);
        jybVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            xyb.X(textView, vxb.yj, qdcVar.H0);
            textView.setTextSize(1, 14.0f);
            textView.setText(qdc.A0(qdc.F0(str, null, null, false)));
            textView.setPadding(0, bm.M(2.0f), 0, bm.M(2.0f));
        }
        ImageView k = go4.k(context, R.drawable.search_arrow);
        int i4 = vxb.yj;
        xyb.s(k, i4, qdcVar.H0, mode);
        if (fi6.a0) {
            k.setScaleX(-1.0f);
        }
        ldc ldcVar = new ldc(this, context);
        this.e = ldcVar;
        if (fi6.a0) {
            ldcVar.setGravity(5);
        }
        ldcVar.b(0.25f, 350L, f73.h);
        xyb.U(ldcVar, i4, qdcVar.H0);
        ldcVar.setTextSize(bm.M(14.0f));
        ldcVar.setText(qdc.A0(qdc.F0(qdcVar.q1, null, null, false)));
        ldcVar.setPadding(bm.M(4.0f), bm.M(2.0f), bm.M(4.0f), bm.M(2.0f));
        ldcVar.setOnClickListener(new View.OnClickListener(this) { // from class: kdc
            public final /* synthetic */ ndc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b;
                ndc ndcVar = this.b;
                switch (b3) {
                    case 0:
                        ndcVar.n.dismiss();
                        break;
                    default:
                        ldc ldcVar2 = ndcVar.e;
                        mdc mdcVar = new mdc(ndcVar.getContext(), null);
                        Drawable mutate = ndcVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i42 = vxb.A8;
                        qdc qdcVar2 = ndcVar.n;
                        xyb.x(ndcVar, mutate, i42, qdcVar2.H0, PorterDuff.Mode.MULTIPLY);
                        mdcVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = afc.O;
                        ArrayList arrayList = new ArrayList(fi6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            ci6 ci6Var = (ci6) arrayList.get(i5);
                            if (ci6Var == null || (((str2 = ci6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(ci6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new v56(fi6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            ci6 ci6Var2 = (ci6) arrayList.get(i6);
                            if (!ci6Var2.f.equals(qdcVar2.p1) && "remote".equals(ci6Var2.d)) {
                                TextUtils.equals(qdcVar2.q1, ci6Var2.f);
                                c8 c8Var = new c8(2, qdcVar2.H0, ndcVar.getContext(), z, i6 == arrayList.size() - 1);
                                c8Var.setText(qdc.A0(qdc.F0(ci6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(qdcVar2.q1, ci6Var2.f));
                                c8Var.setOnClickListener(new rx4(ndcVar, runnableArr, ci6Var2, (byte) 25));
                                mdcVar.addView(c8Var);
                                z = false;
                            }
                            i6++;
                        }
                        o8 o8Var = new o8(mdcVar, -2, -2);
                        runnableArr[0] = new tp1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        ldcVar2.getLocationInWindow(iArr);
                        Point point = bm.q;
                        mdcVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = mdcVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        o8Var.showAtLocation(qdcVar2.b, 51, iArr[0] - bm.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? bm.M(8.0f) + (i7 - measuredHeight) : (ldcVar2.getMeasuredHeight() + i7) - bm.M(8.0f));
                        break;
                }
            }
        });
        boolean z = fi6.a0;
        TextView textView2 = this.d;
        if (z) {
            jybVar.addView(ldcVar, x2f.t(-2, -2, 16, 0, 0, textView2 != null ? 3 : 0, 0));
            if (this.d != null) {
                jybVar.addView(k, x2f.t(-2, -2, 16, 0, 1, 0, 0));
                jybVar.addView(this.d, x2f.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                jybVar.addView(textView2, x2f.t(-2, -2, 16, 0, 0, 4, 0));
                jybVar.addView(k, x2f.t(-2, -2, 16, 0, 1, 0, 0));
            }
            jybVar.addView(ldcVar, x2f.t(-2, -2, 16, this.d != null ? 3 : 0, 0, 0, 0));
        }
        addView(jybVar, x2f.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        xyb.h(vxb.P5, qdcVar.H0, view2);
        view2.setAlpha(0.0f);
        addView(view2, x2f.d(-1, bm.h1() / bm.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(78.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = c4f.a((f - bm.m) / bm.M(64.0f), 0.0f, 1.0f);
        if (!this.n.E0()) {
            a = 1.0f;
        }
        float interpolation = f73.g.getInterpolation(a);
        float U1 = bm.U1(0.85f, 1.0f, interpolation);
        ny0 ny0Var = this.b;
        ny0Var.setScaleX(U1);
        ny0Var.setScaleY(bm.U1(0.85f, 1.0f, interpolation));
        ny0Var.setTranslationY(bm.U1(bm.O(-12.0f), 0.0f, interpolation));
        boolean z = fi6.a0;
        jyb jybVar = this.c;
        if (!z) {
            ny0Var.setTranslationX(bm.U1(bm.O(50.0f), 0.0f, interpolation));
            jybVar.setTranslationX(bm.U1(bm.O(50.0f), 0.0f, interpolation));
        }
        jybVar.setTranslationY(bm.U1(bm.O(-22.0f), 0.0f, interpolation));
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
