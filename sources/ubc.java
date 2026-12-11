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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ubc extends FrameLayout {
    public final ImageView a;
    public final ny0 b;
    public final xwb c;
    public final TextView d;
    public final sbc e;
    public final View f;
    public final View h;
    public final /* synthetic */ xbc n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ubc(xbc xbcVar, Context context) {
        super(context);
        this.n = xbcVar;
        View view = new View(context);
        this.f = view;
        int i = jwb.h5;
        ewb ewbVar = xbcVar.H0;
        String str = xbcVar.p1;
        hxb.h(i, ewbVar, view);
        addView(view, b1f.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_back);
        int i2 = jwb.j5;
        ewb ewbVar2 = xbcVar.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hxb.s(imageView, i2, ewbVar2, mode);
        int i3 = jwb.i6;
        final byte b = 1;
        pg0 f0 = jwb.f0(jwb.w0(i3, xbcVar.H0), 1, -1);
        dxb M = hxb.M(i3);
        ewb ewbVar3 = xbcVar.H0;
        imageView.setBackground(f0);
        hxb.j(imageView, f0, null, M, ewbVar3);
        imageView.setAlpha(0.0f);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: rbc
            public final /* synthetic */ ubc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b2;
                ubc ubcVar = this.b;
                switch (b3) {
                    case 0:
                        ubcVar.n.dismiss();
                        break;
                    default:
                        sbc sbcVar = ubcVar.e;
                        tbc tbcVar = new tbc(ubcVar.getContext(), null);
                        Drawable mutate = ubcVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i4 = jwb.G8;
                        xbc xbcVar2 = ubcVar.n;
                        hxb.x(ubcVar, mutate, i4, xbcVar2.H0, PorterDuff.Mode.MULTIPLY);
                        tbcVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = hdc.O;
                        ArrayList arrayList = new ArrayList(jh6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            gh6 gh6Var = (gh6) arrayList.get(i5);
                            if (gh6Var == null || (((str2 = gh6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(gh6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new z46(jh6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            gh6 gh6Var2 = (gh6) arrayList.get(i6);
                            if (!gh6Var2.f.equals(xbcVar2.p1) && "remote".equals(gh6Var2.d)) {
                                TextUtils.equals(xbcVar2.q1, gh6Var2.f);
                                c8 c8Var = new c8(2, xbcVar2.H0, ubcVar.getContext(), z, i6 == arrayList.size() - 1);
                                c8Var.setText(xbc.A0(xbc.F0(gh6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(xbcVar2.q1, gh6Var2.f));
                                c8Var.setOnClickListener(new n15(ubcVar, runnableArr, gh6Var2, (byte) 24));
                                tbcVar.addView(c8Var);
                                z = false;
                            }
                            i6++;
                        }
                        o8 o8Var = new o8(tbcVar, -2, -2);
                        runnableArr[0] = new up1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        sbcVar.getLocationInWindow(iArr);
                        Point point = am.q;
                        tbcVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = tbcVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        o8Var.showAtLocation(xbcVar2.b, 51, iArr[0] - am.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? am.M(8.0f) + (i7 - measuredHeight) : (sbcVar.getMeasuredHeight() + i7) - am.M(8.0f));
                        break;
                }
            }
        });
        addView(imageView, b1f.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        ny0 ny0Var = new ny0((byte) 8, context, this);
        this.b = ny0Var;
        hxb.X(ny0Var, i2, xbcVar.H0);
        ny0Var.setTextSize(1, 20.0f);
        ny0Var.setTypeface(am.o());
        ny0Var.setText(jh6.M0(2131753752, null));
        ny0Var.setPivotX(0.0f);
        ny0Var.setPivotY(0.0f);
        addView(ny0Var, b1f.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        xwb xwbVar = new xwb((byte) 20, context, this);
        this.c = xwbVar;
        if (jh6.a0) {
            xwbVar.setGravity(5);
        }
        xwbVar.setPivotX(0.0f);
        xwbVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            hxb.X(textView, jwb.Ej, xbcVar.H0);
            textView.setTextSize(1, 14.0f);
            textView.setText(xbc.A0(xbc.F0(str, null, null, false)));
            textView.setPadding(0, am.M(2.0f), 0, am.M(2.0f));
        }
        ImageView k = ah4.k(context, R.drawable.search_arrow);
        int i4 = jwb.Ej;
        hxb.s(k, i4, xbcVar.H0, mode);
        if (jh6.a0) {
            k.setScaleX(-1.0f);
        }
        sbc sbcVar = new sbc(this, context);
        this.e = sbcVar;
        if (jh6.a0) {
            sbcVar.setGravity(5);
        }
        sbcVar.b(0.25f, 350L, r63.h);
        hxb.U(sbcVar, i4, xbcVar.H0);
        sbcVar.setTextSize(am.M(14.0f));
        sbcVar.setText(xbc.A0(xbc.F0(xbcVar.q1, null, null, false)));
        sbcVar.setPadding(am.M(4.0f), am.M(2.0f), am.M(4.0f), am.M(2.0f));
        sbcVar.setOnClickListener(new View.OnClickListener(this) { // from class: rbc
            public final /* synthetic */ ubc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b;
                ubc ubcVar = this.b;
                switch (b3) {
                    case 0:
                        ubcVar.n.dismiss();
                        break;
                    default:
                        sbc sbcVar2 = ubcVar.e;
                        tbc tbcVar = new tbc(ubcVar.getContext(), null);
                        Drawable mutate = ubcVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i42 = jwb.G8;
                        xbc xbcVar2 = ubcVar.n;
                        hxb.x(ubcVar, mutate, i42, xbcVar2.H0, PorterDuff.Mode.MULTIPLY);
                        tbcVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = hdc.O;
                        ArrayList arrayList = new ArrayList(jh6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            gh6 gh6Var = (gh6) arrayList.get(i5);
                            if (gh6Var == null || (((str2 = gh6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(gh6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new z46(jh6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            gh6 gh6Var2 = (gh6) arrayList.get(i6);
                            if (!gh6Var2.f.equals(xbcVar2.p1) && "remote".equals(gh6Var2.d)) {
                                TextUtils.equals(xbcVar2.q1, gh6Var2.f);
                                c8 c8Var = new c8(2, xbcVar2.H0, ubcVar.getContext(), z, i6 == arrayList.size() - 1);
                                c8Var.setText(xbc.A0(xbc.F0(gh6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(xbcVar2.q1, gh6Var2.f));
                                c8Var.setOnClickListener(new n15(ubcVar, runnableArr, gh6Var2, (byte) 24));
                                tbcVar.addView(c8Var);
                                z = false;
                            }
                            i6++;
                        }
                        o8 o8Var = new o8(tbcVar, -2, -2);
                        runnableArr[0] = new up1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        sbcVar2.getLocationInWindow(iArr);
                        Point point = am.q;
                        tbcVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = tbcVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        o8Var.showAtLocation(xbcVar2.b, 51, iArr[0] - am.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? am.M(8.0f) + (i7 - measuredHeight) : (sbcVar2.getMeasuredHeight() + i7) - am.M(8.0f));
                        break;
                }
            }
        });
        boolean z = jh6.a0;
        TextView textView2 = this.d;
        if (z) {
            xwbVar.addView(sbcVar, b1f.t(-2, -2, 16, 0, 0, textView2 != null ? 3 : 0, 0));
            if (this.d != null) {
                xwbVar.addView(k, b1f.t(-2, -2, 16, 0, 1, 0, 0));
                xwbVar.addView(this.d, b1f.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                xwbVar.addView(textView2, b1f.t(-2, -2, 16, 0, 0, 4, 0));
                xwbVar.addView(k, b1f.t(-2, -2, 16, 0, 1, 0, 0));
            }
            xwbVar.addView(sbcVar, b1f.t(-2, -2, 16, this.d != null ? 3 : 0, 0, 0, 0));
        }
        addView(xwbVar, b1f.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        hxb.h(jwb.V5, xbcVar.H0, view2);
        view2.setAlpha(0.0f);
        addView(view2, b1f.d(-1, am.h1() / am.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(78.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = i2f.a((f - am.m) / am.M(64.0f), 0.0f, 1.0f);
        if (!this.n.E0()) {
            a = 1.0f;
        }
        float interpolation = r63.g.getInterpolation(a);
        float U1 = am.U1(0.85f, 1.0f, interpolation);
        ny0 ny0Var = this.b;
        ny0Var.setScaleX(U1);
        ny0Var.setScaleY(am.U1(0.85f, 1.0f, interpolation));
        ny0Var.setTranslationY(am.U1(am.O(-12.0f), 0.0f, interpolation));
        boolean z = jh6.a0;
        xwb xwbVar = this.c;
        if (!z) {
            ny0Var.setTranslationX(am.U1(am.O(50.0f), 0.0f, interpolation));
            xwbVar.setTranslationX(am.U1(am.O(50.0f), 0.0f, interpolation));
        }
        xwbVar.setTranslationY(am.U1(am.O(-22.0f), 0.0f, interpolation));
        float U12 = am.U1(0.0f, am.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(U12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float U13 = am.U1(0.0f, am.O(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(U13);
        view.setAlpha(f2);
    }
}
