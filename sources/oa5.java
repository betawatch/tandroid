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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class oa5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ oa5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        a7a a7aVar = (a7a) this.e;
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
        a7aVar.a(arrayList3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:285:0x089b, code lost:
    
        if (ijc.z(r11) != false) goto L243;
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
        qm6 qm6Var;
        ArrayList arrayList;
        boolean z;
        qm6 qm6Var2;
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
                td5 td5Var = (td5) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                TL_update.TL_updateGroupCall tL_updateGroupCall = (TL_update.TL_updateGroupCall) this.e;
                k5 k5Var = td5Var.j1;
                qe2 qe2Var = new qe2();
                td5Var.P2 = qe2Var;
                qe2Var.b = new TLRPC.TL_groupCall();
                qe2 qe2Var2 = td5Var.P2;
                TLRPC.GroupCall groupCall = qe2Var2.b;
                groupCall.participants_count = 0;
                groupCall.version = 1;
                groupCall.can_start_video = true;
                groupCall.can_change_join_muted = true;
                qe2Var2.c = chat != null ? chat.id : 0L;
                groupCall.schedule_date = td5Var.Y3;
                groupCall.flags |= 128;
                qe2Var2.C = k5Var;
                qe2Var2.y(inputPeer);
                qe2 qe2Var3 = td5Var.P2;
                TLRPC.GroupCall groupCall2 = qe2Var3.b;
                TLRPC.GroupCall groupCall3 = tL_updateGroupCall.call;
                groupCall2.access_hash = groupCall3.access_hash;
                groupCall2.id = groupCall3.id;
                qe2Var3.f();
                zd5 zd5Var = td5Var.d4;
                qe2 qe2Var4 = td5Var.P2;
                zd5Var.c = qe2Var4;
                td5Var.P3.setGroupCall(qe2Var4);
                bg5 bg5Var = td5Var.c4;
                qe2 qe2Var5 = td5Var.P2;
                bg5Var.c = qe2Var5;
                td5Var.R1.H0(k5Var.a, qe2Var5.h(false));
                qh7 s1 = qh7.s1(k5Var.a);
                qe2 qe2Var6 = td5Var.P2;
                s1.i4(qe2Var6.c, qe2Var6);
                break;
            case 1:
                td5 td5Var2 = (td5) this.b;
                HashSet hashSet = (HashSet) this.c;
                qe2 qe2Var7 = (qe2) this.d;
                String str = (String) this.e;
                td5Var2.getClass();
                TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    long longValue = l.longValue();
                    if (qe2Var7 != null) {
                        qe2Var7.u(longValue);
                    }
                    arrayList2.add(qh7.s1(td5Var2.a).X1(l));
                    ArrayList<TLRPC.InputUser> arrayList5 = getrequirementstocontact.id;
                    qh7 s12 = qh7.s1(td5Var2.a);
                    arrayList5.add(s12.q1(s12.X1(l)));
                }
                r05 r05Var = new r05((Object) td5Var2, (Object) arrayList2, (Object) arrayList3, (Object) arrayList4, (Object) str, (byte) 6);
                if (uic.h(td5Var2.a).p()) {
                    r05Var.run();
                    break;
                } else {
                    ConnectionsManager.getInstance(td5Var2.a).sendRequest(getrequirementstocontact, new ua5(arrayList2, arrayList3, r05Var, (byte) 0));
                    break;
                }
            case 2:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                r05 r05Var2 = (r05) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i4 = 0; i4 < Math.min(arrayList6.size(), vector.objects.size()); i4++) {
                        if (vector.objects.get(i4) instanceof TL_account.requirementToContactPremium) {
                            arrayList7.add(Long.valueOf(((TLRPC.User) arrayList6.get(i4)).id));
                        }
                    }
                }
                r05Var2.run();
                break;
            case 3:
                ed5 ed5Var = (ed5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                td5 td5Var3 = ed5Var.f;
                k5 k5Var2 = td5Var3.j1;
                qb5 qb5Var = td5Var3.h1;
                sr5 sr5Var = ed5Var.d;
                if (sr5Var != null) {
                    qb5Var.L0 = sr5Var;
                    qb5Var.r1 = null;
                    qb5Var.s1 = null;
                    ed5Var.d = null;
                }
                if (tL_error == null) {
                    qh7 s13 = qh7.s1(k5Var2.a);
                    int i5 = k5Var2.a;
                    int i6 = k5Var2.a;
                    TLRPC.User X1 = s13.X1(Long.valueOf(uic.h(i5).e()));
                    if (X1 == null) {
                        X1 = uic.h(i6).f();
                        if (X1 != null) {
                            qh7.s1(i6).j4(X1, false, false);
                        }
                    } else {
                        uic.h(i6).v(X1);
                    }
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize x = df4.x(arrayList8, yt7.f2, false, null, false);
                    TLRPC.PhotoSize x2 = df4.x(arrayList8, 800, false, null, false);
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
                    if (x != null && ed5Var.c != null) {
                        df4.H(td5Var3.a);
                        File L = df4.L(x, null, true, true);
                        df4.H(td5Var3.a);
                        df4.L(ed5Var.c, null, true, true).renameTo(L);
                        StringBuilder sb = new StringBuilder();
                        sb.append(ed5Var.c.volume_id);
                        sb.append("_");
                        String l2 = to9.l(sb, ed5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        z2 = true;
                        rr5.z().P(l2, to9.l(sb2, x.location.local_id, "@50_50"), sr5.l(td5Var3.a, 1, X1));
                    }
                    if (x2 != null && ed5Var.b != null) {
                        df4.H(td5Var3.a);
                        File L2 = df4.L(x2, null, z2, z2);
                        df4.H(td5Var3.a);
                        df4.L(ed5Var.b, null, z2, z2).renameTo(L2);
                    }
                    if (videoSize != null && str2 != null) {
                        df4.H(td5Var3.a);
                        new File(str2).renameTo(df4.L(videoSize, "mp4", z2, z2));
                    }
                    qh7.s1(i6).U0(X1.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(X1);
                    gk7.a0(i6).o1(arrayList9, null, false, true);
                    TLRPC.User X12 = qh7.s1(i6).X1(Long.valueOf(ed5Var.e));
                    sr5 l3 = sr5.l(i6, 0, X12);
                    sr5 l4 = sr5.l(i6, 1, X12);
                    if (sr5.e(ed5Var.b) == null) {
                        l4 = sr5.e(ed5Var.c);
                    }
                    qb5Var.setCreateThumbFromParent(false);
                    qb5Var.H(null, l3, l4, true);
                    ed5Var.c = null;
                    ed5Var.b = null;
                    ul.X3(td5Var3.F1);
                    ed5Var.a(1.0f);
                }
                yt7 f = yt7.f(k5Var2.a);
                int i7 = qh7.w5;
                f.k(2, Integer.valueOf(qh7.w5));
                yt7.f(k5Var2.a).k(49, new Object[0]);
                uic.h(k5Var2.a).u(true);
                break;
            case 4:
                ((gh5) this.b).d0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                break;
            case 5:
                vh5 vh5Var = (vh5) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                String str3 = (String) this.e;
                vh5Var.d = arrayList10;
                vh5Var.e = arrayList11;
                vh5Var.f();
                wh5 wh5Var = vh5Var.r;
                wh5Var.b.d.setVisibility(8);
                wh5Var.b.e.setText(fg6.a0(null, null, 2131752075, str3));
                wh5Var.b.e(false, true);
                break;
            case 6:
                bi5 bi5Var = (bi5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) this.e;
                pab pabVar = bi5Var.p1;
                qm6 qm6Var3 = bi5Var.Q1;
                qm6 qm6Var4 = bi5Var.R1;
                ArrayList arrayList12 = bi5Var.N1;
                if (tL_error2 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                    qh7.s1(bi5Var.a).k4(tL_channels_channelParticipants.users, false);
                    qh7.s1(bi5Var.a).d4(tL_channels_channelParticipants.chats, false);
                    long e = uic.h(bi5Var.a).e();
                    int i8 = 0;
                    while (true) {
                        if (i8 < tL_channels_channelParticipants.participants.size()) {
                            if (k97.C1(tL_channels_channelParticipants.participants.get(i8).peer) == e) {
                                tL_channels_channelParticipants.participants.remove(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    bi5Var.K1--;
                    if (tL_channels_getParticipants.filter instanceof TLRPC.TL_channelParticipantsContacts) {
                        arrayList = bi5Var.O1;
                        qm6Var = qm6Var4;
                    } else {
                        qm6Var = qm6Var3;
                        arrayList = arrayList12;
                    }
                    arrayList.clear();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    int size = tL_channels_channelParticipants.participants.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i9);
                        qm6Var.k(k97.C1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList12.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        long C1 = k97.C1(((TLRPC.ChannelParticipant) arrayList12.get(i10)).peer);
                        boolean z3 = qm6Var4.f(C1) != null || ((qm6Var2 = bi5Var.U1) != null && qm6Var2.h(C1) >= 0);
                        TLRPC.User X13 = qh7.s1(bi5Var.a).X1(Long.valueOf(C1));
                        if (X13 == null || !X13.bot) {
                            z = z3;
                            break;
                        }
                        z = true;
                        if (z) {
                            arrayList12.remove(i10);
                            qm6Var3.l(C1);
                            i10--;
                            size2--;
                        }
                        i10++;
                    }
                    try {
                        if (bi5Var.M1.participants_count <= 200) {
                            Collections.sort(arrayList, new ch2(bi5Var, ConnectionsManager.getInstance(bi5Var.a).getCurrentTime(), true ? (byte) 1 : (byte) 0));
                        }
                    } catch (Exception e2) {
                        if4.g(e2, true);
                    }
                }
                if (bi5Var.K1 <= 0) {
                    bi5Var.S1 = false;
                    bi5Var.T1 = true;
                    if (bi5Var.g2 == 1) {
                        b = 1;
                    } else {
                        be9 be9Var = bi5Var.l1;
                        b = be9Var != null ? be9Var.b() - 1 : 0;
                    }
                    bi5Var.E0(b);
                    if (arrayList12.isEmpty()) {
                        bi5Var.X1 = true;
                        bi5Var.H0();
                    }
                }
                bi5Var.J0();
                be9 be9Var2 = bi5Var.l1;
                if (be9Var2 != null) {
                    be9Var2.f();
                    if (pabVar != null && bi5Var.l1.b() == 0 && bi5Var.T1) {
                        pabVar.e(false, true);
                        break;
                    }
                }
                break;
            case 7:
                ((rr5) this.b).P((String) this.c, (String) this.d, (sr5) this.e);
                break;
            case 8:
                v06 v06Var = (v06) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = v06Var.j1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        "USER_ALREADY_PARTICIPANT".equals(tL_error3.text);
                        xj.c0(v06Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        break;
                    } else if (updates != null && !updates.chats.isEmpty()) {
                        TLRPC.Chat chat2 = updates.chats.get(0);
                        chat2.left = false;
                        chat2.kicked = false;
                        qh7.s1(v06Var.a).k4(updates.users, false);
                        qh7.s1(v06Var.a).d4(updates.chats, false);
                        long j = chat2.id;
                        boolean z4 = !se2.V(chat2);
                        Bundle k = ez6.k(j, "chat_id");
                        qh7 s14 = qh7.s1(v06Var.a);
                        e eVar2 = v06Var.j1;
                        if (s14.C(k, eVar2, null, null)) {
                            eVar2.presentFragment(new u06(v06Var, k, z4, j), eVar2 instanceof gw1);
                            break;
                        }
                    }
                }
                break;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                uh5 uh5Var = (uh5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                String str4 = LaunchActivity.C1;
                try {
                    uh5Var.run();
                } catch (Exception e3) {
                    if4.g(e3, true);
                }
                if (tLObject4 instanceof TLRPC.TL_langPackLanguage) {
                    TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) tLObject4;
                    Pattern pattern = xj.a;
                    tL_langPackLanguage.lang_code = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                    tL_langPackLanguage.plural_code = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                    String str5 = tL_langPackLanguage.base_lang_code;
                    if (str5 != null) {
                        tL_langPackLanguage.base_lang_code = str5.replace('-', '_').toLowerCase();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    if (fg6.D0().B.c.equals(tL_langPackLanguage.lang_code)) {
                        alertDialog$Builder.a.S = fg6.M0(2131748801, null);
                        a0 = fg6.a0("LanguageSame", null, 2131748792, tL_langPackLanguage.name);
                        alertDialog$Builder.g(fg6.M0(2131747506, null), null);
                        alertDialog$Builder.h(fg6.M0(2131745656, null), new de(launchActivity, true ? (byte) 1 : (byte) 0));
                    } else if (tL_langPackLanguage.strings_count == 0) {
                        alertDialog$Builder.a.S = fg6.M0(2131748789, null);
                        a0 = fg6.a0("LanguageUnknownCustomAlert", null, 2131748790, tL_langPackLanguage.name);
                        alertDialog$Builder.g(fg6.M0(2131747506, null), null);
                    } else {
                        alertDialog$Builder.a.S = fg6.M0(2131748791, null);
                        boolean z5 = tL_langPackLanguage.official;
                        String str6 = tL_langPackLanguage.name;
                        int i11 = tL_langPackLanguage.translated_count;
                        int i12 = tL_langPackLanguage.strings_count;
                        a0 = z5 ? fg6.a0("LanguageAlert", null, 2131748800, str6, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f))) : fg6.a0("LanguageCustomAlert", null, 2131748797, str6, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f)));
                        alertDialog$Builder.j(fg6.M0(2131752526, null), new o(tL_langPackLanguage, launchActivity, b4));
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ul.U2(a0));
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
                        spannableStringBuilder.setSpan(new mi(tL_langPackLanguage.translations_url, alertDialog$Builder), indexOf, i - 1, 33);
                    }
                    TextView textView = new TextView(launchActivity);
                    textView.setText(spannableStringBuilder);
                    textView.setTextSize(1, 16.0f);
                    qwb.G(textView, svb.k5, null);
                    qwb.C(textView, svb.l5, null);
                    textView.setPadding(ul.M(23.0f), 0, ul.M(23.0f), 0);
                    textView.setMovementMethod(new ql((byte) 0));
                    qwb.X(textView, svb.j5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.F0(alertDialog$Builder);
                    break;
                } else if (tL_error4 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error4.text)) {
                        launchActivity.F0(xj.K(launchActivity, null, fg6.M0(2131748788, null)));
                        break;
                    } else {
                        launchActivity.F0(xj.K(launchActivity, null, fg6.M0(2131751063, null) + "\n" + tL_error4.text));
                        break;
                    }
                }
                break;
            case 10:
                wd wdVar = (wd) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                w8 w8Var = (w8) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                String str7 = LaunchActivity.C1;
                try {
                    wdVar.dismiss();
                } catch (Exception unused) {
                }
                if (!(tLObject5 instanceof TLRPC.TL_authorization)) {
                    ul.e3(new uh5(w8Var, tL_error5, (byte) 21));
                    break;
                }
                break;
            case 11:
                w96 w96Var = (w96) this.b;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                w96Var.E = false;
                w96Var.M = tL_chatInviteExported.link;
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
                    w96Var.d(tL_chatInviteExported.usage, tL_chatInviteExported.importers, true);
                    break;
                }
                break;
            case 12:
                sa6 sa6Var = (sa6) this.b;
                e eVar3 = (e) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.d;
                u23.e(eVar3.getContext(), sa6Var.b, userArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new j75(sa6Var, userArr, b2), eVar3.getResourceProvider(), sa6.d());
                break;
            case 13:
                ((oa6) this.b).z0((TLObject) this.c, (HashSet) this.d, (TLRPC.TL_error) this.e);
                break;
            case 14:
                zh6 zh6Var = (zh6) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                zh6Var.getMessagesController().k4(arrayList14, true);
                zh6Var.getMessagesController().d4(arrayList15, true);
                Utilities.d.b(new vh6(zh6Var, arrayList16, r14));
                break;
            case 15:
                x08 x08Var = (x08) this.b;
                View view = (View) this.c;
                EditText editText = (EditText) this.d;
                vz vzVar = (vz) this.e;
                x08Var.a(0.0f);
                view.setTag(R.id.timeout_callback, null);
                if (editText != null) {
                    editText.post(new j86(editText, vzVar, (byte) 13));
                    break;
                }
                break;
            case 16:
                ak6 ak6Var = (ak6) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = (TLRPC.TL_auth_recoverPassword) this.e;
                byte[] i1 = str8 != null ? ul.i1(str8) : null;
                zj6 zj6Var = new zj6(ak6Var, str8, str9, r14);
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = ak6Var.s.new_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    if (str8 != null) {
                        tL_auth_recoverPassword.new_settings.new_password_hash = gz9.b(i1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                        if (tL_auth_recoverPassword.new_settings.new_password_hash == null) {
                            TLRPC.TL_error tL_error7 = new TLRPC.TL_error();
                            tL_error7.text = "ALGO_INVALID";
                            zj6Var.run(null, tL_error7);
                        }
                    }
                    i2 = ((e) ak6Var.H).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_recoverPassword, zj6Var, 10);
                    break;
                } else {
                    TLRPC.TL_error tL_error8 = new TLRPC.TL_error();
                    tL_error8.text = "PASSWORD_HASH_INVALID";
                    zj6Var.run(null, tL_error8);
                    break;
                }
            case 17:
                nk6 nk6Var = (nk6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str10 = (String) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                im6 im6Var = nk6Var.E;
                im6Var.y1(false, true);
                nk6Var.n = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str10);
                    bundle.putString("password", nk6Var.h);
                    im6Var.J1(9, true, bundle, false);
                    break;
                } else if (tL_error9 != null && !tL_error9.text.startsWith("CODE_INVALID")) {
                    if (tL_error9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error9.text).intValue();
                        im6Var.z1(fg6.M0(2131745743, null), fg6.a0("FloodWaitTime", null, 2131750639, intValue < 60 ? fg6.G(intValue, "Seconds", new Object[0]) : fg6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    } else {
                        im6Var.z1(fg6.M0(2131745743, null), tL_error9.text);
                        break;
                    }
                } else {
                    nk6Var.n(true);
                    break;
                }
            case 18:
                ll6 ll6Var = (ll6) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                im6 im6Var2 = ll6Var.v0;
                ll6Var.g0 = false;
                if (tL_error10 == null) {
                    ll6Var.r0 = bundle2;
                    if (tLObject8 instanceof TLRPC.TL_auth_sentCode) {
                        TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject8;
                        ll6Var.s0 = tL_auth_sentCode;
                        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                            ll6Var.j0 = 17;
                        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                            ll6Var.j0 = 16;
                        }
                        im6Var2.q1(bundle2, tL_auth_sentCode, true);
                    } else if (tLObject8 instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
                        TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) tLObject8;
                        bundle2.putString("product", tL_auth_sentCodePaymentRequired.store_product);
                        bundle2.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
                        bundle2.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
                        bundle2.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
                        bundle2.putString("currency", tL_auth_sentCodePaymentRequired.currency);
                        bundle2.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
                        bundle2.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
                        im6Var2.J1(18, true, bundle2, true);
                    }
                } else {
                    String str11 = tL_error10.text;
                    if (str11 != null) {
                        if (str11.contains("PHONE_NUMBER_INVALID")) {
                            im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131748926, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                            im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131748930, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                            ll6Var.c(true);
                            im6Var2.J1(0, true, null, true);
                            im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, null));
                        } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                            im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131750640, null));
                        } else if (tL_error10.code != -1000) {
                            im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131751063, null) + "\n" + tL_error10.text);
                        }
                    }
                }
                ll6Var.x(false);
                break;
            case 19:
                ((rl6) this.b).n((String) this.c, (String) this.d, (String) this.e);
                break;
            case 20:
                rl6 rl6Var = (rl6) this.b;
                sv8 sv8Var = (sv8) this.c;
                cm3 cm3Var = (cm3) this.d;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                im6 im6Var3 = rl6Var.w;
                im6Var3.e = true;
                gj0.h().c(sv8Var.c, new yw(cm3Var, b3));
                gj0.h().h = new pl6(cm3Var, r14);
                gj0 h = gj0.h();
                Activity parentActivity = im6Var3.getParentActivity();
                i3 = ((e) im6Var3).currentAccount;
                k5 a = k5.a(i3);
                e27 e27Var = new e27(b2, (boolean) r14);
                e27Var.T(sv8Var);
                h.k(parentActivity, a, tL_inputStorePaymentAuthCode, Collections.singletonList(e27Var.q()));
                break;
            case 21:
                hm6 hm6Var = (hm6) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                String str12 = (String) this.e;
                hm6Var.N = false;
                im6 im6Var4 = hm6Var.h0;
                im6Var4.K1(false, true);
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject9;
                    if (TwoStepVerificationActivity.b0(password, true)) {
                        Bundle bundle3 = new Bundle();
                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                        password.serializeToStream(serializedData);
                        bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle3.putString("phoneFormated", str12);
                        im6Var4.J1(6, true, bundle3, false);
                        break;
                    } else {
                        xj.u0(im6Var4.getParentActivity(), fg6.M0(2131743417, "UpdateAppAlert"), true);
                        break;
                    }
                } else {
                    im6Var4.z1(fg6.M0(2131745743, null), tL_error11.text);
                    break;
                }
            case 22:
                vq6 vq6Var = (vq6) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                boolean[] zArr2 = (boolean[]) this.e;
                zArr[0] = true;
                ul.r(vq6Var.R);
                for (int i14 = 0; i14 < arrayList17.size(); i14++) {
                    ((TL_stories.StoryItem) arrayList17.get(i14)).pinned = zArr2[i14];
                }
                vq6Var.getMessagesController().O1().q0(vq6Var.e, arrayList17, false);
                break;
            case 23:
                try {
                    ul.e3(new oa5((MediaController) this.b, (String) this.d, MediaController.getWaveform((String) this.c), (k97) this.e, (byte) 24));
                    break;
                } catch (Exception e4) {
                    if4.g(e4, true);
                    return;
                }
            case 24:
                MediaController mediaController = (MediaController) this.b;
                String str13 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                k97 k97Var = (k97) this.e;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                k97 k97Var2 = (k97) mediaController.d0.remove(str13);
                if (k97Var2 != null) {
                    int i15 = k97Var2.K1;
                    if (bArr != null && k97Var2.F0() != null) {
                        int i16 = 0;
                        while (true) {
                            if (i16 < k97Var2.F0().attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = k97Var2.F0().attributes.get(i16);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                    documentAttribute.waveform = bArr;
                                    documentAttribute.flags |= 4;
                                } else {
                                    i16++;
                                }
                            }
                        }
                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                        tL_messages_messages.messages.add(k97Var2.k);
                        gk7.a0(i15).j1(-1, 0, k97Var.r1 ? 1 : 0, k97.B0(k97Var2.k), 0L, tL_messages_messages, false);
                        yt7.f(i15).k(52, Long.valueOf(k97.B0(k97Var2.k)), xg4.t(k97Var2));
                        break;
                    }
                }
                break;
            case 25:
                yw6 yw6Var = (yw6) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                ArrayList arrayList18 = yw6Var.H1;
                if (tL_error12 == null && (tLObject10 instanceof TLRPC.TL_messages_reactions)) {
                    TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject10;
                    arrayList18.clear();
                    arrayList18.addAll(tL_messages_reactions.reactions);
                    yw6.W1(sharedPreferences, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                    yw6Var.getNotificationCenter().k(yt7.k3, 0L);
                }
                yw6Var.K1 = false;
                break;
            case 26:
                ((yw6) this.b).d1(5, true, false, false, new yt((boolean[]) this.c, (ArrayList[]) this.d, (sv6) this.e, (byte) 27));
                break;
            case 27:
                yw6 yw6Var2 = (yw6) this.b;
                String[] strArr = (String[]) this.c;
                vw6 vw6Var = (vw6) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                for (String str14 : strArr) {
                    if (yw6Var2.C1.get(str14) != null) {
                        break;
                    }
                }
                vw6Var.b(null, arrayList19);
                break;
            case 28:
                a();
                break;
            default:
                m27 m27Var = (m27) this.b;
                uk9 uk9Var = (uk9) this.c;
                try {
                    uk9Var.m(m27Var.b((l17) this.d, (sq6) this.e));
                    break;
                } catch (RuntimeException e5) {
                    uk9Var.l(e5);
                }
        }
    }
}
