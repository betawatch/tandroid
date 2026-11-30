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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mc8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ mc8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0210, code lost:
    
        if (r4.startsWith("https://" + ce7.s1(r0.U).N2) == false) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x047e  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        ef8 ef8Var;
        float f;
        float f2;
        int i;
        TLRPC.Message message;
        byte b = this.a;
        String str = null;
        float f3 = 0.0f;
        byte b2 = 2;
        final byte b3 = 0;
        final PhotoViewer photoViewer = this.b;
        final byte b4 = 1;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.d9;
                float f4 = -photoViewer.D1.b.getStateOrientation();
                if (Math.abs(f4) > 180.0f) {
                    f4 = f4 < 0.0f ? f4 + 360.0f : -(360.0f - f4);
                }
                photoViewer.K(f4, photoViewer.D1.b.getStateMirror(), new yb8(photoViewer, (byte) 27));
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.d9;
                if (!photoViewer.f2 && !photoViewer.K0()) {
                    photoViewer.V1();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.d9;
                if (!photoViewer.K0() && (ef8Var = photoViewer.d) != null && ef8Var.d() != null && !photoViewer.d.d().isEmpty()) {
                    photoViewer.A2(!photoViewer.L, true);
                    break;
                }
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.d9;
                photoViewer.Y0(true);
                photoViewer.v(0, true);
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.d9;
                y57 y57Var = photoViewer.S4;
                if (y57Var == null || !y57Var.q4()) {
                    if (photoViewer.G.v0.a()) {
                        photoViewer.p0.U(null, null);
                        break;
                    }
                } else {
                    y57 y57Var2 = photoViewer.S4;
                    if (y57Var2 != null && y57Var2.q4() && photoViewer.p0.getAlpha() > 0.5f) {
                        final int i2 = photoViewer.S4.K1;
                        final g63 g63Var = new g63();
                        gv5 J = gv5.J(photoViewer.f0, g63Var, photoViewer.p0, true);
                        J.d0(0.0f, -gl.M(46.0f));
                        J.Y(5);
                        y57 y57Var3 = photoViewer.S4;
                        if (y57Var3.W0 == null && y57Var3.X0 == null) {
                            String str2 = y57Var3.T0;
                            if (str2 != null) {
                                break;
                            }
                            if (!pdc.h(i2).p() && !ce7.s1(photoViewer.U).M3() && !photoViewer.S4.b1) {
                                J.b(R.drawable.msg_block2, sc6.M0(2131749069, null), new Runnable() { // from class: dc8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b3;
                                        g63 g63Var2 = g63Var;
                                        int i3 = i2;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b5) {
                                            case 0:
                                                Drawable[] drawableArr6 = PhotoViewer.d9;
                                                if (!pdc.h(i3).p()) {
                                                    new an8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new e31(photoViewer2.f0, g63Var2).c(sc6.M0(2131754481, null)).j();
                                                    ce7.s1(i3).n0(true);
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
                                                Drawable[] drawableArr7 = PhotoViewer.d9;
                                                if (!pdc.h(i3).p()) {
                                                    new an8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new e31(photoViewer2.f0, g63Var2).c(sc6.M0(2131754481, null)).j();
                                                    ce7.s1(i3).n0(true);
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
                                J.b(R.drawable.msg_info, sc6.M0(2131754939, null), new b48(photoViewer, g63Var, (byte) 7), false);
                                if ((photoViewer.l4 instanceof cv1) && !ce7.s1(i2).M3()) {
                                    J.k();
                                    J.b(R.drawable.msg_cancel, sc6.M0(2131746039, null), new Runnable() { // from class: dc8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b5 = b4;
                                            g63 g63Var2 = g63Var;
                                            int i3 = i2;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b5) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.d9;
                                                    if (!pdc.h(i3).p()) {
                                                        new an8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new e31(photoViewer2.f0, g63Var2).c(sc6.M0(2131754481, null)).j();
                                                        ce7.s1(i3).n0(true);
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
                                                    Drawable[] drawableArr7 = PhotoViewer.d9;
                                                    if (!pdc.h(i3).p()) {
                                                        new an8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new e31(photoViewer2.f0, g63Var2).c(sc6.M0(2131754481, null)).j();
                                                        ce7.s1(i3).n0(true);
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
                            if (J.A() > 0) {
                                J.c0();
                                break;
                            }
                        }
                        gv5 M = J.M();
                        a8 a8Var = new a8(0, g63Var, photoViewer.F, true, false);
                        a8Var.setItemHeight(44);
                        a8Var.j(sc6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                        a8Var.getTextView().setPadding(sc6.a0 ? 0 : gl.M(40.0f), 0, sc6.a0 ? gl.M(40.0f) : 0, 0);
                        a8Var.setOnClickListener(new sn1(J, b2));
                        M.r(a8Var, que.o(-1, -2));
                        M.r(new j8(photoViewer.F, g63Var), que.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str3 = photoViewer.S4.T0;
                        if (str3 != null) {
                            f = 300.0f;
                            if (!TextUtils.equals(gl.K0(str3, false), ce7.s1(photoViewer.U).N2)) {
                                TextView textView = new TextView(photoViewer.F);
                                nrb.X(textView, pqb.Xc, g63Var);
                                textView.setTextSize(1, 14.0f);
                                f2 = 10.0f;
                                textView.setPadding(gl.M(18.0f), gl.M(10.0f), gl.M(18.0f), gl.M(10.0f));
                                textView.setMaxWidth(gl.M(300.0f));
                                Uri parse = Uri.parse(photoViewer.S4.T0);
                                textView.setText(n01.x(parse, null, null, n01.a(parse.getHost()), null));
                                int i3 = pqb.I5;
                                hf0 Y = pqb.Y(photoViewer.y0(i3), 0, photoViewer.S4.X0 == null ? 6 : 0);
                                jrb M2 = nrb.M(i3);
                                textView.setBackground(Y);
                                nrb.j(textView, Y, null, M2, g63Var);
                                textView.setOnClickListener(new vw5(photoViewer, J, (byte) 21));
                                textView.setOnLongClickListener(new v0(photoViewer, g63Var, (byte) 4));
                                arrayList.add(textView);
                                if (photoViewer.S4.W0 != null) {
                                    TextView textView2 = new TextView(photoViewer.F);
                                    nrb.X(textView2, pqb.E8, g63Var);
                                    textView2.setTextSize(1, 14.0f);
                                    textView2.setPadding(gl.M(18.0f), gl.M(f2), gl.M(18.0f), gl.M(f2));
                                    textView2.setMaxWidth(gl.M(f));
                                    textView2.setText(photoViewer.S4.W0);
                                    int i4 = pqb.I5;
                                    hf0 Y2 = pqb.Y(photoViewer.y0(i4), 0, photoViewer.S4.X0 == null ? 6 : 0);
                                    jrb M3 = nrb.M(i4);
                                    textView2.setBackground(Y2);
                                    nrb.j(textView2, Y2, null, M3, g63Var);
                                    textView2.setOnClickListener(new View.OnClickListener() { // from class: cc8
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view2) {
                                            byte b5 = b3;
                                            g63 g63Var2 = g63Var;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b5) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.d9;
                                                    if (gl.g(photoViewer2.S4.W0)) {
                                                        new e31(p11.a(photoViewer2.F), g63Var2).i(sc6.M0(2131743839, null)).j();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.d9;
                                                    if (gl.g(photoViewer2.S4.X0)) {
                                                        new e31(p11.a(photoViewer2.F), g63Var2).i(sc6.M0(2131743839, null)).j();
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
                                    nrb.X(textView3, pqb.E8, g63Var);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setPadding(gl.M(18.0f), gl.M(f2), gl.M(18.0f), gl.M(f2));
                                    textView3.setMaxWidth(gl.M(f));
                                    textView3.setText(photoViewer.S4.X0);
                                    int i5 = pqb.I5;
                                    hf0 Y3 = pqb.Y(photoViewer.y0(i5), 0, 6);
                                    jrb M4 = nrb.M(i5);
                                    textView3.setBackground(Y3);
                                    nrb.j(textView3, Y3, null, M4, g63Var);
                                    textView3.setOnClickListener(new View.OnClickListener() { // from class: cc8
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view2) {
                                            byte b5 = b4;
                                            g63 g63Var2 = g63Var;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b5) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.d9;
                                                    if (gl.g(photoViewer2.S4.W0)) {
                                                        new e31(p11.a(photoViewer2.F), g63Var2).i(sc6.M0(2131743839, null)).j();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.d9;
                                                    if (gl.g(photoViewer2.S4.X0)) {
                                                        new e31(p11.a(photoViewer2.F), g63Var2).i(sc6.M0(2131743839, null)).j();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    arrayList.add(textView3);
                                }
                                for (i = 0; i < arrayList.size(); i++) {
                                    View view2 = (View) arrayList.get(i);
                                    if (i > 0) {
                                        FrameLayout frameLayout = new FrameLayout(photoViewer.F);
                                        nrb.h(pqb.d7, g63Var, frameLayout);
                                        LinearLayout.LayoutParams o = que.o(-1, 1);
                                        o.height = 1;
                                        M.r(frameLayout, o);
                                    }
                                    M.r(view2, que.o(-1, -2));
                                }
                                J.b(R.drawable.msg_channel, sc6.M0(2131744897, null), new b10(J, M, (byte) 7), false);
                                if (!pdc.h(i2).p()) {
                                    J.b(R.drawable.msg_block2, sc6.M0(2131749069, null), new Runnable() { // from class: dc8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b5 = b3;
                                            g63 g63Var2 = g63Var;
                                            int i32 = i2;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b5) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.d9;
                                                    if (!pdc.h(i32).p()) {
                                                        new an8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new e31(photoViewer2.f0, g63Var2).c(sc6.M0(2131754481, null)).j();
                                                        ce7.s1(i32).n0(true);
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
                                                    Drawable[] drawableArr7 = PhotoViewer.d9;
                                                    if (!pdc.h(i32).p()) {
                                                        new an8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new e31(photoViewer2.f0, g63Var2).c(sc6.M0(2131754481, null)).j();
                                                        ce7.s1(i32).n0(true);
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
                                if (J.A() > 0) {
                                }
                            }
                        } else {
                            f = 300.0f;
                        }
                        f2 = 10.0f;
                        if (photoViewer.S4.W0 != null) {
                        }
                        if (photoViewer.S4.X0 != null) {
                        }
                        while (i < arrayList.size()) {
                        }
                        J.b(R.drawable.msg_channel, sc6.M0(2131744897, null), new b10(J, M, (byte) 7), false);
                        if (!pdc.h(i2).p()) {
                        }
                        if (photoViewer.S4.b1) {
                        }
                        if (J.A() > 0) {
                        }
                    }
                }
                break;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.d9;
                y57 y57Var4 = photoViewer.S4;
                if (y57Var4 != null && y57Var4.D2(true)) {
                    lh2 lh2Var = photoViewer.K0;
                    y57 y57Var5 = photoViewer.S4;
                    LinearLayout linearLayout = lh2Var.b;
                    if (y57Var5 != null && (message = y57Var5.k) != null && message.media != null && y57Var5.D2(true)) {
                        int i6 = y57Var5.K1;
                        TLRPC.MessageMedia messageMedia = y57Var5.k.media;
                        ArrayList X = bic.X(i6, messageMedia.document, messageMedia.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i7 = 0;
                        while (i7 < X.size()) {
                            yhc yhcVar = (yhc) X.get(i7);
                            aic a = yhcVar.a();
                            String concat = sc6.a0(str, str, 2131746170, Integer.valueOf(yhcVar.b())).concat(yhcVar.a ? " (" + sc6.M0(2131746169, str) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                spannableStringBuilder.append(gl.j0(a.g.size, false, false));
                                spannableStringBuilder.append(sc6.M0(2131746173, str));
                            } else {
                                SpannableString spannableString = new SpannableString("s ");
                                fn2 fn2Var = new fn2(R.drawable.msg_mini_arrow_mediabold, 0);
                                fn2Var.w = 90.0f;
                                float M5 = gl.M(1.0f);
                                fn2Var.r = f3;
                                fn2Var.s = M5;
                                fn2Var.H = 0.85f;
                                spannableString.setSpan(fn2Var, 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append(gl.j0(a.g.size, false, false));
                            }
                            a8 c = r7.c(false, false, linearLayout, 0, concat, false, null);
                            c.setSubtext(spannableStringBuilder);
                            c.d(-328966, -328966);
                            c.b.setPadding(0, 0, 0, 0);
                            c.setOnClickListener(new c0(lh2Var, y57Var5, yhcVar, (byte) 24));
                            c.setSelectorColor(268435455);
                            i7++;
                            str = null;
                            f3 = 0.0f;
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
                Drawable[] drawableArr7 = PhotoViewer.d9;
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
                Drawable[] drawableArr8 = PhotoViewer.d9;
                photoViewer.p0.p();
                photoViewer.A(false, false);
                Activity activity2 = photoViewer.E;
                if (activity2 instanceof LaunchActivity) {
                    ((LaunchActivity) activity2).u0(new ira(), false, true);
                    break;
                }
                break;
            default:
                Drawable[] drawableArr9 = PhotoViewer.d9;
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
