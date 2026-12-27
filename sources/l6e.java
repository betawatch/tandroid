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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l6e extends FrameLayout {
    public final ImageView a;
    public final vz0 b;
    public final tqd c;
    public final TextView d;
    public final j6e e;
    public final View f;
    public final View h;
    public final /* synthetic */ o6e n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6e(o6e o6eVar, Context context) {
        super(context);
        this.n = o6eVar;
        View view = new View(context);
        this.f = view;
        int i = fqd.b5;
        bqd bqdVar = o6eVar.K0;
        String str = o6eVar.s1;
        hrd.h(i, bqdVar, view);
        addView(view, hyg.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_back);
        int i2 = fqd.d5;
        bqd bqdVar2 = o6eVar.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hrd.s(imageView, i2, bqdVar2, mode);
        int i3 = fqd.c6;
        final byte b = 1;
        f3a d0 = fqd.d0(fqd.u0(i3, o6eVar.K0), 1, -1);
        drd M = hrd.M(i3);
        bqd bqdVar3 = o6eVar.K0;
        imageView.setBackground(d0);
        hrd.j(imageView, d0, null, M, bqdVar3);
        imageView.setAlpha(0.0f);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: i6e
            public final /* synthetic */ l6e b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b2;
                l6e l6eVar = this.b;
                switch (b3) {
                    case 0:
                        l6eVar.n.dismiss();
                        break;
                    default:
                        j6e j6eVar = l6eVar.e;
                        k6e k6eVar = new k6e(l6eVar.getContext(), null);
                        Drawable mutate = l6eVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i4 = fqd.A8;
                        o6e o6eVar2 = l6eVar.n;
                        hrd.x(l6eVar, mutate, i4, o6eVar2.K0, PorterDuff.Mode.MULTIPLY);
                        k6eVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = z7e.S;
                        ArrayList arrayList = new ArrayList(oo6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            lo6 lo6Var = (lo6) arrayList.get(i5);
                            if (lo6Var == null || (((str2 = lo6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(lo6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new dc6(oo6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            lo6 lo6Var2 = (lo6) arrayList.get(i6);
                            if (!lo6Var2.f.equals(o6eVar2.s1) && "remote".equals(lo6Var2.d)) {
                                TextUtils.equals(o6eVar2.t1, lo6Var2.f);
                                c8 c8Var = new c8(2, o6eVar2.K0, l6eVar.getContext(), z, i6 == arrayList.size() - 1);
                                c8Var.setText(o6e.B0(o6e.G0(lo6Var2.f, null, null)));
                                c8Var.setChecked(TextUtils.equals(o6eVar2.t1, lo6Var2.f));
                                c8Var.setOnClickListener(new k75(l6eVar, runnableArr, lo6Var2, (byte) 24));
                                k6eVar.addView(c8Var);
                                z = false;
                            }
                            i6++;
                        }
                        o8 o8Var = new o8(k6eVar, -2, -2);
                        runnableArr[0] = new fr1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        j6eVar.getLocationInWindow(iArr);
                        Point point = an.q;
                        k6eVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = k6eVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        o8Var.showAtLocation(o6eVar2.b, 51, iArr[0] - an.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? an.M(8.0f) + (i7 - measuredHeight) : (j6eVar.getMeasuredHeight() + i7) - an.M(8.0f));
                        break;
                }
            }
        });
        addView(imageView, hyg.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        vz0 vz0Var = new vz0((byte) 8, context, this);
        this.b = vz0Var;
        hrd.X(vz0Var, i2, o6eVar.K0);
        vz0Var.setTextSize(1, 20.0f);
        vz0Var.setTypeface(an.o());
        vz0Var.setText(oo6.M0(2131753720, null));
        vz0Var.setPivotX(0.0f);
        vz0Var.setPivotY(0.0f);
        addView(vz0Var, hyg.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        tqd tqdVar = new tqd((byte) 21, context, this);
        this.c = tqdVar;
        if (oo6.a0) {
            tqdVar.setGravity(5);
        }
        tqdVar.setPivotX(0.0f);
        tqdVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            hrd.X(textView, fqd.yj, o6eVar.K0);
            textView.setTextSize(1, 14.0f);
            textView.setText(o6e.B0(o6e.G0(str, null, null)));
            textView.setPadding(0, an.M(2.0f), 0, an.M(2.0f));
        }
        ImageView l = jl4.l(context, R.drawable.search_arrow);
        int i4 = fqd.yj;
        hrd.s(l, i4, o6eVar.K0, mode);
        if (oo6.a0) {
            l.setScaleX(-1.0f);
        }
        j6e j6eVar = new j6e(this, context);
        this.e = j6eVar;
        if (oo6.a0) {
            j6eVar.setGravity(5);
        }
        j6eVar.b(0.25f, 350L, c93.h);
        hrd.U(j6eVar, i4, o6eVar.K0);
        j6eVar.setTextSize(an.M(14.0f));
        j6eVar.setText(o6e.B0(o6e.G0(o6eVar.t1, null, null)));
        j6eVar.setPadding(an.M(4.0f), an.M(2.0f), an.M(4.0f), an.M(2.0f));
        j6eVar.setOnClickListener(new View.OnClickListener(this) { // from class: i6e
            public final /* synthetic */ l6e b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b;
                l6e l6eVar = this.b;
                switch (b3) {
                    case 0:
                        l6eVar.n.dismiss();
                        break;
                    default:
                        j6e j6eVar2 = l6eVar.e;
                        k6e k6eVar = new k6e(l6eVar.getContext(), null);
                        Drawable mutate = l6eVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i42 = fqd.A8;
                        o6e o6eVar2 = l6eVar.n;
                        hrd.x(l6eVar, mutate, i42, o6eVar2.K0, PorterDuff.Mode.MULTIPLY);
                        k6eVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = z7e.S;
                        ArrayList arrayList = new ArrayList(oo6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            lo6 lo6Var = (lo6) arrayList.get(i5);
                            if (lo6Var == null || (((str2 = lo6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(lo6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new dc6(oo6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            lo6 lo6Var2 = (lo6) arrayList.get(i6);
                            if (!lo6Var2.f.equals(o6eVar2.s1) && "remote".equals(lo6Var2.d)) {
                                TextUtils.equals(o6eVar2.t1, lo6Var2.f);
                                c8 c8Var = new c8(2, o6eVar2.K0, l6eVar.getContext(), z, i6 == arrayList.size() - 1);
                                c8Var.setText(o6e.B0(o6e.G0(lo6Var2.f, null, null)));
                                c8Var.setChecked(TextUtils.equals(o6eVar2.t1, lo6Var2.f));
                                c8Var.setOnClickListener(new k75(l6eVar, runnableArr, lo6Var2, (byte) 24));
                                k6eVar.addView(c8Var);
                                z = false;
                            }
                            i6++;
                        }
                        o8 o8Var = new o8(k6eVar, -2, -2);
                        runnableArr[0] = new fr1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        j6eVar2.getLocationInWindow(iArr);
                        Point point = an.q;
                        k6eVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = k6eVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        o8Var.showAtLocation(o6eVar2.b, 51, iArr[0] - an.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? an.M(8.0f) + (i7 - measuredHeight) : (j6eVar2.getMeasuredHeight() + i7) - an.M(8.0f));
                        break;
                }
            }
        });
        boolean z = oo6.a0;
        TextView textView2 = this.d;
        if (z) {
            tqdVar.addView(j6eVar, hyg.t(-2, -2, 16, 0, 0, textView2 != null ? 3 : 0, 0));
            if (this.d != null) {
                tqdVar.addView(l, hyg.t(-2, -2, 16, 0, 1, 0, 0));
                tqdVar.addView(this.d, hyg.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                tqdVar.addView(textView2, hyg.t(-2, -2, 16, 0, 0, 4, 0));
                tqdVar.addView(l, hyg.t(-2, -2, 16, 0, 1, 0, 0));
            }
            tqdVar.addView(j6eVar, hyg.t(-2, -2, 16, this.d != null ? 3 : 0, 0, 0, 0));
        }
        addView(tqdVar, hyg.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        hrd.h(fqd.P5, o6eVar.K0, view2);
        view2.setAlpha(0.0f);
        addView(view2, hyg.d(-1, an.i1() / an.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(78.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = lzg.a((f - an.m) / an.M(64.0f), 0.0f, 1.0f);
        if (!this.n.F0()) {
            a = 1.0f;
        }
        float interpolation = c93.g.getInterpolation(a);
        float V1 = an.V1(0.85f, 1.0f, interpolation);
        vz0 vz0Var = this.b;
        vz0Var.setScaleX(V1);
        vz0Var.setScaleY(an.V1(0.85f, 1.0f, interpolation));
        vz0Var.setTranslationY(an.V1(an.O(-12.0f), 0.0f, interpolation));
        boolean z = oo6.a0;
        tqd tqdVar = this.c;
        if (!z) {
            vz0Var.setTranslationX(an.V1(an.O(50.0f), 0.0f, interpolation));
            tqdVar.setTranslationX(an.V1(an.O(50.0f), 0.0f, interpolation));
        }
        tqdVar.setTranslationY(an.V1(an.O(-22.0f), 0.0f, interpolation));
        float V12 = an.V1(0.0f, an.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(V12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float V13 = an.V1(0.0f, an.O(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(V13);
        view.setAlpha(f2);
    }
}
