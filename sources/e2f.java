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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class e2f extends FrameLayout {
    public final ImageView a;
    public final ImageView b;
    public final vy0 c;
    public final mme d;
    public final TextView e;
    public final a2f f;
    public final View h;
    public final View n;
    public final /* synthetic */ h2f r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2f(h2f h2fVar, Context context) {
        super(context);
        this.r = h2fVar;
        View view = new View(context);
        this.h = view;
        int i = yle.b5;
        ule uleVar = h2fVar.K0;
        String str = h2fVar.s1;
        ane.h(i, uleVar, view);
        addView(view, euh.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_ab_back);
        int i2 = yle.d5;
        ule uleVar2 = h2fVar.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ane.s(imageView, i2, uleVar2, mode);
        int i3 = yle.c6;
        final byte b = 1;
        qw9 d0 = yle.d0(yle.u0(i3, h2fVar.K0), 1, -1);
        wme M = ane.M(i3);
        ule uleVar3 = h2fVar.K0;
        imageView.setBackground(d0);
        ane.j(imageView, d0, null, M, uleVar3);
        imageView.setAlpha(0.0f);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: z1f
            public final /* synthetic */ e2f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b2;
                e2f e2fVar = this.b;
                switch (b3) {
                    case 0:
                        e2fVar.r.dismiss();
                        break;
                    case 1:
                        h2f h2fVar2 = e2fVar.r;
                        e eVar = h2fVar2.L1;
                        if (eVar == null) {
                            eVar = LaunchActivity.T();
                        }
                        h2fVar2.dismiss();
                        if (eVar != null) {
                            eVar.presentFragment(new ske());
                            break;
                        }
                        break;
                    default:
                        e2f e2fVar2 = this.b;
                        a2f a2fVar = e2fVar2.f;
                        h2f h2fVar3 = e2fVar2.r;
                        String str3 = h2fVar3.s1;
                        b2f b2fVar = new b2f(e2fVar2.getContext(), null);
                        int M2 = nm.M(22.0f);
                        Paint paint = new Paint(1);
                        paint.setShadowLayer(nm.O(4.0f), 0.0f, 0.0f, 637534208);
                        b2fVar.setBackground(new c2f(e2fVar2, paint, M2));
                        View childAt = b2fVar.getChildAt(0);
                        childAt.setOutlineProvider(new d2f(M2));
                        childAt.setClipToOutline(true);
                        Runnable[] runnableArr = new Runnable[1];
                        boolean z = LocalTranslate.g() && h2fVar3.p1 == null && !h2fVar3.o1;
                        ArrayList arrayList = new ArrayList();
                        if (z) {
                            String i4 = LocalTranslate.i(str3);
                            for (String str4 : ske.m0(e2fVar2.getContext(), h2fVar3.a)) {
                                if (!str4.equals(i4)) {
                                    arrayList.add(str4);
                                }
                            }
                        } else {
                            List list = x3f.W;
                            ArrayList arrayList2 = new ArrayList(fj6.D0().N.values());
                            int i5 = 0;
                            while (i5 < arrayList2.size()) {
                                cj6 cj6Var = (cj6) arrayList2.get(i5);
                                if (cj6Var == null || (((str2 = cj6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(cj6Var.d))) {
                                    arrayList2.remove(i5);
                                    i5--;
                                }
                                i5++;
                            }
                            Collections.sort(arrayList2, new k66(fj6.D0().B, (byte) 1));
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                cj6 cj6Var2 = (cj6) arrayList2.get(i6);
                                String str5 = cj6Var2.f;
                                if (str5 != null && !str5.equals(str3) && "remote".equals(cj6Var2.d) && !arrayList.contains(str5)) {
                                    TextUtils.equals(h2fVar3.t1, str5);
                                    arrayList.add(str5);
                                }
                            }
                        }
                        String str6 = h2fVar3.t1;
                        if (z) {
                            str6 = LocalTranslate.i(str6);
                        }
                        String str7 = str6;
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            String str8 = (String) arrayList.get(i7);
                            a8 a8Var = new a8(2, h2fVar3.K0, e2fVar2.getContext(), i7 == 0, i7 == arrayList.size() - 1);
                            if (z) {
                                h2f.O0(a8Var, str8, qi6.w(qi6.v(str8), str8));
                                long m = qi6.m(qi6.u(str8));
                                if (m > 0) {
                                    a8Var.setItemHeight(56);
                                    a8Var.setSubtext(odf.b(m));
                                    a8Var.getSubtextView().setPadding(0, 0, 0, 0);
                                }
                            } else {
                                a8Var.setText(h2f.B0(h2f.H0(str8, null, null)));
                            }
                            a8Var.setChecked(TextUtils.equals(str7, str8));
                            a8Var.setOnClickListener(new th((Object) e2fVar2, (Object) runnableArr, (Object) str7, (Object) str8, (byte) 18));
                            b2fVar.addView(a8Var);
                            i7++;
                        }
                        b2fVar.setEdgeRowsInset(nm.M(5.0f));
                        m8 m8Var = new m8(b2fVar, -2, -2);
                        runnableArr[0] = new bq1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        a2fVar.getLocationInWindow(iArr);
                        Point point = nm.q;
                        b2fVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = b2fVar.getMeasuredHeight();
                        int i8 = iArr[1];
                        m8Var.showAtLocation(h2fVar3.b, 51, iArr[0] - nm.M(8.0f), ((float) i8) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? nm.M(8.0f) + (i8 - measuredHeight) : (a2fVar.getMeasuredHeight() + i8) - nm.M(8.0f));
                        break;
                }
            }
        });
        addView(imageView, euh.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        vy0 vy0Var = new vy0((byte) 8, context, this);
        this.c = vy0Var;
        ane.X(vy0Var, i2, h2fVar.K0);
        vy0Var.setTextSize(1, 20.0f);
        vy0Var.setTypeface(nm.o());
        vy0Var.setText(fj6.M0(2131753720, null));
        vy0Var.setPivotX(0.0f);
        vy0Var.setPivotY(0.0f);
        addView(vy0Var, euh.d(-1, -2.0f, 55, 22.0f, 20.0f, 64.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_settings_old);
        ane.s(imageView2, i2, h2fVar.K0, mode);
        imageView2.setBackground(yle.d0(yle.u0(i3, h2fVar.K0), 1, -1));
        imageView2.setContentDescription(fj6.M0(2131745018, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: z1f
            public final /* synthetic */ e2f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b;
                e2f e2fVar = this.b;
                switch (b3) {
                    case 0:
                        e2fVar.r.dismiss();
                        break;
                    case 1:
                        h2f h2fVar2 = e2fVar.r;
                        e eVar = h2fVar2.L1;
                        if (eVar == null) {
                            eVar = LaunchActivity.T();
                        }
                        h2fVar2.dismiss();
                        if (eVar != null) {
                            eVar.presentFragment(new ske());
                            break;
                        }
                        break;
                    default:
                        e2f e2fVar2 = this.b;
                        a2f a2fVar = e2fVar2.f;
                        h2f h2fVar3 = e2fVar2.r;
                        String str3 = h2fVar3.s1;
                        b2f b2fVar = new b2f(e2fVar2.getContext(), null);
                        int M2 = nm.M(22.0f);
                        Paint paint = new Paint(1);
                        paint.setShadowLayer(nm.O(4.0f), 0.0f, 0.0f, 637534208);
                        b2fVar.setBackground(new c2f(e2fVar2, paint, M2));
                        View childAt = b2fVar.getChildAt(0);
                        childAt.setOutlineProvider(new d2f(M2));
                        childAt.setClipToOutline(true);
                        Runnable[] runnableArr = new Runnable[1];
                        boolean z = LocalTranslate.g() && h2fVar3.p1 == null && !h2fVar3.o1;
                        ArrayList arrayList = new ArrayList();
                        if (z) {
                            String i4 = LocalTranslate.i(str3);
                            for (String str4 : ske.m0(e2fVar2.getContext(), h2fVar3.a)) {
                                if (!str4.equals(i4)) {
                                    arrayList.add(str4);
                                }
                            }
                        } else {
                            List list = x3f.W;
                            ArrayList arrayList2 = new ArrayList(fj6.D0().N.values());
                            int i5 = 0;
                            while (i5 < arrayList2.size()) {
                                cj6 cj6Var = (cj6) arrayList2.get(i5);
                                if (cj6Var == null || (((str2 = cj6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(cj6Var.d))) {
                                    arrayList2.remove(i5);
                                    i5--;
                                }
                                i5++;
                            }
                            Collections.sort(arrayList2, new k66(fj6.D0().B, (byte) 1));
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                cj6 cj6Var2 = (cj6) arrayList2.get(i6);
                                String str5 = cj6Var2.f;
                                if (str5 != null && !str5.equals(str3) && "remote".equals(cj6Var2.d) && !arrayList.contains(str5)) {
                                    TextUtils.equals(h2fVar3.t1, str5);
                                    arrayList.add(str5);
                                }
                            }
                        }
                        String str6 = h2fVar3.t1;
                        if (z) {
                            str6 = LocalTranslate.i(str6);
                        }
                        String str7 = str6;
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            String str8 = (String) arrayList.get(i7);
                            a8 a8Var = new a8(2, h2fVar3.K0, e2fVar2.getContext(), i7 == 0, i7 == arrayList.size() - 1);
                            if (z) {
                                h2f.O0(a8Var, str8, qi6.w(qi6.v(str8), str8));
                                long m = qi6.m(qi6.u(str8));
                                if (m > 0) {
                                    a8Var.setItemHeight(56);
                                    a8Var.setSubtext(odf.b(m));
                                    a8Var.getSubtextView().setPadding(0, 0, 0, 0);
                                }
                            } else {
                                a8Var.setText(h2f.B0(h2f.H0(str8, null, null)));
                            }
                            a8Var.setChecked(TextUtils.equals(str7, str8));
                            a8Var.setOnClickListener(new th((Object) e2fVar2, (Object) runnableArr, (Object) str7, (Object) str8, (byte) 18));
                            b2fVar.addView(a8Var);
                            i7++;
                        }
                        b2fVar.setEdgeRowsInset(nm.M(5.0f));
                        m8 m8Var = new m8(b2fVar, -2, -2);
                        runnableArr[0] = new bq1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        a2fVar.getLocationInWindow(iArr);
                        Point point = nm.q;
                        b2fVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = b2fVar.getMeasuredHeight();
                        int i8 = iArr[1];
                        m8Var.showAtLocation(h2fVar3.b, 51, iArr[0] - nm.M(8.0f), ((float) i8) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? nm.M(8.0f) + (i8 - measuredHeight) : (a2fVar.getMeasuredHeight() + i8) - nm.M(8.0f));
                        break;
                }
            }
        });
        addView(imageView2, euh.d(48, 48.0f, (fj6.a0 ? 3 : 5) | 48, 8.0f, 18.0f, 8.0f, 0.0f));
        mme mmeVar = new mme((byte) 22, context, this);
        this.d = mmeVar;
        if (fj6.a0) {
            mmeVar.setGravity(5);
        }
        mmeVar.setPivotX(0.0f);
        mmeVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setLines(1);
            ane.X(textView, yle.yj, h2fVar.K0);
            textView.setTextSize(1, 14.0f);
            textView.setText(h2f.B0(h2f.H0(str, null, null)));
            textView.setPadding(0, nm.M(2.0f), 0, nm.M(2.0f));
        }
        ImageView l = sh4.l(context, R.drawable.search_arrow);
        int i4 = yle.yj;
        ane.s(l, i4, h2fVar.K0, mode);
        if (fj6.a0) {
            l.setScaleX(-1.0f);
        }
        a2f a2fVar = new a2f(this, context);
        this.f = a2fVar;
        if (fj6.a0) {
            a2fVar.setGravity(5);
        }
        a2fVar.b(0.25f, 350L, i63.h);
        ane.U(a2fVar, i4, h2fVar.K0);
        a2fVar.setTextSize(nm.M(14.0f));
        a2fVar.setText(h2f.B0(h2f.H0(h2fVar.t1, null, null)));
        a2fVar.setPadding(nm.M(4.0f), nm.M(2.0f), nm.M(4.0f), nm.M(2.0f));
        final byte b3 = 2;
        a2fVar.setOnClickListener(new View.OnClickListener(this) { // from class: z1f
            public final /* synthetic */ e2f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b32 = b3;
                e2f e2fVar = this.b;
                switch (b32) {
                    case 0:
                        e2fVar.r.dismiss();
                        break;
                    case 1:
                        h2f h2fVar2 = e2fVar.r;
                        e eVar = h2fVar2.L1;
                        if (eVar == null) {
                            eVar = LaunchActivity.T();
                        }
                        h2fVar2.dismiss();
                        if (eVar != null) {
                            eVar.presentFragment(new ske());
                            break;
                        }
                        break;
                    default:
                        e2f e2fVar2 = this.b;
                        a2f a2fVar2 = e2fVar2.f;
                        h2f h2fVar3 = e2fVar2.r;
                        String str3 = h2fVar3.s1;
                        b2f b2fVar = new b2f(e2fVar2.getContext(), null);
                        int M2 = nm.M(22.0f);
                        Paint paint = new Paint(1);
                        paint.setShadowLayer(nm.O(4.0f), 0.0f, 0.0f, 637534208);
                        b2fVar.setBackground(new c2f(e2fVar2, paint, M2));
                        View childAt = b2fVar.getChildAt(0);
                        childAt.setOutlineProvider(new d2f(M2));
                        childAt.setClipToOutline(true);
                        Runnable[] runnableArr = new Runnable[1];
                        boolean z = LocalTranslate.g() && h2fVar3.p1 == null && !h2fVar3.o1;
                        ArrayList arrayList = new ArrayList();
                        if (z) {
                            String i42 = LocalTranslate.i(str3);
                            for (String str4 : ske.m0(e2fVar2.getContext(), h2fVar3.a)) {
                                if (!str4.equals(i42)) {
                                    arrayList.add(str4);
                                }
                            }
                        } else {
                            List list = x3f.W;
                            ArrayList arrayList2 = new ArrayList(fj6.D0().N.values());
                            int i5 = 0;
                            while (i5 < arrayList2.size()) {
                                cj6 cj6Var = (cj6) arrayList2.get(i5);
                                if (cj6Var == null || (((str2 = cj6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(cj6Var.d))) {
                                    arrayList2.remove(i5);
                                    i5--;
                                }
                                i5++;
                            }
                            Collections.sort(arrayList2, new k66(fj6.D0().B, (byte) 1));
                            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                cj6 cj6Var2 = (cj6) arrayList2.get(i6);
                                String str5 = cj6Var2.f;
                                if (str5 != null && !str5.equals(str3) && "remote".equals(cj6Var2.d) && !arrayList.contains(str5)) {
                                    TextUtils.equals(h2fVar3.t1, str5);
                                    arrayList.add(str5);
                                }
                            }
                        }
                        String str6 = h2fVar3.t1;
                        if (z) {
                            str6 = LocalTranslate.i(str6);
                        }
                        String str7 = str6;
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            String str8 = (String) arrayList.get(i7);
                            a8 a8Var = new a8(2, h2fVar3.K0, e2fVar2.getContext(), i7 == 0, i7 == arrayList.size() - 1);
                            if (z) {
                                h2f.O0(a8Var, str8, qi6.w(qi6.v(str8), str8));
                                long m = qi6.m(qi6.u(str8));
                                if (m > 0) {
                                    a8Var.setItemHeight(56);
                                    a8Var.setSubtext(odf.b(m));
                                    a8Var.getSubtextView().setPadding(0, 0, 0, 0);
                                }
                            } else {
                                a8Var.setText(h2f.B0(h2f.H0(str8, null, null)));
                            }
                            a8Var.setChecked(TextUtils.equals(str7, str8));
                            a8Var.setOnClickListener(new th((Object) e2fVar2, (Object) runnableArr, (Object) str7, (Object) str8, (byte) 18));
                            b2fVar.addView(a8Var);
                            i7++;
                        }
                        b2fVar.setEdgeRowsInset(nm.M(5.0f));
                        m8 m8Var = new m8(b2fVar, -2, -2);
                        runnableArr[0] = new bq1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        a2fVar2.getLocationInWindow(iArr);
                        Point point = nm.q;
                        b2fVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = b2fVar.getMeasuredHeight();
                        int i8 = iArr[1];
                        m8Var.showAtLocation(h2fVar3.b, 51, iArr[0] - nm.M(8.0f), ((float) i8) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? nm.M(8.0f) + (i8 - measuredHeight) : (a2fVar2.getMeasuredHeight() + i8) - nm.M(8.0f));
                        break;
                }
            }
        });
        boolean z = fj6.a0;
        TextView textView2 = this.e;
        if (z) {
            mmeVar.addView(a2fVar, euh.t(-2, -2, 16, 0, 0, textView2 != null ? 3 : 0, 0));
            if (this.e != null) {
                mmeVar.addView(l, euh.t(-2, -2, 16, 0, 1, 0, 0));
                mmeVar.addView(this.e, euh.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                mmeVar.addView(textView2, euh.t(-2, -2, 16, 0, 0, 4, 0));
                mmeVar.addView(l, euh.t(-2, -2, 16, 0, 1, 0, 0));
            }
            mmeVar.addView(a2fVar, euh.t(-2, -2, 16, this.e != null ? 3 : 0, 0, 0, 0));
        }
        addView(mmeVar, euh.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.n = view2;
        ane.h(yle.P5, h2fVar.K0, view2);
        view2.setAlpha(0.0f);
        addView(view2, euh.d(-1, nm.i1() / nm.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(78.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = mvh.a((f - nm.m) / nm.M(64.0f), 0.0f, 1.0f);
        if (!this.r.G0()) {
            a = 1.0f;
        }
        float interpolation = i63.g.getInterpolation(a);
        float V1 = nm.V1(0.85f, 1.0f, interpolation);
        vy0 vy0Var = this.c;
        vy0Var.setScaleX(V1);
        vy0Var.setScaleY(nm.V1(0.85f, 1.0f, interpolation));
        vy0Var.setTranslationY(nm.V1(nm.O(-12.0f), 0.0f, interpolation));
        boolean z = fj6.a0;
        mme mmeVar = this.d;
        if (!z) {
            vy0Var.setTranslationX(nm.V1(nm.O(50.0f), 0.0f, interpolation));
            mmeVar.setTranslationX(nm.V1(nm.O(50.0f), 0.0f, interpolation));
        }
        mmeVar.setTranslationY(nm.V1(nm.O(-22.0f), 0.0f, interpolation));
        float V12 = nm.V1(0.0f, nm.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(V12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        this.b.setTranslationY(nm.V1(nm.O(-14.0f), 0.0f, interpolation));
        float V13 = nm.V1(0.0f, nm.O(22.0f), interpolation);
        View view = this.n;
        view.setTranslationY(V13);
        view.setAlpha(f2);
    }
}
