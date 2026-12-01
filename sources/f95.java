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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f95 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ f95(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        r4a r4aVar = (r4a) this.e;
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
        r4aVar.a(arrayList3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:285:0x089b, code lost:
    
        if (ogc.z(r11) != false) goto L243;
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
        gl6 gl6Var;
        ArrayList arrayList;
        boolean z;
        gl6 gl6Var2;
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
                jc5 jc5Var = (jc5) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                TL_update.TL_updateGroupCall tL_updateGroupCall = (TL_update.TL_updateGroupCall) this.e;
                k5 k5Var = jc5Var.j1;
                yd2 yd2Var = new yd2();
                jc5Var.P2 = yd2Var;
                yd2Var.b = new TLRPC.TL_groupCall();
                yd2 yd2Var2 = jc5Var.P2;
                TLRPC.GroupCall groupCall = yd2Var2.b;
                groupCall.participants_count = 0;
                groupCall.version = 1;
                groupCall.can_start_video = true;
                groupCall.can_change_join_muted = true;
                yd2Var2.c = chat != null ? chat.id : 0L;
                groupCall.schedule_date = jc5Var.Y3;
                groupCall.flags |= 128;
                yd2Var2.C = k5Var;
                yd2Var2.y(inputPeer);
                yd2 yd2Var3 = jc5Var.P2;
                TLRPC.GroupCall groupCall2 = yd2Var3.b;
                TLRPC.GroupCall groupCall3 = tL_updateGroupCall.call;
                groupCall2.access_hash = groupCall3.access_hash;
                groupCall2.id = groupCall3.id;
                yd2Var3.f();
                qc5 qc5Var = jc5Var.d4;
                yd2 yd2Var4 = jc5Var.P2;
                qc5Var.c = yd2Var4;
                jc5Var.P3.setGroupCall(yd2Var4);
                te5 te5Var = jc5Var.c4;
                yd2 yd2Var5 = jc5Var.P2;
                te5Var.c = yd2Var5;
                jc5Var.R1.H0(k5Var.a, yd2Var5.h(false));
                fg7 s1 = fg7.s1(k5Var.a);
                yd2 yd2Var6 = jc5Var.P2;
                s1.h4(yd2Var6.c, yd2Var6);
                break;
            case 1:
                jc5 jc5Var2 = (jc5) this.b;
                HashSet hashSet = (HashSet) this.c;
                yd2 yd2Var7 = (yd2) this.d;
                String str = (String) this.e;
                jc5Var2.getClass();
                TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    long longValue = l.longValue();
                    if (yd2Var7 != null) {
                        yd2Var7.u(longValue);
                    }
                    arrayList2.add(fg7.s1(jc5Var2.a).X1(l));
                    ArrayList<TLRPC.InputUser> arrayList5 = getrequirementstocontact.id;
                    fg7 s12 = fg7.s1(jc5Var2.a);
                    arrayList5.add(s12.q1(s12.X1(l)));
                }
                iz4 iz4Var = new iz4((Object) jc5Var2, (Object) arrayList2, (Object) arrayList3, (Object) arrayList4, (Object) str, (byte) 6);
                if (bgc.h(jc5Var2.a).p()) {
                    iz4Var.run();
                    break;
                } else {
                    ConnectionsManager.getInstance(jc5Var2.a).sendRequest(getrequirementstocontact, new l95(arrayList2, arrayList3, iz4Var, (byte) 0));
                    break;
                }
            case 2:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                iz4 iz4Var2 = (iz4) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i4 = 0; i4 < Math.min(arrayList6.size(), vector.objects.size()); i4++) {
                        if (vector.objects.get(i4) instanceof TL_account.requirementToContactPremium) {
                            arrayList7.add(Long.valueOf(((TLRPC.User) arrayList6.get(i4)).id));
                        }
                    }
                }
                iz4Var2.run();
                break;
            case 3:
                ub5 ub5Var = (ub5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                jc5 jc5Var3 = ub5Var.f;
                k5 k5Var2 = jc5Var3.j1;
                ha5 ha5Var = jc5Var3.h1;
                jq5 jq5Var = ub5Var.d;
                if (jq5Var != null) {
                    ha5Var.L0 = jq5Var;
                    ha5Var.r1 = null;
                    ha5Var.s1 = null;
                    ub5Var.d = null;
                }
                if (tL_error == null) {
                    fg7 s13 = fg7.s1(k5Var2.a);
                    int i5 = k5Var2.a;
                    int i6 = k5Var2.a;
                    TLRPC.User X1 = s13.X1(Long.valueOf(bgc.h(i5).e()));
                    if (X1 == null) {
                        X1 = bgc.h(i6).f();
                        if (X1 != null) {
                            fg7.s1(i6).i4(X1, false, false);
                        }
                    } else {
                        bgc.h(i6).v(X1);
                    }
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize x = vd4.x(arrayList8, nr7.f2, false, null, false);
                    TLRPC.PhotoSize x2 = vd4.x(arrayList8, 800, false, null, false);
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
                    if (x != null && ub5Var.c != null) {
                        vd4.H(jc5Var3.a);
                        File L = vd4.L(x, null, true, true);
                        vd4.H(jc5Var3.a);
                        vd4.L(ub5Var.c, null, true, true).renameTo(L);
                        StringBuilder sb = new StringBuilder();
                        sb.append(ub5Var.c.volume_id);
                        sb.append("_");
                        String k = mm9.k(sb, ub5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        z2 = true;
                        iq5.z().O(k, mm9.k(sb2, x.location.local_id, "@50_50"), jq5.l(jc5Var3.a, 1, X1));
                    }
                    if (x2 != null && ub5Var.b != null) {
                        vd4.H(jc5Var3.a);
                        File L2 = vd4.L(x2, null, z2, z2);
                        vd4.H(jc5Var3.a);
                        vd4.L(ub5Var.b, null, z2, z2).renameTo(L2);
                    }
                    if (videoSize != null && str2 != null) {
                        vd4.H(jc5Var3.a);
                        new File(str2).renameTo(vd4.L(videoSize, "mp4", z2, z2));
                    }
                    fg7.s1(i6).U0(X1.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(X1);
                    vi7.a0(i6).n1(arrayList9, null, false, true);
                    TLRPC.User X12 = fg7.s1(i6).X1(Long.valueOf(ub5Var.e));
                    jq5 l2 = jq5.l(i6, 0, X12);
                    jq5 l3 = jq5.l(i6, 1, X12);
                    if (jq5.e(ub5Var.b) == null) {
                        l3 = jq5.e(ub5Var.c);
                    }
                    ha5Var.setCreateThumbFromParent(false);
                    ha5Var.H(null, l2, l3, true);
                    ub5Var.c = null;
                    ub5Var.b = null;
                    gl.W3(jc5Var3.F1);
                    ub5Var.a(1.0f);
                }
                nr7 f = nr7.f(k5Var2.a);
                int i7 = fg7.s5;
                f.k(2, Integer.valueOf(fg7.s5));
                nr7.f(k5Var2.a).k(47, new Object[0]);
                bgc.h(k5Var2.a).u(true);
                break;
            case 4:
                ((yf5) this.b).c0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                break;
            case 5:
                mg5 mg5Var = (mg5) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                String str3 = (String) this.e;
                mg5Var.d = arrayList10;
                mg5Var.e = arrayList11;
                mg5Var.f();
                ng5 ng5Var = mg5Var.r;
                ng5Var.b.d.setVisibility(8);
                ng5Var.b.e.setText(ve6.a0(null, null, 2131752074, str3));
                ng5Var.b.e(false, true);
                break;
            case 6:
                sg5 sg5Var = (sg5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) this.e;
                z7b z7bVar = sg5Var.p1;
                gl6 gl6Var3 = sg5Var.Q1;
                gl6 gl6Var4 = sg5Var.R1;
                ArrayList arrayList12 = sg5Var.N1;
                if (tL_error2 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                    fg7.s1(sg5Var.a).j4(tL_channels_channelParticipants.users, false);
                    fg7.s1(sg5Var.a).c4(tL_channels_channelParticipants.chats, false);
                    long e = bgc.h(sg5Var.a).e();
                    int i8 = 0;
                    while (true) {
                        if (i8 < tL_channels_channelParticipants.participants.size()) {
                            if (a87.B1(tL_channels_channelParticipants.participants.get(i8).peer) == e) {
                                tL_channels_channelParticipants.participants.remove(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    sg5Var.K1--;
                    if (tL_channels_getParticipants.filter instanceof TLRPC.TL_channelParticipantsContacts) {
                        arrayList = sg5Var.O1;
                        gl6Var = gl6Var4;
                    } else {
                        gl6Var = gl6Var3;
                        arrayList = arrayList12;
                    }
                    arrayList.clear();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    int size = tL_channels_channelParticipants.participants.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i9);
                        gl6Var.k(a87.B1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList12.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        long B1 = a87.B1(((TLRPC.ChannelParticipant) arrayList12.get(i10)).peer);
                        boolean z3 = gl6Var4.f(B1) != null || ((gl6Var2 = sg5Var.U1) != null && gl6Var2.h(B1) >= 0);
                        TLRPC.User X13 = fg7.s1(sg5Var.a).X1(Long.valueOf(B1));
                        if (X13 == null || !X13.bot) {
                            z = z3;
                            break;
                        }
                        z = true;
                        if (z) {
                            arrayList12.remove(i10);
                            gl6Var3.l(B1);
                            i10--;
                            size2--;
                        }
                        i10++;
                    }
                    try {
                        if (sg5Var.M1.participants_count <= 200) {
                            Collections.sort(arrayList, new kg2(sg5Var, ConnectionsManager.getInstance(sg5Var.a).getCurrentTime(), true ? (byte) 1 : (byte) 0));
                        }
                    } catch (Exception e2) {
                        ae4.g(e2, true);
                    }
                }
                if (sg5Var.K1 <= 0) {
                    sg5Var.S1 = false;
                    sg5Var.T1 = true;
                    if (sg5Var.g2 == 1) {
                        b = 1;
                    } else {
                        sb9 sb9Var = sg5Var.l1;
                        b = sb9Var != null ? sb9Var.b() - 1 : 0;
                    }
                    sg5Var.E0(b);
                    if (arrayList12.isEmpty()) {
                        sg5Var.X1 = true;
                        sg5Var.H0();
                    }
                }
                sg5Var.J0();
                sb9 sb9Var2 = sg5Var.l1;
                if (sb9Var2 != null) {
                    sb9Var2.f();
                    if (z7bVar != null && sg5Var.l1.b() == 0 && sg5Var.T1) {
                        z7bVar.e(false, true);
                        break;
                    }
                }
                break;
            case 7:
                ((iq5) this.b).O((String) this.c, (String) this.d, (jq5) this.e);
                break;
            case 8:
                mz5 mz5Var = (mz5) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = mz5Var.j1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        "USER_ALREADY_PARTICIPANT".equals(tL_error3.text);
                        ij.c0(mz5Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        break;
                    } else if (updates != null && !updates.chats.isEmpty()) {
                        TLRPC.Chat chat2 = updates.chats.get(0);
                        chat2.left = false;
                        chat2.kicked = false;
                        fg7.s1(mz5Var.a).j4(updates.users, false);
                        fg7.s1(mz5Var.a).c4(updates.chats, false);
                        long j = chat2.id;
                        boolean z4 = !ae2.V(chat2);
                        Bundle k2 = sw6.k(j, "chat_id");
                        fg7 s14 = fg7.s1(mz5Var.a);
                        e eVar2 = mz5Var.j1;
                        if (s14.C(k2, eVar2, null, null)) {
                            eVar2.presentFragment(new lz5(mz5Var, k2, z4, j), eVar2 instanceof ov1);
                            break;
                        }
                    }
                }
                break;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                uj5 uj5Var = (uj5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                String str4 = LaunchActivity.C1;
                try {
                    uj5Var.run();
                } catch (Exception e3) {
                    ae4.g(e3, true);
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
                    if (ve6.D0().B.c.equals(tL_langPackLanguage.lang_code)) {
                        alertDialog$Builder.a.S = ve6.M0(2131748800, null);
                        a0 = ve6.a0("LanguageSame", null, 2131748793, tL_langPackLanguage.name);
                        alertDialog$Builder.g(ve6.M0(2131747550, null), null);
                        alertDialog$Builder.h(ve6.M0(2131745703, null), new od(launchActivity, true ? (byte) 1 : (byte) 0));
                    } else if (tL_langPackLanguage.strings_count == 0) {
                        alertDialog$Builder.a.S = ve6.M0(2131748790, null);
                        a0 = ve6.a0("LanguageUnknownCustomAlert", null, 2131748791, tL_langPackLanguage.name);
                        alertDialog$Builder.g(ve6.M0(2131747550, null), null);
                    } else {
                        alertDialog$Builder.a.S = ve6.M0(2131748792, null);
                        boolean z5 = tL_langPackLanguage.official;
                        String str6 = tL_langPackLanguage.name;
                        int i11 = tL_langPackLanguage.translated_count;
                        int i12 = tL_langPackLanguage.strings_count;
                        a0 = z5 ? ve6.a0("LanguageAlert", null, 2131748799, str6, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f))) : ve6.a0("LanguageCustomAlert", null, 2131748796, str6, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f)));
                        alertDialog$Builder.j(ve6.M0(2131752525, null), new o(tL_langPackLanguage, launchActivity, b4));
                        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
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
                    aub.G(textView, ctb.k5, null);
                    aub.C(textView, ctb.l5, null);
                    textView.setPadding(gl.M(23.0f), 0, gl.M(23.0f), 0);
                    textView.setMovementMethod(new cl((byte) 0));
                    aub.X(textView, ctb.j5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.F0(alertDialog$Builder);
                    break;
                } else if (tL_error4 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error4.text)) {
                        launchActivity.F0(ij.K(launchActivity, null, ve6.M0(2131748789, null)));
                        break;
                    } else {
                        launchActivity.F0(ij.K(launchActivity, null, ve6.M0(2131751062, null) + "\n" + tL_error4.text));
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
                    gl.d3(new uj5(u8Var, tL_error5, (byte) 19));
                    break;
                }
                break;
            case 11:
                m86 m86Var = (m86) this.b;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                m86Var.E = false;
                m86Var.M = tL_chatInviteExported.link;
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
                    m86Var.d(tL_chatInviteExported.usage, tL_chatInviteExported.importers, true);
                    break;
                }
                break;
            case 12:
                i96 i96Var = (i96) this.b;
                e eVar3 = (e) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.d;
                w13.e(eVar3.getContext(), i96Var.b, userArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new a65(i96Var, userArr, b2), eVar3.getResourceProvider(), i96.d());
                break;
            case 13:
                ((f96) this.b).y0((TLObject) this.c, (HashSet) this.d, (TLRPC.TL_error) this.e);
                break;
            case 14:
                pg6 pg6Var = (pg6) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                pg6Var.getMessagesController().j4(arrayList14, true);
                pg6Var.getMessagesController().c4(arrayList15, true);
                Utilities.d.c(new lg6(pg6Var, arrayList16, r14));
                break;
            case 15:
                ry7 ry7Var = (ry7) this.b;
                View view = (View) this.c;
                EditText editText = (EditText) this.d;
                cz czVar = (cz) this.e;
                ry7Var.a(0.0f);
                view.setTag(R.id.timeout_callback, null);
                if (editText != null) {
                    editText.post(new d96(editText, czVar, (byte) 11));
                    break;
                }
                break;
            case 16:
                qi6 qi6Var = (qi6) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = (TLRPC.TL_auth_recoverPassword) this.e;
                byte[] h1 = str8 != null ? gl.h1(str8) : null;
                pi6 pi6Var = new pi6(qi6Var, str8, str9, r14);
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = qi6Var.s.new_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    if (str8 != null) {
                        tL_auth_recoverPassword.new_settings.new_password_hash = xw9.b(h1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                        if (tL_auth_recoverPassword.new_settings.new_password_hash == null) {
                            TLRPC.TL_error tL_error7 = new TLRPC.TL_error();
                            tL_error7.text = "ALGO_INVALID";
                            pi6Var.run(null, tL_error7);
                        }
                    }
                    i2 = ((e) qi6Var.H).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_recoverPassword, pi6Var, 10);
                    break;
                } else {
                    TLRPC.TL_error tL_error8 = new TLRPC.TL_error();
                    tL_error8.text = "PASSWORD_HASH_INVALID";
                    pi6Var.run(null, tL_error8);
                    break;
                }
            case 17:
                dj6 dj6Var = (dj6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str10 = (String) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                yk6 yk6Var = dj6Var.E;
                yk6Var.x1(false, true);
                dj6Var.n = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str10);
                    bundle.putString("password", dj6Var.h);
                    yk6Var.I1(9, true, bundle, false);
                    break;
                } else if (tL_error9 != null && !tL_error9.text.startsWith("CODE_INVALID")) {
                    if (tL_error9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error9.text).intValue();
                        yk6Var.y1(ve6.M0(2131745790, null), ve6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? ve6.G(intValue, "Seconds", new Object[0]) : ve6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    } else {
                        yk6Var.y1(ve6.M0(2131745790, null), tL_error9.text);
                        break;
                    }
                } else {
                    dj6Var.n(true);
                    break;
                }
            case 18:
                bk6 bk6Var = (bk6) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                yk6 yk6Var2 = bk6Var.v0;
                bk6Var.g0 = false;
                if (tL_error10 == null) {
                    bk6Var.r0 = bundle2;
                    if (tLObject8 instanceof TLRPC.TL_auth_sentCode) {
                        TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject8;
                        bk6Var.s0 = tL_auth_sentCode;
                        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                            bk6Var.j0 = 17;
                        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                            bk6Var.j0 = 16;
                        }
                        yk6Var2.p1(bundle2, tL_auth_sentCode, true);
                    } else if (tLObject8 instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
                        TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) tLObject8;
                        bundle2.putString("product", tL_auth_sentCodePaymentRequired.store_product);
                        bundle2.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
                        bundle2.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
                        bundle2.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
                        bundle2.putString("currency", tL_auth_sentCodePaymentRequired.currency);
                        bundle2.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
                        bundle2.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
                        yk6Var2.I1(18, true, bundle2, true);
                    }
                } else {
                    String str11 = tL_error10.text;
                    if (str11 != null) {
                        if (str11.contains("PHONE_NUMBER_INVALID")) {
                            yk6Var2.y1(ve6.M0(2131745790, null), ve6.M0(2131748925, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                            yk6Var2.y1(ve6.M0(2131745790, null), ve6.M0(2131748929, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                            bk6Var.c(true);
                            yk6Var2.I1(0, true, null, true);
                            yk6Var2.y1(ve6.M0(2131745790, null), ve6.M0(2131751978, null));
                        } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                            yk6Var2.y1(ve6.M0(2131745790, null), ve6.M0(2131750639, null));
                        } else if (tL_error10.code != -1000) {
                            yk6Var2.y1(ve6.M0(2131745790, null), ve6.M0(2131751062, null) + "\n" + tL_error10.text);
                        }
                    }
                }
                bk6Var.y(false);
                break;
            case 19:
                ((gk6) this.b).n((String) this.c, (String) this.d, (String) this.e);
                break;
            case 20:
                gk6 gk6Var = (gk6) this.b;
                ot8 ot8Var = (ot8) this.c;
                dl3 dl3Var = (dl3) this.d;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                yk6 yk6Var3 = gk6Var.w;
                yk6Var3.e = true;
                ni0.h().c(ot8Var.c, new fw(dl3Var, b3));
                ni0.h().h = new fk6(dl3Var, r14);
                ni0 h = ni0.h();
                Activity parentActivity = yk6Var3.getParentActivity();
                i3 = ((e) yk6Var3).currentAccount;
                k5 a = k5.a(i3);
                u07 u07Var = new u07(b2, (boolean) r14);
                u07Var.V(ot8Var);
                h.k(parentActivity, a, tL_inputStorePaymentAuthCode, Collections.singletonList(u07Var.u()));
                break;
            case 21:
                xk6 xk6Var = (xk6) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                String str12 = (String) this.e;
                xk6Var.N = false;
                yk6 yk6Var4 = xk6Var.h0;
                yk6Var4.J1(false, true);
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject9;
                    if (TwoStepVerificationActivity.a0(password, true)) {
                        Bundle bundle3 = new Bundle();
                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                        password.serializeToStream(serializedData);
                        bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle3.putString("phoneFormated", str12);
                        yk6Var4.I1(6, true, bundle3, false);
                        break;
                    } else {
                        ij.u0(yk6Var4.getParentActivity(), ve6.M0(2131743467, "UpdateAppAlert"), true);
                        break;
                    }
                } else {
                    yk6Var4.y1(ve6.M0(2131745790, null), tL_error11.text);
                    break;
                }
            case 22:
                kp6 kp6Var = (kp6) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                boolean[] zArr2 = (boolean[]) this.e;
                zArr[0] = true;
                gl.r(kp6Var.R);
                for (int i14 = 0; i14 < arrayList17.size(); i14++) {
                    ((TL_stories.StoryItem) arrayList17.get(i14)).pinned = zArr2[i14];
                }
                kp6Var.getMessagesController().O1().q0(kp6Var.e, arrayList17, false);
                break;
            case 23:
                try {
                    gl.d3(new f95((MediaController) this.b, (String) this.d, MediaController.getWaveform((String) this.c), (a87) this.e, (byte) 24));
                    break;
                } catch (Exception e4) {
                    ae4.g(e4, true);
                    return;
                }
            case 24:
                MediaController mediaController = (MediaController) this.b;
                String str13 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                a87 a87Var = (a87) this.e;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                a87 a87Var2 = (a87) mediaController.d0.remove(str13);
                if (a87Var2 != null) {
                    int i15 = a87Var2.K1;
                    if (bArr != null && a87Var2.F0() != null) {
                        int i16 = 0;
                        while (true) {
                            if (i16 < a87Var2.F0().attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = a87Var2.F0().attributes.get(i16);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                    documentAttribute.waveform = bArr;
                                    documentAttribute.flags |= 4;
                                } else {
                                    i16++;
                                }
                            }
                        }
                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                        tL_messages_messages.messages.add(a87Var2.k);
                        vi7.a0(i15).i1(-1, 0, a87Var.r1 ? 1 : 0, a87.B0(a87Var2.k), 0L, tL_messages_messages, false);
                        nr7.f(i15).k(50, Long.valueOf(a87.B0(a87Var2.k)), of4.u(a87Var2));
                        break;
                    }
                }
                break;
            case 25:
                ov6 ov6Var = (ov6) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                ArrayList arrayList18 = ov6Var.H1;
                if (tL_error12 == null && (tLObject10 instanceof TLRPC.TL_messages_reactions)) {
                    TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject10;
                    arrayList18.clear();
                    arrayList18.addAll(tL_messages_reactions.reactions);
                    ov6.W1(sharedPreferences, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                    ov6Var.getNotificationCenter().k(nr7.i3, 0L);
                }
                ov6Var.K1 = false;
                break;
            case 26:
                ((ov6) this.b).d1(5, true, false, false, new et((boolean[]) this.c, (ArrayList[]) this.d, (iu6) this.e, (byte) 27));
                break;
            case 27:
                ov6 ov6Var2 = (ov6) this.b;
                String[] strArr = (String[]) this.c;
                lv6 lv6Var = (lv6) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                for (String str14 : strArr) {
                    if (ov6Var2.C1.get(str14) != null) {
                        break;
                    }
                }
                lv6Var.f(null, arrayList19);
                break;
            case 28:
                a();
                break;
            default:
                c17 c17Var = (c17) this.b;
                ni9 ni9Var = (ni9) this.c;
                try {
                    ni9Var.m(c17Var.b((b07) this.d, (hp6) this.e));
                    break;
                } catch (RuntimeException e5) {
                    ni9Var.l(e5);
                }
        }
    }
}
