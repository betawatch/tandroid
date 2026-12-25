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
import org.telegram.tlgen.TLMethod_auth_recoverPassword;
import org.telegram.tlgen.TLMethod_channels_getParticipants;
import org.telegram.tlgen.TLMethod_messages_importChatInvite;
import org.telegram.tlgen.TLMethod_users_getRequirementsToContact;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ti5(fj6 fj6Var, TLObject tLObject, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 12;
        this.b = fj6Var;
        this.d = tLObject;
        this.c = hashSet;
        this.e = tL_error;
    }

    private final void a() {
        String str = (String) this.e;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.c;
        hha hhaVar = (hha) this.d;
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
        hhaVar.a(arrayList3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:297:0x08c6, code lost:
    
        if (lvc.z(r11) != false) goto L253;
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
        jv6 jv6Var;
        ArrayList arrayList;
        boolean z;
        jv6 jv6Var2;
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
                ul5 ul5Var = (ul5) this.b;
                HashSet hashSet = (HashSet) this.c;
                dh2 dh2Var = (dh2) this.d;
                String str = (String) this.e;
                ul5Var.getClass();
                TLMethod_users_getRequirementsToContact tLMethod_users_getRequirementsToContact = new TLMethod_users_getRequirementsToContact();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    long longValue = l.longValue();
                    if (dh2Var != null) {
                        dh2Var.u(longValue);
                    }
                    arrayList2.add(cq7.w1(ul5Var.a).b2(l));
                    ArrayList<TLRPC.InputUser> arrayList5 = tLMethod_users_getRequirementsToContact.id;
                    cq7 w1 = cq7.w1(ul5Var.a);
                    arrayList5.add(w1.u1(w1.b2(l)));
                }
                m75 m75Var = new m75((Object) ul5Var, (Object) arrayList2, (Object) arrayList3, (Object) arrayList4, (Object) str, (byte) 7);
                if (yuc.h(ul5Var.a).p()) {
                    m75Var.run();
                    break;
                } else {
                    ConnectionsManager.getInstance(ul5Var.a).sendRequest(tLMethod_users_getRequirementsToContact, new vi5(arrayList2, arrayList3, m75Var, (byte) 0));
                    break;
                }
            case 1:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                m75 m75Var2 = (m75) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i4 = 0; i4 < Math.min(arrayList6.size(), vector.objects.size()); i4++) {
                        if (vector.objects.get(i4) instanceof TL_account.requirementToContactPremium) {
                            arrayList7.add(Long.valueOf(((TLRPC.User) arrayList6.get(i4)).id));
                        }
                    }
                }
                m75Var2.run();
                break;
            case 2:
                fl5 fl5Var = (fl5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                ul5 ul5Var2 = fl5Var.f;
                k5 k5Var = ul5Var2.m1;
                rj5 rj5Var = ul5Var2.k1;
                tz5 tz5Var = fl5Var.d;
                if (tz5Var != null) {
                    rj5Var.O0 = tz5Var;
                    rj5Var.u1 = null;
                    rj5Var.v1 = null;
                    fl5Var.d = null;
                }
                if (tL_error == null) {
                    cq7 w12 = cq7.w1(k5Var.a);
                    int i5 = k5Var.a;
                    int i6 = k5Var.a;
                    TLRPC.User b22 = w12.b2(Long.valueOf(yuc.h(i5).e()));
                    if (b22 == null) {
                        b22 = yuc.h(i6).f();
                        if (b22 != null) {
                            cq7.w1(i6).o4(b22, false, false);
                        }
                    } else {
                        yuc.h(i6).v(b22);
                    }
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize y = mk4.y(arrayList8, v28.f2, false, null, false);
                    TLRPC.PhotoSize y2 = mk4.y(arrayList8, 800, false, null, false);
                    TLRPC.VideoSize videoSize = tL_photos_photo.photo.video_sizes.isEmpty() ? null : tL_photos_photo.photo.video_sizes.get(0);
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    b22.photo = tL_userProfilePhoto;
                    TLRPC.VideoSize videoSize2 = videoSize;
                    tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                    if (y != null) {
                        tL_userProfilePhoto.photo_small = y.location;
                    }
                    if (y2 != null) {
                        tL_userProfilePhoto.photo_big = y2.location;
                    }
                    if (y != null && fl5Var.c != null) {
                        mk4.I(ul5Var2.a);
                        File M = mk4.M(y, null, true, true);
                        mk4.I(ul5Var2.a);
                        mk4.M(fl5Var.c, null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fl5Var.c.volume_id);
                        sb.append("_");
                        String j = bxb.j(sb, fl5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        z2 = true;
                        sz5.z().P(j, bxb.j(sb2, y.location.local_id, "@50_50"), tz5.l(ul5Var2.a, 1, b22));
                    }
                    if (y2 != null && fl5Var.b != null) {
                        mk4.I(ul5Var2.a);
                        File M2 = mk4.M(y2, null, z2, z2);
                        mk4.I(ul5Var2.a);
                        mk4.M(fl5Var.b, null, z2, z2).renameTo(M2);
                    }
                    if (videoSize2 != null && str2 != null) {
                        mk4.I(ul5Var2.a);
                        new File(str2).renameTo(mk4.M(videoSize2, "mp4", z2, z2));
                    }
                    cq7.w1(i6).W0(b22.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(b22);
                    qs7.a0(i6).q1(arrayList9, null, false, true);
                    TLRPC.User b23 = cq7.w1(i6).b2(Long.valueOf(fl5Var.e));
                    tz5 l2 = tz5.l(i6, 0, b23);
                    tz5 l3 = tz5.l(i6, 1, b23);
                    if (tz5.e(fl5Var.b) == null) {
                        l3 = tz5.e(fl5Var.c);
                    }
                    rj5Var.setCreateThumbFromParent(false);
                    rj5Var.H(null, l2, l3, true);
                    fl5Var.c = null;
                    fl5Var.b = null;
                    cn.Z3(ul5Var2.I1);
                    fl5Var.a(1.0f);
                }
                v28 f = v28.f(k5Var.a);
                int i7 = cq7.A5;
                f.k(2, Integer.valueOf(cq7.A5));
                v28.f(k5Var.a).k(49, new Object[0]);
                yuc.h(k5Var.a).u(true);
                break;
            case 3:
                ((fp5) this.b).k0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                break;
            case 4:
                tp5 tp5Var = (tp5) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                String str3 = (String) this.e;
                tp5Var.d = arrayList10;
                tp5Var.e = arrayList11;
                tp5Var.f();
                up5 up5Var = tp5Var.r;
                up5Var.b.d.setVisibility(8);
                up5Var.b.e.setText(uo6.a0(null, null, 2131752040, str3));
                up5Var.b.e(false, true);
                break;
            case 5:
                zp5 zp5Var = (zp5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLMethod_channels_getParticipants tLMethod_channels_getParticipants = (TLMethod_channels_getParticipants) this.e;
                plb plbVar = zp5Var.s1;
                jv6 jv6Var3 = zp5Var.T1;
                jv6 jv6Var4 = zp5Var.U1;
                ArrayList arrayList12 = zp5Var.Q1;
                if (tL_error2 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                    cq7.w1(zp5Var.a).p4(tL_channels_channelParticipants.users, false);
                    cq7.w1(zp5Var.a).i4(tL_channels_channelParticipants.chats, false);
                    long e = yuc.h(zp5Var.a).e();
                    int i8 = 0;
                    while (true) {
                        if (i8 < tL_channels_channelParticipants.participants.size()) {
                            if (qh7.F1(tL_channels_channelParticipants.participants.get(i8).peer) == e) {
                                tL_channels_channelParticipants.participants.remove(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    zp5Var.N1--;
                    if (tLMethod_channels_getParticipants.filter instanceof TLRPC.TL_channelParticipantsContacts) {
                        arrayList = zp5Var.R1;
                        jv6Var = jv6Var4;
                    } else {
                        jv6Var = jv6Var3;
                        arrayList = arrayList12;
                    }
                    arrayList.clear();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    int size = tL_channels_channelParticipants.participants.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i9);
                        jv6Var.k(qh7.F1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList12.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        long F1 = qh7.F1(((TLRPC.ChannelParticipant) arrayList12.get(i10)).peer);
                        boolean z3 = jv6Var4.f(F1) != null || ((jv6Var2 = zp5Var.X1) != null && jv6Var2.h(F1) >= 0);
                        TLRPC.User b24 = cq7.w1(zp5Var.a).b2(Long.valueOf(F1));
                        if (b24 == null || !b24.bot) {
                            z = z3;
                            break;
                        }
                        z = true;
                        if (z) {
                            arrayList12.remove(i10);
                            jv6Var3.l(F1);
                            i10--;
                            size2--;
                        }
                        i10++;
                    }
                    try {
                        if (zp5Var.P1.participants_count <= 200) {
                            Collections.sort(arrayList, new uj2(zp5Var, ConnectionsManager.getInstance(zp5Var.a).getCurrentTime(), true ? (byte) 1 : (byte) 0));
                        }
                    } catch (Exception e2) {
                        rk4.g(e2, true);
                    }
                }
                if (zp5Var.N1 <= 0) {
                    zp5Var.V1 = false;
                    zp5Var.W1 = true;
                    if (zp5Var.j2 == 1) {
                        b = 1;
                    } else {
                        tn9 tn9Var = zp5Var.o1;
                        b = tn9Var != null ? tn9Var.b() - 1 : 0;
                    }
                    zp5Var.F0(b);
                    if (arrayList12.isEmpty()) {
                        zp5Var.a2 = true;
                        zp5Var.I0();
                    }
                }
                zp5Var.K0();
                tn9 tn9Var2 = zp5Var.o1;
                if (tn9Var2 != null) {
                    tn9Var2.f();
                    if (plbVar != null && zp5Var.o1.b() == 0 && zp5Var.W1) {
                        plbVar.e(false, true);
                        break;
                    }
                }
                break;
            case 6:
                ((sz5) this.b).P((String) this.e, (String) this.c, (tz5) this.d);
                break;
            case 7:
                i96 i96Var = (i96) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = (TLMethod_messages_importChatInvite) this.e;
                e eVar = i96Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        "USER_ALREADY_PARTICIPANT".equals(tL_error3.text);
                        el.c0(i96Var.a, tL_error3, eVar, tLMethod_messages_importChatInvite, new Object[0]);
                        break;
                    } else if (updates != null && !updates.chats.isEmpty()) {
                        TLRPC.Chat chat = updates.chats.get(0);
                        chat.left = false;
                        chat.kicked = false;
                        cq7.w1(i96Var.a).p4(updates.users, false);
                        cq7.w1(i96Var.a).i4(updates.chats, false);
                        long j2 = chat.id;
                        boolean z4 = !fh2.V(chat);
                        Bundle j3 = jz6.j(j2, "chat_id");
                        cq7 w13 = cq7.w1(i96Var.a);
                        e eVar2 = i96Var.m1;
                        if (w13.C(j3, eVar2, null, null)) {
                            eVar2.presentFragment(new h96(i96Var, j3, z4, j2), eVar2 instanceof wx1);
                            break;
                        }
                    }
                }
                break;
            case 8:
                ef efVar = (ef) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                x8 x8Var = (x8) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                String str4 = LaunchActivity.I1;
                try {
                    efVar.dismiss();
                } catch (Exception unused) {
                }
                if (!(tLObject4 instanceof TLRPC.TL_authorization)) {
                    cn.g3(new mc6(x8Var, tL_error4, b2));
                    break;
                }
                break;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                mc6 mc6Var = (mc6) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                String str5 = LaunchActivity.I1;
                try {
                    mc6Var.run();
                } catch (Exception e3) {
                    rk4.g(e3, true);
                }
                if (tLObject5 instanceof TLRPC.TL_langPackLanguage) {
                    TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) tLObject5;
                    Pattern pattern = el.a;
                    tL_langPackLanguage.lang_code = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                    tL_langPackLanguage.plural_code = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                    String str6 = tL_langPackLanguage.base_lang_code;
                    if (str6 != null) {
                        tL_langPackLanguage.base_lang_code = str6.replace('-', '_').toLowerCase();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    if (uo6.D0().B.c.equals(tL_langPackLanguage.lang_code)) {
                        alertDialog$Builder.a.V = uo6.M0(2131748696, null);
                        a0 = uo6.a0("LanguageSame", null, 2131748687, tL_langPackLanguage.name);
                        alertDialog$Builder.g(uo6.M0(2131747396, null), null);
                        alertDialog$Builder.h(uo6.M0(2131745545, null), new mf(launchActivity, true ? (byte) 1 : (byte) 0));
                    } else if (tL_langPackLanguage.strings_count == 0) {
                        alertDialog$Builder.a.V = uo6.M0(2131748684, null);
                        a0 = uo6.a0("LanguageUnknownCustomAlert", null, 2131748685, tL_langPackLanguage.name);
                        alertDialog$Builder.g(uo6.M0(2131747396, null), null);
                    } else {
                        alertDialog$Builder.a.V = uo6.M0(2131748686, null);
                        boolean z5 = tL_langPackLanguage.official;
                        String str7 = tL_langPackLanguage.name;
                        int i11 = tL_langPackLanguage.translated_count;
                        int i12 = tL_langPackLanguage.strings_count;
                        a0 = z5 ? uo6.a0("LanguageAlert", null, 2131748695, str7, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f))) : uo6.a0("LanguageCustomAlert", null, 2131748692, str7, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f)));
                        alertDialog$Builder.j(uo6.M0(2131752495, null), new n(tL_langPackLanguage, launchActivity, b5));
                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cn.W2(a0));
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
                        spannableStringBuilder.setSpan(new tj(tL_langPackLanguage.translations_url, alertDialog$Builder), indexOf, i - 1, 33);
                    }
                    TextView textView = new TextView(launchActivity);
                    textView.setText(spannableStringBuilder);
                    textView.setTextSize(1, 16.0f);
                    f8c.G(textView, d7c.e5, null);
                    f8c.C(textView, d7c.f5, null);
                    textView.setPadding(cn.M(23.0f), 0, cn.M(23.0f), 0);
                    textView.setMovementMethod(new ym((byte) 0));
                    f8c.X(textView, d7c.d5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.G0(alertDialog$Builder);
                    break;
                } else if (tL_error5 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error5.text)) {
                        launchActivity.G0(el.K(launchActivity, null, uo6.M0(2131748683, null)));
                        break;
                    } else {
                        launchActivity.G0(el.K(launchActivity, null, uo6.M0(2131751028, null) + "\n" + tL_error5.text));
                        break;
                    }
                }
                break;
            case 10:
                ni6 ni6Var = (ni6) this.b;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                ni6Var.H = false;
                ni6Var.P = tL_chatInviteExported.link;
                if (tL_error6 == null) {
                    TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject6;
                    ArrayList<TLRPC.User> arrayList13 = tL_chatInviteExported.importers;
                    if (arrayList13 == null) {
                        arrayList13 = new ArrayList<>(3);
                        tL_chatInviteExported.importers = arrayList13;
                    }
                    arrayList13.clear();
                    while (r13 < tL_messages_chatInviteImporters.users.size()) {
                        tL_chatInviteExported.importers.addAll(tL_messages_chatInviteImporters.users);
                        r13++;
                    }
                    ni6Var.e(tL_chatInviteExported.usage, tL_chatInviteExported.importers, true);
                    break;
                }
                break;
            case 11:
                ij6 ij6Var = (ij6) this.b;
                e eVar3 = (e) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.d;
                q53.e(eVar3.getContext(), ij6Var.b, userArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new fe5(ij6Var, userArr, b4), eVar3.getResourceProvider(), ij6.d());
                break;
            case 12:
                ((fj6) this.b).H0((TLObject) this.d, (HashSet) this.c, (TLRPC.TL_error) this.e);
                break;
            case 13:
                pq6 pq6Var = (pq6) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                pq6Var.getMessagesController().p4(arrayList14, true);
                pq6Var.getMessagesController().i4(arrayList15, true);
                Utilities.d.b(new lq6(pq6Var, arrayList16, r13));
                break;
            case 14:
                da8 da8Var = (da8) this.b;
                View view = (View) this.c;
                EditText editText = (EditText) this.d;
                h10 h10Var = (h10) this.e;
                da8Var.a(0.0f);
                view.setTag(R.id.timeout_callback, null);
                if (editText != null) {
                    editText.post(new mc6(editText, h10Var, (byte) 25));
                    break;
                }
                break;
            case 15:
                ss6 ss6Var = (ss6) this.b;
                String str8 = (String) this.e;
                String str9 = (String) this.c;
                TLMethod_auth_recoverPassword tLMethod_auth_recoverPassword = (TLMethod_auth_recoverPassword) this.d;
                byte[] k1 = str8 != null ? cn.k1(str8) : null;
                rs6 rs6Var = new rs6(ss6Var, str8, str9, r13);
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = ss6Var.s.new_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    if (str8 != null) {
                        tLMethod_auth_recoverPassword.new_settings.new_password_hash = e9a.b(k1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                        if (tLMethod_auth_recoverPassword.new_settings.new_password_hash == null) {
                            TLRPC.TL_error tL_error7 = new TLRPC.TL_error();
                            tL_error7.text = "ALGO_INVALID";
                            rs6Var.run(null, tL_error7);
                        }
                    }
                    i2 = ((e) ss6Var.K).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_auth_recoverPassword, rs6Var, 10);
                    break;
                } else {
                    TLRPC.TL_error tL_error8 = new TLRPC.TL_error();
                    tL_error8.text = "PASSWORD_HASH_INVALID";
                    rs6Var.run(null, tL_error8);
                    break;
                }
            case 16:
                ft6 ft6Var = (ft6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str10 = (String) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.d;
                bv6 bv6Var = ft6Var.H;
                bv6Var.O1(false, true);
                ft6Var.n = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str10);
                    bundle.putString("password", ft6Var.h);
                    bv6Var.a2(9, true, bundle, false);
                    break;
                } else if (tL_error9 != null && !tL_error9.text.startsWith("CODE_INVALID")) {
                    if (tL_error9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error9.text).intValue();
                        bv6Var.P1(uo6.M0(2131745632, null), uo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? uo6.G(intValue, "Seconds", new Object[0]) : uo6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    } else {
                        bv6Var.P1(uo6.M0(2131745632, null), tL_error9.text);
                        break;
                    }
                } else {
                    ft6Var.n(true);
                    break;
                }
                break;
            case 17:
                fu6 fu6Var = (fu6) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                bv6 bv6Var2 = fu6Var.y0;
                fu6Var.j0 = false;
                if (tL_error10 == null) {
                    fu6Var.u0 = bundle2;
                    if (tLObject8 instanceof TLRPC.TL_auth_sentCode) {
                        TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject8;
                        fu6Var.v0 = tL_auth_sentCode;
                        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                            fu6Var.m0 = 17;
                        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                            fu6Var.m0 = 16;
                        }
                        bv6Var2.F1(bundle2, tL_auth_sentCode, true);
                    } else if (tLObject8 instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
                        TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) tLObject8;
                        bundle2.putString("product", tL_auth_sentCodePaymentRequired.store_product);
                        bundle2.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
                        bundle2.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
                        bundle2.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
                        bundle2.putString("currency", tL_auth_sentCodePaymentRequired.currency);
                        bundle2.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
                        bundle2.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
                        bv6Var2.a2(18, true, bundle2, true);
                    }
                } else {
                    String str11 = tL_error10.text;
                    if (str11 != null) {
                        if (str11.contains("PHONE_NUMBER_INVALID")) {
                            bv6Var2.P1(uo6.M0(2131745632, null), uo6.M0(2131748821, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                            bv6Var2.P1(uo6.M0(2131745632, null), uo6.M0(2131748825, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                            fu6Var.c(true);
                            bv6Var2.a2(0, true, null, true);
                            bv6Var2.P1(uo6.M0(2131745632, null), uo6.M0(2131751944, null));
                        } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                            bv6Var2.P1(uo6.M0(2131745632, null), uo6.M0(2131750605, null));
                        } else if (tL_error10.code != -1000) {
                            bv6Var2.P1(uo6.M0(2131745632, null), uo6.M0(2131751028, null) + "\n" + tL_error10.text);
                        }
                    }
                }
                fu6Var.y(false);
                break;
            case 18:
                ((ku6) this.b).n((String) this.e, (String) this.c, (String) this.d);
                break;
            case 19:
                ku6 ku6Var = (ku6) this.b;
                c59 c59Var = (c59) this.c;
                jq3 jq3Var = (jq3) this.d;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                bv6 bv6Var3 = ku6Var.w;
                bv6Var3.e = true;
                yk0.h().c(c59Var.c, new gy(jq3Var, b4));
                yk0.h().h = new ju6(jq3Var, r13);
                yk0 h = yk0.h();
                Activity parentActivity = bv6Var3.getParentActivity();
                i3 = ((e) bv6Var3).currentAccount;
                k5 a = k5.a(i3);
                zl2 zl2Var = new zl2(b3, (boolean) r13);
                zl2Var.c0(c59Var);
                h.k(parentActivity, a, tL_inputStorePaymentAuthCode, Collections.singletonList(zl2Var.C()));
                break;
            case 20:
                av6 av6Var = (av6) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                String str12 = (String) this.e;
                av6Var.Q = false;
                bv6 bv6Var4 = av6Var.m0;
                bv6Var4.b2(false, true);
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject9;
                    if (TwoStepVerificationActivity.i0(password, true)) {
                        Bundle bundle3 = new Bundle();
                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                        password.serializeToStream(serializedData);
                        bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle3.putString("phoneFormated", str12);
                        bv6Var4.a2(6, true, bundle3, false);
                        break;
                    } else {
                        el.u0(bv6Var4.getParentActivity(), uo6.M0(2131743269, "UpdateAppAlert"), true);
                        break;
                    }
                } else {
                    bv6Var4.P1(uo6.M0(2131745632, null), tL_error11.text);
                    break;
                }
            case 21:
                qz6 qz6Var = (qz6) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                boolean[] zArr2 = (boolean[]) this.e;
                zArr[0] = true;
                cn.r(qz6Var.U);
                for (int i14 = 0; i14 < arrayList17.size(); i14++) {
                    ((TL_stories.StoryItem) arrayList17.get(i14)).pinned = zArr2[i14];
                }
                qz6Var.getMessagesController().S1().q0(qz6Var.e, arrayList17, false);
                break;
            case 22:
                try {
                    cn.g3(new ti5(this.b, (String) this.c, (Serializable) MediaController.getWaveform((String) this.e), this.d, (byte) 23));
                    break;
                } catch (Exception e4) {
                    rk4.g(e4, true);
                    return;
                }
            case 23:
                MediaController mediaController = (MediaController) this.b;
                String str13 = (String) this.e;
                byte[] bArr = (byte[]) this.c;
                qh7 qh7Var = (qh7) this.d;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                qh7 qh7Var2 = (qh7) mediaController.g0.remove(str13);
                if (qh7Var2 != null) {
                    int i15 = qh7Var2.K1;
                    if (bArr != null && qh7Var2.I0() != null) {
                        int i16 = 0;
                        while (true) {
                            if (i16 < qh7Var2.I0().attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = qh7Var2.I0().attributes.get(i16);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                    documentAttribute.waveform = bArr;
                                    documentAttribute.flags |= 4;
                                } else {
                                    i16++;
                                }
                            }
                        }
                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                        tL_messages_messages.messages.add(qh7Var2.k);
                        qs7.a0(i15).l1(-1, 0, qh7Var.r1 ? 1 : 0, qh7.E0(qh7Var2.k), 0L, tL_messages_messages, false);
                        v28.f(i15).k(52, Long.valueOf(qh7.E0(qh7Var2.k)), jz6.s(qh7Var2));
                        break;
                    }
                }
                break;
            case 24:
                boolean[] zArr3 = (boolean[]) this.b;
                ef efVar2 = (ef) this.c;
                Uri uri = (Uri) this.d;
                go1 go1Var = (go1) this.e;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                zArr3[0] = true;
                try {
                    if (efVar2.isShowing()) {
                        efVar2.dismiss();
                    }
                } catch (Exception e5) {
                    rk4.g(e5, true);
                }
                if (uri != null) {
                    go1Var.a(uri);
                    break;
                }
                break;
            case 25:
                i57 i57Var = (i57) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                ArrayList arrayList18 = i57Var.K1;
                if (tL_error12 == null && (tLObject10 instanceof TLRPC.TL_messages_reactions)) {
                    TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject10;
                    arrayList18.clear();
                    arrayList18.addAll(tL_messages_reactions.reactions);
                    i57.X1(sharedPreferences, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                    i57Var.getNotificationCenter().k(v28.n3, 0L);
                }
                i57Var.N1 = false;
                break;
            case 26:
                ((i57) this.b).e1(5, true, false, false, new se((boolean[]) this.c, (ArrayList[]) this.d, (z37) this.e, (byte) 27));
                break;
            case 27:
                i57 i57Var2 = (i57) this.b;
                String[] strArr = (String[]) this.c;
                f57 f57Var = (f57) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                for (String str14 : strArr) {
                    if (i57Var2.F1.get(str14) != null) {
                        break;
                    }
                }
                f57Var.c(null, arrayList19);
                break;
            case 28:
                a();
                break;
            default:
                ta7 ta7Var = (ta7) this.b;
                eu9 eu9Var = (eu9) this.c;
                try {
                    eu9Var.m(ta7Var.b((s97) this.d, (gs6) this.e));
                    break;
                } catch (RuntimeException e6) {
                    eu9Var.l(e6);
                }
        }
    }

    public /* synthetic */ ti5(ft6 ft6Var, TLObject tLObject, String str, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = ft6Var;
        this.c = tLObject;
        this.e = str;
        this.d = tL_error;
    }

    public /* synthetic */ ti5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ ti5(Object obj, String str, Serializable serializable, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.e = str;
        this.c = serializable;
        this.d = obj2;
    }

    public /* synthetic */ ti5(String str, ArrayList arrayList, ArrayList arrayList2, hha hhaVar) {
        this.a = (byte) 28;
        this.e = str;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = hhaVar;
    }
}
