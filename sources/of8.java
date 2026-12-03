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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class of8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ of8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0210, code lost:
    
        if (r4.startsWith("https://" + ah7.s1(r0.U).P2) == false) goto L76;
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
                u87 u87Var = photoViewer.S4;
                if (u87Var == null || !u87Var.r4()) {
                    if (photoViewer.G.v0.a()) {
                        photoViewer.p0.U(null, null);
                        break;
                    }
                } else {
                    u87 u87Var2 = photoViewer.S4;
                    if (u87Var2 != null && u87Var2.r4() && photoViewer.p0.getAlpha() > 0.5f) {
                        final int i2 = photoViewer.S4.K1;
                        final x73 x73Var = new x73();
                        dy5 J = dy5.J(photoViewer.f0, x73Var, photoViewer.p0, true);
                        J.d0(0.0f, -pl.M(46.0f));
                        byte b5 = 5;
                        J.Y(5);
                        u87 u87Var3 = photoViewer.S4;
                        if (u87Var3.W0 == null && u87Var3.X0 == null) {
                            String str2 = u87Var3.T0;
                            if (str2 != null) {
                                break;
                            }
                            if (!ygc.h(i2).p() && !ah7.s1(photoViewer.U).N3() && !photoViewer.S4.b1) {
                                J.b(R.drawable.msg_block2, qf6.M0(2131749069, null), new Runnable() { // from class: ef8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b3;
                                        x73 x73Var2 = x73Var;
                                        int i3 = i2;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b6) {
                                            case 0:
                                                Drawable[] drawableArr6 = PhotoViewer.e9;
                                                if (!ygc.h(i3).p()) {
                                                    new dq8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new c41(photoViewer2.f0, x73Var2).c(qf6.M0(2131754481, null)).j();
                                                    ah7.s1(i3).n0(true);
                                                    e eVar = photoViewer2.l4;
                                                    if (eVar instanceof cw1) {
                                                        cw1 cw1Var = (cw1) eVar;
                                                        cw1Var.ab(photoViewer2.S4);
                                                        cw1Var.cb(photoViewer2.S4);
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
                                                    new c41(photoViewer2.f0, x73Var2).c(qf6.M0(2131754481, null)).j();
                                                    ah7.s1(i3).n0(true);
                                                    e eVar2 = photoViewer2.l4;
                                                    if (eVar2 instanceof cw1) {
                                                        cw1 cw1Var2 = (cw1) eVar2;
                                                        cw1Var2.ab(photoViewer2.S4);
                                                        cw1Var2.cb(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (photoViewer.S4.b1) {
                                J.b(R.drawable.msg_info, qf6.M0(2131754939, null), new d78(photoViewer, x73Var, (byte) 8), false);
                                if ((photoViewer.l4 instanceof cw1) && !ah7.s1(i2).N3()) {
                                    J.k();
                                    J.b(R.drawable.msg_cancel, qf6.M0(2131746034, null), new Runnable() { // from class: ef8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b6 = b4;
                                            x73 x73Var2 = x73Var;
                                            int i3 = i2;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b6) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.e9;
                                                    if (!ygc.h(i3).p()) {
                                                        new dq8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new c41(photoViewer2.f0, x73Var2).c(qf6.M0(2131754481, null)).j();
                                                        ah7.s1(i3).n0(true);
                                                        e eVar = photoViewer2.l4;
                                                        if (eVar instanceof cw1) {
                                                            cw1 cw1Var = (cw1) eVar;
                                                            cw1Var.ab(photoViewer2.S4);
                                                            cw1Var.cb(photoViewer2.S4);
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
                                                        new c41(photoViewer2.f0, x73Var2).c(qf6.M0(2131754481, null)).j();
                                                        ah7.s1(i3).n0(true);
                                                        e eVar2 = photoViewer2.l4;
                                                        if (eVar2 instanceof cw1) {
                                                            cw1 cw1Var2 = (cw1) eVar2;
                                                            cw1Var2.ab(photoViewer2.S4);
                                                            cw1Var2.cb(photoViewer2.S4);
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
                        dy5 M = J.M();
                        a8 a8Var = new a8(0, x73Var, photoViewer.F, true, false);
                        a8Var.setItemHeight(44);
                        a8Var.j(qf6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                        a8Var.getTextView().setPadding(qf6.a0 ? 0 : pl.M(40.0f), 0, qf6.a0 ? pl.M(40.0f) : 0, 0);
                        a8Var.setOnClickListener(new yo1(J, b2));
                        M.r(a8Var, sye.o(-1, -2));
                        M.r(new j8(photoViewer.F, x73Var), sye.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str3 = photoViewer.S4.T0;
                        if (str3 != null) {
                            f = 300.0f;
                            if (!TextUtils.equals(pl.K0(str3, false), ah7.s1(photoViewer.U).P2)) {
                                TextView textView = new TextView(photoViewer.F);
                                uub.X(textView, wtb.Xc, x73Var);
                                textView.setTextSize(1, 14.0f);
                                textView.setPadding(pl.M(18.0f), pl.M(10.0f), pl.M(18.0f), pl.M(10.0f));
                                textView.setMaxWidth(pl.M(300.0f));
                                Uri parse = Uri.parse(photoViewer.S4.T0);
                                textView.setText(l11.x(parse, null, null, l11.a(parse.getHost()), null));
                                int i3 = wtb.I5;
                                fg0 Y = wtb.Y(photoViewer.y0(i3), 0, photoViewer.S4.X0 == null ? 6 : 0);
                                qub M2 = uub.M(i3);
                                textView.setBackground(Y);
                                uub.j(textView, Y, null, M2, x73Var);
                                textView.setOnClickListener(new sz5(photoViewer, J, (byte) 21));
                                textView.setOnLongClickListener(new v0(photoViewer, x73Var, b5));
                                arrayList.add(textView);
                            }
                        } else {
                            f = 300.0f;
                        }
                        if (photoViewer.S4.W0 != null) {
                            TextView textView2 = new TextView(photoViewer.F);
                            uub.X(textView2, wtb.E8, x73Var);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setPadding(pl.M(18.0f), pl.M(10.0f), pl.M(18.0f), pl.M(10.0f));
                            textView2.setMaxWidth(pl.M(f));
                            textView2.setText(photoViewer.S4.W0);
                            int i4 = wtb.I5;
                            fg0 Y2 = wtb.Y(photoViewer.y0(i4), 0, photoViewer.S4.X0 == null ? 6 : 0);
                            qub M3 = uub.M(i4);
                            textView2.setBackground(Y2);
                            uub.j(textView2, Y2, null, M3, x73Var);
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: df8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b3;
                                    x73 x73Var2 = x73Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.e9;
                                            if (pl.g(photoViewer2.S4.W0)) {
                                                new c41(n21.a(photoViewer2.F), x73Var2).i(qf6.M0(2131743830, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.e9;
                                            if (pl.g(photoViewer2.S4.X0)) {
                                                new c41(n21.a(photoViewer2.F), x73Var2).i(qf6.M0(2131743830, null)).j();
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
                            uub.X(textView3, wtb.E8, x73Var);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setPadding(pl.M(18.0f), pl.M(10.0f), pl.M(18.0f), pl.M(10.0f));
                            textView3.setMaxWidth(pl.M(f));
                            textView3.setText(photoViewer.S4.X0);
                            int i5 = wtb.I5;
                            fg0 Y3 = wtb.Y(photoViewer.y0(i5), 0, 6);
                            qub M4 = uub.M(i5);
                            textView3.setBackground(Y3);
                            uub.j(textView3, Y3, null, M4, x73Var);
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: df8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b4;
                                    x73 x73Var2 = x73Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.e9;
                                            if (pl.g(photoViewer2.S4.W0)) {
                                                new c41(n21.a(photoViewer2.F), x73Var2).i(qf6.M0(2131743830, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.e9;
                                            if (pl.g(photoViewer2.S4.X0)) {
                                                new c41(n21.a(photoViewer2.F), x73Var2).i(qf6.M0(2131743830, null)).j();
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
                                uub.h(wtb.d7, x73Var, frameLayout);
                                i = -1;
                                LinearLayout.LayoutParams o = sye.o(-1, 1);
                                o.height = 1;
                                M.r(frameLayout, o);
                            } else {
                                i = -1;
                            }
                            M.r(view2, sye.o(i, -2));
                        }
                        J.b(R.drawable.msg_channel, qf6.M0(2131744888, null), new a20(J, M, (byte) 8), false);
                        if (!ygc.h(i2).p()) {
                            J.b(R.drawable.msg_block2, qf6.M0(2131749069, null), new Runnable() { // from class: ef8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b3;
                                    x73 x73Var2 = x73Var;
                                    int i32 = i2;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.e9;
                                            if (!ygc.h(i32).p()) {
                                                new dq8(photoViewer2.l4, 3, true).show();
                                                break;
                                            } else {
                                                new c41(photoViewer2.f0, x73Var2).c(qf6.M0(2131754481, null)).j();
                                                ah7.s1(i32).n0(true);
                                                e eVar = photoViewer2.l4;
                                                if (eVar instanceof cw1) {
                                                    cw1 cw1Var = (cw1) eVar;
                                                    cw1Var.ab(photoViewer2.S4);
                                                    cw1Var.cb(photoViewer2.S4);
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
                                                new c41(photoViewer2.f0, x73Var2).c(qf6.M0(2131754481, null)).j();
                                                ah7.s1(i32).n0(true);
                                                e eVar2 = photoViewer2.l4;
                                                if (eVar2 instanceof cw1) {
                                                    cw1 cw1Var2 = (cw1) eVar2;
                                                    cw1Var2.ab(photoViewer2.S4);
                                                    cw1Var2.cb(photoViewer2.S4);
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
                u87 u87Var4 = photoViewer.S4;
                if (u87Var4 != null && u87Var4.E2(true)) {
                    ti2 ti2Var = photoViewer.K0;
                    u87 u87Var5 = photoViewer.S4;
                    LinearLayout linearLayout = ti2Var.b;
                    if (u87Var5 != null && (message = u87Var5.k) != null && message.media != null && u87Var5.E2(true)) {
                        int i7 = u87Var5.K1;
                        TLRPC.MessageMedia messageMedia = u87Var5.k.media;
                        ArrayList X = mlc.X(i7, messageMedia.document, messageMedia.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i8 = 0;
                        while (i8 < X.size()) {
                            jlc jlcVar = (jlc) X.get(i8);
                            llc a = jlcVar.a();
                            String concat = qf6.a0(str, str, 2131746165, Integer.valueOf(jlcVar.b())).concat(jlcVar.a ? " (" + qf6.M0(2131746164, str) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                spannableStringBuilder.append(pl.j0(a.g.size, false, false));
                                spannableStringBuilder.append(qf6.M0(2131746168, str));
                            } else {
                                SpannableString spannableString = new SpannableString("s ");
                                no2 no2Var = new no2(R.drawable.msg_mini_arrow_mediabold, 0);
                                no2Var.w = 90.0f;
                                float M5 = pl.M(1.0f);
                                no2Var.r = f2;
                                no2Var.s = M5;
                                no2Var.H = 0.85f;
                                spannableString.setSpan(no2Var, 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append(pl.j0(a.g.size, false, false));
                            }
                            a8 c = r7.c(false, false, linearLayout, 0, concat, false, null);
                            c.setSubtext(spannableStringBuilder);
                            c.d(-328966, -328966);
                            c.b.setPadding(0, 0, 0, 0);
                            c.setOnClickListener(new c0(ti2Var, u87Var5, jlcVar, (byte) 24));
                            c.setSelectorColor(268435455);
                            i8++;
                            str = null;
                            f2 = 0.0f;
                        }
                        photoViewer.u0.b();
                        break;
                    }
                }
                v20 v20Var = photoViewer.G;
                if (v20Var != null && v20Var.getActionBarMenuOnItemClick() != null) {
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
