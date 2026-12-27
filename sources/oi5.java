// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Pattern;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ oi5(bj6 bj6Var, TLObject tLObject, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 12;
        this.b = bj6Var;
        this.d = tLObject;
        this.c = hashSet;
        this.e = tL_error;
    }

    private final void a() {
        String str = (String) this.e;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.c;
        aia aiaVar = (aia) this.d;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            if (((TLRPC.TL_messages_stickerSet) arrayList.get(i)).keywords != null) {
                ArrayList<n9c> arrayList5 = ((TLRPC.TL_messages_stickerSet) arrayList.get(i)).keywords;
                for (int i2 = 0; i2 < arrayList5.size(); i2++) {
                    for (int i3 = 0; i3 < arrayList5.get(i2).keyword.size(); i3++) {
                        String str2 = arrayList5.get(i2).keyword.get(i3);
                        if (lowerCase.equals(str2)) {
                            arrayList3.add(Long.valueOf(arrayList5.get(i2).document_id));
                        } else if (lowerCase.contains(str2) || str2.contains(lowerCase)) {
                            arrayList4.add(Long.valueOf(arrayList5.get(i2).document_id));
                        }
                    }
                }
            }
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if ((arrayList2.get(i4) instanceof TLRPC.TL_stickerSetFullCovered) && ((TLRPC.TL_stickerSetFullCovered) arrayList2.get(i4)).keywords != null) {
                ArrayList<n9c> arrayList6 = ((TLRPC.TL_stickerSetFullCovered) arrayList2.get(i4)).keywords;
                for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                    for (int i6 = 0; i6 < arrayList6.get(i5).keyword.size(); i6++) {
                        String str3 = arrayList6.get(i5).keyword.get(i6);
                        if (lowerCase.equals(str3)) {
                            arrayList3.add(Long.valueOf(arrayList6.get(i5).document_id));
                        } else if (lowerCase.contains(str3) || str3.contains(lowerCase)) {
                            arrayList4.add(Long.valueOf(arrayList6.get(i5).document_id));
                        }
                    }
                }
            }
        }
        arrayList3.addAll(arrayList4);
        aiaVar.a(arrayList3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:297:0x08c6, code lost:
    
        if (zfe.z(r11) != false) goto L253;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r13v11, types: [int] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r5v24, types: [byte[], java.io.Serializable] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int b;
        fv6 fv6Var;
        ArrayList arrayList;
        boolean z;
        fv6 fv6Var2;
        String a0;
        int i;
        int i2;
        int i3;
        byte b2 = 3;
        byte b3 = 8;
        byte b4 = 10;
        byte b5 = 2;
        boolean z2 = true;
        z2 = true;
        ?? r13 = 0;
        switch (this.a) {
            case 0:
                pl5 pl5Var = (pl5) this.b;
                HashSet hashSet = (HashSet) this.c;
                wg2 wg2Var = (wg2) this.d;
                String str = (String) this.e;
                pl5Var.getClass();
                sjd sjdVar = new sjd();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    long longValue = l.longValue();
                    if (wg2Var != null) {
                        wg2Var.u(longValue);
                    }
                    arrayList2.add(kq7.w1(pl5Var.a).b2(l));
                    ArrayList<TLRPC.InputUser> arrayList5 = sjdVar.id;
                    kq7 w1 = kq7.w1(pl5Var.a);
                    arrayList5.add(w1.u1(w1.b2(l)));
                }
                j75 j75Var = new j75((Object) pl5Var, (Object) arrayList2, (Object) arrayList3, (Object) arrayList4, (Object) str, (byte) 7);
                if (mfe.h(pl5Var.a).p()) {
                    j75Var.run();
                    break;
                } else {
                    ConnectionsManager.getInstance(pl5Var.a).sendRequest(sjdVar, new qi5(arrayList2, arrayList3, j75Var, (byte) 0));
                    break;
                }
            case 1:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                j75 j75Var2 = (j75) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i4 = 0; i4 < Math.min(arrayList6.size(), vector.objects.size()); i4++) {
                        if (vector.objects.get(i4) instanceof TL_account.requirementToContactPremium) {
                            arrayList7.add(Long.valueOf(((TLRPC.User) arrayList6.get(i4)).id));
                        }
                    }
                }
                j75Var2.run();
                break;
            case 2:
                al5 al5Var = (al5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                pl5 pl5Var2 = al5Var.f;
                k5 k5Var = pl5Var2.m1;
                mj5 mj5Var = pl5Var2.k1;
                oz5 oz5Var = al5Var.d;
                if (oz5Var != null) {
                    mj5Var.O0 = oz5Var;
                    mj5Var.u1 = null;
                    mj5Var.v1 = null;
                    al5Var.d = null;
                }
                if (tL_error == null) {
                    kq7 w12 = kq7.w1(k5Var.a);
                    int i5 = k5Var.a;
                    int i6 = k5Var.a;
                    TLRPC.User b22 = w12.b2(Long.valueOf(mfe.h(i5).e()));
                    if (b22 == null) {
                        b22 = mfe.h(i6).f();
                        if (b22 != null) {
                            kq7.w1(i6).p4(b22, false, false);
                        }
                    } else {
                        mfe.h(i6).v(b22);
                    }
                    lpc lpcVar = (lpc) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = lpcVar.photo.sizes;
                    TLRPC.PhotoSize y = hk4.y(arrayList8, e38.f2, false, null, false);
                    TLRPC.PhotoSize y2 = hk4.y(arrayList8, 800, false, null, false);
                    TLRPC.VideoSize videoSize = lpcVar.photo.video_sizes.isEmpty() ? null : lpcVar.photo.video_sizes.get(0);
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    b22.photo = tL_userProfilePhoto;
                    TLRPC.VideoSize videoSize2 = videoSize;
                    tL_userProfilePhoto.photo_id = lpcVar.photo.id;
                    if (y != null) {
                        tL_userProfilePhoto.photo_small = y.location;
                    }
                    if (y2 != null) {
                        tL_userProfilePhoto.photo_big = y2.location;
                    }
                    if (y != null && al5Var.c != null) {
                        hk4.I(pl5Var2.a);
                        File M = hk4.M(y, null, true, true);
                        hk4.I(pl5Var2.a);
                        hk4.M(al5Var.c, null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(al5Var.c.volume_id);
                        sb.append("_");
                        String j = ayb.j(sb, al5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        z2 = true;
                        nz5.z().P(j, ayb.j(sb2, y.location.local_id, "@50_50"), oz5.l(pl5Var2.a, 1, b22));
                    }
                    if (y2 != null && al5Var.b != null) {
                        hk4.I(pl5Var2.a);
                        File M2 = hk4.M(y2, null, z2, z2);
                        hk4.I(pl5Var2.a);
                        hk4.M(al5Var.b, null, z2, z2).renameTo(M2);
                    }
                    if (videoSize2 != null && str2 != null) {
                        hk4.I(pl5Var2.a);
                        new File(str2).renameTo(hk4.M(videoSize2, "mp4", z2, z2));
                    }
                    kq7.w1(i6).W0(b22.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(b22);
                    at7.b0(i6).r1(arrayList9, null, false, true);
                    TLRPC.User b23 = kq7.w1(i6).b2(Long.valueOf(al5Var.e));
                    oz5 l2 = oz5.l(i6, 0, b23);
                    oz5 l3 = oz5.l(i6, 1, b23);
                    if (oz5.e(al5Var.b) == null) {
                        l3 = oz5.e(al5Var.c);
                    }
                    mj5Var.setCreateThumbFromParent(false);
                    mj5Var.H(null, l2, l3, true);
                    al5Var.c = null;
                    al5Var.b = null;
                    an.a4(pl5Var2.I1);
                    al5Var.a(1.0f);
                }
                e38 f = e38.f(k5Var.a);
                int i7 = kq7.A5;
                f.k(2, Integer.valueOf(kq7.A5));
                e38.f(k5Var.a).k(49, new Object[0]);
                mfe.h(k5Var.a).u(true);
                break;
            case 3:
                ((ap5) this.b).l0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                break;
            case 4:
                op5 op5Var = (op5) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                String str3 = (String) this.e;
                op5Var.d = arrayList10;
                op5Var.e = arrayList11;
                op5Var.f();
                pp5 pp5Var = op5Var.r;
                pp5Var.b.d.setVisibility(8);
                pp5Var.b.e.setText(qo6.a0(null, null, 2131752040, str3));
                pp5Var.b.e(false, true);
                break;
            case 5:
                up5 up5Var = (up5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                wyc wycVar = (wyc) this.e;
                hmb hmbVar = up5Var.s1;
                fv6 fv6Var3 = up5Var.T1;
                fv6 fv6Var4 = up5Var.U1;
                ArrayList arrayList12 = up5Var.Q1;
                if (tL_error2 == null) {
                    pic picVar = (pic) tLObject3;
                    kq7.w1(up5Var.a).q4(picVar.users, false);
                    kq7.w1(up5Var.a).j4(picVar.chats, false);
                    long e = mfe.h(up5Var.a).e();
                    int i8 = 0;
                    while (true) {
                        if (i8 < picVar.participants.size()) {
                            if (vh7.F1(picVar.participants.get(i8).peer) == e) {
                                picVar.participants.remove(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    up5Var.N1--;
                    if (wycVar.filter instanceof TLRPC.TL_channelParticipantsContacts) {
                        arrayList = up5Var.R1;
                        fv6Var = fv6Var4;
                    } else {
                        fv6Var = fv6Var3;
                        arrayList = arrayList12;
                    }
                    arrayList.clear();
                    arrayList.addAll(picVar.participants);
                    int size = picVar.participants.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        TLRPC.ChannelParticipant channelParticipant = picVar.participants.get(i9);
                        fv6Var.k(vh7.F1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList12.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        long F1 = vh7.F1(((TLRPC.ChannelParticipant) arrayList12.get(i10)).peer);
                        boolean z3 = fv6Var4.f(F1) != null || ((fv6Var2 = up5Var.X1) != null && fv6Var2.h(F1) >= 0);
                        TLRPC.User b24 = kq7.w1(up5Var.a).b2(Long.valueOf(F1));
                        if (b24 == null || !b24.bot) {
                            z = z3;
                            break;
                        }
                        z = true;
                        if (z) {
                            arrayList12.remove(i10);
                            fv6Var3.l(F1);
                            i10--;
                            size2--;
                        }
                        i10++;
                    }
                    try {
                        if (up5Var.P1.participants_count <= 200) {
                            Collections.sort(arrayList, new nj2(up5Var, ConnectionsManager.getInstance(up5Var.a).getCurrentTime(), true ? (byte) 1 : (byte) 0));
                        }
                    } catch (Exception e2) {
                        mk4.g(e2, true);
                    }
                }
                if (up5Var.N1 <= 0) {
                    up5Var.V1 = false;
                    up5Var.W1 = true;
                    if (up5Var.j2 == 1) {
                        b = 1;
                    } else {
                        no9 no9Var = up5Var.o1;
                        b = no9Var != null ? no9Var.b() - 1 : 0;
                    }
                    up5Var.F0(b);
                    if (arrayList12.isEmpty()) {
                        up5Var.a2 = true;
                        up5Var.I0();
                    }
                }
                up5Var.K0();
                no9 no9Var2 = up5Var.o1;
                if (no9Var2 != null) {
                    no9Var2.f();
                    if (hmbVar != null && up5Var.o1.b() == 0 && up5Var.W1) {
                        hmbVar.e(false, true);
                        break;
                    }
                }
                break;
            case 6:
                ((nz5) this.b).P((String) this.e, (String) this.c, (oz5) this.d);
                break;
            case 7:
                d96 d96Var = (d96) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                x8d x8dVar = (x8d) this.e;
                e eVar = d96Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        "USER_ALREADY_PARTICIPANT".equals(tL_error3.text);
                        dl.c0(d96Var.a, tL_error3, eVar, x8dVar, new Object[0]);
                        break;
                    } else if (updates != null && !updates.chats.isEmpty()) {
                        TLRPC.Chat chat = updates.chats.get(0);
                        chat.left = false;
                        chat.kicked = false;
                        kq7.w1(d96Var.a).q4(updates.users, false);
                        kq7.w1(d96Var.a).j4(updates.chats, false);
                        long j2 = chat.id;
                        boolean z4 = !yg2.V(chat);
                        Bundle j3 = qz6.j(j2, "chat_id");
                        kq7 w13 = kq7.w1(d96Var.a);
                        e eVar2 = d96Var.m1;
                        if (w13.C(j3, eVar2, null, null)) {
                            eVar2.presentFragment(new c96(d96Var, j3, z4, j2), eVar2 instanceof rx1);
                            break;
                        }
                    }
                }
                break;
            case 8:
                df dfVar = (df) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                x8 x8Var = (x8) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                String str4 = LaunchActivity.I1;
                try {
                    dfVar.dismiss();
                } catch (Exception unused) {
                }
                if (!(tLObject4 instanceof TLRPC.TL_authorization)) {
                    an.h3(new hc6(x8Var, tL_error4, b2));
                    break;
                }
                break;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                hc6 hc6Var = (hc6) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                String str5 = LaunchActivity.I1;
                try {
                    hc6Var.run();
                } catch (Exception e3) {
                    mk4.g(e3, true);
                }
                if (tLObject5 instanceof TLRPC.TL_langPackLanguage) {
                    TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) tLObject5;
                    Pattern pattern = dl.a;
                    tL_langPackLanguage.lang_code = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                    tL_langPackLanguage.plural_code = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                    String str6 = tL_langPackLanguage.base_lang_code;
                    if (str6 != null) {
                        tL_langPackLanguage.base_lang_code = str6.replace('-', '_').toLowerCase();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    if (qo6.D0().B.c.equals(tL_langPackLanguage.lang_code)) {
                        alertDialog$Builder.a.V = qo6.M0(2131748696, null);
                        a0 = qo6.a0("LanguageSame", null, 2131748687, tL_langPackLanguage.name);
                        alertDialog$Builder.g(qo6.M0(2131747396, null), null);
                        alertDialog$Builder.h(qo6.M0(2131745545, null), new lf(launchActivity, true ? (byte) 1 : (byte) 0));
                    } else if (tL_langPackLanguage.strings_count == 0) {
                        alertDialog$Builder.a.V = qo6.M0(2131748684, null);
                        a0 = qo6.a0("LanguageUnknownCustomAlert", null, 2131748685, tL_langPackLanguage.name);
                        alertDialog$Builder.g(qo6.M0(2131747396, null), null);
                    } else {
                        alertDialog$Builder.a.V = qo6.M0(2131748686, null);
                        boolean z5 = tL_langPackLanguage.official;
                        String str7 = tL_langPackLanguage.name;
                        int i11 = tL_langPackLanguage.translated_count;
                        int i12 = tL_langPackLanguage.strings_count;
                        a0 = z5 ? qo6.a0("LanguageAlert", null, 2131748695, str7, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f))) : qo6.a0("LanguageCustomAlert", null, 2131748692, str7, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f)));
                        alertDialog$Builder.j(qo6.M0(2131752495, null), new n(tL_langPackLanguage, launchActivity, b5));
                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(an.X2(a0));
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '[');
                    if (indexOf != -1) {
                        int i13 = indexOf + 1;
                        i = TextUtils.indexOf((CharSequence) spannableStringBuilder, ']', i13);
                        if (i != -1) {
                            spannableStringBuilder.delete(i, i + 1);
                            spannableStringBuilder.delete(indexOf, i13);
                        }
                    } else {
                        i = -1;
                    }
                    if (indexOf != -1 && i != -1) {
                        spannableStringBuilder.setSpan(new sj(tL_langPackLanguage.translations_url, alertDialog$Builder), indexOf, i - 1, 33);
                    }
                    TextView textView = new TextView(launchActivity);
                    textView.setText(spannableStringBuilder);
                    textView.setTextSize(1, 16.0f);
                    qsd.G(textView, ord.e5, null);
                    qsd.C(textView, ord.f5, null);
                    textView.setPadding(an.M(23.0f), 0, an.M(23.0f), 0);
                    textView.setMovementMethod(new wm((byte) 0));
                    qsd.X(textView, ord.d5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.G0(alertDialog$Builder);
                    break;
                } else if (tL_error5 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error5.text)) {
                        launchActivity.G0(dl.K(launchActivity, null, qo6.M0(2131748683, null)));
                        break;
                    } else {
                        launchActivity.G0(dl.K(launchActivity, null, qo6.M0(2131751028, null) + "\n" + tL_error5.text));
                        break;
                    }
                }
                break;
            case 10:
                ji6 ji6Var = (ji6) this.b;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                ji6Var.H = false;
                ji6Var.P = tL_chatInviteExported.link;
                if (tL_error6 == null) {
                    clc clcVar = (clc) tLObject6;
                    ArrayList<TLRPC.User> arrayList13 = tL_chatInviteExported.importers;
                    if (arrayList13 == null) {
                        arrayList13 = new ArrayList<>(3);
                        tL_chatInviteExported.importers = arrayList13;
                    }
                    arrayList13.clear();
                    while (r13 < clcVar.users.size()) {
                        tL_chatInviteExported.importers.addAll(clcVar.users);
                        r13++;
                    }
                    ji6Var.e(tL_chatInviteExported.usage, tL_chatInviteExported.importers, true);
                    break;
                }
                break;
            case 11:
                ej6 ej6Var = (ej6) this.b;
                e eVar3 = (e) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.d;
                k53.e(eVar3.getContext(), ej6Var.b, userArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new ee5(ej6Var, userArr, b4), eVar3.getResourceProvider(), ej6.d());
                break;
            case 12:
                ((bj6) this.b).H0((TLObject) this.d, (HashSet) this.c, (TLRPC.TL_error) this.e);
                break;
            case 13:
                lq6 lq6Var = (lq6) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                lq6Var.getMessagesController().q4(arrayList14, true);
                lq6Var.getMessagesController().j4(arrayList15, true);
                Utilities.d.b(new hq6(lq6Var, arrayList16, r13));
                break;
            case 14:
                wa8 wa8Var = (wa8) this.b;
                View view = (View) this.c;
                EditText editText = (EditText) this.d;
                f10 f10Var = (f10) this.e;
                wa8Var.a(0.0f);
                view.setTag(R.id.timeout_callback, null);
                if (editText != null) {
                    editText.post(new hc6(editText, f10Var, (byte) 25));
                    break;
                }
                break;
            case 15:
                os6 os6Var = (os6) this.b;
                String str8 = (String) this.e;
                String str9 = (String) this.c;
                qwc qwcVar = (qwc) this.d;
                byte[] k1 = str8 != null ? an.k1(str8) : null;
                ns6 ns6Var = new ns6(os6Var, str8, str9, r13);
                n6c n6cVar = os6Var.s.new_algo;
                if (n6cVar instanceof o6c) {
                    if (str8 != null) {
                        qwcVar.new_settings.new_password_hash = c6h.b(k1, (o6c) n6cVar);
                        if (qwcVar.new_settings.new_password_hash == null) {
                            TLRPC.TL_error tL_error7 = new TLRPC.TL_error();
                            tL_error7.text = "ALGO_INVALID";
                            ns6Var.run(null, tL_error7);
                        }
                    }
                    i2 = ((e) os6Var.K).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(qwcVar, ns6Var, 10);
                    break;
                } else {
                    TLRPC.TL_error tL_error8 = new TLRPC.TL_error();
                    tL_error8.text = "PASSWORD_HASH_INVALID";
                    ns6Var.run(null, tL_error8);
                    break;
                }
            case 16:
                bt6 bt6Var = (bt6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str10 = (String) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.d;
                xu6 xu6Var = bt6Var.H;
                xu6Var.O1(false, true);
                bt6Var.n = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str10);
                    bundle.putString("password", bt6Var.h);
                    xu6Var.a2(9, true, bundle, false);
                    break;
                } else if (tL_error9 != null && !tL_error9.text.startsWith("CODE_INVALID")) {
                    if (tL_error9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error9.text).intValue();
                        xu6Var.P1(qo6.M0(2131745632, null), qo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? qo6.G(intValue, "Seconds", new Object[0]) : qo6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    } else {
                        xu6Var.P1(qo6.M0(2131745632, null), tL_error9.text);
                        break;
                    }
                } else {
                    bt6Var.n(true);
                    break;
                }
                break;
            case 17:
                cu6 cu6Var = (cu6) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                xu6 xu6Var2 = cu6Var.y0;
                cu6Var.j0 = false;
                if (tL_error10 == null) {
                    cu6Var.u0 = bundle2;
                    if (tLObject8 instanceof TLRPC.TL_auth_sentCode) {
                        TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject8;
                        cu6Var.v0 = tL_auth_sentCode;
                        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                            cu6Var.m0 = 17;
                        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                            cu6Var.m0 = 16;
                        }
                        xu6Var2.F1(bundle2, tL_auth_sentCode, true);
                    } else if (tLObject8 instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
                        TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) tLObject8;
                        bundle2.putString("product", tL_auth_sentCodePaymentRequired.store_product);
                        bundle2.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
                        bundle2.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
                        bundle2.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
                        bundle2.putString("currency", tL_auth_sentCodePaymentRequired.currency);
                        bundle2.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
                        bundle2.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
                        xu6Var2.a2(18, true, bundle2, true);
                    }
                } else {
                    String str11 = tL_error10.text;
                    if (str11 != null) {
                        if (str11.contains("PHONE_NUMBER_INVALID")) {
                            xu6Var2.P1(qo6.M0(2131745632, null), qo6.M0(2131748821, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                            xu6Var2.P1(qo6.M0(2131745632, null), qo6.M0(2131748825, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                            cu6Var.c(true);
                            xu6Var2.a2(0, true, null, true);
                            xu6Var2.P1(qo6.M0(2131745632, null), qo6.M0(2131751944, null));
                        } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                            xu6Var2.P1(qo6.M0(2131745632, null), qo6.M0(2131750605, null));
                        } else if (tL_error10.code != -1000) {
                            xu6Var2.P1(qo6.M0(2131745632, null), qo6.M0(2131751028, null) + "\n" + tL_error10.text);
                        }
                    }
                }
                cu6Var.y(false);
                break;
            case 18:
                ((hu6) this.b).n((String) this.e, (String) this.c, (String) this.d);
                break;
            case 19:
                hu6 hu6Var = (hu6) this.b;
                w59 w59Var = (w59) this.c;
                eq3 eq3Var = (eq3) this.d;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                xu6 xu6Var3 = hu6Var.w;
                xu6Var3.e = true;
                vk0.h().c(w59Var.c, new ey(eq3Var, b4));
                vk0.h().h = new gu6(eq3Var, r13);
                vk0 h = vk0.h();
                Activity parentActivity = xu6Var3.getParentActivity();
                i3 = ((e) xu6Var3).currentAccount;
                k5 a = k5.a(i3);
                sl2 sl2Var = new sl2(b3, (boolean) r13);
                sl2Var.c0(w59Var);
                h.k(parentActivity, a, tL_inputStorePaymentAuthCode, Collections.singletonList(sl2Var.k()));
                break;
            case 20:
                wu6 wu6Var = (wu6) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                String str12 = (String) this.e;
                wu6Var.Q = false;
                xu6 xu6Var4 = wu6Var.m0;
                xu6Var4.b2(false, true);
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject9;
                    if (TwoStepVerificationActivity.j0(password, true)) {
                        Bundle bundle3 = new Bundle();
                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                        password.serializeToStream(serializedData);
                        bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle3.putString("phoneFormated", str12);
                        xu6Var4.a2(6, true, bundle3, false);
                        break;
                    } else {
                        dl.u0(xu6Var4.getParentActivity(), qo6.M0(2131743269, "UpdateAppAlert"), true);
                        break;
                    }
                } else {
                    xu6Var4.P1(qo6.M0(2131745632, null), tL_error11.text);
                    break;
                }
            case 21:
                xz6 xz6Var = (xz6) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                boolean[] zArr2 = (boolean[]) this.e;
                zArr[0] = true;
                an.r(xz6Var.U);
                for (int i14 = 0; i14 < arrayList17.size(); i14++) {
                    ((TL_stories.StoryItem) arrayList17.get(i14)).pinned = zArr2[i14];
                }
                xz6Var.getMessagesController().S1().q0(xz6Var.e, arrayList17, false);
                break;
            case 22:
                try {
                    an.h3(new oi5(this.b, (String) this.c, (Serializable) MediaController.getWaveform((String) this.e), this.d, (byte) 23));
                    break;
                } catch (Exception e4) {
                    mk4.g(e4, true);
                    return;
                }
            case 23:
                MediaController mediaController = (MediaController) this.b;
                String str13 = (String) this.e;
                byte[] bArr = (byte[]) this.c;
                vh7 vh7Var = (vh7) this.d;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                vh7 vh7Var2 = (vh7) mediaController.g0.remove(str13);
                if (vh7Var2 != null) {
                    int i15 = vh7Var2.K1;
                    if (bArr != null && vh7Var2.I0() != null) {
                        int i16 = 0;
                        while (true) {
                            if (i16 < vh7Var2.I0().attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = vh7Var2.I0().attributes.get(i16);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                    documentAttribute.waveform = bArr;
                                    documentAttribute.flags |= 4;
                                } else {
                                    i16++;
                                }
                            }
                        }
                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                        tL_messages_messages.messages.add(vh7Var2.k);
                        at7.b0(i15).m1(-1, 0, vh7Var.r1 ? 1 : 0, vh7.E0(vh7Var2.k), 0L, tL_messages_messages, false);
                        e38.f(i15).k(52, Long.valueOf(vh7.E0(vh7Var2.k)), qz6.s(vh7Var2));
                        break;
                    }
                }
                break;
            case 24:
                boolean[] zArr3 = (boolean[]) this.b;
                df dfVar2 = (df) this.c;
                Uri uri = (Uri) this.d;
                co1 co1Var = (co1) this.e;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                zArr3[0] = true;
                try {
                    if (dfVar2.isShowing()) {
                        dfVar2.dismiss();
                    }
                } catch (Exception e5) {
                    mk4.g(e5, true);
                }
                if (uri != null) {
                    co1Var.a(uri);
                    break;
                }
                break;
            case 25:
                q57 q57Var = (q57) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                ArrayList arrayList18 = q57Var.K1;
                if (tL_error12 == null && (tLObject10 instanceof umc)) {
                    umc umcVar = (umc) tLObject10;
                    arrayList18.clear();
                    arrayList18.addAll(umcVar.reactions);
                    q57.X1(sharedPreferences, umcVar.hash, umcVar.reactions);
                    q57Var.getNotificationCenter().k(e38.n3, 0L);
                }
                q57Var.N1 = false;
                break;
            case 26:
                ((q57) this.b).e1(5, true, false, false, new vo7((boolean[]) this.c, (ArrayList[]) this.d, (g47) this.e, (byte) 28));
                break;
            case 27:
                q57 q57Var2 = (q57) this.b;
                String[] strArr = (String[]) this.c;
                n57 n57Var = (n57) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                for (String str14 : strArr) {
                    if (q57Var2.F1.get(str14) != null) {
                        break;
                    }
                }
                n57Var.c(null, arrayList19);
                break;
            case 28:
                a();
                break;
            default:
                ab7 ab7Var = (ab7) this.b;
                zu9 zu9Var = (zu9) this.c;
                try {
                    zu9Var.m(ab7Var.b((z97) this.d, (cs6) this.e));
                    break;
                } catch (RuntimeException e6) {
                    zu9Var.l(e6);
                }
        }
    }

    public /* synthetic */ oi5(bt6 bt6Var, TLObject tLObject, String str, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = bt6Var;
        this.c = tLObject;
        this.e = str;
        this.d = tL_error;
    }

    public /* synthetic */ oi5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ oi5(Object obj, String str, Serializable serializable, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.e = str;
        this.c = serializable;
        this.d = obj2;
    }

    public /* synthetic */ oi5(String str, ArrayList arrayList, ArrayList arrayList2, aia aiaVar) {
        this.a = (byte) 28;
        this.e = str;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = aiaVar;
    }
}
