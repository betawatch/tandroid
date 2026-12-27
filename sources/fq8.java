// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fq8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ fq8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0212, code lost:
    
        if (r5.startsWith("https://" + wp7.w1(r0.X).S2) == false) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x043d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        ys8 ys8Var;
        float f;
        int i;
        TLRPC.Message message;
        zje zjeVar;
        byte b = this.a;
        byte b2 = 24;
        float f2 = 0.0f;
        byte b3 = 2;
        final byte b4 = 0;
        final PhotoViewer photoViewer = this.b;
        int i2 = 1;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                float f3 = -photoViewer.G1.b.getStateOrientation();
                if (Math.abs(f3) > 180.0f) {
                    f3 = f3 < 0.0f ? f3 + 360.0f : -(360.0f - f3);
                }
                photoViewer.K(f3, photoViewer.G1.b.getStateMirror(), new qp8(photoViewer, (byte) 27));
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                if (!photoViewer.i2 && !photoViewer.L0()) {
                    photoViewer.W1();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.i9;
                if (!photoViewer.L0() && (ys8Var = photoViewer.d) != null && ys8Var.d() != null && !photoViewer.d.d().isEmpty()) {
                    photoViewer.B2(!photoViewer.O, true);
                    break;
                }
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.i9;
                photoViewer.Z0(true);
                photoViewer.v(0, true);
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.i9;
                hh7 hh7Var = photoViewer.V4;
                if (hh7Var == null || !hh7Var.C4()) {
                    if (photoViewer.J.y0.a()) {
                        photoViewer.s0.U(null, null);
                        break;
                    }
                } else {
                    hh7 hh7Var2 = photoViewer.V4;
                    if (hh7Var2 != null && hh7Var2.C4() && photoViewer.s0.getAlpha() > 0.5f) {
                        final int i3 = photoViewer.V4.K1;
                        final ta3 ta3Var = new ta3();
                        w66 J = w66.J(photoViewer.i0, ta3Var, photoViewer.s0, true);
                        J.d0(0.0f, -an.M(46.0f));
                        J.Y(5);
                        hh7 hh7Var3 = photoViewer.V4;
                        if (hh7Var3.W0 == null && hh7Var3.X0 == null) {
                            String str = hh7Var3.T0;
                            if (str != null) {
                                break;
                            }
                            if (!aee.h(i3).p() && !wp7.w1(photoViewer.X).T3() && !photoViewer.V4.b1) {
                                J.b(R.drawable.msg_block2, oo6.M0(2131748965, null), new Runnable() { // from class: vp8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        ta3 ta3Var2 = ta3Var;
                                        int i4 = i3;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b5) {
                                            case 0:
                                                Drawable[] drawableArr6 = PhotoViewer.i9;
                                                if (!aee.h(i4).p()) {
                                                    new w09(photoViewer2.o4, 3, true).show();
                                                    break;
                                                } else {
                                                    new w51(photoViewer2.i0, ta3Var2).c(oo6.M0(2131754481, null)).j();
                                                    wp7.w1(i4).o0(true);
                                                    e eVar = photoViewer2.o4;
                                                    if (eVar instanceof qx1) {
                                                        qx1 qx1Var = (qx1) eVar;
                                                        qx1Var.lb(photoViewer2.V4);
                                                        qx1Var.nb(photoViewer2.V4);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                Drawable[] drawableArr7 = PhotoViewer.i9;
                                                if (!aee.h(i4).p()) {
                                                    new w09(photoViewer2.o4, 3, true).show();
                                                    break;
                                                } else {
                                                    new w51(photoViewer2.i0, ta3Var2).c(oo6.M0(2131754481, null)).j();
                                                    wp7.w1(i4).o0(true);
                                                    e eVar2 = photoViewer2.o4;
                                                    if (eVar2 instanceof qx1) {
                                                        qx1 qx1Var2 = (qx1) eVar2;
                                                        qx1Var2.lb(photoViewer2.V4);
                                                        qx1Var2.nb(photoViewer2.V4);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (photoViewer.V4.b1) {
                                J.b(R.drawable.msg_info, oo6.M0(2131754939, null), new qk8(photoViewer, ta3Var, (byte) 4), false);
                                if ((photoViewer.o4 instanceof qx1) && !wp7.w1(i3).T3()) {
                                    J.k();
                                    final byte b5 = 1;
                                    J.b(R.drawable.msg_cancel, oo6.M0(2131745884, null), new Runnable() { // from class: vp8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b52 = b5;
                                            ta3 ta3Var2 = ta3Var;
                                            int i4 = i3;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b52) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.i9;
                                                    if (!aee.h(i4).p()) {
                                                        new w09(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new w51(photoViewer2.i0, ta3Var2).c(oo6.M0(2131754481, null)).j();
                                                        wp7.w1(i4).o0(true);
                                                        e eVar = photoViewer2.o4;
                                                        if (eVar instanceof qx1) {
                                                            qx1 qx1Var = (qx1) eVar;
                                                            qx1Var.lb(photoViewer2.V4);
                                                            qx1Var.nb(photoViewer2.V4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.i9;
                                                    if (!aee.h(i4).p()) {
                                                        new w09(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new w51(photoViewer2.i0, ta3Var2).c(oo6.M0(2131754481, null)).j();
                                                        wp7.w1(i4).o0(true);
                                                        e eVar2 = photoViewer2.o4;
                                                        if (eVar2 instanceof qx1) {
                                                            qx1 qx1Var2 = (qx1) eVar2;
                                                            qx1Var2.lb(photoViewer2.V4);
                                                            qx1Var2.nb(photoViewer2.V4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            if (J.A() <= 0) {
                                J.c0();
                                break;
                            }
                        }
                        w66 M = J.M();
                        c8 c8Var = new c8(0, ta3Var, photoViewer.I, true, false);
                        c8Var.setItemHeight(44);
                        c8Var.k(oo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                        c8Var.getTextView().setPadding(oo6.a0 ? 0 : an.M(40.0f), 0, oo6.a0 ? an.M(40.0f) : 0, 0);
                        c8Var.setOnClickListener(new cq1(J, b3));
                        M.r(c8Var, hyg.o(-1, -2));
                        M.r(new l8(photoViewer.I, ta3Var), hyg.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str2 = photoViewer.V4.T0;
                        if (str2 != null) {
                            f = 300.0f;
                            if (!TextUtils.equals(an.L0(str2, false), wp7.w1(photoViewer.X).S2)) {
                                TextView textView = new TextView(photoViewer.I);
                                hrd.X(textView, fqd.Rc, ta3Var);
                                textView.setTextSize(1, 14.0f);
                                textView.setPadding(an.M(18.0f), an.M(10.0f), an.M(18.0f), an.M(10.0f));
                                textView.setMaxWidth(an.M(300.0f));
                                Uri parse = Uri.parse(photoViewer.V4.T0);
                                textView.setText(f31.x(parse, null, null, f31.a(parse.getHost()), null));
                                int i4 = fqd.C5;
                                f3a W = fqd.W(photoViewer.z0(i4), 0, photoViewer.V4.X0 == null ? 6 : 0);
                                drd M2 = hrd.M(i4);
                                textView.setBackground(W);
                                hrd.j(textView, W, null, M2, ta3Var);
                                textView.setOnClickListener(new h46(photoViewer, J, b2));
                                textView.setOnLongClickListener(new u0(photoViewer, ta3Var, (byte) 7));
                                arrayList.add(textView);
                            }
                        } else {
                            f = 300.0f;
                        }
                        if (photoViewer.V4.W0 != null) {
                            TextView textView2 = new TextView(photoViewer.I);
                            hrd.X(textView2, fqd.y8, ta3Var);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setPadding(an.M(18.0f), an.M(10.0f), an.M(18.0f), an.M(10.0f));
                            textView2.setMaxWidth(an.M(f));
                            textView2.setText(photoViewer.V4.W0);
                            int i5 = fqd.C5;
                            f3a W2 = fqd.W(photoViewer.z0(i5), 0, photoViewer.V4.X0 == null ? 6 : 0);
                            drd M3 = hrd.M(i5);
                            textView2.setBackground(W2);
                            hrd.j(textView2, W2, null, M3, ta3Var);
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: up8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b4;
                                    ta3 ta3Var2 = ta3Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.i9;
                                            if (an.g(photoViewer2.V4.W0)) {
                                                new w51(i41.a(photoViewer2.I), ta3Var2).i(oo6.M0(2131743643, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.i9;
                                            if (an.g(photoViewer2.V4.X0)) {
                                                new w51(i41.a(photoViewer2.I), ta3Var2).i(oo6.M0(2131743643, null)).j();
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
                            hrd.X(textView3, fqd.y8, ta3Var);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setPadding(an.M(18.0f), an.M(10.0f), an.M(18.0f), an.M(10.0f));
                            textView3.setMaxWidth(an.M(f));
                            textView3.setText(photoViewer.V4.X0);
                            int i6 = fqd.C5;
                            f3a W3 = fqd.W(photoViewer.z0(i6), 0, 6);
                            drd M4 = hrd.M(i6);
                            textView3.setBackground(W3);
                            hrd.j(textView3, W3, null, M4, ta3Var);
                            final byte b6 = 1;
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: up8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b62 = b6;
                                    ta3 ta3Var2 = ta3Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b62) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.i9;
                                            if (an.g(photoViewer2.V4.W0)) {
                                                new w51(i41.a(photoViewer2.I), ta3Var2).i(oo6.M0(2131743643, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.i9;
                                            if (an.g(photoViewer2.V4.X0)) {
                                                new w51(i41.a(photoViewer2.I), ta3Var2).i(oo6.M0(2131743643, null)).j();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            arrayList.add(textView3);
                        }
                        for (int i7 = 0; i7 < arrayList.size(); i7++) {
                            View view2 = (View) arrayList.get(i7);
                            if (i7 > 0) {
                                FrameLayout frameLayout = new FrameLayout(photoViewer.I);
                                hrd.h(fqd.X6, ta3Var, frameLayout);
                                i = -1;
                                LinearLayout.LayoutParams o = hyg.o(-1, 1);
                                o.height = 1;
                                M.r(frameLayout, o);
                            } else {
                                i = -1;
                            }
                            M.r(view2, hyg.o(i, -2));
                        }
                        J.b(R.drawable.msg_channel, oo6.M0(2131744701, null), new s30(J, M, (byte) 8), false);
                        if (!aee.h(i3).p()) {
                            J.b(R.drawable.msg_block2, oo6.M0(2131748965, null), new Runnable() { // from class: vp8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b4;
                                    ta3 ta3Var2 = ta3Var;
                                    int i42 = i3;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b52) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.i9;
                                            if (!aee.h(i42).p()) {
                                                new w09(photoViewer2.o4, 3, true).show();
                                                break;
                                            } else {
                                                new w51(photoViewer2.i0, ta3Var2).c(oo6.M0(2131754481, null)).j();
                                                wp7.w1(i42).o0(true);
                                                e eVar = photoViewer2.o4;
                                                if (eVar instanceof qx1) {
                                                    qx1 qx1Var = (qx1) eVar;
                                                    qx1Var.lb(photoViewer2.V4);
                                                    qx1Var.nb(photoViewer2.V4);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.i9;
                                            if (!aee.h(i42).p()) {
                                                new w09(photoViewer2.o4, 3, true).show();
                                                break;
                                            } else {
                                                new w51(photoViewer2.i0, ta3Var2).c(oo6.M0(2131754481, null)).j();
                                                wp7.w1(i42).o0(true);
                                                e eVar2 = photoViewer2.o4;
                                                if (eVar2 instanceof qx1) {
                                                    qx1 qx1Var2 = (qx1) eVar2;
                                                    qx1Var2.lb(photoViewer2.V4);
                                                    qx1Var2.nb(photoViewer2.V4);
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
                        if (J.A() <= 0) {
                        }
                    }
                }
                break;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.i9;
                hh7 hh7Var4 = photoViewer.V4;
                if (hh7Var4 != null && hh7Var4.N2(true)) {
                    jl2 jl2Var = photoViewer.N0;
                    hh7 hh7Var5 = photoViewer.V4;
                    LinearLayout linearLayout = jl2Var.b;
                    if (hh7Var5 != null && (message = hh7Var5.k) != null && message.media != null && hh7Var5.N2(true)) {
                        int i8 = hh7Var5.K1;
                        TLRPC.MessageMedia messageMedia = hh7Var5.k.media;
                        ArrayList X = cke.X(i8, messageMedia.document, messageMedia.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i9 = 0;
                        while (i9 < X.size()) {
                            zje zjeVar2 = (zje) X.get(i9);
                            bke a = zjeVar2.a();
                            Object[] objArr = new Object[i2];
                            objArr[0] = Integer.valueOf(zjeVar2.b());
                            String concat = oo6.a0(null, null, 2131746015, objArr).concat(zjeVar2.a ? " (" + oo6.M0(2131746014, null) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                zjeVar = zjeVar2;
                                spannableStringBuilder.append(an.j0(a.g.size, false, false));
                                spannableStringBuilder.append(oo6.M0(2131746018, null));
                            } else {
                                zjeVar = zjeVar2;
                                SpannableString spannableString = new SpannableString("s ");
                                gr2 gr2Var = new gr2(R.drawable.msg_mini_arrow_mediabold, 0);
                                gr2Var.w = 90.0f;
                                float M5 = an.M(1.0f);
                                gr2Var.r = f2;
                                gr2Var.s = M5;
                                gr2Var.K = 0.85f;
                                spannableString.setSpan(gr2Var, 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append(an.j0(a.g.size, false, false));
                            }
                            c8 c = t7.c(false, false, linearLayout, 0, concat, false, null);
                            c.setSubtext(spannableStringBuilder);
                            c.d(-328966, -328966);
                            c.b.setPadding(0, 0, 0, 0);
                            c.setOnClickListener(new b0(jl2Var, hh7Var5, zjeVar, b2));
                            c.setSelectorColor(268435455);
                            i9++;
                            f2 = 0.0f;
                            i2 = 1;
                        }
                        photoViewer.x0.b();
                        break;
                    }
                }
                n40 n40Var = photoViewer.J;
                if (n40Var != null && n40Var.getActionBarMenuOnItemClick() != null) {
                    photoViewer.J.getActionBarMenuOnItemClick().b(2);
                    photoViewer.s0.U(null, null);
                    break;
                }
                break;
            case 6:
                Drawable[] drawableArr7 = PhotoViewer.i9;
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
            case 7:
                Drawable[] drawableArr8 = PhotoViewer.i9;
                photoViewer.s0.p();
                photoViewer.B(false, false);
                Activity activity2 = photoViewer.H;
                if (activity2 instanceof LaunchActivity) {
                    ((LaunchActivity) activity2).v0(new a7b(), false, true);
                    break;
                }
                break;
            default:
                Drawable[] drawableArr9 = PhotoViewer.i9;
                Activity activity3 = photoViewer.H;
                if (activity3 != null) {
                    photoViewer.c4 = false;
                    photoViewer.b4 = (byte) 1;
                    if (photoViewer.a4 == -10) {
                        photoViewer.a4 = activity3.getRequestedOrientation();
                    }
                    int rotation = ((WindowManager) photoViewer.H.getSystemService("window")).getDefaultDisplay().getRotation();
                    Activity activity4 = photoViewer.H;
                    if (rotation == 3) {
                        activity4.setRequestedOrientation(8);
                    } else {
                        activity4.setRequestedOrientation(0);
                    }
                    photoViewer.u2(false, false);
                    break;
                }
                break;
        }
    }
}
