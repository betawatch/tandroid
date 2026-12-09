// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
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
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tb5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        String str = (String) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        u7a u7aVar = (u7a) this.e;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            if (((TLRPC.TL_messages_stickerSet) arrayList.get(i)).keywords != null) {
                ArrayList<TLRPC.TL_stickerKeyword> arrayList5 = ((TLRPC.TL_messages_stickerSet) arrayList.get(i)).keywords;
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
                ArrayList<TLRPC.TL_stickerKeyword> arrayList6 = ((TLRPC.TL_stickerSetFullCovered) arrayList2.get(i4)).keywords;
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
        u7aVar.a(arrayList3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:285:0x089b, code lost:
    
        if (bkc.z(r11) != false) goto L243;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v5, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int b;
        wn6 wn6Var;
        ArrayList arrayList;
        boolean z2;
        wn6 wn6Var2;
        String a0;
        int i;
        int i2;
        int i3;
        byte b2 = 8;
        byte b3 = 16;
        byte b4 = 10;
        byte b5 = 2;
        byte b6 = 1;
        ?? r15 = 0;
        switch (this.a) {
            case 0:
                xe5 xe5Var = (xe5) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                TL_update.TL_updateGroupCall tL_updateGroupCall = (TL_update.TL_updateGroupCall) this.e;
                k5 k5Var = xe5Var.j1;
                ue2 ue2Var = new ue2();
                xe5Var.P2 = ue2Var;
                ue2Var.b = new TLRPC.TL_groupCall();
                ue2 ue2Var2 = xe5Var.P2;
                TLRPC.GroupCall groupCall = ue2Var2.b;
                groupCall.participants_count = 0;
                groupCall.version = 1;
                groupCall.can_start_video = true;
                groupCall.can_change_join_muted = true;
                ue2Var2.c = chat != null ? chat.id : 0L;
                groupCall.schedule_date = xe5Var.Y3;
                groupCall.flags |= 128;
                ue2Var2.C = k5Var;
                ue2Var2.y(inputPeer);
                ue2 ue2Var3 = xe5Var.P2;
                TLRPC.GroupCall groupCall2 = ue2Var3.b;
                TLRPC.GroupCall groupCall3 = tL_updateGroupCall.call;
                groupCall2.access_hash = groupCall3.access_hash;
                groupCall2.id = groupCall3.id;
                ue2Var3.f();
                df5 df5Var = xe5Var.d4;
                ue2 ue2Var4 = xe5Var.P2;
                df5Var.c = ue2Var4;
                xe5Var.P3.setGroupCall(ue2Var4);
                fh5 fh5Var = xe5Var.c4;
                ue2 ue2Var5 = xe5Var.P2;
                fh5Var.c = ue2Var5;
                xe5Var.R1.H0(k5Var.a, ue2Var5.h(false));
                xi7 s1 = xi7.s1(k5Var.a);
                ue2 ue2Var6 = xe5Var.P2;
                s1.i4(ue2Var6.c, ue2Var6);
                break;
            case 1:
                xe5 xe5Var2 = (xe5) this.b;
                HashSet hashSet = (HashSet) this.c;
                ue2 ue2Var7 = (ue2) this.d;
                String str = (String) this.e;
                xe5Var2.getClass();
                TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    long longValue = l.longValue();
                    if (ue2Var7 != null) {
                        ue2Var7.u(longValue);
                    }
                    arrayList2.add(xi7.s1(xe5Var2.a).X1(l));
                    ArrayList<TLRPC.InputUser> arrayList5 = getrequirementstocontact.id;
                    xi7 s12 = xi7.s1(xe5Var2.a);
                    arrayList5.add(s12.q1(s12.X1(l)));
                }
                v15 v15Var = new v15((Object) xe5Var2, (Object) arrayList2, (Object) arrayList3, (Object) arrayList4, (Object) str, (byte) 6);
                if (njc.h(xe5Var2.a).p()) {
                    v15Var.run();
                    break;
                } else {
                    ConnectionsManager.getInstance(xe5Var2.a).sendRequest(getrequirementstocontact, new zb5(arrayList2, arrayList3, v15Var, (byte) 0));
                    break;
                }
            case 2:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                v15 v15Var2 = (v15) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i4 = 0; i4 < Math.min(arrayList6.size(), vector.objects.size()); i4++) {
                        if (vector.objects.get(i4) instanceof TL_account.requirementToContactPremium) {
                            arrayList7.add(Long.valueOf(((TLRPC.User) arrayList6.get(i4)).id));
                        }
                    }
                }
                v15Var2.run();
                break;
            case 3:
                ie5 ie5Var = (ie5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                xe5 xe5Var3 = ie5Var.f;
                k5 k5Var2 = xe5Var3.j1;
                vc5 vc5Var = xe5Var3.h1;
                ws5 ws5Var = ie5Var.d;
                if (ws5Var != null) {
                    vc5Var.L0 = ws5Var;
                    vc5Var.r1 = null;
                    vc5Var.s1 = null;
                    ie5Var.d = null;
                }
                if (tL_error == null) {
                    xi7 s13 = xi7.s1(k5Var2.a);
                    int i5 = k5Var2.a;
                    int i6 = k5Var2.a;
                    TLRPC.User X1 = s13.X1(Long.valueOf(njc.h(i5).e()));
                    if (X1 == null) {
                        X1 = njc.h(i6).f();
                        if (X1 != null) {
                            xi7.s1(i6).j4(X1, false, false);
                        }
                    } else {
                        njc.h(i6).v(X1);
                    }
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize x = hf4.x(arrayList8, dv7.f2, false, null, false);
                    TLRPC.PhotoSize x2 = hf4.x(arrayList8, 800, false, null, false);
                    TLRPC.VideoSize videoSize = tL_photos_photo.photo.video_sizes.isEmpty() ? null : tL_photos_photo.photo.video_sizes.get(0);
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    X1.photo = tL_userProfilePhoto;
                    tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                    if (x != null) {
                        tL_userProfilePhoto.photo_small = x.location;
                    }
                    if (x2 != null) {
                        tL_userProfilePhoto.photo_big = x2.location;
                    }
                    if (x == null || ie5Var.c == null) {
                        z = true;
                    } else {
                        hf4.H(xe5Var3.a);
                        File L = hf4.L(x, null, true, true);
                        hf4.H(xe5Var3.a);
                        hf4.L(ie5Var.c, null, true, true).renameTo(L);
                        StringBuilder sb = new StringBuilder();
                        sb.append(ie5Var.c.volume_id);
                        sb.append("_");
                        String l2 = op9.l(sb, ie5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        z = true;
                        vs5.z().P(l2, op9.l(sb2, x.location.local_id, "@50_50"), ws5.l(xe5Var3.a, 1, X1));
                    }
                    if (x2 != null && ie5Var.b != null) {
                        hf4.H(xe5Var3.a);
                        File L2 = hf4.L(x2, null, z, z);
                        hf4.H(xe5Var3.a);
                        hf4.L(ie5Var.b, null, z, z).renameTo(L2);
                    }
                    if (videoSize != null && str2 != null) {
                        hf4.H(xe5Var3.a);
                        new File(str2).renameTo(hf4.L(videoSize, "mp4", z, z));
                    }
                    xi7.s1(i6).U0(X1.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(X1);
                    ml7.a0(i6).o1(arrayList9, null, false, true);
                    TLRPC.User X12 = xi7.s1(i6).X1(Long.valueOf(ie5Var.e));
                    ws5 l3 = ws5.l(i6, 0, X12);
                    ws5 l4 = ws5.l(i6, 1, X12);
                    if (ws5.e(ie5Var.b) == null) {
                        l4 = ws5.e(ie5Var.c);
                    }
                    vc5Var.setCreateThumbFromParent(false);
                    vc5Var.H(null, l3, l4, true);
                    ie5Var.c = null;
                    ie5Var.b = null;
                    bm.Y3(xe5Var3.F1);
                    ie5Var.a(1.0f);
                }
                dv7 f = dv7.f(k5Var2.a);
                int i7 = xi7.w5;
                f.k(2, Integer.valueOf(xi7.w5));
                dv7.f(k5Var2.a).k(49, new Object[0]);
                njc.h(k5Var2.a).u(true);
                break;
            case 4:
                ((ki5) this.b).d0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                break;
            case 5:
                zi5 zi5Var = (zi5) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                String str3 = (String) this.e;
                zi5Var.d = arrayList10;
                zi5Var.e = arrayList11;
                zi5Var.f();
                aj5 aj5Var = zi5Var.r;
                aj5Var.b.d.setVisibility(8);
                aj5Var.b.e.setText(kh6.a0(null, null, 2131752075, str3));
                aj5Var.b.e(false, true);
                break;
            case 6:
                fj5 fj5Var = (fj5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) this.e;
                kbb kbbVar = fj5Var.p1;
                wn6 wn6Var3 = fj5Var.Q1;
                wn6 wn6Var4 = fj5Var.R1;
                ArrayList arrayList12 = fj5Var.N1;
                if (tL_error2 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                    xi7.s1(fj5Var.a).k4(tL_channels_channelParticipants.users, false);
                    xi7.s1(fj5Var.a).d4(tL_channels_channelParticipants.chats, false);
                    long e = njc.h(fj5Var.a).e();
                    int i8 = 0;
                    while (true) {
                        if (i8 < tL_channels_channelParticipants.participants.size()) {
                            if (pa7.C1(tL_channels_channelParticipants.participants.get(i8).peer) == e) {
                                tL_channels_channelParticipants.participants.remove(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    fj5Var.K1--;
                    if (tL_channels_getParticipants.filter instanceof TLRPC.TL_channelParticipantsContacts) {
                        arrayList = fj5Var.O1;
                        wn6Var = wn6Var4;
                    } else {
                        wn6Var = wn6Var3;
                        arrayList = arrayList12;
                    }
                    arrayList.clear();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    int size = tL_channels_channelParticipants.participants.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i9);
                        wn6Var.k(pa7.C1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList12.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        long C1 = pa7.C1(((TLRPC.ChannelParticipant) arrayList12.get(i10)).peer);
                        boolean z3 = wn6Var4.f(C1) != null || ((wn6Var2 = fj5Var.U1) != null && wn6Var2.h(C1) >= 0);
                        TLRPC.User X13 = xi7.s1(fj5Var.a).X1(Long.valueOf(C1));
                        if (X13 == null || !X13.bot) {
                            z2 = z3;
                            break;
                        }
                        z2 = true;
                        if (z2) {
                            arrayList12.remove(i10);
                            wn6Var3.l(C1);
                            i10--;
                            size2--;
                        }
                        i10++;
                    }
                    try {
                        if (fj5Var.M1.participants_count <= 200) {
                            Collections.sort(arrayList, new gh2(fj5Var, ConnectionsManager.getInstance(fj5Var.a).getCurrentTime(), b6));
                        }
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                    }
                }
                if (fj5Var.K1 <= 0) {
                    fj5Var.S1 = false;
                    fj5Var.T1 = true;
                    if (fj5Var.g2 == 1) {
                        b = 1;
                    } else {
                        gf9 gf9Var = fj5Var.l1;
                        b = gf9Var != null ? gf9Var.b() - 1 : 0;
                    }
                    fj5Var.E0(b);
                    if (arrayList12.isEmpty()) {
                        fj5Var.X1 = true;
                        fj5Var.H0();
                    }
                }
                fj5Var.J0();
                gf9 gf9Var2 = fj5Var.l1;
                if (gf9Var2 != null) {
                    gf9Var2.f();
                    if (kbbVar != null && fj5Var.l1.b() == 0 && fj5Var.T1) {
                        kbbVar.e(false, true);
                        break;
                    }
                }
                break;
            case 7:
                ((vs5) this.b).P((String) this.c, (String) this.d, (ws5) this.e);
                break;
            case 8:
                z16 z16Var = (z16) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = z16Var.j1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        "USER_ALREADY_PARTICIPANT".equals(tL_error3.text);
                        dk.c0(z16Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        break;
                    } else if (updates != null && !updates.chats.isEmpty()) {
                        TLRPC.Chat chat2 = updates.chats.get(0);
                        chat2.left = false;
                        chat2.kicked = false;
                        xi7.s1(z16Var.a).k4(updates.users, false);
                        xi7.s1(z16Var.a).d4(updates.chats, false);
                        long j = chat2.id;
                        boolean z4 = !we2.V(chat2);
                        Bundle k = j07.k(j, "chat_id");
                        xi7 s14 = xi7.s1(z16Var.a);
                        e eVar2 = z16Var.j1;
                        if (s14.C(k, eVar2, null, null)) {
                            eVar2.presentFragment(new y16(z16Var, k, z4, j), eVar2 instanceof kw1);
                            break;
                        }
                    }
                }
                break;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                g76 g76Var = (g76) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                String str4 = LaunchActivity.C1;
                try {
                    g76Var.run();
                } catch (Exception e3) {
                    mf4.g(e3, true);
                }
                if (tLObject4 instanceof TLRPC.TL_langPackLanguage) {
                    TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) tLObject4;
                    Pattern pattern = dk.a;
                    tL_langPackLanguage.lang_code = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                    tL_langPackLanguage.plural_code = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                    String str5 = tL_langPackLanguage.base_lang_code;
                    if (str5 != null) {
                        tL_langPackLanguage.base_lang_code = str5.replace('-', '_').toLowerCase();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    if (kh6.D0().B.c.equals(tL_langPackLanguage.lang_code)) {
                        alertDialog$Builder.a.S = kh6.M0(2131748792, null);
                        a0 = kh6.a0("LanguageSame", null, 2131748783, tL_langPackLanguage.name);
                        alertDialog$Builder.g(kh6.M0(2131747497, null), null);
                        alertDialog$Builder.h(kh6.M0(2131745647, null), new ke(launchActivity, b6));
                    } else if (tL_langPackLanguage.strings_count == 0) {
                        alertDialog$Builder.a.S = kh6.M0(2131748780, null);
                        a0 = kh6.a0("LanguageUnknownCustomAlert", null, 2131748781, tL_langPackLanguage.name);
                        alertDialog$Builder.g(kh6.M0(2131747497, null), null);
                    } else {
                        alertDialog$Builder.a.S = kh6.M0(2131748782, null);
                        boolean z5 = tL_langPackLanguage.official;
                        String str6 = tL_langPackLanguage.name;
                        int i11 = tL_langPackLanguage.translated_count;
                        int i12 = tL_langPackLanguage.strings_count;
                        a0 = z5 ? kh6.a0("LanguageAlert", null, 2131748791, str6, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f))) : kh6.a0("LanguageCustomAlert", null, 2131748788, str6, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f)));
                        alertDialog$Builder.j(kh6.M0(2131752526, null), new o(tL_langPackLanguage, launchActivity, b5));
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.V2(a0));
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
                        spannableStringBuilder.setSpan(new si(tL_langPackLanguage.translations_url, alertDialog$Builder), indexOf, i - 1, 33);
                    }
                    TextView textView = new TextView(launchActivity);
                    textView.setText(spannableStringBuilder);
                    textView.setTextSize(1, 16.0f);
                    lxb.G(textView, nwb.k5, null);
                    lxb.C(textView, nwb.l5, null);
                    textView.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
                    textView.setMovementMethod(new xl((byte) 0));
                    lxb.X(textView, nwb.j5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.F0(alertDialog$Builder);
                    break;
                } else if (tL_error4 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error4.text)) {
                        launchActivity.F0(dk.K(launchActivity, null, kh6.M0(2131748779, null)));
                        break;
                    } else {
                        launchActivity.F0(dk.K(launchActivity, null, kh6.M0(2131751063, null) + "\n" + tL_error4.text));
                        break;
                    }
                }
                break;
            case 10:
                de deVar = (de) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                w8 w8Var = (w8) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                String str7 = LaunchActivity.C1;
                try {
                    deVar.dismiss();
                } catch (Exception unused) {
                }
                if (!(tLObject5 instanceof TLRPC.TL_authorization)) {
                    bm.f3(new ui5(w8Var, tL_error5, (byte) 24));
                    break;
                }
                break;
            case 11:
                cb6 cb6Var = (cb6) this.b;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                cb6Var.E = false;
                cb6Var.M = tL_chatInviteExported.link;
                if (tL_error6 == null) {
                    TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject6;
                    ArrayList<TLRPC.User> arrayList13 = tL_chatInviteExported.importers;
                    if (arrayList13 == null) {
                        arrayList13 = new ArrayList<>(3);
                        tL_chatInviteExported.importers = arrayList13;
                    }
                    arrayList13.clear();
                    while (r15 < tL_messages_chatInviteImporters.users.size()) {
                        tL_chatInviteExported.importers.addAll(tL_messages_chatInviteImporters.users);
                        r15++;
                    }
                    cb6Var.d(tL_chatInviteExported.usage, tL_chatInviteExported.importers, true);
                    break;
                }
                break;
            case 12:
                xb6 xb6Var = (xb6) this.b;
                e eVar3 = (e) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.d;
                a33.e(eVar3.getContext(), xb6Var.b, userArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new u75(xb6Var, userArr, b2), eVar3.getResourceProvider(), xb6.d());
                break;
            case 13:
                ((ub6) this.b).z0((TLObject) this.c, (HashSet) this.d, (TLRPC.TL_error) this.e);
                break;
            case 14:
                ej6 ej6Var = (ej6) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                ej6Var.getMessagesController().k4(arrayList14, true);
                ej6Var.getMessagesController().d4(arrayList15, true);
                Utilities.d.b(new aj6(ej6Var, arrayList16, r15));
                break;
            case 15:
                c28 c28Var = (c28) this.b;
                View view = (View) this.c;
                EditText editText = (EditText) this.d;
                b00 b00Var = (b00) this.e;
                c28Var.a(0.0f);
                view.setTag(R.id.timeout_callback, null);
                if (editText != null) {
                    editText.post(new g76(editText, b00Var, b3));
                    break;
                }
                break;
            case 16:
                fl6 fl6Var = (fl6) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = (TLRPC.TL_auth_recoverPassword) this.e;
                byte[] j1 = str8 != null ? bm.j1(str8) : null;
                el6 el6Var = new el6(fl6Var, str8, str9, r15);
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = fl6Var.s.new_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    if (str8 != null) {
                        tL_auth_recoverPassword.new_settings.new_password_hash = b0a.b(j1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                        if (tL_auth_recoverPassword.new_settings.new_password_hash == null) {
                            TLRPC.TL_error tL_error7 = new TLRPC.TL_error();
                            tL_error7.text = "ALGO_INVALID";
                            el6Var.run(null, tL_error7);
                        }
                    }
                    i2 = ((e) fl6Var.H).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_recoverPassword, el6Var, 10);
                    break;
                } else {
                    TLRPC.TL_error tL_error8 = new TLRPC.TL_error();
                    tL_error8.text = "PASSWORD_HASH_INVALID";
                    el6Var.run(null, tL_error8);
                    break;
                }
            case 17:
                tl6 tl6Var = (tl6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str10 = (String) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                nn6 nn6Var = tl6Var.E;
                nn6Var.y1(false, true);
                tl6Var.n = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str10);
                    bundle.putString("password", tl6Var.h);
                    nn6Var.K1(9, true, bundle, false);
                    break;
                } else if (tL_error9 != null && !tL_error9.text.startsWith("CODE_INVALID")) {
                    if (tL_error9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error9.text).intValue();
                        nn6Var.z1(kh6.M0(2131745734, null), kh6.a0("FloodWaitTime", null, 2131750639, intValue < 60 ? kh6.G(intValue, "Seconds", new Object[0]) : kh6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    } else {
                        nn6Var.z1(kh6.M0(2131745734, null), tL_error9.text);
                        break;
                    }
                } else {
                    tl6Var.n(true);
                    break;
                }
            case 18:
                rm6 rm6Var = (rm6) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                nn6 nn6Var2 = rm6Var.v0;
                rm6Var.g0 = false;
                if (tL_error10 == null) {
                    rm6Var.r0 = bundle2;
                    if (tLObject8 instanceof TLRPC.TL_auth_sentCode) {
                        TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject8;
                        rm6Var.s0 = tL_auth_sentCode;
                        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                            rm6Var.j0 = 17;
                        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                            rm6Var.j0 = 16;
                        }
                        nn6Var2.q1(bundle2, tL_auth_sentCode, true);
                    } else if (tLObject8 instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
                        TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) tLObject8;
                        bundle2.putString("product", tL_auth_sentCodePaymentRequired.store_product);
                        bundle2.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
                        bundle2.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
                        bundle2.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
                        bundle2.putString("currency", tL_auth_sentCodePaymentRequired.currency);
                        bundle2.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
                        bundle2.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
                        nn6Var2.K1(18, true, bundle2, true);
                    }
                } else {
                    String str11 = tL_error10.text;
                    if (str11 != null) {
                        if (str11.contains("PHONE_NUMBER_INVALID")) {
                            nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131748917, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                            nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131748921, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                            rm6Var.c(true);
                            nn6Var2.K1(0, true, null, true);
                            nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131751979, null));
                        } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                            nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131750640, null));
                        } else if (tL_error10.code != -1000) {
                            nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131751063, null) + "\n" + tL_error10.text);
                        }
                    }
                }
                rm6Var.x(false);
                break;
            case 19:
                ((wm6) this.b).n((String) this.c, (String) this.d, (String) this.e);
                break;
            case 20:
                wm6 wm6Var = (wm6) this.b;
                xw8 xw8Var = (xw8) this.c;
                gm3 gm3Var = (gm3) this.d;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                nn6 nn6Var3 = wm6Var.w;
                nn6Var3.e = true;
                lj0.h().c(xw8Var.c, new dx(gm3Var, b4));
                lj0.h().h = new vm6(gm3Var, r15);
                lj0 h = lj0.h();
                Activity parentActivity = nn6Var3.getParentActivity();
                i3 = ((e) nn6Var3).currentAccount;
                k5 a = k5.a(i3);
                i37 i37Var = new i37((byte) 7, (boolean) r15);
                i37Var.T(xw8Var);
                h.k(parentActivity, a, tL_inputStorePaymentAuthCode, Collections.singletonList(i37Var.f()));
                break;
            case 21:
                mn6 mn6Var = (mn6) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                String str12 = (String) this.e;
                mn6Var.N = false;
                nn6 nn6Var4 = mn6Var.h0;
                nn6Var4.L1(false, true);
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject9;
                    if (TwoStepVerificationActivity.b0(password, true)) {
                        Bundle bundle3 = new Bundle();
                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                        password.serializeToStream(serializedData);
                        bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle3.putString("phoneFormated", str12);
                        nn6Var4.K1(6, true, bundle3, false);
                        break;
                    } else {
                        dk.u0(nn6Var4.getParentActivity(), kh6.M0(2131743408, "UpdateAppAlert"), true);
                        break;
                    }
                } else {
                    nn6Var4.z1(kh6.M0(2131745734, null), tL_error11.text);
                    break;
                }
            case 22:
                as6 as6Var = (as6) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                boolean[] zArr2 = (boolean[]) this.e;
                zArr[0] = true;
                bm.r(as6Var.R);
                for (int i14 = 0; i14 < arrayList17.size(); i14++) {
                    ((TL_stories.StoryItem) arrayList17.get(i14)).pinned = zArr2[i14];
                }
                as6Var.getMessagesController().O1().q0(as6Var.e, arrayList17, false);
                break;
            case 23:
                try {
                    bm.f3(new tb5((MediaController) this.b, (String) this.d, MediaController.getWaveform((String) this.c), (pa7) this.e, (byte) 24));
                    break;
                } catch (Exception e4) {
                    mf4.g(e4, true);
                    return;
                }
            case 24:
                MediaController mediaController = (MediaController) this.b;
                String str13 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                pa7 pa7Var = (pa7) this.e;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                pa7 pa7Var2 = (pa7) mediaController.d0.remove(str13);
                if (pa7Var2 != null) {
                    int i15 = pa7Var2.K1;
                    if (bArr != null && pa7Var2.F0() != null) {
                        int i16 = 0;
                        while (true) {
                            if (i16 < pa7Var2.F0().attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = pa7Var2.F0().attributes.get(i16);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                    documentAttribute.waveform = bArr;
                                    documentAttribute.flags |= 4;
                                } else {
                                    i16++;
                                }
                            }
                        }
                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                        tL_messages_messages.messages.add(pa7Var2.k);
                        ml7.a0(i15).j1(-1, 0, pa7Var.r1 ? 1 : 0, pa7.B0(pa7Var2.k), 0L, tL_messages_messages, false);
                        dv7.f(i15).k(52, Long.valueOf(pa7.B0(pa7Var2.k)), bh4.t(pa7Var2));
                        break;
                    }
                }
                break;
            case 25:
                dy6 dy6Var = (dy6) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                ArrayList arrayList18 = dy6Var.H1;
                if (tL_error12 == null && (tLObject10 instanceof TLRPC.TL_messages_reactions)) {
                    TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject10;
                    arrayList18.clear();
                    arrayList18.addAll(tL_messages_reactions.reactions);
                    dy6.W1(sharedPreferences, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                    dy6Var.getNotificationCenter().k(dv7.k3, 0L);
                }
                dy6Var.K1 = false;
                break;
            case 26:
                ((dy6) this.b).d1(5, true, false, false, new rd((boolean[]) this.c, (ArrayList[]) this.d, (xw6) this.e, (byte) 28));
                break;
            case 27:
                dy6 dy6Var2 = (dy6) this.b;
                String[] strArr = (String[]) this.c;
                ay6 ay6Var = (ay6) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                for (String str14 : strArr) {
                    if (dy6Var2.C1.get(str14) != null) {
                        break;
                    }
                }
                ay6Var.h(null, arrayList19);
                break;
            case 28:
                a();
                break;
            default:
                q37 q37Var = (q37) this.b;
                ol9 ol9Var = (ol9) this.c;
                try {
                    ol9Var.m(q37Var.b((p27) this.d, (dp6) this.e));
                    break;
                } catch (RuntimeException e5) {
                    ol9Var.l(e5);
                }
        }
    }
}
