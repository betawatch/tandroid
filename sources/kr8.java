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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kr8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ kr8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0213, code lost:
    
        if (r5.startsWith("https://" + pq7.v1(r0.X).S2) == false) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x043a  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        cu8 cu8Var;
        int i;
        TLRPC.Message message;
        j2d j2dVar;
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
                photoViewer.L(f2, photoViewer.G1.b.getStateMirror(), new vq8(photoViewer, (byte) 27));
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
                if (!photoViewer.L0() && (cu8Var = photoViewer.d) != null && cu8Var.d() != null && !photoViewer.d.d().isEmpty()) {
                    photoViewer.B2(!photoViewer.O, true);
                    break;
                }
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.i9;
                photoViewer.Z0(true);
                photoViewer.x(0, true);
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.i9;
                fi7 fi7Var = photoViewer.V4;
                if (fi7Var == null || !fi7Var.C4()) {
                    if (photoViewer.J.y0.a()) {
                        photoViewer.s0.U(null, null);
                        break;
                    }
                } else {
                    fi7 fi7Var2 = photoViewer.V4;
                    if (fi7Var2 != null && fi7Var2.C4() && photoViewer.s0.getAlpha() > 0.5f) {
                        final int i3 = photoViewer.V4.K1;
                        final cb3 cb3Var = new cb3();
                        g76 J = g76.J(photoViewer.i0, cb3Var, photoViewer.s0, true);
                        J.d0(0.0f, -cn.M(46.0f));
                        J.Y(5);
                        fi7 fi7Var3 = photoViewer.V4;
                        byte b5 = 7;
                        if (fi7Var3.W0 == null && fi7Var3.X0 == null) {
                            String str = fi7Var3.T0;
                            if (str != null) {
                                break;
                            }
                            if (!hwc.h(i3).p() && !pq7.v1(photoViewer.X).R3() && !photoViewer.V4.b1) {
                                J.b(R.drawable.msg_block2, xo6.M0(2131748962, null), new Runnable() { // from class: ar8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b4;
                                        cb3 cb3Var2 = cb3Var;
                                        int i4 = i3;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b6) {
                                            case 0:
                                                Drawable[] drawableArr6 = PhotoViewer.i9;
                                                if (!hwc.h(i4).p()) {
                                                    new z19(photoViewer2.o4, 3, true).show();
                                                    break;
                                                } else {
                                                    new d61(photoViewer2.i0, cb3Var2).c(xo6.M0(2131754481, null)).j();
                                                    pq7.v1(i4).n0(true);
                                                    e eVar = photoViewer2.o4;
                                                    if (eVar instanceof yx1) {
                                                        yx1 yx1Var = (yx1) eVar;
                                                        yx1Var.hb(photoViewer2.V4);
                                                        yx1Var.jb(photoViewer2.V4);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                Drawable[] drawableArr7 = PhotoViewer.i9;
                                                if (!hwc.h(i4).p()) {
                                                    new z19(photoViewer2.o4, 3, true).show();
                                                    break;
                                                } else {
                                                    new d61(photoViewer2.i0, cb3Var2).c(xo6.M0(2131754481, null)).j();
                                                    pq7.v1(i4).n0(true);
                                                    e eVar2 = photoViewer2.o4;
                                                    if (eVar2 instanceof yx1) {
                                                        yx1 yx1Var2 = (yx1) eVar2;
                                                        yx1Var2.hb(photoViewer2.V4);
                                                        yx1Var2.jb(photoViewer2.V4);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (photoViewer.V4.b1) {
                                J.b(R.drawable.msg_info, xo6.M0(2131754939, null), new bj8(photoViewer, cb3Var, (byte) 7), false);
                                if ((photoViewer.o4 instanceof yx1) && !pq7.v1(i3).R3()) {
                                    J.k();
                                    final byte b6 = 1;
                                    J.b(R.drawable.msg_cancel, xo6.M0(2131745881, null), new Runnable() { // from class: ar8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b62 = b6;
                                            cb3 cb3Var2 = cb3Var;
                                            int i4 = i3;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b62) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.i9;
                                                    if (!hwc.h(i4).p()) {
                                                        new z19(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new d61(photoViewer2.i0, cb3Var2).c(xo6.M0(2131754481, null)).j();
                                                        pq7.v1(i4).n0(true);
                                                        e eVar = photoViewer2.o4;
                                                        if (eVar instanceof yx1) {
                                                            yx1 yx1Var = (yx1) eVar;
                                                            yx1Var.hb(photoViewer2.V4);
                                                            yx1Var.jb(photoViewer2.V4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.i9;
                                                    if (!hwc.h(i4).p()) {
                                                        new z19(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new d61(photoViewer2.i0, cb3Var2).c(xo6.M0(2131754481, null)).j();
                                                        pq7.v1(i4).n0(true);
                                                        e eVar2 = photoViewer2.o4;
                                                        if (eVar2 instanceof yx1) {
                                                            yx1 yx1Var2 = (yx1) eVar2;
                                                            yx1Var2.hb(photoViewer2.V4);
                                                            yx1Var2.jb(photoViewer2.V4);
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
                        g76 M = J.M();
                        c8 c8Var = new c8(0, cb3Var, photoViewer.I, true, false);
                        c8Var.setItemHeight(44);
                        c8Var.k(xo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                        c8Var.getTextView().setPadding(xo6.a0 ? 0 : cn.M(40.0f), 0, xo6.a0 ? cn.M(40.0f) : 0, 0);
                        c8Var.setOnClickListener(new jq1(J, b3));
                        M.r(c8Var, mgf.o(-1, -2));
                        M.r(new l8(photoViewer.I, cb3Var), mgf.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str2 = photoViewer.V4.T0;
                        if (str2 != null && !TextUtils.equals(cn.L0(str2, false), pq7.v1(photoViewer.X).S2)) {
                            TextView textView = new TextView(photoViewer.I);
                            n9c.X(textView, l8c.Rc, cb3Var);
                            textView.setTextSize(1, 14.0f);
                            textView.setPadding(cn.M(18.0f), cn.M(10.0f), cn.M(18.0f), cn.M(10.0f));
                            textView.setMaxWidth(cn.M(300.0f));
                            Uri parse = Uri.parse(photoViewer.V4.T0);
                            textView.setText(m31.x(parse, null, null, m31.a(parse.getHost()), null));
                            int i4 = l8c.C5;
                            l4a W = l8c.W(photoViewer.z0(i4), 0, photoViewer.V4.X0 == null ? 6 : 0);
                            j9c M2 = n9c.M(i4);
                            textView.setBackground(W);
                            n9c.j(textView, W, null, M2, cb3Var);
                            textView.setOnClickListener(new r46(photoViewer, J, b2));
                            textView.setOnLongClickListener(new u0(photoViewer, cb3Var, b5));
                            arrayList.add(textView);
                        }
                        if (photoViewer.V4.W0 != null) {
                            TextView textView2 = new TextView(photoViewer.I);
                            n9c.X(textView2, l8c.y8, cb3Var);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setPadding(cn.M(18.0f), cn.M(10.0f), cn.M(18.0f), cn.M(10.0f));
                            textView2.setMaxWidth(cn.M(300.0f));
                            textView2.setText(photoViewer.V4.W0);
                            int i5 = l8c.C5;
                            l4a W2 = l8c.W(photoViewer.z0(i5), 0, photoViewer.V4.X0 == null ? 6 : 0);
                            j9c M3 = n9c.M(i5);
                            textView2.setBackground(W2);
                            n9c.j(textView2, W2, null, M3, cb3Var);
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: zq8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b7 = b4;
                                    cb3 cb3Var2 = cb3Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b7) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.i9;
                                            if (cn.g(photoViewer2.V4.W0)) {
                                                new d61(p41.a(photoViewer2.I), cb3Var2).i(xo6.M0(2131743640, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.i9;
                                            if (cn.g(photoViewer2.V4.X0)) {
                                                new d61(p41.a(photoViewer2.I), cb3Var2).i(xo6.M0(2131743640, null)).j();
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
                            n9c.X(textView3, l8c.y8, cb3Var);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setPadding(cn.M(18.0f), cn.M(10.0f), cn.M(18.0f), cn.M(10.0f));
                            textView3.setMaxWidth(cn.M(300.0f));
                            textView3.setText(photoViewer.V4.X0);
                            int i6 = l8c.C5;
                            l4a W3 = l8c.W(photoViewer.z0(i6), 0, 6);
                            j9c M4 = n9c.M(i6);
                            textView3.setBackground(W3);
                            n9c.j(textView3, W3, null, M4, cb3Var);
                            final byte b7 = 1;
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: zq8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b72 = b7;
                                    cb3 cb3Var2 = cb3Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b72) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.i9;
                                            if (cn.g(photoViewer2.V4.W0)) {
                                                new d61(p41.a(photoViewer2.I), cb3Var2).i(xo6.M0(2131743640, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.i9;
                                            if (cn.g(photoViewer2.V4.X0)) {
                                                new d61(p41.a(photoViewer2.I), cb3Var2).i(xo6.M0(2131743640, null)).j();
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
                                n9c.h(l8c.X6, cb3Var, frameLayout);
                                i = -1;
                                LinearLayout.LayoutParams o = mgf.o(-1, 1);
                                o.height = 1;
                                M.r(frameLayout, o);
                            } else {
                                i = -1;
                            }
                            M.r(view2, mgf.o(i, -2));
                        }
                        J.b(R.drawable.msg_channel, xo6.M0(2131744698, null), new u30(J, M, (byte) 8), false);
                        if (!hwc.h(i3).p()) {
                            J.b(R.drawable.msg_block2, xo6.M0(2131748962, null), new Runnable() { // from class: ar8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b4;
                                    cb3 cb3Var2 = cb3Var;
                                    int i42 = i3;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b62) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.i9;
                                            if (!hwc.h(i42).p()) {
                                                new z19(photoViewer2.o4, 3, true).show();
                                                break;
                                            } else {
                                                new d61(photoViewer2.i0, cb3Var2).c(xo6.M0(2131754481, null)).j();
                                                pq7.v1(i42).n0(true);
                                                e eVar = photoViewer2.o4;
                                                if (eVar instanceof yx1) {
                                                    yx1 yx1Var = (yx1) eVar;
                                                    yx1Var.hb(photoViewer2.V4);
                                                    yx1Var.jb(photoViewer2.V4);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.i9;
                                            if (!hwc.h(i42).p()) {
                                                new z19(photoViewer2.o4, 3, true).show();
                                                break;
                                            } else {
                                                new d61(photoViewer2.i0, cb3Var2).c(xo6.M0(2131754481, null)).j();
                                                pq7.v1(i42).n0(true);
                                                e eVar2 = photoViewer2.o4;
                                                if (eVar2 instanceof yx1) {
                                                    yx1 yx1Var2 = (yx1) eVar2;
                                                    yx1Var2.hb(photoViewer2.V4);
                                                    yx1Var2.jb(photoViewer2.V4);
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
                fi7 fi7Var4 = photoViewer.V4;
                if (fi7Var4 != null && fi7Var4.N2(true)) {
                    tl2 tl2Var = photoViewer.N0;
                    fi7 fi7Var5 = photoViewer.V4;
                    LinearLayout linearLayout = tl2Var.b;
                    if (fi7Var5 != null && (message = fi7Var5.k) != null && message.media != null && fi7Var5.N2(true)) {
                        int i8 = fi7Var5.K1;
                        TLRPC.MessageMedia messageMedia = fi7Var5.k.media;
                        ArrayList X = m2d.X(i8, messageMedia.document, messageMedia.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i9 = 0;
                        while (i9 < X.size()) {
                            j2d j2dVar2 = (j2d) X.get(i9);
                            l2d a = j2dVar2.a();
                            Object[] objArr = new Object[i2];
                            objArr[0] = Integer.valueOf(j2dVar2.b());
                            String concat = xo6.a0(null, null, 2131746012, objArr).concat(j2dVar2.a ? " (" + xo6.M0(2131746011, null) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                j2dVar = j2dVar2;
                                spannableStringBuilder.append(cn.j0(a.g.size, false, false));
                                spannableStringBuilder.append(xo6.M0(2131746015, null));
                            } else {
                                j2dVar = j2dVar2;
                                SpannableString spannableString = new SpannableString("s ");
                                pr2 pr2Var = new pr2(R.drawable.msg_mini_arrow_mediabold, 0);
                                pr2Var.w = 90.0f;
                                float M5 = cn.M(1.0f);
                                pr2Var.r = f;
                                pr2Var.s = M5;
                                pr2Var.K = 0.85f;
                                spannableString.setSpan(pr2Var, 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append(cn.j0(a.g.size, false, false));
                            }
                            c8 c = t7.c(false, false, linearLayout, 0, concat, false, null);
                            c.setSubtext(spannableStringBuilder);
                            c.d(-328966, -328966);
                            c.b.setPadding(0, 0, 0, 0);
                            c.setOnClickListener(new b0(tl2Var, fi7Var5, j2dVar, b2));
                            c.setSelectorColor(268435455);
                            i9++;
                            f = 0.0f;
                            i2 = 1;
                        }
                        photoViewer.x0.b();
                        break;
                    }
                }
                p40 p40Var = photoViewer.J;
                if (p40Var != null && p40Var.getActionBarMenuOnItemClick() != null) {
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
                photoViewer.C(false, false);
                Activity activity2 = photoViewer.H;
                if (activity2 instanceof LaunchActivity) {
                    ((LaunchActivity) activity2).v0(new g8b(), false, true);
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
