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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class td8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ td8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0210, code lost:
    
        if (r4.startsWith("https://" + ef7.s1(r0.U).N2) == false) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:92:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x047f  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        mg8 mg8Var;
        float f;
        int i;
        TLRPC.Message message;
        byte b = this.a;
        String str = null;
        float f2 = 0.0f;
        byte b2 = 2;
        final byte b3 = 0;
        final PhotoViewer photoViewer = this.b;
        final byte b4 = 1;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                float f3 = -photoViewer.D1.b.getStateOrientation();
                if (Math.abs(f3) > 180.0f) {
                    f3 = f3 < 0.0f ? f3 + 360.0f : -(360.0f - f3);
                }
                photoViewer.K(f3, photoViewer.D1.b.getStateMirror(), new fd8(photoViewer, (byte) 27));
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (!photoViewer.f2 && !photoViewer.K0()) {
                    photoViewer.V1();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.e9;
                if (!photoViewer.K0() && (mg8Var = photoViewer.d) != null && mg8Var.d() != null && !photoViewer.d.d().isEmpty()) {
                    photoViewer.A2(!photoViewer.L, true);
                    break;
                }
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.e9;
                photoViewer.Y0(true);
                photoViewer.u(0, true);
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.e9;
                a77 a77Var = photoViewer.S4;
                if (a77Var == null || !a77Var.q4()) {
                    if (photoViewer.G.v0.a()) {
                        photoViewer.p0.U(null, null);
                        break;
                    }
                } else {
                    a77 a77Var2 = photoViewer.S4;
                    if (a77Var2 != null && a77Var2.q4() && photoViewer.p0.getAlpha() > 0.5f) {
                        final int i2 = photoViewer.S4.K1;
                        final j63 j63Var = new j63();
                        jw5 J = jw5.J(photoViewer.f0, j63Var, photoViewer.p0, true);
                        J.d0(0.0f, -hl.M(46.0f));
                        byte b5 = 5;
                        J.Y(5);
                        a77 a77Var3 = photoViewer.S4;
                        if (a77Var3.W0 == null && a77Var3.X0 == null) {
                            String str2 = a77Var3.T0;
                            if (str2 != null) {
                                break;
                            }
                            if (!wec.h(i2).p() && !ef7.s1(photoViewer.U).M3() && !photoViewer.S4.b1) {
                                J.b(R.drawable.msg_block2, xd6.M0(2131749069, null), new Runnable() { // from class: kd8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b3;
                                        j63 j63Var2 = j63Var;
                                        int i3 = i2;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b6) {
                                            case 0:
                                                Drawable[] drawableArr6 = PhotoViewer.e9;
                                                if (!wec.h(i3).p()) {
                                                    new io8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new e31(photoViewer2.f0, j63Var2).c(xd6.M0(2131754481, null)).j();
                                                    ef7.s1(i3).n0(true);
                                                    e eVar = photoViewer2.l4;
                                                    if (eVar instanceof cv1) {
                                                        cv1 cv1Var = (cv1) eVar;
                                                        cv1Var.Za(photoViewer2.S4);
                                                        cv1Var.bb(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                Drawable[] drawableArr7 = PhotoViewer.e9;
                                                if (!wec.h(i3).p()) {
                                                    new io8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new e31(photoViewer2.f0, j63Var2).c(xd6.M0(2131754481, null)).j();
                                                    ef7.s1(i3).n0(true);
                                                    e eVar2 = photoViewer2.l4;
                                                    if (eVar2 instanceof cv1) {
                                                        cv1 cv1Var2 = (cv1) eVar2;
                                                        cv1Var2.Za(photoViewer2.S4);
                                                        cv1Var2.bb(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (photoViewer.S4.b1) {
                                J.b(R.drawable.msg_info, xd6.M0(2131754939, null), new i58(photoViewer, j63Var, (byte) 8), false);
                                if ((photoViewer.l4 instanceof cv1) && !ef7.s1(i2).M3()) {
                                    J.k();
                                    J.b(R.drawable.msg_cancel, xd6.M0(2131746039, null), new Runnable() { // from class: kd8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b6 = b4;
                                            j63 j63Var2 = j63Var;
                                            int i3 = i2;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b6) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.e9;
                                                    if (!wec.h(i3).p()) {
                                                        new io8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new e31(photoViewer2.f0, j63Var2).c(xd6.M0(2131754481, null)).j();
                                                        ef7.s1(i3).n0(true);
                                                        e eVar = photoViewer2.l4;
                                                        if (eVar instanceof cv1) {
                                                            cv1 cv1Var = (cv1) eVar;
                                                            cv1Var.Za(photoViewer2.S4);
                                                            cv1Var.bb(photoViewer2.S4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.e9;
                                                    if (!wec.h(i3).p()) {
                                                        new io8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new e31(photoViewer2.f0, j63Var2).c(xd6.M0(2131754481, null)).j();
                                                        ef7.s1(i3).n0(true);
                                                        e eVar2 = photoViewer2.l4;
                                                        if (eVar2 instanceof cv1) {
                                                            cv1 cv1Var2 = (cv1) eVar2;
                                                            cv1Var2.Za(photoViewer2.S4);
                                                            cv1Var2.bb(photoViewer2.S4);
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
                        jw5 M = J.M();
                        a8 a8Var = new a8(0, j63Var, photoViewer.F, true, false);
                        a8Var.setItemHeight(44);
                        a8Var.j(xd6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                        a8Var.getTextView().setPadding(xd6.a0 ? 0 : hl.M(40.0f), 0, xd6.a0 ? hl.M(40.0f) : 0, 0);
                        a8Var.setOnClickListener(new sn1(J, b2));
                        M.r(a8Var, rwe.o(-1, -2));
                        M.r(new j8(photoViewer.F, j63Var), rwe.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str3 = photoViewer.S4.T0;
                        if (str3 != null) {
                            f = 300.0f;
                            if (!TextUtils.equals(hl.K0(str3, false), ef7.s1(photoViewer.U).N2)) {
                                TextView textView = new TextView(photoViewer.F);
                                vsb.X(textView, xrb.Xc, j63Var);
                                textView.setTextSize(1, 14.0f);
                                textView.setPadding(hl.M(18.0f), hl.M(10.0f), hl.M(18.0f), hl.M(10.0f));
                                textView.setMaxWidth(hl.M(300.0f));
                                Uri parse = Uri.parse(photoViewer.S4.T0);
                                textView.setText(n01.x(parse, null, null, n01.a(parse.getHost()), null));
                                int i3 = xrb.I5;
                                hf0 Y = xrb.Y(photoViewer.y0(i3), 0, photoViewer.S4.X0 == null ? 6 : 0);
                                rsb M2 = vsb.M(i3);
                                textView.setBackground(Y);
                                vsb.j(textView, Y, null, M2, j63Var);
                                textView.setOnClickListener(new yx5(photoViewer, J, (byte) 21));
                                textView.setOnLongClickListener(new v0(photoViewer, j63Var, b5));
                                arrayList.add(textView);
                            }
                        } else {
                            f = 300.0f;
                        }
                        if (photoViewer.S4.W0 != null) {
                            TextView textView2 = new TextView(photoViewer.F);
                            vsb.X(textView2, xrb.E8, j63Var);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setPadding(hl.M(18.0f), hl.M(10.0f), hl.M(18.0f), hl.M(10.0f));
                            textView2.setMaxWidth(hl.M(f));
                            textView2.setText(photoViewer.S4.W0);
                            int i4 = xrb.I5;
                            hf0 Y2 = xrb.Y(photoViewer.y0(i4), 0, photoViewer.S4.X0 == null ? 6 : 0);
                            rsb M3 = vsb.M(i4);
                            textView2.setBackground(Y2);
                            vsb.j(textView2, Y2, null, M3, j63Var);
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: jd8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b3;
                                    j63 j63Var2 = j63Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.e9;
                                            if (hl.g(photoViewer2.S4.W0)) {
                                                new e31(p11.a(photoViewer2.F), j63Var2).i(xd6.M0(2131743839, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.e9;
                                            if (hl.g(photoViewer2.S4.X0)) {
                                                new e31(p11.a(photoViewer2.F), j63Var2).i(xd6.M0(2131743839, null)).j();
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
                            vsb.X(textView3, xrb.E8, j63Var);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setPadding(hl.M(18.0f), hl.M(10.0f), hl.M(18.0f), hl.M(10.0f));
                            textView3.setMaxWidth(hl.M(f));
                            textView3.setText(photoViewer.S4.X0);
                            int i5 = xrb.I5;
                            hf0 Y3 = xrb.Y(photoViewer.y0(i5), 0, 6);
                            rsb M4 = vsb.M(i5);
                            textView3.setBackground(Y3);
                            vsb.j(textView3, Y3, null, M4, j63Var);
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: jd8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b4;
                                    j63 j63Var2 = j63Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.e9;
                                            if (hl.g(photoViewer2.S4.W0)) {
                                                new e31(p11.a(photoViewer2.F), j63Var2).i(xd6.M0(2131743839, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.e9;
                                            if (hl.g(photoViewer2.S4.X0)) {
                                                new e31(p11.a(photoViewer2.F), j63Var2).i(xd6.M0(2131743839, null)).j();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            arrayList.add(textView3);
                        }
                        for (int i6 = 0; i6 < arrayList.size(); i6++) {
                            View view2 = (View) arrayList.get(i6);
                            if (i6 > 0) {
                                FrameLayout frameLayout = new FrameLayout(photoViewer.F);
                                vsb.h(xrb.d7, j63Var, frameLayout);
                                i = -1;
                                LinearLayout.LayoutParams o = rwe.o(-1, 1);
                                o.height = 1;
                                M.r(frameLayout, o);
                            } else {
                                i = -1;
                            }
                            M.r(view2, rwe.o(i, -2));
                        }
                        J.b(R.drawable.msg_channel, xd6.M0(2131744897, null), new b10(J, M, (byte) 8), false);
                        if (!wec.h(i2).p()) {
                            J.b(R.drawable.msg_block2, xd6.M0(2131749069, null), new Runnable() { // from class: kd8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b3;
                                    j63 j63Var2 = j63Var;
                                    int i32 = i2;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.e9;
                                            if (!wec.h(i32).p()) {
                                                new io8(photoViewer2.l4, 3, true).show();
                                                break;
                                            } else {
                                                new e31(photoViewer2.f0, j63Var2).c(xd6.M0(2131754481, null)).j();
                                                ef7.s1(i32).n0(true);
                                                e eVar = photoViewer2.l4;
                                                if (eVar instanceof cv1) {
                                                    cv1 cv1Var = (cv1) eVar;
                                                    cv1Var.Za(photoViewer2.S4);
                                                    cv1Var.bb(photoViewer2.S4);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.e9;
                                            if (!wec.h(i32).p()) {
                                                new io8(photoViewer2.l4, 3, true).show();
                                                break;
                                            } else {
                                                new e31(photoViewer2.f0, j63Var2).c(xd6.M0(2131754481, null)).j();
                                                ef7.s1(i32).n0(true);
                                                e eVar2 = photoViewer2.l4;
                                                if (eVar2 instanceof cv1) {
                                                    cv1 cv1Var2 = (cv1) eVar2;
                                                    cv1Var2.Za(photoViewer2.S4);
                                                    cv1Var2.bb(photoViewer2.S4);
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
                Drawable[] drawableArr6 = PhotoViewer.e9;
                a77 a77Var4 = photoViewer.S4;
                if (a77Var4 != null && a77Var4.D2(true)) {
                    mh2 mh2Var = photoViewer.K0;
                    a77 a77Var5 = photoViewer.S4;
                    LinearLayout linearLayout = mh2Var.b;
                    if (a77Var5 != null && (message = a77Var5.k) != null && message.media != null && a77Var5.D2(true)) {
                        int i7 = a77Var5.K1;
                        TLRPC.MessageMedia messageMedia = a77Var5.k.media;
                        ArrayList X = jjc.X(i7, messageMedia.document, messageMedia.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i8 = 0;
                        while (i8 < X.size()) {
                            gjc gjcVar = (gjc) X.get(i8);
                            ijc a = gjcVar.a();
                            String concat = xd6.a0(str, str, 2131746170, Integer.valueOf(gjcVar.b())).concat(gjcVar.a ? " (" + xd6.M0(2131746169, str) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                spannableStringBuilder.append(hl.j0(a.g.size, false, false));
                                spannableStringBuilder.append(xd6.M0(2131746173, str));
                            } else {
                                SpannableString spannableString = new SpannableString("s ");
                                gn2 gn2Var = new gn2(R.drawable.msg_mini_arrow_mediabold, 0);
                                gn2Var.w = 90.0f;
                                float M5 = hl.M(1.0f);
                                gn2Var.r = f2;
                                gn2Var.s = M5;
                                gn2Var.H = 0.85f;
                                spannableString.setSpan(gn2Var, 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append(hl.j0(a.g.size, false, false));
                            }
                            a8 c = r7.c(false, false, linearLayout, 0, concat, false, null);
                            c.setSubtext(spannableStringBuilder);
                            c.d(-328966, -328966);
                            c.b.setPadding(0, 0, 0, 0);
                            c.setOnClickListener(new c0(mh2Var, a77Var5, gjcVar, (byte) 24));
                            c.setSelectorColor(268435455);
                            i8++;
                            str = null;
                            f2 = 0.0f;
                        }
                        photoViewer.u0.b();
                        break;
                    }
                }
                x10 x10Var = photoViewer.G;
                if (x10Var != null && x10Var.getActionBarMenuOnItemClick() != null) {
                    photoViewer.G.getActionBarMenuOnItemClick().b(2);
                    photoViewer.p0.U(null, null);
                    break;
                }
                break;
            case 6:
                Drawable[] drawableArr7 = PhotoViewer.e9;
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
                Drawable[] drawableArr8 = PhotoViewer.e9;
                photoViewer.p0.p();
                photoViewer.z(false, false);
                Activity activity2 = photoViewer.E;
                if (activity2 instanceof LaunchActivity) {
                    ((LaunchActivity) activity2).u0(new qsa(), false, true);
                    break;
                }
                break;
            default:
                Drawable[] drawableArr9 = PhotoViewer.e9;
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
