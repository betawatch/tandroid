// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ d75(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        i2a i2aVar = (i2a) this.e;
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
        i2aVar.a(arrayList3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:285:0x08a1, code lost:
    
        if (cec.z(r11) != false) goto L243;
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
        ej6 ej6Var;
        ArrayList arrayList;
        boolean z;
        ej6 ej6Var2;
        String a0;
        int i;
        int i2;
        int i3;
        byte b2 = 10;
        byte b3 = 6;
        byte b4 = 2;
        boolean z2 = true;
        z2 = true;
        ?? r14 = 0;
        switch (this.a) {
            case 0:
                ha5 ha5Var = (ha5) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                TL_update.TL_updateGroupCall tL_updateGroupCall = (TL_update.TL_updateGroupCall) this.e;
                k5 k5Var = ha5Var.n1;
                dd2 dd2Var = new dd2();
                ha5Var.T2 = dd2Var;
                dd2Var.b = new TLRPC.TL_groupCall();
                dd2 dd2Var2 = ha5Var.T2;
                TLRPC.GroupCall groupCall = dd2Var2.b;
                groupCall.participants_count = 0;
                groupCall.version = 1;
                groupCall.can_start_video = true;
                groupCall.can_change_join_muted = true;
                dd2Var2.c = chat != null ? chat.id : 0L;
                groupCall.schedule_date = ha5Var.c4;
                groupCall.flags |= 128;
                dd2Var2.C = k5Var;
                dd2Var2.y(inputPeer);
                dd2 dd2Var3 = ha5Var.T2;
                TLRPC.GroupCall groupCall2 = dd2Var3.b;
                TLRPC.GroupCall groupCall3 = tL_updateGroupCall.call;
                groupCall2.access_hash = groupCall3.access_hash;
                groupCall2.id = groupCall3.id;
                dd2Var3.f();
                na5 na5Var = ha5Var.h4;
                dd2 dd2Var4 = ha5Var.T2;
                na5Var.c = dd2Var4;
                ha5Var.T3.setGroupCall(dd2Var4);
                qc5 qc5Var = ha5Var.g4;
                dd2 dd2Var5 = ha5Var.T2;
                qc5Var.c = dd2Var5;
                ha5Var.V1.G0(k5Var.a, dd2Var5.h(false));
                ce7 s1 = ce7.s1(k5Var.a);
                dd2 dd2Var6 = ha5Var.T2;
                s1.h4(dd2Var6.c, dd2Var6);
                break;
            case 1:
                ha5 ha5Var2 = (ha5) this.b;
                HashSet hashSet = (HashSet) this.c;
                dd2 dd2Var7 = (dd2) this.d;
                String str = (String) this.e;
                ha5Var2.getClass();
                TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    long longValue = l.longValue();
                    if (dd2Var7 != null) {
                        dd2Var7.u(longValue);
                    }
                    arrayList2.add(ce7.s1(ha5Var2.a).X1(l));
                    ArrayList<TLRPC.InputUser> arrayList5 = getrequirementstocontact.id;
                    ce7 s12 = ce7.s1(ha5Var2.a);
                    arrayList5.add(s12.q1(s12.X1(l)));
                }
                qx4 qx4Var = new qx4((Object) ha5Var2, (Object) arrayList2, (Object) arrayList3, (Object) arrayList4, (Object) str, (byte) 6);
                if (pdc.h(ha5Var2.a).p()) {
                    qx4Var.run();
                    break;
                } else {
                    ConnectionsManager.getInstance(ha5Var2.a).sendRequest(getrequirementstocontact, new j75(arrayList2, arrayList3, qx4Var, (byte) 0));
                    break;
                }
            case 2:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                qx4 qx4Var2 = (qx4) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i4 = 0; i4 < Math.min(arrayList6.size(), vector.objects.size()); i4++) {
                        if (vector.objects.get(i4) instanceof TL_account.requirementToContactPremium) {
                            arrayList7.add(Long.valueOf(((TLRPC.User) arrayList6.get(i4)).id));
                        }
                    }
                }
                qx4Var2.run();
                break;
            case 3:
                s95 s95Var = (s95) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                ha5 ha5Var3 = s95Var.f;
                k5 k5Var2 = ha5Var3.n1;
                f85 f85Var = ha5Var3.l1;
                io5 io5Var = s95Var.d;
                if (io5Var != null) {
                    f85Var.L0 = io5Var;
                    f85Var.r1 = null;
                    f85Var.s1 = null;
                    s95Var.d = null;
                }
                if (tL_error == null) {
                    ce7 s13 = ce7.s1(k5Var2.a);
                    int i5 = k5Var2.a;
                    int i6 = k5Var2.a;
                    TLRPC.User X1 = s13.X1(Long.valueOf(pdc.h(i5).e()));
                    if (X1 == null) {
                        X1 = pdc.h(i6).f();
                        if (X1 != null) {
                            ce7.s1(i6).i4(X1, false, false);
                        }
                    } else {
                        pdc.h(i6).v(X1);
                    }
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize x = tc4.x(arrayList8, ep7.f2, false, null, false);
                    TLRPC.PhotoSize x2 = tc4.x(arrayList8, 800, false, null, false);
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
                    if (x != null && s95Var.c != null) {
                        tc4.H(ha5Var3.a);
                        File K = tc4.K(x, null, true, true);
                        tc4.H(ha5Var3.a);
                        tc4.K(s95Var.c, null, true, true).renameTo(K);
                        StringBuilder sb = new StringBuilder();
                        sb.append(s95Var.c.volume_id);
                        sb.append("_");
                        String l2 = ck9.l(sb, s95Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        z2 = true;
                        ho5.z().O(l2, ck9.l(sb2, x.location.local_id, "@50_50"), io5.l(ha5Var3.a, 1, X1));
                    }
                    if (x2 != null && s95Var.b != null) {
                        tc4.H(ha5Var3.a);
                        File K2 = tc4.K(x2, null, z2, z2);
                        tc4.H(ha5Var3.a);
                        tc4.K(s95Var.b, null, z2, z2).renameTo(K2);
                    }
                    if (videoSize != null && str2 != null) {
                        tc4.H(ha5Var3.a);
                        new File(str2).renameTo(tc4.K(videoSize, "mp4", z2, z2));
                    }
                    ce7.s1(i6).U0(X1.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(X1);
                    rg7.a0(i6).n1(arrayList9, null, false, true);
                    TLRPC.User X12 = ce7.s1(i6).X1(Long.valueOf(s95Var.e));
                    io5 l3 = io5.l(i6, 0, X12);
                    io5 l4 = io5.l(i6, 1, X12);
                    if (io5.e(s95Var.b) == null) {
                        l4 = io5.e(s95Var.c);
                    }
                    f85Var.setCreateThumbFromParent(false);
                    f85Var.H(null, l3, l4, true);
                    s95Var.c = null;
                    s95Var.b = null;
                    gl.W3(ha5Var3.J1);
                    s95Var.a(1.0f);
                }
                ep7 f = ep7.f(k5Var2.a);
                int i7 = ce7.s5;
                f.k(2, Integer.valueOf(ce7.s5));
                ep7.f(k5Var2.a).k(47, new Object[0]);
                pdc.h(k5Var2.a).u(true);
                break;
            case 4:
                ((vd5) this.b).b0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                break;
            case 5:
                ke5 ke5Var = (ke5) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                String str3 = (String) this.e;
                ke5Var.d = arrayList10;
                ke5Var.e = arrayList11;
                ke5Var.f();
                le5 le5Var = ke5Var.r;
                le5Var.b.d.setVisibility(8);
                le5Var.b.e.setText(sc6.a0(null, null, 2131752074, str3));
                le5Var.b.e(false, true);
                break;
            case 6:
                qe5 qe5Var = (qe5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) this.e;
                o5b o5bVar = qe5Var.t1;
                ej6 ej6Var3 = qe5Var.U1;
                ej6 ej6Var4 = qe5Var.V1;
                ArrayList arrayList12 = qe5Var.R1;
                if (tL_error2 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                    ce7.s1(qe5Var.a).j4(tL_channels_channelParticipants.users, false);
                    ce7.s1(qe5Var.a).c4(tL_channels_channelParticipants.chats, false);
                    long e = pdc.h(qe5Var.a).e();
                    int i8 = 0;
                    while (true) {
                        if (i8 < tL_channels_channelParticipants.participants.size()) {
                            if (y57.B1(tL_channels_channelParticipants.participants.get(i8).peer) == e) {
                                tL_channels_channelParticipants.participants.remove(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    qe5Var.O1--;
                    if (tL_channels_getParticipants.filter instanceof TLRPC.TL_channelParticipantsContacts) {
                        arrayList = qe5Var.S1;
                        ej6Var = ej6Var4;
                    } else {
                        ej6Var = ej6Var3;
                        arrayList = arrayList12;
                    }
                    arrayList.clear();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    int size = tL_channels_channelParticipants.participants.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i9);
                        ej6Var.k(y57.B1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList12.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        long B1 = y57.B1(((TLRPC.ChannelParticipant) arrayList12.get(i10)).peer);
                        boolean z3 = ej6Var4.f(B1) != null || ((ej6Var2 = qe5Var.Y1) != null && ej6Var2.h(B1) >= 0);
                        TLRPC.User X13 = ce7.s1(qe5Var.a).X1(Long.valueOf(B1));
                        if (X13 == null || !X13.bot) {
                            z = z3;
                            break;
                        }
                        z = true;
                        if (z) {
                            arrayList12.remove(i10);
                            ej6Var3.l(B1);
                            i10--;
                            size2--;
                        }
                        i10++;
                    }
                    try {
                        if (qe5Var.Q1.participants_count <= 200) {
                            Collections.sort(arrayList, new qf2(qe5Var, ConnectionsManager.getInstance(qe5Var.a).getCurrentTime(), true ? (byte) 1 : (byte) 0));
                        }
                    } catch (Exception e2) {
                        yc4.g(e2, true);
                    }
                }
                if (qe5Var.O1 <= 0) {
                    qe5Var.W1 = false;
                    qe5Var.X1 = true;
                    if (qe5Var.k2 == 1) {
                        b = 1;
                    } else {
                        k99 k99Var = qe5Var.p1;
                        b = k99Var != null ? k99Var.b() - 1 : 0;
                    }
                    qe5Var.K0(b);
                    if (arrayList12.isEmpty()) {
                        qe5Var.b2 = true;
                        qe5Var.N0();
                    }
                }
                qe5Var.P0();
                k99 k99Var2 = qe5Var.p1;
                if (k99Var2 != null) {
                    k99Var2.f();
                    if (o5bVar != null && qe5Var.p1.b() == 0 && qe5Var.X1) {
                        o5bVar.e(false, true);
                        break;
                    }
                }
                break;
            case 7:
                ((ho5) this.b).O((String) this.c, (String) this.d, (io5) this.e);
                break;
            case 8:
                kx5 kx5Var = (kx5) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = kx5Var.n1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        "USER_ALREADY_PARTICIPANT".equals(tL_error3.text);
                        ij.c0(kx5Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        break;
                    } else if (updates != null && !updates.chats.isEmpty()) {
                        TLRPC.Chat chat2 = updates.chats.get(0);
                        chat2.left = false;
                        chat2.kicked = false;
                        ce7.s1(kx5Var.a).j4(updates.users, false);
                        ce7.s1(kx5Var.a).c4(updates.chats, false);
                        long j = chat2.id;
                        boolean z4 = !fd2.V(chat2);
                        Bundle k = uv6.k(j, "chat_id");
                        ce7 s14 = ce7.s1(kx5Var.a);
                        e eVar2 = kx5Var.n1;
                        if (s14.C(k, eVar2, null, null)) {
                            eVar2.presentFragment(new jx5(kx5Var, k, z4, j), eVar2 instanceof cv1);
                            break;
                        }
                    }
                }
                break;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                sh5 sh5Var = (sh5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                String str4 = LaunchActivity.C1;
                try {
                    sh5Var.run();
                } catch (Exception e3) {
                    yc4.g(e3, true);
                }
                if (tLObject4 instanceof TLRPC.TL_langPackLanguage) {
                    TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) tLObject4;
                    Pattern pattern = ij.a;
                    tL_langPackLanguage.lang_code = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                    tL_langPackLanguage.plural_code = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                    String str5 = tL_langPackLanguage.base_lang_code;
                    if (str5 != null) {
                        tL_langPackLanguage.base_lang_code = str5.replace('-', '_').toLowerCase();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    if (sc6.D0().B.c.equals(tL_langPackLanguage.lang_code)) {
                        alertDialog$Builder.a.S = sc6.M0(2131748800, null);
                        a0 = sc6.a0("LanguageSame", null, 2131748793, tL_langPackLanguage.name);
                        alertDialog$Builder.g(sc6.M0(2131747550, null), null);
                        alertDialog$Builder.h(sc6.M0(2131745703, null), new od(launchActivity, true ? (byte) 1 : (byte) 0));
                    } else if (tL_langPackLanguage.strings_count == 0) {
                        alertDialog$Builder.a.S = sc6.M0(2131748790, null);
                        a0 = sc6.a0("LanguageUnknownCustomAlert", null, 2131748791, tL_langPackLanguage.name);
                        alertDialog$Builder.g(sc6.M0(2131747550, null), null);
                    } else {
                        alertDialog$Builder.a.S = sc6.M0(2131748792, null);
                        boolean z5 = tL_langPackLanguage.official;
                        String str6 = tL_langPackLanguage.name;
                        int i11 = tL_langPackLanguage.translated_count;
                        int i12 = tL_langPackLanguage.strings_count;
                        a0 = z5 ? sc6.a0("LanguageAlert", null, 2131748799, str6, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f))) : sc6.a0("LanguageCustomAlert", null, 2131748796, str6, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f)));
                        alertDialog$Builder.j(sc6.M0(2131752525, null), new o(tL_langPackLanguage, launchActivity, b4));
                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(gl.T2(a0));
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
                        spannableStringBuilder.setSpan(new xh(tL_langPackLanguage.translations_url, alertDialog$Builder), indexOf, i - 1, 33);
                    }
                    TextView textView = new TextView(launchActivity);
                    textView.setText(spannableStringBuilder);
                    textView.setTextSize(1, 16.0f);
                    nrb.G(textView, pqb.k5, null);
                    nrb.C(textView, pqb.l5, null);
                    textView.setPadding(gl.M(23.0f), 0, gl.M(23.0f), 0);
                    textView.setMovementMethod(new cl((byte) 0));
                    nrb.X(textView, pqb.j5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.F0(alertDialog$Builder);
                    break;
                } else if (tL_error4 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error4.text)) {
                        launchActivity.F0(ij.K(launchActivity, null, sc6.M0(2131748789, null)));
                        break;
                    } else {
                        launchActivity.F0(ij.K(launchActivity, null, sc6.M0(2131751062, null) + "\n" + tL_error4.text));
                        break;
                    }
                }
                break;
            case 10:
                hd hdVar = (hd) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                u8 u8Var = (u8) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                String str7 = LaunchActivity.C1;
                try {
                    hdVar.dismiss();
                } catch (Exception unused) {
                }
                if (!(tLObject5 instanceof TLRPC.TL_authorization)) {
                    gl.d3(new sh5(u8Var, tL_error5, (byte) 19));
                    break;
                }
                break;
            case 11:
                l66 l66Var = (l66) this.b;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                l66Var.E = false;
                l66Var.M = tL_chatInviteExported.link;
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
                    l66Var.d(tL_chatInviteExported.usage, tL_chatInviteExported.importers, true);
                    break;
                }
                break;
            case 12:
                h76 h76Var = (h76) this.b;
                e eVar3 = (e) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.d;
                c13.e(eVar3.getContext(), h76Var.b, userArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new s45(h76Var, userArr, b3), eVar3.getResourceProvider(), h76.d());
                break;
            case 13:
                ((e76) this.b).y0((TLObject) this.c, (HashSet) this.d, (TLRPC.TL_error) this.e);
                break;
            case 14:
                me6 me6Var = (me6) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                me6Var.getMessagesController().j4(arrayList14, true);
                me6Var.getMessagesController().c4(arrayList15, true);
                Utilities.d.c(new ie6(me6Var, arrayList16, r14));
                break;
            case 15:
                hw7 hw7Var = (hw7) this.b;
                View view = (View) this.c;
                EditText editText = (EditText) this.d;
                qy qyVar = (qy) this.e;
                hw7Var.a(0.0f);
                view.setTag(R.id.timeout_callback, null);
                if (editText != null) {
                    editText.post(new c76(editText, qyVar, (byte) 11));
                    break;
                }
                break;
            case 16:
                ng6 ng6Var = (ng6) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = (TLRPC.TL_auth_recoverPassword) this.e;
                byte[] h1 = str8 != null ? gl.h1(str8) : null;
                mg6 mg6Var = new mg6(ng6Var, str8, str9, r14);
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = ng6Var.s.new_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    if (str8 != null) {
                        tL_auth_recoverPassword.new_settings.new_password_hash = nu9.b(h1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                        if (tL_auth_recoverPassword.new_settings.new_password_hash == null) {
                            TLRPC.TL_error tL_error7 = new TLRPC.TL_error();
                            tL_error7.text = "ALGO_INVALID";
                            mg6Var.run(null, tL_error7);
                        }
                    }
                    i2 = ((e) ng6Var.H).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_recoverPassword, mg6Var, 10);
                    break;
                } else {
                    TLRPC.TL_error tL_error8 = new TLRPC.TL_error();
                    tL_error8.text = "PASSWORD_HASH_INVALID";
                    mg6Var.run(null, tL_error8);
                    break;
                }
            case 17:
                ah6 ah6Var = (ah6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str10 = (String) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                vi6 vi6Var = ah6Var.E;
                vi6Var.x1(false, true);
                ah6Var.n = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str10);
                    bundle.putString("password", ah6Var.h);
                    vi6Var.I1(9, true, bundle, false);
                    break;
                } else if (tL_error9 != null && !tL_error9.text.startsWith("CODE_INVALID")) {
                    if (tL_error9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error9.text).intValue();
                        vi6Var.y1(sc6.M0(2131745790, null), sc6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? sc6.G(intValue, "Seconds", new Object[0]) : sc6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    } else {
                        vi6Var.y1(sc6.M0(2131745790, null), tL_error9.text);
                        break;
                    }
                } else {
                    ah6Var.n(true);
                    break;
                }
            case 18:
                yh6 yh6Var = (yh6) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                vi6 vi6Var2 = yh6Var.v0;
                yh6Var.g0 = false;
                if (tL_error10 == null) {
                    yh6Var.r0 = bundle2;
                    if (tLObject8 instanceof TLRPC.TL_auth_sentCode) {
                        TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject8;
                        yh6Var.s0 = tL_auth_sentCode;
                        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                            yh6Var.j0 = 17;
                        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                            yh6Var.j0 = 16;
                        }
                        vi6Var2.p1(bundle2, tL_auth_sentCode, true);
                    } else if (tLObject8 instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
                        TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) tLObject8;
                        bundle2.putString("product", tL_auth_sentCodePaymentRequired.store_product);
                        bundle2.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
                        bundle2.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
                        bundle2.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
                        bundle2.putString("currency", tL_auth_sentCodePaymentRequired.currency);
                        bundle2.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
                        bundle2.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
                        vi6Var2.I1(18, true, bundle2, true);
                    }
                } else {
                    String str11 = tL_error10.text;
                    if (str11 != null) {
                        if (str11.contains("PHONE_NUMBER_INVALID")) {
                            vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131748925, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                            vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131748929, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                            yh6Var.c(true);
                            vi6Var2.I1(0, true, null, true);
                            vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, null));
                        } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                            vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131750639, null));
                        } else if (tL_error10.code != -1000) {
                            vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131751062, null) + "\n" + tL_error10.text);
                        }
                    }
                }
                yh6Var.y(false);
                break;
            case 19:
                ((ei6) this.b).n((String) this.c, (String) this.d, (String) this.e);
                break;
            case 20:
                ei6 ei6Var = (ei6) this.b;
                cr8 cr8Var = (cr8) this.c;
                ik3 ik3Var = (ik3) this.d;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                vi6 vi6Var3 = ei6Var.w;
                vi6Var3.e = true;
                di0.h().c(cr8Var.c, new gw(ik3Var, b2));
                di0.h().h = new ci6(ik3Var, r14);
                di0 h = di0.h();
                Activity parentActivity = vi6Var3.getParentActivity();
                i3 = ((e) vi6Var3).currentAccount;
                k5 a = k5.a(i3);
                uy6 uy6Var = new uy6((byte) 7, (boolean) r14);
                uy6Var.O(cr8Var);
                h.k(parentActivity, a, tL_inputStorePaymentAuthCode, Collections.singletonList(uy6Var.g()));
                break;
            case 21:
                ui6 ui6Var = (ui6) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                String str12 = (String) this.e;
                ui6Var.N = false;
                vi6 vi6Var4 = ui6Var.h0;
                vi6Var4.J1(false, true);
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject9;
                    if (TwoStepVerificationActivity.Z(password, true)) {
                        Bundle bundle3 = new Bundle();
                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                        password.serializeToStream(serializedData);
                        bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle3.putString("phoneFormated", str12);
                        vi6Var4.I1(6, true, bundle3, false);
                        break;
                    } else {
                        ij.u0(vi6Var4.getParentActivity(), sc6.M0(2131743467, "UpdateAppAlert"), true);
                        break;
                    }
                } else {
                    vi6Var4.y1(sc6.M0(2131745790, null), tL_error11.text);
                    break;
                }
            case 22:
                jn6 jn6Var = (jn6) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                boolean[] zArr2 = (boolean[]) this.e;
                zArr[0] = true;
                gl.r(jn6Var.R);
                for (int i14 = 0; i14 < arrayList17.size(); i14++) {
                    ((TL_stories.StoryItem) arrayList17.get(i14)).pinned = zArr2[i14];
                }
                jn6Var.getMessagesController().O1().q0(jn6Var.e, arrayList17, false);
                break;
            case 23:
                try {
                    gl.d3(new d75((MediaController) this.b, (String) this.d, MediaController.getWaveform((String) this.c), (y57) this.e, (byte) 24));
                    break;
                } catch (Exception e4) {
                    yc4.g(e4, true);
                    return;
                }
            case 24:
                MediaController mediaController = (MediaController) this.b;
                String str13 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                y57 y57Var = (y57) this.e;
                String[] strArr = MediaController.W1;
                y57 y57Var2 = (y57) mediaController.d0.remove(str13);
                if (y57Var2 != null) {
                    int i15 = y57Var2.K1;
                    if (bArr != null && y57Var2.F0() != null) {
                        int i16 = 0;
                        while (true) {
                            if (i16 < y57Var2.F0().attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = y57Var2.F0().attributes.get(i16);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                    documentAttribute.waveform = bArr;
                                    documentAttribute.flags |= 4;
                                } else {
                                    i16++;
                                }
                            }
                        }
                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                        tL_messages_messages.messages.add(y57Var2.k);
                        rg7.a0(i15).i1(-1, 0, y57Var.r1 ? 1 : 0, y57.B0(y57Var2.k), 0L, tL_messages_messages, false);
                        ep7.f(i15).k(50, Long.valueOf(y57.B0(y57Var2.k)), me4.t(y57Var2));
                        break;
                    }
                }
                break;
            case 25:
                ot6 ot6Var = (ot6) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                ArrayList arrayList18 = ot6Var.H1;
                if (tL_error12 == null && (tLObject10 instanceof TLRPC.TL_messages_reactions)) {
                    TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject10;
                    arrayList18.clear();
                    arrayList18.addAll(tL_messages_reactions.reactions);
                    ot6.W1(sharedPreferences, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                    ot6Var.getNotificationCenter().k(ep7.j3, 0L);
                }
                ot6Var.K1 = false;
                break;
            case 26:
                ((ot6) this.b).d1(5, true, false, false, new ft((boolean[]) this.c, (ArrayList[]) this.d, (is6) this.e, (byte) 26));
                break;
            case 27:
                ot6 ot6Var2 = (ot6) this.b;
                String[] strArr2 = (String[]) this.c;
                lt6 lt6Var = (lt6) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                for (String str14 : strArr2) {
                    if (ot6Var2.C1.get(str14) != null) {
                        break;
                    }
                }
                lt6Var.c(null, arrayList19);
                break;
            case 28:
                a();
                break;
            default:
                cz6 cz6Var = (cz6) this.b;
                cg9 cg9Var = (cg9) this.c;
                try {
                    cg9Var.m(cz6Var.b((by6) this.d, (gn6) this.e));
                    break;
                } catch (RuntimeException e5) {
                    cg9Var.l(e5);
                }
        }
    }
}
