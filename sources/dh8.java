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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ dh8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0210, code lost:
    
        if (r4.startsWith("https://" + qh7.s1(r0.U).P2) == false) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:92:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x047d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        wj8 wj8Var;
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
                photoViewer.L(f3, photoViewer.D1.b.getStateMirror(), new og8(photoViewer, (byte) 27));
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
                if (!photoViewer.K0() && (wj8Var = photoViewer.d) != null && wj8Var.d() != null && !photoViewer.d.d().isEmpty()) {
                    photoViewer.A2(!photoViewer.L, true);
                    break;
                }
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.e9;
                photoViewer.Y0(true);
                photoViewer.v(0, true);
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.e9;
                k97 k97Var = photoViewer.S4;
                if (k97Var == null || !k97Var.r4()) {
                    if (photoViewer.G.v0.a()) {
                        photoViewer.p0.U(null, null);
                        break;
                    }
                } else {
                    k97 k97Var2 = photoViewer.S4;
                    if (k97Var2 != null && k97Var2.r4() && photoViewer.p0.getAlpha() > 0.5f) {
                        final int i2 = photoViewer.S4.K1;
                        final b83 b83Var = new b83();
                        sy5 J = sy5.J(photoViewer.f0, b83Var, photoViewer.p0, true);
                        J.d0(0.0f, -ul.M(46.0f));
                        byte b5 = 5;
                        J.Y(5);
                        k97 k97Var3 = photoViewer.S4;
                        if (k97Var3.W0 == null && k97Var3.X0 == null) {
                            String str2 = k97Var3.T0;
                            if (str2 != null) {
                                break;
                            }
                            if (!uic.h(i2).p() && !qh7.s1(photoViewer.U).N3() && !photoViewer.S4.b1) {
                                J.b(R.drawable.msg_block2, fg6.M0(2131749070, null), new Runnable() { // from class: tg8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b3;
                                        b83 b83Var2 = b83Var;
                                        int i3 = i2;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b6) {
                                            case 0:
                                                Drawable[] drawableArr6 = PhotoViewer.e9;
                                                if (!uic.h(i3).p()) {
                                                    new tr8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new h41(photoViewer2.f0, b83Var2).c(fg6.M0(2131754481, null)).j();
                                                    qh7.s1(i3).n0(true);
                                                    e eVar = photoViewer2.l4;
                                                    if (eVar instanceof gw1) {
                                                        gw1 gw1Var = (gw1) eVar;
                                                        gw1Var.ab(photoViewer2.S4);
                                                        gw1Var.cb(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                Drawable[] drawableArr7 = PhotoViewer.e9;
                                                if (!uic.h(i3).p()) {
                                                    new tr8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new h41(photoViewer2.f0, b83Var2).c(fg6.M0(2131754481, null)).j();
                                                    qh7.s1(i3).n0(true);
                                                    e eVar2 = photoViewer2.l4;
                                                    if (eVar2 instanceof gw1) {
                                                        gw1 gw1Var2 = (gw1) eVar2;
                                                        gw1Var2.ab(photoViewer2.S4);
                                                        gw1Var2.cb(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (photoViewer.S4.b1) {
                                J.b(R.drawable.msg_info, fg6.M0(2131754939, null), new b58(photoViewer, b83Var, (byte) 18), false);
                                if ((photoViewer.l4 instanceof gw1) && !qh7.s1(i2).N3()) {
                                    J.k();
                                    J.b(R.drawable.msg_cancel, fg6.M0(2131745995, null), new Runnable() { // from class: tg8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b6 = b4;
                                            b83 b83Var2 = b83Var;
                                            int i3 = i2;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b6) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.e9;
                                                    if (!uic.h(i3).p()) {
                                                        new tr8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new h41(photoViewer2.f0, b83Var2).c(fg6.M0(2131754481, null)).j();
                                                        qh7.s1(i3).n0(true);
                                                        e eVar = photoViewer2.l4;
                                                        if (eVar instanceof gw1) {
                                                            gw1 gw1Var = (gw1) eVar;
                                                            gw1Var.ab(photoViewer2.S4);
                                                            gw1Var.cb(photoViewer2.S4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.e9;
                                                    if (!uic.h(i3).p()) {
                                                        new tr8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new h41(photoViewer2.f0, b83Var2).c(fg6.M0(2131754481, null)).j();
                                                        qh7.s1(i3).n0(true);
                                                        e eVar2 = photoViewer2.l4;
                                                        if (eVar2 instanceof gw1) {
                                                            gw1 gw1Var2 = (gw1) eVar2;
                                                            gw1Var2.ab(photoViewer2.S4);
                                                            gw1Var2.cb(photoViewer2.S4);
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
                        sy5 M = J.M();
                        c8 c8Var = new c8(0, b83Var, photoViewer.F, true, false);
                        c8Var.setItemHeight(44);
                        c8Var.k(fg6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                        c8Var.getTextView().setPadding(fg6.a0 ? 0 : ul.M(40.0f), 0, fg6.a0 ? ul.M(40.0f) : 0, 0);
                        c8Var.setOnClickListener(new po1(J, b2));
                        M.r(c8Var, n0f.o(-1, -2));
                        M.r(new l8(photoViewer.F, b83Var), n0f.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str3 = photoViewer.S4.T0;
                        if (str3 != null) {
                            f = 300.0f;
                            if (!TextUtils.equals(ul.K0(str3, false), qh7.s1(photoViewer.U).P2)) {
                                TextView textView = new TextView(photoViewer.F);
                                qwb.X(textView, svb.Xc, b83Var);
                                textView.setTextSize(1, 14.0f);
                                textView.setPadding(ul.M(18.0f), ul.M(10.0f), ul.M(18.0f), ul.M(10.0f));
                                textView.setMaxWidth(ul.M(300.0f));
                                Uri parse = Uri.parse(photoViewer.S4.T0);
                                textView.setText(q11.x(parse, null, null, q11.a(parse.getHost()), null));
                                int i3 = svb.I5;
                                kg0 Y = svb.Y(photoViewer.y0(i3), 0, photoViewer.S4.X0 == null ? 6 : 0);
                                mwb M2 = qwb.M(i3);
                                textView.setBackground(Y);
                                qwb.j(textView, Y, null, M2, b83Var);
                                textView.setOnClickListener(new hy5(photoViewer, J));
                                textView.setOnLongClickListener(new v0(photoViewer, b83Var, b5));
                                arrayList.add(textView);
                            }
                        } else {
                            f = 300.0f;
                        }
                        if (photoViewer.S4.W0 != null) {
                            TextView textView2 = new TextView(photoViewer.F);
                            qwb.X(textView2, svb.E8, b83Var);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setPadding(ul.M(18.0f), ul.M(10.0f), ul.M(18.0f), ul.M(10.0f));
                            textView2.setMaxWidth(ul.M(f));
                            textView2.setText(photoViewer.S4.W0);
                            int i4 = svb.I5;
                            kg0 Y2 = svb.Y(photoViewer.y0(i4), 0, photoViewer.S4.X0 == null ? 6 : 0);
                            mwb M3 = qwb.M(i4);
                            textView2.setBackground(Y2);
                            qwb.j(textView2, Y2, null, M3, b83Var);
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: sg8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b3;
                                    b83 b83Var2 = b83Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.e9;
                                            if (ul.g(photoViewer2.S4.W0)) {
                                                new h41(s21.a(photoViewer2.F), b83Var2).i(fg6.M0(2131743789, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.e9;
                                            if (ul.g(photoViewer2.S4.X0)) {
                                                new h41(s21.a(photoViewer2.F), b83Var2).i(fg6.M0(2131743789, null)).j();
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
                            qwb.X(textView3, svb.E8, b83Var);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setPadding(ul.M(18.0f), ul.M(10.0f), ul.M(18.0f), ul.M(10.0f));
                            textView3.setMaxWidth(ul.M(f));
                            textView3.setText(photoViewer.S4.X0);
                            int i5 = svb.I5;
                            kg0 Y3 = svb.Y(photoViewer.y0(i5), 0, 6);
                            mwb M4 = qwb.M(i5);
                            textView3.setBackground(Y3);
                            qwb.j(textView3, Y3, null, M4, b83Var);
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: sg8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b4;
                                    b83 b83Var2 = b83Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.e9;
                                            if (ul.g(photoViewer2.S4.W0)) {
                                                new h41(s21.a(photoViewer2.F), b83Var2).i(fg6.M0(2131743789, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.e9;
                                            if (ul.g(photoViewer2.S4.X0)) {
                                                new h41(s21.a(photoViewer2.F), b83Var2).i(fg6.M0(2131743789, null)).j();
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
                                qwb.h(svb.d7, b83Var, frameLayout);
                                i = -1;
                                LinearLayout.LayoutParams o = n0f.o(-1, 1);
                                o.height = 1;
                                M.r(frameLayout, o);
                            } else {
                                i = -1;
                            }
                            M.r(view2, n0f.o(i, -2));
                        }
                        J.b(R.drawable.msg_channel, fg6.M0(2131744847, null), new f20(J, M, (byte) 8), false);
                        if (!uic.h(i2).p()) {
                            J.b(R.drawable.msg_block2, fg6.M0(2131749070, null), new Runnable() { // from class: tg8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b3;
                                    b83 b83Var2 = b83Var;
                                    int i32 = i2;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.e9;
                                            if (!uic.h(i32).p()) {
                                                new tr8(photoViewer2.l4, 3, true).show();
                                                break;
                                            } else {
                                                new h41(photoViewer2.f0, b83Var2).c(fg6.M0(2131754481, null)).j();
                                                qh7.s1(i32).n0(true);
                                                e eVar = photoViewer2.l4;
                                                if (eVar instanceof gw1) {
                                                    gw1 gw1Var = (gw1) eVar;
                                                    gw1Var.ab(photoViewer2.S4);
                                                    gw1Var.cb(photoViewer2.S4);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.e9;
                                            if (!uic.h(i32).p()) {
                                                new tr8(photoViewer2.l4, 3, true).show();
                                                break;
                                            } else {
                                                new h41(photoViewer2.f0, b83Var2).c(fg6.M0(2131754481, null)).j();
                                                qh7.s1(i32).n0(true);
                                                e eVar2 = photoViewer2.l4;
                                                if (eVar2 instanceof gw1) {
                                                    gw1 gw1Var2 = (gw1) eVar2;
                                                    gw1Var2.ab(photoViewer2.S4);
                                                    gw1Var2.cb(photoViewer2.S4);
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
                k97 k97Var4 = photoViewer.S4;
                if (k97Var4 != null && k97Var4.E2(true)) {
                    xi2 xi2Var = photoViewer.K0;
                    k97 k97Var5 = photoViewer.S4;
                    LinearLayout linearLayout = xi2Var.b;
                    if (k97Var5 != null && (message = k97Var5.k) != null && message.media != null && k97Var5.E2(true)) {
                        int i7 = k97Var5.K1;
                        TLRPC.MessageMedia messageMedia = k97Var5.k.media;
                        ArrayList X = inc.X(i7, messageMedia.document, messageMedia.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i8 = 0;
                        while (i8 < X.size()) {
                            fnc fncVar = (fnc) X.get(i8);
                            hnc a = fncVar.a();
                            String concat = fg6.a0(str, str, 2131746126, Integer.valueOf(fncVar.b())).concat(fncVar.a ? " (" + fg6.M0(2131746125, str) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                spannableStringBuilder.append(ul.j0(a.g.size, false, false));
                                spannableStringBuilder.append(fg6.M0(2131746129, str));
                            } else {
                                SpannableString spannableString = new SpannableString("s ");
                                ro2 ro2Var = new ro2(R.drawable.msg_mini_arrow_mediabold, 0);
                                ro2Var.w = 90.0f;
                                float M5 = ul.M(1.0f);
                                ro2Var.r = f2;
                                ro2Var.s = M5;
                                ro2Var.H = 0.85f;
                                spannableString.setSpan(ro2Var, 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append(ul.j0(a.g.size, false, false));
                            }
                            c8 c = t7.c(false, false, linearLayout, 0, concat, false, null);
                            c.setSubtext(spannableStringBuilder);
                            c.d(-328966, -328966);
                            c.b.setPadding(0, 0, 0, 0);
                            c.setOnClickListener(new c0(xi2Var, k97Var5, fncVar, (byte) 24));
                            c.setSelectorColor(268435455);
                            i8++;
                            str = null;
                            f2 = 0.0f;
                        }
                        photoViewer.u0.b();
                        break;
                    }
                }
                a30 a30Var = photoViewer.G;
                if (a30Var != null && a30Var.getActionBarMenuOnItemClick() != null) {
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
                photoViewer.B(false, false);
                Activity activity2 = photoViewer.E;
                if (activity2 instanceof LaunchActivity) {
                    ((LaunchActivity) activity2).u0(new jwa(), false, true);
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
