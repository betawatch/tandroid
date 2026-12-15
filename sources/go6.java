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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class go6 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv7 b;

    public /* synthetic */ go6(qv7 qv7Var, byte b) {
        this.a = b;
        this.b = qv7Var;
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
    @Override // xmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        final String str;
        final boolean z2;
        db7 db7Var;
        db7 db7Var2;
        boolean z3;
        ny0 ny0Var;
        int i3;
        mn2 mn2Var;
        byte b = this.a;
        byte b2 = 3;
        qv7 qv7Var = this.b;
        switch (b) {
            case 0:
                mo6 mo6Var = (mo6) qv7Var;
                Long l = (Long) obj;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj2;
                String str2 = (String) obj3;
                id6 id6Var = mo6Var.n;
                no6 no6Var = mo6Var.h0;
                mo6Var.g0 = null;
                mo6Var.f0 = false;
                if (str2 == null || (!"EMPTY".equals(str2) && !"CANCELLED".equals(str2))) {
                    if (l.longValue() != 0 && (no6Var.getParentActivity() instanceof LaunchActivity)) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            ilc h = ilc.h(i4);
                            if (h.o() && h.e() == l.longValue() && ConnectionsManager.getInstance(i4).isTestBackend() == no6Var.F) {
                                if (ilc.t0 != i4) {
                                    ((LaunchActivity) no6Var.getParentActivity()).N0(i4);
                                }
                                no6Var.finishFragment();
                                no6Var.z1(false, true);
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (!str2.contains("SESSION_PASSWORD_NEEDED")) {
                            boolean z4 = o21.a;
                            m41.b0(no6Var).f0(str2, false);
                            break;
                        } else {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i = ((e) no6Var).currentAccount;
                            ConnectionsManager.getInstance(i).sendRequest(getpassword, new ho6(mo6Var, (byte) 1), 10);
                        }
                    }
                    if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                        no6Var.D1((TLRPC.TL_auth_authorization) auth_authorization, false);
                        break;
                    }
                } else if (id6Var != null && "CANCELLED".equals(str2)) {
                    id6Var.setText(bm.G2(bm.Q2(ki6.M0(2131744466, null), -1, 0, new do6(mo6Var, b2), null), true));
                    break;
                }
                break;
            case 1:
                final PhotoViewer photoViewer = (PhotoViewer) qv7Var;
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
                            if (i2 < 0 || (db7Var = photoViewer.S4) == null || db7Var.r1) {
                                z = true;
                            } else {
                                if (!db7.N4(db7Var.k) && !photoViewer.S4.i4() && !db7.T4(photoViewer.S4.k) && !photoViewer.S4.K3() && (db7Var2 = photoViewer.S4.C) != null) {
                                    db7Var = db7Var2;
                                }
                                long B0 = db7.B0(db7Var.k);
                                int f1 = db7Var.f1();
                                TLRPC.MessageFwdHeader messageFwdHeader = db7Var.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                                    if (peer != null) {
                                        B0 = db7.C1(peer);
                                        f1 = db7Var.k.fwd_from.saved_from_msg_id;
                                    } else {
                                        TLRPC.Peer peer2 = messageFwdHeader.from_id;
                                        if (peer2 != null) {
                                            B0 = db7.C1(peer2);
                                            f1 = db7Var.k.fwd_from.channel_post;
                                        }
                                    }
                                }
                                boolean y = si3.y(B0);
                                int i5 = photoViewer.U;
                                boolean z5 = true;
                                if (y) {
                                    String K = bf2.K(oj7.s1(i5).M0(Long.valueOf(-B0)), false);
                                    z = z5;
                                    if (K != null) {
                                        url = "https://t.me/" + K + "/" + f1 + "?t=" + bm.o0(i2);
                                        z = z5;
                                    }
                                } else {
                                    TLRPC.User X1 = oj7.s1(i5).X1(Long.valueOf(B0));
                                    String p = wlc.p(X1);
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
                        String M0 = ki6.M0(2131747459, null);
                        String M02 = ki6.M0(2131751721, null);
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[0] = M0;
                        charSequenceArr[z3] = M02;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: fj8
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
                                    String M03 = z2 ? ki6.M0(2131746937, "PhoneCopied") : str3.startsWith("#") ? ki6.M0(2131749083, "HashtagCopied") : str3.startsWith("@") ? ki6.M0(2131743223, "UsernameCopied") : ki6.M0(2131748639, "LinkCopied");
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
                    String M03 = ki6.M0(2131747459, null);
                    String M022 = ki6.M0(2131751721, null);
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = M03;
                    charSequenceArr2[z3] = M022;
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: fj8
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
                                String M032 = z2 ? ki6.M0(2131746937, "PhoneCopied") : str3.startsWith("#") ? ki6.M0(2131749083, "HashtagCopied") : str3.startsWith("@") ? ki6.M0(2131743223, "UsernameCopied") : ki6.M0(2131748639, "LinkCopied");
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
                zlb zlbVar = (zlb) qv7Var;
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj3;
                if (zlbVar.g0 == 0 && arrayList != null && !arrayList.isEmpty() && zlbVar.q2 == null && !zlbVar.X && zlbVar.I()) {
                    zlbVar.I1 = null;
                    zlbVar.J1 = null;
                    zlbVar.K1 = null;
                    if (bool.booleanValue()) {
                        if (arrayList.size() + zlbVar.B0.getFilledCount() > zlbVar.B0.getTotalCount()) {
                            int size = arrayList.size() + zlbVar.B0.getFilledCount();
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
                            nlb nlbVar = zlbVar.B0;
                            if (mn2Var == null) {
                                nlbVar.o(null);
                                zlbVar.B0.b();
                                zlbVar.J0.setSelected((mn2) null);
                                elb elbVar = zlbVar.C0;
                                if (elbVar != null) {
                                    elbVar.recordHevc = !zlbVar.B0.i();
                                }
                                zlbVar.J0.a(false, true);
                                zlbVar.m0(true);
                                break;
                            } else {
                                zlbVar.A0 = mn2Var;
                                nlbVar.o(mn2Var);
                                zlbVar.J0.setSelected(mn2Var);
                                int indexOf = mn2.a().indexOf(mn2Var);
                                if (indexOf >= 0) {
                                    zlbVar.J0.a.A0(indexOf);
                                }
                                elb elbVar2 = zlbVar.C0;
                                if (elbVar2 != null) {
                                    elbVar2.recordHevc = !zlbVar.B0.i();
                                }
                                zlbVar.H0.setDrawable(new nn2(mn2Var, false));
                                zlbVar.c0(zlbVar.I0, zlbVar.J0.e, true);
                                zlbVar.P0.e(true, zlbVar.B0.i() ? zlbVar.B0.getFilledProgress() : 0.0f);
                            }
                        }
                    }
                    zlbVar.M1 = true;
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            iib l2 = iib.l((wu6) arrayList.get(i7));
                            l2.M0 = (Bitmap) arrayList2.get(i7);
                            l2.J0 = zlbVar.w0;
                            l2.K0 = zlbVar.x0;
                            l2.z();
                            if (!bool.booleanValue()) {
                                if (zlbVar.L1 == null) {
                                    zlbVar.L1 = l2;
                                } else {
                                    if (zlbVar.I1 == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        zlbVar.I1 = arrayList3;
                                        arrayList3.add(zlbVar.L1);
                                    }
                                    if (zlbVar.I1.size() < 10) {
                                        zlbVar.I1.add(l2);
                                    }
                                }
                                i7++;
                            } else if (zlbVar.B0.l(l2)) {
                                zlbVar.L1 = iib.a(zlbVar.B0.getLayout(), zlbVar.B0.getContent());
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (zlbVar.I1 != null) {
                        zlbVar.i0(false, true);
                        zlbVar.R0.a(zlbVar.P1);
                        ye9 ye9Var = zlbVar.P0;
                        boolean z6 = zlbVar.P1 == 1;
                        ye9Var.o0 = -1.0f;
                        ye9Var.p0 = z6;
                        ye9Var.invalidate();
                        zlbVar.J1 = new ArrayList();
                        zlbVar.K1 = new ArrayList();
                        for (int i8 = 0; i8 < zlbVar.I1.size(); i8 = jo4.g(i8, i8, 1, zlbVar.K1)) {
                            zlbVar.J1.add(Integer.valueOf(i8));
                        }
                        zlbVar.B0.n(null);
                        zlbVar.J0.a(false, true);
                        zlbVar.m0(true);
                        zlbVar.d(false);
                        zlbVar.J(1, true);
                        vkb vkbVar = zlbVar.e1;
                        if (vkbVar != null) {
                            da7 da7Var = vkbVar.h;
                            if (!vkbVar.J && !vkbVar.N && (i3 = oj7.e1().getInt("multistorieshint", 0)) < 3) {
                                oj7.e1().edit().putInt("multistorieshint", i3 + 1).apply();
                                bm.r(da7Var);
                                vkbVar.J = true;
                                vkbVar.invalidate();
                                bm.g3(da7Var, 5500L);
                            }
                        }
                        ky4 ky4Var = zlbVar.N0;
                        if (ky4Var != null) {
                            zlbVar.m2 = ky4Var.e.d0();
                            zlbVar.n2 = zlbVar.N0.getSelectedAlbum();
                            break;
                        }
                    } else {
                        iib iibVar = zlbVar.L1;
                        if (iibVar != null) {
                            iibVar.A();
                        }
                        zlbVar.J0.a(false, true);
                        zlbVar.m0(true);
                        zlbVar.d(false);
                        ky4 ky4Var2 = zlbVar.N0;
                        if (ky4Var2 != null) {
                            zlbVar.m2 = ky4Var2.e.d0();
                            zlbVar.n2 = zlbVar.N0.getSelectedAlbum();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
