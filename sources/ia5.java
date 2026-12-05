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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ia5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ia5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        q6a q6aVar = (q6a) this.e;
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
        q6aVar.a(arrayList3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:285:0x089b, code lost:
    
        if (bjc.z(r11) != false) goto L243;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v5, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int b;
        lm6 lm6Var;
        ArrayList arrayList;
        boolean z;
        lm6 lm6Var2;
        String a0;
        int i;
        int i2;
        int i3;
        byte b2 = 7;
        byte b3 = 10;
        byte b4 = 2;
        boolean z2 = true;
        z2 = true;
        ?? r14 = 0;
        switch (this.a) {
            case 0:
                nd5 nd5Var = (nd5) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                TL_update.TL_updateGroupCall tL_updateGroupCall = (TL_update.TL_updateGroupCall) this.e;
                k5 k5Var = nd5Var.j1;
                le2 le2Var = new le2();
                nd5Var.P2 = le2Var;
                le2Var.b = new TLRPC.TL_groupCall();
                le2 le2Var2 = nd5Var.P2;
                TLRPC.GroupCall groupCall = le2Var2.b;
                groupCall.participants_count = 0;
                groupCall.version = 1;
                groupCall.can_start_video = true;
                groupCall.can_change_join_muted = true;
                le2Var2.c = chat != null ? chat.id : 0L;
                groupCall.schedule_date = nd5Var.Y3;
                groupCall.flags |= 128;
                le2Var2.C = k5Var;
                le2Var2.y(inputPeer);
                le2 le2Var3 = nd5Var.P2;
                TLRPC.GroupCall groupCall2 = le2Var3.b;
                TLRPC.GroupCall groupCall3 = tL_updateGroupCall.call;
                groupCall2.access_hash = groupCall3.access_hash;
                groupCall2.id = groupCall3.id;
                le2Var3.f();
                td5 td5Var = nd5Var.d4;
                le2 le2Var4 = nd5Var.P2;
                td5Var.c = le2Var4;
                nd5Var.P3.setGroupCall(le2Var4);
                vf5 vf5Var = nd5Var.c4;
                le2 le2Var5 = nd5Var.P2;
                vf5Var.c = le2Var5;
                nd5Var.R1.H0(k5Var.a, le2Var5.h(false));
                kh7 s1 = kh7.s1(k5Var.a);
                le2 le2Var6 = nd5Var.P2;
                s1.i4(le2Var6.c, le2Var6);
                break;
            case 1:
                nd5 nd5Var2 = (nd5) this.b;
                HashSet hashSet = (HashSet) this.c;
                le2 le2Var7 = (le2) this.d;
                String str = (String) this.e;
                nd5Var2.getClass();
                TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    long longValue = l.longValue();
                    if (le2Var7 != null) {
                        le2Var7.u(longValue);
                    }
                    arrayList2.add(kh7.s1(nd5Var2.a).X1(l));
                    ArrayList<TLRPC.InputUser> arrayList5 = getrequirementstocontact.id;
                    kh7 s12 = kh7.s1(nd5Var2.a);
                    arrayList5.add(s12.q1(s12.X1(l)));
                }
                l05 l05Var = new l05((Object) nd5Var2, (Object) arrayList2, (Object) arrayList3, (Object) arrayList4, (Object) str, (byte) 6);
                if (nic.h(nd5Var2.a).p()) {
                    l05Var.run();
                    break;
                } else {
                    ConnectionsManager.getInstance(nd5Var2.a).sendRequest(getrequirementstocontact, new oa5(arrayList2, arrayList3, l05Var, (byte) 0));
                    break;
                }
            case 2:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                l05 l05Var2 = (l05) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i4 = 0; i4 < Math.min(arrayList6.size(), vector.objects.size()); i4++) {
                        if (vector.objects.get(i4) instanceof TL_account.requirementToContactPremium) {
                            arrayList7.add(Long.valueOf(((TLRPC.User) arrayList6.get(i4)).id));
                        }
                    }
                }
                l05Var2.run();
                break;
            case 3:
                yc5 yc5Var = (yc5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                nd5 nd5Var3 = yc5Var.f;
                k5 k5Var2 = nd5Var3.j1;
                kb5 kb5Var = nd5Var3.h1;
                lr5 lr5Var = yc5Var.d;
                if (lr5Var != null) {
                    kb5Var.L0 = lr5Var;
                    kb5Var.r1 = null;
                    kb5Var.s1 = null;
                    yc5Var.d = null;
                }
                if (tL_error == null) {
                    kh7 s13 = kh7.s1(k5Var2.a);
                    int i5 = k5Var2.a;
                    int i6 = k5Var2.a;
                    TLRPC.User X1 = s13.X1(Long.valueOf(nic.h(i5).e()));
                    if (X1 == null) {
                        X1 = nic.h(i6).f();
                        if (X1 != null) {
                            kh7.s1(i6).j4(X1, false, false);
                        }
                    } else {
                        nic.h(i6).v(X1);
                    }
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize x = ze4.x(arrayList8, rt7.f2, false, null, false);
                    TLRPC.PhotoSize x2 = ze4.x(arrayList8, 800, false, null, false);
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
                    if (x != null && yc5Var.c != null) {
                        ze4.H(nd5Var3.a);
                        File L = ze4.L(x, null, true, true);
                        ze4.H(nd5Var3.a);
                        ze4.L(yc5Var.c, null, true, true).renameTo(L);
                        StringBuilder sb = new StringBuilder();
                        sb.append(yc5Var.c.volume_id);
                        sb.append("_");
                        String k = io9.k(sb, yc5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        z2 = true;
                        kr5.z().P(k, io9.k(sb2, x.location.local_id, "@50_50"), lr5.l(nd5Var3.a, 1, X1));
                    }
                    if (x2 != null && yc5Var.b != null) {
                        ze4.H(nd5Var3.a);
                        File L2 = ze4.L(x2, null, z2, z2);
                        ze4.H(nd5Var3.a);
                        ze4.L(yc5Var.b, null, z2, z2).renameTo(L2);
                    }
                    if (videoSize != null && str2 != null) {
                        ze4.H(nd5Var3.a);
                        new File(str2).renameTo(ze4.L(videoSize, "mp4", z2, z2));
                    }
                    kh7.s1(i6).U0(X1.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(X1);
                    ak7.a0(i6).o1(arrayList9, null, false, true);
                    TLRPC.User X12 = kh7.s1(i6).X1(Long.valueOf(yc5Var.e));
                    lr5 l2 = lr5.l(i6, 0, X12);
                    lr5 l3 = lr5.l(i6, 1, X12);
                    if (lr5.e(yc5Var.b) == null) {
                        l3 = lr5.e(yc5Var.c);
                    }
                    kb5Var.setCreateThumbFromParent(false);
                    kb5Var.H(null, l2, l3, true);
                    yc5Var.c = null;
                    yc5Var.b = null;
                    pl.X3(nd5Var3.F1);
                    yc5Var.a(1.0f);
                }
                rt7 f = rt7.f(k5Var2.a);
                int i7 = kh7.u5;
                f.k(2, Integer.valueOf(kh7.u5));
                rt7.f(k5Var2.a).k(49, new Object[0]);
                nic.h(k5Var2.a).u(true);
                break;
            case 4:
                ((ah5) this.b).d0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                break;
            case 5:
                ph5 ph5Var = (ph5) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                String str3 = (String) this.e;
                ph5Var.d = arrayList10;
                ph5Var.e = arrayList11;
                ph5Var.f();
                qh5 qh5Var = ph5Var.r;
                qh5Var.b.d.setVisibility(8);
                qh5Var.b.e.setText(ag6.a0(null, null, 2131752074, str3));
                qh5Var.b.e(false, true);
                break;
            case 6:
                vh5 vh5Var = (vh5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) this.e;
                gab gabVar = vh5Var.p1;
                lm6 lm6Var3 = vh5Var.Q1;
                lm6 lm6Var4 = vh5Var.R1;
                ArrayList arrayList12 = vh5Var.N1;
                if (tL_error2 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                    kh7.s1(vh5Var.a).k4(tL_channels_channelParticipants.users, false);
                    kh7.s1(vh5Var.a).d4(tL_channels_channelParticipants.chats, false);
                    long e = nic.h(vh5Var.a).e();
                    int i8 = 0;
                    while (true) {
                        if (i8 < tL_channels_channelParticipants.participants.size()) {
                            if (e97.C1(tL_channels_channelParticipants.participants.get(i8).peer) == e) {
                                tL_channels_channelParticipants.participants.remove(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    vh5Var.K1--;
                    if (tL_channels_getParticipants.filter instanceof TLRPC.TL_channelParticipantsContacts) {
                        arrayList = vh5Var.O1;
                        lm6Var = lm6Var4;
                    } else {
                        lm6Var = lm6Var3;
                        arrayList = arrayList12;
                    }
                    arrayList.clear();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    int size = tL_channels_channelParticipants.participants.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i9);
                        lm6Var.k(e97.C1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList12.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        long C1 = e97.C1(((TLRPC.ChannelParticipant) arrayList12.get(i10)).peer);
                        boolean z3 = lm6Var4.f(C1) != null || ((lm6Var2 = vh5Var.U1) != null && lm6Var2.h(C1) >= 0);
                        TLRPC.User X13 = kh7.s1(vh5Var.a).X1(Long.valueOf(C1));
                        if (X13 == null || !X13.bot) {
                            z = z3;
                            break;
                        }
                        z = true;
                        if (z) {
                            arrayList12.remove(i10);
                            lm6Var3.l(C1);
                            i10--;
                            size2--;
                        }
                        i10++;
                    }
                    try {
                        if (vh5Var.M1.participants_count <= 200) {
                            Collections.sort(arrayList, new xg2(vh5Var, ConnectionsManager.getInstance(vh5Var.a).getCurrentTime(), true ? (byte) 1 : (byte) 0));
                        }
                    } catch (Exception e2) {
                        ef4.g(e2, true);
                    }
                }
                if (vh5Var.K1 <= 0) {
                    vh5Var.S1 = false;
                    vh5Var.T1 = true;
                    if (vh5Var.g2 == 1) {
                        b = 1;
                    } else {
                        sd9 sd9Var = vh5Var.l1;
                        b = sd9Var != null ? sd9Var.b() - 1 : 0;
                    }
                    vh5Var.E0(b);
                    if (arrayList12.isEmpty()) {
                        vh5Var.X1 = true;
                        vh5Var.H0();
                    }
                }
                vh5Var.J0();
                sd9 sd9Var2 = vh5Var.l1;
                if (sd9Var2 != null) {
                    sd9Var2.f();
                    if (gabVar != null && vh5Var.l1.b() == 0 && vh5Var.T1) {
                        gabVar.e(false, true);
                        break;
                    }
                }
                break;
            case 7:
                ((kr5) this.b).P((String) this.c, (String) this.d, (lr5) this.e);
                break;
            case 8:
                q06 q06Var = (q06) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = q06Var.j1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        "USER_ALREADY_PARTICIPANT".equals(tL_error3.text);
                        rj.c0(q06Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        break;
                    } else if (updates != null && !updates.chats.isEmpty()) {
                        TLRPC.Chat chat2 = updates.chats.get(0);
                        chat2.left = false;
                        chat2.kicked = false;
                        kh7.s1(q06Var.a).k4(updates.users, false);
                        kh7.s1(q06Var.a).d4(updates.chats, false);
                        long j = chat2.id;
                        boolean z4 = !ne2.V(chat2);
                        Bundle k2 = wx6.k(j, "chat_id");
                        kh7 s14 = kh7.s1(q06Var.a);
                        e eVar2 = q06Var.j1;
                        if (s14.C(k2, eVar2, null, null)) {
                            eVar2.presentFragment(new p06(q06Var, k2, z4, j), eVar2 instanceof bw1);
                            break;
                        }
                    }
                }
                break;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                oh5 oh5Var = (oh5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                String str4 = LaunchActivity.C1;
                try {
                    oh5Var.run();
                } catch (Exception e3) {
                    ef4.g(e3, true);
                }
                if (tLObject4 instanceof TLRPC.TL_langPackLanguage) {
                    TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) tLObject4;
                    Pattern pattern = rj.a;
                    tL_langPackLanguage.lang_code = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                    tL_langPackLanguage.plural_code = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                    String str5 = tL_langPackLanguage.base_lang_code;
                    if (str5 != null) {
                        tL_langPackLanguage.base_lang_code = str5.replace('-', '_').toLowerCase();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    if (ag6.D0().B.c.equals(tL_langPackLanguage.lang_code)) {
                        alertDialog$Builder.a.S = ag6.M0(2131748800, null);
                        a0 = ag6.a0("LanguageSame", null, 2131748791, tL_langPackLanguage.name);
                        alertDialog$Builder.g(ag6.M0(2131747505, null), null);
                        alertDialog$Builder.h(ag6.M0(2131745655, null), new xd(launchActivity, true ? (byte) 1 : (byte) 0));
                    } else if (tL_langPackLanguage.strings_count == 0) {
                        alertDialog$Builder.a.S = ag6.M0(2131748788, null);
                        a0 = ag6.a0("LanguageUnknownCustomAlert", null, 2131748789, tL_langPackLanguage.name);
                        alertDialog$Builder.g(ag6.M0(2131747505, null), null);
                    } else {
                        alertDialog$Builder.a.S = ag6.M0(2131748790, null);
                        boolean z5 = tL_langPackLanguage.official;
                        String str6 = tL_langPackLanguage.name;
                        int i11 = tL_langPackLanguage.translated_count;
                        int i12 = tL_langPackLanguage.strings_count;
                        a0 = z5 ? ag6.a0("LanguageAlert", null, 2131748799, str6, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f))) : ag6.a0("LanguageCustomAlert", null, 2131748796, str6, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f)));
                        alertDialog$Builder.j(ag6.M0(2131752525, null), new o(tL_langPackLanguage, launchActivity, b4));
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pl.U2(a0));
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
                        spannableStringBuilder.setSpan(new gi(tL_langPackLanguage.translations_url, alertDialog$Builder), indexOf, i - 1, 33);
                    }
                    TextView textView = new TextView(launchActivity);
                    textView.setText(spannableStringBuilder);
                    textView.setTextSize(1, 16.0f);
                    jwb.G(textView, lvb.k5, null);
                    jwb.C(textView, lvb.l5, null);
                    textView.setPadding(pl.M(23.0f), 0, pl.M(23.0f), 0);
                    textView.setMovementMethod(new ll((byte) 0));
                    jwb.X(textView, lvb.j5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.F0(alertDialog$Builder);
                    break;
                } else if (tL_error4 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error4.text)) {
                        launchActivity.F0(rj.K(launchActivity, null, ag6.M0(2131748787, null)));
                        break;
                    } else {
                        launchActivity.F0(rj.K(launchActivity, null, ag6.M0(2131751062, null) + "\n" + tL_error4.text));
                        break;
                    }
                }
                break;
            case 10:
                qd qdVar = (qd) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                v8 v8Var = (v8) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                String str7 = LaunchActivity.C1;
                try {
                    qdVar.dismiss();
                } catch (Exception unused) {
                }
                if (!(tLObject5 instanceof TLRPC.TL_authorization)) {
                    pl.e3(new oh5(v8Var, tL_error5, (byte) 21));
                    break;
                }
                break;
            case 11:
                r96 r96Var = (r96) this.b;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                r96Var.E = false;
                r96Var.M = tL_chatInviteExported.link;
                if (tL_error6 == null) {
                    TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject6;
                    ArrayList<TLRPC.User> arrayList13 = tL_chatInviteExported.importers;
                    if (arrayList13 == null) {
                        arrayList13 = new ArrayList<>(3);
                        tL_chatInviteExported.importers = arrayList13;
                    }
                    arrayList13.clear();
                    while (r14 < tL_messages_chatInviteImporters.users.size()) {
                        tL_chatInviteExported.importers.addAll(tL_messages_chatInviteImporters.users);
                        r14++;
                    }
                    r96Var.d(tL_chatInviteExported.usage, tL_chatInviteExported.importers, true);
                    break;
                }
                break;
            case 12:
                na6 na6Var = (na6) this.b;
                e eVar3 = (e) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.d;
                p23.e(eVar3.getContext(), na6Var.b, userArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new d75(na6Var, userArr, b2), eVar3.getResourceProvider(), na6.d());
                break;
            case 13:
                ((ja6) this.b).z0((TLObject) this.c, (HashSet) this.d, (TLRPC.TL_error) this.e);
                break;
            case 14:
                uh6 uh6Var = (uh6) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                uh6Var.getMessagesController().k4(arrayList14, true);
                uh6Var.getMessagesController().d4(arrayList15, true);
                Utilities.d.b(new qh6(uh6Var, arrayList16, r14));
                break;
            case 15:
                q08 q08Var = (q08) this.b;
                View view = (View) this.c;
                EditText editText = (EditText) this.d;
                qz qzVar = (qz) this.e;
                q08Var.a(0.0f);
                view.setTag(R.id.timeout_callback, null);
                if (editText != null) {
                    editText.post(new e86(editText, qzVar, (byte) 13));
                    break;
                }
                break;
            case 16:
                vj6 vj6Var = (vj6) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = (TLRPC.TL_auth_recoverPassword) this.e;
                byte[] i1 = str8 != null ? pl.i1(str8) : null;
                uj6 uj6Var = new uj6(vj6Var, str8, str9, r14);
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = vj6Var.s.new_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    if (str8 != null) {
                        tL_auth_recoverPassword.new_settings.new_password_hash = vy9.b(i1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                        if (tL_auth_recoverPassword.new_settings.new_password_hash == null) {
                            TLRPC.TL_error tL_error7 = new TLRPC.TL_error();
                            tL_error7.text = "ALGO_INVALID";
                            uj6Var.run(null, tL_error7);
                        }
                    }
                    i2 = ((e) vj6Var.H).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_recoverPassword, uj6Var, 10);
                    break;
                } else {
                    TLRPC.TL_error tL_error8 = new TLRPC.TL_error();
                    tL_error8.text = "PASSWORD_HASH_INVALID";
                    uj6Var.run(null, tL_error8);
                    break;
                }
            case 17:
                ik6 ik6Var = (ik6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str10 = (String) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                dm6 dm6Var = ik6Var.E;
                dm6Var.y1(false, true);
                ik6Var.n = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str10);
                    bundle.putString("password", ik6Var.h);
                    dm6Var.J1(9, true, bundle, false);
                    break;
                } else if (tL_error9 != null && !tL_error9.text.startsWith("CODE_INVALID")) {
                    if (tL_error9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error9.text).intValue();
                        dm6Var.z1(ag6.M0(2131745742, null), ag6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? ag6.G(intValue, "Seconds", new Object[0]) : ag6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    } else {
                        dm6Var.z1(ag6.M0(2131745742, null), tL_error9.text);
                        break;
                    }
                } else {
                    ik6Var.n(true);
                    break;
                }
            case 18:
                gl6 gl6Var = (gl6) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                dm6 dm6Var2 = gl6Var.v0;
                gl6Var.g0 = false;
                if (tL_error10 == null) {
                    gl6Var.r0 = bundle2;
                    if (tLObject8 instanceof TLRPC.TL_auth_sentCode) {
                        TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject8;
                        gl6Var.s0 = tL_auth_sentCode;
                        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                            gl6Var.j0 = 17;
                        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                            gl6Var.j0 = 16;
                        }
                        dm6Var2.q1(bundle2, tL_auth_sentCode, true);
                    } else if (tLObject8 instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
                        TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) tLObject8;
                        bundle2.putString("product", tL_auth_sentCodePaymentRequired.store_product);
                        bundle2.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
                        bundle2.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
                        bundle2.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
                        bundle2.putString("currency", tL_auth_sentCodePaymentRequired.currency);
                        bundle2.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
                        bundle2.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
                        dm6Var2.J1(18, true, bundle2, true);
                    }
                } else {
                    String str11 = tL_error10.text;
                    if (str11 != null) {
                        if (str11.contains("PHONE_NUMBER_INVALID")) {
                            dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131748925, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                            dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131748929, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                            gl6Var.c(true);
                            dm6Var2.J1(0, true, null, true);
                            dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131751978, null));
                        } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                            dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131750639, null));
                        } else if (tL_error10.code != -1000) {
                            dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131751062, null) + "\n" + tL_error10.text);
                        }
                    }
                }
                gl6Var.y(false);
                break;
            case 19:
                ((ml6) this.b).n((String) this.c, (String) this.d, (String) this.e);
                break;
            case 20:
                ml6 ml6Var = (ml6) this.b;
                nv8 nv8Var = (nv8) this.c;
                wl3 wl3Var = (wl3) this.d;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                dm6 dm6Var3 = ml6Var.w;
                dm6Var3.e = true;
                bj0.h().c(nv8Var.c, new tw(wl3Var, b3));
                bj0.h().h = new kl6(wl3Var, r14);
                bj0 h = bj0.h();
                Activity parentActivity = dm6Var3.getParentActivity();
                i3 = ((e) dm6Var3).currentAccount;
                k5 a = k5.a(i3);
                y17 y17Var = new y17(b2, (boolean) r14);
                y17Var.V(nv8Var);
                h.k(parentActivity, a, tL_inputStorePaymentAuthCode, Collections.singletonList(y17Var.v()));
                break;
            case 21:
                cm6 cm6Var = (cm6) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                String str12 = (String) this.e;
                cm6Var.N = false;
                dm6 dm6Var4 = cm6Var.h0;
                dm6Var4.K1(false, true);
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject9;
                    if (TwoStepVerificationActivity.b0(password, true)) {
                        Bundle bundle3 = new Bundle();
                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                        password.serializeToStream(serializedData);
                        bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle3.putString("phoneFormated", str12);
                        dm6Var4.J1(6, true, bundle3, false);
                        break;
                    } else {
                        rj.u0(dm6Var4.getParentActivity(), ag6.M0(2131743416, "UpdateAppAlert"), true);
                        break;
                    }
                } else {
                    dm6Var4.z1(ag6.M0(2131745742, null), tL_error11.text);
                    break;
                }
            case 22:
                pq6 pq6Var = (pq6) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                boolean[] zArr2 = (boolean[]) this.e;
                zArr[0] = true;
                pl.r(pq6Var.R);
                for (int i14 = 0; i14 < arrayList17.size(); i14++) {
                    ((TL_stories.StoryItem) arrayList17.get(i14)).pinned = zArr2[i14];
                }
                pq6Var.getMessagesController().O1().q0(pq6Var.e, arrayList17, false);
                break;
            case 23:
                try {
                    pl.e3(new ia5((MediaController) this.b, (String) this.d, MediaController.getWaveform((String) this.c), (e97) this.e, (byte) 24));
                    break;
                } catch (Exception e4) {
                    ef4.g(e4, true);
                    return;
                }
            case 24:
                MediaController mediaController = (MediaController) this.b;
                String str13 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                e97 e97Var = (e97) this.e;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                e97 e97Var2 = (e97) mediaController.d0.remove(str13);
                if (e97Var2 != null) {
                    int i15 = e97Var2.K1;
                    if (bArr != null && e97Var2.F0() != null) {
                        int i16 = 0;
                        while (true) {
                            if (i16 < e97Var2.F0().attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = e97Var2.F0().attributes.get(i16);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                    documentAttribute.waveform = bArr;
                                    documentAttribute.flags |= 4;
                                } else {
                                    i16++;
                                }
                            }
                        }
                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                        tL_messages_messages.messages.add(e97Var2.k);
                        ak7.a0(i15).j1(-1, 0, e97Var.r1 ? 1 : 0, e97.B0(e97Var2.k), 0L, tL_messages_messages, false);
                        rt7.f(i15).k(52, Long.valueOf(e97.B0(e97Var2.k)), tg4.u(e97Var2));
                        break;
                    }
                }
                break;
            case 25:
                sw6 sw6Var = (sw6) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                ArrayList arrayList18 = sw6Var.H1;
                if (tL_error12 == null && (tLObject10 instanceof TLRPC.TL_messages_reactions)) {
                    TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject10;
                    arrayList18.clear();
                    arrayList18.addAll(tL_messages_reactions.reactions);
                    sw6.W1(sharedPreferences, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                    sw6Var.getNotificationCenter().k(rt7.k3, 0L);
                }
                sw6Var.K1 = false;
                break;
            case 26:
                ((sw6) this.b).d1(5, true, false, false, new tt((boolean[]) this.c, (ArrayList[]) this.d, (mv6) this.e, (byte) 27));
                break;
            case 27:
                sw6 sw6Var2 = (sw6) this.b;
                String[] strArr = (String[]) this.c;
                pw6 pw6Var = (pw6) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                for (String str14 : strArr) {
                    if (sw6Var2.C1.get(str14) != null) {
                        break;
                    }
                }
                pw6Var.e(null, arrayList19);
                break;
            case 28:
                a();
                break;
            default:
                g27 g27Var = (g27) this.b;
                jk9 jk9Var = (jk9) this.c;
                try {
                    jk9Var.m(g27Var.b((f17) this.d, (mq6) this.e));
                    break;
                } catch (RuntimeException e5) {
                    jk9Var.l(e5);
                }
        }
    }
}
