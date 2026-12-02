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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class m9c extends FrameLayout {
    public final ImageView a;
    public final cy0 b;
    public final lub c;
    public final TextView d;
    public final k9c e;
    public final View f;
    public final View h;
    public final /* synthetic */ p9c n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m9c(p9c p9cVar, Context context) {
        super(context);
        this.n = p9cVar;
        View view = new View(context);
        this.f = view;
        int i = xtb.h5;
        stb stbVar = p9cVar.H0;
        String str = p9cVar.p1;
        vub.h(i, stbVar, view);
        addView(view, tye.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_back);
        int i2 = xtb.j5;
        stb stbVar2 = p9cVar.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vub.s(imageView, i2, stbVar2, mode);
        int i3 = xtb.i6;
        final byte b = 1;
        eg0 f0 = xtb.f0(xtb.v0(i3, p9cVar.H0), 1, -1);
        rub M = vub.M(i3);
        stb stbVar3 = p9cVar.H0;
        imageView.setBackground(f0);
        vub.j(imageView, f0, null, M, stbVar3);
        imageView.setAlpha(0.0f);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: j9c
            public final /* synthetic */ m9c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b2;
                m9c m9cVar = this.b;
                switch (b3) {
                    case 0:
                        m9cVar.n.dismiss();
                        break;
                    default:
                        k9c k9cVar = m9cVar.e;
                        l9c l9cVar = new l9c(m9cVar.getContext(), null);
                        Drawable mutate = m9cVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i4 = xtb.G8;
                        p9c p9cVar2 = m9cVar.n;
                        vub.x(m9cVar, mutate, i4, p9cVar2.H0, PorterDuff.Mode.MULTIPLY);
                        l9cVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = zac.N;
                        ArrayList arrayList = new ArrayList(pf6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            mf6 mf6Var = (mf6) arrayList.get(i5);
                            if (mf6Var == null || (((str2 = mf6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(mf6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new h36(pf6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            mf6 mf6Var2 = (mf6) arrayList.get(i6);
                            if (!mf6Var2.f.equals(p9cVar2.p1) && "remote".equals(mf6Var2.d)) {
                                TextUtils.equals(p9cVar2.q1, mf6Var2.f);
                                a8 a8Var = new a8(2, p9cVar2.H0, m9cVar.getContext(), z, i6 == arrayList.size() - 1);
                                a8Var.setText(p9c.z0(p9c.E0(mf6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(p9cVar2.q1, mf6Var2.f));
                                a8Var.setOnClickListener(new uz4(m9cVar, runnableArr, mf6Var2, (byte) 24));
                                l9cVar.addView(a8Var);
                                z = false;
                            }
                            i6++;
                        }
                        m8 m8Var = new m8(l9cVar, -2, -2);
                        runnableArr[0] = new kp1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        k9cVar.getLocationInWindow(iArr);
                        Point point = ol.q;
                        l9cVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = l9cVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        m8Var.showAtLocation(p9cVar2.b, 51, iArr[0] - ol.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? ol.M(8.0f) + (i7 - measuredHeight) : (k9cVar.getMeasuredHeight() + i7) - ol.M(8.0f));
                        break;
                }
            }
        });
        addView(imageView, tye.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        cy0 cy0Var = new cy0((byte) 8, context, this);
        this.b = cy0Var;
        vub.X(cy0Var, i2, p9cVar.H0);
        cy0Var.setTextSize(1, 20.0f);
        cy0Var.setTypeface(ol.o());
        cy0Var.setText(pf6.M0(2131753751, null));
        cy0Var.setPivotX(0.0f);
        cy0Var.setPivotY(0.0f);
        addView(cy0Var, tye.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        lub lubVar = new lub((byte) 21, context, this);
        this.c = lubVar;
        if (pf6.a0) {
            lubVar.setGravity(5);
        }
        lubVar.setPivotX(0.0f);
        lubVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            vub.X(textView, xtb.Gj, p9cVar.H0);
            textView.setTextSize(1, 14.0f);
            textView.setText(p9c.z0(p9c.E0(str, null, null)));
            textView.setPadding(0, ol.M(2.0f), 0, ol.M(2.0f));
        }
        ImageView k = jg4.k(context, R.drawable.search_arrow);
        int i4 = xtb.Gj;
        vub.s(k, i4, p9cVar.H0, mode);
        if (pf6.a0) {
            k.setScaleX(-1.0f);
        }
        k9c k9cVar = new k9c(this, context);
        this.e = k9cVar;
        if (pf6.a0) {
            k9cVar.setGravity(5);
        }
        k9cVar.b(0.25f, 350L, j63.h);
        vub.U(k9cVar, i4, p9cVar.H0);
        k9cVar.setTextSize(ol.M(14.0f));
        k9cVar.setText(p9c.z0(p9c.E0(p9cVar.q1, null, null)));
        k9cVar.setPadding(ol.M(4.0f), ol.M(2.0f), ol.M(4.0f), ol.M(2.0f));
        k9cVar.setOnClickListener(new View.OnClickListener(this) { // from class: j9c
            public final /* synthetic */ m9c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b;
                m9c m9cVar = this.b;
                switch (b3) {
                    case 0:
                        m9cVar.n.dismiss();
                        break;
                    default:
                        k9c k9cVar2 = m9cVar.e;
                        l9c l9cVar = new l9c(m9cVar.getContext(), null);
                        Drawable mutate = m9cVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i42 = xtb.G8;
                        p9c p9cVar2 = m9cVar.n;
                        vub.x(m9cVar, mutate, i42, p9cVar2.H0, PorterDuff.Mode.MULTIPLY);
                        l9cVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = zac.N;
                        ArrayList arrayList = new ArrayList(pf6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            mf6 mf6Var = (mf6) arrayList.get(i5);
                            if (mf6Var == null || (((str2 = mf6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(mf6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new h36(pf6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            mf6 mf6Var2 = (mf6) arrayList.get(i6);
                            if (!mf6Var2.f.equals(p9cVar2.p1) && "remote".equals(mf6Var2.d)) {
                                TextUtils.equals(p9cVar2.q1, mf6Var2.f);
                                a8 a8Var = new a8(2, p9cVar2.H0, m9cVar.getContext(), z, i6 == arrayList.size() - 1);
                                a8Var.setText(p9c.z0(p9c.E0(mf6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(p9cVar2.q1, mf6Var2.f));
                                a8Var.setOnClickListener(new uz4(m9cVar, runnableArr, mf6Var2, (byte) 24));
                                l9cVar.addView(a8Var);
                                z = false;
                            }
                            i6++;
                        }
                        m8 m8Var = new m8(l9cVar, -2, -2);
                        runnableArr[0] = new kp1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        k9cVar2.getLocationInWindow(iArr);
                        Point point = ol.q;
                        l9cVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = l9cVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        m8Var.showAtLocation(p9cVar2.b, 51, iArr[0] - ol.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? ol.M(8.0f) + (i7 - measuredHeight) : (k9cVar2.getMeasuredHeight() + i7) - ol.M(8.0f));
                        break;
                }
            }
        });
        boolean z = pf6.a0;
        TextView textView2 = this.d;
        if (z) {
            lubVar.addView(k9cVar, tye.t(-2, -2, 16, 0, 0, textView2 != null ? 3 : 0, 0));
            if (this.d != null) {
                lubVar.addView(k, tye.t(-2, -2, 16, 0, 1, 0, 0));
                lubVar.addView(this.d, tye.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                lubVar.addView(textView2, tye.t(-2, -2, 16, 0, 0, 4, 0));
                lubVar.addView(k, tye.t(-2, -2, 16, 0, 1, 0, 0));
            }
            lubVar.addView(k9cVar, tye.t(-2, -2, 16, this.d != null ? 3 : 0, 0, 0, 0));
        }
        addView(lubVar, tye.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        vub.h(xtb.V5, p9cVar.H0, view2);
        view2.setAlpha(0.0f);
        addView(view2, tye.d(-1, ol.f1() / ol.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(78.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = zze.a((f - ol.m) / ol.M(64.0f), 0.0f, 1.0f);
        if (!this.n.D0()) {
            a = 1.0f;
        }
        float interpolation = j63.g.getInterpolation(a);
        float S1 = ol.S1(0.85f, 1.0f, interpolation);
        cy0 cy0Var = this.b;
        cy0Var.setScaleX(S1);
        cy0Var.setScaleY(ol.S1(0.85f, 1.0f, interpolation));
        cy0Var.setTranslationY(ol.S1(ol.O(-12.0f), 0.0f, interpolation));
        boolean z = pf6.a0;
        lub lubVar = this.c;
        if (!z) {
            cy0Var.setTranslationX(ol.S1(ol.O(50.0f), 0.0f, interpolation));
            lubVar.setTranslationX(ol.S1(ol.O(50.0f), 0.0f, interpolation));
        }
        lubVar.setTranslationY(ol.S1(ol.O(-22.0f), 0.0f, interpolation));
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
