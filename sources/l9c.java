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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class l9c extends FrameLayout {
    public final ImageView a;
    public final cy0 b;
    public final kub c;
    public final TextView d;
    public final j9c e;
    public final View f;
    public final View h;
    public final /* synthetic */ o9c n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9c(o9c o9cVar, Context context) {
        super(context);
        this.n = o9cVar;
        View view = new View(context);
        this.f = view;
        int i = wtb.h5;
        rtb rtbVar = o9cVar.H0;
        String str = o9cVar.p1;
        uub.h(i, rtbVar, view);
        addView(view, sye.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_back);
        int i2 = wtb.j5;
        rtb rtbVar2 = o9cVar.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.s(imageView, i2, rtbVar2, mode);
        int i3 = wtb.i6;
        final byte b = 1;
        eg0 f0 = wtb.f0(wtb.v0(i3, o9cVar.H0), 1, -1);
        qub M = uub.M(i3);
        rtb rtbVar3 = o9cVar.H0;
        imageView.setBackground(f0);
        uub.j(imageView, f0, null, M, rtbVar3);
        imageView.setAlpha(0.0f);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: i9c
            public final /* synthetic */ l9c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b2;
                l9c l9cVar = this.b;
                switch (b3) {
                    case 0:
                        l9cVar.n.dismiss();
                        break;
                    default:
                        j9c j9cVar = l9cVar.e;
                        k9c k9cVar = new k9c(l9cVar.getContext(), null);
                        Drawable mutate = l9cVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i4 = wtb.G8;
                        o9c o9cVar2 = l9cVar.n;
                        uub.x(l9cVar, mutate, i4, o9cVar2.H0, PorterDuff.Mode.MULTIPLY);
                        k9cVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = yac.N;
                        ArrayList arrayList = new ArrayList(of6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            lf6 lf6Var = (lf6) arrayList.get(i5);
                            if (lf6Var == null || (((str2 = lf6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(lf6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new g36(of6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            lf6 lf6Var2 = (lf6) arrayList.get(i6);
                            if (!lf6Var2.f.equals(o9cVar2.p1) && "remote".equals(lf6Var2.d)) {
                                TextUtils.equals(o9cVar2.q1, lf6Var2.f);
                                a8 a8Var = new a8(2, o9cVar2.H0, l9cVar.getContext(), z, i6 == arrayList.size() - 1);
                                a8Var.setText(o9c.z0(o9c.E0(lf6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(o9cVar2.q1, lf6Var2.f));
                                a8Var.setOnClickListener(new tz4(l9cVar, runnableArr, lf6Var2, (byte) 24));
                                k9cVar.addView(a8Var);
                                z = false;
                            }
                            i6++;
                        }
                        m8 m8Var = new m8(k9cVar, -2, -2);
                        runnableArr[0] = new kp1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        j9cVar.getLocationInWindow(iArr);
                        Point point = ol.q;
                        k9cVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = k9cVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        m8Var.showAtLocation(o9cVar2.b, 51, iArr[0] - ol.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? ol.M(8.0f) + (i7 - measuredHeight) : (j9cVar.getMeasuredHeight() + i7) - ol.M(8.0f));
                        break;
                }
            }
        });
        addView(imageView, sye.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        cy0 cy0Var = new cy0((byte) 8, context, this);
        this.b = cy0Var;
        uub.X(cy0Var, i2, o9cVar.H0);
        cy0Var.setTextSize(1, 20.0f);
        cy0Var.setTypeface(ol.o());
        cy0Var.setText(of6.M0(2131753751, null));
        cy0Var.setPivotX(0.0f);
        cy0Var.setPivotY(0.0f);
        addView(cy0Var, sye.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        kub kubVar = new kub((byte) 21, context, this);
        this.c = kubVar;
        if (of6.a0) {
            kubVar.setGravity(5);
        }
        kubVar.setPivotX(0.0f);
        kubVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            uub.X(textView, wtb.Gj, o9cVar.H0);
            textView.setTextSize(1, 14.0f);
            textView.setText(o9c.z0(o9c.E0(str, null, null)));
            textView.setPadding(0, ol.M(2.0f), 0, ol.M(2.0f));
        }
        ImageView k = ig4.k(context, R.drawable.search_arrow);
        int i4 = wtb.Gj;
        uub.s(k, i4, o9cVar.H0, mode);
        if (of6.a0) {
            k.setScaleX(-1.0f);
        }
        j9c j9cVar = new j9c(this, context);
        this.e = j9cVar;
        if (of6.a0) {
            j9cVar.setGravity(5);
        }
        j9cVar.b(0.25f, 350L, j63.h);
        uub.U(j9cVar, i4, o9cVar.H0);
        j9cVar.setTextSize(ol.M(14.0f));
        j9cVar.setText(o9c.z0(o9c.E0(o9cVar.q1, null, null)));
        j9cVar.setPadding(ol.M(4.0f), ol.M(2.0f), ol.M(4.0f), ol.M(2.0f));
        j9cVar.setOnClickListener(new View.OnClickListener(this) { // from class: i9c
            public final /* synthetic */ l9c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b;
                l9c l9cVar = this.b;
                switch (b3) {
                    case 0:
                        l9cVar.n.dismiss();
                        break;
                    default:
                        j9c j9cVar2 = l9cVar.e;
                        k9c k9cVar = new k9c(l9cVar.getContext(), null);
                        Drawable mutate = l9cVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i42 = wtb.G8;
                        o9c o9cVar2 = l9cVar.n;
                        uub.x(l9cVar, mutate, i42, o9cVar2.H0, PorterDuff.Mode.MULTIPLY);
                        k9cVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = yac.N;
                        ArrayList arrayList = new ArrayList(of6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            lf6 lf6Var = (lf6) arrayList.get(i5);
                            if (lf6Var == null || (((str2 = lf6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(lf6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new g36(of6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            lf6 lf6Var2 = (lf6) arrayList.get(i6);
                            if (!lf6Var2.f.equals(o9cVar2.p1) && "remote".equals(lf6Var2.d)) {
                                TextUtils.equals(o9cVar2.q1, lf6Var2.f);
                                a8 a8Var = new a8(2, o9cVar2.H0, l9cVar.getContext(), z, i6 == arrayList.size() - 1);
                                a8Var.setText(o9c.z0(o9c.E0(lf6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(o9cVar2.q1, lf6Var2.f));
                                a8Var.setOnClickListener(new tz4(l9cVar, runnableArr, lf6Var2, (byte) 24));
                                k9cVar.addView(a8Var);
                                z = false;
                            }
                            i6++;
                        }
                        m8 m8Var = new m8(k9cVar, -2, -2);
                        runnableArr[0] = new kp1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        j9cVar2.getLocationInWindow(iArr);
                        Point point = ol.q;
                        k9cVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = k9cVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        m8Var.showAtLocation(o9cVar2.b, 51, iArr[0] - ol.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? ol.M(8.0f) + (i7 - measuredHeight) : (j9cVar2.getMeasuredHeight() + i7) - ol.M(8.0f));
                        break;
                }
            }
        });
        boolean z = of6.a0;
        TextView textView2 = this.d;
        if (z) {
            kubVar.addView(j9cVar, sye.t(-2, -2, 16, 0, 0, textView2 != null ? 3 : 0, 0));
            if (this.d != null) {
                kubVar.addView(k, sye.t(-2, -2, 16, 0, 1, 0, 0));
                kubVar.addView(this.d, sye.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                kubVar.addView(textView2, sye.t(-2, -2, 16, 0, 0, 4, 0));
                kubVar.addView(k, sye.t(-2, -2, 16, 0, 1, 0, 0));
            }
            kubVar.addView(j9cVar, sye.t(-2, -2, 16, this.d != null ? 3 : 0, 0, 0, 0));
        }
        addView(kubVar, sye.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        uub.h(wtb.V5, o9cVar.H0, view2);
        view2.setAlpha(0.0f);
        addView(view2, sye.d(-1, ol.f1() / ol.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(78.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = yze.a((f - ol.m) / ol.M(64.0f), 0.0f, 1.0f);
        if (!this.n.D0()) {
            a = 1.0f;
        }
        float interpolation = j63.g.getInterpolation(a);
        float S1 = ol.S1(0.85f, 1.0f, interpolation);
        cy0 cy0Var = this.b;
        cy0Var.setScaleX(S1);
        cy0Var.setScaleY(ol.S1(0.85f, 1.0f, interpolation));
        cy0Var.setTranslationY(ol.S1(ol.O(-12.0f), 0.0f, interpolation));
        boolean z = of6.a0;
        kub kubVar = this.c;
        if (!z) {
            cy0Var.setTranslationX(ol.S1(ol.O(50.0f), 0.0f, interpolation));
            kubVar.setTranslationX(ol.S1(ol.O(50.0f), 0.0f, interpolation));
        }
        kubVar.setTranslationY(ol.S1(ol.O(-22.0f), 0.0f, interpolation));
        float S12 = ol.S1(0.0f, ol.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(S12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float S13 = ol.S1(0.0f, ol.O(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(S13);
        view.setAlpha(f2);
    }
}
