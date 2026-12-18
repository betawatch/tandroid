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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nt6 implements tvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r18 b;

    public /* synthetic */ nt6(r18 r18Var, byte b) {
        this.a = b;
        this.b = r18Var;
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
    @Override // tvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        final String str;
        final boolean z2;
        ug7 ug7Var;
        ug7 ug7Var2;
        boolean z3;
        bz0 bz0Var;
        int i3;
        po2 po2Var;
        byte b = this.a;
        byte b2 = 3;
        r18 r18Var = this.b;
        switch (b) {
            case 0:
                tt6 tt6Var = (tt6) r18Var;
                Long l = (Long) obj;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj2;
                String str2 = (String) obj3;
                mi6 mi6Var = tt6Var.n;
                ut6 ut6Var = tt6Var.k0;
                tt6Var.j0 = null;
                tt6Var.i0 = false;
                if (str2 == null || (!"EMPTY".equals(str2) && !"CANCELLED".equals(str2))) {
                    if (l.longValue() != 0 && (ut6Var.getParentActivity() instanceof LaunchActivity)) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            ztc h = ztc.h(i4);
                            if (h.o() && h.e() == l.longValue() && ConnectionsManager.getInstance(i4).isTestBackend() == ut6Var.I) {
                                if (ztc.w0 != i4) {
                                    ((LaunchActivity) ut6Var.getParentActivity()).N0(i4);
                                }
                                ut6Var.finishFragment();
                                ut6Var.G1(false, true);
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (!str2.contains("SESSION_PASSWORD_NEEDED")) {
                            boolean z4 = g31.a;
                            d51.b0(ut6Var).f0(str2, false);
                            break;
                        } else {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i = ((e) ut6Var).currentAccount;
                            ConnectionsManager.getInstance(i).sendRequest(getpassword, new ot6(tt6Var, (byte) 1), 10);
                        }
                    }
                    if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                        ut6Var.K1((TLRPC.TL_auth_authorization) auth_authorization, false);
                        break;
                    }
                } else if (mi6Var != null && "CANCELLED".equals(str2)) {
                    mi6Var.setText(cm.G2(cm.Q2(on6.M0(2131744430, null), -1, 0, new jt6(tt6Var, b2), null), true));
                    break;
                }
                break;
            case 1:
                final PhotoViewer photoViewer = (PhotoViewer) r18Var;
                final ClickableSpan clickableSpan = (ClickableSpan) obj;
                final TextView textView = (TextView) obj2;
                Runnable runnable = (Runnable) obj3;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    jz0 jz0Var = new jz0(1, photoViewer.z2, (Context) photoViewer.H, false);
                    jz0Var.n0(-14933463);
                    jz0Var.E(-14933463);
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
                            if (i2 < 0 || (ug7Var = photoViewer.V4) == null || ug7Var.r1) {
                                z = true;
                            } else {
                                if (!ug7.Q4(ug7Var.k) && !photoViewer.V4.l4() && !ug7.W4(photoViewer.V4.k) && !photoViewer.V4.N3() && (ug7Var2 = photoViewer.V4.C) != null) {
                                    ug7Var = ug7Var2;
                                }
                                long B0 = ug7.B0(ug7Var.k);
                                int f1 = ug7Var.f1();
                                TLRPC.MessageFwdHeader messageFwdHeader = ug7Var.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                                    if (peer != null) {
                                        B0 = ug7.C1(peer);
                                        f1 = ug7Var.k.fwd_from.saved_from_msg_id;
                                    } else {
                                        TLRPC.Peer peer2 = messageFwdHeader.from_id;
                                        if (peer2 != null) {
                                            B0 = ug7.C1(peer2);
                                            f1 = ug7Var.k.fwd_from.channel_post;
                                        }
                                    }
                                }
                                boolean y = gl3.y(B0);
                                int i5 = photoViewer.X;
                                boolean z5 = true;
                                if (y) {
                                    String K = dg2.K(ep7.s1(i5).M0(Long.valueOf(-B0)), false);
                                    z = z5;
                                    if (K != null) {
                                        url = "https://t.me/" + K + "/" + f1 + "?t=" + cm.o0(i2);
                                        z = z5;
                                    }
                                } else {
                                    TLRPC.User X1 = ep7.s1(i5).X1(Long.valueOf(B0));
                                    String p = muc.p(X1);
                                    z = z5;
                                    z = z5;
                                    if (X1 != null && p != null) {
                                        url = "https://t.me/" + p + "/" + f1 + "?t=" + cm.o0(i2);
                                        z = z5;
                                    }
                                }
                            }
                            str = url;
                            z2 = false;
                            z3 = z;
                        }
                        jz0Var.R = str;
                        jz0Var.S = false;
                        String M0 = on6.M0(2131747423, null);
                        String M02 = on6.M0(2131751721, null);
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[0] = M0;
                        charSequenceArr[z3] = M02;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: vp8
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i6) {
                                Drawable[] drawableArr2 = PhotoViewer.i9;
                                PhotoViewer photoViewer2 = PhotoViewer.this;
                                if (i6 == 0) {
                                    photoViewer2.b1(clickableSpan, textView);
                                    return;
                                }
                                if (i6 == 1) {
                                    String str3 = str;
                                    cm.g(str3);
                                    String M03 = z2 ? on6.M0(2131746901, "PhoneCopied") : str3.startsWith("#") ? on6.M0(2131749047, "HashtagCopied") : str3.startsWith("@") ? on6.M0(2131743187, "UsernameCopied") : on6.M0(2131748603, "LinkCopied");
                                    if (cm.F3()) {
                                        new d51(photoViewer2.i0, photoViewer2.z2).Q(R.raw.voip_invite, 36, M03).j();
                                    }
                                }
                            }
                        };
                        jz0Var.O = charSequenceArr;
                        jz0Var.N = onClickListener;
                        jz0Var.J0 = new qe(runnable, (byte) 2);
                        jz0Var.s = z3;
                        jz0Var.show();
                        photoViewer.i0.performHapticFeedback(0, 2);
                        jz0Var.r0(0, -1, -1);
                        jz0Var.r0(1, -1, -1);
                        jz0Var.n0(-14933463);
                        bz0Var = jz0Var.n0;
                        if (bz0Var != null) {
                            bz0Var.setTextColor(-7697782);
                        }
                        jz0Var.j0 = true;
                        jz0Var.h = true;
                        cm.r3(jz0Var, -14933463, false, null);
                        cm.l3(jz0Var, false);
                        jz0Var.s = true;
                        break;
                    }
                    i2 = -1;
                    if (!url.startsWith("mailto:")) {
                    }
                    jz0Var.R = str;
                    jz0Var.S = false;
                    String M03 = on6.M0(2131747423, null);
                    String M022 = on6.M0(2131751721, null);
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = M03;
                    charSequenceArr2[z3] = M022;
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: vp8
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i6) {
                            Drawable[] drawableArr2 = PhotoViewer.i9;
                            PhotoViewer photoViewer2 = PhotoViewer.this;
                            if (i6 == 0) {
                                photoViewer2.b1(clickableSpan, textView);
                                return;
                            }
                            if (i6 == 1) {
                                String str3 = str;
                                cm.g(str3);
                                String M032 = z2 ? on6.M0(2131746901, "PhoneCopied") : str3.startsWith("#") ? on6.M0(2131749047, "HashtagCopied") : str3.startsWith("@") ? on6.M0(2131743187, "UsernameCopied") : on6.M0(2131748603, "LinkCopied");
                                if (cm.F3()) {
                                    new d51(photoViewer2.i0, photoViewer2.z2).Q(R.raw.voip_invite, 36, M032).j();
                                }
                            }
                        }
                    };
                    jz0Var.O = charSequenceArr2;
                    jz0Var.N = onClickListener2;
                    jz0Var.J0 = new qe(runnable, (byte) 2);
                    jz0Var.s = z3;
                    jz0Var.show();
                    photoViewer.i0.performHapticFeedback(0, 2);
                    jz0Var.r0(0, -1, -1);
                    jz0Var.r0(1, -1, -1);
                    jz0Var.n0(-14933463);
                    bz0Var = jz0Var.n0;
                    if (bz0Var != null) {
                    }
                    jz0Var.j0 = true;
                    jz0Var.h = true;
                    cm.r3(jz0Var, -14933463, false, null);
                    cm.l3(jz0Var, false);
                    jz0Var.s = true;
                } else if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                qtb qtbVar = (qtb) r18Var;
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj3;
                if (qtbVar.j0 == 0 && arrayList != null && !arrayList.isEmpty() && qtbVar.t2 == null && !qtbVar.a0 && qtbVar.I()) {
                    qtbVar.L1 = null;
                    qtbVar.M1 = null;
                    qtbVar.N1 = null;
                    if (bool.booleanValue()) {
                        if (arrayList.size() + qtbVar.E0.getFilledCount() > qtbVar.E0.getTotalCount()) {
                            int size = arrayList.size() + qtbVar.E0.getFilledCount();
                            ArrayList a = po2.a();
                            int size2 = a.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj4 = a.get(i6);
                                    i6++;
                                    po2Var = (po2) obj4;
                                    if (po2Var.e.size() >= size) {
                                    }
                                } else {
                                    po2Var = null;
                                }
                            }
                            ftb ftbVar = qtbVar.E0;
                            if (po2Var == null) {
                                ftbVar.o(null);
                                qtbVar.E0.b();
                                qtbVar.M0.setSelected((po2) null);
                                wsb wsbVar = qtbVar.F0;
                                if (wsbVar != null) {
                                    wsbVar.recordHevc = !qtbVar.E0.i();
                                }
                                qtbVar.M0.a(false, true);
                                qtbVar.m0(true);
                                break;
                            } else {
                                qtbVar.D0 = po2Var;
                                ftbVar.o(po2Var);
                                qtbVar.M0.setSelected(po2Var);
                                int indexOf = po2.a().indexOf(po2Var);
                                if (indexOf >= 0) {
                                    qtbVar.M0.a.B0(indexOf);
                                }
                                wsb wsbVar2 = qtbVar.F0;
                                if (wsbVar2 != null) {
                                    wsbVar2.recordHevc = !qtbVar.E0.i();
                                }
                                qtbVar.K0.setDrawable(new qo2(po2Var, false));
                                qtbVar.c0(qtbVar.L0, qtbVar.M0.e, true);
                                qtbVar.S0.e(true, qtbVar.E0.i() ? qtbVar.E0.getFilledProgress() : 0.0f);
                            }
                        }
                    }
                    qtbVar.P1 = true;
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            aqb l2 = aqb.l((p07) arrayList.get(i7));
                            l2.M0 = (Bitmap) arrayList2.get(i7);
                            l2.J0 = qtbVar.z0;
                            l2.K0 = qtbVar.A0;
                            l2.z();
                            if (!bool.booleanValue()) {
                                if (qtbVar.O1 == null) {
                                    qtbVar.O1 = l2;
                                } else {
                                    if (qtbVar.L1 == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        qtbVar.L1 = arrayList3;
                                        arrayList3.add(qtbVar.O1);
                                    }
                                    if (qtbVar.L1.size() < 10) {
                                        qtbVar.L1.add(l2);
                                    }
                                }
                                i7++;
                            } else if (qtbVar.E0.l(l2)) {
                                qtbVar.O1 = aqb.a(qtbVar.E0.getLayout(), qtbVar.E0.getContent());
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (qtbVar.L1 != null) {
                        qtbVar.i0(false, true);
                        qtbVar.U0.a(qtbVar.S1);
                        tl9 tl9Var = qtbVar.S0;
                        boolean z6 = qtbVar.S1 == 1;
                        tl9Var.r0 = -1.0f;
                        tl9Var.s0 = z6;
                        tl9Var.invalidate();
                        qtbVar.M1 = new ArrayList();
                        qtbVar.N1 = new ArrayList();
                        for (int i8 = 0; i8 < qtbVar.L1.size(); i8 = ny6.e(i8, i8, 1, qtbVar.N1)) {
                            qtbVar.M1.add(Integer.valueOf(i8));
                        }
                        qtbVar.E0.n(null);
                        qtbVar.M0.a(false, true);
                        qtbVar.m0(true);
                        qtbVar.d(false);
                        qtbVar.J(1, true);
                        nsb nsbVar = qtbVar.h1;
                        if (nsbVar != null) {
                            vf7 vf7Var = nsbVar.h;
                            if (!nsbVar.M && !nsbVar.Q && (i3 = ep7.e1().getInt("multistorieshint", 0)) < 3) {
                                ep7.e1().edit().putInt("multistorieshint", i3 + 1).apply();
                                cm.r(vf7Var);
                                nsbVar.M = true;
                                nsbVar.invalidate();
                                cm.g3(vf7Var, 5500L);
                            }
                        }
                        l25 l25Var = qtbVar.Q0;
                        if (l25Var != null) {
                            qtbVar.p2 = l25Var.e.d0();
                            qtbVar.q2 = qtbVar.Q0.getSelectedAlbum();
                            break;
                        }
                    } else {
                        aqb aqbVar = qtbVar.O1;
                        if (aqbVar != null) {
                            aqbVar.A();
                        }
                        qtbVar.M0.a(false, true);
                        qtbVar.m0(true);
                        qtbVar.d(false);
                        l25 l25Var2 = qtbVar.Q0;
                        if (l25Var2 != null) {
                            qtbVar.p2 = l25Var2.e.d0();
                            qtbVar.q2 = qtbVar.Q0.getSelectedAlbum();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
