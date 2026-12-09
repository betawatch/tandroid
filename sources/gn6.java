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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn6 implements blc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zu7 b;

    public /* synthetic */ gn6(zu7 zu7Var, byte b) {
        this.a = b;
        this.b = zu7Var;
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
    @Override // blc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        final String str;
        final boolean z2;
        pa7 pa7Var;
        pa7 pa7Var2;
        boolean z3;
        ny0 ny0Var;
        int i3;
        an2 an2Var;
        byte b = this.a;
        byte b2 = 3;
        zu7 zu7Var = this.b;
        switch (b) {
            case 0:
                mn6 mn6Var = (mn6) zu7Var;
                Long l = (Long) obj;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj2;
                String str2 = (String) obj3;
                ic6 ic6Var = mn6Var.n;
                nn6 nn6Var = mn6Var.h0;
                mn6Var.g0 = null;
                mn6Var.f0 = false;
                if (str2 == null || (!"EMPTY".equals(str2) && !"CANCELLED".equals(str2))) {
                    if (l.longValue() != 0 && (nn6Var.getParentActivity() instanceof LaunchActivity)) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            njc h = njc.h(i4);
                            if (h.o() && h.e() == l.longValue() && ConnectionsManager.getInstance(i4).isTestBackend() == nn6Var.F) {
                                if (njc.t0 != i4) {
                                    ((LaunchActivity) nn6Var.getParentActivity()).N0(i4);
                                }
                                nn6Var.finishFragment();
                                nn6Var.y1(false, true);
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (!str2.contains("SESSION_PASSWORD_NEEDED")) {
                            boolean z4 = o21.a;
                            m41.b0(nn6Var).f0(str2, false);
                            break;
                        } else {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i = ((e) nn6Var).currentAccount;
                            ConnectionsManager.getInstance(i).sendRequest(getpassword, new hn6(mn6Var, (byte) 1), 10);
                        }
                    }
                    if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                        nn6Var.C1((TLRPC.TL_auth_authorization) auth_authorization, false);
                        break;
                    }
                } else if (ic6Var != null && "CANCELLED".equals(str2)) {
                    ic6Var.setText(bm.G2(bm.Q2(kh6.M0(2131744496, null), -1, 0, new cn6(mn6Var, b2), null), true));
                    break;
                }
                break;
            case 1:
                final PhotoViewer photoViewer = (PhotoViewer) zu7Var;
                final ClickableSpan clickableSpan = (ClickableSpan) obj;
                final TextView textView = (TextView) obj2;
                Runnable runnable = (Runnable) obj3;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    vy0 vy0Var = new vy0(1, photoViewer.w2, (Context) photoViewer.E, false);
                    vy0Var.o0(-14933463);
                    vy0Var.H(-14933463);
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
                            if (i2 < 0 || (pa7Var = photoViewer.S4) == null || pa7Var.r1) {
                                z = true;
                            } else {
                                if (!pa7.L4(pa7Var.k) && !photoViewer.S4.h4() && !pa7.R4(photoViewer.S4.k) && !photoViewer.S4.J3() && (pa7Var2 = photoViewer.S4.C) != null) {
                                    pa7Var = pa7Var2;
                                }
                                long B0 = pa7.B0(pa7Var.k);
                                int f1 = pa7Var.f1();
                                TLRPC.MessageFwdHeader messageFwdHeader = pa7Var.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                                    if (peer != null) {
                                        B0 = pa7.C1(peer);
                                        f1 = pa7Var.k.fwd_from.saved_from_msg_id;
                                    } else {
                                        TLRPC.Peer peer2 = messageFwdHeader.from_id;
                                        if (peer2 != null) {
                                            B0 = pa7.C1(peer2);
                                            f1 = pa7Var.k.fwd_from.channel_post;
                                        }
                                    }
                                }
                                boolean y = gi3.y(B0);
                                int i5 = photoViewer.U;
                                boolean z5 = true;
                                if (y) {
                                    String K = we2.K(xi7.s1(i5).M0(Long.valueOf(-B0)), false);
                                    z = z5;
                                    if (K != null) {
                                        url = "https://t.me/" + K + "/" + f1 + "?t=" + bm.o0(i2);
                                        z = z5;
                                    }
                                } else {
                                    TLRPC.User X1 = xi7.s1(i5).X1(Long.valueOf(B0));
                                    String p = bkc.p(X1);
                                    z = z5;
                                    z = z5;
                                    if (X1 != null && p != null) {
                                        url = "https://t.me/" + p + "/" + f1 + "?t=" + bm.o0(i2);
                                        z = z5;
                                    }
                                }
                            }
                            str = url;
                            z2 = false;
                            z3 = z;
                        }
                        vy0Var.O = str;
                        vy0Var.P = false;
                        String M0 = kh6.M0(2131747483, null);
                        String M02 = kh6.M0(2131751720, null);
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[0] = M0;
                        charSequenceArr[z3] = M02;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: hi8
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i6) {
                                Drawable[] drawableArr2 = PhotoViewer.f9;
                                PhotoViewer photoViewer2 = PhotoViewer.this;
                                if (i6 == 0) {
                                    photoViewer2.b1(clickableSpan, textView);
                                    return;
                                }
                                if (i6 == 1) {
                                    String str3 = str;
                                    bm.g(str3);
                                    String M03 = z2 ? kh6.M0(2131746961, "PhoneCopied") : str3.startsWith("#") ? kh6.M0(2131749100, "HashtagCopied") : str3.startsWith("@") ? kh6.M0(2131743253, "UsernameCopied") : kh6.M0(2131748656, "LinkCopied");
                                    if (bm.F3()) {
                                        new m41(photoViewer2.f0, photoViewer2.w2).Q(R.raw.voip_invite, 36, M03).j();
                                    }
                                }
                            }
                        };
                        vy0Var.L = charSequenceArr;
                        vy0Var.K = onClickListener;
                        vy0Var.G0 = new pe(runnable, (byte) 2);
                        vy0Var.s = z3;
                        vy0Var.show();
                        photoViewer.f0.performHapticFeedback(0, 2);
                        vy0Var.s0(0, -1, -1);
                        vy0Var.s0(1, -1, -1);
                        vy0Var.o0(-14933463);
                        ny0Var = vy0Var.k0;
                        if (ny0Var != null) {
                            ny0Var.setTextColor(-7697782);
                        }
                        vy0Var.g0 = true;
                        vy0Var.h = true;
                        bm.r3(vy0Var, -14933463, false, null);
                        bm.l3(vy0Var, false);
                        vy0Var.s = true;
                        break;
                    }
                    i2 = -1;
                    if (!url.startsWith("mailto:")) {
                    }
                    vy0Var.O = str;
                    vy0Var.P = false;
                    String M03 = kh6.M0(2131747483, null);
                    String M022 = kh6.M0(2131751720, null);
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = M03;
                    charSequenceArr2[z3] = M022;
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: hi8
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i6) {
                            Drawable[] drawableArr2 = PhotoViewer.f9;
                            PhotoViewer photoViewer2 = PhotoViewer.this;
                            if (i6 == 0) {
                                photoViewer2.b1(clickableSpan, textView);
                                return;
                            }
                            if (i6 == 1) {
                                String str3 = str;
                                bm.g(str3);
                                String M032 = z2 ? kh6.M0(2131746961, "PhoneCopied") : str3.startsWith("#") ? kh6.M0(2131749100, "HashtagCopied") : str3.startsWith("@") ? kh6.M0(2131743253, "UsernameCopied") : kh6.M0(2131748656, "LinkCopied");
                                if (bm.F3()) {
                                    new m41(photoViewer2.f0, photoViewer2.w2).Q(R.raw.voip_invite, 36, M032).j();
                                }
                            }
                        }
                    };
                    vy0Var.L = charSequenceArr2;
                    vy0Var.K = onClickListener2;
                    vy0Var.G0 = new pe(runnable, (byte) 2);
                    vy0Var.s = z3;
                    vy0Var.show();
                    photoViewer.f0.performHapticFeedback(0, 2);
                    vy0Var.s0(0, -1, -1);
                    vy0Var.s0(1, -1, -1);
                    vy0Var.o0(-14933463);
                    ny0Var = vy0Var.k0;
                    if (ny0Var != null) {
                    }
                    vy0Var.g0 = true;
                    vy0Var.h = true;
                    bm.r3(vy0Var, -14933463, false, null);
                    bm.l3(vy0Var, false);
                    vy0Var.s = true;
                } else if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                gkb gkbVar = (gkb) zu7Var;
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj3;
                if (gkbVar.g0 == 0 && arrayList != null && !arrayList.isEmpty() && gkbVar.q2 == null && !gkbVar.X && gkbVar.I()) {
                    gkbVar.I1 = null;
                    gkbVar.J1 = null;
                    gkbVar.K1 = null;
                    if (bool.booleanValue()) {
                        if (arrayList.size() + gkbVar.B0.getFilledCount() > gkbVar.B0.getTotalCount()) {
                            int size = arrayList.size() + gkbVar.B0.getFilledCount();
                            ArrayList a = an2.a();
                            int size2 = a.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj4 = a.get(i6);
                                    i6++;
                                    an2Var = (an2) obj4;
                                    if (an2Var.e.size() >= size) {
                                    }
                                } else {
                                    an2Var = null;
                                }
                            }
                            ujb ujbVar = gkbVar.B0;
                            if (an2Var == null) {
                                ujbVar.o(null);
                                gkbVar.B0.b();
                                gkbVar.J0.setSelected((an2) null);
                                ljb ljbVar = gkbVar.C0;
                                if (ljbVar != null) {
                                    ljbVar.recordHevc = !gkbVar.B0.i();
                                }
                                gkbVar.J0.a(false, true);
                                gkbVar.m0(true);
                                break;
                            } else {
                                gkbVar.A0 = an2Var;
                                ujbVar.o(an2Var);
                                gkbVar.J0.setSelected(an2Var);
                                int indexOf = an2.a().indexOf(an2Var);
                                if (indexOf >= 0) {
                                    gkbVar.J0.a.z0(indexOf);
                                }
                                ljb ljbVar2 = gkbVar.C0;
                                if (ljbVar2 != null) {
                                    ljbVar2.recordHevc = !gkbVar.B0.i();
                                }
                                gkbVar.H0.setDrawable(new bn2(an2Var, false));
                                gkbVar.c0(gkbVar.I0, gkbVar.J0.e, true);
                                gkbVar.P0.e(true, gkbVar.B0.i() ? gkbVar.B0.getFilledProgress() : 0.0f);
                            }
                        }
                    }
                    gkbVar.M1 = true;
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            pgb l2 = pgb.l((hu6) arrayList.get(i7));
                            l2.M0 = (Bitmap) arrayList2.get(i7);
                            l2.J0 = gkbVar.w0;
                            l2.K0 = gkbVar.x0;
                            l2.z();
                            if (!bool.booleanValue()) {
                                if (gkbVar.L1 == null) {
                                    gkbVar.L1 = l2;
                                } else {
                                    if (gkbVar.I1 == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        gkbVar.I1 = arrayList3;
                                        arrayList3.add(gkbVar.L1);
                                    }
                                    if (gkbVar.I1.size() < 10) {
                                        gkbVar.I1.add(l2);
                                    }
                                }
                                i7++;
                            } else if (gkbVar.B0.l(l2)) {
                                gkbVar.L1 = pgb.a(gkbVar.B0.getLayout(), gkbVar.B0.getContent());
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (gkbVar.I1 != null) {
                        gkbVar.i0(false, true);
                        gkbVar.R0.a(gkbVar.P1);
                        zd9 zd9Var = gkbVar.P0;
                        boolean z6 = gkbVar.P1 == 1;
                        zd9Var.o0 = -1.0f;
                        zd9Var.p0 = z6;
                        zd9Var.invalidate();
                        gkbVar.J1 = new ArrayList();
                        gkbVar.K1 = new ArrayList();
                        for (int i8 = 0; i8 < gkbVar.I1.size(); i8 = bh4.g(i8, i8, 1, gkbVar.K1)) {
                            gkbVar.J1.add(Integer.valueOf(i8));
                        }
                        gkbVar.B0.n(null);
                        gkbVar.J0.a(false, true);
                        gkbVar.m0(true);
                        gkbVar.d(false);
                        gkbVar.J(1, true);
                        cjb cjbVar = gkbVar.e1;
                        if (cjbVar != null) {
                            o97 o97Var = cjbVar.h;
                            if (!cjbVar.J && !cjbVar.N && (i3 = xi7.e1().getInt("multistorieshint", 0)) < 3) {
                                xi7.e1().edit().putInt("multistorieshint", i3 + 1).apply();
                                bm.r(o97Var);
                                cjbVar.J = true;
                                cjbVar.invalidate();
                                bm.g3(o97Var, 5500L);
                            }
                        }
                        tx4 tx4Var = gkbVar.N0;
                        if (tx4Var != null) {
                            gkbVar.m2 = tx4Var.e.d0();
                            gkbVar.n2 = gkbVar.N0.getSelectedAlbum();
                            break;
                        }
                    } else {
                        pgb pgbVar = gkbVar.L1;
                        if (pgbVar != null) {
                            pgbVar.A();
                        }
                        gkbVar.J0.a(false, true);
                        gkbVar.m0(true);
                        gkbVar.d(false);
                        tx4 tx4Var2 = gkbVar.N0;
                        if (tx4Var2 != null) {
                            gkbVar.m2 = tx4Var2.e.d0();
                            gkbVar.n2 = gkbVar.N0.getSelectedAlbum();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
