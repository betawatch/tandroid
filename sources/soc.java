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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class soc extends FrameLayout {
    public final ImageView a;
    public final a01 b;
    public final z8c c;
    public final TextView d;
    public final qoc e;
    public final View f;
    public final View h;
    public final /* synthetic */ voc n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public soc(voc vocVar, Context context) {
        super(context);
        this.n = vocVar;
        View view = new View(context);
        this.f = view;
        int i = l8c.b5;
        h8c h8cVar = vocVar.K0;
        String str = vocVar.s1;
        n9c.h(i, h8cVar, view);
        addView(view, mgf.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_back);
        int i2 = l8c.d5;
        h8c h8cVar2 = vocVar.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n9c.s(imageView, i2, h8cVar2, mode);
        int i3 = l8c.c6;
        final byte b = 1;
        l4a d0 = l8c.d0(l8c.u0(i3, vocVar.K0), 1, -1);
        j9c M = n9c.M(i3);
        h8c h8cVar3 = vocVar.K0;
        imageView.setBackground(d0);
        n9c.j(imageView, d0, null, M, h8cVar3);
        imageView.setAlpha(0.0f);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: poc
            public final /* synthetic */ soc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b2;
                soc socVar = this.b;
                switch (b3) {
                    case 0:
                        socVar.n.dismiss();
                        break;
                    default:
                        qoc qocVar = socVar.e;
                        roc rocVar = new roc(socVar.getContext(), null);
                        Drawable mutate = socVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i4 = l8c.A8;
                        voc vocVar2 = socVar.n;
                        n9c.x(socVar, mutate, i4, vocVar2.K0, PorterDuff.Mode.MULTIPLY);
                        rocVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = hqc.R;
                        ArrayList arrayList = new ArrayList(xo6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            uo6 uo6Var = (uo6) arrayList.get(i5);
                            if (uo6Var == null || (((str2 = uo6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(uo6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new nc6(xo6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            uo6 uo6Var2 = (uo6) arrayList.get(i6);
                            if (!uo6Var2.f.equals(vocVar2.s1) && "remote".equals(uo6Var2.d)) {
                                TextUtils.equals(vocVar2.t1, uo6Var2.f);
                                c8 c8Var = new c8(2, vocVar2.K0, socVar.getContext(), z, i6 == arrayList.size() - 1);
                                c8Var.setText(voc.B0(voc.G0(uo6Var2.f, null, null)));
                                c8Var.setChecked(TextUtils.equals(vocVar2.t1, uo6Var2.f));
                                c8Var.setOnClickListener(new r75(socVar, runnableArr, uo6Var2, (byte) 24));
                                rocVar.addView(c8Var);
                                z = false;
                            }
                            i6++;
                        }
                        o8 o8Var = new o8(rocVar, -2, -2);
                        runnableArr[0] = new mr1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        qocVar.getLocationInWindow(iArr);
                        Point point = cn.q;
                        rocVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = rocVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        o8Var.showAtLocation(vocVar2.b, 51, iArr[0] - cn.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? cn.M(8.0f) + (i7 - measuredHeight) : (qocVar.getMeasuredHeight() + i7) - cn.M(8.0f));
                        break;
                }
            }
        });
        addView(imageView, mgf.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        a01 a01Var = new a01((byte) 8, context, this);
        this.b = a01Var;
        n9c.X(a01Var, i2, vocVar.K0);
        a01Var.setTextSize(1, 20.0f);
        a01Var.setTypeface(cn.o());
        a01Var.setText(xo6.M0(2131753720, null));
        a01Var.setPivotX(0.0f);
        a01Var.setPivotY(0.0f);
        addView(a01Var, mgf.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        z8c z8cVar = new z8c((byte) 21, context, this);
        this.c = z8cVar;
        if (xo6.a0) {
            z8cVar.setGravity(5);
        }
        z8cVar.setPivotX(0.0f);
        z8cVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            n9c.X(textView, l8c.yj, vocVar.K0);
            textView.setTextSize(1, 14.0f);
            textView.setText(voc.B0(voc.G0(str, null, null)));
            textView.setPadding(0, cn.M(2.0f), 0, cn.M(2.0f));
        }
        ImageView l = rl4.l(context, R.drawable.search_arrow);
        int i4 = l8c.yj;
        n9c.s(l, i4, vocVar.K0, mode);
        if (xo6.a0) {
            l.setScaleX(-1.0f);
        }
        qoc qocVar = new qoc(this, context);
        this.e = qocVar;
        if (xo6.a0) {
            qocVar.setGravity(5);
        }
        qocVar.b(0.25f, 350L, m93.h);
        n9c.U(qocVar, i4, vocVar.K0);
        qocVar.setTextSize(cn.M(14.0f));
        qocVar.setText(voc.B0(voc.G0(vocVar.t1, null, null)));
        qocVar.setPadding(cn.M(4.0f), cn.M(2.0f), cn.M(4.0f), cn.M(2.0f));
        qocVar.setOnClickListener(new View.OnClickListener(this) { // from class: poc
            public final /* synthetic */ soc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b;
                soc socVar = this.b;
                switch (b3) {
                    case 0:
                        socVar.n.dismiss();
                        break;
                    default:
                        qoc qocVar2 = socVar.e;
                        roc rocVar = new roc(socVar.getContext(), null);
                        Drawable mutate = socVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i42 = l8c.A8;
                        voc vocVar2 = socVar.n;
                        n9c.x(socVar, mutate, i42, vocVar2.K0, PorterDuff.Mode.MULTIPLY);
                        rocVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = hqc.R;
                        ArrayList arrayList = new ArrayList(xo6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            uo6 uo6Var = (uo6) arrayList.get(i5);
                            if (uo6Var == null || (((str2 = uo6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(uo6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new nc6(xo6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            uo6 uo6Var2 = (uo6) arrayList.get(i6);
                            if (!uo6Var2.f.equals(vocVar2.s1) && "remote".equals(uo6Var2.d)) {
                                TextUtils.equals(vocVar2.t1, uo6Var2.f);
                                c8 c8Var = new c8(2, vocVar2.K0, socVar.getContext(), z, i6 == arrayList.size() - 1);
                                c8Var.setText(voc.B0(voc.G0(uo6Var2.f, null, null)));
                                c8Var.setChecked(TextUtils.equals(vocVar2.t1, uo6Var2.f));
                                c8Var.setOnClickListener(new r75(socVar, runnableArr, uo6Var2, (byte) 24));
                                rocVar.addView(c8Var);
                                z = false;
                            }
                            i6++;
                        }
                        o8 o8Var = new o8(rocVar, -2, -2);
                        runnableArr[0] = new mr1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        qocVar2.getLocationInWindow(iArr);
                        Point point = cn.q;
                        rocVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = rocVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        o8Var.showAtLocation(vocVar2.b, 51, iArr[0] - cn.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? cn.M(8.0f) + (i7 - measuredHeight) : (qocVar2.getMeasuredHeight() + i7) - cn.M(8.0f));
                        break;
                }
            }
        });
        boolean z = xo6.a0;
        TextView textView2 = this.d;
        if (z) {
            z8cVar.addView(qocVar, mgf.t(-2, -2, 16, 0, 0, textView2 != null ? 3 : 0, 0));
            if (this.d != null) {
                z8cVar.addView(l, mgf.t(-2, -2, 16, 0, 1, 0, 0));
                z8cVar.addView(this.d, mgf.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                z8cVar.addView(textView2, mgf.t(-2, -2, 16, 0, 0, 4, 0));
                z8cVar.addView(l, mgf.t(-2, -2, 16, 0, 1, 0, 0));
            }
            z8cVar.addView(qocVar, mgf.t(-2, -2, 16, this.d != null ? 3 : 0, 0, 0, 0));
        }
        addView(z8cVar, mgf.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        n9c.h(l8c.P5, vocVar.K0, view2);
        view2.setAlpha(0.0f);
        addView(view2, mgf.d(-1, cn.i1() / cn.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(78.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = qhf.a((f - cn.m) / cn.M(64.0f), 0.0f, 1.0f);
        if (!this.n.F0()) {
            a = 1.0f;
        }
        float interpolation = m93.g.getInterpolation(a);
        float V1 = cn.V1(0.85f, 1.0f, interpolation);
        a01 a01Var = this.b;
        a01Var.setScaleX(V1);
        a01Var.setScaleY(cn.V1(0.85f, 1.0f, interpolation));
        a01Var.setTranslationY(cn.V1(cn.O(-12.0f), 0.0f, interpolation));
        boolean z = xo6.a0;
        z8c z8cVar = this.c;
        if (!z) {
            a01Var.setTranslationX(cn.V1(cn.O(50.0f), 0.0f, interpolation));
            z8cVar.setTranslationX(cn.V1(cn.O(50.0f), 0.0f, interpolation));
        }
        z8cVar.setTranslationY(cn.V1(cn.O(-22.0f), 0.0f, interpolation));
        float V12 = cn.V1(0.0f, cn.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(V12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float V13 = cn.V1(0.0f, cn.O(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(V13);
        view.setAlpha(f2);
    }
}
