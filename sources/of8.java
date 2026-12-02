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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class of8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ of8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0210, code lost:
    
        if (r4.startsWith("https://" + zg7.s1(r0.U).N2) == false) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:92:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x047f  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        hi8 hi8Var;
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
                photoViewer.L(f3, photoViewer.D1.b.getStateMirror(), new ze8(photoViewer, (byte) 27));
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
                if (!photoViewer.K0() && (hi8Var = photoViewer.d) != null && hi8Var.d() != null && !photoViewer.d.d().isEmpty()) {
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
                t87 t87Var = photoViewer.S4;
                if (t87Var == null || !t87Var.q4()) {
                    if (photoViewer.G.v0.a()) {
                        photoViewer.p0.U(null, null);
                        break;
                    }
                } else {
                    t87 t87Var2 = photoViewer.S4;
                    if (t87Var2 != null && t87Var2.q4() && photoViewer.p0.getAlpha() > 0.5f) {
                        final int i2 = photoViewer.S4.K1;
                        final w73 w73Var = new w73();
                        cy5 J = cy5.J(photoViewer.f0, w73Var, photoViewer.p0, true);
                        J.d0(0.0f, -ol.M(46.0f));
                        byte b5 = 5;
                        J.Y(5);
                        t87 t87Var3 = photoViewer.S4;
                        if (t87Var3.W0 == null && t87Var3.X0 == null) {
                            String str2 = t87Var3.T0;
                            if (str2 != null) {
                                break;
                            }
                            if (!ygc.h(i2).p() && !zg7.s1(photoViewer.U).L3() && !photoViewer.S4.b1) {
                                J.b(R.drawable.msg_block2, pf6.M0(2131749069, null), new Runnable() { // from class: ef8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b3;
                                        w73 w73Var2 = w73Var;
                                        int i3 = i2;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b6) {
                                            case 0:
                                                Drawable[] drawableArr6 = PhotoViewer.e9;
                                                if (!ygc.h(i3).p()) {
                                                    new dq8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new b41(photoViewer2.f0, w73Var2).c(pf6.M0(2131754481, null)).j();
                                                    zg7.s1(i3).n0(true);
                                                    e eVar = photoViewer2.l4;
                                                    if (eVar instanceof bw1) {
                                                        bw1 bw1Var = (bw1) eVar;
                                                        bw1Var.ab(photoViewer2.S4);
                                                        bw1Var.cb(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                Drawable[] drawableArr7 = PhotoViewer.e9;
                                                if (!ygc.h(i3).p()) {
                                                    new dq8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new b41(photoViewer2.f0, w73Var2).c(pf6.M0(2131754481, null)).j();
                                                    zg7.s1(i3).n0(true);
                                                    e eVar2 = photoViewer2.l4;
                                                    if (eVar2 instanceof bw1) {
                                                        bw1 bw1Var2 = (bw1) eVar2;
                                                        bw1Var2.ab(photoViewer2.S4);
                                                        bw1Var2.cb(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (photoViewer.S4.b1) {
                                J.b(R.drawable.msg_info, pf6.M0(2131754939, null), new d78(photoViewer, w73Var, (byte) 8), false);
                                if ((photoViewer.l4 instanceof bw1) && !zg7.s1(i2).L3()) {
                                    J.k();
                                    J.b(R.drawable.msg_cancel, pf6.M0(2131746034, null), new Runnable() { // from class: ef8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b6 = b4;
                                            w73 w73Var2 = w73Var;
                                            int i3 = i2;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b6) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.e9;
                                                    if (!ygc.h(i3).p()) {
                                                        new dq8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new b41(photoViewer2.f0, w73Var2).c(pf6.M0(2131754481, null)).j();
                                                        zg7.s1(i3).n0(true);
                                                        e eVar = photoViewer2.l4;
                                                        if (eVar instanceof bw1) {
                                                            bw1 bw1Var = (bw1) eVar;
                                                            bw1Var.ab(photoViewer2.S4);
                                                            bw1Var.cb(photoViewer2.S4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.e9;
                                                    if (!ygc.h(i3).p()) {
                                                        new dq8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new b41(photoViewer2.f0, w73Var2).c(pf6.M0(2131754481, null)).j();
                                                        zg7.s1(i3).n0(true);
                                                        e eVar2 = photoViewer2.l4;
                                                        if (eVar2 instanceof bw1) {
                                                            bw1 bw1Var2 = (bw1) eVar2;
                                                            bw1Var2.ab(photoViewer2.S4);
                                                            bw1Var2.cb(photoViewer2.S4);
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
                        cy5 M = J.M();
                        a8 a8Var = new a8(0, w73Var, photoViewer.F, true, false);
                        a8Var.setItemHeight(44);
                        a8Var.j(pf6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                        a8Var.getTextView().setPadding(pf6.a0 ? 0 : ol.M(40.0f), 0, pf6.a0 ? ol.M(40.0f) : 0, 0);
                        a8Var.setOnClickListener(new ro1(J, b2));
                        M.r(a8Var, tye.o(-1, -2));
                        M.r(new j8(photoViewer.F, w73Var), tye.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str3 = photoViewer.S4.T0;
                        if (str3 != null) {
                            f = 300.0f;
                            if (!TextUtils.equals(ol.K0(str3, false), zg7.s1(photoViewer.U).N2)) {
                                TextView textView = new TextView(photoViewer.F);
                                vub.X(textView, xtb.Xc, w73Var);
                                textView.setTextSize(1, 14.0f);
                                textView.setPadding(ol.M(18.0f), ol.M(10.0f), ol.M(18.0f), ol.M(10.0f));
                                textView.setMaxWidth(ol.M(300.0f));
                                Uri parse = Uri.parse(photoViewer.S4.T0);
                                textView.setText(k11.x(parse, null, null, k11.a(parse.getHost()), null));
                                int i3 = xtb.I5;
                                eg0 Y = xtb.Y(photoViewer.y0(i3), 0, photoViewer.S4.X0 == null ? 6 : 0);
                                rub M2 = vub.M(i3);
                                textView.setBackground(Y);
                                vub.j(textView, Y, null, M2, w73Var);
                                textView.setOnClickListener(new rz5(photoViewer, J, (byte) 21));
                                textView.setOnLongClickListener(new v0(photoViewer, w73Var, b5));
                                arrayList.add(textView);
                            }
                        } else {
                            f = 300.0f;
                        }
                        if (photoViewer.S4.W0 != null) {
                            TextView textView2 = new TextView(photoViewer.F);
                            vub.X(textView2, xtb.E8, w73Var);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setPadding(ol.M(18.0f), ol.M(10.0f), ol.M(18.0f), ol.M(10.0f));
                            textView2.setMaxWidth(ol.M(f));
                            textView2.setText(photoViewer.S4.W0);
                            int i4 = xtb.I5;
                            eg0 Y2 = xtb.Y(photoViewer.y0(i4), 0, photoViewer.S4.X0 == null ? 6 : 0);
                            rub M3 = vub.M(i4);
                            textView2.setBackground(Y2);
                            vub.j(textView2, Y2, null, M3, w73Var);
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: df8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b3;
                                    w73 w73Var2 = w73Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.e9;
                                            if (ol.g(photoViewer2.S4.W0)) {
                                                new b41(m21.a(photoViewer2.F), w73Var2).i(pf6.M0(2131743833, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.e9;
                                            if (ol.g(photoViewer2.S4.X0)) {
                                                new b41(m21.a(photoViewer2.F), w73Var2).i(pf6.M0(2131743833, null)).j();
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
                            vub.X(textView3, xtb.E8, w73Var);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setPadding(ol.M(18.0f), ol.M(10.0f), ol.M(18.0f), ol.M(10.0f));
                            textView3.setMaxWidth(ol.M(f));
                            textView3.setText(photoViewer.S4.X0);
                            int i5 = xtb.I5;
                            eg0 Y3 = xtb.Y(photoViewer.y0(i5), 0, 6);
                            rub M4 = vub.M(i5);
                            textView3.setBackground(Y3);
                            vub.j(textView3, Y3, null, M4, w73Var);
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: df8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b4;
                                    w73 w73Var2 = w73Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.e9;
                                            if (ol.g(photoViewer2.S4.W0)) {
                                                new b41(m21.a(photoViewer2.F), w73Var2).i(pf6.M0(2131743833, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.e9;
                                            if (ol.g(photoViewer2.S4.X0)) {
                                                new b41(m21.a(photoViewer2.F), w73Var2).i(pf6.M0(2131743833, null)).j();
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
                                vub.h(xtb.d7, w73Var, frameLayout);
                                i = -1;
                                LinearLayout.LayoutParams o = tye.o(-1, 1);
                                o.height = 1;
                                M.r(frameLayout, o);
                            } else {
                                i = -1;
                            }
                            M.r(view2, tye.o(i, -2));
                        }
                        J.b(R.drawable.msg_channel, pf6.M0(2131744891, null), new z10(J, M, (byte) 8), false);
                        if (!ygc.h(i2).p()) {
                            J.b(R.drawable.msg_block2, pf6.M0(2131749069, null), new Runnable() { // from class: ef8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b3;
                                    w73 w73Var2 = w73Var;
                                    int i32 = i2;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.e9;
                                            if (!ygc.h(i32).p()) {
                                                new dq8(photoViewer2.l4, 3, true).show();
                                                break;
                                            } else {
                                                new b41(photoViewer2.f0, w73Var2).c(pf6.M0(2131754481, null)).j();
                                                zg7.s1(i32).n0(true);
                                                e eVar = photoViewer2.l4;
                                                if (eVar instanceof bw1) {
                                                    bw1 bw1Var = (bw1) eVar;
                                                    bw1Var.ab(photoViewer2.S4);
                                                    bw1Var.cb(photoViewer2.S4);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.e9;
                                            if (!ygc.h(i32).p()) {
                                                new dq8(photoViewer2.l4, 3, true).show();
                                                break;
                                            } else {
                                                new b41(photoViewer2.f0, w73Var2).c(pf6.M0(2131754481, null)).j();
                                                zg7.s1(i32).n0(true);
                                                e eVar2 = photoViewer2.l4;
                                                if (eVar2 instanceof bw1) {
                                                    bw1 bw1Var2 = (bw1) eVar2;
                                                    bw1Var2.ab(photoViewer2.S4);
                                                    bw1Var2.cb(photoViewer2.S4);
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
                t87 t87Var4 = photoViewer.S4;
                if (t87Var4 != null && t87Var4.D2(true)) {
                    si2 si2Var = photoViewer.K0;
                    t87 t87Var5 = photoViewer.S4;
                    LinearLayout linearLayout = si2Var.b;
                    if (t87Var5 != null && (message = t87Var5.k) != null && message.media != null && t87Var5.D2(true)) {
                        int i7 = t87Var5.K1;
                        TLRPC.MessageMedia messageMedia = t87Var5.k.media;
                        ArrayList X = mlc.X(i7, messageMedia.document, messageMedia.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i8 = 0;
                        while (i8 < X.size()) {
                            jlc jlcVar = (jlc) X.get(i8);
                            llc a = jlcVar.a();
                            String concat = pf6.a0(str, str, 2131746165, Integer.valueOf(jlcVar.b())).concat(jlcVar.a ? " (" + pf6.M0(2131746164, str) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                spannableStringBuilder.append(ol.j0(a.g.size, false, false));
                                spannableStringBuilder.append(pf6.M0(2131746168, str));
                            } else {
                                SpannableString spannableString = new SpannableString("s ");
                                mo2 mo2Var = new mo2(R.drawable.msg_mini_arrow_mediabold, 0);
                                mo2Var.w = 90.0f;
                                float M5 = ol.M(1.0f);
                                mo2Var.r = f2;
                                mo2Var.s = M5;
                                mo2Var.H = 0.85f;
                                spannableString.setSpan(mo2Var, 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append(ol.j0(a.g.size, false, false));
                            }
                            a8 c = r7.c(false, false, linearLayout, 0, concat, false, null);
                            c.setSubtext(spannableStringBuilder);
                            c.d(-328966, -328966);
                            c.b.setPadding(0, 0, 0, 0);
                            c.setOnClickListener(new c0(si2Var, t87Var5, jlcVar, (byte) 24));
                            c.setSelectorColor(268435455);
                            i8++;
                            str = null;
                            f2 = 0.0f;
                        }
                        photoViewer.u0.b();
                        break;
                    }
                }
                u20 u20Var = photoViewer.G;
                if (u20Var != null && u20Var.getActionBarMenuOnItemClick() != null) {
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
                    ((LaunchActivity) activity2).u0(new oua(), false, true);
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
