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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aa5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ aa5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        i5a i5aVar = (i5a) this.e;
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
        i5aVar.a(arrayList3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:285:0x089b, code lost:
    
        if (mhc.z(r11) != false) goto L243;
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
        bm6 bm6Var;
        ArrayList arrayList;
        boolean z;
        bm6 bm6Var2;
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
                fd5 fd5Var = (fd5) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                TL_update.TL_updateGroupCall tL_updateGroupCall = (TL_update.TL_updateGroupCall) this.e;
                k5 k5Var = fd5Var.j1;
                me2 me2Var = new me2();
                fd5Var.P2 = me2Var;
                me2Var.b = new TLRPC.TL_groupCall();
                me2 me2Var2 = fd5Var.P2;
                TLRPC.GroupCall groupCall = me2Var2.b;
                groupCall.participants_count = 0;
                groupCall.version = 1;
                groupCall.can_start_video = true;
                groupCall.can_change_join_muted = true;
                me2Var2.c = chat != null ? chat.id : 0L;
                groupCall.schedule_date = fd5Var.Y3;
                groupCall.flags |= 128;
                me2Var2.C = k5Var;
                me2Var2.y(inputPeer);
                me2 me2Var3 = fd5Var.P2;
                TLRPC.GroupCall groupCall2 = me2Var3.b;
                TLRPC.GroupCall groupCall3 = tL_updateGroupCall.call;
                groupCall2.access_hash = groupCall3.access_hash;
                groupCall2.id = groupCall3.id;
                me2Var3.f();
                ld5 ld5Var = fd5Var.d4;
                me2 me2Var4 = fd5Var.P2;
                ld5Var.c = me2Var4;
                fd5Var.P3.setGroupCall(me2Var4);
                of5 of5Var = fd5Var.c4;
                me2 me2Var5 = fd5Var.P2;
                of5Var.c = me2Var5;
                fd5Var.R1.H0(k5Var.a, me2Var5.h(false));
                ah7 s1 = ah7.s1(k5Var.a);
                me2 me2Var6 = fd5Var.P2;
                s1.i4(me2Var6.c, me2Var6);
                break;
            case 1:
                fd5 fd5Var2 = (fd5) this.b;
                HashSet hashSet = (HashSet) this.c;
                me2 me2Var7 = (me2) this.d;
                String str = (String) this.e;
                fd5Var2.getClass();
                TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    long longValue = l.longValue();
                    if (me2Var7 != null) {
                        me2Var7.u(longValue);
                    }
                    arrayList2.add(ah7.s1(fd5Var2.a).X1(l));
                    ArrayList<TLRPC.InputUser> arrayList5 = getrequirementstocontact.id;
                    ah7 s12 = ah7.s1(fd5Var2.a);
                    arrayList5.add(s12.q1(s12.X1(l)));
                }
                d05 d05Var = new d05((Object) fd5Var2, (Object) arrayList2, (Object) arrayList3, (Object) arrayList4, (Object) str, (byte) 6);
                if (ygc.h(fd5Var2.a).p()) {
                    d05Var.run();
                    break;
                } else {
                    ConnectionsManager.getInstance(fd5Var2.a).sendRequest(getrequirementstocontact, new ga5(arrayList2, arrayList3, d05Var, (byte) 0));
                    break;
                }
            case 2:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                d05 d05Var2 = (d05) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i4 = 0; i4 < Math.min(arrayList6.size(), vector.objects.size()); i4++) {
                        if (vector.objects.get(i4) instanceof TL_account.requirementToContactPremium) {
                            arrayList7.add(Long.valueOf(((TLRPC.User) arrayList6.get(i4)).id));
                        }
                    }
                }
                d05Var2.run();
                break;
            case 3:
                pc5 pc5Var = (pc5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                fd5 fd5Var3 = pc5Var.f;
                k5 k5Var2 = fd5Var3.j1;
                cb5 cb5Var = fd5Var3.h1;
                er5 er5Var = pc5Var.d;
                if (er5Var != null) {
                    cb5Var.L0 = er5Var;
                    cb5Var.r1 = null;
                    cb5Var.s1 = null;
                    pc5Var.d = null;
                }
                if (tL_error == null) {
                    ah7 s13 = ah7.s1(k5Var2.a);
                    int i5 = k5Var2.a;
                    int i6 = k5Var2.a;
                    TLRPC.User X1 = s13.X1(Long.valueOf(ygc.h(i5).e()));
                    if (X1 == null) {
                        X1 = ygc.h(i6).f();
                        if (X1 != null) {
                            ah7.s1(i6).j4(X1, false, false);
                        }
                    } else {
                        ygc.h(i6).v(X1);
                    }
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize x = qe4.x(arrayList8, es7.f2, false, null, false);
                    TLRPC.PhotoSize x2 = qe4.x(arrayList8, 800, false, null, false);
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
                    if (x != null && pc5Var.c != null) {
                        qe4.H(fd5Var3.a);
                        File L = qe4.L(x, null, true, true);
                        qe4.H(fd5Var3.a);
                        qe4.L(pc5Var.c, null, true, true).renameTo(L);
                        StringBuilder sb = new StringBuilder();
                        sb.append(pc5Var.c.volume_id);
                        sb.append("_");
                        String k = ep9.k(sb, pc5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        z2 = true;
                        dr5.z().P(k, ep9.k(sb2, x.location.local_id, "@50_50"), er5.l(fd5Var3.a, 1, X1));
                    }
                    if (x2 != null && pc5Var.b != null) {
                        qe4.H(fd5Var3.a);
                        File L2 = qe4.L(x2, null, z2, z2);
                        qe4.H(fd5Var3.a);
                        qe4.L(pc5Var.b, null, z2, z2).renameTo(L2);
                    }
                    if (videoSize != null && str2 != null) {
                        qe4.H(fd5Var3.a);
                        new File(str2).renameTo(qe4.L(videoSize, "mp4", z2, z2));
                    }
                    ah7.s1(i6).U0(X1.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(X1);
                    pj7.a0(i6).o1(arrayList9, null, false, true);
                    TLRPC.User X12 = ah7.s1(i6).X1(Long.valueOf(pc5Var.e));
                    er5 l2 = er5.l(i6, 0, X12);
                    er5 l3 = er5.l(i6, 1, X12);
                    if (er5.e(pc5Var.b) == null) {
                        l3 = er5.e(pc5Var.c);
                    }
                    cb5Var.setCreateThumbFromParent(false);
                    cb5Var.H(null, l2, l3, true);
                    pc5Var.c = null;
                    pc5Var.b = null;
                    pl.X3(fd5Var3.F1);
                    pc5Var.a(1.0f);
                }
                es7 f = es7.f(k5Var2.a);
                int i7 = ah7.u5;
                f.k(2, Integer.valueOf(ah7.u5));
                es7.f(k5Var2.a).k(47, new Object[0]);
                ygc.h(k5Var2.a).u(true);
                break;
            case 4:
                ((tg5) this.b).d0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                break;
            case 5:
                hh5 hh5Var = (hh5) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                String str3 = (String) this.e;
                hh5Var.d = arrayList10;
                hh5Var.e = arrayList11;
                hh5Var.f();
                ih5 ih5Var = hh5Var.r;
                ih5Var.b.d.setVisibility(8);
                ih5Var.b.e.setText(qf6.a0(null, null, 2131752074, str3));
                ih5Var.b.e(false, true);
                break;
            case 6:
                nh5 nh5Var = (nh5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) this.e;
                t8b t8bVar = nh5Var.p1;
                bm6 bm6Var3 = nh5Var.Q1;
                bm6 bm6Var4 = nh5Var.R1;
                ArrayList arrayList12 = nh5Var.N1;
                if (tL_error2 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                    ah7.s1(nh5Var.a).k4(tL_channels_channelParticipants.users, false);
                    ah7.s1(nh5Var.a).d4(tL_channels_channelParticipants.chats, false);
                    long e = ygc.h(nh5Var.a).e();
                    int i8 = 0;
                    while (true) {
                        if (i8 < tL_channels_channelParticipants.participants.size()) {
                            if (u87.C1(tL_channels_channelParticipants.participants.get(i8).peer) == e) {
                                tL_channels_channelParticipants.participants.remove(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    nh5Var.K1--;
                    if (tL_channels_getParticipants.filter instanceof TLRPC.TL_channelParticipantsContacts) {
                        arrayList = nh5Var.O1;
                        bm6Var = bm6Var4;
                    } else {
                        bm6Var = bm6Var3;
                        arrayList = arrayList12;
                    }
                    arrayList.clear();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    int size = tL_channels_channelParticipants.participants.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i9);
                        bm6Var.k(u87.C1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList12.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        long C1 = u87.C1(((TLRPC.ChannelParticipant) arrayList12.get(i10)).peer);
                        boolean z3 = bm6Var4.f(C1) != null || ((bm6Var2 = nh5Var.U1) != null && bm6Var2.h(C1) >= 0);
                        TLRPC.User X13 = ah7.s1(nh5Var.a).X1(Long.valueOf(C1));
                        if (X13 == null || !X13.bot) {
                            z = z3;
                            break;
                        }
                        z = true;
                        if (z) {
                            arrayList12.remove(i10);
                            bm6Var3.l(C1);
                            i10--;
                            size2--;
                        }
                        i10++;
                    }
                    try {
                        if (nh5Var.M1.participants_count <= 200) {
                            Collections.sort(arrayList, new yg2(nh5Var, ConnectionsManager.getInstance(nh5Var.a).getCurrentTime(), true ? (byte) 1 : (byte) 0));
                        }
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                    }
                }
                if (nh5Var.K1 <= 0) {
                    nh5Var.S1 = false;
                    nh5Var.T1 = true;
                    if (nh5Var.g2 == 1) {
                        b = 1;
                    } else {
                        lc9 lc9Var = nh5Var.l1;
                        b = lc9Var != null ? lc9Var.b() - 1 : 0;
                    }
                    nh5Var.E0(b);
                    if (arrayList12.isEmpty()) {
                        nh5Var.X1 = true;
                        nh5Var.H0();
                    }
                }
                nh5Var.J0();
                lc9 lc9Var2 = nh5Var.l1;
                if (lc9Var2 != null) {
                    lc9Var2.f();
                    if (t8bVar != null && nh5Var.l1.b() == 0 && nh5Var.T1) {
                        t8bVar.e(false, true);
                        break;
                    }
                }
                break;
            case 7:
                ((dr5) this.b).P((String) this.c, (String) this.d, (er5) this.e);
                break;
            case 8:
                h06 h06Var = (h06) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = h06Var.j1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        "USER_ALREADY_PARTICIPANT".equals(tL_error3.text);
                        rj.c0(h06Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        break;
                    } else if (updates != null && !updates.chats.isEmpty()) {
                        TLRPC.Chat chat2 = updates.chats.get(0);
                        chat2.left = false;
                        chat2.kicked = false;
                        ah7.s1(h06Var.a).k4(updates.users, false);
                        ah7.s1(h06Var.a).d4(updates.chats, false);
                        long j = chat2.id;
                        boolean z4 = !oe2.V(chat2);
                        Bundle k2 = x07.k(j, "chat_id");
                        ah7 s14 = ah7.s1(h06Var.a);
                        e eVar2 = h06Var.j1;
                        if (s14.C(k2, eVar2, null, null)) {
                            eVar2.presentFragment(new g06(h06Var, k2, z4, j), eVar2 instanceof cw1);
                            break;
                        }
                    }
                }
                break;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                pk5 pk5Var = (pk5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                String str4 = LaunchActivity.C1;
                try {
                    pk5Var.run();
                } catch (Exception e3) {
                    ve4.g(e3, true);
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
                    if (qf6.D0().B.c.equals(tL_langPackLanguage.lang_code)) {
                        alertDialog$Builder.a.S = qf6.M0(2131748800, null);
                        a0 = qf6.a0("LanguageSame", null, 2131748791, tL_langPackLanguage.name);
                        alertDialog$Builder.g(qf6.M0(2131747545, null), null);
                        alertDialog$Builder.h(qf6.M0(2131745696, null), new xd(launchActivity, true ? (byte) 1 : (byte) 0));
                    } else if (tL_langPackLanguage.strings_count == 0) {
                        alertDialog$Builder.a.S = qf6.M0(2131748788, null);
                        a0 = qf6.a0("LanguageUnknownCustomAlert", null, 2131748789, tL_langPackLanguage.name);
                        alertDialog$Builder.g(qf6.M0(2131747545, null), null);
                    } else {
                        alertDialog$Builder.a.S = qf6.M0(2131748790, null);
                        boolean z5 = tL_langPackLanguage.official;
                        String str6 = tL_langPackLanguage.name;
                        int i11 = tL_langPackLanguage.translated_count;
                        int i12 = tL_langPackLanguage.strings_count;
                        a0 = z5 ? qf6.a0("LanguageAlert", null, 2131748799, str6, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f))) : qf6.a0("LanguageCustomAlert", null, 2131748796, str6, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f)));
                        alertDialog$Builder.j(qf6.M0(2131752525, null), new o(tL_langPackLanguage, launchActivity, b4));
                        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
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
                    uub.G(textView, wtb.k5, null);
                    uub.C(textView, wtb.l5, null);
                    textView.setPadding(pl.M(23.0f), 0, pl.M(23.0f), 0);
                    textView.setMovementMethod(new ll((byte) 0));
                    uub.X(textView, wtb.j5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.F0(alertDialog$Builder);
                    break;
                } else if (tL_error4 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error4.text)) {
                        launchActivity.F0(rj.K(launchActivity, null, qf6.M0(2131748787, null)));
                        break;
                    } else {
                        launchActivity.F0(rj.K(launchActivity, null, qf6.M0(2131751062, null) + "\n" + tL_error4.text));
                        break;
                    }
                }
                break;
            case 10:
                qd qdVar = (qd) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                u8 u8Var = (u8) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                String str7 = LaunchActivity.C1;
                try {
                    qdVar.dismiss();
                } catch (Exception unused) {
                }
                if (!(tLObject5 instanceof TLRPC.TL_authorization)) {
                    pl.e3(new pk5(u8Var, tL_error5, (byte) 19));
                    break;
                }
                break;
            case 11:
                h96 h96Var = (h96) this.b;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                h96Var.E = false;
                h96Var.M = tL_chatInviteExported.link;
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
                    h96Var.d(tL_chatInviteExported.usage, tL_chatInviteExported.importers, true);
                    break;
                }
                break;
            case 12:
                da6 da6Var = (da6) this.b;
                e eVar3 = (e) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.d;
                q23.e(eVar3.getContext(), da6Var.b, userArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new v65(da6Var, userArr, b2), eVar3.getResourceProvider(), da6.d());
                break;
            case 13:
                ((aa6) this.b).z0((TLObject) this.c, (HashSet) this.d, (TLRPC.TL_error) this.e);
                break;
            case 14:
                kh6 kh6Var = (kh6) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                kh6Var.getMessagesController().k4(arrayList14, true);
                kh6Var.getMessagesController().d4(arrayList15, true);
                Utilities.d.b(new gh6(kh6Var, arrayList16, r14));
                break;
            case 15:
                iz7 iz7Var = (iz7) this.b;
                View view = (View) this.c;
                EditText editText = (EditText) this.d;
                qz qzVar = (qz) this.e;
                iz7Var.a(0.0f);
                view.setTag(R.id.timeout_callback, null);
                if (editText != null) {
                    editText.post(new y96(editText, qzVar, (byte) 11));
                    break;
                }
                break;
            case 16:
                lj6 lj6Var = (lj6) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = (TLRPC.TL_auth_recoverPassword) this.e;
                byte[] i1 = str8 != null ? pl.i1(str8) : null;
                kj6 kj6Var = new kj6(lj6Var, str8, str9, r14);
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = lj6Var.s.new_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    if (str8 != null) {
                        tL_auth_recoverPassword.new_settings.new_password_hash = ox9.b(i1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                        if (tL_auth_recoverPassword.new_settings.new_password_hash == null) {
                            TLRPC.TL_error tL_error7 = new TLRPC.TL_error();
                            tL_error7.text = "ALGO_INVALID";
                            kj6Var.run(null, tL_error7);
                        }
                    }
                    i2 = ((e) lj6Var.H).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_recoverPassword, kj6Var, 10);
                    break;
                } else {
                    TLRPC.TL_error tL_error8 = new TLRPC.TL_error();
                    tL_error8.text = "PASSWORD_HASH_INVALID";
                    kj6Var.run(null, tL_error8);
                    break;
                }
            case 17:
                yj6 yj6Var = (yj6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str10 = (String) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                tl6 tl6Var = yj6Var.E;
                tl6Var.y1(false, true);
                yj6Var.n = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str10);
                    bundle.putString("password", yj6Var.h);
                    tl6Var.J1(9, true, bundle, false);
                    break;
                } else if (tL_error9 != null && !tL_error9.text.startsWith("CODE_INVALID")) {
                    if (tL_error9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error9.text).intValue();
                        tl6Var.z1(qf6.M0(2131745783, null), qf6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? qf6.G(intValue, "Seconds", new Object[0]) : qf6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    } else {
                        tl6Var.z1(qf6.M0(2131745783, null), tL_error9.text);
                        break;
                    }
                } else {
                    yj6Var.n(true);
                    break;
                }
            case 18:
                wk6 wk6Var = (wk6) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                tl6 tl6Var2 = wk6Var.v0;
                wk6Var.g0 = false;
                if (tL_error10 == null) {
                    wk6Var.r0 = bundle2;
                    if (tLObject8 instanceof TLRPC.TL_auth_sentCode) {
                        TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject8;
                        wk6Var.s0 = tL_auth_sentCode;
                        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                            wk6Var.j0 = 17;
                        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                            wk6Var.j0 = 16;
                        }
                        tl6Var2.q1(bundle2, tL_auth_sentCode, true);
                    } else if (tLObject8 instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
                        TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) tLObject8;
                        bundle2.putString("product", tL_auth_sentCodePaymentRequired.store_product);
                        bundle2.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
                        bundle2.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
                        bundle2.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
                        bundle2.putString("currency", tL_auth_sentCodePaymentRequired.currency);
                        bundle2.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
                        bundle2.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
                        tl6Var2.J1(18, true, bundle2, true);
                    }
                } else {
                    String str11 = tL_error10.text;
                    if (str11 != null) {
                        if (str11.contains("PHONE_NUMBER_INVALID")) {
                            tl6Var2.z1(qf6.M0(2131745783, null), qf6.M0(2131748925, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                            tl6Var2.z1(qf6.M0(2131745783, null), qf6.M0(2131748929, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                            wk6Var.c(true);
                            tl6Var2.J1(0, true, null, true);
                            tl6Var2.z1(qf6.M0(2131745783, null), qf6.M0(2131751978, null));
                        } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                            tl6Var2.z1(qf6.M0(2131745783, null), qf6.M0(2131750639, null));
                        } else if (tL_error10.code != -1000) {
                            tl6Var2.z1(qf6.M0(2131745783, null), qf6.M0(2131751062, null) + "\n" + tL_error10.text);
                        }
                    }
                }
                wk6Var.y(false);
                break;
            case 19:
                ((bl6) this.b).n((String) this.c, (String) this.d, (String) this.e);
                break;
            case 20:
                bl6 bl6Var = (bl6) this.b;
                gu8 gu8Var = (gu8) this.c;
                xl3 xl3Var = (xl3) this.d;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                tl6 tl6Var3 = bl6Var.w;
                tl6Var3.e = true;
                bj0.h().c(gu8Var.c, new tw(xl3Var, b3));
                bj0.h().h = new al6(xl3Var, r14);
                bj0 h = bj0.h();
                Activity parentActivity = tl6Var3.getParentActivity();
                i3 = ((e) tl6Var3).currentAccount;
                k5 a = k5.a(i3);
                o17 o17Var = new o17(b2, (boolean) r14);
                o17Var.V(gu8Var);
                h.k(parentActivity, a, tL_inputStorePaymentAuthCode, Collections.singletonList(o17Var.t()));
                break;
            case 21:
                sl6 sl6Var = (sl6) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                String str12 = (String) this.e;
                sl6Var.N = false;
                tl6 tl6Var4 = sl6Var.h0;
                tl6Var4.K1(false, true);
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject9;
                    if (TwoStepVerificationActivity.b0(password, true)) {
                        Bundle bundle3 = new Bundle();
                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                        password.serializeToStream(serializedData);
                        bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle3.putString("phoneFormated", str12);
                        tl6Var4.J1(6, true, bundle3, false);
                        break;
                    } else {
                        rj.u0(tl6Var4.getParentActivity(), qf6.M0(2131743459, "UpdateAppAlert"), true);
                        break;
                    }
                } else {
                    tl6Var4.z1(qf6.M0(2131745783, null), tL_error11.text);
                    break;
                }
            case 22:
                eq6 eq6Var = (eq6) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                boolean[] zArr2 = (boolean[]) this.e;
                zArr[0] = true;
                pl.r(eq6Var.R);
                for (int i14 = 0; i14 < arrayList17.size(); i14++) {
                    ((TL_stories.StoryItem) arrayList17.get(i14)).pinned = zArr2[i14];
                }
                eq6Var.getMessagesController().O1().q0(eq6Var.e, arrayList17, false);
                break;
            case 23:
                try {
                    pl.e3(new aa5((MediaController) this.b, (String) this.d, MediaController.getWaveform((String) this.c), (u87) this.e, (byte) 24));
                    break;
                } catch (Exception e4) {
                    ve4.g(e4, true);
                    return;
                }
            case 24:
                MediaController mediaController = (MediaController) this.b;
                String str13 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                u87 u87Var = (u87) this.e;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                u87 u87Var2 = (u87) mediaController.d0.remove(str13);
                if (u87Var2 != null) {
                    int i15 = u87Var2.K1;
                    if (bArr != null && u87Var2.F0() != null) {
                        int i16 = 0;
                        while (true) {
                            if (i16 < u87Var2.F0().attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = u87Var2.F0().attributes.get(i16);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                    documentAttribute.waveform = bArr;
                                    documentAttribute.flags |= 4;
                                } else {
                                    i16++;
                                }
                            }
                        }
                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                        tL_messages_messages.messages.add(u87Var2.k);
                        pj7.a0(i15).j1(-1, 0, u87Var.r1 ? 1 : 0, u87.B0(u87Var2.k), 0L, tL_messages_messages, false);
                        es7.f(i15).k(50, Long.valueOf(u87.B0(u87Var2.k)), en4.t(u87Var2));
                        break;
                    }
                }
                break;
            case 25:
                iw6 iw6Var = (iw6) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                ArrayList arrayList18 = iw6Var.H1;
                if (tL_error12 == null && (tLObject10 instanceof TLRPC.TL_messages_reactions)) {
                    TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject10;
                    arrayList18.clear();
                    arrayList18.addAll(tL_messages_reactions.reactions);
                    iw6.W1(sharedPreferences, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                    iw6Var.getNotificationCenter().k(es7.i3, 0L);
                }
                iw6Var.K1 = false;
                break;
            case 26:
                ((iw6) this.b).d1(5, true, false, false, new tt((boolean[]) this.c, (ArrayList[]) this.d, (cv6) this.e, (byte) 27));
                break;
            case 27:
                iw6 iw6Var2 = (iw6) this.b;
                String[] strArr = (String[]) this.c;
                fw6 fw6Var = (fw6) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                for (String str14 : strArr) {
                    if (iw6Var2.C1.get(str14) != null) {
                        break;
                    }
                }
                fw6Var.b(null, arrayList19);
                break;
            case 28:
                a();
                break;
            default:
                w17 w17Var = (w17) this.b;
                dj9 dj9Var = (dj9) this.c;
                try {
                    dj9Var.m(w17Var.b((u07) this.d, (bq6) this.e));
                    break;
                } catch (RuntimeException e5) {
                    dj9Var.l(e5);
                }
        }
    }
}
