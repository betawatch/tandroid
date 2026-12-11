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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        o7a o7aVar = (o7a) this.e;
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
        o7aVar.a(arrayList3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:285:0x0899, code lost:
    
        if (rjc.z(r11) != false) goto L243;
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
        vn6 vn6Var;
        ArrayList arrayList;
        boolean z2;
        vn6 vn6Var2;
        String a0;
        int i;
        int i2;
        int i3;
        byte b2 = 9;
        byte b3 = 17;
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
                te2 te2Var = new te2();
                xe5Var.P2 = te2Var;
                te2Var.b = new TLRPC.TL_groupCall();
                te2 te2Var2 = xe5Var.P2;
                TLRPC.GroupCall groupCall = te2Var2.b;
                groupCall.participants_count = 0;
                groupCall.version = 1;
                groupCall.can_start_video = true;
                groupCall.can_change_join_muted = true;
                te2Var2.c = chat != null ? chat.id : 0L;
                groupCall.schedule_date = xe5Var.Y3;
                groupCall.flags |= 128;
                te2Var2.C = k5Var;
                te2Var2.y(inputPeer);
                te2 te2Var3 = xe5Var.P2;
                TLRPC.GroupCall groupCall2 = te2Var3.b;
                TLRPC.GroupCall groupCall3 = tL_updateGroupCall.call;
                groupCall2.access_hash = groupCall3.access_hash;
                groupCall2.id = groupCall3.id;
                te2Var3.f();
                df5 df5Var = xe5Var.d4;
                te2 te2Var4 = xe5Var.P2;
                df5Var.c = te2Var4;
                xe5Var.P3.setGroupCall(te2Var4);
                fh5 fh5Var = xe5Var.c4;
                te2 te2Var5 = xe5Var.P2;
                fh5Var.c = te2Var5;
                xe5Var.R1.H0(k5Var.a, te2Var5.h(false));
                li7 s1 = li7.s1(k5Var.a);
                te2 te2Var6 = xe5Var.P2;
                s1.i4(te2Var6.c, te2Var6);
                break;
            case 1:
                xe5 xe5Var2 = (xe5) this.b;
                HashSet hashSet = (HashSet) this.c;
                te2 te2Var7 = (te2) this.d;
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
                    if (te2Var7 != null) {
                        te2Var7.u(longValue);
                    }
                    arrayList2.add(li7.s1(xe5Var2.a).X1(l));
                    ArrayList<TLRPC.InputUser> arrayList5 = getrequirementstocontact.id;
                    li7 s12 = li7.s1(xe5Var2.a);
                    arrayList5.add(s12.q1(s12.X1(l)));
                }
                v15 v15Var = new v15((Object) xe5Var2, (Object) arrayList2, (Object) arrayList3, (Object) arrayList4, (Object) str, (byte) 6);
                if (djc.h(xe5Var2.a).p()) {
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
                vs5 vs5Var = ie5Var.d;
                if (vs5Var != null) {
                    vc5Var.L0 = vs5Var;
                    vc5Var.r1 = null;
                    vc5Var.s1 = null;
                    ie5Var.d = null;
                }
                if (tL_error == null) {
                    li7 s13 = li7.s1(k5Var2.a);
                    int i5 = k5Var2.a;
                    int i6 = k5Var2.a;
                    TLRPC.User X1 = s13.X1(Long.valueOf(djc.h(i5).e()));
                    if (X1 == null) {
                        X1 = djc.h(i6).f();
                        if (X1 != null) {
                            li7.s1(i6).j4(X1, false, false);
                        }
                    } else {
                        djc.h(i6).v(X1);
                    }
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize x = gf4.x(arrayList8, ru7.f2, false, null, false);
                    TLRPC.PhotoSize x2 = gf4.x(arrayList8, 800, false, null, false);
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
                        gf4.H(xe5Var3.a);
                        File L = gf4.L(x, null, true, true);
                        gf4.H(xe5Var3.a);
                        gf4.L(ie5Var.c, null, true, true).renameTo(L);
                        StringBuilder sb = new StringBuilder();
                        sb.append(ie5Var.c.volume_id);
                        sb.append("_");
                        String l2 = gp9.l(sb, ie5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        z = true;
                        us5.z().P(l2, gp9.l(sb2, x.location.local_id, "@50_50"), vs5.l(xe5Var3.a, 1, X1));
                    }
                    if (x2 != null && ie5Var.b != null) {
                        gf4.H(xe5Var3.a);
                        File L2 = gf4.L(x2, null, z, z);
                        gf4.H(xe5Var3.a);
                        gf4.L(ie5Var.b, null, z, z).renameTo(L2);
                    }
                    if (videoSize != null && str2 != null) {
                        gf4.H(xe5Var3.a);
                        new File(str2).renameTo(gf4.L(videoSize, "mp4", z, z));
                    }
                    li7.s1(i6).U0(X1.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(X1);
                    zk7.a0(i6).o1(arrayList9, null, false, true);
                    TLRPC.User X12 = li7.s1(i6).X1(Long.valueOf(ie5Var.e));
                    vs5 l3 = vs5.l(i6, 0, X12);
                    vs5 l4 = vs5.l(i6, 1, X12);
                    if (vs5.e(ie5Var.b) == null) {
                        l4 = vs5.e(ie5Var.c);
                    }
                    vc5Var.setCreateThumbFromParent(false);
                    vc5Var.H(null, l3, l4, true);
                    ie5Var.c = null;
                    ie5Var.b = null;
                    am.Y3(xe5Var3.F1);
                    ie5Var.a(1.0f);
                }
                ru7 f = ru7.f(k5Var2.a);
                int i7 = li7.w5;
                f.k(2, Integer.valueOf(li7.w5));
                ru7.f(k5Var2.a).k(49, new Object[0]);
                djc.h(k5Var2.a).u(true);
                break;
            case 4:
                ((ji5) this.b).e0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                break;
            case 5:
                yi5 yi5Var = (yi5) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                String str3 = (String) this.e;
                yi5Var.d = arrayList10;
                yi5Var.e = arrayList11;
                yi5Var.f();
                zi5 zi5Var = yi5Var.r;
                zi5Var.b.d.setVisibility(8);
                zi5Var.b.e.setText(jh6.a0(null, null, 2131752076, str3));
                zi5Var.b.e(false, true);
                break;
            case 6:
                ej5 ej5Var = (ej5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) this.e;
                gbb gbbVar = ej5Var.p1;
                vn6 vn6Var3 = ej5Var.Q1;
                vn6 vn6Var4 = ej5Var.R1;
                ArrayList arrayList12 = ej5Var.N1;
                if (tL_error2 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                    li7.s1(ej5Var.a).k4(tL_channels_channelParticipants.users, false);
                    li7.s1(ej5Var.a).d4(tL_channels_channelParticipants.chats, false);
                    long e = djc.h(ej5Var.a).e();
                    int i8 = 0;
                    while (true) {
                        if (i8 < tL_channels_channelParticipants.participants.size()) {
                            if (ca7.C1(tL_channels_channelParticipants.participants.get(i8).peer) == e) {
                                tL_channels_channelParticipants.participants.remove(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    ej5Var.K1--;
                    if (tL_channels_getParticipants.filter instanceof TLRPC.TL_channelParticipantsContacts) {
                        arrayList = ej5Var.O1;
                        vn6Var = vn6Var4;
                    } else {
                        vn6Var = vn6Var3;
                        arrayList = arrayList12;
                    }
                    arrayList.clear();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    int size = tL_channels_channelParticipants.participants.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i9);
                        vn6Var.k(ca7.C1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList12.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        long C1 = ca7.C1(((TLRPC.ChannelParticipant) arrayList12.get(i10)).peer);
                        boolean z3 = vn6Var4.f(C1) != null || ((vn6Var2 = ej5Var.U1) != null && vn6Var2.h(C1) >= 0);
                        TLRPC.User X13 = li7.s1(ej5Var.a).X1(Long.valueOf(C1));
                        if (X13 == null || !X13.bot) {
                            z2 = z3;
                            break;
                        }
                        z2 = true;
                        if (z2) {
                            arrayList12.remove(i10);
                            vn6Var3.l(C1);
                            i10--;
                            size2--;
                        }
                        i10++;
                    }
                    try {
                        if (ej5Var.M1.participants_count <= 200) {
                            Collections.sort(arrayList, new fh2(ej5Var, ConnectionsManager.getInstance(ej5Var.a).getCurrentTime(), b6));
                        }
                    } catch (Exception e2) {
                        lf4.g(e2, true);
                    }
                }
                if (ej5Var.K1 <= 0) {
                    ej5Var.S1 = false;
                    ej5Var.T1 = true;
                    if (ej5Var.g2 == 1) {
                        b = 1;
                    } else {
                        xe9 xe9Var = ej5Var.l1;
                        b = xe9Var != null ? xe9Var.b() - 1 : 0;
                    }
                    ej5Var.E0(b);
                    if (arrayList12.isEmpty()) {
                        ej5Var.X1 = true;
                        ej5Var.H0();
                    }
                }
                ej5Var.J0();
                xe9 xe9Var2 = ej5Var.l1;
                if (xe9Var2 != null) {
                    xe9Var2.f();
                    if (gbbVar != null && ej5Var.l1.b() == 0 && ej5Var.T1) {
                        gbbVar.e(false, true);
                        break;
                    }
                }
                break;
            case 7:
                ((us5) this.b).P((String) this.c, (String) this.d, (vs5) this.e);
                break;
            case 8:
                x16 x16Var = (x16) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = x16Var.j1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        "USER_ALREADY_PARTICIPANT".equals(tL_error3.text);
                        ck.c0(x16Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        break;
                    } else if (updates != null && !updates.chats.isEmpty()) {
                        TLRPC.Chat chat2 = updates.chats.get(0);
                        chat2.left = false;
                        chat2.kicked = false;
                        li7.s1(x16Var.a).k4(updates.users, false);
                        li7.s1(x16Var.a).d4(updates.chats, false);
                        long j = chat2.id;
                        boolean z4 = !ve2.V(chat2);
                        Bundle k = xz6.k(j, "chat_id");
                        li7 s14 = li7.s1(x16Var.a);
                        e eVar2 = x16Var.j1;
                        if (s14.C(k, eVar2, null, null)) {
                            eVar2.presentFragment(new w16(x16Var, k, z4, j), eVar2 instanceof hw1);
                            break;
                        }
                    }
                }
                break;
            case 9:
                ce ceVar = (ce) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                w8 w8Var = (w8) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                String str4 = LaunchActivity.D1;
                try {
                    ceVar.dismiss();
                } catch (Exception unused) {
                }
                if (!(tLObject4 instanceof TLRPC.TL_authorization)) {
                    am.f3(new ti5(w8Var, tL_error4, (byte) 25));
                    break;
                }
                break;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                b76 b76Var = (b76) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                String str5 = LaunchActivity.D1;
                try {
                    b76Var.run();
                } catch (Exception e3) {
                    lf4.g(e3, true);
                }
                if (tLObject5 instanceof TLRPC.TL_langPackLanguage) {
                    TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) tLObject5;
                    Pattern pattern = ck.a;
                    tL_langPackLanguage.lang_code = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                    tL_langPackLanguage.plural_code = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                    String str6 = tL_langPackLanguage.base_lang_code;
                    if (str6 != null) {
                        tL_langPackLanguage.base_lang_code = str6.replace('-', '_').toLowerCase();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    if (jh6.D0().B.c.equals(tL_langPackLanguage.lang_code)) {
                        alertDialog$Builder.a.S = jh6.M0(2131748784, null);
                        a0 = jh6.a0("LanguageSame", null, 2131748775, tL_langPackLanguage.name);
                        alertDialog$Builder.g(jh6.M0(2131747489, null), null);
                        alertDialog$Builder.h(jh6.M0(2131745639, null), new je(launchActivity, b6));
                    } else if (tL_langPackLanguage.strings_count == 0) {
                        alertDialog$Builder.a.S = jh6.M0(2131748772, null);
                        a0 = jh6.a0("LanguageUnknownCustomAlert", null, 2131748773, tL_langPackLanguage.name);
                        alertDialog$Builder.g(jh6.M0(2131747489, null), null);
                    } else {
                        alertDialog$Builder.a.S = jh6.M0(2131748774, null);
                        boolean z5 = tL_langPackLanguage.official;
                        String str7 = tL_langPackLanguage.name;
                        int i11 = tL_langPackLanguage.translated_count;
                        int i12 = tL_langPackLanguage.strings_count;
                        a0 = z5 ? jh6.a0("LanguageAlert", null, 2131748783, str7, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f))) : jh6.a0("LanguageCustomAlert", null, 2131748780, str7, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f)));
                        alertDialog$Builder.j(jh6.M0(2131752527, null), new o(tL_langPackLanguage, launchActivity, b5));
                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(am.V2(a0));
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
                        spannableStringBuilder.setSpan(new ri(tL_langPackLanguage.translations_url, alertDialog$Builder), indexOf, i - 1, 33);
                    }
                    TextView textView = new TextView(launchActivity);
                    textView.setText(spannableStringBuilder);
                    textView.setTextSize(1, 16.0f);
                    hxb.G(textView, jwb.k5, null);
                    hxb.C(textView, jwb.l5, null);
                    textView.setPadding(am.M(23.0f), 0, am.M(23.0f), 0);
                    textView.setMovementMethod(new wl((byte) 0));
                    hxb.X(textView, jwb.j5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.F0(alertDialog$Builder);
                    break;
                } else if (tL_error5 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error5.text)) {
                        launchActivity.F0(ck.K(launchActivity, null, jh6.M0(2131748771, null)));
                        break;
                    } else {
                        launchActivity.F0(ck.K(launchActivity, null, jh6.M0(2131751064, null) + "\n" + tL_error5.text));
                        break;
                    }
                }
                break;
            case 11:
                bb6 bb6Var = (bb6) this.b;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                bb6Var.E = false;
                bb6Var.M = tL_chatInviteExported.link;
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
                    bb6Var.e(tL_chatInviteExported.usage, tL_chatInviteExported.importers, true);
                    break;
                }
                break;
            case 12:
                wb6 wb6Var = (wb6) this.b;
                e eVar3 = (e) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.d;
                y23.e(eVar3.getContext(), wb6Var.b, userArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new t75(wb6Var, userArr, b2), eVar3.getResourceProvider(), wb6.d());
                break;
            case 13:
                ((tb6) this.b).A0((TLObject) this.c, (HashSet) this.d, (TLRPC.TL_error) this.e);
                break;
            case 14:
                dj6 dj6Var = (dj6) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                dj6Var.getMessagesController().k4(arrayList14, true);
                dj6Var.getMessagesController().d4(arrayList15, true);
                Utilities.d.b(new zi6(dj6Var, arrayList16, r15));
                break;
            case 15:
                r18 r18Var = (r18) this.b;
                View view = (View) this.c;
                EditText editText = (EditText) this.d;
                a00 a00Var = (a00) this.e;
                r18Var.a(0.0f);
                view.setTag(R.id.timeout_callback, null);
                if (editText != null) {
                    editText.post(new b76(editText, a00Var, b3));
                    break;
                }
                break;
            case 16:
                el6 el6Var = (el6) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = (TLRPC.TL_auth_recoverPassword) this.e;
                byte[] j1 = str8 != null ? am.j1(str8) : null;
                dl6 dl6Var = new dl6(el6Var, str8, str9, r15);
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = el6Var.s.new_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    if (str8 != null) {
                        tL_auth_recoverPassword.new_settings.new_password_hash = sz9.b(j1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                        if (tL_auth_recoverPassword.new_settings.new_password_hash == null) {
                            TLRPC.TL_error tL_error7 = new TLRPC.TL_error();
                            tL_error7.text = "ALGO_INVALID";
                            dl6Var.run(null, tL_error7);
                        }
                    }
                    i2 = ((e) el6Var.H).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_recoverPassword, dl6Var, 10);
                    break;
                } else {
                    TLRPC.TL_error tL_error8 = new TLRPC.TL_error();
                    tL_error8.text = "PASSWORD_HASH_INVALID";
                    dl6Var.run(null, tL_error8);
                    break;
                }
            case 17:
                sl6 sl6Var = (sl6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str10 = (String) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                nn6 nn6Var = sl6Var.E;
                nn6Var.z1(false, true);
                sl6Var.n = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str10);
                    bundle.putString("password", sl6Var.h);
                    nn6Var.L1(9, true, bundle, false);
                    break;
                } else if (tL_error9 != null && !tL_error9.text.startsWith("CODE_INVALID")) {
                    if (tL_error9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error9.text).intValue();
                        nn6Var.A1(jh6.M0(2131745726, null), jh6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? jh6.G(intValue, "Seconds", new Object[0]) : jh6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    } else {
                        nn6Var.A1(jh6.M0(2131745726, null), tL_error9.text);
                        break;
                    }
                } else {
                    sl6Var.n(true);
                    break;
                }
            case 18:
                qm6 qm6Var = (qm6) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                nn6 nn6Var2 = qm6Var.v0;
                qm6Var.g0 = false;
                if (tL_error10 == null) {
                    qm6Var.r0 = bundle2;
                    if (tLObject8 instanceof TLRPC.TL_auth_sentCode) {
                        TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject8;
                        qm6Var.s0 = tL_auth_sentCode;
                        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                            qm6Var.j0 = 17;
                        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                            qm6Var.j0 = 16;
                        }
                        nn6Var2.r1(bundle2, tL_auth_sentCode, true);
                    } else if (tLObject8 instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
                        TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) tLObject8;
                        bundle2.putString("product", tL_auth_sentCodePaymentRequired.store_product);
                        bundle2.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
                        bundle2.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
                        bundle2.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
                        bundle2.putString("currency", tL_auth_sentCodePaymentRequired.currency);
                        bundle2.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
                        bundle2.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
                        nn6Var2.L1(18, true, bundle2, true);
                    }
                } else {
                    String str11 = tL_error10.text;
                    if (str11 != null) {
                        if (str11.contains("PHONE_NUMBER_INVALID")) {
                            nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131748909, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                            nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131748913, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                            qm6Var.c(true);
                            nn6Var2.L1(0, true, null, true);
                            nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131751980, null));
                        } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                            nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131750641, null));
                        } else if (tL_error10.code != -1000) {
                            nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131751064, null) + "\n" + tL_error10.text);
                        }
                    }
                }
                qm6Var.x(false);
                break;
            case 19:
                ((wm6) this.b).n((String) this.c, (String) this.d, (String) this.e);
                break;
            case 20:
                wm6 wm6Var = (wm6) this.b;
                ow8 ow8Var = (ow8) this.c;
                fm3 fm3Var = (fm3) this.d;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                nn6 nn6Var3 = wm6Var.w;
                nn6Var3.e = true;
                mj0.h().c(ow8Var.c, new cx(fm3Var, b4));
                mj0.h().h = new um6(fm3Var, r15);
                mj0 h = mj0.h();
                Activity parentActivity = nn6Var3.getParentActivity();
                i3 = ((e) nn6Var3).currentAccount;
                k5 a = k5.a(i3);
                w27 w27Var = new w27((byte) 7, (boolean) r15);
                w27Var.T(ow8Var);
                h.k(parentActivity, a, tL_inputStorePaymentAuthCode, Collections.singletonList(w27Var.o()));
                break;
            case 21:
                mn6 mn6Var = (mn6) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                String str12 = (String) this.e;
                mn6Var.N = false;
                nn6 nn6Var4 = mn6Var.h0;
                nn6Var4.M1(false, true);
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject9;
                    if (TwoStepVerificationActivity.c0(password, true)) {
                        Bundle bundle3 = new Bundle();
                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                        password.serializeToStream(serializedData);
                        bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle3.putString("phoneFormated", str12);
                        nn6Var4.L1(6, true, bundle3, false);
                        break;
                    } else {
                        ck.u0(nn6Var4.getParentActivity(), jh6.M0(2131743394, "UpdateAppAlert"), true);
                        break;
                    }
                } else {
                    nn6Var4.A1(jh6.M0(2131745726, null), tL_error11.text);
                    break;
                }
            case 22:
                zr6 zr6Var = (zr6) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                boolean[] zArr2 = (boolean[]) this.e;
                zArr[0] = true;
                am.r(zr6Var.R);
                for (int i14 = 0; i14 < arrayList17.size(); i14++) {
                    ((TL_stories.StoryItem) arrayList17.get(i14)).pinned = zArr2[i14];
                }
                zr6Var.getMessagesController().O1().q0(zr6Var.e, arrayList17, false);
                break;
            case 23:
                try {
                    am.f3(new tb5((MediaController) this.b, (String) this.d, MediaController.getWaveform((String) this.c), (ca7) this.e, (byte) 24));
                    break;
                } catch (Exception e4) {
                    lf4.g(e4, true);
                    return;
                }
            case 24:
                MediaController mediaController = (MediaController) this.b;
                String str13 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                ca7 ca7Var = (ca7) this.e;
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                ca7 ca7Var2 = (ca7) mediaController.d0.remove(str13);
                if (ca7Var2 != null) {
                    int i15 = ca7Var2.K1;
                    if (bArr != null && ca7Var2.F0() != null) {
                        int i16 = 0;
                        while (true) {
                            if (i16 < ca7Var2.F0().attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = ca7Var2.F0().attributes.get(i16);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                    documentAttribute.waveform = bArr;
                                    documentAttribute.flags |= 4;
                                } else {
                                    i16++;
                                }
                            }
                        }
                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                        tL_messages_messages.messages.add(ca7Var2.k);
                        zk7.a0(i15).j1(-1, 0, ca7Var.r1 ? 1 : 0, ca7.B0(ca7Var2.k), 0L, tL_messages_messages, false);
                        ru7.f(i15).k(52, Long.valueOf(ca7.B0(ca7Var2.k)), ah4.t(ca7Var2));
                        break;
                    }
                }
                break;
            case 25:
                rx6 rx6Var = (rx6) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                ArrayList arrayList18 = rx6Var.H1;
                if (tL_error12 == null && (tLObject10 instanceof TLRPC.TL_messages_reactions)) {
                    TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject10;
                    arrayList18.clear();
                    arrayList18.addAll(tL_messages_reactions.reactions);
                    rx6.W1(sharedPreferences, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                    rx6Var.getNotificationCenter().k(ru7.k3, 0L);
                }
                rx6Var.K1 = false;
                break;
            case 26:
                ((rx6) this.b).d1(5, true, false, false, new qd((boolean[]) this.c, (ArrayList[]) this.d, (lw6) this.e, (byte) 27));
                break;
            case 27:
                rx6 rx6Var2 = (rx6) this.b;
                String[] strArr = (String[]) this.c;
                ox6 ox6Var = (ox6) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                for (String str14 : strArr) {
                    if (rx6Var2.C1.get(str14) != null) {
                        break;
                    }
                }
                ox6Var.h(null, arrayList19);
                break;
            case 28:
                a();
                break;
            default:
                e37 e37Var = (e37) this.b;
                gl9 gl9Var = (gl9) this.c;
                try {
                    gl9Var.m(e37Var.b((d27) this.d, (cp6) this.e));
                    break;
                } catch (RuntimeException e5) {
                    gl9Var.l(e5);
                }
        }
    }
}
