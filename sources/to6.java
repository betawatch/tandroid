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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class to6 implements xpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tw7 b;

    public /* synthetic */ to6(tw7 tw7Var, byte b) {
        this.a = b;
        this.b = tw7Var;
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
    @Override // xpc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        final String str;
        final boolean z2;
        fc7 fc7Var;
        fc7 fc7Var2;
        boolean z3;
        jy0 jy0Var;
        int i3;
        kn2 kn2Var;
        byte b = this.a;
        tw7 tw7Var = this.b;
        switch (b) {
            case 0:
                bp6 bp6Var = (bp6) tw7Var;
                Long l = (Long) obj;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj2;
                String str2 = (String) obj3;
                ud6 ud6Var = bp6Var.n;
                cp6 cp6Var = bp6Var.j0;
                bp6Var.i0 = null;
                bp6Var.h0 = false;
                if (str2 == null || (!"EMPTY".equals(str2) && !"CANCELLED".equals(str2))) {
                    if (l.longValue() != 0 && (cp6Var.getParentActivity() instanceof LaunchActivity)) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            znc h = znc.h(i4);
                            if (h.o() && h.e() == l.longValue() && ConnectionsManager.getInstance(i4).isTestBackend() == cp6Var.F) {
                                if (znc.t0 != i4) {
                                    ((LaunchActivity) cp6Var.getParentActivity()).P0(i4);
                                }
                                cp6Var.finishFragment();
                                cp6Var.H1(false, true);
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (!str2.contains("SESSION_PASSWORD_NEEDED")) {
                            boolean z4 = l21.a;
                            j41.b0(cp6Var).f0(str2, false);
                            break;
                        } else {
                            TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                            i = ((e) cp6Var).currentAccount;
                            ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new uo6(bp6Var, (byte) 1), 10);
                        }
                    }
                    if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                        cp6Var.L1((TLRPC.TL_auth_authorization) auth_authorization, false);
                        break;
                    }
                } else if (ud6Var != null && "CANCELLED".equals(str2)) {
                    ud6Var.setText(bm.H2(bm.R2(wi6.M0(2131744387, null), -1, 0, new qo6(bp6Var, (byte) 5), null), true));
                    break;
                }
                break;
            case 1:
                final PhotoViewer photoViewer = (PhotoViewer) tw7Var;
                final ClickableSpan clickableSpan = (ClickableSpan) obj;
                final TextView textView = (TextView) obj2;
                Runnable runnable = (Runnable) obj3;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    ry0 ry0Var = new ry0(1, photoViewer.w2, (Context) photoViewer.E, false);
                    ry0Var.p0(-14933463);
                    ry0Var.G(-14933463);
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
                            if (i2 < 0 || (fc7Var = photoViewer.S4) == null || fc7Var.r1) {
                                z = true;
                            } else {
                                if (!fc7.V4(fc7Var.k) && !photoViewer.S4.q4() && !fc7.b5(photoViewer.S4.k) && !photoViewer.S4.S3() && (fc7Var2 = photoViewer.S4.C) != null) {
                                    fc7Var = fc7Var2;
                                }
                                long E0 = fc7.E0(fc7Var.k);
                                int i1 = fc7Var.i1();
                                TLRPC.MessageFwdHeader messageFwdHeader = fc7Var.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                                    if (peer != null) {
                                        E0 = fc7.F1(peer);
                                        i1 = fc7Var.k.fwd_from.saved_from_msg_id;
                                    } else {
                                        TLRPC.Peer peer2 = messageFwdHeader.from_id;
                                        if (peer2 != null) {
                                            E0 = fc7.F1(peer2);
                                            i1 = fc7Var.k.fwd_from.channel_post;
                                        }
                                    }
                                }
                                boolean y = qi3.y(E0);
                                int i5 = photoViewer.U;
                                boolean z5 = true;
                                if (y) {
                                    String K = bf2.K(pk7.u1(i5).M0(Long.valueOf(-E0)), false);
                                    z = z5;
                                    if (K != null) {
                                        url = "https://t.me/" + K + "/" + i1 + "?t=" + bm.o0(i2);
                                        z = z5;
                                    }
                                } else {
                                    TLRPC.User Z1 = pk7.u1(i5).Z1(Long.valueOf(E0));
                                    String p = moc.p(Z1);
                                    z = z5;
                                    z = z5;
                                    if (Z1 != null && p != null) {
                                        url = "https://t.me/" + p + "/" + i1 + "?t=" + bm.o0(i2);
                                        z = z5;
                                    }
                                }
                            }
                            str = url;
                            z2 = false;
                            z3 = z;
                        }
                        ry0Var.O = str;
                        ry0Var.P = false;
                        String M0 = wi6.M0(2131747410, null);
                        String M02 = wi6.M0(2131751718, null);
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[0] = M0;
                        charSequenceArr[z3] = M02;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: uk8
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i6) {
                                Drawable[] drawableArr2 = PhotoViewer.f9;
                                PhotoViewer photoViewer2 = PhotoViewer.this;
                                if (i6 == 0) {
                                    photoViewer2.c1(clickableSpan, textView);
                                    return;
                                }
                                if (i6 == 1) {
                                    String str3 = str;
                                    bm.g(str3);
                                    String M03 = z2 ? wi6.M0(2131746888, "PhoneCopied") : str3.startsWith("#") ? wi6.M0(2131749034, "HashtagCopied") : str3.startsWith("@") ? wi6.M0(2131743142, "UsernameCopied") : wi6.M0(2131748590, "LinkCopied");
                                    if (bm.G3()) {
                                        new j41(photoViewer2.f0, photoViewer2.w2).Q(R.raw.voip_invite, 36, M03).j();
                                    }
                                }
                            }
                        };
                        ry0Var.L = charSequenceArr;
                        ry0Var.K = onClickListener;
                        ry0Var.G0 = new pe(runnable, (byte) 2);
                        ry0Var.s = z3;
                        ry0Var.show();
                        photoViewer.f0.performHapticFeedback(0, 2);
                        ry0Var.t0(0, -1, -1);
                        ry0Var.t0(1, -1, -1);
                        ry0Var.p0(-14933463);
                        jy0Var = ry0Var.k0;
                        if (jy0Var != null) {
                            jy0Var.setTextColor(-7697782);
                        }
                        ry0Var.g0 = true;
                        ry0Var.h = true;
                        bm.s3(ry0Var, -14933463, false, null);
                        bm.m3(ry0Var, false);
                        ry0Var.s = true;
                        break;
                    }
                    i2 = -1;
                    if (!url.startsWith("mailto:")) {
                    }
                    ry0Var.O = str;
                    ry0Var.P = false;
                    String M03 = wi6.M0(2131747410, null);
                    String M022 = wi6.M0(2131751718, null);
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = M03;
                    charSequenceArr2[z3] = M022;
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: uk8
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i6) {
                            Drawable[] drawableArr2 = PhotoViewer.f9;
                            PhotoViewer photoViewer2 = PhotoViewer.this;
                            if (i6 == 0) {
                                photoViewer2.c1(clickableSpan, textView);
                                return;
                            }
                            if (i6 == 1) {
                                String str3 = str;
                                bm.g(str3);
                                String M032 = z2 ? wi6.M0(2131746888, "PhoneCopied") : str3.startsWith("#") ? wi6.M0(2131749034, "HashtagCopied") : str3.startsWith("@") ? wi6.M0(2131743142, "UsernameCopied") : wi6.M0(2131748590, "LinkCopied");
                                if (bm.G3()) {
                                    new j41(photoViewer2.f0, photoViewer2.w2).Q(R.raw.voip_invite, 36, M032).j();
                                }
                            }
                        }
                    };
                    ry0Var.L = charSequenceArr2;
                    ry0Var.K = onClickListener2;
                    ry0Var.G0 = new pe(runnable, (byte) 2);
                    ry0Var.s = z3;
                    ry0Var.show();
                    photoViewer.f0.performHapticFeedback(0, 2);
                    ry0Var.t0(0, -1, -1);
                    ry0Var.t0(1, -1, -1);
                    ry0Var.p0(-14933463);
                    jy0Var = ry0Var.k0;
                    if (jy0Var != null) {
                    }
                    ry0Var.g0 = true;
                    ry0Var.h = true;
                    bm.s3(ry0Var, -14933463, false, null);
                    bm.m3(ry0Var, false);
                    ry0Var.s = true;
                } else if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                xnb xnbVar = (xnb) tw7Var;
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj3;
                if (xnbVar.g0 == 0 && arrayList != null && !arrayList.isEmpty() && xnbVar.q2 == null && !xnbVar.X && xnbVar.I()) {
                    xnbVar.I1 = null;
                    xnbVar.J1 = null;
                    xnbVar.K1 = null;
                    if (bool.booleanValue()) {
                        if (arrayList.size() + xnbVar.B0.getFilledCount() > xnbVar.B0.getTotalCount()) {
                            int size = arrayList.size() + xnbVar.B0.getFilledCount();
                            ArrayList a = kn2.a();
                            int size2 = a.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj4 = a.get(i6);
                                    i6++;
                                    kn2Var = (kn2) obj4;
                                    if (kn2Var.e.size() >= size) {
                                    }
                                } else {
                                    kn2Var = null;
                                }
                            }
                            mnb mnbVar = xnbVar.B0;
                            if (kn2Var == null) {
                                mnbVar.o(null);
                                xnbVar.B0.b();
                                xnbVar.J0.setSelected((kn2) null);
                                cnb cnbVar = xnbVar.C0;
                                if (cnbVar != null) {
                                    cnbVar.recordHevc = !xnbVar.B0.i();
                                }
                                xnbVar.J0.a(false, true);
                                xnbVar.m0(true);
                                break;
                            } else {
                                xnbVar.A0 = kn2Var;
                                mnbVar.o(kn2Var);
                                xnbVar.J0.setSelected(kn2Var);
                                int indexOf = kn2.a().indexOf(kn2Var);
                                if (indexOf >= 0) {
                                    xnbVar.J0.a.B0(indexOf);
                                }
                                cnb cnbVar2 = xnbVar.C0;
                                if (cnbVar2 != null) {
                                    cnbVar2.recordHevc = !xnbVar.B0.i();
                                }
                                xnbVar.H0.setDrawable(new ln2(kn2Var, false));
                                xnbVar.c0(xnbVar.I0, xnbVar.J0.e, true);
                                xnbVar.P0.e(true, xnbVar.B0.i() ? xnbVar.B0.getFilledProgress() : 0.0f);
                            }
                        }
                    }
                    xnbVar.M1 = true;
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            hkb l2 = hkb.l((xv6) arrayList.get(i7));
                            l2.M0 = (Bitmap) arrayList2.get(i7);
                            l2.J0 = xnbVar.w0;
                            l2.K0 = xnbVar.x0;
                            l2.z();
                            if (!bool.booleanValue()) {
                                if (xnbVar.L1 == null) {
                                    xnbVar.L1 = l2;
                                } else {
                                    if (xnbVar.I1 == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        xnbVar.I1 = arrayList3;
                                        arrayList3.add(xnbVar.L1);
                                    }
                                    if (xnbVar.I1.size() < 10) {
                                        xnbVar.I1.add(l2);
                                    }
                                }
                                i7++;
                            } else if (xnbVar.B0.l(l2)) {
                                xnbVar.L1 = hkb.a(xnbVar.B0.getLayout(), xnbVar.B0.getContent());
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (xnbVar.I1 != null) {
                        xnbVar.i0(false, true);
                        xnbVar.R0.a(xnbVar.P1);
                        tg9 tg9Var = xnbVar.P0;
                        boolean z6 = xnbVar.P1 == 1;
                        tg9Var.o0 = -1.0f;
                        tg9Var.p0 = z6;
                        tg9Var.invalidate();
                        xnbVar.J1 = new ArrayList();
                        xnbVar.K1 = new ArrayList();
                        for (int i8 = 0; i8 < xnbVar.I1.size(); i8 = ho4.g(i8, i8, 1, xnbVar.K1)) {
                            xnbVar.J1.add(Integer.valueOf(i8));
                        }
                        xnbVar.B0.n(null);
                        xnbVar.J0.a(false, true);
                        xnbVar.m0(true);
                        xnbVar.d(false);
                        xnbVar.J(1, true);
                        tmb tmbVar = xnbVar.e1;
                        if (tmbVar != null) {
                            hb7 hb7Var = tmbVar.h;
                            if (!tmbVar.J && !tmbVar.N && (i3 = pk7.e1().getInt("multistorieshint", 0)) < 3) {
                                pk7.e1().edit().putInt("multistorieshint", i3 + 1).apply();
                                bm.r(hb7Var);
                                tmbVar.J = true;
                                tmbVar.invalidate();
                                bm.h3(hb7Var, 5500L);
                            }
                        }
                        oy4 oy4Var = xnbVar.N0;
                        if (oy4Var != null) {
                            xnbVar.m2 = oy4Var.e.d0();
                            xnbVar.n2 = xnbVar.N0.getSelectedAlbum();
                            break;
                        }
                    } else {
                        hkb hkbVar = xnbVar.L1;
                        if (hkbVar != null) {
                            hkbVar.A();
                        }
                        xnbVar.J0.a(false, true);
                        xnbVar.m0(true);
                        xnbVar.d(false);
                        oy4 oy4Var2 = xnbVar.N0;
                        if (oy4Var2 != null) {
                            xnbVar.m2 = oy4Var2.e.d0();
                            xnbVar.n2 = xnbVar.N0.getSelectedAlbum();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
