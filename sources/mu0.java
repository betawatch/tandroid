// default package

import android.os.SystemClock;
import android.text.SpannableString;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class mu0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ mu0(deb debVar, TLRPC.TL_error tL_error, boolean z, long j, d8f d8fVar, wie wieVar) {
        this.a = (byte) 9;
        this.d = debVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = d8fVar;
        this.h = wieVar;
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
                ru0 ru0Var = (ru0) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.h;
                boolean z = this.c;
                long j = this.b;
                ru0Var.getClass();
                if (tL_error == null) {
                    p3d p3dVar = (p3d) tLObject;
                    twoStepVerificationActivity.H = p3dVar;
                    TwoStepVerificationActivity.n0(p3dVar);
                    ru0Var.x0(z, j, twoStepVerificationActivity.m0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 1:
                sz1 sz1Var = (sz1) this.d;
                nx3 nx3Var = (nx3) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j2 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = sz1Var.a;
                if (nx3Var != null) {
                    int selectionEnd = nx3Var.getSelectionEnd();
                    if (selectionEnd < 0) {
                        selectionEnd = 0;
                    }
                    try {
                        try {
                            chatActivityEnterView.K3 = (byte) 2;
                            if (str == null) {
                                str = "😀";
                            }
                            SpannableString spannableString = new SpannableString(str);
                            nn nnVar = document != null ? new nn(document, nx3Var.getPaint().getFontMetricsInt()) : new nn(j2, nx3Var.getPaint().getFontMetricsInt());
                            if (!z2) {
                                nnVar.fromEmojiKeyboard = true;
                            }
                            nnVar.cacheType = cn.f();
                            spannableString.setSpan(nnVar, 0, spannableString.length(), 33);
                            nx3Var.setText(nx3Var.getText().insert(selectionEnd, spannableString));
                            nx3Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.K3 = (byte) 0;
                    }
                }
                return;
            case 2:
                mg5 mg5Var = (mg5) this.d;
                ze[] zeVarArr = (ze[]) this.f;
                boolean z3 = this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j3 = this.b;
                g8e g8eVar = (g8e) this.h;
                try {
                    zeVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                zeVarArr[0] = null;
                if (z3 && "USER_NOT_PARTICIPANT".equals(tL_error2.text)) {
                    mg5Var.n1(null, j3, 3);
                    return;
                } else {
                    qk.c0(mg5Var.a, tL_error2, (e) mg5Var.a2.O().getFragmentStack().get(mg5Var.a2.O().getFragmentStack().size() - 1), g8eVar, new Object[0]);
                    return;
                }
            case 3:
                zc6 zc6Var = (zc6) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j4 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i2 = zc6Var.b;
                zc6Var.c();
                if (!(tLObject2 instanceof l7d)) {
                    if (tL_error3 != null) {
                        zc6.d().g0(tL_error3, false);
                        return;
                    }
                    return;
                }
                l7d l7dVar = (l7d) tLObject2;
                gj7.w1(i2).q4(l7dVar.users, false);
                gj7.w1(i2).j4(l7dVar.chats, false);
                qzc b2 = gj7.w1(i2).b2(Long.valueOf(l7dVar.peer.user_id));
                if (b2 != null) {
                    nrf nrfVar = new nrf(b2);
                    nrfVar.s = j4;
                    nrfVar.k0 = str2;
                    nrfVar.l0 = z4;
                    nrfVar.j0 = true;
                    zc6Var.v(nrfVar, false);
                    return;
                }
                return;
            case 4:
                gj7 gj7Var = (gj7) this.d;
                o6d o6dVar = (o6d) this.e;
                xo6 xo6Var = (xo6) this.f;
                long j5 = this.b;
                cj7 cj7Var = (cj7) this.h;
                boolean z5 = this.c;
                if (o6dVar == null) {
                    xo6Var.l(j5);
                    return;
                }
                SystemClock.elapsedRealtime();
                cj7Var.a = o6dVar;
                gj7Var.getNotificationCenter().k(16, Long.valueOf(j5), o6dVar, Boolean.valueOf(z5));
                return;
            case 5:
                bf8 bf8Var = (bf8) this.d;
                final gj7 gj7Var2 = (gj7) this.e;
                final long j6 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                gj7Var2.S1().l0(j6, z6, false);
                v37 v37Var = new v37((byte) 10, (boolean) r5);
                final byte b3 = 0;
                v37Var.b = new Runnable() { // from class: hd8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        boolean z7 = z6;
                        long j7 = j6;
                        gj7 gj7Var3 = gj7Var2;
                        switch (b4) {
                            case 0:
                                gj7Var3.S1().l0(j7, !z7, false);
                                break;
                            default:
                                gj7Var3.S1().l0(j7, z7, true);
                                break;
                        }
                    }
                };
                final byte b4 = 1;
                v37Var.c = new Runnable() { // from class: hd8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        boolean z7 = z6;
                        long j7 = j6;
                        gj7 gj7Var3 = gj7Var2;
                        switch (b42) {
                            case 0:
                                gj7Var3.S1().l0(j7, !z7, false);
                                break;
                            default:
                                gj7Var3.S1().l0(j7, z7, true);
                                break;
                        }
                    }
                };
                n41 V = new u41(bf8Var.H0, bf8Var.f0).V(Arrays.asList(tLObject3), !z6 ? nm.X2(ki6.a0(null, null, 2131744211, hx2.m(10, str3, null))) : nm.X2(ki6.a0(null, null, 2131744212, hx2.m(10, str3, null))), null, v37Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                qz8 qz8Var = (qz8) this.d;
                long j7 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                zm3 zm3Var = (zm3) this.h;
                ProfileActivity profileActivity = qz8Var.b;
                lf2 lf2Var = new lf2(profileActivity.h1, -j7, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                lf2Var.b1 = new pz8(qz8Var, zm3Var);
                profileActivity.presentFragment(lf2Var);
                return;
            case 7:
                c3b c3bVar = (c3b) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j8 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                f35 f35Var = (f35) this.h;
                d28.e(c3bVar.getContext(), c3bVar.a, tL_starGiftUnique, j8, tL_textWithEntities, !z8, c3bVar.K0, new yza(c3bVar, f35Var, b), f35Var != null ? new u41(f35Var.c, c3bVar.K0) : c3bVar.i(), new zza(c3bVar, f35Var, b), new a0b(c3bVar.D2, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                o5b o5bVar = (o5b) this.d;
                d8f d8fVar = (d8f) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (o5bVar.e) {
                    o5bVar.E(starGift, j9, tL_textWithEntities2, z9, d8fVar);
                    return;
                } else {
                    o5b.c("NO_BALANCE");
                    d8fVar.a(null);
                    return;
                }
            case 9:
                deb debVar = (deb) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j10 = this.b;
                d8f d8fVar2 = (d8f) this.f;
                wie wieVar = (wie) this.h;
                if (tL_error4 == null) {
                    d8fVar2.a(Boolean.TRUE);
                    return;
                }
                if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                    if (!z10) {
                        d8fVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        gj7 w1 = gj7.w1(debVar.a);
                        w1.I0().a(j10, new yze((Object) debVar, (Object) d8fVar2, (Object) w1, j10, (byte) 9));
                        return;
                    }
                }
                if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                    e R = LaunchActivity.R();
                    if (z10 && R != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, R.getContext());
                        alertDialog$Builder.a.V = ki6.M0(2131748465, null);
                        alertDialog$Builder.a.X = ki6.M0(2131748466, null);
                        h50.v(null, 2131747396, alertDialog$Builder, null);
                    }
                    d8fVar2.a(Boolean.FALSE);
                    return;
                }
                if (!tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                    u41 Y = u41.Y();
                    if (Y != null) {
                        Y.g0(tL_error4, false);
                    }
                    d8fVar2.a(Boolean.FALSE);
                    return;
                }
                e R2 = LaunchActivity.R();
                if (z10 && R2 != null) {
                    R2.showDialog(new lt8(R2, 14, true));
                }
                d8fVar2.a(Boolean.FALSE);
                return;
            case 10:
                tte tteVar = (tte) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j11 = this.b;
                HashSet hashSet = (HashSet) this.e;
                p50 p50Var = (p50) this.h;
                if (tLObject4 != null) {
                    if (!z11) {
                        xo6 xo6Var2 = new xo6();
                        acd acdVar = (acd) tLObject4;
                        while (r5 < acdVar.messages.size()) {
                            xo6Var2.k(acdVar.messages.get(r5).id, acdVar.messages.get(r5));
                            r5++;
                        }
                        nm.h3(new xn1((Object) tteVar, (Object) tLObject4, j11, (Object) acdVar, (Object) xo6Var2, (Object) p50Var, (byte) 7));
                        return;
                    }
                    xo6 xo6Var3 = new xo6();
                    idd iddVar = (idd) tLObject4;
                    ArrayList l = kt4.l(iddVar.dialogs);
                    for (int i3 = 0; i3 < iddVar.messages.size(); i3++) {
                        xo6Var3.k(iddVar.messages.get(i3).id, iddVar.messages.get(i3));
                    }
                    nm.h3(new aw6(tteVar, iddVar, j11, l, xo6Var3, hashSet, p50Var));
                    return;
                }
                return;
            default:
                i0f i0fVar = (i0f) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j12 = this.b;
                e0f e0fVar = (e0f) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (i0fVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j12));
                    if (arrayList != null) {
                        arrayList.remove(e0fVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j12));
                        }
                    }
                }
                String str5 = (String) i0fVar.getMessagesController().r4.a3.g;
                if ("alternative".equals(str5) || "system".equals(str5)) {
                    String str6 = e0fVar.e;
                    while (i < e0fVar.b.size()) {
                        String str7 = str6;
                        yye.z0(((TLRPC.TL_textWithEntities) e0fVar.c.get(i)).text, null, str7, new uze(i0fVar, (a8f) e0fVar.d.get(i), z12, ((Integer) e0fVar.b.get(i)).intValue(), str6, j12, (byte) 0));
                        i++;
                        str6 = str7;
                    }
                    return;
                }
                c4e c4eVar = new c4e();
                int i4 = c4eVar.flags;
                if (z12) {
                    c4eVar.flags = i4 | 2;
                    c4eVar.text.addAll(e0fVar.c);
                } else {
                    c4eVar.flags = i4 | 1;
                    c4eVar.peer = i0fVar.getMessagesController().n1(j12);
                    c4eVar.id = e0fVar.b;
                }
                if (i0fVar.x.contains(Long.valueOf(j12))) {
                    c4eVar.ref = "news";
                }
                c4eVar.to_lang = i0f.F(e0fVar.e);
                int sendRequest = i0fVar.getConnectionsManager().sendRequest(c4eVar, new ju0((ph0) i0fVar, (Object) e0fVar, z12, j12, (Object) hashSet2, (byte) 6));
                synchronized (i0fVar) {
                    e0fVar.h = sendRequest;
                }
                return;
        }
    }

    public /* synthetic */ mu0(sz1 sz1Var, nx3 nx3Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = sz1Var;
        this.e = nx3Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public /* synthetic */ mu0(mg5 mg5Var, ze[] zeVarArr, boolean z, TLRPC.TL_error tL_error, long j, g8e g8eVar) {
        this.a = (byte) 2;
        this.d = mg5Var;
        this.f = zeVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = g8eVar;
    }

    public /* synthetic */ mu0(zc6 zc6Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = zc6Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public /* synthetic */ mu0(bf8 bf8Var, gj7 gj7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = bf8Var;
        this.e = gj7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public /* synthetic */ mu0(qz8 qz8Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, zm3 zm3Var) {
        this.a = (byte) 6;
        this.d = qz8Var;
        this.b = j;
        this.e = tL_chatAdminRights;
        this.f = str;
        this.c = z;
        this.h = zm3Var;
    }

    public /* synthetic */ mu0(ru0 ru0Var, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = ru0Var;
        this.e = tL_error;
        this.f = tLObject;
        this.h = twoStepVerificationActivity;
        this.c = z;
        this.b = j;
    }

    public /* synthetic */ mu0(tte tteVar, TLObject tLObject, boolean z, long j, HashSet hashSet, p50 p50Var) {
        this.a = (byte) 10;
        this.d = tteVar;
        this.f = tLObject;
        this.c = z;
        this.b = j;
        this.e = hashSet;
        this.h = p50Var;
    }

    public /* synthetic */ mu0(Object obj, Object obj2, long j, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
        this.c = z;
        this.h = obj4;
    }

    public /* synthetic */ mu0(Object obj, Object obj2, Object obj3, long j, Object obj4, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = j;
        this.h = obj4;
        this.c = z;
    }
}
