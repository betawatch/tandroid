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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class am6 implements hkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut7 b;

    public /* synthetic */ am6(ut7 ut7Var, byte b) {
        this.a = b;
        this.b = ut7Var;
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
    @Override // hkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        final String str;
        final boolean z2;
        k97 k97Var;
        k97 k97Var2;
        boolean z3;
        iy0 iy0Var;
        int i3;
        vm2 vm2Var;
        byte b = this.a;
        byte b2 = 3;
        ut7 ut7Var = this.b;
        switch (b) {
            case 0:
                hm6 hm6Var = (hm6) ut7Var;
                Long l = (Long) obj;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj2;
                String str2 = (String) obj3;
                db6 db6Var = hm6Var.n;
                im6 im6Var = hm6Var.h0;
                hm6Var.g0 = null;
                hm6Var.f0 = false;
                if (str2 == null || (!"EMPTY".equals(str2) && !"CANCELLED".equals(str2))) {
                    if (l.longValue() != 0 && (im6Var.getParentActivity() instanceof LaunchActivity)) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            uic h = uic.h(i4);
                            if (h.o() && h.e() == l.longValue() && ConnectionsManager.getInstance(i4).isTestBackend() == im6Var.F) {
                                if (uic.t0 != i4) {
                                    ((LaunchActivity) im6Var.getParentActivity()).N0(i4);
                                }
                                im6Var.finishFragment();
                                im6Var.y1(false, true);
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (!str2.contains("SESSION_PASSWORD_NEEDED")) {
                            boolean z4 = j21.a;
                            h41.b0(im6Var).f0(str2, false);
                            break;
                        } else {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i = ((e) im6Var).currentAccount;
                            ConnectionsManager.getInstance(i).sendRequest(getpassword, new bm6(hm6Var, (byte) 1), 10);
                        }
                    }
                    if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                        im6Var.C1((TLRPC.TL_auth_authorization) auth_authorization, false);
                        break;
                    }
                } else if (db6Var != null && "CANCELLED".equals(str2)) {
                    db6Var.setText(ul.F2(ul.P2(fg6.M0(2131744505, null), -1, 0, new xl6(hm6Var, b2), null), true));
                    break;
                }
                break;
            case 1:
                final PhotoViewer photoViewer = (PhotoViewer) ut7Var;
                final ClickableSpan clickableSpan = (ClickableSpan) obj;
                final TextView textView = (TextView) obj2;
                Runnable runnable = (Runnable) obj3;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    qy0 qy0Var = new qy0(1, photoViewer.w2, (Context) photoViewer.E, false);
                    qy0Var.o0(-14933463);
                    qy0Var.G(-14933463);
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
                            if (i2 < 0 || (k97Var = photoViewer.S4) == null || k97Var.r1) {
                                z = true;
                            } else {
                                if (!k97.L4(k97Var.k) && !photoViewer.S4.h4() && !k97.R4(photoViewer.S4.k) && !photoViewer.S4.J3() && (k97Var2 = photoViewer.S4.C) != null) {
                                    k97Var = k97Var2;
                                }
                                long B0 = k97.B0(k97Var.k);
                                int f1 = k97Var.f1();
                                TLRPC.MessageFwdHeader messageFwdHeader = k97Var.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                                    if (peer != null) {
                                        B0 = k97.C1(peer);
                                        f1 = k97Var.k.fwd_from.saved_from_msg_id;
                                    } else {
                                        TLRPC.Peer peer2 = messageFwdHeader.from_id;
                                        if (peer2 != null) {
                                            B0 = k97.C1(peer2);
                                            f1 = k97Var.k.fwd_from.channel_post;
                                        }
                                    }
                                }
                                boolean y = ai3.y(B0);
                                int i5 = photoViewer.U;
                                boolean z5 = true;
                                if (y) {
                                    String K = se2.K(qh7.s1(i5).M0(Long.valueOf(-B0)), false);
                                    z = z5;
                                    if (K != null) {
                                        url = "https://t.me/" + K + "/" + f1 + "?t=" + ul.o0(i2);
                                        z = z5;
                                    }
                                } else {
                                    TLRPC.User X1 = qh7.s1(i5).X1(Long.valueOf(B0));
                                    String p = ijc.p(X1);
                                    z = z5;
                                    z = z5;
                                    if (X1 != null && p != null) {
                                        url = "https://t.me/" + p + "/" + f1 + "?t=" + ul.o0(i2);
                                        z = z5;
                                    }
                                }
                            }
                            str = url;
                            z2 = false;
                            z3 = z;
                        }
                        qy0Var.O = str;
                        qy0Var.P = false;
                        String M0 = fg6.M0(2131747492, null);
                        String M02 = fg6.M0(2131751720, null);
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[0] = M0;
                        charSequenceArr[z3] = M02;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: ch8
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
                                    ul.g(str3);
                                    String M03 = z2 ? fg6.M0(2131746970, "PhoneCopied") : str3.startsWith("#") ? fg6.M0(2131749109, "HashtagCopied") : str3.startsWith("@") ? fg6.M0(2131743262, "UsernameCopied") : fg6.M0(2131748665, "LinkCopied");
                                    if (ul.E3()) {
                                        new h41(photoViewer2.f0, photoViewer2.w2).Q(R.raw.voip_invite, 36, M03).j();
                                    }
                                }
                            }
                        };
                        qy0Var.L = charSequenceArr;
                        qy0Var.K = onClickListener;
                        qy0Var.G0 = new ie(runnable, (byte) 2);
                        qy0Var.s = z3;
                        qy0Var.show();
                        photoViewer.f0.performHapticFeedback(0, 2);
                        qy0Var.s0(0, -1, -1);
                        qy0Var.s0(1, -1, -1);
                        qy0Var.o0(-14933463);
                        iy0Var = qy0Var.k0;
                        if (iy0Var != null) {
                            iy0Var.setTextColor(-7697782);
                        }
                        qy0Var.g0 = true;
                        qy0Var.h = true;
                        ul.q3(qy0Var, -14933463, false, null);
                        ul.k3(qy0Var, false);
                        qy0Var.s = true;
                        break;
                    }
                    i2 = -1;
                    if (!url.startsWith("mailto:")) {
                    }
                    qy0Var.O = str;
                    qy0Var.P = false;
                    String M03 = fg6.M0(2131747492, null);
                    String M022 = fg6.M0(2131751720, null);
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = M03;
                    charSequenceArr2[z3] = M022;
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: ch8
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
                                ul.g(str3);
                                String M032 = z2 ? fg6.M0(2131746970, "PhoneCopied") : str3.startsWith("#") ? fg6.M0(2131749109, "HashtagCopied") : str3.startsWith("@") ? fg6.M0(2131743262, "UsernameCopied") : fg6.M0(2131748665, "LinkCopied");
                                if (ul.E3()) {
                                    new h41(photoViewer2.f0, photoViewer2.w2).Q(R.raw.voip_invite, 36, M032).j();
                                }
                            }
                        }
                    };
                    qy0Var.L = charSequenceArr2;
                    qy0Var.K = onClickListener2;
                    qy0Var.G0 = new ie(runnable, (byte) 2);
                    qy0Var.s = z3;
                    qy0Var.show();
                    photoViewer.f0.performHapticFeedback(0, 2);
                    qy0Var.s0(0, -1, -1);
                    qy0Var.s0(1, -1, -1);
                    qy0Var.o0(-14933463);
                    iy0Var = qy0Var.k0;
                    if (iy0Var != null) {
                    }
                    qy0Var.g0 = true;
                    qy0Var.h = true;
                    ul.q3(qy0Var, -14933463, false, null);
                    ul.k3(qy0Var, false);
                    qy0Var.s = true;
                } else if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                kjb kjbVar = (kjb) ut7Var;
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj3;
                if (kjbVar.g0 == 0 && arrayList != null && !arrayList.isEmpty() && kjbVar.q2 == null && !kjbVar.X && kjbVar.I()) {
                    kjbVar.I1 = null;
                    kjbVar.J1 = null;
                    kjbVar.K1 = null;
                    if (bool.booleanValue()) {
                        if (arrayList.size() + kjbVar.B0.getFilledCount() > kjbVar.B0.getTotalCount()) {
                            int size = arrayList.size() + kjbVar.B0.getFilledCount();
                            ArrayList a = vm2.a();
                            int size2 = a.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj4 = a.get(i6);
                                    i6++;
                                    vm2Var = (vm2) obj4;
                                    if (vm2Var.e.size() >= size) {
                                    }
                                } else {
                                    vm2Var = null;
                                }
                            }
                            yib yibVar = kjbVar.B0;
                            if (vm2Var == null) {
                                yibVar.o(null);
                                kjbVar.B0.b();
                                kjbVar.J0.setSelected((vm2) null);
                                pib pibVar = kjbVar.C0;
                                if (pibVar != null) {
                                    pibVar.recordHevc = !kjbVar.B0.i();
                                }
                                kjbVar.J0.a(false, true);
                                kjbVar.m0(true);
                                break;
                            } else {
                                kjbVar.A0 = vm2Var;
                                yibVar.o(vm2Var);
                                kjbVar.J0.setSelected(vm2Var);
                                int indexOf = vm2.a().indexOf(vm2Var);
                                if (indexOf >= 0) {
                                    kjbVar.J0.a.z0(indexOf);
                                }
                                pib pibVar2 = kjbVar.C0;
                                if (pibVar2 != null) {
                                    pibVar2.recordHevc = !kjbVar.B0.i();
                                }
                                kjbVar.H0.setDrawable(new wm2(vm2Var, false));
                                kjbVar.c0(kjbVar.I0, kjbVar.J0.e, true);
                                kjbVar.P0.e(true, kjbVar.B0.i() ? kjbVar.B0.getFilledProgress() : 0.0f);
                            }
                        }
                    }
                    kjbVar.M1 = true;
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            ufb l2 = ufb.l((ct6) arrayList.get(i7));
                            l2.M0 = (Bitmap) arrayList2.get(i7);
                            l2.J0 = kjbVar.w0;
                            l2.K0 = kjbVar.x0;
                            l2.z();
                            if (!bool.booleanValue()) {
                                if (kjbVar.L1 == null) {
                                    kjbVar.L1 = l2;
                                } else {
                                    if (kjbVar.I1 == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        kjbVar.I1 = arrayList3;
                                        arrayList3.add(kjbVar.L1);
                                    }
                                    if (kjbVar.I1.size() < 10) {
                                        kjbVar.I1.add(l2);
                                    }
                                }
                                i7++;
                            } else if (kjbVar.B0.l(l2)) {
                                kjbVar.L1 = ufb.a(kjbVar.B0.getLayout(), kjbVar.B0.getContent());
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (kjbVar.I1 != null) {
                        kjbVar.i0(false, true);
                        kjbVar.R0.a(kjbVar.P1);
                        uc9 uc9Var = kjbVar.P0;
                        boolean z6 = kjbVar.P1 == 1;
                        uc9Var.o0 = -1.0f;
                        uc9Var.p0 = z6;
                        uc9Var.invalidate();
                        kjbVar.J1 = new ArrayList();
                        kjbVar.K1 = new ArrayList();
                        for (int i8 = 0; i8 < kjbVar.I1.size(); i8 = xg4.g(i8, i8, 1, kjbVar.K1)) {
                            kjbVar.J1.add(Integer.valueOf(i8));
                        }
                        kjbVar.B0.n(null);
                        kjbVar.J0.a(false, true);
                        kjbVar.m0(true);
                        kjbVar.d(false);
                        kjbVar.J(1, true);
                        gib gibVar = kjbVar.e1;
                        if (gibVar != null) {
                            ub7 ub7Var = gibVar.h;
                            if (!gibVar.J && !gibVar.N && (i3 = qh7.e1().getInt("multistorieshint", 0)) < 3) {
                                qh7.e1().edit().putInt("multistorieshint", i3 + 1).apply();
                                ul.r(ub7Var);
                                gibVar.J = true;
                                gibVar.invalidate();
                                ul.f3(ub7Var, 5500L);
                            }
                        }
                        px4 px4Var = kjbVar.N0;
                        if (px4Var != null) {
                            kjbVar.m2 = px4Var.e.d0();
                            kjbVar.n2 = kjbVar.N0.getSelectedAlbum();
                            break;
                        }
                    } else {
                        ufb ufbVar = kjbVar.L1;
                        if (ufbVar != null) {
                            ufbVar.A();
                        }
                        kjbVar.J0.a(false, true);
                        kjbVar.m0(true);
                        kjbVar.d(false);
                        px4 px4Var2 = kjbVar.N0;
                        if (px4Var2 != null) {
                            kjbVar.m2 = px4Var2.e.d0();
                            kjbVar.n2 = kjbVar.N0.getSelectedAlbum();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
