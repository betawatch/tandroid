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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class r8c extends FrameLayout {
    public final ImageView a;
    public final qx0 b;
    public final qtb c;
    public final TextView d;
    public final p8c e;
    public final View f;
    public final View h;
    public final /* synthetic */ u8c n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r8c(u8c u8cVar, Context context) {
        super(context);
        this.n = u8cVar;
        View view = new View(context);
        this.f = view;
        int i = ctb.h5;
        ysb ysbVar = u8cVar.H0;
        String str = u8cVar.p1;
        aub.h(i, ysbVar, view);
        addView(view, uxe.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_back);
        int i2 = ctb.j5;
        ysb ysbVar2 = u8cVar.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        aub.s(imageView, i2, ysbVar2, mode);
        int i3 = ctb.i6;
        final byte b = 1;
        rf0 f0 = ctb.f0(ctb.v0(i3, u8cVar.H0), 1, -1);
        wtb M = aub.M(i3);
        ysb ysbVar3 = u8cVar.H0;
        imageView.setBackground(f0);
        aub.j(imageView, f0, null, M, ysbVar3);
        imageView.setAlpha(0.0f);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: o8c
            public final /* synthetic */ r8c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b2;
                r8c r8cVar = this.b;
                switch (b3) {
                    case 0:
                        r8cVar.n.dismiss();
                        break;
                    default:
                        p8c p8cVar = r8cVar.e;
                        q8c q8cVar = new q8c(r8cVar.getContext(), null);
                        Drawable mutate = r8cVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i4 = ctb.G8;
                        u8c u8cVar2 = r8cVar.n;
                        aub.x(r8cVar, mutate, i4, u8cVar2.H0, PorterDuff.Mode.MULTIPLY);
                        q8cVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = dac.N;
                        ArrayList arrayList = new ArrayList(ve6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            se6 se6Var = (se6) arrayList.get(i5);
                            if (se6Var == null || (((str2 = se6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(se6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new n26(ve6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            se6 se6Var2 = (se6) arrayList.get(i6);
                            if (!se6Var2.f.equals(u8cVar2.p1) && "remote".equals(se6Var2.d)) {
                                TextUtils.equals(u8cVar2.q1, se6Var2.f);
                                a8 a8Var = new a8(2, u8cVar2.H0, r8cVar.getContext(), z, i6 == arrayList.size() - 1);
                                a8Var.setText(u8c.z0(u8c.E0(se6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(u8cVar2.q1, se6Var2.f));
                                a8Var.setOnClickListener(new az4(r8cVar, runnableArr, se6Var2, (byte) 24));
                                q8cVar.addView(a8Var);
                                z = false;
                            }
                            i6++;
                        }
                        m8 m8Var = new m8(q8cVar, -2, -2);
                        runnableArr[0] = new xo1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        p8cVar.getLocationInWindow(iArr);
                        Point point = gl.q;
                        q8cVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = q8cVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        m8Var.showAtLocation(u8cVar2.b, 51, iArr[0] - gl.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? gl.M(8.0f) + (i7 - measuredHeight) : (p8cVar.getMeasuredHeight() + i7) - gl.M(8.0f));
                        break;
                }
            }
        });
        addView(imageView, uxe.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        qx0 qx0Var = new qx0((byte) 8, context, this);
        this.b = qx0Var;
        aub.X(qx0Var, i2, u8cVar.H0);
        qx0Var.setTextSize(1, 20.0f);
        qx0Var.setTypeface(gl.o());
        qx0Var.setText(ve6.M0(2131753751, null));
        qx0Var.setPivotX(0.0f);
        qx0Var.setPivotY(0.0f);
        addView(qx0Var, uxe.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        qtb qtbVar = new qtb((byte) 21, context, this);
        this.c = qtbVar;
        if (ve6.a0) {
            qtbVar.setGravity(5);
        }
        qtbVar.setPivotX(0.0f);
        qtbVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            aub.X(textView, ctb.Gj, u8cVar.H0);
            textView.setTextSize(1, 14.0f);
            textView.setText(u8c.z0(u8c.E0(str, null, null)));
            textView.setPadding(0, gl.M(2.0f), 0, gl.M(2.0f));
        }
        ImageView k = of4.k(context, R.drawable.search_arrow);
        int i4 = ctb.Gj;
        aub.s(k, i4, u8cVar.H0, mode);
        if (ve6.a0) {
            k.setScaleX(-1.0f);
        }
        p8c p8cVar = new p8c(this, context);
        this.e = p8cVar;
        if (ve6.a0) {
            p8cVar.setGravity(5);
        }
        p8cVar.b(0.25f, 350L, q53.h);
        aub.U(p8cVar, i4, u8cVar.H0);
        p8cVar.setTextSize(gl.M(14.0f));
        p8cVar.setText(u8c.z0(u8c.E0(u8cVar.q1, null, null)));
        p8cVar.setPadding(gl.M(4.0f), gl.M(2.0f), gl.M(4.0f), gl.M(2.0f));
        p8cVar.setOnClickListener(new View.OnClickListener(this) { // from class: o8c
            public final /* synthetic */ r8c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str2;
                byte b3 = b;
                r8c r8cVar = this.b;
                switch (b3) {
                    case 0:
                        r8cVar.n.dismiss();
                        break;
                    default:
                        p8c p8cVar2 = r8cVar.e;
                        q8c q8cVar = new q8c(r8cVar.getContext(), null);
                        Drawable mutate = r8cVar.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                        int i42 = ctb.G8;
                        u8c u8cVar2 = r8cVar.n;
                        aub.x(r8cVar, mutate, i42, u8cVar2.H0, PorterDuff.Mode.MULTIPLY);
                        q8cVar.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = dac.N;
                        ArrayList arrayList = new ArrayList(ve6.D0().N.values());
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            se6 se6Var = (se6) arrayList.get(i5);
                            if (se6Var == null || (((str2 = se6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(se6Var.d))) {
                                arrayList.remove(i5);
                                i5--;
                            }
                            i5++;
                        }
                        Collections.sort(arrayList, new n26(ve6.D0().B, (byte) 1));
                        boolean z = true;
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            se6 se6Var2 = (se6) arrayList.get(i6);
                            if (!se6Var2.f.equals(u8cVar2.p1) && "remote".equals(se6Var2.d)) {
                                TextUtils.equals(u8cVar2.q1, se6Var2.f);
                                a8 a8Var = new a8(2, u8cVar2.H0, r8cVar.getContext(), z, i6 == arrayList.size() - 1);
                                a8Var.setText(u8c.z0(u8c.E0(se6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(u8cVar2.q1, se6Var2.f));
                                a8Var.setOnClickListener(new az4(r8cVar, runnableArr, se6Var2, (byte) 24));
                                q8cVar.addView(a8Var);
                                z = false;
                            }
                            i6++;
                        }
                        m8 m8Var = new m8(q8cVar, -2, -2);
                        runnableArr[0] = new xo1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        p8cVar2.getLocationInWindow(iArr);
                        Point point = gl.q;
                        q8cVar.measure(View.MeasureSpec.makeMeasureSpec(point.x, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                        int measuredHeight = q8cVar.getMeasuredHeight();
                        int i7 = iArr[1];
                        m8Var.showAtLocation(u8cVar2.b, 51, iArr[0] - gl.M(8.0f), ((float) i7) > (((float) point.y) * 0.9f) - ((float) measuredHeight) ? gl.M(8.0f) + (i7 - measuredHeight) : (p8cVar2.getMeasuredHeight() + i7) - gl.M(8.0f));
                        break;
                }
            }
        });
        boolean z = ve6.a0;
        TextView textView2 = this.d;
        if (z) {
            qtbVar.addView(p8cVar, uxe.t(-2, -2, 16, 0, 0, textView2 != null ? 3 : 0, 0));
            if (this.d != null) {
                qtbVar.addView(k, uxe.t(-2, -2, 16, 0, 1, 0, 0));
                qtbVar.addView(this.d, uxe.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                qtbVar.addView(textView2, uxe.t(-2, -2, 16, 0, 0, 4, 0));
                qtbVar.addView(k, uxe.t(-2, -2, 16, 0, 1, 0, 0));
            }
            qtbVar.addView(p8cVar, uxe.t(-2, -2, 16, this.d != null ? 3 : 0, 0, 0, 0));
        }
        addView(qtbVar, uxe.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        aub.h(ctb.V5, u8cVar.H0, view2);
        view2.setAlpha(0.0f);
        addView(view2, uxe.d(-1, gl.f1() / gl.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(78.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = aze.a((f - gl.m) / gl.M(64.0f), 0.0f, 1.0f);
        if (!this.n.D0()) {
            a = 1.0f;
        }
        float interpolation = q53.g.getInterpolation(a);
        float S1 = gl.S1(0.85f, 1.0f, interpolation);
        qx0 qx0Var = this.b;
        qx0Var.setScaleX(S1);
        qx0Var.setScaleY(gl.S1(0.85f, 1.0f, interpolation));
        qx0Var.setTranslationY(gl.S1(gl.O(-12.0f), 0.0f, interpolation));
        boolean z = ve6.a0;
        qtb qtbVar = this.c;
        if (!z) {
            qx0Var.setTranslationX(gl.S1(gl.O(50.0f), 0.0f, interpolation));
            qtbVar.setTranslationX(gl.S1(gl.O(50.0f), 0.0f, interpolation));
        }
        qtbVar.setTranslationY(gl.S1(gl.O(-22.0f), 0.0f, interpolation));
        float S12 = gl.S1(0.0f, gl.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(S12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float S13 = gl.S1(0.0f, gl.O(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(S13);
        view.setAlpha(f2);
    }
}
