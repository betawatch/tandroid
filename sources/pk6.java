// default package

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pk6 implements qhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kr7 b;

    public /* synthetic */ pk6(kr7 kr7Var, byte b) {
        this.a = b;
        this.b = kr7Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:114|(11:116|117|118|119|(1:121)(2:132|(1:134)(2:(1:169)(6:140|(1:150)|151|(2:153|(1:155)(2:156|(1:158)))|159|(2:161|(1:163))(2:165|(1:168)))|164))|122|123|124|125|(1:127)|128)|172|119|(0)(0)|122|123|124|125|(0)|128) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0293  */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // qhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        final String str;
        final boolean z2;
        z77 z77Var;
        z77 z77Var2;
        boolean z3;
        qx0 qx0Var;
        int i3;
        dm2 dm2Var;
        byte b = this.a;
        byte b2 = 3;
        kr7 kr7Var = this.b;
        switch (b) {
            case 0:
                wk6 wk6Var = (wk6) kr7Var;
                Long l = (Long) obj;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj2;
                String str2 = (String) obj3;
                t96 t96Var = wk6Var.n;
                xk6 xk6Var = wk6Var.h0;
                wk6Var.g0 = null;
                wk6Var.f0 = false;
                if (str2 == null || (!"EMPTY".equals(str2) && !"CANCELLED".equals(str2))) {
                    if (l.longValue() != 0 && (xk6Var.getParentActivity() instanceof LaunchActivity)) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            dgc h = dgc.h(i4);
                            if (h.o() && h.e() == l.longValue() && ConnectionsManager.getInstance(i4).isTestBackend() == xk6Var.F) {
                                if (dgc.t0 != i4) {
                                    ((LaunchActivity) xk6Var.getParentActivity()).N0(i4);
                                }
                                xk6Var.finishFragment();
                                xk6Var.y1(false, true);
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (!str2.contains("SESSION_PASSWORD_NEEDED")) {
                            boolean z4 = r11.a;
                            p31.b0(xk6Var).f0(str2, false);
                            break;
                        } else {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i = ((e) xk6Var).currentAccount;
                            ConnectionsManager.getInstance(i).sendRequest(getpassword, new qk6(wk6Var, (byte) 1), 10);
                        }
                    }
                    if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                        xk6Var.C1((TLRPC.TL_auth_authorization) auth_authorization, false);
                        break;
                    }
                } else if (t96Var != null && "CANCELLED".equals(str2)) {
                    t96Var.setText(gl.E2(gl.O2(ue6.M0(2131744550, null), -1, 0, new lk6(wk6Var, b2), null), true));
                    break;
                }
                break;
            case 1:
                final PhotoViewer photoViewer = (PhotoViewer) kr7Var;
                final ClickableSpan clickableSpan = (ClickableSpan) obj;
                final TextView textView = (TextView) obj2;
                Runnable runnable = (Runnable) obj3;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    yx0 yx0Var = new yx0(1, photoViewer.w2, (Context) photoViewer.E, false);
                    yx0Var.o0(-14933463);
                    yx0Var.H(-14933463);
                    if (url.startsWith("video?")) {
                        try {
                            i2 = Integer.parseInt(url.substring(url.indexOf(63) + 1));
                        } catch (Throwable unused) {
                        }
                        if (!url.startsWith("mailto:")) {
                            str = url.substring(7);
                            z2 = false;
                            z3 = 1;
                        } else if (url.startsWith("tel:")) {
                            str = url.substring(4);
                            z2 = true;
                            z3 = 1;
                        } else {
                            if (i2 < 0 || (z77Var = photoViewer.S4) == null || z77Var.r1) {
                                z = true;
                            } else {
                                if (!z77.K4(z77Var.k) && !photoViewer.S4.g4() && !z77.Q4(photoViewer.S4.k) && !photoViewer.S4.I3() && (z77Var2 = photoViewer.S4.C) != null) {
                                    z77Var = z77Var2;
                                }
                                long B0 = z77.B0(z77Var.k);
                                int e1 = z77Var.e1();
                                TLRPC.MessageFwdHeader messageFwdHeader = z77Var.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                                    if (peer != null) {
                                        B0 = z77.B1(peer);
                                        e1 = z77Var.k.fwd_from.saved_from_msg_id;
                                    } else {
                                        TLRPC.Peer peer2 = messageFwdHeader.from_id;
                                        if (peer2 != null) {
                                            B0 = z77.B1(peer2);
                                            e1 = z77Var.k.fwd_from.channel_post;
                                        }
                                    }
                                }
                                boolean y = bh3.y(B0);
                                int i5 = photoViewer.U;
                                boolean z5 = true;
                                if (y) {
                                    String K = ae2.K(fg7.s1(i5).M0(Long.valueOf(-B0)), false);
                                    z = z5;
                                    if (K != null) {
                                        url = "https://t.me/" + K + "/" + e1 + "?t=" + gl.o0(i2);
                                        z = z5;
                                    }
                                } else {
                                    TLRPC.User X1 = fg7.s1(i5).X1(Long.valueOf(B0));
                                    String p = rgc.p(X1);
                                    z = z5;
                                    z = z5;
                                    if (X1 != null && p != null) {
                                        url = "https://t.me/" + p + "/" + e1 + "?t=" + gl.o0(i2);
                                        z = z5;
                                    }
                                }
                            }
                            str = url;
                            z2 = false;
                            z3 = z;
                        }
                        yx0Var.O = str;
                        yx0Var.P = false;
                        String M0 = ue6.M0(2131747531, null);
                        String M02 = ue6.M0(2131751719, null);
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[0] = M0;
                        charSequenceArr[z3] = M02;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: xe8
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i6) {
                                Drawable[] drawableArr2 = PhotoViewer.e9;
                                PhotoViewer photoViewer2 = PhotoViewer.this;
                                if (i6 == 0) {
                                    photoViewer2.b1(clickableSpan, textView);
                                    return;
                                }
                                if (i6 == 1) {
                                    String str3 = str;
                                    gl.g(str3);
                                    String M03 = z2 ? ue6.M0(2131747009, "PhoneCopied") : str3.startsWith("#") ? ue6.M0(2131749108, "HashtagCopied") : str3.startsWith("@") ? ue6.M0(2131743307, "UsernameCopied") : ue6.M0(2131748664, "LinkCopied");
                                    if (gl.D3()) {
                                        new p31(photoViewer2.f0, photoViewer2.w2).Q(R.raw.voip_invite, 36, M03).j();
                                    }
                                }
                            }
                        };
                        yx0Var.L = charSequenceArr;
                        yx0Var.K = onClickListener;
                        yx0Var.G0 = new td(runnable, (byte) 2);
                        yx0Var.s = z3;
                        yx0Var.show();
                        photoViewer.f0.performHapticFeedback(0, 2);
                        yx0Var.s0(0, -1, -1);
                        yx0Var.s0(1, -1, -1);
                        yx0Var.o0(-14933463);
                        qx0Var = yx0Var.k0;
                        if (qx0Var != null) {
                            qx0Var.setTextColor(-7697782);
                        }
                        yx0Var.g0 = true;
                        yx0Var.h = true;
                        gl.p3(yx0Var, -14933463, false, null);
                        gl.j3(yx0Var, false);
                        yx0Var.s = true;
                        break;
                    }
                    i2 = -1;
                    if (!url.startsWith("mailto:")) {
                    }
                    yx0Var.O = str;
                    yx0Var.P = false;
                    String M03 = ue6.M0(2131747531, null);
                    String M022 = ue6.M0(2131751719, null);
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = M03;
                    charSequenceArr2[z3] = M022;
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: xe8
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i6) {
                            Drawable[] drawableArr2 = PhotoViewer.e9;
                            PhotoViewer photoViewer2 = PhotoViewer.this;
                            if (i6 == 0) {
                                photoViewer2.b1(clickableSpan, textView);
                                return;
                            }
                            if (i6 == 1) {
                                String str3 = str;
                                gl.g(str3);
                                String M032 = z2 ? ue6.M0(2131747009, "PhoneCopied") : str3.startsWith("#") ? ue6.M0(2131749108, "HashtagCopied") : str3.startsWith("@") ? ue6.M0(2131743307, "UsernameCopied") : ue6.M0(2131748664, "LinkCopied");
                                if (gl.D3()) {
                                    new p31(photoViewer2.f0, photoViewer2.w2).Q(R.raw.voip_invite, 36, M032).j();
                                }
                            }
                        }
                    };
                    yx0Var.L = charSequenceArr2;
                    yx0Var.K = onClickListener2;
                    yx0Var.G0 = new td(runnable, (byte) 2);
                    yx0Var.s = z3;
                    yx0Var.show();
                    photoViewer.f0.performHapticFeedback(0, 2);
                    yx0Var.s0(0, -1, -1);
                    yx0Var.s0(1, -1, -1);
                    yx0Var.o0(-14933463);
                    qx0Var = yx0Var.k0;
                    if (qx0Var != null) {
                    }
                    yx0Var.g0 = true;
                    yx0Var.h = true;
                    gl.p3(yx0Var, -14933463, false, null);
                    gl.j3(yx0Var, false);
                    yx0Var.s = true;
                } else if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                vgb vgbVar = (vgb) kr7Var;
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj3;
                if (vgbVar.g0 == 0 && arrayList != null && !arrayList.isEmpty() && vgbVar.q2 == null && !vgbVar.X && vgbVar.I()) {
                    vgbVar.I1 = null;
                    vgbVar.J1 = null;
                    vgbVar.K1 = null;
                    if (bool.booleanValue()) {
                        if (arrayList.size() + vgbVar.B0.getFilledCount() > vgbVar.B0.getTotalCount()) {
                            int size = arrayList.size() + vgbVar.B0.getFilledCount();
                            ArrayList a = dm2.a();
                            int size2 = a.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj4 = a.get(i6);
                                    i6++;
                                    dm2Var = (dm2) obj4;
                                    if (dm2Var.e.size() >= size) {
                                    }
                                } else {
                                    dm2Var = null;
                                }
                            }
                            jgb jgbVar = vgbVar.B0;
                            if (dm2Var == null) {
                                jgbVar.o(null);
                                vgbVar.B0.b();
                                vgbVar.J0.setSelected((dm2) null);
                                agb agbVar = vgbVar.C0;
                                if (agbVar != null) {
                                    agbVar.recordHevc = !vgbVar.B0.i();
                                }
                                vgbVar.J0.a(false, true);
                                vgbVar.m0(true);
                                break;
                            } else {
                                vgbVar.A0 = dm2Var;
                                jgbVar.o(dm2Var);
                                vgbVar.J0.setSelected(dm2Var);
                                int indexOf = dm2.a().indexOf(dm2Var);
                                if (indexOf >= 0) {
                                    vgbVar.J0.a.z0(indexOf);
                                }
                                agb agbVar2 = vgbVar.C0;
                                if (agbVar2 != null) {
                                    agbVar2.recordHevc = !vgbVar.B0.i();
                                }
                                vgbVar.H0.setDrawable(new em2(dm2Var, false));
                                vgbVar.c0(vgbVar.I0, vgbVar.J0.e, true);
                                vgbVar.P0.e(true, vgbVar.B0.i() ? vgbVar.B0.getFilledProgress() : 0.0f);
                            }
                        }
                    }
                    vgbVar.M1 = true;
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            ddb l2 = ddb.l((rr6) arrayList.get(i7));
                            l2.M0 = (Bitmap) arrayList2.get(i7);
                            l2.J0 = vgbVar.w0;
                            l2.K0 = vgbVar.x0;
                            l2.z();
                            if (!bool.booleanValue()) {
                                if (vgbVar.L1 == null) {
                                    vgbVar.L1 = l2;
                                } else {
                                    if (vgbVar.I1 == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        vgbVar.I1 = arrayList3;
                                        arrayList3.add(vgbVar.L1);
                                    }
                                    if (vgbVar.I1.size() < 10) {
                                        vgbVar.I1.add(l2);
                                    }
                                }
                                i7++;
                            } else if (vgbVar.B0.l(l2)) {
                                vgbVar.L1 = ddb.a(vgbVar.B0.getLayout(), vgbVar.B0.getContent());
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (vgbVar.I1 != null) {
                        vgbVar.i0(false, true);
                        vgbVar.R0.a(vgbVar.P1);
                        ma9 ma9Var = vgbVar.P0;
                        boolean z6 = vgbVar.P1 == 1;
                        ma9Var.o0 = -1.0f;
                        ma9Var.p0 = z6;
                        ma9Var.invalidate();
                        vgbVar.J1 = new ArrayList();
                        vgbVar.K1 = new ArrayList();
                        for (int i8 = 0; i8 < vgbVar.I1.size(); i8 = nf4.g(i8, i8, 1, vgbVar.K1)) {
                            vgbVar.J1.add(Integer.valueOf(i8));
                        }
                        vgbVar.B0.n(null);
                        vgbVar.J0.a(false, true);
                        vgbVar.m0(true);
                        vgbVar.d(false);
                        vgbVar.J(1, true);
                        rfb rfbVar = vgbVar.e1;
                        if (rfbVar != null) {
                            ja7 ja7Var = rfbVar.h;
                            if (!rfbVar.J && !rfbVar.N && (i3 = fg7.e1().getInt("multistorieshint", 0)) < 3) {
                                fg7.e1().edit().putInt("multistorieshint", i3 + 1).apply();
                                gl.r(ja7Var);
                                rfbVar.J = true;
                                rfbVar.invalidate();
                                gl.e3(ja7Var, 5500L);
                            }
                        }
                        fw4 fw4Var = vgbVar.N0;
                        if (fw4Var != null) {
                            vgbVar.m2 = fw4Var.e.d0();
                            vgbVar.n2 = vgbVar.N0.getSelectedAlbum();
                            break;
                        }
                    } else {
                        ddb ddbVar = vgbVar.L1;
                        if (ddbVar != null) {
                            ddbVar.A();
                        }
                        vgbVar.J0.a(false, true);
                        vgbVar.m0(true);
                        vgbVar.d(false);
                        fw4 fw4Var2 = vgbVar.N0;
                        if (fw4Var2 != null) {
                            vgbVar.m2 = fw4Var2.e.d0();
                            vgbVar.n2 = vgbVar.N0.getSelectedAlbum();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
