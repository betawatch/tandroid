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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ll6 implements lic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ as7 b;

    public /* synthetic */ ll6(as7 as7Var, byte b) {
        this.a = b;
        this.b = as7Var;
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
    @Override // lic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        final String str;
        final boolean z2;
        u87 u87Var;
        u87 u87Var2;
        boolean z3;
        dy0 dy0Var;
        int i3;
        sm2 sm2Var;
        byte b = this.a;
        byte b2 = 3;
        as7 as7Var = this.b;
        switch (b) {
            case 0:
                sl6 sl6Var = (sl6) as7Var;
                Long l = (Long) obj;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj2;
                String str2 = (String) obj3;
                oa6 oa6Var = sl6Var.n;
                tl6 tl6Var = sl6Var.h0;
                sl6Var.g0 = null;
                sl6Var.f0 = false;
                if (str2 == null || (!"EMPTY".equals(str2) && !"CANCELLED".equals(str2))) {
                    if (l.longValue() != 0 && (tl6Var.getParentActivity() instanceof LaunchActivity)) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            ygc h = ygc.h(i4);
                            if (h.o() && h.e() == l.longValue() && ConnectionsManager.getInstance(i4).isTestBackend() == tl6Var.F) {
                                if (ygc.t0 != i4) {
                                    ((LaunchActivity) tl6Var.getParentActivity()).N0(i4);
                                }
                                tl6Var.finishFragment();
                                tl6Var.y1(false, true);
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (!str2.contains("SESSION_PASSWORD_NEEDED")) {
                            boolean z4 = e21.a;
                            c41.b0(tl6Var).f0(str2, false);
                            break;
                        } else {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i = ((e) tl6Var).currentAccount;
                            ConnectionsManager.getInstance(i).sendRequest(getpassword, new ml6(sl6Var, (byte) 1), 10);
                        }
                    }
                    if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                        tl6Var.C1((TLRPC.TL_auth_authorization) auth_authorization, false);
                        break;
                    }
                } else if (oa6Var != null && "CANCELLED".equals(str2)) {
                    oa6Var.setText(pl.F2(pl.P2(qf6.M0(2131744547, null), -1, 0, new hl6(sl6Var, b2), null), true));
                    break;
                }
                break;
            case 1:
                final PhotoViewer photoViewer = (PhotoViewer) as7Var;
                final ClickableSpan clickableSpan = (ClickableSpan) obj;
                final TextView textView = (TextView) obj2;
                Runnable runnable = (Runnable) obj3;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    ly0 ly0Var = new ly0(1, photoViewer.w2, (Context) photoViewer.E, false);
                    ly0Var.o0(-14933463);
                    ly0Var.H(-14933463);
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
                            if (i2 < 0 || (u87Var = photoViewer.S4) == null || u87Var.r1) {
                                z = true;
                            } else {
                                if (!u87.L4(u87Var.k) && !photoViewer.S4.h4() && !u87.R4(photoViewer.S4.k) && !photoViewer.S4.J3() && (u87Var2 = photoViewer.S4.C) != null) {
                                    u87Var = u87Var2;
                                }
                                long B0 = u87.B0(u87Var.k);
                                int f1 = u87Var.f1();
                                TLRPC.MessageFwdHeader messageFwdHeader = u87Var.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                                    if (peer != null) {
                                        B0 = u87.C1(peer);
                                        f1 = u87Var.k.fwd_from.saved_from_msg_id;
                                    } else {
                                        TLRPC.Peer peer2 = messageFwdHeader.from_id;
                                        if (peer2 != null) {
                                            B0 = u87.C1(peer2);
                                            f1 = u87Var.k.fwd_from.channel_post;
                                        }
                                    }
                                }
                                boolean y = vh3.y(B0);
                                int i5 = photoViewer.U;
                                boolean z5 = true;
                                if (y) {
                                    String K = oe2.K(ah7.s1(i5).M0(Long.valueOf(-B0)), false);
                                    z = z5;
                                    if (K != null) {
                                        url = "https://t.me/" + K + "/" + f1 + "?t=" + pl.o0(i2);
                                        z = z5;
                                    }
                                } else {
                                    TLRPC.User X1 = ah7.s1(i5).X1(Long.valueOf(B0));
                                    String p = mhc.p(X1);
                                    z = z5;
                                    z = z5;
                                    if (X1 != null && p != null) {
                                        url = "https://t.me/" + p + "/" + f1 + "?t=" + pl.o0(i2);
                                        z = z5;
                                    }
                                }
                            }
                            str = url;
                            z2 = false;
                            z3 = z;
                        }
                        ly0Var.O = str;
                        ly0Var.P = false;
                        String M0 = qf6.M0(2131747531, null);
                        String M02 = qf6.M0(2131751719, null);
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[0] = M0;
                        charSequenceArr[z3] = M02;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: nf8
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
                                    pl.g(str3);
                                    String M03 = z2 ? qf6.M0(2131747009, "PhoneCopied") : str3.startsWith("#") ? qf6.M0(2131749108, "HashtagCopied") : str3.startsWith("@") ? qf6.M0(2131743304, "UsernameCopied") : qf6.M0(2131748664, "LinkCopied");
                                    if (pl.E3()) {
                                        new c41(photoViewer2.f0, photoViewer2.w2).Q(R.raw.voip_invite, 36, M03).j();
                                    }
                                }
                            }
                        };
                        ly0Var.L = charSequenceArr;
                        ly0Var.K = onClickListener;
                        ly0Var.G0 = new ce(runnable, (byte) 2);
                        ly0Var.s = z3;
                        ly0Var.show();
                        photoViewer.f0.performHapticFeedback(0, 2);
                        ly0Var.s0(0, -1, -1);
                        ly0Var.s0(1, -1, -1);
                        ly0Var.o0(-14933463);
                        dy0Var = ly0Var.k0;
                        if (dy0Var != null) {
                            dy0Var.setTextColor(-7697782);
                        }
                        ly0Var.g0 = true;
                        ly0Var.h = true;
                        pl.q3(ly0Var, -14933463, false, null);
                        pl.k3(ly0Var, false);
                        ly0Var.s = true;
                        break;
                    }
                    i2 = -1;
                    if (!url.startsWith("mailto:")) {
                    }
                    ly0Var.O = str;
                    ly0Var.P = false;
                    String M03 = qf6.M0(2131747531, null);
                    String M022 = qf6.M0(2131751719, null);
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = M03;
                    charSequenceArr2[z3] = M022;
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: nf8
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
                                pl.g(str3);
                                String M032 = z2 ? qf6.M0(2131747009, "PhoneCopied") : str3.startsWith("#") ? qf6.M0(2131749108, "HashtagCopied") : str3.startsWith("@") ? qf6.M0(2131743304, "UsernameCopied") : qf6.M0(2131748664, "LinkCopied");
                                if (pl.E3()) {
                                    new c41(photoViewer2.f0, photoViewer2.w2).Q(R.raw.voip_invite, 36, M032).j();
                                }
                            }
                        }
                    };
                    ly0Var.L = charSequenceArr2;
                    ly0Var.K = onClickListener2;
                    ly0Var.G0 = new ce(runnable, (byte) 2);
                    ly0Var.s = z3;
                    ly0Var.show();
                    photoViewer.f0.performHapticFeedback(0, 2);
                    ly0Var.s0(0, -1, -1);
                    ly0Var.s0(1, -1, -1);
                    ly0Var.o0(-14933463);
                    dy0Var = ly0Var.k0;
                    if (dy0Var != null) {
                    }
                    ly0Var.g0 = true;
                    ly0Var.h = true;
                    pl.q3(ly0Var, -14933463, false, null);
                    pl.k3(ly0Var, false);
                    ly0Var.s = true;
                } else if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                ohb ohbVar = (ohb) as7Var;
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj3;
                if (ohbVar.g0 == 0 && arrayList != null && !arrayList.isEmpty() && ohbVar.q2 == null && !ohbVar.X && ohbVar.I()) {
                    ohbVar.I1 = null;
                    ohbVar.J1 = null;
                    ohbVar.K1 = null;
                    if (bool.booleanValue()) {
                        if (arrayList.size() + ohbVar.B0.getFilledCount() > ohbVar.B0.getTotalCount()) {
                            int size = arrayList.size() + ohbVar.B0.getFilledCount();
                            ArrayList a = sm2.a();
                            int size2 = a.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj4 = a.get(i6);
                                    i6++;
                                    sm2Var = (sm2) obj4;
                                    if (sm2Var.e.size() >= size) {
                                    }
                                } else {
                                    sm2Var = null;
                                }
                            }
                            chb chbVar = ohbVar.B0;
                            if (sm2Var == null) {
                                chbVar.o(null);
                                ohbVar.B0.b();
                                ohbVar.J0.setSelected((sm2) null);
                                tgb tgbVar = ohbVar.C0;
                                if (tgbVar != null) {
                                    tgbVar.recordHevc = !ohbVar.B0.i();
                                }
                                ohbVar.J0.a(false, true);
                                ohbVar.m0(true);
                                break;
                            } else {
                                ohbVar.A0 = sm2Var;
                                chbVar.o(sm2Var);
                                ohbVar.J0.setSelected(sm2Var);
                                int indexOf = sm2.a().indexOf(sm2Var);
                                if (indexOf >= 0) {
                                    ohbVar.J0.a.z0(indexOf);
                                }
                                tgb tgbVar2 = ohbVar.C0;
                                if (tgbVar2 != null) {
                                    tgbVar2.recordHevc = !ohbVar.B0.i();
                                }
                                ohbVar.H0.setDrawable(new tm2(sm2Var, false));
                                ohbVar.c0(ohbVar.I0, ohbVar.J0.e, true);
                                ohbVar.P0.e(true, ohbVar.B0.i() ? ohbVar.B0.getFilledProgress() : 0.0f);
                            }
                        }
                    }
                    ohbVar.M1 = true;
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            wdb l2 = wdb.l((ms6) arrayList.get(i7));
                            l2.M0 = (Bitmap) arrayList2.get(i7);
                            l2.J0 = ohbVar.w0;
                            l2.K0 = ohbVar.x0;
                            l2.z();
                            if (!bool.booleanValue()) {
                                if (ohbVar.L1 == null) {
                                    ohbVar.L1 = l2;
                                } else {
                                    if (ohbVar.I1 == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        ohbVar.I1 = arrayList3;
                                        arrayList3.add(ohbVar.L1);
                                    }
                                    if (ohbVar.I1.size() < 10) {
                                        ohbVar.I1.add(l2);
                                    }
                                }
                                i7++;
                            } else if (ohbVar.B0.l(l2)) {
                                ohbVar.L1 = wdb.a(ohbVar.B0.getLayout(), ohbVar.B0.getContent());
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (ohbVar.I1 != null) {
                        ohbVar.i0(false, true);
                        ohbVar.R0.a(ohbVar.P1);
                        eb9 eb9Var = ohbVar.P0;
                        boolean z6 = ohbVar.P1 == 1;
                        eb9Var.o0 = -1.0f;
                        eb9Var.p0 = z6;
                        eb9Var.invalidate();
                        ohbVar.J1 = new ArrayList();
                        ohbVar.K1 = new ArrayList();
                        for (int i8 = 0; i8 < ohbVar.I1.size(); i8 = en4.g(i8, i8, 1, ohbVar.K1)) {
                            ohbVar.J1.add(Integer.valueOf(i8));
                        }
                        ohbVar.B0.n(null);
                        ohbVar.J0.a(false, true);
                        ohbVar.m0(true);
                        ohbVar.d(false);
                        ohbVar.J(1, true);
                        kgb kgbVar = ohbVar.e1;
                        if (kgbVar != null) {
                            pf7 pf7Var = kgbVar.h;
                            if (!kgbVar.J && !kgbVar.N && (i3 = ah7.e1().getInt("multistorieshint", 0)) < 3) {
                                ah7.e1().edit().putInt("multistorieshint", i3 + 1).apply();
                                pl.r(pf7Var);
                                kgbVar.J = true;
                                kgbVar.invalidate();
                                pl.f3(pf7Var, 5500L);
                            }
                        }
                        bx4 bx4Var = ohbVar.N0;
                        if (bx4Var != null) {
                            ohbVar.m2 = bx4Var.e.d0();
                            ohbVar.n2 = ohbVar.N0.getSelectedAlbum();
                            break;
                        }
                    } else {
                        wdb wdbVar = ohbVar.L1;
                        if (wdbVar != null) {
                            wdbVar.A();
                        }
                        ohbVar.J0.a(false, true);
                        ohbVar.m0(true);
                        ohbVar.d(false);
                        bx4 bx4Var2 = ohbVar.N0;
                        if (bx4Var2 != null) {
                            ohbVar.m2 = bx4Var2.e.d0();
                            ohbVar.n2 = ohbVar.N0.getSelectedAlbum();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
