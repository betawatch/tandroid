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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ok8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ ok8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x01de, code lost:
    
        if (r3.startsWith("https://" + mk7.w1(r0.X).S2) == false) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:81:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x044b  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        fn8 fn8Var;
        float f;
        int i;
        TLRPC.Message message;
        vff vffVar;
        byte b = this.a;
        byte b2 = 24;
        byte b3 = 2;
        float f2 = 0.0f;
        final byte b4 = 0;
        final PhotoViewer photoViewer = this.b;
        int i2 = 1;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.m9;
                if (photoViewer.r6 == null) {
                    pk8 pk8Var = new pk8(photoViewer, (byte) 1);
                    if (photoViewer.M2) {
                        pk8Var.run();
                        break;
                    } else {
                        float stateOrientation = photoViewer.U2 - photoViewer.G1.b.getStateOrientation();
                        if (Math.abs(stateOrientation) > 180.0f) {
                            stateOrientation = stateOrientation < 0.0f ? stateOrientation + 360.0f : -(360.0f - stateOrientation);
                        }
                        photoViewer.K(stateOrientation, photoViewer.G1.b.getStateMirror(), pk8Var);
                        break;
                    }
                }
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.m9;
                if (photoViewer.w4 == 1) {
                    z53 z53Var = photoViewer.G1.b;
                    l53 l53Var = z53Var.K;
                    if (l53Var.a.isInProgress() || l53Var.h || z53Var.a.i0) {
                    }
                }
                photoViewer.e();
                photoViewer.p2(0);
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.m9;
                float f3 = -photoViewer.G1.b.getStateOrientation();
                if (Math.abs(f3) > 180.0f) {
                    f3 = f3 < 0.0f ? f3 + 360.0f : -(360.0f - f3);
                }
                photoViewer.K(f3, photoViewer.G1.b.getStateMirror(), new zj8(photoViewer, (byte) 1));
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.m9;
                if (!photoViewer.i2 && !photoViewer.L0()) {
                    photoViewer.W1();
                    break;
                }
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.m9;
                if (!photoViewer.L0() && (fn8Var = photoViewer.d) != null && fn8Var.d() != null && !photoViewer.d.d().isEmpty()) {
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
                dc7 dc7Var = photoViewer.V4;
                if (dc7Var == null || !dc7Var.E4()) {
                    if (photoViewer.J.y0.a()) {
                        photoViewer.J2();
                        photoViewer.s0.V(null, null);
                        break;
                    }
                } else {
                    dc7 dc7Var2 = photoViewer.V4;
                    if (dc7Var2 != null && dc7Var2.E4() && photoViewer.s0.getAlpha() > 0.5f) {
                        final int i3 = photoViewer.V4.K1;
                        final y73 y73Var = new y73();
                        h16 J = h16.J(photoViewer.i0, y73Var, photoViewer.s0, true);
                        J.d0(0.0f, -nm.M(46.0f));
                        J.Y(5);
                        dc7 dc7Var3 = photoViewer.V4;
                        if (dc7Var3.W0 == null && dc7Var3.X0 == null) {
                            String str = dc7Var3.T0;
                            if (str != null) {
                                break;
                            }
                            if (!t9f.h(i3).p() && !mk7.w1(photoViewer.X).R3() && !photoViewer.V4.b1) {
                                J.b(R.drawable.msg_block2, fj6.M0(2131748965, null), new Runnable() { // from class: ek8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        y73 y73Var2 = y73Var;
                                        int i4 = i3;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b5) {
                                            case 0:
                                                Drawable[] drawableArr8 = PhotoViewer.m9;
                                                if (!t9f.h(i4).p()) {
                                                    new dv8(photoViewer2.o4, 3, true).show();
                                                    break;
                                                } else {
                                                    new v41(photoViewer2.i0, y73Var2).c(fj6.M0(2131754481, null)).j();
                                                    mk7.w1(i4).o0(true);
                                                    e eVar = photoViewer2.o4;
                                                    if (eVar instanceof yv1) {
                                                        yv1 yv1Var = (yv1) eVar;
                                                        yv1Var.lb(photoViewer2.V4);
                                                        yv1Var.nb(photoViewer2.V4);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                Drawable[] drawableArr9 = PhotoViewer.m9;
                                                if (!t9f.h(i4).p()) {
                                                    new dv8(photoViewer2.o4, 3, true).show();
                                                    break;
                                                } else {
                                                    new v41(photoViewer2.i0, y73Var2).c(fj6.M0(2131754481, null)).j();
                                                    mk7.w1(i4).o0(true);
                                                    e eVar2 = photoViewer2.o4;
                                                    if (eVar2 instanceof yv1) {
                                                        yv1 yv1Var2 = (yv1) eVar2;
                                                        yv1Var2.lb(photoViewer2.V4);
                                                        yv1Var2.nb(photoViewer2.V4);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (photoViewer.V4.b1) {
                                J.b(R.drawable.msg_info, fj6.M0(2131754939, null), new oc8(photoViewer, y73Var, (byte) 9), false);
                                if ((photoViewer.o4 instanceof yv1) && !mk7.w1(i3).R3()) {
                                    J.k();
                                    final byte b5 = 1;
                                    J.b(R.drawable.msg_cancel, fj6.M0(2131745851, null), new Runnable() { // from class: ek8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b52 = b5;
                                            y73 y73Var2 = y73Var;
                                            int i4 = i3;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b52) {
                                                case 0:
                                                    Drawable[] drawableArr8 = PhotoViewer.m9;
                                                    if (!t9f.h(i4).p()) {
                                                        new dv8(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new v41(photoViewer2.i0, y73Var2).c(fj6.M0(2131754481, null)).j();
                                                        mk7.w1(i4).o0(true);
                                                        e eVar = photoViewer2.o4;
                                                        if (eVar instanceof yv1) {
                                                            yv1 yv1Var = (yv1) eVar;
                                                            yv1Var.lb(photoViewer2.V4);
                                                            yv1Var.nb(photoViewer2.V4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr9 = PhotoViewer.m9;
                                                    if (!t9f.h(i4).p()) {
                                                        new dv8(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new v41(photoViewer2.i0, y73Var2).c(fj6.M0(2131754481, null)).j();
                                                        mk7.w1(i4).o0(true);
                                                        e eVar2 = photoViewer2.o4;
                                                        if (eVar2 instanceof yv1) {
                                                            yv1 yv1Var2 = (yv1) eVar2;
                                                            yv1Var2.lb(photoViewer2.V4);
                                                            yv1Var2.nb(photoViewer2.V4);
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
                        h16 M = J.M();
                        a8 a8Var = new a8(0, y73Var, photoViewer.I, true, false);
                        a8Var.setItemHeight(44);
                        a8Var.k(fj6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                        a8Var.getTextView().setPadding(fj6.a0 ? 0 : nm.M(40.0f), 0, fj6.a0 ? nm.M(40.0f) : 0, 0);
                        a8Var.setOnClickListener(new vo1(J, b3));
                        M.r(a8Var, euh.o(-1, -2));
                        M.r(new j8(photoViewer.I, y73Var), euh.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str2 = photoViewer.V4.T0;
                        if (str2 != null) {
                            f = 300.0f;
                            if (!TextUtils.equals(nm.L0(str2, false), mk7.w1(photoViewer.X).S2)) {
                                TextView textView = new TextView(photoViewer.I);
                                ane.X(textView, yle.Rc, y73Var);
                                textView.setTextSize(1, 14.0f);
                                textView.setPadding(nm.M(18.0f), nm.M(10.0f), nm.M(18.0f), nm.M(10.0f));
                                textView.setMaxWidth(nm.M(300.0f));
                                Uri parse = Uri.parse(photoViewer.V4.T0);
                                textView.setText(f21.x(parse, null, null, f21.a(parse.getHost()), null));
                                int i4 = yle.C5;
                                qw9 W = yle.W(photoViewer.z0(i4), 0, photoViewer.V4.X0 == null ? 6 : 0);
                                wme M2 = ane.M(i4);
                                textView.setBackground(W);
                                ane.j(textView, W, null, M2, y73Var);
                                textView.setOnClickListener(new wy5(photoViewer, J, b2));
                                textView.setOnLongClickListener(new u0(photoViewer, y73Var, (byte) 7));
                                arrayList.add(textView);
                            }
                        } else {
                            f = 300.0f;
                        }
                        if (photoViewer.V4.W0 != null) {
                            TextView textView2 = new TextView(photoViewer.I);
                            ane.X(textView2, yle.y8, y73Var);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setPadding(nm.M(18.0f), nm.M(10.0f), nm.M(18.0f), nm.M(10.0f));
                            textView2.setMaxWidth(nm.M(f));
                            textView2.setText(photoViewer.V4.W0);
                            int i5 = yle.C5;
                            qw9 W2 = yle.W(photoViewer.z0(i5), 0, photoViewer.V4.X0 == null ? 6 : 0);
                            wme M3 = ane.M(i5);
                            textView2.setBackground(W2);
                            ane.j(textView2, W2, null, M3, y73Var);
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: dk8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b4;
                                    y73 y73Var2 = y73Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr8 = PhotoViewer.m9;
                                            if (nm.g(photoViewer2.V4.W0)) {
                                                new v41(i31.a(photoViewer2.I), y73Var2).i(fj6.M0(2131743609, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr9 = PhotoViewer.m9;
                                            if (nm.g(photoViewer2.V4.X0)) {
                                                new v41(i31.a(photoViewer2.I), y73Var2).i(fj6.M0(2131743609, null)).j();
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
                            ane.X(textView3, yle.y8, y73Var);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setPadding(nm.M(18.0f), nm.M(10.0f), nm.M(18.0f), nm.M(10.0f));
                            textView3.setMaxWidth(nm.M(f));
                            textView3.setText(photoViewer.V4.X0);
                            int i6 = yle.C5;
                            qw9 W3 = yle.W(photoViewer.z0(i6), 0, 6);
                            wme M4 = ane.M(i6);
                            textView3.setBackground(W3);
                            ane.j(textView3, W3, null, M4, y73Var);
                            final byte b6 = 1;
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: dk8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b62 = b6;
                                    y73 y73Var2 = y73Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b62) {
                                        case 0:
                                            Drawable[] drawableArr8 = PhotoViewer.m9;
                                            if (nm.g(photoViewer2.V4.W0)) {
                                                new v41(i31.a(photoViewer2.I), y73Var2).i(fj6.M0(2131743609, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr9 = PhotoViewer.m9;
                                            if (nm.g(photoViewer2.V4.X0)) {
                                                new v41(i31.a(photoViewer2.I), y73Var2).i(fj6.M0(2131743609, null)).j();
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
                                ane.h(yle.X6, y73Var, frameLayout);
                                i = -1;
                                LinearLayout.LayoutParams o = euh.o(-1, 1);
                                o.height = 1;
                                M.r(frameLayout, o);
                            } else {
                                i = -1;
                            }
                            M.r(view2, euh.o(i, -2));
                        }
                        J.b(R.drawable.msg_channel, fj6.M0(2131744668, null), new d30(J, M, (byte) 8), false);
                        if (!t9f.h(i3).p()) {
                            J.b(R.drawable.msg_block2, fj6.M0(2131748965, null), new Runnable() { // from class: ek8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b4;
                                    y73 y73Var2 = y73Var;
                                    int i42 = i3;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b52) {
                                        case 0:
                                            Drawable[] drawableArr8 = PhotoViewer.m9;
                                            if (!t9f.h(i42).p()) {
                                                new dv8(photoViewer2.o4, 3, true).show();
                                                break;
                                            } else {
                                                new v41(photoViewer2.i0, y73Var2).c(fj6.M0(2131754481, null)).j();
                                                mk7.w1(i42).o0(true);
                                                e eVar = photoViewer2.o4;
                                                if (eVar instanceof yv1) {
                                                    yv1 yv1Var = (yv1) eVar;
                                                    yv1Var.lb(photoViewer2.V4);
                                                    yv1Var.nb(photoViewer2.V4);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr9 = PhotoViewer.m9;
                                            if (!t9f.h(i42).p()) {
                                                new dv8(photoViewer2.o4, 3, true).show();
                                                break;
                                            } else {
                                                new v41(photoViewer2.i0, y73Var2).c(fj6.M0(2131754481, null)).j();
                                                mk7.w1(i42).o0(true);
                                                e eVar2 = photoViewer2.o4;
                                                if (eVar2 instanceof yv1) {
                                                    yv1 yv1Var2 = (yv1) eVar2;
                                                    yv1Var2.lb(photoViewer2.V4);
                                                    yv1Var2.nb(photoViewer2.V4);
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
            case 7:
                Drawable[] drawableArr8 = PhotoViewer.m9;
                dc7 dc7Var4 = photoViewer.V4;
                if (dc7Var4 != null && dc7Var4.P2(true)) {
                    yi2 yi2Var = photoViewer.N0;
                    dc7 dc7Var5 = photoViewer.V4;
                    LinearLayout linearLayout = yi2Var.b;
                    if (dc7Var5 != null && (message = dc7Var5.k) != null && message.media != null && dc7Var5.P2(true)) {
                        int i8 = dc7Var5.K1;
                        TLRPC.MessageMedia messageMedia = dc7Var5.k.media;
                        ArrayList X = yff.X(i8, messageMedia.document, messageMedia.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i9 = 0;
                        while (i9 < X.size()) {
                            vff vffVar2 = (vff) X.get(i9);
                            xff a = vffVar2.a();
                            Object[] objArr = new Object[i2];
                            objArr[0] = Integer.valueOf(vffVar2.b());
                            String concat = fj6.a0(null, null, 2131745982, objArr).concat(vffVar2.a ? " (" + fj6.M0(2131745981, null) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                vffVar = vffVar2;
                                spannableStringBuilder.append(nm.j0(a.g.size, false, false));
                                spannableStringBuilder.append(fj6.M0(2131745985, null));
                            } else {
                                vffVar = vffVar2;
                                SpannableString spannableString = new SpannableString("s ");
                                to2 to2Var = new to2(R.drawable.msg_mini_arrow_mediabold, 0);
                                to2Var.w = 90.0f;
                                float M5 = nm.M(1.0f);
                                to2Var.r = f2;
                                to2Var.s = M5;
                                to2Var.K = 0.85f;
                                spannableString.setSpan(to2Var, 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append(nm.j0(a.g.size, false, false));
                            }
                            a8 c = r7.c(false, false, linearLayout, 0, concat, false, null);
                            c.setSubtext(spannableStringBuilder);
                            c.d(-328966, -328966);
                            c.b.setPadding(0, 0, 0, 0);
                            c.setOnClickListener(new b0(yi2Var, dc7Var5, vffVar, b2));
                            c.setSelectorColor(268435455);
                            i9++;
                            f2 = 0.0f;
                            i2 = 1;
                        }
                        photoViewer.x0.b();
                        break;
                    }
                }
                y30 y30Var = photoViewer.J;
                if (y30Var != null && y30Var.getActionBarMenuOnItemClick() != null) {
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
                    ((LaunchActivity) activity2).v0(new sya(), false, true);
                    break;
                }
                break;
        }
    }
}
