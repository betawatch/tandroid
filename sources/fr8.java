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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fr8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ fr8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0213, code lost:
    
        if (r5.startsWith("https://" + kq7.w1(r0.X).S2) == false) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x043a  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        yt8 yt8Var;
        int i;
        TLRPC.Message message;
        ole oleVar;
        byte b = this.a;
        byte b2 = 24;
        float f = 0.0f;
        byte b3 = 2;
        final byte b4 = 0;
        final PhotoViewer photoViewer = this.b;
        int i2 = 1;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                float f2 = -photoViewer.G1.b.getStateOrientation();
                if (Math.abs(f2) > 180.0f) {
                    f2 = f2 < 0.0f ? f2 + 360.0f : -(360.0f - f2);
                }
                photoViewer.K(f2, photoViewer.G1.b.getStateMirror(), new qq8(photoViewer, (byte) 27));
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
                if (!photoViewer.L0() && (yt8Var = photoViewer.d) != null && yt8Var.d() != null && !photoViewer.d.d().isEmpty()) {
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
                vh7 vh7Var = photoViewer.V4;
                if (vh7Var == null || !vh7Var.C4()) {
                    if (photoViewer.J.y0.a()) {
                        photoViewer.s0.U(null, null);
                        break;
                    }
                } else {
                    vh7 vh7Var2 = photoViewer.V4;
                    if (vh7Var2 != null && vh7Var2.C4() && photoViewer.s0.getAlpha() > 0.5f) {
                        final int i3 = photoViewer.V4.K1;
                        final ua3 ua3Var = new ua3();
                        y66 J = y66.J(photoViewer.i0, ua3Var, photoViewer.s0, true);
                        J.d0(0.0f, -an.M(46.0f));
                        J.Y(5);
                        vh7 vh7Var3 = photoViewer.V4;
                        byte b5 = 7;
                        if (vh7Var3.W0 == null && vh7Var3.X0 == null) {
                            String str = vh7Var3.T0;
                            if (str != null) {
                                break;
                            }
                            if (!mfe.h(i3).p() && !kq7.w1(photoViewer.X).T3() && !photoViewer.V4.b1) {
                                J.b(R.drawable.msg_block2, qo6.M0(2131748965, null), new Runnable() { // from class: vq8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b4;
                                        ua3 ua3Var2 = ua3Var;
                                        int i4 = i3;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b6) {
                                            case 0:
                                                Drawable[] drawableArr6 = PhotoViewer.i9;
                                                if (!mfe.h(i4).p()) {
                                                    new w19(photoViewer2.o4, 3, true).show();
                                                    break;
                                                } else {
                                                    new x51(photoViewer2.i0, ua3Var2).c(qo6.M0(2131754481, null)).j();
                                                    kq7.w1(i4).o0(true);
                                                    e eVar = photoViewer2.o4;
                                                    if (eVar instanceof rx1) {
                                                        rx1 rx1Var = (rx1) eVar;
                                                        rx1Var.lb(photoViewer2.V4);
                                                        rx1Var.nb(photoViewer2.V4);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                Drawable[] drawableArr7 = PhotoViewer.i9;
                                                if (!mfe.h(i4).p()) {
                                                    new w19(photoViewer2.o4, 3, true).show();
                                                    break;
                                                } else {
                                                    new x51(photoViewer2.i0, ua3Var2).c(qo6.M0(2131754481, null)).j();
                                                    kq7.w1(i4).o0(true);
                                                    e eVar2 = photoViewer2.o4;
                                                    if (eVar2 instanceof rx1) {
                                                        rx1 rx1Var2 = (rx1) eVar2;
                                                        rx1Var2.lb(photoViewer2.V4);
                                                        rx1Var2.nb(photoViewer2.V4);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (photoViewer.V4.b1) {
                                J.b(R.drawable.msg_info, qo6.M0(2131754939, null), new wi8(photoViewer, ua3Var, (byte) 7), false);
                                if ((photoViewer.o4 instanceof rx1) && !kq7.w1(i3).T3()) {
                                    J.k();
                                    final byte b6 = 1;
                                    J.b(R.drawable.msg_cancel, qo6.M0(2131745884, null), new Runnable() { // from class: vq8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b62 = b6;
                                            ua3 ua3Var2 = ua3Var;
                                            int i4 = i3;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b62) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.i9;
                                                    if (!mfe.h(i4).p()) {
                                                        new w19(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new x51(photoViewer2.i0, ua3Var2).c(qo6.M0(2131754481, null)).j();
                                                        kq7.w1(i4).o0(true);
                                                        e eVar = photoViewer2.o4;
                                                        if (eVar instanceof rx1) {
                                                            rx1 rx1Var = (rx1) eVar;
                                                            rx1Var.lb(photoViewer2.V4);
                                                            rx1Var.nb(photoViewer2.V4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.i9;
                                                    if (!mfe.h(i4).p()) {
                                                        new w19(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new x51(photoViewer2.i0, ua3Var2).c(qo6.M0(2131754481, null)).j();
                                                        kq7.w1(i4).o0(true);
                                                        e eVar2 = photoViewer2.o4;
                                                        if (eVar2 instanceof rx1) {
                                                            rx1 rx1Var2 = (rx1) eVar2;
                                                            rx1Var2.lb(photoViewer2.V4);
                                                            rx1Var2.nb(photoViewer2.V4);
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
                        y66 M = J.M();
                        c8 c8Var = new c8(0, ua3Var, photoViewer.I, true, false);
                        c8Var.setItemHeight(44);
                        c8Var.k(qo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                        c8Var.getTextView().setPadding(qo6.a0 ? 0 : an.M(40.0f), 0, qo6.a0 ? an.M(40.0f) : 0, 0);
                        c8Var.setOnClickListener(new dq1(J, b3));
                        M.r(c8Var, tzg.o(-1, -2));
                        M.r(new l8(photoViewer.I, ua3Var), tzg.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str2 = photoViewer.V4.T0;
                        if (str2 != null && !TextUtils.equals(an.L0(str2, false), kq7.w1(photoViewer.X).S2)) {
                            TextView textView = new TextView(photoViewer.I);
                            qsd.X(textView, ord.Rc, ua3Var);
                            textView.setTextSize(1, 14.0f);
                            textView.setPadding(an.M(18.0f), an.M(10.0f), an.M(18.0f), an.M(10.0f));
                            textView.setMaxWidth(an.M(300.0f));
                            Uri parse = Uri.parse(photoViewer.V4.T0);
                            textView.setText(g31.x(parse, null, null, g31.a(parse.getHost()), null));
                            int i4 = ord.C5;
                            e4a W = ord.W(photoViewer.z0(i4), 0, photoViewer.V4.X0 == null ? 6 : 0);
                            msd M2 = qsd.M(i4);
                            textView.setBackground(W);
                            qsd.j(textView, W, null, M2, ua3Var);
                            textView.setOnClickListener(new j46(photoViewer, J, b2));
                            textView.setOnLongClickListener(new u0(photoViewer, ua3Var, b5));
                            arrayList.add(textView);
                        }
                        if (photoViewer.V4.W0 != null) {
                            TextView textView2 = new TextView(photoViewer.I);
                            qsd.X(textView2, ord.y8, ua3Var);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setPadding(an.M(18.0f), an.M(10.0f), an.M(18.0f), an.M(10.0f));
                            textView2.setMaxWidth(an.M(300.0f));
                            textView2.setText(photoViewer.V4.W0);
                            int i5 = ord.C5;
                            e4a W2 = ord.W(photoViewer.z0(i5), 0, photoViewer.V4.X0 == null ? 6 : 0);
                            msd M3 = qsd.M(i5);
                            textView2.setBackground(W2);
                            qsd.j(textView2, W2, null, M3, ua3Var);
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: uq8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b7 = b4;
                                    ua3 ua3Var2 = ua3Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b7) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.i9;
                                            if (an.g(photoViewer2.V4.W0)) {
                                                new x51(j41.a(photoViewer2.I), ua3Var2).i(qo6.M0(2131743643, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.i9;
                                            if (an.g(photoViewer2.V4.X0)) {
                                                new x51(j41.a(photoViewer2.I), ua3Var2).i(qo6.M0(2131743643, null)).j();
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
                            qsd.X(textView3, ord.y8, ua3Var);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setPadding(an.M(18.0f), an.M(10.0f), an.M(18.0f), an.M(10.0f));
                            textView3.setMaxWidth(an.M(300.0f));
                            textView3.setText(photoViewer.V4.X0);
                            int i6 = ord.C5;
                            e4a W3 = ord.W(photoViewer.z0(i6), 0, 6);
                            msd M4 = qsd.M(i6);
                            textView3.setBackground(W3);
                            qsd.j(textView3, W3, null, M4, ua3Var);
                            final byte b7 = 1;
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: uq8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b72 = b7;
                                    ua3 ua3Var2 = ua3Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b72) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.i9;
                                            if (an.g(photoViewer2.V4.W0)) {
                                                new x51(j41.a(photoViewer2.I), ua3Var2).i(qo6.M0(2131743643, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.i9;
                                            if (an.g(photoViewer2.V4.X0)) {
                                                new x51(j41.a(photoViewer2.I), ua3Var2).i(qo6.M0(2131743643, null)).j();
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
                                qsd.h(ord.X6, ua3Var, frameLayout);
                                i = -1;
                                LinearLayout.LayoutParams o = tzg.o(-1, 1);
                                o.height = 1;
                                M.r(frameLayout, o);
                            } else {
                                i = -1;
                            }
                            M.r(view2, tzg.o(i, -2));
                        }
                        J.b(R.drawable.msg_channel, qo6.M0(2131744701, null), new s30(J, M, (byte) 8), false);
                        if (!mfe.h(i3).p()) {
                            J.b(R.drawable.msg_block2, qo6.M0(2131748965, null), new Runnable() { // from class: vq8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b4;
                                    ua3 ua3Var2 = ua3Var;
                                    int i42 = i3;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b62) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.i9;
                                            if (!mfe.h(i42).p()) {
                                                new w19(photoViewer2.o4, 3, true).show();
                                                break;
                                            } else {
                                                new x51(photoViewer2.i0, ua3Var2).c(qo6.M0(2131754481, null)).j();
                                                kq7.w1(i42).o0(true);
                                                e eVar = photoViewer2.o4;
                                                if (eVar instanceof rx1) {
                                                    rx1 rx1Var = (rx1) eVar;
                                                    rx1Var.lb(photoViewer2.V4);
                                                    rx1Var.nb(photoViewer2.V4);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.i9;
                                            if (!mfe.h(i42).p()) {
                                                new w19(photoViewer2.o4, 3, true).show();
                                                break;
                                            } else {
                                                new x51(photoViewer2.i0, ua3Var2).c(qo6.M0(2131754481, null)).j();
                                                kq7.w1(i42).o0(true);
                                                e eVar2 = photoViewer2.o4;
                                                if (eVar2 instanceof rx1) {
                                                    rx1 rx1Var2 = (rx1) eVar2;
                                                    rx1Var2.lb(photoViewer2.V4);
                                                    rx1Var2.nb(photoViewer2.V4);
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
                vh7 vh7Var4 = photoViewer.V4;
                if (vh7Var4 != null && vh7Var4.N2(true)) {
                    kl2 kl2Var = photoViewer.N0;
                    vh7 vh7Var5 = photoViewer.V4;
                    LinearLayout linearLayout = kl2Var.b;
                    if (vh7Var5 != null && (message = vh7Var5.k) != null && message.media != null && vh7Var5.N2(true)) {
                        int i8 = vh7Var5.K1;
                        TLRPC.MessageMedia messageMedia = vh7Var5.k.media;
                        ArrayList X = rle.X(i8, messageMedia.document, messageMedia.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i9 = 0;
                        while (i9 < X.size()) {
                            ole oleVar2 = (ole) X.get(i9);
                            qle a = oleVar2.a();
                            Object[] objArr = new Object[i2];
                            objArr[0] = Integer.valueOf(oleVar2.b());
                            String concat = qo6.a0(null, null, 2131746015, objArr).concat(oleVar2.a ? " (" + qo6.M0(2131746014, null) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                oleVar = oleVar2;
                                spannableStringBuilder.append(an.j0(a.g.size, false, false));
                                spannableStringBuilder.append(qo6.M0(2131746018, null));
                            } else {
                                oleVar = oleVar2;
                                SpannableString spannableString = new SpannableString("s ");
                                hr2 hr2Var = new hr2(R.drawable.msg_mini_arrow_mediabold, 0);
                                hr2Var.w = 90.0f;
                                float M5 = an.M(1.0f);
                                hr2Var.r = f;
                                hr2Var.s = M5;
                                hr2Var.K = 0.85f;
                                spannableString.setSpan(hr2Var, 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append(an.j0(a.g.size, false, false));
                            }
                            c8 c = t7.c(false, false, linearLayout, 0, concat, false, null);
                            c.setSubtext(spannableStringBuilder);
                            c.d(-328966, -328966);
                            c.b.setPadding(0, 0, 0, 0);
                            c.setOnClickListener(new b0(kl2Var, vh7Var5, oleVar, b2));
                            c.setSelectorColor(268435455);
                            i9++;
                            f = 0.0f;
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
                    ((LaunchActivity) activity2).v0(new z7b(), false, true);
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
