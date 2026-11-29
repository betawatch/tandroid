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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kj6 implements mfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kp7 b;

    public /* synthetic */ kj6(kp7 kp7Var, byte b) {
        this.a = b;
        this.b = kp7Var;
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
    @Override // mfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        final String str;
        final boolean z2;
        s67 s67Var;
        s67 s67Var2;
        boolean z3;
        ey0 ey0Var;
        int i3;
        hm2 hm2Var;
        byte b = this.a;
        byte b2 = 3;
        kp7 kp7Var = this.b;
        switch (b) {
            case 0:
                qj6 qj6Var = (qj6) kp7Var;
                Long l = (Long) obj;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj2;
                String str2 = (String) obj3;
                n86 n86Var = qj6Var.n;
                rj6 rj6Var = qj6Var.h0;
                qj6Var.g0 = null;
                qj6Var.f0 = false;
                if (str2 == null || (!"EMPTY".equals(str2) && !"CANCELLED".equals(str2))) {
                    if (l.longValue() != 0 && (rj6Var.getParentActivity() instanceof LaunchActivity)) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            aec h = aec.h(i4);
                            if (h.o() && h.e() == l.longValue() && ConnectionsManager.getInstance(i4).isTestBackend() == rj6Var.F) {
                                if (aec.t0 != i4) {
                                    ((LaunchActivity) rj6Var.getParentActivity()).N0(i4);
                                }
                                rj6Var.finishFragment();
                                rj6Var.y1(false, true);
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (!str2.contains("SESSION_PASSWORD_NEEDED")) {
                            boolean z4 = f21.a;
                            d41.b0(rj6Var).f0(str2, false);
                            break;
                        } else {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i = ((e) rj6Var).currentAccount;
                            ConnectionsManager.getInstance(i).sendRequest(getpassword, new lj6(qj6Var, (byte) 1), 10);
                        }
                    }
                    if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                        rj6Var.C1((TLRPC.TL_auth_authorization) auth_authorization, false);
                        break;
                    }
                } else if (n86Var != null && "CANCELLED".equals(str2)) {
                    n86Var.setText(hm.D2(hm.N2(nd6.M0(2131744531, null), -1, 0, new hj6(qj6Var, b2), null), true));
                    break;
                }
                break;
            case 1:
                final PhotoViewer photoViewer = (PhotoViewer) kp7Var;
                final ClickableSpan clickableSpan = (ClickableSpan) obj;
                final TextView textView = (TextView) obj2;
                Runnable runnable = (Runnable) obj3;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    my0 my0Var = new my0(1, photoViewer.w2, (Context) photoViewer.E, false);
                    my0Var.t0(-14933463);
                    my0Var.K(-14933463);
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
                            if (i2 < 0 || (s67Var = photoViewer.S4) == null || s67Var.r1) {
                                z = true;
                            } else {
                                if (!s67.K4(s67Var.k) && !photoViewer.S4.g4() && !s67.Q4(photoViewer.S4.k) && !photoViewer.S4.I3() && (s67Var2 = photoViewer.S4.C) != null) {
                                    s67Var = s67Var2;
                                }
                                long B0 = s67.B0(s67Var.k);
                                int e1 = s67Var.e1();
                                TLRPC.MessageFwdHeader messageFwdHeader = s67Var.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                                    if (peer != null) {
                                        B0 = s67.B1(peer);
                                        e1 = s67Var.k.fwd_from.saved_from_msg_id;
                                    } else {
                                        TLRPC.Peer peer2 = messageFwdHeader.from_id;
                                        if (peer2 != null) {
                                            B0 = s67.B1(peer2);
                                            e1 = s67Var.k.fwd_from.channel_post;
                                        }
                                    }
                                }
                                boolean y = fh3.y(B0);
                                int i5 = photoViewer.U;
                                boolean z5 = true;
                                if (y) {
                                    String K = de2.K(ye7.t1(i5).N0(Long.valueOf(-B0)), false);
                                    z = z5;
                                    if (K != null) {
                                        url = "https://t.me/" + K + "/" + e1 + "?t=" + hm.n0(i2);
                                        z = z5;
                                    }
                                } else {
                                    TLRPC.User Y1 = ye7.t1(i5).Y1(Long.valueOf(B0));
                                    String p = nec.p(Y1);
                                    z = z5;
                                    z = z5;
                                    if (Y1 != null && p != null) {
                                        url = "https://t.me/" + p + "/" + e1 + "?t=" + hm.n0(i2);
                                        z = z5;
                                    }
                                }
                            }
                            str = url;
                            z2 = false;
                            z3 = z;
                        }
                        my0Var.P = str;
                        my0Var.Q = false;
                        String M0 = nd6.M0(2131747512, null);
                        String M02 = nd6.M0(2131751695, null);
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[0] = M0;
                        charSequenceArr[z3] = M02;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: uc8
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
                                    hm.g(str3);
                                    String M03 = z2 ? nd6.M0(2131746990, "PhoneCopied") : str3.startsWith("#") ? nd6.M0(2131749084, "HashtagCopied") : str3.startsWith("@") ? nd6.M0(2131743288, "UsernameCopied") : nd6.M0(2131748643, "LinkCopied");
                                    if (hm.C3()) {
                                        new d41(photoViewer2.f0, photoViewer2.w2).Q(R.raw.voip_invite, 36, M03).j();
                                    }
                                }
                            }
                        };
                        my0Var.M = charSequenceArr;
                        my0Var.L = onClickListener;
                        my0Var.I0 = new ue(runnable, (byte) 2);
                        my0Var.w = z3;
                        my0Var.show();
                        photoViewer.f0.performHapticFeedback(0, 2);
                        my0Var.x0(0, -1, -1);
                        my0Var.x0(1, -1, -1);
                        my0Var.t0(-14933463);
                        ey0Var = my0Var.m0;
                        if (ey0Var != null) {
                            ey0Var.setTextColor(-7697782);
                        }
                        my0Var.i0 = true;
                        my0Var.n = true;
                        hm.o3(my0Var, -14933463, false, null);
                        hm.i3(my0Var, false);
                        my0Var.w = true;
                        break;
                    }
                    i2 = -1;
                    if (!url.startsWith("mailto:")) {
                    }
                    my0Var.P = str;
                    my0Var.Q = false;
                    String M03 = nd6.M0(2131747512, null);
                    String M022 = nd6.M0(2131751695, null);
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = M03;
                    charSequenceArr2[z3] = M022;
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: uc8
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
                                hm.g(str3);
                                String M032 = z2 ? nd6.M0(2131746990, "PhoneCopied") : str3.startsWith("#") ? nd6.M0(2131749084, "HashtagCopied") : str3.startsWith("@") ? nd6.M0(2131743288, "UsernameCopied") : nd6.M0(2131748643, "LinkCopied");
                                if (hm.C3()) {
                                    new d41(photoViewer2.f0, photoViewer2.w2).Q(R.raw.voip_invite, 36, M032).j();
                                }
                            }
                        }
                    };
                    my0Var.M = charSequenceArr2;
                    my0Var.L = onClickListener2;
                    my0Var.I0 = new ue(runnable, (byte) 2);
                    my0Var.w = z3;
                    my0Var.show();
                    photoViewer.f0.performHapticFeedback(0, 2);
                    my0Var.x0(0, -1, -1);
                    my0Var.x0(1, -1, -1);
                    my0Var.t0(-14933463);
                    ey0Var = my0Var.m0;
                    if (ey0Var != null) {
                    }
                    my0Var.i0 = true;
                    my0Var.n = true;
                    hm.o3(my0Var, -14933463, false, null);
                    hm.i3(my0Var, false);
                    my0Var.w = true;
                } else if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                seb sebVar = (seb) kp7Var;
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj3;
                if (sebVar.g0 == 0 && arrayList != null && !arrayList.isEmpty() && sebVar.q2 == null && !sebVar.X && sebVar.I()) {
                    sebVar.I1 = null;
                    sebVar.J1 = null;
                    sebVar.K1 = null;
                    if (bool.booleanValue()) {
                        if (arrayList.size() + sebVar.B0.getFilledCount() > sebVar.B0.getTotalCount()) {
                            int size = arrayList.size() + sebVar.B0.getFilledCount();
                            ArrayList a = hm2.a();
                            int size2 = a.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj4 = a.get(i6);
                                    i6++;
                                    hm2Var = (hm2) obj4;
                                    if (hm2Var.e.size() >= size) {
                                    }
                                } else {
                                    hm2Var = null;
                                }
                            }
                            geb gebVar = sebVar.B0;
                            if (hm2Var == null) {
                                gebVar.o(null);
                                sebVar.B0.b();
                                sebVar.J0.setSelected((hm2) null);
                                xdb xdbVar = sebVar.C0;
                                if (xdbVar != null) {
                                    xdbVar.recordHevc = !sebVar.B0.i();
                                }
                                sebVar.J0.a(false, true);
                                sebVar.m0(true);
                                break;
                            } else {
                                sebVar.A0 = hm2Var;
                                gebVar.o(hm2Var);
                                sebVar.J0.setSelected(hm2Var);
                                int indexOf = hm2.a().indexOf(hm2Var);
                                if (indexOf >= 0) {
                                    sebVar.J0.a.x0(indexOf);
                                }
                                xdb xdbVar2 = sebVar.C0;
                                if (xdbVar2 != null) {
                                    xdbVar2.recordHevc = !sebVar.B0.i();
                                }
                                sebVar.H0.setDrawable(new im2(hm2Var, false));
                                sebVar.c0(sebVar.I0, sebVar.J0.e, true);
                                sebVar.P0.e(true, sebVar.B0.i() ? sebVar.B0.getFilledProgress() : 0.0f);
                            }
                        }
                    }
                    sebVar.M1 = true;
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            zab l2 = zab.l((lq6) arrayList.get(i7));
                            l2.M0 = (Bitmap) arrayList2.get(i7);
                            l2.J0 = sebVar.w0;
                            l2.K0 = sebVar.x0;
                            l2.z();
                            if (!bool.booleanValue()) {
                                if (sebVar.L1 == null) {
                                    sebVar.L1 = l2;
                                } else {
                                    if (sebVar.I1 == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        sebVar.I1 = arrayList3;
                                        arrayList3.add(sebVar.L1);
                                    }
                                    if (sebVar.I1.size() < 10) {
                                        sebVar.I1.add(l2);
                                    }
                                }
                                i7++;
                            } else if (sebVar.B0.l(l2)) {
                                sebVar.L1 = zab.a(sebVar.B0.getLayout(), sebVar.B0.getContent());
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (sebVar.I1 != null) {
                        sebVar.i0(false, true);
                        sebVar.R0.a(sebVar.P1);
                        k89 k89Var = sebVar.P0;
                        boolean z6 = sebVar.P1 == 1;
                        k89Var.o0 = -1.0f;
                        k89Var.p0 = z6;
                        k89Var.invalidate();
                        sebVar.J1 = new ArrayList();
                        sebVar.K1 = new ArrayList();
                        for (int i8 = 0; i8 < sebVar.I1.size(); i8 = te4.g(i8, i8, 1, sebVar.K1)) {
                            sebVar.J1.add(Integer.valueOf(i8));
                        }
                        sebVar.B0.n(null);
                        sebVar.J0.a(false, true);
                        sebVar.m0(true);
                        sebVar.d(false);
                        sebVar.J(1, true);
                        odb odbVar = sebVar.e1;
                        if (odbVar != null) {
                            c97 c97Var = odbVar.h;
                            if (!odbVar.J && !odbVar.N && (i3 = ye7.f1().getInt("multistorieshint", 0)) < 3) {
                                ye7.f1().edit().putInt("multistorieshint", i3 + 1).apply();
                                hm.r(c97Var);
                                odbVar.J = true;
                                odbVar.invalidate();
                                hm.d3(c97Var, 5500L);
                            }
                        }
                        jv4 jv4Var = sebVar.N0;
                        if (jv4Var != null) {
                            sebVar.m2 = jv4Var.e.d0();
                            sebVar.n2 = sebVar.N0.getSelectedAlbum();
                            break;
                        }
                    } else {
                        zab zabVar = sebVar.L1;
                        if (zabVar != null) {
                            zabVar.A();
                        }
                        sebVar.J0.a(false, true);
                        sebVar.m0(true);
                        sebVar.d(false);
                        jv4 jv4Var2 = sebVar.N0;
                        if (jv4Var2 != null) {
                            sebVar.m2 = jv4Var2.e.d0();
                            sebVar.n2 = sebVar.N0.getSelectedAlbum();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
