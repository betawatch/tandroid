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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sj6 implements igc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq7 b;

    public /* synthetic */ sj6(hq7 hq7Var, byte b) {
        this.a = b;
        this.b = hq7Var;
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
    @Override // igc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        final String str;
        final boolean z2;
        a77 a77Var;
        a77 a77Var2;
        boolean z3;
        fx0 fx0Var;
        int i3;
        kl2 kl2Var;
        byte b = this.a;
        byte b2 = 3;
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                zj6 zj6Var = (zj6) hq7Var;
                Long l = (Long) obj;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj2;
                String str2 = (String) obj3;
                v86 v86Var = zj6Var.n;
                ak6 ak6Var = zj6Var.h0;
                zj6Var.g0 = null;
                zj6Var.f0 = false;
                if (str2 == null || (!"EMPTY".equals(str2) && !"CANCELLED".equals(str2))) {
                    if (l.longValue() != 0 && (ak6Var.getParentActivity() instanceof LaunchActivity)) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            wec h = wec.h(i4);
                            if (h.o() && h.e() == l.longValue() && ConnectionsManager.getInstance(i4).isTestBackend() == ak6Var.F) {
                                if (wec.t0 != i4) {
                                    ((LaunchActivity) ak6Var.getParentActivity()).N0(i4);
                                }
                                ak6Var.finishFragment();
                                ak6Var.x1(false, true);
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (!str2.contains("SESSION_PASSWORD_NEEDED")) {
                            boolean z4 = g11.a;
                            e31.b0(ak6Var).f0(str2, false);
                            break;
                        } else {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i = ((e) ak6Var).currentAccount;
                            ConnectionsManager.getInstance(i).sendRequest(getpassword, new tj6(zj6Var, (byte) 1), 10);
                        }
                    }
                    if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                        ak6Var.B1((TLRPC.TL_auth_authorization) auth_authorization, false);
                        break;
                    }
                } else if (v86Var != null && "CANCELLED".equals(str2)) {
                    v86Var.setText(hl.E2(hl.O2(xd6.M0(2131744555, null), -1, 0, new pj6(zj6Var, b2), null), true));
                    break;
                }
                break;
            case 1:
                final PhotoViewer photoViewer = (PhotoViewer) hq7Var;
                final ClickableSpan clickableSpan = (ClickableSpan) obj;
                final TextView textView = (TextView) obj2;
                Runnable runnable = (Runnable) obj3;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    nx0 nx0Var = new nx0(1, photoViewer.w2, (Context) photoViewer.E, false);
                    nx0Var.t0(-14933463);
                    nx0Var.K(-14933463);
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
                            if (i2 < 0 || (a77Var = photoViewer.S4) == null || a77Var.r1) {
                                z = true;
                            } else {
                                if (!a77.K4(a77Var.k) && !photoViewer.S4.g4() && !a77.Q4(photoViewer.S4.k) && !photoViewer.S4.I3() && (a77Var2 = photoViewer.S4.C) != null) {
                                    a77Var = a77Var2;
                                }
                                long B0 = a77.B0(a77Var.k);
                                int e1 = a77Var.e1();
                                TLRPC.MessageFwdHeader messageFwdHeader = a77Var.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                                    if (peer != null) {
                                        B0 = a77.B1(peer);
                                        e1 = a77Var.k.fwd_from.saved_from_msg_id;
                                    } else {
                                        TLRPC.Peer peer2 = messageFwdHeader.from_id;
                                        if (peer2 != null) {
                                            B0 = a77.B1(peer2);
                                            e1 = a77Var.k.fwd_from.channel_post;
                                        }
                                    }
                                }
                                boolean y = ig3.y(B0);
                                int i5 = photoViewer.U;
                                boolean z5 = true;
                                if (y) {
                                    String K = gd2.K(ef7.s1(i5).M0(Long.valueOf(-B0)), false);
                                    z = z5;
                                    if (K != null) {
                                        url = "https://t.me/" + K + "/" + e1 + "?t=" + hl.o0(i2);
                                        z = z5;
                                    }
                                } else {
                                    TLRPC.User X1 = ef7.s1(i5).X1(Long.valueOf(B0));
                                    String p = jfc.p(X1);
                                    z = z5;
                                    z = z5;
                                    if (X1 != null && p != null) {
                                        url = "https://t.me/" + p + "/" + e1 + "?t=" + hl.o0(i2);
                                        z = z5;
                                    }
                                }
                            }
                            str = url;
                            z2 = false;
                            z3 = z;
                        }
                        nx0Var.P = str;
                        nx0Var.Q = false;
                        String M0 = xd6.M0(2131747536, null);
                        String M02 = xd6.M0(2131751719, null);
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[0] = M0;
                        charSequenceArr[z3] = M02;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: sd8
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
                                    hl.g(str3);
                                    String M03 = z2 ? xd6.M0(2131747014, "PhoneCopied") : str3.startsWith("#") ? xd6.M0(2131749108, "HashtagCopied") : str3.startsWith("@") ? xd6.M0(2131743312, "UsernameCopied") : xd6.M0(2131748667, "LinkCopied");
                                    if (hl.D3()) {
                                        new e31(photoViewer2.f0, photoViewer2.w2).Q(R.raw.voip_invite, 36, M03).j();
                                    }
                                }
                            }
                        };
                        nx0Var.M = charSequenceArr;
                        nx0Var.L = onClickListener;
                        nx0Var.I0 = new ud(runnable, (byte) 2);
                        nx0Var.w = z3;
                        nx0Var.show();
                        photoViewer.f0.performHapticFeedback(0, 2);
                        nx0Var.x0(0, -1, -1);
                        nx0Var.x0(1, -1, -1);
                        nx0Var.t0(-14933463);
                        fx0Var = nx0Var.m0;
                        if (fx0Var != null) {
                            fx0Var.setTextColor(-7697782);
                        }
                        nx0Var.i0 = true;
                        nx0Var.n = true;
                        hl.p3(nx0Var, -14933463, false, null);
                        hl.j3(nx0Var, false);
                        nx0Var.w = true;
                        break;
                    }
                    i2 = -1;
                    if (!url.startsWith("mailto:")) {
                    }
                    nx0Var.P = str;
                    nx0Var.Q = false;
                    String M03 = xd6.M0(2131747536, null);
                    String M022 = xd6.M0(2131751719, null);
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = M03;
                    charSequenceArr2[z3] = M022;
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: sd8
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
                                hl.g(str3);
                                String M032 = z2 ? xd6.M0(2131747014, "PhoneCopied") : str3.startsWith("#") ? xd6.M0(2131749108, "HashtagCopied") : str3.startsWith("@") ? xd6.M0(2131743312, "UsernameCopied") : xd6.M0(2131748667, "LinkCopied");
                                if (hl.D3()) {
                                    new e31(photoViewer2.f0, photoViewer2.w2).Q(R.raw.voip_invite, 36, M032).j();
                                }
                            }
                        }
                    };
                    nx0Var.M = charSequenceArr2;
                    nx0Var.L = onClickListener2;
                    nx0Var.I0 = new ud(runnable, (byte) 2);
                    nx0Var.w = z3;
                    nx0Var.show();
                    photoViewer.f0.performHapticFeedback(0, 2);
                    nx0Var.x0(0, -1, -1);
                    nx0Var.x0(1, -1, -1);
                    nx0Var.t0(-14933463);
                    fx0Var = nx0Var.m0;
                    if (fx0Var != null) {
                    }
                    nx0Var.i0 = true;
                    nx0Var.n = true;
                    hl.p3(nx0Var, -14933463, false, null);
                    hl.j3(nx0Var, false);
                    nx0Var.w = true;
                } else if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                qfb qfbVar = (qfb) hq7Var;
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj3;
                if (qfbVar.g0 == 0 && arrayList != null && !arrayList.isEmpty() && qfbVar.q2 == null && !qfbVar.X && qfbVar.I()) {
                    qfbVar.I1 = null;
                    qfbVar.J1 = null;
                    qfbVar.K1 = null;
                    if (bool.booleanValue()) {
                        if (arrayList.size() + qfbVar.B0.getFilledCount() > qfbVar.B0.getTotalCount()) {
                            int size = arrayList.size() + qfbVar.B0.getFilledCount();
                            ArrayList a = kl2.a();
                            int size2 = a.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj4 = a.get(i6);
                                    i6++;
                                    kl2Var = (kl2) obj4;
                                    if (kl2Var.e.size() >= size) {
                                    }
                                } else {
                                    kl2Var = null;
                                }
                            }
                            efb efbVar = qfbVar.B0;
                            if (kl2Var == null) {
                                efbVar.o(null);
                                qfbVar.B0.b();
                                qfbVar.J0.setSelected((kl2) null);
                                veb vebVar = qfbVar.C0;
                                if (vebVar != null) {
                                    vebVar.recordHevc = !qfbVar.B0.i();
                                }
                                qfbVar.J0.a(false, true);
                                qfbVar.m0(true);
                                break;
                            } else {
                                qfbVar.A0 = kl2Var;
                                efbVar.o(kl2Var);
                                qfbVar.J0.setSelected(kl2Var);
                                int indexOf = kl2.a().indexOf(kl2Var);
                                if (indexOf >= 0) {
                                    qfbVar.J0.a.y0(indexOf);
                                }
                                veb vebVar2 = qfbVar.C0;
                                if (vebVar2 != null) {
                                    vebVar2.recordHevc = !qfbVar.B0.i();
                                }
                                qfbVar.H0.setDrawable(new ll2(kl2Var, false));
                                qfbVar.c0(qfbVar.I0, qfbVar.J0.e, true);
                                qfbVar.P0.e(true, qfbVar.B0.i() ? qfbVar.B0.getFilledProgress() : 0.0f);
                            }
                        }
                    }
                    qfbVar.M1 = true;
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            zbb l2 = zbb.l((uq6) arrayList.get(i7));
                            l2.M0 = (Bitmap) arrayList2.get(i7);
                            l2.J0 = qfbVar.w0;
                            l2.K0 = qfbVar.x0;
                            l2.z();
                            if (!bool.booleanValue()) {
                                if (qfbVar.L1 == null) {
                                    qfbVar.L1 = l2;
                                } else {
                                    if (qfbVar.I1 == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        qfbVar.I1 = arrayList3;
                                        arrayList3.add(qfbVar.L1);
                                    }
                                    if (qfbVar.I1.size() < 10) {
                                        qfbVar.I1.add(l2);
                                    }
                                }
                                i7++;
                            } else if (qfbVar.B0.l(l2)) {
                                qfbVar.L1 = zbb.a(qfbVar.B0.getLayout(), qfbVar.B0.getContent());
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (qfbVar.I1 != null) {
                        qfbVar.i0(false, true);
                        qfbVar.R0.a(qfbVar.P1);
                        i99 i99Var = qfbVar.P0;
                        boolean z6 = qfbVar.P1 == 1;
                        i99Var.o0 = -1.0f;
                        i99Var.p0 = z6;
                        i99Var.invalidate();
                        qfbVar.J1 = new ArrayList();
                        qfbVar.K1 = new ArrayList();
                        for (int i8 = 0; i8 < qfbVar.I1.size(); i8 = se4.g(i8, i8, 1, qfbVar.K1)) {
                            qfbVar.J1.add(Integer.valueOf(i8));
                        }
                        qfbVar.B0.n(null);
                        qfbVar.J0.a(false, true);
                        qfbVar.m0(true);
                        qfbVar.d(false);
                        qfbVar.J(1, true);
                        meb mebVar = qfbVar.e1;
                        if (mebVar != null) {
                            qg7 qg7Var = mebVar.h;
                            if (!mebVar.J && !mebVar.N && (i3 = ef7.e1().getInt("multistorieshint", 0)) < 3) {
                                ef7.e1().edit().putInt("multistorieshint", i3 + 1).apply();
                                hl.r(qg7Var);
                                mebVar.J = true;
                                mebVar.invalidate();
                                hl.e3(qg7Var, 5500L);
                            }
                        }
                        jv4 jv4Var = qfbVar.N0;
                        if (jv4Var != null) {
                            qfbVar.m2 = jv4Var.e.d0();
                            qfbVar.n2 = qfbVar.N0.getSelectedAlbum();
                            break;
                        }
                    } else {
                        zbb zbbVar = qfbVar.L1;
                        if (zbbVar != null) {
                            zbbVar.A();
                        }
                        qfbVar.J0.a(false, true);
                        qfbVar.m0(true);
                        qfbVar.d(false);
                        jv4 jv4Var2 = qfbVar.N0;
                        if (jv4Var2 != null) {
                            qfbVar.m2 = jv4Var2.e.d0();
                            qfbVar.n2 = qfbVar.N0.getSelectedAlbum();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
