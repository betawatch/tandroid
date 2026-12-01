// default package

import android.os.SystemClock;
import android.text.SpannableString;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ gt0(dbb dbbVar, TLRPC.TL_error tL_error, boolean z, long j, shc shcVar, ysb ysbVar) {
        this.a = (byte) 9;
        this.d = dbbVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = shcVar;
        this.h = ysbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v6, types: [int] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r5 = 0;
        int i = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                mt0 mt0Var = (mt0) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.h;
                boolean z = this.c;
                long j = this.b;
                mt0Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.e0(password);
                    mt0Var.o0(z, j, twoStepVerificationActivity.d0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 1:
                fz1 fz1Var = (fz1) this.d;
                gv3 gv3Var = (gv3) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j2 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = fz1Var.a;
                if (gv3Var != null) {
                    int selectionEnd = gv3Var.getSelectionEnd();
                    if (selectionEnd < 0) {
                        selectionEnd = 0;
                    }
                    try {
                        try {
                            chatActivityEnterView.H3 = (byte) 2;
                            if (str == null) {
                                str = "😀";
                            }
                            SpannableString spannableString = new SpannableString(str);
                            gm gmVar = document != null ? new gm(document, gv3Var.getPaint().getFontMetricsInt()) : new gm(j2, gv3Var.getPaint().getFontMetricsInt());
                            if (!z2) {
                                gmVar.fromEmojiKeyboard = true;
                            }
                            gmVar.cacheType = vl.f();
                            spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
                            gv3Var.setText(gv3Var.getText().insert(selectionEnd, spannableString));
                            gv3Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            ae4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.H3 = (byte) 0;
                    }
                }
                return;
            case 2:
                jc5 jc5Var = (jc5) this.d;
                hd[] hdVarArr = (hd[]) this.f;
                boolean z3 = this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j3 = this.b;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) this.h;
                try {
                    hdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                hdVarArr[0] = null;
                if (z3 && "USER_NOT_PARTICIPANT".equals(tL_error2.text)) {
                    jc5Var.m1(null, j3, 3);
                    return;
                } else {
                    ij.c0(jc5Var.a, tL_error2, (e) jc5Var.X1.N().getFragmentStack().get(jc5Var.X1.N().getFragmentStack().size() - 1), invitetogroupcall, new Object[0]);
                    return;
                }
            case 3:
                i96 i96Var = (i96) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j4 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i2 = i96Var.b;
                i96Var.c();
                if (!(tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer)) {
                    if (tL_error3 != null) {
                        i96.d().g0(tL_error3, false);
                        return;
                    }
                    return;
                }
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                fg7.s1(i2).j4(tL_contacts_resolvedPeer.users, false);
                fg7.s1(i2).c4(tL_contacts_resolvedPeer.chats, false);
                TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(tL_contacts_resolvedPeer.peer.user_id));
                if (X1 != null) {
                    nzc nzcVar = new nzc(X1);
                    nzcVar.s = j4;
                    nzcVar.h0 = str2;
                    nzcVar.i0 = z4;
                    nzcVar.g0 = true;
                    i96Var.u(nzcVar, false);
                    return;
                }
                return;
            case 4:
                fg7 fg7Var = (fg7) this.d;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.e;
                gl6 gl6Var = (gl6) this.f;
                long j5 = this.b;
                bg7 bg7Var = (bg7) this.h;
                boolean z5 = this.c;
                if (tL_channels_sendAsPeers == null) {
                    gl6Var.l(j5);
                    return;
                }
                SystemClock.elapsedRealtime();
                bg7Var.a = tL_channels_sendAsPeers;
                fg7Var.getNotificationCenter().k(16, Long.valueOf(j5), tL_channels_sendAsPeers, Boolean.valueOf(z5));
                return;
            case 5:
                xa8 xa8Var = (xa8) this.d;
                final fg7 fg7Var2 = (fg7) this.e;
                final long j6 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                fg7Var2.O1().l0(j6, z6, false);
                u07 u07Var = new u07((byte) 10, (boolean) r5);
                final byte b2 = 0;
                u07Var.b = new Runnable() { // from class: c98
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        boolean z7 = z6;
                        long j7 = j6;
                        fg7 fg7Var3 = fg7Var2;
                        switch (b3) {
                            case 0:
                                fg7Var3.O1().l0(j7, !z7, false);
                                break;
                            default:
                                fg7Var3.O1().l0(j7, z7, true);
                                break;
                        }
                    }
                };
                final byte b3 = 1;
                u07Var.c = new Runnable() { // from class: c98
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        boolean z7 = z6;
                        long j7 = j6;
                        fg7 fg7Var3 = fg7Var2;
                        switch (b32) {
                            case 0:
                                fg7Var3.O1().l0(j7, !z7, false);
                                break;
                            default:
                                fg7Var3.O1().l0(j7, z7, true);
                                break;
                        }
                    }
                };
                h31 V = new p31(xa8Var.T0, xa8Var.r0).V(Arrays.asList(tLObject3), !z6 ? gl.T2(ve6.a0(null, null, 2131744407, pw2.m(10, str3, null))) : gl.T2(ve6.a0(null, null, 2131744408, pw2.m(10, str3, null))), null, u07Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                uv8 uv8Var = (uv8) this.d;
                long j7 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                yk3 yk3Var = (yk3) this.h;
                ProfileActivity profileActivity = uv8Var.b;
                te2 te2Var = new te2(profileActivity.e1, -j7, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                te2Var.Y0 = new tv8(uv8Var, yk3Var);
                profileActivity.presentFragment(te2Var);
                return;
            case 7:
                wza wzaVar = (wza) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j8 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                wy4 wy4Var = (wy4) this.h;
                px7.e(wzaVar.getContext(), wzaVar.a, tL_starGiftUnique, j8, tL_textWithEntities, !z8, wzaVar.H0, new twa(wzaVar, wy4Var, b), wy4Var != null ? new p31(wy4Var.c, wzaVar.H0) : wzaVar.j(), new uwa(wzaVar, wy4Var, b), new vwa(wzaVar.x2, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                i2b i2bVar = (i2b) this.d;
                shc shcVar = (shc) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (i2bVar.e) {
                    i2bVar.E(starGift, j9, tL_textWithEntities2, z9, shcVar);
                    return;
                } else {
                    i2b.c("NO_BALANCE");
                    shcVar.a(null);
                    return;
                }
            case 9:
                dbb dbbVar = (dbb) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j10 = this.b;
                shc shcVar2 = (shc) this.f;
                ysb ysbVar = (ysb) this.h;
                if (tL_error4 == null) {
                    shcVar2.a(Boolean.TRUE);
                    return;
                }
                if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                    if (!z10) {
                        shcVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        fg7 s1 = fg7.s1(dbbVar.a);
                        s1.G0().a(j10, new u9c((Object) dbbVar, (Object) shcVar2, (Object) s1, j10, (byte) 9));
                        return;
                    }
                }
                if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                    e Q = LaunchActivity.Q();
                    if (z10 && Q != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, Q.getContext());
                        alertDialog$Builder.a.S = ve6.M0(2131748572, null);
                        alertDialog$Builder.a.U = ve6.M0(2131748573, null);
                        m00.u(null, 2131747550, alertDialog$Builder, null);
                    }
                    shcVar2.a(Boolean.FALSE);
                    return;
                }
                if (!tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                    p31 Y = p31.Y();
                    if (Y != null) {
                        Y.g0(tL_error4, false);
                    }
                    shcVar2.a(Boolean.FALSE);
                    return;
                }
                e Q2 = LaunchActivity.Q();
                if (z10 && Q2 != null) {
                    Q2.showDialog(new np8(Q2, 14, true));
                }
                shcVar2.a(Boolean.FALSE);
                return;
            case 10:
                v3c v3cVar = (v3c) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j11 = this.b;
                HashSet hashSet = (HashSet) this.e;
                x30 x30Var = (x30) this.h;
                if (tLObject4 != null) {
                    if (!z11) {
                        gl6 gl6Var2 = new gl6();
                        TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject4;
                        while (r5 < tL_messages_forumTopics.messages.size()) {
                            gl6Var2.k(tL_messages_forumTopics.messages.get(r5).id, tL_messages_forumTopics.messages.get(r5));
                            r5++;
                        }
                        gl.d3(new bn1((Object) v3cVar, (Object) tLObject4, j11, (Object) tL_messages_forumTopics, (Object) gl6Var2, (Object) x30Var, (byte) 7));
                        return;
                    }
                    gl6 gl6Var3 = new gl6();
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject4;
                    ArrayList m = rq4.m(tL_messages_savedDialogs.dialogs);
                    for (int i3 = 0; i3 < tL_messages_savedDialogs.messages.size(); i3++) {
                        gl6Var3.k(tL_messages_savedDialogs.messages.get(i3).id, tL_messages_savedDialogs.messages.get(i3));
                    }
                    gl.d3(new xs6(v3cVar, tL_messages_savedDialogs, j11, m, gl6Var3, hashSet, x30Var));
                    return;
                }
                return;
            default:
                dac dacVar = (dac) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j12 = this.b;
                z9c z9cVar = (z9c) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (dacVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j12));
                    if (arrayList != null) {
                        arrayList.remove(z9cVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j12));
                        }
                    }
                }
                String str5 = dacVar.getMessagesController().l4.T2.f;
                if ("alternative".equals(str5) || "system".equals(str5)) {
                    String str6 = z9cVar.e;
                    while (i < z9cVar.b.size()) {
                        String str7 = str6;
                        u8c.y0(((TLRPC.TL_textWithEntities) z9cVar.c.get(i)).text, null, str7, new q9c(dacVar, (phc) z9cVar.d.get(i), z12, ((Integer) z9cVar.b.get(i)).intValue(), str6, j12, (byte) 0));
                        i++;
                        str6 = str7;
                    }
                    return;
                }
                TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                int i4 = tL_messages_translateText.flags;
                if (z12) {
                    tL_messages_translateText.flags = i4 | 2;
                    tL_messages_translateText.text.addAll(z9cVar.c);
                } else {
                    tL_messages_translateText.flags = i4 | 1;
                    tL_messages_translateText.peer = dacVar.getMessagesController().j1(j12);
                    tL_messages_translateText.id = z9cVar.b;
                }
                tL_messages_translateText.to_lang = dac.D(z9cVar.e);
                int sendRequest = dacVar.getConnectionsManager().sendRequest(tL_messages_translateText, new dt0((bg0) dacVar, (Object) z9cVar, z12, j12, (Object) hashSet2, (byte) 6));
                synchronized (dacVar) {
                    z9cVar.h = sendRequest;
                }
                return;
        }
    }

    public /* synthetic */ gt0(fz1 fz1Var, gv3 gv3Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = fz1Var;
        this.e = gv3Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public /* synthetic */ gt0(jc5 jc5Var, hd[] hdVarArr, boolean z, TLRPC.TL_error tL_error, long j, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.a = (byte) 2;
        this.d = jc5Var;
        this.f = hdVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = invitetogroupcall;
    }

    public /* synthetic */ gt0(i96 i96Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = i96Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public /* synthetic */ gt0(xa8 xa8Var, fg7 fg7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = xa8Var;
        this.e = fg7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public /* synthetic */ gt0(uv8 uv8Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, yk3 yk3Var) {
        this.a = (byte) 6;
        this.d = uv8Var;
        this.b = j;
        this.e = tL_chatAdminRights;
        this.f = str;
        this.c = z;
        this.h = yk3Var;
    }

    public /* synthetic */ gt0(mt0 mt0Var, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = mt0Var;
        this.e = tL_error;
        this.f = tLObject;
        this.h = twoStepVerificationActivity;
        this.c = z;
        this.b = j;
    }

    public /* synthetic */ gt0(v3c v3cVar, TLObject tLObject, boolean z, long j, HashSet hashSet, x30 x30Var) {
        this.a = (byte) 10;
        this.d = v3cVar;
        this.f = tLObject;
        this.c = z;
        this.b = j;
        this.e = hashSet;
        this.h = x30Var;
    }

    public /* synthetic */ gt0(Object obj, Object obj2, long j, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
        this.c = z;
        this.h = obj4;
    }

    public /* synthetic */ gt0(Object obj, Object obj2, Object obj3, long j, Object obj4, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = j;
        this.h = obj4;
        this.c = z;
    }
}
