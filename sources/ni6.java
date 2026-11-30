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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni6 implements bfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap7 b;

    public /* synthetic */ ni6(ap7 ap7Var, byte b) {
        this.a = b;
        this.b = ap7Var;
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
    @Override // bfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        final String str;
        final boolean z2;
        y57 y57Var;
        y57 y57Var2;
        boolean z3;
        fx0 fx0Var;
        int i3;
        jl2 jl2Var;
        byte b = this.a;
        byte b2 = 3;
        ap7 ap7Var = this.b;
        switch (b) {
            case 0:
                ui6 ui6Var = (ui6) ap7Var;
                Long l = (Long) obj;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj2;
                String str2 = (String) obj3;
                s76 s76Var = ui6Var.n;
                vi6 vi6Var = ui6Var.h0;
                ui6Var.g0 = null;
                ui6Var.f0 = false;
                if (str2 == null || (!"EMPTY".equals(str2) && !"CANCELLED".equals(str2))) {
                    if (l.longValue() != 0 && (vi6Var.getParentActivity() instanceof LaunchActivity)) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            pdc h = pdc.h(i4);
                            if (h.o() && h.e() == l.longValue() && ConnectionsManager.getInstance(i4).isTestBackend() == vi6Var.F) {
                                if (pdc.t0 != i4) {
                                    ((LaunchActivity) vi6Var.getParentActivity()).N0(i4);
                                }
                                vi6Var.finishFragment();
                                vi6Var.x1(false, true);
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (!str2.contains("SESSION_PASSWORD_NEEDED")) {
                            boolean z4 = g11.a;
                            e31.b0(vi6Var).f0(str2, false);
                            break;
                        } else {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i = ((e) vi6Var).currentAccount;
                            ConnectionsManager.getInstance(i).sendRequest(getpassword, new oi6(ui6Var, (byte) 1), 10);
                        }
                    }
                    if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                        vi6Var.B1((TLRPC.TL_auth_authorization) auth_authorization, false);
                        break;
                    }
                } else if (s76Var != null && "CANCELLED".equals(str2)) {
                    s76Var.setText(gl.E2(gl.O2(sc6.M0(2131744555, null), -1, 0, new ki6(ui6Var, b2), null), true));
                    break;
                }
                break;
            case 1:
                final PhotoViewer photoViewer = (PhotoViewer) ap7Var;
                final ClickableSpan clickableSpan = (ClickableSpan) obj;
                final TextView textView = (TextView) obj2;
                Runnable runnable = (Runnable) obj3;
                Drawable[] drawableArr = PhotoViewer.d9;
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    nx0 nx0Var = new nx0(1, photoViewer.w2, (Context) photoViewer.E, false);
                    nx0Var.s0(-14933463);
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
                            if (i2 < 0 || (y57Var = photoViewer.S4) == null || y57Var.r1) {
                                z = true;
                            } else {
                                if (!y57.K4(y57Var.k) && !photoViewer.S4.g4() && !y57.Q4(photoViewer.S4.k) && !photoViewer.S4.I3() && (y57Var2 = photoViewer.S4.C) != null) {
                                    y57Var = y57Var2;
                                }
                                long B0 = y57.B0(y57Var.k);
                                int e1 = y57Var.e1();
                                TLRPC.MessageFwdHeader messageFwdHeader = y57Var.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                                    if (peer != null) {
                                        B0 = y57.B1(peer);
                                        e1 = y57Var.k.fwd_from.saved_from_msg_id;
                                    } else {
                                        TLRPC.Peer peer2 = messageFwdHeader.from_id;
                                        if (peer2 != null) {
                                            B0 = y57.B1(peer2);
                                            e1 = y57Var.k.fwd_from.channel_post;
                                        }
                                    }
                                }
                                boolean y = fg3.y(B0);
                                int i5 = photoViewer.U;
                                boolean z5 = true;
                                if (y) {
                                    String K = fd2.K(ce7.s1(i5).M0(Long.valueOf(-B0)), false);
                                    z = z5;
                                    if (K != null) {
                                        url = "https://t.me/" + K + "/" + e1 + "?t=" + gl.o0(i2);
                                        z = z5;
                                    }
                                } else {
                                    TLRPC.User X1 = ce7.s1(i5).X1(Long.valueOf(B0));
                                    String p = cec.p(X1);
                                    z = z5;
                                    z = z5;
                                    if (X1 != null && p != null) {
                                        url = "https://t.me/" + p + "/" + e1 + "?t=" + gl.o0(i2);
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
                        String M0 = sc6.M0(2131747536, null);
                        String M02 = sc6.M0(2131751719, null);
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[0] = M0;
                        charSequenceArr[z3] = M02;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: lc8
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i6) {
                                Drawable[] drawableArr2 = PhotoViewer.d9;
                                PhotoViewer photoViewer2 = PhotoViewer.this;
                                if (i6 == 0) {
                                    photoViewer2.b1(clickableSpan, textView);
                                    return;
                                }
                                if (i6 == 1) {
                                    String str3 = str;
                                    gl.g(str3);
                                    String M03 = z2 ? sc6.M0(2131747014, "PhoneCopied") : str3.startsWith("#") ? sc6.M0(2131749108, "HashtagCopied") : str3.startsWith("@") ? sc6.M0(2131743312, "UsernameCopied") : sc6.M0(2131748667, "LinkCopied");
                                    if (gl.D3()) {
                                        new e31(photoViewer2.f0, photoViewer2.w2).Q(R.raw.voip_invite, 36, M03).j();
                                    }
                                }
                            }
                        };
                        nx0Var.M = charSequenceArr;
                        nx0Var.L = onClickListener;
                        nx0Var.I0 = new td(runnable, (byte) 2);
                        nx0Var.w = z3;
                        nx0Var.show();
                        photoViewer.f0.performHapticFeedback(0, 2);
                        nx0Var.x0(0, -1, -1);
                        nx0Var.x0(1, -1, -1);
                        nx0Var.s0(-14933463);
                        fx0Var = nx0Var.m0;
                        if (fx0Var != null) {
                            fx0Var.setTextColor(-7697782);
                        }
                        nx0Var.i0 = true;
                        nx0Var.n = true;
                        gl.p3(nx0Var, -14933463, false, null);
                        gl.j3(nx0Var, false);
                        nx0Var.w = true;
                        break;
                    }
                    i2 = -1;
                    if (!url.startsWith("mailto:")) {
                    }
                    nx0Var.P = str;
                    nx0Var.Q = false;
                    String M03 = sc6.M0(2131747536, null);
                    String M022 = sc6.M0(2131751719, null);
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = M03;
                    charSequenceArr2[z3] = M022;
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: lc8
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i6) {
                            Drawable[] drawableArr2 = PhotoViewer.d9;
                            PhotoViewer photoViewer2 = PhotoViewer.this;
                            if (i6 == 0) {
                                photoViewer2.b1(clickableSpan, textView);
                                return;
                            }
                            if (i6 == 1) {
                                String str3 = str;
                                gl.g(str3);
                                String M032 = z2 ? sc6.M0(2131747014, "PhoneCopied") : str3.startsWith("#") ? sc6.M0(2131749108, "HashtagCopied") : str3.startsWith("@") ? sc6.M0(2131743312, "UsernameCopied") : sc6.M0(2131748667, "LinkCopied");
                                if (gl.D3()) {
                                    new e31(photoViewer2.f0, photoViewer2.w2).Q(R.raw.voip_invite, 36, M032).j();
                                }
                            }
                        }
                    };
                    nx0Var.M = charSequenceArr2;
                    nx0Var.L = onClickListener2;
                    nx0Var.I0 = new td(runnable, (byte) 2);
                    nx0Var.w = z3;
                    nx0Var.show();
                    photoViewer.f0.performHapticFeedback(0, 2);
                    nx0Var.x0(0, -1, -1);
                    nx0Var.x0(1, -1, -1);
                    nx0Var.s0(-14933463);
                    fx0Var = nx0Var.m0;
                    if (fx0Var != null) {
                    }
                    nx0Var.i0 = true;
                    nx0Var.n = true;
                    gl.p3(nx0Var, -14933463, false, null);
                    gl.j3(nx0Var, false);
                    nx0Var.w = true;
                } else if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                jeb jebVar = (jeb) ap7Var;
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj3;
                if (jebVar.g0 == 0 && arrayList != null && !arrayList.isEmpty() && jebVar.q2 == null && !jebVar.X && jebVar.I()) {
                    jebVar.I1 = null;
                    jebVar.J1 = null;
                    jebVar.K1 = null;
                    if (bool.booleanValue()) {
                        if (arrayList.size() + jebVar.B0.getFilledCount() > jebVar.B0.getTotalCount()) {
                            int size = arrayList.size() + jebVar.B0.getFilledCount();
                            ArrayList a = jl2.a();
                            int size2 = a.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj4 = a.get(i6);
                                    i6++;
                                    jl2Var = (jl2) obj4;
                                    if (jl2Var.e.size() >= size) {
                                    }
                                } else {
                                    jl2Var = null;
                                }
                            }
                            xdb xdbVar = jebVar.B0;
                            if (jl2Var == null) {
                                xdbVar.o(null);
                                jebVar.B0.b();
                                jebVar.J0.setSelected((jl2) null);
                                odb odbVar = jebVar.C0;
                                if (odbVar != null) {
                                    odbVar.recordHevc = !jebVar.B0.i();
                                }
                                jebVar.J0.a(false, true);
                                jebVar.m0(true);
                                break;
                            } else {
                                jebVar.A0 = jl2Var;
                                xdbVar.o(jl2Var);
                                jebVar.J0.setSelected(jl2Var);
                                int indexOf = jl2.a().indexOf(jl2Var);
                                if (indexOf >= 0) {
                                    jebVar.J0.a.y0(indexOf);
                                }
                                odb odbVar2 = jebVar.C0;
                                if (odbVar2 != null) {
                                    odbVar2.recordHevc = !jebVar.B0.i();
                                }
                                jebVar.H0.setDrawable(new kl2(jl2Var, false));
                                jebVar.c0(jebVar.I0, jebVar.J0.e, true);
                                jebVar.P0.e(true, jebVar.B0.i() ? jebVar.B0.getFilledProgress() : 0.0f);
                            }
                        }
                    }
                    jebVar.M1 = true;
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            rab l2 = rab.l((rp6) arrayList.get(i7));
                            l2.M0 = (Bitmap) arrayList2.get(i7);
                            l2.J0 = jebVar.w0;
                            l2.K0 = jebVar.x0;
                            l2.z();
                            if (!bool.booleanValue()) {
                                if (jebVar.L1 == null) {
                                    jebVar.L1 = l2;
                                } else {
                                    if (jebVar.I1 == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        jebVar.I1 = arrayList3;
                                        arrayList3.add(jebVar.L1);
                                    }
                                    if (jebVar.I1.size() < 10) {
                                        jebVar.I1.add(l2);
                                    }
                                }
                                i7++;
                            } else if (jebVar.B0.l(l2)) {
                                jebVar.L1 = rab.a(jebVar.B0.getLayout(), jebVar.B0.getContent());
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (jebVar.I1 != null) {
                        jebVar.i0(false, true);
                        jebVar.R0.a(jebVar.P1);
                        c89 c89Var = jebVar.P0;
                        boolean z6 = jebVar.P1 == 1;
                        c89Var.o0 = -1.0f;
                        c89Var.p0 = z6;
                        c89Var.invalidate();
                        jebVar.J1 = new ArrayList();
                        jebVar.K1 = new ArrayList();
                        for (int i8 = 0; i8 < jebVar.I1.size(); i8 = me4.g(i8, i8, 1, jebVar.K1)) {
                            jebVar.J1.add(Integer.valueOf(i8));
                        }
                        jebVar.B0.n(null);
                        jebVar.J0.a(false, true);
                        jebVar.m0(true);
                        jebVar.d(false);
                        jebVar.J(1, true);
                        fdb fdbVar = jebVar.e1;
                        if (fdbVar != null) {
                            vi7 vi7Var = fdbVar.h;
                            if (!fdbVar.J && !fdbVar.N && (i3 = ce7.e1().getInt("multistorieshint", 0)) < 3) {
                                ce7.e1().edit().putInt("multistorieshint", i3 + 1).apply();
                                gl.r(vi7Var);
                                fdbVar.J = true;
                                fdbVar.invalidate();
                                gl.e3(vi7Var, 5500L);
                            }
                        }
                        wu4 wu4Var = jebVar.N0;
                        if (wu4Var != null) {
                            jebVar.m2 = wu4Var.e.d0();
                            jebVar.n2 = jebVar.N0.getSelectedAlbum();
                            break;
                        }
                    } else {
                        rab rabVar = jebVar.L1;
                        if (rabVar != null) {
                            rabVar.A();
                        }
                        jebVar.J0.a(false, true);
                        jebVar.m0(true);
                        jebVar.d(false);
                        wu4 wu4Var2 = jebVar.N0;
                        if (wu4Var2 != null) {
                            jebVar.m2 = wu4Var2.e.d0();
                            jebVar.n2 = jebVar.N0.getSelectedAlbum();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
