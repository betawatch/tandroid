// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ tf8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x01dc, code lost:
    
        if (r3.startsWith("https://" + gg7.w1(r0.X).S2) == false) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x044c  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        ki8 ki8Var;
        float f;
        float f2;
        int i;
        fac facVar;
        byte b = this.a;
        String str = null;
        byte b2 = 2;
        float f3 = 0.0f;
        final byte b3 = 0;
        final PhotoViewer photoViewer = this.b;
        final byte b4 = 1;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.m9;
                if (photoViewer.r6 == null) {
                    uf8 uf8Var = new uf8(photoViewer, b4);
                    if (photoViewer.M2) {
                        uf8Var.run();
                        break;
                    } else {
                        float stateOrientation = photoViewer.U2 - photoViewer.G1.b.getStateOrientation();
                        if (Math.abs(stateOrientation) > 180.0f) {
                            stateOrientation = stateOrientation < 0.0f ? stateOrientation + 360.0f : -(360.0f - stateOrientation);
                        }
                        photoViewer.J(stateOrientation, photoViewer.G1.b.getStateMirror(), uf8Var);
                        break;
                    }
                }
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.m9;
                if (photoViewer.w4 == 1) {
                    k43 k43Var = photoViewer.G1.b;
                    w33 w33Var = k43Var.K;
                    if (w33Var.a.isInProgress() || w33Var.h || k43Var.a.i0) {
                    }
                }
                photoViewer.e();
                photoViewer.p2(0);
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.m9;
                float f4 = -photoViewer.G1.b.getStateOrientation();
                if (Math.abs(f4) > 180.0f) {
                    f4 = f4 < 0.0f ? f4 + 360.0f : -(360.0f - f4);
                }
                photoViewer.J(f4, photoViewer.G1.b.getStateMirror(), new ef8(photoViewer, b4));
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.m9;
                if (!photoViewer.i2 && !photoViewer.K0()) {
                    photoViewer.W1();
                    break;
                }
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.m9;
                if (!photoViewer.K0() && (ki8Var = photoViewer.d) != null && ki8Var.d() != null && !photoViewer.d.d().isEmpty()) {
                    photoViewer.B2(!photoViewer.O, true);
                    break;
                }
                break;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.m9;
                photoViewer.Z0(true);
                photoViewer.v(0, true);
                break;
            case 6:
                Drawable[] drawableArr7 = PhotoViewer.m9;
                z77 z77Var = photoViewer.V4;
                if (z77Var == null || !z77Var.E4()) {
                    if (photoViewer.J.y0.a()) {
                        photoViewer.J2();
                        photoViewer.s0.V(null, null);
                        break;
                    }
                } else {
                    z77 z77Var2 = photoViewer.V4;
                    if (z77Var2 != null && z77Var2.E4() && photoViewer.s0.getAlpha() > 0.5f) {
                        final int i2 = photoViewer.V4.K1;
                        final j63 j63Var = new j63();
                        wx5 J = wx5.J(photoViewer.i0, j63Var, photoViewer.s0, true);
                        J.d0(0.0f, -pm.M(46.0f));
                        J.Y(5);
                        z77 z77Var3 = photoViewer.V4;
                        if (z77Var3.W0 == null && z77Var3.X0 == null) {
                            String str2 = z77Var3.T0;
                            if (str2 != null) {
                                break;
                            }
                            if (!zhf.h(i2).p() && !gg7.w1(photoViewer.X).R3() && !photoViewer.V4.b1) {
                                J.b(R.drawable.msg_block2, rf6.M0(2131748965, null), new Runnable() { // from class: jf8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b3;
                                        j63 j63Var2 = j63Var;
                                        int i3 = i2;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b5) {
                                            case 0:
                                                Drawable[] drawableArr8 = PhotoViewer.m9;
                                                if (!zhf.h(i3).p()) {
                                                    new gq8(photoViewer2.o4, 3, true).show();
                                                    break;
                                                } else {
                                                    new j41(photoViewer2.i0, j63Var2).c(rf6.M0(2131754481, null)).j();
                                                    gg7.w1(i3).o0(true);
                                                    e eVar = photoViewer2.o4;
                                                    if (eVar instanceof wu1) {
                                                        wu1 wu1Var = (wu1) eVar;
                                                        wu1Var.lb(photoViewer2.V4);
                                                        wu1Var.nb(photoViewer2.V4);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                Drawable[] drawableArr9 = PhotoViewer.m9;
                                                if (!zhf.h(i3).p()) {
                                                    new gq8(photoViewer2.o4, 3, true).show();
                                                    break;
                                                } else {
                                                    new j41(photoViewer2.i0, j63Var2).c(rf6.M0(2131754481, null)).j();
                                                    gg7.w1(i3).o0(true);
                                                    e eVar2 = photoViewer2.o4;
                                                    if (eVar2 instanceof wu1) {
                                                        wu1 wu1Var2 = (wu1) eVar2;
                                                        wu1Var2.lb(photoViewer2.V4);
                                                        wu1Var2.nb(photoViewer2.V4);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (photoViewer.V4.b1) {
                                J.b(R.drawable.msg_info, rf6.M0(2131754939, null), new y78(photoViewer, j63Var, (byte) 9), false);
                                if ((photoViewer.o4 instanceof wu1) && !gg7.w1(i2).R3()) {
                                    J.k();
                                    J.b(R.drawable.msg_cancel, rf6.M0(2131745851, null), new Runnable() { // from class: jf8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b5 = b4;
                                            j63 j63Var2 = j63Var;
                                            int i3 = i2;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b5) {
                                                case 0:
                                                    Drawable[] drawableArr8 = PhotoViewer.m9;
                                                    if (!zhf.h(i3).p()) {
                                                        new gq8(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new j41(photoViewer2.i0, j63Var2).c(rf6.M0(2131754481, null)).j();
                                                        gg7.w1(i3).o0(true);
                                                        e eVar = photoViewer2.o4;
                                                        if (eVar instanceof wu1) {
                                                            wu1 wu1Var = (wu1) eVar;
                                                            wu1Var.lb(photoViewer2.V4);
                                                            wu1Var.nb(photoViewer2.V4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr9 = PhotoViewer.m9;
                                                    if (!zhf.h(i3).p()) {
                                                        new gq8(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new j41(photoViewer2.i0, j63Var2).c(rf6.M0(2131754481, null)).j();
                                                        gg7.w1(i3).o0(true);
                                                        e eVar2 = photoViewer2.o4;
                                                        if (eVar2 instanceof wu1) {
                                                            wu1 wu1Var2 = (wu1) eVar2;
                                                            wu1Var2.lb(photoViewer2.V4);
                                                            wu1Var2.nb(photoViewer2.V4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            if (J.A() > 0) {
                                J.c0();
                                break;
                            }
                        }
                        wx5 M = J.M();
                        c8 c8Var = new c8(0, j63Var, photoViewer.I, true, false);
                        c8Var.setItemHeight(44);
                        c8Var.k(rf6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                        c8Var.getTextView().setPadding(rf6.a0 ? 0 : pm.M(40.0f), 0, rf6.a0 ? pm.M(40.0f) : 0, 0);
                        c8Var.setOnClickListener(new eo1(J, b2));
                        M.r(c8Var, g2i.o(-1, -2));
                        M.r(new l8(photoViewer.I, j63Var), g2i.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str3 = photoViewer.V4.T0;
                        if (str3 != null) {
                            f = 300.0f;
                            if (!TextUtils.equals(pm.L0(str3, false), gg7.w1(photoViewer.X).S2)) {
                                TextView textView = new TextView(photoViewer.I);
                                bwe.X(textView, ave.Rc, j63Var);
                                textView.setTextSize(1, 14.0f);
                                f2 = 10.0f;
                                textView.setPadding(pm.M(18.0f), pm.M(10.0f), pm.M(18.0f), pm.M(10.0f));
                                textView.setMaxWidth(pm.M(300.0f));
                                Uri parse = Uri.parse(photoViewer.V4.T0);
                                textView.setText(j4h.x(parse, null, null, j4h.a(parse.getHost()), null));
                                int i3 = ave.C5;
                                rq9 W = ave.W(photoViewer.x0(i3), 0, photoViewer.V4.X0 == null ? 6 : 0);
                                xve M2 = bwe.M(i3);
                                textView.setBackground(W);
                                bwe.j(textView, W, null, M2, j63Var);
                                textView.setOnClickListener(new kx5(photoViewer, J));
                                textView.setOnLongClickListener(new u0(photoViewer, j63Var, (byte) 7));
                                arrayList.add(textView);
                                if (photoViewer.V4.W0 != null) {
                                    TextView textView2 = new TextView(photoViewer.I);
                                    bwe.X(textView2, ave.y8, j63Var);
                                    textView2.setTextSize(1, 14.0f);
                                    textView2.setPadding(pm.M(18.0f), pm.M(f2), pm.M(18.0f), pm.M(f2));
                                    textView2.setMaxWidth(pm.M(f));
                                    textView2.setText(photoViewer.V4.W0);
                                    int i4 = ave.C5;
                                    rq9 W2 = ave.W(photoViewer.x0(i4), 0, photoViewer.V4.X0 == null ? 6 : 0);
                                    xve M3 = bwe.M(i4);
                                    textView2.setBackground(W2);
                                    bwe.j(textView2, W2, null, M3, j63Var);
                                    textView2.setOnClickListener(new View.OnClickListener() { // from class: if8
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view2) {
                                            byte b5 = b3;
                                            j63 j63Var2 = j63Var;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b5) {
                                                case 0:
                                                    Drawable[] drawableArr8 = PhotoViewer.m9;
                                                    if (pm.g(photoViewer2.V4.W0)) {
                                                        new j41(w21.a(photoViewer2.I), j63Var2).i(rf6.M0(2131743607, null)).j();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr9 = PhotoViewer.m9;
                                                    if (pm.g(photoViewer2.V4.X0)) {
                                                        new j41(w21.a(photoViewer2.I), j63Var2).i(rf6.M0(2131743607, null)).j();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    arrayList.add(textView2);
                                }
                                if (photoViewer.V4.X0 != null) {
                                    TextView textView3 = new TextView(photoViewer.I);
                                    bwe.X(textView3, ave.y8, j63Var);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setPadding(pm.M(18.0f), pm.M(f2), pm.M(18.0f), pm.M(f2));
                                    textView3.setMaxWidth(pm.M(f));
                                    textView3.setText(photoViewer.V4.X0);
                                    int i5 = ave.C5;
                                    rq9 W3 = ave.W(photoViewer.x0(i5), 0, 6);
                                    xve M4 = bwe.M(i5);
                                    textView3.setBackground(W3);
                                    bwe.j(textView3, W3, null, M4, j63Var);
                                    textView3.setOnClickListener(new View.OnClickListener() { // from class: if8
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view2) {
                                            byte b5 = b4;
                                            j63 j63Var2 = j63Var;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b5) {
                                                case 0:
                                                    Drawable[] drawableArr8 = PhotoViewer.m9;
                                                    if (pm.g(photoViewer2.V4.W0)) {
                                                        new j41(w21.a(photoViewer2.I), j63Var2).i(rf6.M0(2131743607, null)).j();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr9 = PhotoViewer.m9;
                                                    if (pm.g(photoViewer2.V4.X0)) {
                                                        new j41(w21.a(photoViewer2.I), j63Var2).i(rf6.M0(2131743607, null)).j();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    arrayList.add(textView3);
                                }
                                for (i = 0; i < arrayList.size(); i++) {
                                    View view2 = (View) arrayList.get(i);
                                    if (i > 0) {
                                        FrameLayout frameLayout = new FrameLayout(photoViewer.I);
                                        bwe.h(ave.X6, j63Var, frameLayout);
                                        LinearLayout.LayoutParams o = g2i.o(-1, 1);
                                        o.height = 1;
                                        M.r(frameLayout, o);
                                    }
                                    M.r(view2, g2i.o(-1, -2));
                                }
                                J.b(R.drawable.msg_channel, rf6.M0(2131744666, null), new y20(J, M, (byte) 8), false);
                                if (!zhf.h(i2).p()) {
                                    J.b(R.drawable.msg_block2, rf6.M0(2131748965, null), new Runnable() { // from class: jf8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b5 = b3;
                                            j63 j63Var2 = j63Var;
                                            int i32 = i2;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b5) {
                                                case 0:
                                                    Drawable[] drawableArr8 = PhotoViewer.m9;
                                                    if (!zhf.h(i32).p()) {
                                                        new gq8(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new j41(photoViewer2.i0, j63Var2).c(rf6.M0(2131754481, null)).j();
                                                        gg7.w1(i32).o0(true);
                                                        e eVar = photoViewer2.o4;
                                                        if (eVar instanceof wu1) {
                                                            wu1 wu1Var = (wu1) eVar;
                                                            wu1Var.lb(photoViewer2.V4);
                                                            wu1Var.nb(photoViewer2.V4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr9 = PhotoViewer.m9;
                                                    if (!zhf.h(i32).p()) {
                                                        new gq8(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new j41(photoViewer2.i0, j63Var2).c(rf6.M0(2131754481, null)).j();
                                                        gg7.w1(i32).o0(true);
                                                        e eVar2 = photoViewer2.o4;
                                                        if (eVar2 instanceof wu1) {
                                                            wu1 wu1Var2 = (wu1) eVar2;
                                                            wu1Var2.lb(photoViewer2.V4);
                                                            wu1Var2.nb(photoViewer2.V4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    }, false);
                                }
                                if (photoViewer.V4.b1) {
                                }
                                if (J.A() > 0) {
                                }
                            }
                        } else {
                            f = 300.0f;
                        }
                        f2 = 10.0f;
                        if (photoViewer.V4.W0 != null) {
                        }
                        if (photoViewer.V4.X0 != null) {
                        }
                        while (i < arrayList.size()) {
                        }
                        J.b(R.drawable.msg_channel, rf6.M0(2131744666, null), new y20(J, M, (byte) 8), false);
                        if (!zhf.h(i2).p()) {
                        }
                        if (photoViewer.V4.b1) {
                        }
                        if (J.A() > 0) {
                        }
                    }
                }
                break;
            case 7:
                Drawable[] drawableArr8 = PhotoViewer.m9;
                z77 z77Var4 = photoViewer.V4;
                if (z77Var4 != null && z77Var4.P2(true)) {
                    lh2 lh2Var = photoViewer.N0;
                    z77 z77Var5 = photoViewer.V4;
                    LinearLayout linearLayout = lh2Var.b;
                    if (z77Var5 != null && (facVar = z77Var5.k) != null && facVar.media != null && z77Var5.P2(true)) {
                        int i6 = z77Var5.K1;
                        mfc mfcVar = z77Var5.k.media;
                        ArrayList X = bof.X(i6, mfcVar.document, mfcVar.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i7 = 0;
                        while (i7 < X.size()) {
                            ynf ynfVar = (ynf) X.get(i7);
                            aof a = ynfVar.a();
                            String concat = rf6.a0(str, str, 2131745982, Integer.valueOf(ynfVar.b())).concat(ynfVar.a ? " (" + rf6.M0(2131745981, str) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                spannableStringBuilder.append(pm.j0(a.g.size, false, false));
                                spannableStringBuilder.append(rf6.M0(2131745985, str));
                            } else {
                                SpannableString spannableString = new SpannableString("s ");
                                fn2 fn2Var = new fn2(R.drawable.msg_mini_arrow_mediabold, 0);
                                fn2Var.w = 90.0f;
                                float M5 = pm.M(1.0f);
                                fn2Var.r = f3;
                                fn2Var.s = M5;
                                fn2Var.K = 0.85f;
                                spannableString.setSpan(fn2Var, 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append(pm.j0(a.g.size, false, false));
                            }
                            c8 c = t7.c(false, false, linearLayout, 0, concat, false, null);
                            c.setSubtext(spannableStringBuilder);
                            c.d(-328966, -328966);
                            c.b.setPadding(0, 0, 0, 0);
                            c.setOnClickListener(new b0(lh2Var, z77Var5, ynfVar, (byte) 24));
                            c.setSelectorColor(268435455);
                            i7++;
                            str = null;
                            f3 = 0.0f;
                        }
                        photoViewer.x0.b();
                        break;
                    }
                }
                t30 t30Var = photoViewer.J;
                if (t30Var != null && t30Var.getActionBarMenuOnItemClick() != null) {
                    photoViewer.J.getActionBarMenuOnItemClick().b(2);
                    photoViewer.s0.V(null, null);
                    break;
                }
                break;
            case 8:
                Drawable[] drawableArr9 = PhotoViewer.m9;
                Activity activity = photoViewer.H;
                if (activity != null) {
                    photoViewer.c4 = false;
                    photoViewer.b4 = (byte) 2;
                    if (photoViewer.a4 == -10) {
                        photoViewer.a4 = activity.getRequestedOrientation();
                    }
                    photoViewer.H.setRequestedOrientation(1);
                    break;
                }
                break;
            default:
                Drawable[] drawableArr10 = PhotoViewer.m9;
                photoViewer.s0.p();
                photoViewer.A(false, false);
                Activity activity2 = photoViewer.H;
                if (activity2 instanceof LaunchActivity) {
                    ((LaunchActivity) activity2).v0(new asa(), false, true);
                    break;
                }
                break;
        }
    }
}
