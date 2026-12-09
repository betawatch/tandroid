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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ ii8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0212, code lost:
    
        if (r5.startsWith("https://" + xi7.s1(r0.U).P2) == false) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x043d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        dl8 dl8Var;
        float f;
        int i;
        TLRPC.Message message;
        aoc aocVar;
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
                photoViewer.L(f3, photoViewer.D1.b.getStateMirror(), new th8(photoViewer, (byte) 27));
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
                if (!photoViewer.K0() && (dl8Var = photoViewer.d) != null && dl8Var.d() != null && !photoViewer.d.d().isEmpty()) {
                    photoViewer.A2(!photoViewer.L, true);
                    break;
                }
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.f9;
                photoViewer.Y0(true);
                photoViewer.w(0, true);
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.f9;
                pa7 pa7Var = photoViewer.S4;
                if (pa7Var == null || !pa7Var.r4()) {
                    if (photoViewer.G.v0.a()) {
                        photoViewer.p0.U(null, null);
                        break;
                    }
                } else {
                    pa7 pa7Var2 = photoViewer.S4;
                    if (pa7Var2 != null && pa7Var2.r4() && photoViewer.p0.getAlpha() > 0.5f) {
                        final int i3 = photoViewer.S4.K1;
                        final g83 g83Var = new g83();
                        wz5 J = wz5.J(photoViewer.f0, g83Var, photoViewer.p0, true);
                        J.d0(0.0f, -bm.M(46.0f));
                        J.Y(5);
                        pa7 pa7Var3 = photoViewer.S4;
                        if (pa7Var3.W0 == null && pa7Var3.X0 == null) {
                            String str = pa7Var3.T0;
                            if (str != null) {
                                break;
                            }
                            if (!njc.h(i3).p() && !xi7.s1(photoViewer.U).N3() && !photoViewer.S4.b1) {
                                J.b(R.drawable.msg_block2, kh6.M0(2131749061, null), new Runnable() { // from class: yh8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        g83 g83Var2 = g83Var;
                                        int i4 = i3;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b5) {
                                            case 0:
                                                Drawable[] drawableArr6 = PhotoViewer.f9;
                                                if (!njc.h(i4).p()) {
                                                    new ys8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new m41(photoViewer2.f0, g83Var2).c(kh6.M0(2131754481, null)).j();
                                                    xi7.s1(i4).n0(true);
                                                    e eVar = photoViewer2.l4;
                                                    if (eVar instanceof kw1) {
                                                        kw1 kw1Var = (kw1) eVar;
                                                        kw1Var.ab(photoViewer2.S4);
                                                        kw1Var.cb(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                Drawable[] drawableArr7 = PhotoViewer.f9;
                                                if (!njc.h(i4).p()) {
                                                    new ys8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new m41(photoViewer2.f0, g83Var2).c(kh6.M0(2131754481, null)).j();
                                                    xi7.s1(i4).n0(true);
                                                    e eVar2 = photoViewer2.l4;
                                                    if (eVar2 instanceof kw1) {
                                                        kw1 kw1Var2 = (kw1) eVar2;
                                                        kw1Var2.ab(photoViewer2.S4);
                                                        kw1Var2.cb(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (photoViewer.S4.b1) {
                                J.b(R.drawable.msg_info, kh6.M0(2131754939, null), new y38(photoViewer, g83Var, (byte) 21), false);
                                if ((photoViewer.l4 instanceof kw1) && !xi7.s1(i3).N3()) {
                                    J.k();
                                    final byte b5 = 1;
                                    J.b(R.drawable.msg_cancel, kh6.M0(2131745986, null), new Runnable() { // from class: yh8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b52 = b5;
                                            g83 g83Var2 = g83Var;
                                            int i4 = i3;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b52) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.f9;
                                                    if (!njc.h(i4).p()) {
                                                        new ys8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new m41(photoViewer2.f0, g83Var2).c(kh6.M0(2131754481, null)).j();
                                                        xi7.s1(i4).n0(true);
                                                        e eVar = photoViewer2.l4;
                                                        if (eVar instanceof kw1) {
                                                            kw1 kw1Var = (kw1) eVar;
                                                            kw1Var.ab(photoViewer2.S4);
                                                            kw1Var.cb(photoViewer2.S4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.f9;
                                                    if (!njc.h(i4).p()) {
                                                        new ys8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new m41(photoViewer2.f0, g83Var2).c(kh6.M0(2131754481, null)).j();
                                                        xi7.s1(i4).n0(true);
                                                        e eVar2 = photoViewer2.l4;
                                                        if (eVar2 instanceof kw1) {
                                                            kw1 kw1Var2 = (kw1) eVar2;
                                                            kw1Var2.ab(photoViewer2.S4);
                                                            kw1Var2.cb(photoViewer2.S4);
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
                        wz5 M = J.M();
                        c8 c8Var = new c8(0, g83Var, photoViewer.F, true, false);
                        c8Var.setItemHeight(44);
                        c8Var.k(kh6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                        c8Var.getTextView().setPadding(kh6.a0 ? 0 : bm.M(40.0f), 0, kh6.a0 ? bm.M(40.0f) : 0, 0);
                        c8Var.setOnClickListener(new uo1(J, b3));
                        M.r(c8Var, k1f.o(-1, -2));
                        M.r(new l8(photoViewer.F, g83Var), k1f.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str2 = photoViewer.S4.T0;
                        if (str2 != null) {
                            f = 300.0f;
                            if (!TextUtils.equals(bm.K0(str2, false), xi7.s1(photoViewer.U).P2)) {
                                TextView textView = new TextView(photoViewer.F);
                                lxb.X(textView, nwb.Xc, g83Var);
                                textView.setTextSize(1, 14.0f);
                                textView.setPadding(bm.M(18.0f), bm.M(10.0f), bm.M(18.0f), bm.M(10.0f));
                                textView.setMaxWidth(bm.M(300.0f));
                                Uri parse = Uri.parse(photoViewer.S4.T0);
                                textView.setText(v11.x(parse, null, null, v11.a(parse.getHost()), null));
                                int i4 = nwb.I5;
                                pg0 Y = nwb.Y(photoViewer.y0(i4), 0, photoViewer.S4.X0 == null ? 6 : 0);
                                hxb M2 = lxb.M(i4);
                                textView.setBackground(Y);
                                lxb.j(textView, Y, null, M2, g83Var);
                                textView.setOnClickListener(new ix5(photoViewer, J, b2));
                                textView.setOnLongClickListener(new v0(photoViewer, g83Var, (byte) 7));
                                arrayList.add(textView);
                            }
                        } else {
                            f = 300.0f;
                        }
                        if (photoViewer.S4.W0 != null) {
                            TextView textView2 = new TextView(photoViewer.F);
                            lxb.X(textView2, nwb.E8, g83Var);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setPadding(bm.M(18.0f), bm.M(10.0f), bm.M(18.0f), bm.M(10.0f));
                            textView2.setMaxWidth(bm.M(f));
                            textView2.setText(photoViewer.S4.W0);
                            int i5 = nwb.I5;
                            pg0 Y2 = nwb.Y(photoViewer.y0(i5), 0, photoViewer.S4.X0 == null ? 6 : 0);
                            hxb M3 = lxb.M(i5);
                            textView2.setBackground(Y2);
                            lxb.j(textView2, Y2, null, M3, g83Var);
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: xh8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b4;
                                    g83 g83Var2 = g83Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.f9;
                                            if (bm.g(photoViewer2.S4.W0)) {
                                                new m41(x21.a(photoViewer2.F), g83Var2).i(kh6.M0(2131743780, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.f9;
                                            if (bm.g(photoViewer2.S4.X0)) {
                                                new m41(x21.a(photoViewer2.F), g83Var2).i(kh6.M0(2131743780, null)).j();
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
                            lxb.X(textView3, nwb.E8, g83Var);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setPadding(bm.M(18.0f), bm.M(10.0f), bm.M(18.0f), bm.M(10.0f));
                            textView3.setMaxWidth(bm.M(f));
                            textView3.setText(photoViewer.S4.X0);
                            int i6 = nwb.I5;
                            pg0 Y3 = nwb.Y(photoViewer.y0(i6), 0, 6);
                            hxb M4 = lxb.M(i6);
                            textView3.setBackground(Y3);
                            lxb.j(textView3, Y3, null, M4, g83Var);
                            final byte b6 = 1;
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: xh8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b62 = b6;
                                    g83 g83Var2 = g83Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b62) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.f9;
                                            if (bm.g(photoViewer2.S4.W0)) {
                                                new m41(x21.a(photoViewer2.F), g83Var2).i(kh6.M0(2131743780, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.f9;
                                            if (bm.g(photoViewer2.S4.X0)) {
                                                new m41(x21.a(photoViewer2.F), g83Var2).i(kh6.M0(2131743780, null)).j();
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
                                lxb.h(nwb.d7, g83Var, frameLayout);
                                i = -1;
                                LinearLayout.LayoutParams o = k1f.o(-1, 1);
                                o.height = 1;
                                M.r(frameLayout, o);
                            } else {
                                i = -1;
                            }
                            M.r(view2, k1f.o(i, -2));
                        }
                        J.b(R.drawable.msg_channel, kh6.M0(2131744838, null), new k20(J, M, (byte) 8), false);
                        if (!njc.h(i3).p()) {
                            J.b(R.drawable.msg_block2, kh6.M0(2131749061, null), new Runnable() { // from class: yh8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b4;
                                    g83 g83Var2 = g83Var;
                                    int i42 = i3;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b52) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.f9;
                                            if (!njc.h(i42).p()) {
                                                new ys8(photoViewer2.l4, 3, true).show();
                                                break;
                                            } else {
                                                new m41(photoViewer2.f0, g83Var2).c(kh6.M0(2131754481, null)).j();
                                                xi7.s1(i42).n0(true);
                                                e eVar = photoViewer2.l4;
                                                if (eVar instanceof kw1) {
                                                    kw1 kw1Var = (kw1) eVar;
                                                    kw1Var.ab(photoViewer2.S4);
                                                    kw1Var.cb(photoViewer2.S4);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.f9;
                                            if (!njc.h(i42).p()) {
                                                new ys8(photoViewer2.l4, 3, true).show();
                                                break;
                                            } else {
                                                new m41(photoViewer2.f0, g83Var2).c(kh6.M0(2131754481, null)).j();
                                                xi7.s1(i42).n0(true);
                                                e eVar2 = photoViewer2.l4;
                                                if (eVar2 instanceof kw1) {
                                                    kw1 kw1Var2 = (kw1) eVar2;
                                                    kw1Var2.ab(photoViewer2.S4);
                                                    kw1Var2.cb(photoViewer2.S4);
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
                pa7 pa7Var4 = photoViewer.S4;
                if (pa7Var4 != null && pa7Var4.E2(true)) {
                    bj2 bj2Var = photoViewer.K0;
                    pa7 pa7Var5 = photoViewer.S4;
                    LinearLayout linearLayout = bj2Var.b;
                    if (pa7Var5 != null && (message = pa7Var5.k) != null && message.media != null && pa7Var5.E2(true)) {
                        int i8 = pa7Var5.K1;
                        TLRPC.MessageMedia messageMedia = pa7Var5.k.media;
                        ArrayList X = doc.X(i8, messageMedia.document, messageMedia.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i9 = 0;
                        while (i9 < X.size()) {
                            aoc aocVar2 = (aoc) X.get(i9);
                            coc a = aocVar2.a();
                            Object[] objArr = new Object[i2];
                            objArr[0] = Integer.valueOf(aocVar2.b());
                            String concat = kh6.a0(null, null, 2131746117, objArr).concat(aocVar2.a ? " (" + kh6.M0(2131746116, null) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                aocVar = aocVar2;
                                spannableStringBuilder.append(bm.j0(a.g.size, false, false));
                                spannableStringBuilder.append(kh6.M0(2131746120, null));
                            } else {
                                aocVar = aocVar2;
                                SpannableString spannableString = new SpannableString("s ");
                                wo2 wo2Var = new wo2(R.drawable.msg_mini_arrow_mediabold, 0);
                                wo2Var.w = 90.0f;
                                float M5 = bm.M(1.0f);
                                wo2Var.r = f2;
                                wo2Var.s = M5;
                                wo2Var.H = 0.85f;
                                spannableString.setSpan(wo2Var, 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append(bm.j0(a.g.size, false, false));
                            }
                            c8 c = t7.c(false, false, linearLayout, 0, concat, false, null);
                            c.setSubtext(spannableStringBuilder);
                            c.d(-328966, -328966);
                            c.b.setPadding(0, 0, 0, 0);
                            c.setOnClickListener(new c0(bj2Var, pa7Var5, aocVar, b2));
                            c.setSelectorColor(268435455);
                            i9++;
                            f2 = 0.0f;
                            i2 = 1;
                        }
                        photoViewer.u0.b();
                        break;
                    }
                }
                f30 f30Var = photoViewer.G;
                if (f30Var != null && f30Var.getActionBarMenuOnItemClick() != null) {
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
                photoViewer.B(false, false);
                Activity activity2 = photoViewer.E;
                if (activity2 instanceof LaunchActivity) {
                    ((LaunchActivity) activity2).u0(new fxa(), false, true);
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
