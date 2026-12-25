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
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class uu6 implements xwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r28 b;

    public /* synthetic */ uu6(r28 r28Var, byte b) {
        this.a = b;
        this.b = r28Var;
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
    @Override // xwc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        final String str;
        final boolean z2;
        qh7 qh7Var;
        qh7 qh7Var2;
        boolean z3;
        zz0 zz0Var;
        int i3;
        pp2 pp2Var;
        byte b = this.a;
        r28 r28Var = this.b;
        switch (b) {
            case 0:
                av6 av6Var = (av6) r28Var;
                Long l = (Long) obj;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj2;
                String str2 = (String) obj3;
                tj6 tj6Var = av6Var.n;
                bv6 bv6Var = av6Var.m0;
                av6Var.l0 = null;
                av6Var.k0 = false;
                if (str2 == null || (!"EMPTY".equals(str2) && !"CANCELLED".equals(str2))) {
                    if (l.longValue() != 0 && (bv6Var.getParentActivity() instanceof LaunchActivity)) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            yuc h = yuc.h(i4);
                            if (h.o() && h.e() == l.longValue() && ConnectionsManager.getInstance(i4).isTestBackend() == bv6Var.I) {
                                if (yuc.w0 != i4) {
                                    ((LaunchActivity) bv6Var.getParentActivity()).P0(i4);
                                }
                                bv6Var.finishFragment();
                                bv6Var.O1(false, true);
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (!str2.contains("SESSION_PASSWORD_NEEDED")) {
                            boolean z4 = e41.a;
                            b61.b0(bv6Var).f0(str2, false);
                            break;
                        } else {
                            TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                            i = ((e) bv6Var).currentAccount;
                            ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new vu6(av6Var, (byte) 1), 10);
                        }
                    }
                    if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                        bv6Var.S1((TLRPC.TL_auth_authorization) auth_authorization, false);
                        break;
                    }
                } else if (tj6Var != null && "CANCELLED".equals(str2)) {
                    tj6Var.setText(cn.H2(cn.R2(uo6.M0(2131744359, null), -1, 0, new qu6(av6Var, (byte) 5), null), true));
                    break;
                }
                break;
            case 1:
                final PhotoViewer photoViewer = (PhotoViewer) r28Var;
                final ClickableSpan clickableSpan = (ClickableSpan) obj;
                final TextView textView = (TextView) obj2;
                Runnable runnable = (Runnable) obj3;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    h01 h01Var = new h01(1, photoViewer.z2, (Context) photoViewer.H, false);
                    h01Var.o0(-14933463);
                    h01Var.F(-14933463);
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
                            if (i2 < 0 || (qh7Var = photoViewer.V4) == null || qh7Var.r1) {
                                z = true;
                            } else {
                                if (!qh7.X4(qh7Var.k) && !photoViewer.V4.s4() && !qh7.d5(photoViewer.V4.k) && !photoViewer.V4.U3() && (qh7Var2 = photoViewer.V4.C) != null) {
                                    qh7Var = qh7Var2;
                                }
                                long E0 = qh7.E0(qh7Var.k);
                                int i1 = qh7Var.i1();
                                TLRPC.MessageFwdHeader messageFwdHeader = qh7Var.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                                    if (peer != null) {
                                        E0 = qh7.F1(peer);
                                        i1 = qh7Var.k.fwd_from.saved_from_msg_id;
                                    } else {
                                        TLRPC.Peer peer2 = messageFwdHeader.from_id;
                                        if (peer2 != null) {
                                            E0 = qh7.F1(peer2);
                                            i1 = qh7Var.k.fwd_from.channel_post;
                                        }
                                    }
                                }
                                boolean y = im3.y(E0);
                                int i5 = photoViewer.X;
                                boolean z5 = true;
                                if (y) {
                                    String K = fh2.K(cq7.w1(i5).O0(Long.valueOf(-E0)), false);
                                    z = z5;
                                    if (K != null) {
                                        url = "https://t.me/" + K + "/" + i1 + "?t=" + cn.o0(i2);
                                        z = z5;
                                    }
                                } else {
                                    TLRPC.User b2 = cq7.w1(i5).b2(Long.valueOf(E0));
                                    String p = lvc.p(b2);
                                    z = z5;
                                    z = z5;
                                    if (b2 != null && p != null) {
                                        url = "https://t.me/" + p + "/" + i1 + "?t=" + cn.o0(i2);
                                        z = z5;
                                    }
                                }
                            }
                            str = url;
                            z2 = false;
                            z3 = z;
                        }
                        h01Var.R = str;
                        h01Var.S = false;
                        String M0 = uo6.M0(2131747382, null);
                        String M02 = uo6.M0(2131751685, null);
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[0] = M0;
                        charSequenceArr[z3] = M02;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: jq8
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i6) {
                                Drawable[] drawableArr2 = PhotoViewer.i9;
                                PhotoViewer photoViewer2 = PhotoViewer.this;
                                if (i6 == 0) {
                                    photoViewer2.c1(clickableSpan, textView);
                                    return;
                                }
                                if (i6 == 1) {
                                    String str3 = str;
                                    cn.g(str3);
                                    String M03 = z2 ? uo6.M0(2131746860, "PhoneCopied") : str3.startsWith("#") ? uo6.M0(2131749004, "HashtagCopied") : str3.startsWith("@") ? uo6.M0(2131743114, "UsernameCopied") : uo6.M0(2131748560, "LinkCopied");
                                    if (cn.G3()) {
                                        new b61(photoViewer2.i0, photoViewer2.z2).Q(R.raw.voip_invite, 36, M03).j();
                                    }
                                }
                            }
                        };
                        h01Var.O = charSequenceArr;
                        h01Var.N = onClickListener;
                        h01Var.J0 = new rf(runnable, (byte) 2);
                        h01Var.s = z3;
                        h01Var.show();
                        photoViewer.i0.performHapticFeedback(0, 2);
                        h01Var.s0(0, -1, -1);
                        h01Var.s0(1, -1, -1);
                        h01Var.o0(-14933463);
                        zz0Var = h01Var.n0;
                        if (zz0Var != null) {
                            zz0Var.setTextColor(-7697782);
                        }
                        h01Var.j0 = true;
                        h01Var.h = true;
                        cn.s3(h01Var, -14933463, false, null);
                        cn.m3(h01Var, false);
                        h01Var.s = true;
                        break;
                    }
                    i2 = -1;
                    if (!url.startsWith("mailto:")) {
                    }
                    h01Var.R = str;
                    h01Var.S = false;
                    String M03 = uo6.M0(2131747382, null);
                    String M022 = uo6.M0(2131751685, null);
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = M03;
                    charSequenceArr2[z3] = M022;
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: jq8
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i6) {
                            Drawable[] drawableArr2 = PhotoViewer.i9;
                            PhotoViewer photoViewer2 = PhotoViewer.this;
                            if (i6 == 0) {
                                photoViewer2.c1(clickableSpan, textView);
                                return;
                            }
                            if (i6 == 1) {
                                String str3 = str;
                                cn.g(str3);
                                String M032 = z2 ? uo6.M0(2131746860, "PhoneCopied") : str3.startsWith("#") ? uo6.M0(2131749004, "HashtagCopied") : str3.startsWith("@") ? uo6.M0(2131743114, "UsernameCopied") : uo6.M0(2131748560, "LinkCopied");
                                if (cn.G3()) {
                                    new b61(photoViewer2.i0, photoViewer2.z2).Q(R.raw.voip_invite, 36, M032).j();
                                }
                            }
                        }
                    };
                    h01Var.O = charSequenceArr2;
                    h01Var.N = onClickListener2;
                    h01Var.J0 = new rf(runnable, (byte) 2);
                    h01Var.s = z3;
                    h01Var.show();
                    photoViewer.i0.performHapticFeedback(0, 2);
                    h01Var.s0(0, -1, -1);
                    h01Var.s0(1, -1, -1);
                    h01Var.o0(-14933463);
                    zz0Var = h01Var.n0;
                    if (zz0Var != null) {
                    }
                    h01Var.j0 = true;
                    h01Var.h = true;
                    cn.s3(h01Var, -14933463, false, null);
                    cn.m3(h01Var, false);
                    h01Var.s = true;
                } else if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                uub uubVar = (uub) r28Var;
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj3;
                if (uubVar.j0 == 0 && arrayList != null && !arrayList.isEmpty() && uubVar.t2 == null && !uubVar.a0 && uubVar.I()) {
                    uubVar.L1 = null;
                    uubVar.M1 = null;
                    uubVar.N1 = null;
                    if (bool.booleanValue()) {
                        if (arrayList.size() + uubVar.E0.getFilledCount() > uubVar.E0.getTotalCount()) {
                            int size = arrayList.size() + uubVar.E0.getFilledCount();
                            ArrayList a = pp2.a();
                            int size2 = a.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj4 = a.get(i6);
                                    i6++;
                                    pp2Var = (pp2) obj4;
                                    if (pp2Var.e.size() >= size) {
                                    }
                                } else {
                                    pp2Var = null;
                                }
                            }
                            iub iubVar = uubVar.E0;
                            if (pp2Var == null) {
                                iubVar.o(null);
                                uubVar.E0.b();
                                uubVar.M0.setSelected((pp2) null);
                                ztb ztbVar = uubVar.F0;
                                if (ztbVar != null) {
                                    ztbVar.recordHevc = !uubVar.E0.i();
                                }
                                uubVar.M0.a(false, true);
                                uubVar.m0(true);
                                break;
                            } else {
                                uubVar.D0 = pp2Var;
                                iubVar.o(pp2Var);
                                uubVar.M0.setSelected(pp2Var);
                                int indexOf = pp2.a().indexOf(pp2Var);
                                if (indexOf >= 0) {
                                    uubVar.M0.a.B0(indexOf);
                                }
                                ztb ztbVar2 = uubVar.F0;
                                if (ztbVar2 != null) {
                                    ztbVar2.recordHevc = !uubVar.E0.i();
                                }
                                uubVar.K0.setDrawable(new qp2(pp2Var, false));
                                uubVar.c0(uubVar.L0, uubVar.M0.e, true);
                                uubVar.S0.e(true, uubVar.E0.i() ? uubVar.E0.getFilledProgress() : 0.0f);
                            }
                        }
                    }
                    uubVar.P1 = true;
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            crb l2 = crb.l((l17) arrayList.get(i7));
                            l2.M0 = (Bitmap) arrayList2.get(i7);
                            l2.J0 = uubVar.z0;
                            l2.K0 = uubVar.A0;
                            l2.z();
                            if (!bool.booleanValue()) {
                                if (uubVar.O1 == null) {
                                    uubVar.O1 = l2;
                                } else {
                                    if (uubVar.L1 == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        uubVar.L1 = arrayList3;
                                        arrayList3.add(uubVar.O1);
                                    }
                                    if (uubVar.L1.size() < 10) {
                                        uubVar.L1.add(l2);
                                    }
                                }
                                i7++;
                            } else if (uubVar.E0.l(l2)) {
                                uubVar.O1 = crb.a(uubVar.E0.getLayout(), uubVar.E0.getContent());
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (uubVar.L1 != null) {
                        uubVar.i0(false, true);
                        uubVar.U0.a(uubVar.S1);
                        nm9 nm9Var = uubVar.S0;
                        boolean z6 = uubVar.S1 == 1;
                        nm9Var.r0 = -1.0f;
                        nm9Var.s0 = z6;
                        nm9Var.invalidate();
                        uubVar.M1 = new ArrayList();
                        uubVar.N1 = new ArrayList();
                        for (int i8 = 0; i8 < uubVar.L1.size(); i8 = jz6.f(i8, i8, 1, uubVar.N1)) {
                            uubVar.M1.add(Integer.valueOf(i8));
                        }
                        uubVar.E0.n(null);
                        uubVar.M0.a(false, true);
                        uubVar.m0(true);
                        uubVar.d(false);
                        uubVar.J(1, true);
                        qtb qtbVar = uubVar.h1;
                        if (qtbVar != null) {
                            r17 r17Var = qtbVar.h;
                            if (!qtbVar.M && !qtbVar.Q && (i3 = cq7.g1().getInt("multistorieshint", 0)) < 3) {
                                cq7.g1().edit().putInt("multistorieshint", i3 + 1).apply();
                                cn.r(r17Var);
                                qtbVar.M = true;
                                qtbVar.invalidate();
                                cn.h3(r17Var, 5500L);
                            }
                        }
                        n35 n35Var = uubVar.Q0;
                        if (n35Var != null) {
                            uubVar.p2 = n35Var.e.d0();
                            uubVar.q2 = uubVar.Q0.getSelectedAlbum();
                            break;
                        }
                    } else {
                        crb crbVar = uubVar.O1;
                        if (crbVar != null) {
                            crbVar.A();
                        }
                        uubVar.M0.a(false, true);
                        uubVar.m0(true);
                        uubVar.d(false);
                        n35 n35Var2 = uubVar.Q0;
                        if (n35Var2 != null) {
                            uubVar.p2 = n35Var2.e.d0();
                            uubVar.q2 = uubVar.Q0.getSelectedAlbum();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
