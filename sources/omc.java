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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class omc extends FrameLayout {
    public final ImageView a;
    public final bz0 b;
    public final y6c c;
    public final TextView d;
    public final mmc e;
    public final View f;
    public final View h;
    public final /* synthetic */ rmc n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public omc(rmc rmcVar, Context context) {
        super(context);
        this.n = rmcVar;
        View view = new View(context);
        this.f = view;
        int i = j6c.b5;
        f6c f6cVar = rmcVar.K0;
        String str = rmcVar.s1;
        m7c.h(i, f6cVar, view);
        addView(view, zdf.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_back);
        int i2 = j6c.d5;
        f6c f6cVar2 = rmcVar.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.s(imageView, i2, f6cVar2, mode);
        int i3 = j6c.c6;
        final byte b = 1;
        w2a c0 = j6c.c0(j6c.u0(i3, rmcVar.K0), 1, -1);
        i7c M = m7c.M(i3);
        f6c f6cVar3 = rmcVar.K0;
        imageView.setBackground(c0);
        m7c.j(imageView, c0, null, M, f6cVar3);
        imageView.setAlpha(0.0f);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: lmc
            public final /* synthetic */ omc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b2;
                omc omcVar = this.b;
                switch (b3) {
                    case 0:
                        omcVar.n.dismiss();
                        break;
                    default:
                        mmc mmcVar = omcVar.e;
                        nmc nmcVar = new nmc(omcVar.getContext(), null);
                        Drawable mutate = omcVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i4 = j6c.A8;
                        rmc rmcVar2 = omcVar.n;
                        m7c.x(omcVar, mutate, i4, rmcVar2.K0, PorterDuff.Mode.MULTIPLY);
                        nmcVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = boc.R;
                        ArrayList arrayList = new ArrayList(on6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            ln6 ln6Var = (ln6) arrayList.get(i5);
                            if (ln6Var == null || (((str2 = ln6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(ln6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new fb6(on6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            ln6 ln6Var2 = (ln6) arrayList.get(i6);
                            if (!ln6Var2.f.equals(rmcVar2.s1) && "remote".equals(ln6Var2.d)) {
                                TextUtils.equals(rmcVar2.t1, ln6Var2.f);
                                c8 c8Var = new c8(2, rmcVar2.K0, omcVar.getContext(), z, i6 == arrayList.size() - 1);
                                c8Var.setText(rmc.A0(rmc.F0(ln6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(rmcVar2.t1, ln6Var2.f));
                                c8Var.setOnClickListener(new i65(omcVar, runnableArr, ln6Var2, (byte) 24));
                                nmcVar.addView(c8Var);
                                z = false;
                            }
                            i6++;
                        }
                        o8 o8Var = new o8(nmcVar, -2, -2);
                        runnableArr[0] = new oq1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        mmcVar.getLocationInWindow(iArr);
                        Point point = cm.q;
                        nmcVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = nmcVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        o8Var.showAtLocation(rmcVar2.b, 51, iArr[0] - cm.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? cm.M(8.0f) + (i7 - measuredHeight) : (mmcVar.getMeasuredHeight() + i7) - cm.M(8.0f));
                        break;
                }
            }
        });
        addView(imageView, zdf.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        bz0 bz0Var = new bz0((byte) 8, context, this);
        this.b = bz0Var;
        m7c.X(bz0Var, i2, rmcVar.K0);
        bz0Var.setTextSize(1, 20.0f);
        bz0Var.setTypeface(cm.o());
        bz0Var.setText(on6.M0(2131753752, null));
        bz0Var.setPivotX(0.0f);
        bz0Var.setPivotY(0.0f);
        addView(bz0Var, zdf.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        y6c y6cVar = new y6c((byte) 21, context, this);
        this.c = y6cVar;
        if (on6.a0) {
            y6cVar.setGravity(5);
        }
        y6cVar.setPivotX(0.0f);
        y6cVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            m7c.X(textView, j6c.yj, rmcVar.K0);
            textView.setTextSize(1, 14.0f);
            textView.setText(rmc.A0(rmc.F0(str, null, null, false)));
            textView.setPadding(0, cm.M(2.0f), 0, cm.M(2.0f));
        }
        ImageView l = nk4.l(context, R.drawable.search_arrow);
        int i4 = j6c.yj;
        m7c.s(l, i4, rmcVar.K0, mode);
        if (on6.a0) {
            l.setScaleX(-1.0f);
        }
        mmc mmcVar = new mmc(this, context);
        this.e = mmcVar;
        if (on6.a0) {
            mmcVar.setGravity(5);
        }
        mmcVar.b(0.25f, 350L, i83.h);
        m7c.U(mmcVar, i4, rmcVar.K0);
        mmcVar.setTextSize(cm.M(14.0f));
        mmcVar.setText(rmc.A0(rmc.F0(rmcVar.t1, null, null, false)));
        mmcVar.setPadding(cm.M(4.0f), cm.M(2.0f), cm.M(4.0f), cm.M(2.0f));
        mmcVar.setOnClickListener(new View.OnClickListener(this) { // from class: lmc
            public final /* synthetic */ omc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b;
                omc omcVar = this.b;
                switch (b3) {
                    case 0:
                        omcVar.n.dismiss();
                        break;
                    default:
                        mmc mmcVar2 = omcVar.e;
                        nmc nmcVar = new nmc(omcVar.getContext(), null);
                        Drawable mutate = omcVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i42 = j6c.A8;
                        rmc rmcVar2 = omcVar.n;
                        m7c.x(omcVar, mutate, i42, rmcVar2.K0, PorterDuff.Mode.MULTIPLY);
                        nmcVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = boc.R;
                        ArrayList arrayList = new ArrayList(on6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            ln6 ln6Var = (ln6) arrayList.get(i5);
                            if (ln6Var == null || (((str2 = ln6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(ln6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new fb6(on6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            ln6 ln6Var2 = (ln6) arrayList.get(i6);
                            if (!ln6Var2.f.equals(rmcVar2.s1) && "remote".equals(ln6Var2.d)) {
                                TextUtils.equals(rmcVar2.t1, ln6Var2.f);
                                c8 c8Var = new c8(2, rmcVar2.K0, omcVar.getContext(), z, i6 == arrayList.size() - 1);
                                c8Var.setText(rmc.A0(rmc.F0(ln6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(rmcVar2.t1, ln6Var2.f));
                                c8Var.setOnClickListener(new i65(omcVar, runnableArr, ln6Var2, (byte) 24));
                                nmcVar.addView(c8Var);
                                z = false;
                            }
                            i6++;
                        }
                        o8 o8Var = new o8(nmcVar, -2, -2);
                        runnableArr[0] = new oq1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        mmcVar2.getLocationInWindow(iArr);
                        Point point = cm.q;
                        nmcVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = nmcVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        o8Var.showAtLocation(rmcVar2.b, 51, iArr[0] - cm.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? cm.M(8.0f) + (i7 - measuredHeight) : (mmcVar2.getMeasuredHeight() + i7) - cm.M(8.0f));
                        break;
                }
            }
        });
        boolean z = on6.a0;
        TextView textView2 = this.d;
        if (z) {
            y6cVar.addView(mmcVar, zdf.t(-2, -2, 16, 0, 0, textView2 != null ? 3 : 0, 0));
            if (this.d != null) {
                y6cVar.addView(l, zdf.t(-2, -2, 16, 0, 1, 0, 0));
                y6cVar.addView(this.d, zdf.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                y6cVar.addView(textView2, zdf.t(-2, -2, 16, 0, 0, 4, 0));
                y6cVar.addView(l, zdf.t(-2, -2, 16, 0, 1, 0, 0));
            }
            y6cVar.addView(mmcVar, zdf.t(-2, -2, 16, this.d != null ? 3 : 0, 0, 0, 0));
        }
        addView(y6cVar, zdf.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        m7c.h(j6c.P5, rmcVar.K0, view2);
        view2.setAlpha(0.0f);
        addView(view2, zdf.d(-1, cm.h1() / cm.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(78.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = dff.a((f - cm.m) / cm.M(64.0f), 0.0f, 1.0f);
        if (!this.n.E0()) {
            a = 1.0f;
        }
        float interpolation = i83.g.getInterpolation(a);
        float U1 = cm.U1(0.85f, 1.0f, interpolation);
        bz0 bz0Var = this.b;
        bz0Var.setScaleX(U1);
        bz0Var.setScaleY(cm.U1(0.85f, 1.0f, interpolation));
        bz0Var.setTranslationY(cm.U1(cm.O(-12.0f), 0.0f, interpolation));
        boolean z = on6.a0;
        y6c y6cVar = this.c;
        if (!z) {
            bz0Var.setTranslationX(cm.U1(cm.O(50.0f), 0.0f, interpolation));
            y6cVar.setTranslationX(cm.U1(cm.O(50.0f), 0.0f, interpolation));
        }
        y6cVar.setTranslationY(cm.U1(cm.O(-22.0f), 0.0f, interpolation));
        float U12 = cm.U1(0.0f, cm.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(U12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float U13 = cm.U1(0.0f, cm.O(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(U13);
        view.setAlpha(f2);
    }
}
