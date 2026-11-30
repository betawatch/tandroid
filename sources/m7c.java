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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class m7c extends FrameLayout {
    public final ImageView a;
    public final fx0 b;
    public final lsb c;
    public final TextView d;
    public final k7c e;
    public final View f;
    public final View h;
    public final /* synthetic */ p7c n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7c(p7c p7cVar, Context context) {
        super(context);
        this.n = p7cVar;
        View view = new View(context);
        this.f = view;
        int i = xrb.h5;
        trb trbVar = p7cVar.J0;
        String str = p7cVar.t1;
        vsb.h(i, trbVar, view);
        addView(view, rwe.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_back);
        int i2 = xrb.j5;
        trb trbVar2 = p7cVar.J0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vsb.s(imageView, i2, trbVar2, mode);
        int i3 = xrb.i6;
        final byte b = 1;
        hf0 f0 = xrb.f0(xrb.v0(i3, p7cVar.J0), 1, -1);
        rsb M = vsb.M(i3);
        trb trbVar3 = p7cVar.J0;
        imageView.setBackground(f0);
        vsb.j(imageView, f0, null, M, trbVar3);
        imageView.setAlpha(0.0f);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: j7c
            public final /* synthetic */ m7c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b2;
                m7c m7cVar = this.b;
                switch (b3) {
                    case 0:
                        m7cVar.n.dismiss();
                        break;
                    default:
                        k7c k7cVar = m7cVar.e;
                        l7c l7cVar = new l7c(m7cVar.getContext(), null);
                        Drawable mutate = m7cVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i4 = xrb.G8;
                        p7c p7cVar2 = m7cVar.n;
                        vsb.x(m7cVar, mutate, i4, p7cVar2.J0, PorterDuff.Mode.MULTIPLY);
                        l7cVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = y8c.N;
                        ArrayList arrayList = new ArrayList(xd6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            ud6 ud6Var = (ud6) arrayList.get(i5);
                            if (ud6Var == null || (((str2 = ud6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(ud6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new p16(xd6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            ud6 ud6Var2 = (ud6) arrayList.get(i6);
                            if (!ud6Var2.f.equals(p7cVar2.t1) && "remote".equals(ud6Var2.d)) {
                                TextUtils.equals(p7cVar2.u1, ud6Var2.f);
                                a8 a8Var = new a8(2, p7cVar2.J0, m7cVar.getContext(), z, i6 == arrayList.size() - 1);
                                a8Var.setText(p7c.F0(p7c.K0(ud6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(p7cVar2.u1, ud6Var2.f));
                                a8Var.setOnClickListener(new dy4(m7cVar, runnableArr, ud6Var2, (byte) 24));
                                l7cVar.addView(a8Var);
                                z = false;
                            }
                            i6++;
                        }
                        m8 m8Var = new m8(l7cVar, -2, -2);
                        runnableArr[0] = new lo1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        k7cVar.getLocationInWindow(iArr);
                        Point point = hl.q;
                        l7cVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = l7cVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        m8Var.showAtLocation(p7cVar2.b, 51, iArr[0] - hl.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? hl.M(8.0f) + (i7 - measuredHeight) : (k7cVar.getMeasuredHeight() + i7) - hl.M(8.0f));
                        break;
                }
            }
        });
        addView(imageView, rwe.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        fx0 fx0Var = new fx0((byte) 7, context, this);
        this.b = fx0Var;
        vsb.X(fx0Var, i2, p7cVar.J0);
        fx0Var.setTextSize(1, 20.0f);
        fx0Var.setTypeface(hl.o());
        fx0Var.setText(xd6.M0(2131753751, null));
        fx0Var.setPivotX(0.0f);
        fx0Var.setPivotY(0.0f);
        addView(fx0Var, rwe.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        lsb lsbVar = new lsb((byte) 21, context, this);
        this.c = lsbVar;
        if (xd6.a0) {
            lsbVar.setGravity(5);
        }
        lsbVar.setPivotX(0.0f);
        lsbVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            vsb.X(textView, xrb.Gj, p7cVar.J0);
            textView.setTextSize(1, 14.0f);
            textView.setText(p7c.F0(p7c.K0(str, null, null)));
            textView.setPadding(0, hl.M(2.0f), 0, hl.M(2.0f));
        }
        ImageView k = se4.k(context, R.drawable.search_arrow);
        int i4 = xrb.Gj;
        vsb.s(k, i4, p7cVar.J0, mode);
        if (xd6.a0) {
            k.setScaleX(-1.0f);
        }
        k7c k7cVar = new k7c(this, context);
        this.e = k7cVar;
        if (xd6.a0) {
            k7cVar.setGravity(5);
        }
        k7cVar.b(0.25f, 350L, v43.h);
        vsb.U(k7cVar, i4, p7cVar.J0);
        k7cVar.setTextSize(hl.M(14.0f));
        k7cVar.setText(p7c.F0(p7c.K0(p7cVar.u1, null, null)));
        k7cVar.setPadding(hl.M(4.0f), hl.M(2.0f), hl.M(4.0f), hl.M(2.0f));
        k7cVar.setOnClickListener(new View.OnClickListener(this) { // from class: j7c
            public final /* synthetic */ m7c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b;
                m7c m7cVar = this.b;
                switch (b3) {
                    case 0:
                        m7cVar.n.dismiss();
                        break;
                    default:
                        k7c k7cVar2 = m7cVar.e;
                        l7c l7cVar = new l7c(m7cVar.getContext(), null);
                        Drawable mutate = m7cVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i42 = xrb.G8;
                        p7c p7cVar2 = m7cVar.n;
                        vsb.x(m7cVar, mutate, i42, p7cVar2.J0, PorterDuff.Mode.MULTIPLY);
                        l7cVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = y8c.N;
                        ArrayList arrayList = new ArrayList(xd6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            ud6 ud6Var = (ud6) arrayList.get(i5);
                            if (ud6Var == null || (((str2 = ud6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(ud6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new p16(xd6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            ud6 ud6Var2 = (ud6) arrayList.get(i6);
                            if (!ud6Var2.f.equals(p7cVar2.t1) && "remote".equals(ud6Var2.d)) {
                                TextUtils.equals(p7cVar2.u1, ud6Var2.f);
                                a8 a8Var = new a8(2, p7cVar2.J0, m7cVar.getContext(), z, i6 == arrayList.size() - 1);
                                a8Var.setText(p7c.F0(p7c.K0(ud6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(p7cVar2.u1, ud6Var2.f));
                                a8Var.setOnClickListener(new dy4(m7cVar, runnableArr, ud6Var2, (byte) 24));
                                l7cVar.addView(a8Var);
                                z = false;
                            }
                            i6++;
                        }
                        m8 m8Var = new m8(l7cVar, -2, -2);
                        runnableArr[0] = new lo1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        k7cVar2.getLocationInWindow(iArr);
                        Point point = hl.q;
                        l7cVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = l7cVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        m8Var.showAtLocation(p7cVar2.b, 51, iArr[0] - hl.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? hl.M(8.0f) + (i7 - measuredHeight) : (k7cVar2.getMeasuredHeight() + i7) - hl.M(8.0f));
                        break;
                }
            }
        });
        boolean z = xd6.a0;
        TextView textView2 = this.d;
        if (z) {
            lsbVar.addView(k7cVar, rwe.t(-2, -2, 16, 0, 0, textView2 != null ? 3 : 0, 0));
            if (this.d != null) {
                lsbVar.addView(k, rwe.t(-2, -2, 16, 0, 1, 0, 0));
                lsbVar.addView(this.d, rwe.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                lsbVar.addView(textView2, rwe.t(-2, -2, 16, 0, 0, 4, 0));
                lsbVar.addView(k, rwe.t(-2, -2, 16, 0, 1, 0, 0));
            }
            lsbVar.addView(k7cVar, rwe.t(-2, -2, 16, this.d != null ? 3 : 0, 0, 0, 0));
        }
        addView(lsbVar, rwe.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        vsb.h(xrb.V5, p7cVar.J0, view2);
        view2.setAlpha(0.0f);
        addView(view2, rwe.d(-1, hl.f1() / hl.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(78.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = xxe.a((f - hl.m) / hl.M(64.0f), 0.0f, 1.0f);
        if (!this.n.J0()) {
            a = 1.0f;
        }
        float interpolation = v43.g.getInterpolation(a);
        float S1 = hl.S1(0.85f, 1.0f, interpolation);
        fx0 fx0Var = this.b;
        fx0Var.setScaleX(S1);
        fx0Var.setScaleY(hl.S1(0.85f, 1.0f, interpolation));
        fx0Var.setTranslationY(hl.S1(hl.O(-12.0f), 0.0f, interpolation));
        boolean z = xd6.a0;
        lsb lsbVar = this.c;
        if (!z) {
            fx0Var.setTranslationX(hl.S1(hl.O(50.0f), 0.0f, interpolation));
            lsbVar.setTranslationX(hl.S1(hl.O(50.0f), 0.0f, interpolation));
        }
        lsbVar.setTranslationY(hl.S1(hl.O(-22.0f), 0.0f, interpolation));
        float S12 = hl.S1(0.0f, hl.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(S12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float S13 = hl.S1(0.0f, hl.O(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(S13);
        view.setAlpha(f2);
    }
}
