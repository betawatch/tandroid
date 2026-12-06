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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gbc extends FrameLayout {
    public final ImageView a;
    public final iy0 b;
    public final gwb c;
    public final TextView d;
    public final ebc e;
    public final View f;
    public final View h;
    public final /* synthetic */ jbc n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gbc(jbc jbcVar, Context context) {
        super(context);
        this.n = jbcVar;
        View view = new View(context);
        this.f = view;
        int i = svb.h5;
        nvb nvbVar = jbcVar.H0;
        String str = jbcVar.p1;
        qwb.h(i, nvbVar, view);
        addView(view, n0f.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_back);
        int i2 = svb.j5;
        nvb nvbVar2 = jbcVar.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qwb.s(imageView, i2, nvbVar2, mode);
        int i3 = svb.i6;
        final byte b = 1;
        kg0 f0 = svb.f0(svb.w0(i3, jbcVar.H0), 1, -1);
        mwb M = qwb.M(i3);
        nvb nvbVar3 = jbcVar.H0;
        imageView.setBackground(f0);
        qwb.j(imageView, f0, null, M, nvbVar3);
        imageView.setAlpha(0.0f);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: dbc
            public final /* synthetic */ gbc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b2;
                gbc gbcVar = this.b;
                switch (b3) {
                    case 0:
                        gbcVar.n.dismiss();
                        break;
                    default:
                        ebc ebcVar = gbcVar.e;
                        fbc fbcVar = new fbc(gbcVar.getContext(), null);
                        Drawable mutate = gbcVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i4 = svb.G8;
                        jbc jbcVar2 = gbcVar.n;
                        qwb.x(gbcVar, mutate, i4, jbcVar2.H0, PorterDuff.Mode.MULTIPLY);
                        fbcVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = tcc.O;
                        ArrayList arrayList = new ArrayList(fg6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            cg6 cg6Var = (cg6) arrayList.get(i5);
                            if (cg6Var == null || (((str2 = cg6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(cg6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new w36(fg6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            cg6 cg6Var2 = (cg6) arrayList.get(i6);
                            if (!cg6Var2.f.equals(jbcVar2.p1) && "remote".equals(cg6Var2.d)) {
                                TextUtils.equals(jbcVar2.q1, cg6Var2.f);
                                c8 c8Var = new c8(2, jbcVar2.H0, gbcVar.getContext(), z, i6 == arrayList.size() - 1);
                                c8Var.setText(jbc.A0(jbc.F0(cg6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(jbcVar2.q1, cg6Var2.f));
                                c8Var.setOnClickListener(new j05(gbcVar, runnableArr, cg6Var2, (byte) 24));
                                fbcVar.addView(c8Var);
                                z = false;
                            }
                            i6++;
                        }
                        o8 o8Var = new o8(fbcVar, -2, -2);
                        runnableArr[0] = new sp1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        ebcVar.getLocationInWindow(iArr);
                        Point point = ul.q;
                        fbcVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = fbcVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        o8Var.showAtLocation(jbcVar2.b, 51, iArr[0] - ul.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? ul.M(8.0f) + (i7 - measuredHeight) : (ebcVar.getMeasuredHeight() + i7) - ul.M(8.0f));
                        break;
                }
            }
        });
        addView(imageView, n0f.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        iy0 iy0Var = new iy0((byte) 8, context, this);
        this.b = iy0Var;
        qwb.X(iy0Var, i2, jbcVar.H0);
        iy0Var.setTextSize(1, 20.0f);
        iy0Var.setTypeface(ul.o());
        iy0Var.setText(fg6.M0(2131753751, null));
        iy0Var.setPivotX(0.0f);
        iy0Var.setPivotY(0.0f);
        addView(iy0Var, n0f.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        gwb gwbVar = new gwb((byte) 21, context, this);
        this.c = gwbVar;
        if (fg6.a0) {
            gwbVar.setGravity(5);
        }
        gwbVar.setPivotX(0.0f);
        gwbVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            qwb.X(textView, svb.Ej, jbcVar.H0);
            textView.setTextSize(1, 14.0f);
            textView.setText(jbc.A0(jbc.F0(str, null, null, false)));
            textView.setPadding(0, ul.M(2.0f), 0, ul.M(2.0f));
        }
        ImageView k = xg4.k(context, R.drawable.search_arrow);
        int i4 = svb.Ej;
        qwb.s(k, i4, jbcVar.H0, mode);
        if (fg6.a0) {
            k.setScaleX(-1.0f);
        }
        ebc ebcVar = new ebc(this, context);
        this.e = ebcVar;
        if (fg6.a0) {
            ebcVar.setGravity(5);
        }
        ebcVar.b(0.25f, 350L, n63.h);
        qwb.U(ebcVar, i4, jbcVar.H0);
        ebcVar.setTextSize(ul.M(14.0f));
        ebcVar.setText(jbc.A0(jbc.F0(jbcVar.q1, null, null, false)));
        ebcVar.setPadding(ul.M(4.0f), ul.M(2.0f), ul.M(4.0f), ul.M(2.0f));
        ebcVar.setOnClickListener(new View.OnClickListener(this) { // from class: dbc
            public final /* synthetic */ gbc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b;
                gbc gbcVar = this.b;
                switch (b3) {
                    case 0:
                        gbcVar.n.dismiss();
                        break;
                    default:
                        ebc ebcVar2 = gbcVar.e;
                        fbc fbcVar = new fbc(gbcVar.getContext(), null);
                        Drawable mutate = gbcVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i42 = svb.G8;
                        jbc jbcVar2 = gbcVar.n;
                        qwb.x(gbcVar, mutate, i42, jbcVar2.H0, PorterDuff.Mode.MULTIPLY);
                        fbcVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = tcc.O;
                        ArrayList arrayList = new ArrayList(fg6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            cg6 cg6Var = (cg6) arrayList.get(i5);
                            if (cg6Var == null || (((str2 = cg6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(cg6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new w36(fg6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            cg6 cg6Var2 = (cg6) arrayList.get(i6);
                            if (!cg6Var2.f.equals(jbcVar2.p1) && "remote".equals(cg6Var2.d)) {
                                TextUtils.equals(jbcVar2.q1, cg6Var2.f);
                                c8 c8Var = new c8(2, jbcVar2.H0, gbcVar.getContext(), z, i6 == arrayList.size() - 1);
                                c8Var.setText(jbc.A0(jbc.F0(cg6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(jbcVar2.q1, cg6Var2.f));
                                c8Var.setOnClickListener(new j05(gbcVar, runnableArr, cg6Var2, (byte) 24));
                                fbcVar.addView(c8Var);
                                z = false;
                            }
                            i6++;
                        }
                        o8 o8Var = new o8(fbcVar, -2, -2);
                        runnableArr[0] = new sp1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        ebcVar2.getLocationInWindow(iArr);
                        Point point = ul.q;
                        fbcVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = fbcVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        o8Var.showAtLocation(jbcVar2.b, 51, iArr[0] - ul.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? ul.M(8.0f) + (i7 - measuredHeight) : (ebcVar2.getMeasuredHeight() + i7) - ul.M(8.0f));
                        break;
                }
            }
        });
        boolean z = fg6.a0;
        TextView textView2 = this.d;
        if (z) {
            gwbVar.addView(ebcVar, n0f.t(-2, -2, 16, 0, 0, textView2 != null ? 3 : 0, 0));
            if (this.d != null) {
                gwbVar.addView(k, n0f.t(-2, -2, 16, 0, 1, 0, 0));
                gwbVar.addView(this.d, n0f.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                gwbVar.addView(textView2, n0f.t(-2, -2, 16, 0, 0, 4, 0));
                gwbVar.addView(k, n0f.t(-2, -2, 16, 0, 1, 0, 0));
            }
            gwbVar.addView(ebcVar, n0f.t(-2, -2, 16, this.d != null ? 3 : 0, 0, 0, 0));
        }
        addView(gwbVar, n0f.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        qwb.h(svb.V5, jbcVar.H0, view2);
        view2.setAlpha(0.0f);
        addView(view2, n0f.d(-1, ul.g1() / ul.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(78.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = t1f.a((f - ul.m) / ul.M(64.0f), 0.0f, 1.0f);
        if (!this.n.E0()) {
            a = 1.0f;
        }
        float interpolation = n63.g.getInterpolation(a);
        float T1 = ul.T1(0.85f, 1.0f, interpolation);
        iy0 iy0Var = this.b;
        iy0Var.setScaleX(T1);
        iy0Var.setScaleY(ul.T1(0.85f, 1.0f, interpolation));
        iy0Var.setTranslationY(ul.T1(ul.O(-12.0f), 0.0f, interpolation));
        boolean z = fg6.a0;
        gwb gwbVar = this.c;
        if (!z) {
            iy0Var.setTranslationX(ul.T1(ul.O(50.0f), 0.0f, interpolation));
            gwbVar.setTranslationX(ul.T1(ul.O(50.0f), 0.0f, interpolation));
        }
        gwbVar.setTranslationY(ul.T1(ul.O(-22.0f), 0.0f, interpolation));
        float T12 = ul.T1(0.0f, ul.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(T12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float T13 = ul.T1(0.0f, ul.O(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(T13);
        view.setAlpha(f2);
    }
}
