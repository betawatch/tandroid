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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jl6 implements kic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zr7 b;

    public /* synthetic */ jl6(zr7 zr7Var, byte b) {
        this.a = b;
        this.b = zr7Var;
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
    @Override // kic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        final String str;
        final boolean z2;
        s87 s87Var;
        s87 s87Var2;
        boolean z3;
        cy0 cy0Var;
        int i3;
        rm2 rm2Var;
        byte b = this.a;
        byte b2 = 3;
        zr7 zr7Var = this.b;
        switch (b) {
            case 0:
                ql6 ql6Var = (ql6) zr7Var;
                Long l = (Long) obj;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj2;
                String str2 = (String) obj3;
                ma6 ma6Var = ql6Var.n;
                rl6 rl6Var = ql6Var.h0;
                ql6Var.g0 = null;
                ql6Var.f0 = false;
                if (str2 == null || (!"EMPTY".equals(str2) && !"CANCELLED".equals(str2))) {
                    if (l.longValue() != 0 && (rl6Var.getParentActivity() instanceof LaunchActivity)) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            xgc h = xgc.h(i4);
                            if (h.o() && h.e() == l.longValue() && ConnectionsManager.getInstance(i4).isTestBackend() == rl6Var.F) {
                                if (xgc.t0 != i4) {
                                    ((LaunchActivity) rl6Var.getParentActivity()).N0(i4);
                                }
                                rl6Var.finishFragment();
                                rl6Var.y1(false, true);
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (!str2.contains("SESSION_PASSWORD_NEEDED")) {
                            boolean z4 = d21.a;
                            b41.b0(rl6Var).f0(str2, false);
                            break;
                        } else {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i = ((e) rl6Var).currentAccount;
                            ConnectionsManager.getInstance(i).sendRequest(getpassword, new kl6(ql6Var, (byte) 1), 10);
                        }
                    }
                    if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                        rl6Var.C1((TLRPC.TL_auth_authorization) auth_authorization, false);
                        break;
                    }
                } else if (ma6Var != null && "CANCELLED".equals(str2)) {
                    ma6Var.setText(ol.E2(ol.O2(of6.M0(2131744549, null), -1, 0, new fl6(ql6Var, b2), null), true));
                    break;
                }
                break;
            case 1:
                final PhotoViewer photoViewer = (PhotoViewer) zr7Var;
                final ClickableSpan clickableSpan = (ClickableSpan) obj;
                final TextView textView = (TextView) obj2;
                Runnable runnable = (Runnable) obj3;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    ky0 ky0Var = new ky0(1, photoViewer.w2, (Context) photoViewer.E, false);
                    ky0Var.o0(-14933463);
                    ky0Var.H(-14933463);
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
                            if (i2 < 0 || (s87Var = photoViewer.S4) == null || s87Var.r1) {
                                z = true;
                            } else {
                                if (!s87.K4(s87Var.k) && !photoViewer.S4.g4() && !s87.Q4(photoViewer.S4.k) && !photoViewer.S4.I3() && (s87Var2 = photoViewer.S4.C) != null) {
                                    s87Var = s87Var2;
                                }
                                long B0 = s87.B0(s87Var.k);
                                int e1 = s87Var.e1();
                                TLRPC.MessageFwdHeader messageFwdHeader = s87Var.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                                    if (peer != null) {
                                        B0 = s87.B1(peer);
                                        e1 = s87Var.k.fwd_from.saved_from_msg_id;
                                    } else {
                                        TLRPC.Peer peer2 = messageFwdHeader.from_id;
                                        if (peer2 != null) {
                                            B0 = s87.B1(peer2);
                                            e1 = s87Var.k.fwd_from.channel_post;
                                        }
                                    }
                                }
                                boolean y = uh3.y(B0);
                                int i5 = photoViewer.U;
                                boolean z5 = true;
                                if (y) {
                                    String K = ne2.K(yg7.s1(i5).M0(Long.valueOf(-B0)), false);
                                    z = z5;
                                    if (K != null) {
                                        url = "https://t.me/" + K + "/" + e1 + "?t=" + ol.o0(i2);
                                        z = z5;
                                    }
                                } else {
                                    TLRPC.User X1 = yg7.s1(i5).X1(Long.valueOf(B0));
                                    String p = lhc.p(X1);
                                    z = z5;
                                    z = z5;
                                    if (X1 != null && p != null) {
                                        url = "https://t.me/" + p + "/" + e1 + "?t=" + ol.o0(i2);
                                        z = z5;
                                    }
                                }
                            }
                            str = url;
                            z2 = false;
                            z3 = z;
                        }
                        ky0Var.O = str;
                        ky0Var.P = false;
                        String M0 = of6.M0(2131747531, null);
                        String M02 = of6.M0(2131751719, null);
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[0] = M0;
                        charSequenceArr[z3] = M02;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: mf8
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
                                    ol.g(str3);
                                    String M03 = z2 ? of6.M0(2131747009, "PhoneCopied") : str3.startsWith("#") ? of6.M0(2131749108, "HashtagCopied") : str3.startsWith("@") ? of6.M0(2131743306, "UsernameCopied") : of6.M0(2131748664, "LinkCopied");
                                    if (ol.D3()) {
                                        new b41(photoViewer2.f0, photoViewer2.w2).Q(R.raw.voip_invite, 36, M03).j();
                                    }
                                }
                            }
                        };
                        ky0Var.L = charSequenceArr;
                        ky0Var.K = onClickListener;
                        ky0Var.G0 = new be(runnable, (byte) 2);
                        ky0Var.s = z3;
                        ky0Var.show();
                        photoViewer.f0.performHapticFeedback(0, 2);
                        ky0Var.s0(0, -1, -1);
                        ky0Var.s0(1, -1, -1);
                        ky0Var.o0(-14933463);
                        cy0Var = ky0Var.k0;
                        if (cy0Var != null) {
                            cy0Var.setTextColor(-7697782);
                        }
                        ky0Var.g0 = true;
                        ky0Var.h = true;
                        ol.p3(ky0Var, -14933463, false, null);
                        ol.j3(ky0Var, false);
                        ky0Var.s = true;
                        break;
                    }
                    i2 = -1;
                    if (!url.startsWith("mailto:")) {
                    }
                    ky0Var.O = str;
                    ky0Var.P = false;
                    String M03 = of6.M0(2131747531, null);
                    String M022 = of6.M0(2131751719, null);
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = M03;
                    charSequenceArr2[z3] = M022;
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: mf8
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
                                ol.g(str3);
                                String M032 = z2 ? of6.M0(2131747009, "PhoneCopied") : str3.startsWith("#") ? of6.M0(2131749108, "HashtagCopied") : str3.startsWith("@") ? of6.M0(2131743306, "UsernameCopied") : of6.M0(2131748664, "LinkCopied");
                                if (ol.D3()) {
                                    new b41(photoViewer2.f0, photoViewer2.w2).Q(R.raw.voip_invite, 36, M032).j();
                                }
                            }
                        }
                    };
                    ky0Var.L = charSequenceArr2;
                    ky0Var.K = onClickListener2;
                    ky0Var.G0 = new be(runnable, (byte) 2);
                    ky0Var.s = z3;
                    ky0Var.show();
                    photoViewer.f0.performHapticFeedback(0, 2);
                    ky0Var.s0(0, -1, -1);
                    ky0Var.s0(1, -1, -1);
                    ky0Var.o0(-14933463);
                    cy0Var = ky0Var.k0;
                    if (cy0Var != null) {
                    }
                    ky0Var.g0 = true;
                    ky0Var.h = true;
                    ol.p3(ky0Var, -14933463, false, null);
                    ol.j3(ky0Var, false);
                    ky0Var.s = true;
                } else if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                nhb nhbVar = (nhb) zr7Var;
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj3;
                if (nhbVar.g0 == 0 && arrayList != null && !arrayList.isEmpty() && nhbVar.q2 == null && !nhbVar.X && nhbVar.I()) {
                    nhbVar.I1 = null;
                    nhbVar.J1 = null;
                    nhbVar.K1 = null;
                    if (bool.booleanValue()) {
                        if (arrayList.size() + nhbVar.B0.getFilledCount() > nhbVar.B0.getTotalCount()) {
                            int size = arrayList.size() + nhbVar.B0.getFilledCount();
                            ArrayList a = rm2.a();
                            int size2 = a.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj4 = a.get(i6);
                                    i6++;
                                    rm2Var = (rm2) obj4;
                                    if (rm2Var.e.size() >= size) {
                                    }
                                } else {
                                    rm2Var = null;
                                }
                            }
                            bhb bhbVar = nhbVar.B0;
                            if (rm2Var == null) {
                                bhbVar.o(null);
                                nhbVar.B0.b();
                                nhbVar.J0.setSelected((rm2) null);
                                sgb sgbVar = nhbVar.C0;
                                if (sgbVar != null) {
                                    sgbVar.recordHevc = !nhbVar.B0.i();
                                }
                                nhbVar.J0.a(false, true);
                                nhbVar.m0(true);
                                break;
                            } else {
                                nhbVar.A0 = rm2Var;
                                bhbVar.o(rm2Var);
                                nhbVar.J0.setSelected(rm2Var);
                                int indexOf = rm2.a().indexOf(rm2Var);
                                if (indexOf >= 0) {
                                    nhbVar.J0.a.z0(indexOf);
                                }
                                sgb sgbVar2 = nhbVar.C0;
                                if (sgbVar2 != null) {
                                    sgbVar2.recordHevc = !nhbVar.B0.i();
                                }
                                nhbVar.H0.setDrawable(new sm2(rm2Var, false));
                                nhbVar.c0(nhbVar.I0, nhbVar.J0.e, true);
                                nhbVar.P0.e(true, nhbVar.B0.i() ? nhbVar.B0.getFilledProgress() : 0.0f);
                            }
                        }
                    }
                    nhbVar.M1 = true;
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            vdb l2 = vdb.l((ks6) arrayList.get(i7));
                            l2.M0 = (Bitmap) arrayList2.get(i7);
                            l2.J0 = nhbVar.w0;
                            l2.K0 = nhbVar.x0;
                            l2.z();
                            if (!bool.booleanValue()) {
                                if (nhbVar.L1 == null) {
                                    nhbVar.L1 = l2;
                                } else {
                                    if (nhbVar.I1 == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        nhbVar.I1 = arrayList3;
                                        arrayList3.add(nhbVar.L1);
                                    }
                                    if (nhbVar.I1.size() < 10) {
                                        nhbVar.I1.add(l2);
                                    }
                                }
                                i7++;
                            } else if (nhbVar.B0.l(l2)) {
                                nhbVar.L1 = vdb.a(nhbVar.B0.getLayout(), nhbVar.B0.getContent());
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (nhbVar.I1 != null) {
                        nhbVar.i0(false, true);
                        nhbVar.R0.a(nhbVar.P1);
                        db9 db9Var = nhbVar.P0;
                        boolean z6 = nhbVar.P1 == 1;
                        db9Var.o0 = -1.0f;
                        db9Var.p0 = z6;
                        db9Var.invalidate();
                        nhbVar.J1 = new ArrayList();
                        nhbVar.K1 = new ArrayList();
                        for (int i8 = 0; i8 < nhbVar.I1.size(); i8 = ig4.g(i8, i8, 1, nhbVar.K1)) {
                            nhbVar.J1.add(Integer.valueOf(i8));
                        }
                        nhbVar.B0.n(null);
                        nhbVar.J0.a(false, true);
                        nhbVar.m0(true);
                        nhbVar.d(false);
                        nhbVar.J(1, true);
                        jgb jgbVar = nhbVar.e1;
                        if (jgbVar != null) {
                            nf7 nf7Var = jgbVar.h;
                            if (!jgbVar.J && !jgbVar.N && (i3 = yg7.e1().getInt("multistorieshint", 0)) < 3) {
                                yg7.e1().edit().putInt("multistorieshint", i3 + 1).apply();
                                ol.r(nf7Var);
                                jgbVar.J = true;
                                jgbVar.invalidate();
                                ol.e3(nf7Var, 5500L);
                            }
                        }
                        zw4 zw4Var = nhbVar.N0;
                        if (zw4Var != null) {
                            nhbVar.m2 = zw4Var.e.d0();
                            nhbVar.n2 = nhbVar.N0.getSelectedAlbum();
                            break;
                        }
                    } else {
                        vdb vdbVar = nhbVar.L1;
                        if (vdbVar != null) {
                            vdbVar.A();
                        }
                        nhbVar.J0.a(false, true);
                        nhbVar.m0(true);
                        nhbVar.d(false);
                        zw4 zw4Var2 = nhbVar.N0;
                        if (zw4Var2 != null) {
                            nhbVar.m2 = zw4Var2.e.d0();
                            nhbVar.n2 = nhbVar.N0.getSelectedAlbum();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
