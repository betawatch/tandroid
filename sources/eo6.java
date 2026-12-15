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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eo6 implements umc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov7 b;

    public /* synthetic */ eo6(ov7 ov7Var, byte b) {
        this.a = b;
        this.b = ov7Var;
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
    @Override // umc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        final String str;
        final boolean z2;
        bb7 bb7Var;
        bb7 bb7Var2;
        boolean z3;
        ny0 ny0Var;
        int i3;
        mn2 mn2Var;
        byte b = this.a;
        byte b2 = 3;
        ov7 ov7Var = this.b;
        switch (b) {
            case 0:
                ko6 ko6Var = (ko6) ov7Var;
                Long l = (Long) obj;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj2;
                String str2 = (String) obj3;
                gd6 gd6Var = ko6Var.n;
                lo6 lo6Var = ko6Var.h0;
                ko6Var.g0 = null;
                ko6Var.f0 = false;
                if (str2 == null || (!"EMPTY".equals(str2) && !"CANCELLED".equals(str2))) {
                    if (l.longValue() != 0 && (lo6Var.getParentActivity() instanceof LaunchActivity)) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            glc h = glc.h(i4);
                            if (h.o() && h.e() == l.longValue() && ConnectionsManager.getInstance(i4).isTestBackend() == lo6Var.F) {
                                if (glc.t0 != i4) {
                                    ((LaunchActivity) lo6Var.getParentActivity()).N0(i4);
                                }
                                lo6Var.finishFragment();
                                lo6Var.z1(false, true);
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (!str2.contains("SESSION_PASSWORD_NEEDED")) {
                            boolean z4 = o21.a;
                            m41.b0(lo6Var).f0(str2, false);
                            break;
                        } else {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i = ((e) lo6Var).currentAccount;
                            ConnectionsManager.getInstance(i).sendRequest(getpassword, new fo6(ko6Var, (byte) 1), 10);
                        }
                    }
                    if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                        lo6Var.D1((TLRPC.TL_auth_authorization) auth_authorization, false);
                        break;
                    }
                } else if (gd6Var != null && "CANCELLED".equals(str2)) {
                    gd6Var.setText(bm.G2(bm.Q2(ii6.M0(2131744466, null), -1, 0, new bo6(ko6Var, b2), null), true));
                    break;
                }
                break;
            case 1:
                final PhotoViewer photoViewer = (PhotoViewer) ov7Var;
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
                            if (i2 < 0 || (bb7Var = photoViewer.S4) == null || bb7Var.r1) {
                                z = true;
                            } else {
                                if (!bb7.N4(bb7Var.k) && !photoViewer.S4.i4() && !bb7.T4(photoViewer.S4.k) && !photoViewer.S4.K3() && (bb7Var2 = photoViewer.S4.C) != null) {
                                    bb7Var = bb7Var2;
                                }
                                long B0 = bb7.B0(bb7Var.k);
                                int f1 = bb7Var.f1();
                                TLRPC.MessageFwdHeader messageFwdHeader = bb7Var.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                                    if (peer != null) {
                                        B0 = bb7.C1(peer);
                                        f1 = bb7Var.k.fwd_from.saved_from_msg_id;
                                    } else {
                                        TLRPC.Peer peer2 = messageFwdHeader.from_id;
                                        if (peer2 != null) {
                                            B0 = bb7.C1(peer2);
                                            f1 = bb7Var.k.fwd_from.channel_post;
                                        }
                                    }
                                }
                                boolean y = si3.y(B0);
                                int i5 = photoViewer.U;
                                boolean z5 = true;
                                if (y) {
                                    String K = bf2.K(mj7.s1(i5).M0(Long.valueOf(-B0)), false);
                                    z = z5;
                                    if (K != null) {
                                        url = "https://t.me/" + K + "/" + f1 + "?t=" + bm.o0(i2);
                                        z = z5;
                                    }
                                } else {
                                    TLRPC.User X1 = mj7.s1(i5).X1(Long.valueOf(B0));
                                    String p = tlc.p(X1);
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
                        String M0 = ii6.M0(2131747459, null);
                        String M02 = ii6.M0(2131751721, null);
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[0] = M0;
                        charSequenceArr[z3] = M02;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: dj8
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
                                    String M03 = z2 ? ii6.M0(2131746937, "PhoneCopied") : str3.startsWith("#") ? ii6.M0(2131749083, "HashtagCopied") : str3.startsWith("@") ? ii6.M0(2131743223, "UsernameCopied") : ii6.M0(2131748639, "LinkCopied");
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
                    String M03 = ii6.M0(2131747459, null);
                    String M022 = ii6.M0(2131751721, null);
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = M03;
                    charSequenceArr2[z3] = M022;
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: dj8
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
                                String M032 = z2 ? ii6.M0(2131746937, "PhoneCopied") : str3.startsWith("#") ? ii6.M0(2131749083, "HashtagCopied") : str3.startsWith("@") ? ii6.M0(2131743223, "UsernameCopied") : ii6.M0(2131748639, "LinkCopied");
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
                xlb xlbVar = (xlb) ov7Var;
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj3;
                if (xlbVar.g0 == 0 && arrayList != null && !arrayList.isEmpty() && xlbVar.q2 == null && !xlbVar.X && xlbVar.I()) {
                    xlbVar.I1 = null;
                    xlbVar.J1 = null;
                    xlbVar.K1 = null;
                    if (bool.booleanValue()) {
                        if (arrayList.size() + xlbVar.B0.getFilledCount() > xlbVar.B0.getTotalCount()) {
                            int size = arrayList.size() + xlbVar.B0.getFilledCount();
                            ArrayList a = mn2.a();
                            int size2 = a.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj4 = a.get(i6);
                                    i6++;
                                    mn2Var = (mn2) obj4;
                                    if (mn2Var.e.size() >= size) {
                                    }
                                } else {
                                    mn2Var = null;
                                }
                            }
                            llb llbVar = xlbVar.B0;
                            if (mn2Var == null) {
                                llbVar.o(null);
                                xlbVar.B0.b();
                                xlbVar.J0.setSelected((mn2) null);
                                clb clbVar = xlbVar.C0;
                                if (clbVar != null) {
                                    clbVar.recordHevc = !xlbVar.B0.i();
                                }
                                xlbVar.J0.a(false, true);
                                xlbVar.m0(true);
                                break;
                            } else {
                                xlbVar.A0 = mn2Var;
                                llbVar.o(mn2Var);
                                xlbVar.J0.setSelected(mn2Var);
                                int indexOf = mn2.a().indexOf(mn2Var);
                                if (indexOf >= 0) {
                                    xlbVar.J0.a.A0(indexOf);
                                }
                                clb clbVar2 = xlbVar.C0;
                                if (clbVar2 != null) {
                                    clbVar2.recordHevc = !xlbVar.B0.i();
                                }
                                xlbVar.H0.setDrawable(new nn2(mn2Var, false));
                                xlbVar.c0(xlbVar.I0, xlbVar.J0.e, true);
                                xlbVar.P0.e(true, xlbVar.B0.i() ? xlbVar.B0.getFilledProgress() : 0.0f);
                            }
                        }
                    }
                    xlbVar.M1 = true;
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            gib l2 = gib.l((uu6) arrayList.get(i7));
                            l2.M0 = (Bitmap) arrayList2.get(i7);
                            l2.J0 = xlbVar.w0;
                            l2.K0 = xlbVar.x0;
                            l2.z();
                            if (!bool.booleanValue()) {
                                if (xlbVar.L1 == null) {
                                    xlbVar.L1 = l2;
                                } else {
                                    if (xlbVar.I1 == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        xlbVar.I1 = arrayList3;
                                        arrayList3.add(xlbVar.L1);
                                    }
                                    if (xlbVar.I1.size() < 10) {
                                        xlbVar.I1.add(l2);
                                    }
                                }
                                i7++;
                            } else if (xlbVar.B0.l(l2)) {
                                xlbVar.L1 = gib.a(xlbVar.B0.getLayout(), xlbVar.B0.getContent());
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (xlbVar.I1 != null) {
                        xlbVar.i0(false, true);
                        xlbVar.R0.a(xlbVar.P1);
                        we9 we9Var = xlbVar.P0;
                        boolean z6 = xlbVar.P1 == 1;
                        we9Var.o0 = -1.0f;
                        we9Var.p0 = z6;
                        we9Var.invalidate();
                        xlbVar.J1 = new ArrayList();
                        xlbVar.K1 = new ArrayList();
                        for (int i8 = 0; i8 < xlbVar.I1.size(); i8 = jo4.g(i8, i8, 1, xlbVar.K1)) {
                            xlbVar.J1.add(Integer.valueOf(i8));
                        }
                        xlbVar.B0.n(null);
                        xlbVar.J0.a(false, true);
                        xlbVar.m0(true);
                        xlbVar.d(false);
                        xlbVar.J(1, true);
                        tkb tkbVar = xlbVar.e1;
                        if (tkbVar != null) {
                            da7 da7Var = tkbVar.h;
                            if (!tkbVar.J && !tkbVar.N && (i3 = mj7.e1().getInt("multistorieshint", 0)) < 3) {
                                mj7.e1().edit().putInt("multistorieshint", i3 + 1).apply();
                                bm.r(da7Var);
                                tkbVar.J = true;
                                tkbVar.invalidate();
                                bm.g3(da7Var, 5500L);
                            }
                        }
                        iy4 iy4Var = xlbVar.N0;
                        if (iy4Var != null) {
                            xlbVar.m2 = iy4Var.e.d0();
                            xlbVar.n2 = xlbVar.N0.getSelectedAlbum();
                            break;
                        }
                    } else {
                        gib gibVar = xlbVar.L1;
                        if (gibVar != null) {
                            gibVar.A();
                        }
                        xlbVar.J0.a(false, true);
                        xlbVar.m0(true);
                        xlbVar.d(false);
                        iy4 iy4Var2 = xlbVar.N0;
                        if (iy4Var2 != null) {
                            xlbVar.m2 = iy4Var2.e.d0();
                            xlbVar.n2 = xlbVar.N0.getSelectedAlbum();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
