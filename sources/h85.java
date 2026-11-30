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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ h85(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        p3a p3aVar = (p3a) this.e;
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
        p3aVar.a(arrayList3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:285:0x089b, code lost:
    
        if (jfc.z(r11) != false) goto L243;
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
        ik6 ik6Var;
        ArrayList arrayList;
        boolean z;
        ik6 ik6Var2;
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
                lb5 lb5Var = (lb5) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                TL_update.TL_updateGroupCall tL_updateGroupCall = (TL_update.TL_updateGroupCall) this.e;
                k5 k5Var = lb5Var.n1;
                ed2 ed2Var = new ed2();
                lb5Var.T2 = ed2Var;
                ed2Var.b = new TLRPC.TL_groupCall();
                ed2 ed2Var2 = lb5Var.T2;
                TLRPC.GroupCall groupCall = ed2Var2.b;
                groupCall.participants_count = 0;
                groupCall.version = 1;
                groupCall.can_start_video = true;
                groupCall.can_change_join_muted = true;
                ed2Var2.c = chat != null ? chat.id : 0L;
                groupCall.schedule_date = lb5Var.c4;
                groupCall.flags |= 128;
                ed2Var2.C = k5Var;
                ed2Var2.y(inputPeer);
                ed2 ed2Var3 = lb5Var.T2;
                TLRPC.GroupCall groupCall2 = ed2Var3.b;
                TLRPC.GroupCall groupCall3 = tL_updateGroupCall.call;
                groupCall2.access_hash = groupCall3.access_hash;
                groupCall2.id = groupCall3.id;
                ed2Var3.f();
                rb5 rb5Var = lb5Var.h4;
                ed2 ed2Var4 = lb5Var.T2;
                rb5Var.c = ed2Var4;
                lb5Var.T3.setGroupCall(ed2Var4);
                ud5 ud5Var = lb5Var.g4;
                ed2 ed2Var5 = lb5Var.T2;
                ud5Var.c = ed2Var5;
                lb5Var.V1.G0(k5Var.a, ed2Var5.h(false));
                ef7 s1 = ef7.s1(k5Var.a);
                ed2 ed2Var6 = lb5Var.T2;
                s1.h4(ed2Var6.c, ed2Var6);
                break;
            case 1:
                lb5 lb5Var2 = (lb5) this.b;
                HashSet hashSet = (HashSet) this.c;
                ed2 ed2Var7 = (ed2) this.d;
                String str = (String) this.e;
                lb5Var2.getClass();
                TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    long longValue = l.longValue();
                    if (ed2Var7 != null) {
                        ed2Var7.u(longValue);
                    }
                    arrayList2.add(ef7.s1(lb5Var2.a).X1(l));
                    ArrayList<TLRPC.InputUser> arrayList5 = getrequirementstocontact.id;
                    ef7 s12 = ef7.s1(lb5Var2.a);
                    arrayList5.add(s12.q1(s12.X1(l)));
                }
                ly4 ly4Var = new ly4((Object) lb5Var2, (Object) arrayList2, (Object) arrayList3, (Object) arrayList4, (Object) str, (byte) 6);
                if (wec.h(lb5Var2.a).p()) {
                    ly4Var.run();
                    break;
                } else {
                    ConnectionsManager.getInstance(lb5Var2.a).sendRequest(getrequirementstocontact, new n85(arrayList2, arrayList3, ly4Var, (byte) 0));
                    break;
                }
            case 2:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                ly4 ly4Var2 = (ly4) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i4 = 0; i4 < Math.min(arrayList6.size(), vector.objects.size()); i4++) {
                        if (vector.objects.get(i4) instanceof TL_account.requirementToContactPremium) {
                            arrayList7.add(Long.valueOf(((TLRPC.User) arrayList6.get(i4)).id));
                        }
                    }
                }
                ly4Var2.run();
                break;
            case 3:
                wa5 wa5Var = (wa5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                lb5 lb5Var3 = wa5Var.f;
                k5 k5Var2 = lb5Var3.n1;
                j95 j95Var = lb5Var3.l1;
                mp5 mp5Var = wa5Var.d;
                if (mp5Var != null) {
                    j95Var.L0 = mp5Var;
                    j95Var.r1 = null;
                    j95Var.s1 = null;
                    wa5Var.d = null;
                }
                if (tL_error == null) {
                    ef7 s13 = ef7.s1(k5Var2.a);
                    int i5 = k5Var2.a;
                    int i6 = k5Var2.a;
                    TLRPC.User X1 = s13.X1(Long.valueOf(wec.h(i5).e()));
                    if (X1 == null) {
                        X1 = wec.h(i6).f();
                        if (X1 != null) {
                            ef7.s1(i6).i4(X1, false, false);
                        }
                    } else {
                        wec.h(i6).v(X1);
                    }
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize x = zc4.x(arrayList8, lq7.f2, false, null, false);
                    TLRPC.PhotoSize x2 = zc4.x(arrayList8, 800, false, null, false);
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
                    if (x != null && wa5Var.c != null) {
                        zc4.H(lb5Var3.a);
                        File K = zc4.K(x, null, true, true);
                        zc4.H(lb5Var3.a);
                        zc4.K(wa5Var.c, null, true, true).renameTo(K);
                        StringBuilder sb = new StringBuilder();
                        sb.append(wa5Var.c.volume_id);
                        sb.append("_");
                        String k = jl9.k(sb, wa5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        z2 = true;
                        lp5.z().O(k, jl9.k(sb2, x.location.local_id, "@50_50"), mp5.l(lb5Var3.a, 1, X1));
                    }
                    if (x2 != null && wa5Var.b != null) {
                        zc4.H(lb5Var3.a);
                        File K2 = zc4.K(x2, null, z2, z2);
                        zc4.H(lb5Var3.a);
                        zc4.K(wa5Var.b, null, z2, z2).renameTo(K2);
                    }
                    if (videoSize != null && str2 != null) {
                        zc4.H(lb5Var3.a);
                        new File(str2).renameTo(zc4.K(videoSize, "mp4", z2, z2));
                    }
                    ef7.s1(i6).U0(X1.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(X1);
                    uh7.a0(i6).n1(arrayList9, null, false, true);
                    TLRPC.User X12 = ef7.s1(i6).X1(Long.valueOf(wa5Var.e));
                    mp5 l2 = mp5.l(i6, 0, X12);
                    mp5 l3 = mp5.l(i6, 1, X12);
                    if (mp5.e(wa5Var.b) == null) {
                        l3 = mp5.e(wa5Var.c);
                    }
                    j95Var.setCreateThumbFromParent(false);
                    j95Var.H(null, l2, l3, true);
                    wa5Var.c = null;
                    wa5Var.b = null;
                    hl.W3(lb5Var3.J1);
                    wa5Var.a(1.0f);
                }
                lq7 f = lq7.f(k5Var2.a);
                int i7 = ef7.s5;
                f.k(2, Integer.valueOf(ef7.s5));
                lq7.f(k5Var2.a).k(47, new Object[0]);
                wec.h(k5Var2.a).u(true);
                break;
            case 4:
                ((ze5) this.b).c0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                break;
            case 5:
                of5 of5Var = (of5) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                String str3 = (String) this.e;
                of5Var.d = arrayList10;
                of5Var.e = arrayList11;
                of5Var.f();
                pf5 pf5Var = of5Var.r;
                pf5Var.b.d.setVisibility(8);
                pf5Var.b.e.setText(xd6.a0(null, null, 2131752074, str3));
                pf5Var.b.e(false, true);
                break;
            case 6:
                uf5 uf5Var = (uf5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) this.e;
                u6b u6bVar = uf5Var.t1;
                ik6 ik6Var3 = uf5Var.U1;
                ik6 ik6Var4 = uf5Var.V1;
                ArrayList arrayList12 = uf5Var.R1;
                if (tL_error2 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                    ef7.s1(uf5Var.a).j4(tL_channels_channelParticipants.users, false);
                    ef7.s1(uf5Var.a).c4(tL_channels_channelParticipants.chats, false);
                    long e = wec.h(uf5Var.a).e();
                    int i8 = 0;
                    while (true) {
                        if (i8 < tL_channels_channelParticipants.participants.size()) {
                            if (a77.B1(tL_channels_channelParticipants.participants.get(i8).peer) == e) {
                                tL_channels_channelParticipants.participants.remove(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    uf5Var.O1--;
                    if (tL_channels_getParticipants.filter instanceof TLRPC.TL_channelParticipantsContacts) {
                        arrayList = uf5Var.S1;
                        ik6Var = ik6Var4;
                    } else {
                        ik6Var = ik6Var3;
                        arrayList = arrayList12;
                    }
                    arrayList.clear();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    int size = tL_channels_channelParticipants.participants.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i9);
                        ik6Var.k(a77.B1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList12.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        long B1 = a77.B1(((TLRPC.ChannelParticipant) arrayList12.get(i10)).peer);
                        boolean z3 = ik6Var4.f(B1) != null || ((ik6Var2 = uf5Var.Y1) != null && ik6Var2.h(B1) >= 0);
                        TLRPC.User X13 = ef7.s1(uf5Var.a).X1(Long.valueOf(B1));
                        if (X13 == null || !X13.bot) {
                            z = z3;
                            break;
                        }
                        z = true;
                        if (z) {
                            arrayList12.remove(i10);
                            ik6Var3.l(B1);
                            i10--;
                            size2--;
                        }
                        i10++;
                    }
                    try {
                        if (uf5Var.Q1.participants_count <= 200) {
                            Collections.sort(arrayList, new rf2(uf5Var, ConnectionsManager.getInstance(uf5Var.a).getCurrentTime(), true ? (byte) 1 : (byte) 0));
                        }
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                    }
                }
                if (uf5Var.O1 <= 0) {
                    uf5Var.W1 = false;
                    uf5Var.X1 = true;
                    if (uf5Var.k2 == 1) {
                        b = 1;
                    } else {
                        qa9 qa9Var = uf5Var.p1;
                        b = qa9Var != null ? qa9Var.b() - 1 : 0;
                    }
                    uf5Var.K0(b);
                    if (arrayList12.isEmpty()) {
                        uf5Var.b2 = true;
                        uf5Var.N0();
                    }
                }
                uf5Var.P0();
                qa9 qa9Var2 = uf5Var.p1;
                if (qa9Var2 != null) {
                    qa9Var2.f();
                    if (u6bVar != null && uf5Var.p1.b() == 0 && uf5Var.X1) {
                        u6bVar.e(false, true);
                        break;
                    }
                }
                break;
            case 7:
                ((lp5) this.b).O((String) this.c, (String) this.d, (mp5) this.e);
                break;
            case 8:
                ny5 ny5Var = (ny5) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = ny5Var.n1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        "USER_ALREADY_PARTICIPANT".equals(tL_error3.text);
                        jj.c0(ny5Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        break;
                    } else if (updates != null && !updates.chats.isEmpty()) {
                        TLRPC.Chat chat2 = updates.chats.get(0);
                        chat2.left = false;
                        chat2.kicked = false;
                        ef7.s1(ny5Var.a).j4(updates.users, false);
                        ef7.s1(ny5Var.a).c4(updates.chats, false);
                        long j = chat2.id;
                        boolean z4 = !gd2.V(chat2);
                        Bundle k2 = uv6.k(j, "chat_id");
                        ef7 s14 = ef7.s1(ny5Var.a);
                        e eVar2 = ny5Var.n1;
                        if (s14.C(k2, eVar2, null, null)) {
                            eVar2.presentFragment(new my5(ny5Var, k2, z4, j), eVar2 instanceof cv1);
                            break;
                        }
                    }
                }
                break;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                qi5 qi5Var = (qi5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                String str4 = LaunchActivity.C1;
                try {
                    qi5Var.run();
                } catch (Exception e3) {
                    ed4.g(e3, true);
                }
                if (tLObject4 instanceof TLRPC.TL_langPackLanguage) {
                    TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) tLObject4;
                    Pattern pattern = jj.a;
                    tL_langPackLanguage.lang_code = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                    tL_langPackLanguage.plural_code = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                    String str5 = tL_langPackLanguage.base_lang_code;
                    if (str5 != null) {
                        tL_langPackLanguage.base_lang_code = str5.replace('-', '_').toLowerCase();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    if (xd6.D0().B.c.equals(tL_langPackLanguage.lang_code)) {
                        alertDialog$Builder.a.S = xd6.M0(2131748800, null);
                        a0 = xd6.a0("LanguageSame", null, 2131748793, tL_langPackLanguage.name);
                        alertDialog$Builder.g(xd6.M0(2131747550, null), null);
                        alertDialog$Builder.h(xd6.M0(2131745703, null), new pd(launchActivity, true ? (byte) 1 : (byte) 0));
                    } else if (tL_langPackLanguage.strings_count == 0) {
                        alertDialog$Builder.a.S = xd6.M0(2131748790, null);
                        a0 = xd6.a0("LanguageUnknownCustomAlert", null, 2131748791, tL_langPackLanguage.name);
                        alertDialog$Builder.g(xd6.M0(2131747550, null), null);
                    } else {
                        alertDialog$Builder.a.S = xd6.M0(2131748792, null);
                        boolean z5 = tL_langPackLanguage.official;
                        String str6 = tL_langPackLanguage.name;
                        int i11 = tL_langPackLanguage.translated_count;
                        int i12 = tL_langPackLanguage.strings_count;
                        a0 = z5 ? xd6.a0("LanguageAlert", null, 2131748799, str6, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f))) : xd6.a0("LanguageCustomAlert", null, 2131748796, str6, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f)));
                        alertDialog$Builder.j(xd6.M0(2131752525, null), new o(tL_langPackLanguage, launchActivity, b4));
                        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hl.T2(a0));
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
                        spannableStringBuilder.setSpan(new yh(tL_langPackLanguage.translations_url, alertDialog$Builder), indexOf, i - 1, 33);
                    }
                    TextView textView = new TextView(launchActivity);
                    textView.setText(spannableStringBuilder);
                    textView.setTextSize(1, 16.0f);
                    vsb.G(textView, xrb.k5, null);
                    vsb.C(textView, xrb.l5, null);
                    textView.setPadding(hl.M(23.0f), 0, hl.M(23.0f), 0);
                    textView.setMovementMethod(new dl((byte) 0));
                    vsb.X(textView, xrb.j5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.F0(alertDialog$Builder);
                    break;
                } else if (tL_error4 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error4.text)) {
                        launchActivity.F0(jj.K(launchActivity, null, xd6.M0(2131748789, null)));
                        break;
                    } else {
                        launchActivity.F0(jj.K(launchActivity, null, xd6.M0(2131751062, null) + "\n" + tL_error4.text));
                        break;
                    }
                }
                break;
            case 10:
                id idVar = (id) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                u8 u8Var = (u8) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                String str7 = LaunchActivity.C1;
                try {
                    idVar.dismiss();
                } catch (Exception unused) {
                }
                if (!(tLObject5 instanceof TLRPC.TL_authorization)) {
                    hl.d3(new qi5(u8Var, tL_error5, (byte) 20));
                    break;
                }
                break;
            case 11:
                p76 p76Var = (p76) this.b;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                p76Var.E = false;
                p76Var.M = tL_chatInviteExported.link;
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
                    p76Var.d(tL_chatInviteExported.usage, tL_chatInviteExported.importers, true);
                    break;
                }
                break;
            case 12:
                k86 k86Var = (k86) this.b;
                e eVar3 = (e) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.d;
                d13.e(eVar3.getContext(), k86Var.b, userArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new c55(k86Var, userArr, b2), eVar3.getResourceProvider(), k86.d());
                break;
            case 13:
                ((h86) this.b).y0((TLObject) this.c, (HashSet) this.d, (TLRPC.TL_error) this.e);
                break;
            case 14:
                rf6 rf6Var = (rf6) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                rf6Var.getMessagesController().j4(arrayList14, true);
                rf6Var.getMessagesController().c4(arrayList15, true);
                Utilities.d.c(new nf6(rf6Var, arrayList16, r14));
                break;
            case 15:
                nx7 nx7Var = (nx7) this.b;
                View view = (View) this.c;
                EditText editText = (EditText) this.d;
                qy qyVar = (qy) this.e;
                nx7Var.a(0.0f);
                view.setTag(R.id.timeout_callback, null);
                if (editText != null) {
                    editText.post(new f66(editText, qyVar, (byte) 12));
                    break;
                }
                break;
            case 16:
                sh6 sh6Var = (sh6) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = (TLRPC.TL_auth_recoverPassword) this.e;
                byte[] h1 = str8 != null ? hl.h1(str8) : null;
                rh6 rh6Var = new rh6(sh6Var, str8, str9, r14);
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = sh6Var.s.new_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    if (str8 != null) {
                        tL_auth_recoverPassword.new_settings.new_password_hash = vv9.b(h1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                        if (tL_auth_recoverPassword.new_settings.new_password_hash == null) {
                            TLRPC.TL_error tL_error7 = new TLRPC.TL_error();
                            tL_error7.text = "ALGO_INVALID";
                            rh6Var.run(null, tL_error7);
                        }
                    }
                    i2 = ((e) sh6Var.H).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_recoverPassword, rh6Var, 10);
                    break;
                } else {
                    TLRPC.TL_error tL_error8 = new TLRPC.TL_error();
                    tL_error8.text = "PASSWORD_HASH_INVALID";
                    rh6Var.run(null, tL_error8);
                    break;
                }
            case 17:
                fi6 fi6Var = (fi6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str10 = (String) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                ak6 ak6Var = fi6Var.E;
                ak6Var.x1(false, true);
                fi6Var.n = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str10);
                    bundle.putString("password", fi6Var.h);
                    ak6Var.I1(9, true, bundle, false);
                    break;
                } else if (tL_error9 != null && !tL_error9.text.startsWith("CODE_INVALID")) {
                    if (tL_error9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error9.text).intValue();
                        ak6Var.y1(xd6.M0(2131745790, null), xd6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? xd6.G(intValue, "Seconds", new Object[0]) : xd6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    } else {
                        ak6Var.y1(xd6.M0(2131745790, null), tL_error9.text);
                        break;
                    }
                } else {
                    fi6Var.n(true);
                    break;
                }
            case 18:
                dj6 dj6Var = (dj6) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                ak6 ak6Var2 = dj6Var.v0;
                dj6Var.g0 = false;
                if (tL_error10 == null) {
                    dj6Var.r0 = bundle2;
                    if (tLObject8 instanceof TLRPC.TL_auth_sentCode) {
                        TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject8;
                        dj6Var.s0 = tL_auth_sentCode;
                        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                            dj6Var.j0 = 17;
                        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                            dj6Var.j0 = 16;
                        }
                        ak6Var2.p1(bundle2, tL_auth_sentCode, true);
                    } else if (tLObject8 instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
                        TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) tLObject8;
                        bundle2.putString("product", tL_auth_sentCodePaymentRequired.store_product);
                        bundle2.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
                        bundle2.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
                        bundle2.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
                        bundle2.putString("currency", tL_auth_sentCodePaymentRequired.currency);
                        bundle2.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
                        bundle2.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
                        ak6Var2.I1(18, true, bundle2, true);
                    }
                } else {
                    String str11 = tL_error10.text;
                    if (str11 != null) {
                        if (str11.contains("PHONE_NUMBER_INVALID")) {
                            ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131748925, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                            ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131748929, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                            dj6Var.c(true);
                            ak6Var2.I1(0, true, null, true);
                            ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131751978, null));
                        } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                            ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131750639, null));
                        } else if (tL_error10.code != -1000) {
                            ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131751062, null) + "\n" + tL_error10.text);
                        }
                    }
                }
                dj6Var.y(false);
                break;
            case 19:
                ((jj6) this.b).n((String) this.c, (String) this.d, (String) this.e);
                break;
            case 20:
                jj6 jj6Var = (jj6) this.b;
                ls8 ls8Var = (ls8) this.c;
                lk3 lk3Var = (lk3) this.d;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                ak6 ak6Var3 = jj6Var.w;
                ak6Var3.e = true;
                di0.h().c(ls8Var.c, new gw(lk3Var, b3));
                di0.h().h = new hj6(lk3Var, r14);
                di0 h = di0.h();
                Activity parentActivity = ak6Var3.getParentActivity();
                i3 = ((e) ak6Var3).currentAccount;
                k5 a = k5.a(i3);
                vz6 vz6Var = new vz6(b2, (boolean) r14);
                vz6Var.O(ls8Var);
                h.k(parentActivity, a, tL_inputStorePaymentAuthCode, Collections.singletonList(vz6Var.e()));
                break;
            case 21:
                zj6 zj6Var = (zj6) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                String str12 = (String) this.e;
                zj6Var.N = false;
                ak6 ak6Var4 = zj6Var.h0;
                ak6Var4.J1(false, true);
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject9;
                    if (TwoStepVerificationActivity.a0(password, true)) {
                        Bundle bundle3 = new Bundle();
                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                        password.serializeToStream(serializedData);
                        bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle3.putString("phoneFormated", str12);
                        ak6Var4.I1(6, true, bundle3, false);
                        break;
                    } else {
                        jj.u0(ak6Var4.getParentActivity(), xd6.M0(2131743467, "UpdateAppAlert"), true);
                        break;
                    }
                } else {
                    ak6Var4.y1(xd6.M0(2131745790, null), tL_error11.text);
                    break;
                }
            case 22:
                lo6 lo6Var = (lo6) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                boolean[] zArr2 = (boolean[]) this.e;
                zArr[0] = true;
                hl.r(lo6Var.R);
                for (int i14 = 0; i14 < arrayList17.size(); i14++) {
                    ((TL_stories.StoryItem) arrayList17.get(i14)).pinned = zArr2[i14];
                }
                lo6Var.getMessagesController().O1().q0(lo6Var.e, arrayList17, false);
                break;
            case 23:
                try {
                    hl.d3(new h85((MediaController) this.b, (String) this.d, MediaController.getWaveform((String) this.c), (a77) this.e, (byte) 24));
                    break;
                } catch (Exception e4) {
                    ed4.g(e4, true);
                    return;
                }
            case 24:
                MediaController mediaController = (MediaController) this.b;
                String str13 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                a77 a77Var = (a77) this.e;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                a77 a77Var2 = (a77) mediaController.d0.remove(str13);
                if (a77Var2 != null) {
                    int i15 = a77Var2.K1;
                    if (bArr != null && a77Var2.F0() != null) {
                        int i16 = 0;
                        while (true) {
                            if (i16 < a77Var2.F0().attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = a77Var2.F0().attributes.get(i16);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                    documentAttribute.waveform = bArr;
                                    documentAttribute.flags |= 4;
                                } else {
                                    i16++;
                                }
                            }
                        }
                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                        tL_messages_messages.messages.add(a77Var2.k);
                        uh7.a0(i15).i1(-1, 0, a77Var.r1 ? 1 : 0, a77.B0(a77Var2.k), 0L, tL_messages_messages, false);
                        lq7.f(i15).k(50, Long.valueOf(a77.B0(a77Var2.k)), se4.u(a77Var2));
                        break;
                    }
                }
                break;
            case 25:
                qu6 qu6Var = (qu6) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                ArrayList arrayList18 = qu6Var.H1;
                if (tL_error12 == null && (tLObject10 instanceof TLRPC.TL_messages_reactions)) {
                    TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject10;
                    arrayList18.clear();
                    arrayList18.addAll(tL_messages_reactions.reactions);
                    qu6.W1(sharedPreferences, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                    qu6Var.getNotificationCenter().k(lq7.i3, 0L);
                }
                qu6Var.K1 = false;
                break;
            case 26:
                ((qu6) this.b).d1(5, true, false, false, new ft((boolean[]) this.c, (ArrayList[]) this.d, (kt6) this.e, (byte) 27));
                break;
            case 27:
                qu6 qu6Var2 = (qu6) this.b;
                String[] strArr = (String[]) this.c;
                nu6 nu6Var = (nu6) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                for (String str14 : strArr) {
                    if (qu6Var2.C1.get(str14) != null) {
                        break;
                    }
                }
                nu6Var.b(null, arrayList19);
                break;
            case 28:
                a();
                break;
            default:
                d07 d07Var = (d07) this.b;
                jh9 jh9Var = (jh9) this.c;
                try {
                    jh9Var.m(d07Var.b((cz6) this.d, (fp6) this.e));
                    break;
                } catch (RuntimeException e5) {
                    jh9Var.l(e5);
                }
        }
    }
}
