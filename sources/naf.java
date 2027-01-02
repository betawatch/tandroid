// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class naf extends FrameLayout {
    public final ImageView a;
    public final ImageView b;
    public final fy0 c;
    public final rve d;
    public final TextView e;
    public final jaf f;
    public final View h;
    public final View n;
    public final /* synthetic */ qaf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public naf(qaf qafVar, Context context) {
        super(context);
        this.r = qafVar;
        View view = new View(context);
        this.h = view;
        int i = eve.b5;
        ave aveVar = qafVar.K0;
        String str = qafVar.s1;
        fwe.h(i, aveVar, view);
        addView(view, f2i.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_ab_back);
        int i2 = eve.d5;
        ave aveVar2 = qafVar.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        fwe.s(imageView, i2, aveVar2, mode);
        int i3 = eve.c6;
        final byte b = 1;
        km9 d0 = eve.d0(eve.u0(i3, qafVar.K0), 1, -1);
        bwe M = fwe.M(i3);
        ave aveVar3 = qafVar.K0;
        imageView.setBackground(d0);
        fwe.j(imageView, d0, null, M, aveVar3);
        imageView.setAlpha(0.0f);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: iaf
            public final /* synthetic */ naf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b2;
                naf nafVar = this.b;
                switch (b3) {
                    case 0:
                        nafVar.r.dismiss();
                        break;
                    case 1:
                        qaf qafVar2 = nafVar.r;
                        e eVar = qafVar2.L1;
                        if (eVar == null) {
                            eVar = LaunchActivity.T();
                        }
                        qafVar2.dismiss();
                        if (eVar != null) {
                            eVar.presentFragment(new yte());
                            break;
                        }
                        break;
                    default:
                        naf nafVar2 = this.b;
                        jaf jafVar = nafVar2.f;
                        qaf qafVar3 = nafVar2.r;
                        String str3 = qafVar3.s1;
                        kaf kafVar = new kaf(nafVar2.getContext(), null);
                        int M2 = pm.M(22.0f);
                        Paint paint = new Paint(1);
                        paint.setShadowLayer(pm.O(4.0f), 0.0f, 0.0f, 637534208);
                        kafVar.setBackground(new laf(nafVar2, paint, M2));
                        View childAt = kafVar.getChildAt(0);
                        childAt.setOutlineProvider(new maf(M2));
                        childAt.setClipToOutline(true);
                        Runnable[] runnableArr = new Runnable[1];
                        boolean z = LocalTranslate.g() && qafVar3.p1 == null && !qafVar3.o1;
                        ArrayList arrayList = new ArrayList();
                        if (z) {
                            String i4 = LocalTranslate.i(str3);
                            for (String str4 : yte.k0(nafVar2.getContext(), qafVar3.a)) {
                                if (!str4.equals(i4)) {
                                    arrayList.add(str4);
                                }
                            }
                        } else {
                            List list = fcf.W;
                            ArrayList arrayList2 = new ArrayList(md6.D0().N.values());
                            int i5 = 0;
                            while (i5 < arrayList2.size()) {
                                jd6 jd6Var = (jd6) arrayList2.get(i5);
                                if (jd6Var == null || (((str2 = jd6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(jd6Var.d))) {
                                    arrayList2.remove(i5);
                                    i5--;
                                }
                                i5++;
                            }
                            Collections.sort(arrayList2, new w06(md6.D0().B, (byte) 1));
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                jd6 jd6Var2 = (jd6) arrayList2.get(i6);
                                String str5 = jd6Var2.f;
                                if (str5 != null && !str5.equals(str3) && "remote".equals(jd6Var2.d) && !arrayList.contains(str5)) {
                                    TextUtils.equals(qafVar3.t1, str5);
                                    arrayList.add(str5);
                                }
                            }
                        }
                        String str6 = qafVar3.t1;
                        if (z) {
                            str6 = LocalTranslate.i(str6);
                        }
                        String str7 = str6;
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            String str8 = (String) arrayList.get(i7);
                            c8 c8Var = new c8(2, qafVar3.K0, nafVar2.getContext(), i7 == 0, i7 == arrayList.size() - 1);
                            if (z) {
                                qaf.O0(c8Var, str8, xc6.w(xc6.v(str8), str8));
                                long m = xc6.m(xc6.u(str8));
                                if (m > 0) {
                                    c8Var.setItemHeight(56);
                                    c8Var.setSubtext(rlf.b(m));
                                    c8Var.getSubtextView().setPadding(0, 0, 0, 0);
                                }
                            } else {
                                c8Var.setText(qaf.B0(qaf.H0(str8, null, null)));
                            }
                            c8Var.setChecked(TextUtils.equals(str7, str8));
                            c8Var.setOnClickListener(new xh((Object) nafVar2, (Object) runnableArr, (Object) str7, (Object) str8, (byte) 18));
                            kafVar.addView(c8Var);
                            i7++;
                        }
                        kafVar.setEdgeRowsInset(pm.M(5.0f));
                        o8 o8Var = new o8(kafVar, -2, -2);
                        runnableArr[0] = new bp1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        jafVar.getLocationInWindow(iArr);
                        Point point = pm.q;
                        kafVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = kafVar.getMeasuredHeight();
                        int i8 = iArr[1];
                        o8Var.showAtLocation(qafVar3.b, 51, iArr[0] - pm.M(8.0f), ((float) i8) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? pm.M(8.0f) + (i8 - measuredHeight) : (jafVar.getMeasuredHeight() + i8) - pm.M(8.0f));
                        break;
                }
            }
        });
        addView(imageView, f2i.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        fy0 fy0Var = new fy0((byte) 8, context, this);
        this.c = fy0Var;
        fwe.X(fy0Var, i2, qafVar.K0);
        fy0Var.setTextSize(1, 20.0f);
        fy0Var.setTypeface(pm.o());
        fy0Var.setText(md6.M0(2131753720, null));
        fy0Var.setPivotX(0.0f);
        fy0Var.setPivotY(0.0f);
        addView(fy0Var, f2i.d(-1, -2.0f, 55, 22.0f, 20.0f, 64.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_settings_old);
        fwe.s(imageView2, i2, qafVar.K0, mode);
        imageView2.setBackground(eve.d0(eve.u0(i3, qafVar.K0), 1, -1));
        imageView2.setContentDescription(md6.M0(2131745018, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: iaf
            public final /* synthetic */ naf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b;
                naf nafVar = this.b;
                switch (b3) {
                    case 0:
                        nafVar.r.dismiss();
                        break;
                    case 1:
                        qaf qafVar2 = nafVar.r;
                        e eVar = qafVar2.L1;
                        if (eVar == null) {
                            eVar = LaunchActivity.T();
                        }
                        qafVar2.dismiss();
                        if (eVar != null) {
                            eVar.presentFragment(new yte());
                            break;
                        }
                        break;
                    default:
                        naf nafVar2 = this.b;
                        jaf jafVar = nafVar2.f;
                        qaf qafVar3 = nafVar2.r;
                        String str3 = qafVar3.s1;
                        kaf kafVar = new kaf(nafVar2.getContext(), null);
                        int M2 = pm.M(22.0f);
                        Paint paint = new Paint(1);
                        paint.setShadowLayer(pm.O(4.0f), 0.0f, 0.0f, 637534208);
                        kafVar.setBackground(new laf(nafVar2, paint, M2));
                        View childAt = kafVar.getChildAt(0);
                        childAt.setOutlineProvider(new maf(M2));
                        childAt.setClipToOutline(true);
                        Runnable[] runnableArr = new Runnable[1];
                        boolean z = LocalTranslate.g() && qafVar3.p1 == null && !qafVar3.o1;
                        ArrayList arrayList = new ArrayList();
                        if (z) {
                            String i4 = LocalTranslate.i(str3);
                            for (String str4 : yte.k0(nafVar2.getContext(), qafVar3.a)) {
                                if (!str4.equals(i4)) {
                                    arrayList.add(str4);
                                }
                            }
                        } else {
                            List list = fcf.W;
                            ArrayList arrayList2 = new ArrayList(md6.D0().N.values());
                            int i5 = 0;
                            while (i5 < arrayList2.size()) {
                                jd6 jd6Var = (jd6) arrayList2.get(i5);
                                if (jd6Var == null || (((str2 = jd6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(jd6Var.d))) {
                                    arrayList2.remove(i5);
                                    i5--;
                                }
                                i5++;
                            }
                            Collections.sort(arrayList2, new w06(md6.D0().B, (byte) 1));
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                jd6 jd6Var2 = (jd6) arrayList2.get(i6);
                                String str5 = jd6Var2.f;
                                if (str5 != null && !str5.equals(str3) && "remote".equals(jd6Var2.d) && !arrayList.contains(str5)) {
                                    TextUtils.equals(qafVar3.t1, str5);
                                    arrayList.add(str5);
                                }
                            }
                        }
                        String str6 = qafVar3.t1;
                        if (z) {
                            str6 = LocalTranslate.i(str6);
                        }
                        String str7 = str6;
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            String str8 = (String) arrayList.get(i7);
                            c8 c8Var = new c8(2, qafVar3.K0, nafVar2.getContext(), i7 == 0, i7 == arrayList.size() - 1);
                            if (z) {
                                qaf.O0(c8Var, str8, xc6.w(xc6.v(str8), str8));
                                long m = xc6.m(xc6.u(str8));
                                if (m > 0) {
                                    c8Var.setItemHeight(56);
                                    c8Var.setSubtext(rlf.b(m));
                                    c8Var.getSubtextView().setPadding(0, 0, 0, 0);
                                }
                            } else {
                                c8Var.setText(qaf.B0(qaf.H0(str8, null, null)));
                            }
                            c8Var.setChecked(TextUtils.equals(str7, str8));
                            c8Var.setOnClickListener(new xh((Object) nafVar2, (Object) runnableArr, (Object) str7, (Object) str8, (byte) 18));
                            kafVar.addView(c8Var);
                            i7++;
                        }
                        kafVar.setEdgeRowsInset(pm.M(5.0f));
                        o8 o8Var = new o8(kafVar, -2, -2);
                        runnableArr[0] = new bp1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        jafVar.getLocationInWindow(iArr);
                        Point point = pm.q;
                        kafVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = kafVar.getMeasuredHeight();
                        int i8 = iArr[1];
                        o8Var.showAtLocation(qafVar3.b, 51, iArr[0] - pm.M(8.0f), ((float) i8) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? pm.M(8.0f) + (i8 - measuredHeight) : (jafVar.getMeasuredHeight() + i8) - pm.M(8.0f));
                        break;
                }
            }
        });
        addView(imageView2, f2i.d(48, 48.0f, (md6.a0 ? 3 : 5) | 48, 8.0f, 18.0f, 8.0f, 0.0f));
        rve rveVar = new rve((byte) 22, context, this);
        this.d = rveVar;
        if (md6.a0) {
            rveVar.setGravity(5);
        }
        rveVar.setPivotX(0.0f);
        rveVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setLines(1);
            fwe.X(textView, eve.yj, qafVar.K0);
            textView.setTextSize(1, 14.0f);
            textView.setText(qaf.B0(qaf.H0(str, null, null)));
            textView.setPadding(0, pm.M(2.0f), 0, pm.M(2.0f));
        }
        ImageView m = vd4.m(context, R.drawable.search_arrow);
        int i4 = eve.yj;
        fwe.s(m, i4, qafVar.K0, mode);
        if (md6.a0) {
            m.setScaleX(-1.0f);
        }
        jaf jafVar = new jaf(this, context);
        this.f = jafVar;
        if (md6.a0) {
            jafVar.setGravity(5);
        }
        jafVar.b(0.25f, 350L, q33.h);
        fwe.U(jafVar, i4, qafVar.K0);
        jafVar.setTextSize(pm.M(14.0f));
        jafVar.setText(qaf.B0(qaf.H0(qafVar.t1, null, null)));
        jafVar.setPadding(pm.M(4.0f), pm.M(2.0f), pm.M(4.0f), pm.M(2.0f));
        final byte b3 = 2;
        jafVar.setOnClickListener(new View.OnClickListener(this) { // from class: iaf
            public final /* synthetic */ naf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b32 = b3;
                naf nafVar = this.b;
                switch (b32) {
                    case 0:
                        nafVar.r.dismiss();
                        break;
                    case 1:
                        qaf qafVar2 = nafVar.r;
                        e eVar = qafVar2.L1;
                        if (eVar == null) {
                            eVar = LaunchActivity.T();
                        }
                        qafVar2.dismiss();
                        if (eVar != null) {
                            eVar.presentFragment(new yte());
                            break;
                        }
                        break;
                    default:
                        naf nafVar2 = this.b;
                        jaf jafVar2 = nafVar2.f;
                        qaf qafVar3 = nafVar2.r;
                        String str3 = qafVar3.s1;
                        kaf kafVar = new kaf(nafVar2.getContext(), null);
                        int M2 = pm.M(22.0f);
                        Paint paint = new Paint(1);
                        paint.setShadowLayer(pm.O(4.0f), 0.0f, 0.0f, 637534208);
                        kafVar.setBackground(new laf(nafVar2, paint, M2));
                        View childAt = kafVar.getChildAt(0);
                        childAt.setOutlineProvider(new maf(M2));
                        childAt.setClipToOutline(true);
                        Runnable[] runnableArr = new Runnable[1];
                        boolean z = LocalTranslate.g() && qafVar3.p1 == null && !qafVar3.o1;
                        ArrayList arrayList = new ArrayList();
                        if (z) {
                            String i42 = LocalTranslate.i(str3);
                            for (String str4 : yte.k0(nafVar2.getContext(), qafVar3.a)) {
                                if (!str4.equals(i42)) {
                                    arrayList.add(str4);
                                }
                            }
                        } else {
                            List list = fcf.W;
                            ArrayList arrayList2 = new ArrayList(md6.D0().N.values());
                            int i5 = 0;
                            while (i5 < arrayList2.size()) {
                                jd6 jd6Var = (jd6) arrayList2.get(i5);
                                if (jd6Var == null || (((str2 = jd6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(jd6Var.d))) {
                                    arrayList2.remove(i5);
                                    i5--;
                                }
                                i5++;
                            }
                            Collections.sort(arrayList2, new w06(md6.D0().B, (byte) 1));
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                jd6 jd6Var2 = (jd6) arrayList2.get(i6);
                                String str5 = jd6Var2.f;
                                if (str5 != null && !str5.equals(str3) && "remote".equals(jd6Var2.d) && !arrayList.contains(str5)) {
                                    TextUtils.equals(qafVar3.t1, str5);
                                    arrayList.add(str5);
                                }
                            }
                        }
                        String str6 = qafVar3.t1;
                        if (z) {
                            str6 = LocalTranslate.i(str6);
                        }
                        String str7 = str6;
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            String str8 = (String) arrayList.get(i7);
                            c8 c8Var = new c8(2, qafVar3.K0, nafVar2.getContext(), i7 == 0, i7 == arrayList.size() - 1);
                            if (z) {
                                qaf.O0(c8Var, str8, xc6.w(xc6.v(str8), str8));
                                long m2 = xc6.m(xc6.u(str8));
                                if (m2 > 0) {
                                    c8Var.setItemHeight(56);
                                    c8Var.setSubtext(rlf.b(m2));
                                    c8Var.getSubtextView().setPadding(0, 0, 0, 0);
                                }
                            } else {
                                c8Var.setText(qaf.B0(qaf.H0(str8, null, null)));
                            }
                            c8Var.setChecked(TextUtils.equals(str7, str8));
                            c8Var.setOnClickListener(new xh((Object) nafVar2, (Object) runnableArr, (Object) str7, (Object) str8, (byte) 18));
                            kafVar.addView(c8Var);
                            i7++;
                        }
                        kafVar.setEdgeRowsInset(pm.M(5.0f));
                        o8 o8Var = new o8(kafVar, -2, -2);
                        runnableArr[0] = new bp1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        jafVar2.getLocationInWindow(iArr);
                        Point point = pm.q;
                        kafVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = kafVar.getMeasuredHeight();
                        int i8 = iArr[1];
                        o8Var.showAtLocation(qafVar3.b, 51, iArr[0] - pm.M(8.0f), ((float) i8) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? pm.M(8.0f) + (i8 - measuredHeight) : (jafVar2.getMeasuredHeight() + i8) - pm.M(8.0f));
                        break;
                }
            }
        });
        boolean z = md6.a0;
        TextView textView2 = this.e;
        if (z) {
            rveVar.addView(jafVar, f2i.t(-2, -2, 16, 0, 0, textView2 != null ? 3 : 0, 0));
            if (this.e != null) {
                rveVar.addView(m, f2i.t(-2, -2, 16, 0, 1, 0, 0));
                rveVar.addView(this.e, f2i.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                rveVar.addView(textView2, f2i.t(-2, -2, 16, 0, 0, 4, 0));
                rveVar.addView(m, f2i.t(-2, -2, 16, 0, 1, 0, 0));
            }
            rveVar.addView(jafVar, f2i.t(-2, -2, 16, this.e != null ? 3 : 0, 0, 0, 0));
        }
        addView(rveVar, f2i.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.n = view2;
        fwe.h(eve.P5, qafVar.K0, view2);
        view2.setAlpha(0.0f);
        addView(view2, f2i.d(-1, pm.i1() / pm.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(78.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = s3i.a((f - pm.m) / pm.M(64.0f), 0.0f, 1.0f);
        if (!this.r.G0()) {
            a = 1.0f;
        }
        float interpolation = q33.g.getInterpolation(a);
        float V1 = pm.V1(0.85f, 1.0f, interpolation);
        fy0 fy0Var = this.c;
        fy0Var.setScaleX(V1);
        fy0Var.setScaleY(pm.V1(0.85f, 1.0f, interpolation));
        fy0Var.setTranslationY(pm.V1(pm.O(-12.0f), 0.0f, interpolation));
        boolean z = md6.a0;
        rve rveVar = this.d;
        if (!z) {
            fy0Var.setTranslationX(pm.V1(pm.O(50.0f), 0.0f, interpolation));
            rveVar.setTranslationX(pm.V1(pm.O(50.0f), 0.0f, interpolation));
        }
        rveVar.setTranslationY(pm.V1(pm.O(-22.0f), 0.0f, interpolation));
        float V12 = pm.V1(0.0f, pm.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(V12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        this.b.setTranslationY(pm.V1(pm.O(-14.0f), 0.0f, interpolation));
        float V13 = pm.V1(0.0f, pm.O(22.0f), interpolation);
        View view = this.n;
        view.setTranslationY(V13);
        view.setAlpha(f2);
    }
}
