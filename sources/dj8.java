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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ dj8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0212, code lost:
    
        if (r5.startsWith("https://" + lj7.s1(r0.U).P2) == false) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x043d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        xl8 xl8Var;
        float f;
        int i;
        TLRPC.Message message;
        qpc qpcVar;
        byte b = this.a;
        byte b2 = 24;
        float f2 = 0.0f;
        byte b3 = 2;
        final byte b4 = 0;
        final PhotoViewer photoViewer = this.b;
        int i2 = 1;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                float f3 = -photoViewer.D1.b.getStateOrientation();
                if (Math.abs(f3) > 180.0f) {
                    f3 = f3 < 0.0f ? f3 + 360.0f : -(360.0f - f3);
                }
                photoViewer.L(f3, photoViewer.D1.b.getStateMirror(), new oi8(photoViewer, (byte) 27));
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                if (!photoViewer.f2 && !photoViewer.K0()) {
                    photoViewer.V1();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.f9;
                if (!photoViewer.K0() && (xl8Var = photoViewer.d) != null && xl8Var.d() != null && !photoViewer.d.d().isEmpty()) {
                    photoViewer.A2(!photoViewer.L, true);
                    break;
                }
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.f9;
                photoViewer.Y0(true);
                photoViewer.v(0, true);
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.f9;
                ab7 ab7Var = photoViewer.S4;
                if (ab7Var == null || !ab7Var.s4()) {
                    if (photoViewer.G.v0.a()) {
                        photoViewer.p0.U(null, null);
                        break;
                    }
                } else {
                    ab7 ab7Var2 = photoViewer.S4;
                    if (ab7Var2 != null && ab7Var2.s4() && photoViewer.p0.getAlpha() > 0.5f) {
                        final int i3 = photoViewer.S4.K1;
                        final s83 s83Var = new s83();
                        s06 J = s06.J(photoViewer.f0, s83Var, photoViewer.p0, true);
                        J.d0(0.0f, -bm.M(46.0f));
                        J.Y(5);
                        ab7 ab7Var3 = photoViewer.S4;
                        if (ab7Var3.W0 == null && ab7Var3.X0 == null) {
                            String str = ab7Var3.T0;
                            if (str != null) {
                                break;
                            }
                            if (!dlc.h(i3).p() && !lj7.s1(photoViewer.U).N3() && !photoViewer.S4.b1) {
                                J.b(R.drawable.msg_block2, hi6.M0(2131749044, null), new Runnable() { // from class: ti8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        s83 s83Var2 = s83Var;
                                        int i4 = i3;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b5) {
                                            case 0:
                                                Drawable[] drawableArr6 = PhotoViewer.f9;
                                                if (!dlc.h(i4).p()) {
                                                    new rt8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new m41(photoViewer2.f0, s83Var2).c(hi6.M0(2131754481, null)).j();
                                                    lj7.s1(i4).n0(true);
                                                    e eVar = photoViewer2.l4;
                                                    if (eVar instanceof gw1) {
                                                        gw1 gw1Var = (gw1) eVar;
                                                        gw1Var.Xa(photoViewer2.S4);
                                                        gw1Var.Za(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                Drawable[] drawableArr7 = PhotoViewer.f9;
                                                if (!dlc.h(i4).p()) {
                                                    new rt8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new m41(photoViewer2.f0, s83Var2).c(hi6.M0(2131754481, null)).j();
                                                    lj7.s1(i4).n0(true);
                                                    e eVar2 = photoViewer2.l4;
                                                    if (eVar2 instanceof gw1) {
                                                        gw1 gw1Var2 = (gw1) eVar2;
                                                        gw1Var2.Xa(photoViewer2.S4);
                                                        gw1Var2.Za(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (photoViewer.S4.b1) {
                                J.b(R.drawable.msg_info, hi6.M0(2131754939, null), new g28(photoViewer, s83Var, (byte) 22), false);
                                if ((photoViewer.l4 instanceof gw1) && !lj7.s1(i3).N3()) {
                                    J.k();
                                    final byte b5 = 1;
                                    J.b(R.drawable.msg_cancel, hi6.M0(2131745962, null), new Runnable() { // from class: ti8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b52 = b5;
                                            s83 s83Var2 = s83Var;
                                            int i4 = i3;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b52) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.f9;
                                                    if (!dlc.h(i4).p()) {
                                                        new rt8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new m41(photoViewer2.f0, s83Var2).c(hi6.M0(2131754481, null)).j();
                                                        lj7.s1(i4).n0(true);
                                                        e eVar = photoViewer2.l4;
                                                        if (eVar instanceof gw1) {
                                                            gw1 gw1Var = (gw1) eVar;
                                                            gw1Var.Xa(photoViewer2.S4);
                                                            gw1Var.Za(photoViewer2.S4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.f9;
                                                    if (!dlc.h(i4).p()) {
                                                        new rt8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new m41(photoViewer2.f0, s83Var2).c(hi6.M0(2131754481, null)).j();
                                                        lj7.s1(i4).n0(true);
                                                        e eVar2 = photoViewer2.l4;
                                                        if (eVar2 instanceof gw1) {
                                                            gw1 gw1Var2 = (gw1) eVar2;
                                                            gw1Var2.Xa(photoViewer2.S4);
                                                            gw1Var2.Za(photoViewer2.S4);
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
                        s06 M = J.M();
                        c8 c8Var = new c8(0, s83Var, photoViewer.F, true, false);
                        c8Var.setItemHeight(44);
                        c8Var.k(hi6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                        c8Var.getTextView().setPadding(hi6.a0 ? 0 : bm.M(40.0f), 0, hi6.a0 ? bm.M(40.0f) : 0, 0);
                        c8Var.setOnClickListener(new qo1(J, b3));
                        M.r(c8Var, h3f.o(-1, -2));
                        M.r(new l8(photoViewer.F, s83Var), h3f.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str2 = photoViewer.S4.T0;
                        if (str2 != null) {
                            f = 300.0f;
                            if (!TextUtils.equals(bm.K0(str2, false), lj7.s1(photoViewer.U).P2)) {
                                TextView textView = new TextView(photoViewer.F);
                                ezb.X(textView, cyb.Rc, s83Var);
                                textView.setTextSize(1, 14.0f);
                                textView.setPadding(bm.M(18.0f), bm.M(10.0f), bm.M(18.0f), bm.M(10.0f));
                                textView.setMaxWidth(bm.M(300.0f));
                                Uri parse = Uri.parse(photoViewer.S4.T0);
                                textView.setText(v11.x(parse, null, null, v11.a(parse.getHost()), null));
                                int i4 = cyb.C5;
                                wv9 V = cyb.V(photoViewer.y0(i4), 0, photoViewer.S4.X0 == null ? 6 : 0);
                                azb M2 = ezb.M(i4);
                                textView.setBackground(V);
                                ezb.j(textView, V, null, M2, s83Var);
                                textView.setOnClickListener(new ey5(photoViewer, J, b2));
                                textView.setOnLongClickListener(new v0(photoViewer, s83Var, (byte) 7));
                                arrayList.add(textView);
                            }
                        } else {
                            f = 300.0f;
                        }
                        if (photoViewer.S4.W0 != null) {
                            TextView textView2 = new TextView(photoViewer.F);
                            ezb.X(textView2, cyb.y8, s83Var);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setPadding(bm.M(18.0f), bm.M(10.0f), bm.M(18.0f), bm.M(10.0f));
                            textView2.setMaxWidth(bm.M(f));
                            textView2.setText(photoViewer.S4.W0);
                            int i5 = cyb.C5;
                            wv9 V2 = cyb.V(photoViewer.y0(i5), 0, photoViewer.S4.X0 == null ? 6 : 0);
                            azb M3 = ezb.M(i5);
                            textView2.setBackground(V2);
                            ezb.j(textView2, V2, null, M3, s83Var);
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: si8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b4;
                                    s83 s83Var2 = s83Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.f9;
                                            if (bm.g(photoViewer2.S4.W0)) {
                                                new m41(x21.a(photoViewer2.F), s83Var2).i(hi6.M0(2131743750, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.f9;
                                            if (bm.g(photoViewer2.S4.X0)) {
                                                new m41(x21.a(photoViewer2.F), s83Var2).i(hi6.M0(2131743750, null)).j();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            arrayList.add(textView2);
                        }
                        if (photoViewer.S4.X0 != null) {
                            TextView textView3 = new TextView(photoViewer.F);
                            ezb.X(textView3, cyb.y8, s83Var);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setPadding(bm.M(18.0f), bm.M(10.0f), bm.M(18.0f), bm.M(10.0f));
                            textView3.setMaxWidth(bm.M(f));
                            textView3.setText(photoViewer.S4.X0);
                            int i6 = cyb.C5;
                            wv9 V3 = cyb.V(photoViewer.y0(i6), 0, 6);
                            azb M4 = ezb.M(i6);
                            textView3.setBackground(V3);
                            ezb.j(textView3, V3, null, M4, s83Var);
                            final byte b6 = 1;
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: si8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b62 = b6;
                                    s83 s83Var2 = s83Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b62) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.f9;
                                            if (bm.g(photoViewer2.S4.W0)) {
                                                new m41(x21.a(photoViewer2.F), s83Var2).i(hi6.M0(2131743750, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.f9;
                                            if (bm.g(photoViewer2.S4.X0)) {
                                                new m41(x21.a(photoViewer2.F), s83Var2).i(hi6.M0(2131743750, null)).j();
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
                                FrameLayout frameLayout = new FrameLayout(photoViewer.F);
                                ezb.h(cyb.X6, s83Var, frameLayout);
                                i = -1;
                                LinearLayout.LayoutParams o = h3f.o(-1, 1);
                                o.height = 1;
                                M.r(frameLayout, o);
                            } else {
                                i = -1;
                            }
                            M.r(view2, h3f.o(i, -2));
                        }
                        J.b(R.drawable.msg_channel, hi6.M0(2131744808, null), new j20(J, M, (byte) 8), false);
                        if (!dlc.h(i3).p()) {
                            J.b(R.drawable.msg_block2, hi6.M0(2131749044, null), new Runnable() { // from class: ti8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b4;
                                    s83 s83Var2 = s83Var;
                                    int i42 = i3;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b52) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.f9;
                                            if (!dlc.h(i42).p()) {
                                                new rt8(photoViewer2.l4, 3, true).show();
                                                break;
                                            } else {
                                                new m41(photoViewer2.f0, s83Var2).c(hi6.M0(2131754481, null)).j();
                                                lj7.s1(i42).n0(true);
                                                e eVar = photoViewer2.l4;
                                                if (eVar instanceof gw1) {
                                                    gw1 gw1Var = (gw1) eVar;
                                                    gw1Var.Xa(photoViewer2.S4);
                                                    gw1Var.Za(photoViewer2.S4);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.f9;
                                            if (!dlc.h(i42).p()) {
                                                new rt8(photoViewer2.l4, 3, true).show();
                                                break;
                                            } else {
                                                new m41(photoViewer2.f0, s83Var2).c(hi6.M0(2131754481, null)).j();
                                                lj7.s1(i42).n0(true);
                                                e eVar2 = photoViewer2.l4;
                                                if (eVar2 instanceof gw1) {
                                                    gw1 gw1Var2 = (gw1) eVar2;
                                                    gw1Var2.Xa(photoViewer2.S4);
                                                    gw1Var2.Za(photoViewer2.S4);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, false);
                        }
                        if (photoViewer.S4.b1) {
                        }
                        if (J.A() <= 0) {
                        }
                    }
                }
                break;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.f9;
                ab7 ab7Var4 = photoViewer.S4;
                if (ab7Var4 != null && ab7Var4.F2(true)) {
                    nj2 nj2Var = photoViewer.K0;
                    ab7 ab7Var5 = photoViewer.S4;
                    LinearLayout linearLayout = nj2Var.b;
                    if (ab7Var5 != null && (message = ab7Var5.k) != null && message.media != null && ab7Var5.F2(true)) {
                        int i8 = ab7Var5.K1;
                        TLRPC.MessageMedia messageMedia = ab7Var5.k.media;
                        ArrayList X = tpc.X(i8, messageMedia.document, messageMedia.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i9 = 0;
                        while (i9 < X.size()) {
                            qpc qpcVar2 = (qpc) X.get(i9);
                            spc a = qpcVar2.a();
                            Object[] objArr = new Object[i2];
                            objArr[0] = Integer.valueOf(qpcVar2.b());
                            String concat = hi6.a0(null, null, 2131746093, objArr).concat(qpcVar2.a ? " (" + hi6.M0(2131746092, null) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                qpcVar = qpcVar2;
                                spannableStringBuilder.append(bm.j0(a.g.size, false, false));
                                spannableStringBuilder.append(hi6.M0(2131746096, null));
                            } else {
                                qpcVar = qpcVar2;
                                SpannableString spannableString = new SpannableString("s ");
                                ip2 ip2Var = new ip2(R.drawable.msg_mini_arrow_mediabold, 0);
                                ip2Var.w = 90.0f;
                                float M5 = bm.M(1.0f);
                                ip2Var.r = f2;
                                ip2Var.s = M5;
                                ip2Var.H = 0.85f;
                                spannableString.setSpan(ip2Var, 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append(bm.j0(a.g.size, false, false));
                            }
                            c8 c = t7.c(false, false, linearLayout, 0, concat, false, null);
                            c.setSubtext(spannableStringBuilder);
                            c.d(-328966, -328966);
                            c.b.setPadding(0, 0, 0, 0);
                            c.setOnClickListener(new c0(nj2Var, ab7Var5, qpcVar, b2));
                            c.setSelectorColor(268435455);
                            i9++;
                            f2 = 0.0f;
                            i2 = 1;
                        }
                        photoViewer.u0.b();
                        break;
                    }
                }
                e30 e30Var = photoViewer.G;
                if (e30Var != null && e30Var.getActionBarMenuOnItemClick() != null) {
                    photoViewer.G.getActionBarMenuOnItemClick().b(2);
                    photoViewer.p0.U(null, null);
                    break;
                }
                break;
            case 6:
                Drawable[] drawableArr7 = PhotoViewer.f9;
                Activity activity = photoViewer.E;
                if (activity != null) {
                    photoViewer.Z3 = false;
                    photoViewer.Y3 = (byte) 2;
                    if (photoViewer.X3 == -10) {
                        photoViewer.X3 = activity.getRequestedOrientation();
                    }
                    photoViewer.E.setRequestedOrientation(1);
                    break;
                }
                break;
            case 7:
                Drawable[] drawableArr8 = PhotoViewer.f9;
                photoViewer.p0.p();
                photoViewer.A(false, false);
                Activity activity2 = photoViewer.E;
                if (activity2 instanceof LaunchActivity) {
                    ((LaunchActivity) activity2).u0(new lya(), false, true);
                    break;
                }
                break;
            default:
                Drawable[] drawableArr9 = PhotoViewer.f9;
                Activity activity3 = photoViewer.E;
                if (activity3 != null) {
                    photoViewer.Z3 = false;
                    photoViewer.Y3 = (byte) 1;
                    if (photoViewer.X3 == -10) {
                        photoViewer.X3 = activity3.getRequestedOrientation();
                    }
                    int rotation = ((WindowManager) photoViewer.E.getSystemService("window")).getDefaultDisplay().getRotation();
                    Activity activity4 = photoViewer.E;
                    if (rotation == 3) {
                        activity4.setRequestedOrientation(8);
                    } else {
                        activity4.setRequestedOrientation(0);
                    }
                    photoViewer.t2(false, false);
                    break;
                }
                break;
        }
    }
}
