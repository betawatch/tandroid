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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mi5(zi6 zi6Var, TLObject tLObject, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 12;
        this.b = zi6Var;
        this.d = tLObject;
        this.c = hashSet;
        this.e = tL_error;
    }

    private final void a() {
        String str = (String) this.e;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.c;
        aha ahaVar = (aha) this.d;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            if (((TLRPC.TL_messages_stickerSet) arrayList.get(i)).keywords != null) {
                ArrayList<f8c> arrayList5 = ((TLRPC.TL_messages_stickerSet) arrayList.get(i)).keywords;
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
                ArrayList<f8c> arrayList6 = ((TLRPC.TL_stickerSetFullCovered) arrayList2.get(i4)).keywords;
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
        ahaVar.a(arrayList3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:297:0x08c6, code lost:
    
        if (nee.z(r11) != false) goto L253;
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
        dv6 dv6Var;
        ArrayList arrayList;
        boolean z;
        dv6 dv6Var2;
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
                nl5 nl5Var = (nl5) this.b;
                HashSet hashSet = (HashSet) this.c;
                vg2 vg2Var = (vg2) this.d;
                String str = (String) this.e;
                nl5Var.getClass();
                iid iidVar = new iid();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    long longValue = l.longValue();
                    if (vg2Var != null) {
                        vg2Var.u(longValue);
                    }
                    arrayList2.add(wp7.w1(nl5Var.a).b2(l));
                    ArrayList<TLRPC.InputUser> arrayList5 = iidVar.id;
                    wp7 w1 = wp7.w1(nl5Var.a);
                    arrayList5.add(w1.u1(w1.b2(l)));
                }
                i75 i75Var = new i75((Object) nl5Var, (Object) arrayList2, (Object) arrayList3, (Object) arrayList4, (Object) str, (byte) 7);
                if (aee.h(nl5Var.a).p()) {
                    i75Var.run();
                    break;
                } else {
                    ConnectionsManager.getInstance(nl5Var.a).sendRequest(iidVar, new oi5(arrayList2, arrayList3, i75Var, (byte) 0));
                    break;
                }
            case 1:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                i75 i75Var2 = (i75) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i4 = 0; i4 < Math.min(arrayList6.size(), vector.objects.size()); i4++) {
                        if (vector.objects.get(i4) instanceof TL_account.requirementToContactPremium) {
                            arrayList7.add(Long.valueOf(((TLRPC.User) arrayList6.get(i4)).id));
                        }
                    }
                }
                i75Var2.run();
                break;
            case 2:
                yk5 yk5Var = (yk5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                nl5 nl5Var2 = yk5Var.f;
                k5 k5Var = nl5Var2.m1;
                kj5 kj5Var = nl5Var2.k1;
                mz5 mz5Var = yk5Var.d;
                if (mz5Var != null) {
                    kj5Var.O0 = mz5Var;
                    kj5Var.u1 = null;
                    kj5Var.v1 = null;
                    yk5Var.d = null;
                }
                if (tL_error == null) {
                    wp7 w12 = wp7.w1(k5Var.a);
                    int i5 = k5Var.a;
                    int i6 = k5Var.a;
                    TLRPC.User b22 = w12.b2(Long.valueOf(aee.h(i5).e()));
                    if (b22 == null) {
                        b22 = aee.h(i6).f();
                        if (b22 != null) {
                            wp7.w1(i6).p4(b22, false, false);
                        }
                    } else {
                        aee.h(i6).v(b22);
                    }
                    doc docVar = (doc) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = docVar.photo.sizes;
                    TLRPC.PhotoSize y = gk4.y(arrayList8, q28.f2, false, null, false);
                    TLRPC.PhotoSize y2 = gk4.y(arrayList8, 800, false, null, false);
                    TLRPC.VideoSize videoSize = docVar.photo.video_sizes.isEmpty() ? null : docVar.photo.video_sizes.get(0);
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    b22.photo = tL_userProfilePhoto;
                    TLRPC.VideoSize videoSize2 = videoSize;
                    tL_userProfilePhoto.photo_id = docVar.photo.id;
                    if (y != null) {
                        tL_userProfilePhoto.photo_small = y.location;
                    }
                    if (y2 != null) {
                        tL_userProfilePhoto.photo_big = y2.location;
                    }
                    if (y != null && yk5Var.c != null) {
                        gk4.I(nl5Var2.a);
                        File M = gk4.M(y, null, true, true);
                        gk4.I(nl5Var2.a);
                        gk4.M(yk5Var.c, null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(yk5Var.c.volume_id);
                        sb.append("_");
                        String j = uwb.j(sb, yk5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        z2 = true;
                        lz5.z().P(j, uwb.j(sb2, y.location.local_id, "@50_50"), mz5.l(nl5Var2.a, 1, b22));
                    }
                    if (y2 != null && yk5Var.b != null) {
                        gk4.I(nl5Var2.a);
                        File M2 = gk4.M(y2, null, z2, z2);
                        gk4.I(nl5Var2.a);
                        gk4.M(yk5Var.b, null, z2, z2).renameTo(M2);
                    }
                    if (videoSize2 != null && str2 != null) {
                        gk4.I(nl5Var2.a);
                        new File(str2).renameTo(gk4.M(videoSize2, "mp4", z2, z2));
                    }
                    wp7.w1(i6).W0(b22.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(b22);
                    ms7.b0(i6).r1(arrayList9, null, false, true);
                    TLRPC.User b23 = wp7.w1(i6).b2(Long.valueOf(yk5Var.e));
                    mz5 l2 = mz5.l(i6, 0, b23);
                    mz5 l3 = mz5.l(i6, 1, b23);
                    if (mz5.e(yk5Var.b) == null) {
                        l3 = mz5.e(yk5Var.c);
                    }
                    kj5Var.setCreateThumbFromParent(false);
                    kj5Var.H(null, l2, l3, true);
                    yk5Var.c = null;
                    yk5Var.b = null;
                    an.a4(nl5Var2.I1);
                    yk5Var.a(1.0f);
                }
                q28 f = q28.f(k5Var.a);
                int i7 = wp7.A5;
                f.k(2, Integer.valueOf(wp7.A5));
                q28.f(k5Var.a).k(49, new Object[0]);
                aee.h(k5Var.a).u(true);
                break;
            case 3:
                ((yo5) this.b).l0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                break;
            case 4:
                mp5 mp5Var = (mp5) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                String str3 = (String) this.e;
                mp5Var.d = arrayList10;
                mp5Var.e = arrayList11;
                mp5Var.f();
                np5 np5Var = mp5Var.r;
                np5Var.b.d.setVisibility(8);
                np5Var.b.e.setText(oo6.a0(null, null, 2131752040, str3));
                np5Var.b.e(false, true);
                break;
            case 5:
                sp5 sp5Var = (sp5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                oxc oxcVar = (oxc) this.e;
                ilb ilbVar = sp5Var.s1;
                dv6 dv6Var3 = sp5Var.T1;
                dv6 dv6Var4 = sp5Var.U1;
                ArrayList arrayList12 = sp5Var.Q1;
                if (tL_error2 == null) {
                    hhc hhcVar = (hhc) tLObject3;
                    wp7.w1(sp5Var.a).q4(hhcVar.users, false);
                    wp7.w1(sp5Var.a).j4(hhcVar.chats, false);
                    long e = aee.h(sp5Var.a).e();
                    int i8 = 0;
                    while (true) {
                        if (i8 < hhcVar.participants.size()) {
                            if (hh7.F1(hhcVar.participants.get(i8).peer) == e) {
                                hhcVar.participants.remove(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    sp5Var.N1--;
                    if (oxcVar.filter instanceof TLRPC.TL_channelParticipantsContacts) {
                        arrayList = sp5Var.R1;
                        dv6Var = dv6Var4;
                    } else {
                        dv6Var = dv6Var3;
                        arrayList = arrayList12;
                    }
                    arrayList.clear();
                    arrayList.addAll(hhcVar.participants);
                    int size = hhcVar.participants.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        TLRPC.ChannelParticipant channelParticipant = hhcVar.participants.get(i9);
                        dv6Var.k(hh7.F1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList12.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        long F1 = hh7.F1(((TLRPC.ChannelParticipant) arrayList12.get(i10)).peer);
                        boolean z3 = dv6Var4.f(F1) != null || ((dv6Var2 = sp5Var.X1) != null && dv6Var2.h(F1) >= 0);
                        TLRPC.User b24 = wp7.w1(sp5Var.a).b2(Long.valueOf(F1));
                        if (b24 == null || !b24.bot) {
                            z = z3;
                            break;
                        }
                        z = true;
                        if (z) {
                            arrayList12.remove(i10);
                            dv6Var3.l(F1);
                            i10--;
                            size2--;
                        }
                        i10++;
                    }
                    try {
                        if (sp5Var.P1.participants_count <= 200) {
                            Collections.sort(arrayList, new mj2(sp5Var, ConnectionsManager.getInstance(sp5Var.a).getCurrentTime(), true ? (byte) 1 : (byte) 0));
                        }
                    } catch (Exception e2) {
                        lk4.g(e2, true);
                    }
                }
                if (sp5Var.N1 <= 0) {
                    sp5Var.V1 = false;
                    sp5Var.W1 = true;
                    if (sp5Var.j2 == 1) {
                        b = 1;
                    } else {
                        on9 on9Var = sp5Var.o1;
                        b = on9Var != null ? on9Var.b() - 1 : 0;
                    }
                    sp5Var.F0(b);
                    if (arrayList12.isEmpty()) {
                        sp5Var.a2 = true;
                        sp5Var.I0();
                    }
                }
                sp5Var.K0();
                on9 on9Var2 = sp5Var.o1;
                if (on9Var2 != null) {
                    on9Var2.f();
                    if (ilbVar != null && sp5Var.o1.b() == 0 && sp5Var.W1) {
                        ilbVar.e(false, true);
                        break;
                    }
                }
                break;
            case 6:
                ((lz5) this.b).P((String) this.e, (String) this.c, (mz5) this.d);
                break;
            case 7:
                b96 b96Var = (b96) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                n7d n7dVar = (n7d) this.e;
                e eVar = b96Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        "USER_ALREADY_PARTICIPANT".equals(tL_error3.text);
                        dl.c0(b96Var.a, tL_error3, eVar, n7dVar, new Object[0]);
                        break;
                    } else if (updates != null && !updates.chats.isEmpty()) {
                        TLRPC.Chat chat = updates.chats.get(0);
                        chat.left = false;
                        chat.kicked = false;
                        wp7.w1(b96Var.a).q4(updates.users, false);
                        wp7.w1(b96Var.a).j4(updates.chats, false);
                        long j2 = chat.id;
                        boolean z4 = !xg2.V(chat);
                        Bundle j3 = cz6.j(j2, "chat_id");
                        wp7 w13 = wp7.w1(b96Var.a);
                        e eVar2 = b96Var.m1;
                        if (w13.C(j3, eVar2, null, null)) {
                            eVar2.presentFragment(new a96(b96Var, j3, z4, j2), eVar2 instanceof qx1);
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
                    an.h3(new fc6(x8Var, tL_error4, b2));
                    break;
                }
                break;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                fc6 fc6Var = (fc6) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                String str5 = LaunchActivity.I1;
                try {
                    fc6Var.run();
                } catch (Exception e3) {
                    lk4.g(e3, true);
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
                    if (oo6.D0().B.c.equals(tL_langPackLanguage.lang_code)) {
                        alertDialog$Builder.a.V = oo6.M0(2131748696, null);
                        a0 = oo6.a0("LanguageSame", null, 2131748687, tL_langPackLanguage.name);
                        alertDialog$Builder.g(oo6.M0(2131747396, null), null);
                        alertDialog$Builder.h(oo6.M0(2131745545, null), new lf(launchActivity, true ? (byte) 1 : (byte) 0));
                    } else if (tL_langPackLanguage.strings_count == 0) {
                        alertDialog$Builder.a.V = oo6.M0(2131748684, null);
                        a0 = oo6.a0("LanguageUnknownCustomAlert", null, 2131748685, tL_langPackLanguage.name);
                        alertDialog$Builder.g(oo6.M0(2131747396, null), null);
                    } else {
                        alertDialog$Builder.a.V = oo6.M0(2131748686, null);
                        boolean z5 = tL_langPackLanguage.official;
                        String str7 = tL_langPackLanguage.name;
                        int i11 = tL_langPackLanguage.translated_count;
                        int i12 = tL_langPackLanguage.strings_count;
                        a0 = z5 ? oo6.a0("LanguageAlert", null, 2131748695, str7, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f))) : oo6.a0("LanguageCustomAlert", null, 2131748692, str7, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f)));
                        alertDialog$Builder.j(oo6.M0(2131752495, null), new n(tL_langPackLanguage, launchActivity, b5));
                        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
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
                    hrd.G(textView, fqd.e5, null);
                    hrd.C(textView, fqd.f5, null);
                    textView.setPadding(an.M(23.0f), 0, an.M(23.0f), 0);
                    textView.setMovementMethod(new wm((byte) 0));
                    hrd.X(textView, fqd.d5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.G0(alertDialog$Builder);
                    break;
                } else if (tL_error5 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error5.text)) {
                        launchActivity.G0(dl.K(launchActivity, null, oo6.M0(2131748683, null)));
                        break;
                    } else {
                        launchActivity.G0(dl.K(launchActivity, null, oo6.M0(2131751028, null) + "\n" + tL_error5.text));
                        break;
                    }
                }
                break;
            case 10:
                hi6 hi6Var = (hi6) this.b;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                hi6Var.H = false;
                hi6Var.P = tL_chatInviteExported.link;
                if (tL_error6 == null) {
                    ujc ujcVar = (ujc) tLObject6;
                    ArrayList<TLRPC.User> arrayList13 = tL_chatInviteExported.importers;
                    if (arrayList13 == null) {
                        arrayList13 = new ArrayList<>(3);
                        tL_chatInviteExported.importers = arrayList13;
                    }
                    arrayList13.clear();
                    while (r13 < ujcVar.users.size()) {
                        tL_chatInviteExported.importers.addAll(ujcVar.users);
                        r13++;
                    }
                    hi6Var.e(tL_chatInviteExported.usage, tL_chatInviteExported.importers, true);
                    break;
                }
                break;
            case 11:
                cj6 cj6Var = (cj6) this.b;
                e eVar3 = (e) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.d;
                j53.e(eVar3.getContext(), cj6Var.b, userArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new de5(cj6Var, userArr, b4), eVar3.getResourceProvider(), cj6.d());
                break;
            case 12:
                ((zi6) this.b).H0((TLObject) this.d, (HashSet) this.c, (TLRPC.TL_error) this.e);
                break;
            case 13:
                jq6 jq6Var = (jq6) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                jq6Var.getMessagesController().q4(arrayList14, true);
                jq6Var.getMessagesController().j4(arrayList15, true);
                Utilities.d.b(new fq6(jq6Var, arrayList16, r13));
                break;
            case 14:
                y98 y98Var = (y98) this.b;
                View view = (View) this.c;
                EditText editText = (EditText) this.d;
                f10 f10Var = (f10) this.e;
                y98Var.a(0.0f);
                view.setTag(R.id.timeout_callback, null);
                if (editText != null) {
                    editText.post(new fc6(editText, f10Var, (byte) 25));
                    break;
                }
                break;
            case 15:
                ms6 ms6Var = (ms6) this.b;
                String str8 = (String) this.e;
                String str9 = (String) this.c;
                ivc ivcVar = (ivc) this.d;
                byte[] k1 = str8 != null ? an.k1(str8) : null;
                ls6 ls6Var = new ls6(ms6Var, str8, str9, r13);
                f5c f5cVar = ms6Var.s.new_algo;
                if (f5cVar instanceof g5c) {
                    if (str8 != null) {
                        ivcVar.new_settings.new_password_hash = o4h.b(k1, (g5c) f5cVar);
                        if (ivcVar.new_settings.new_password_hash == null) {
                            TLRPC.TL_error tL_error7 = new TLRPC.TL_error();
                            tL_error7.text = "ALGO_INVALID";
                            ls6Var.run(null, tL_error7);
                        }
                    }
                    i2 = ((e) ms6Var.K).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(ivcVar, ls6Var, 10);
                    break;
                } else {
                    TLRPC.TL_error tL_error8 = new TLRPC.TL_error();
                    tL_error8.text = "PASSWORD_HASH_INVALID";
                    ls6Var.run(null, tL_error8);
                    break;
                }
            case 16:
                zs6 zs6Var = (zs6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str10 = (String) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.d;
                vu6 vu6Var = zs6Var.H;
                vu6Var.O1(false, true);
                zs6Var.n = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str10);
                    bundle.putString("password", zs6Var.h);
                    vu6Var.a2(9, true, bundle, false);
                    break;
                } else if (tL_error9 != null && !tL_error9.text.startsWith("CODE_INVALID")) {
                    if (tL_error9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error9.text).intValue();
                        vu6Var.P1(oo6.M0(2131745632, null), oo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? oo6.G(intValue, "Seconds", new Object[0]) : oo6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    } else {
                        vu6Var.P1(oo6.M0(2131745632, null), tL_error9.text);
                        break;
                    }
                } else {
                    zs6Var.n(true);
                    break;
                }
                break;
            case 17:
                au6 au6Var = (au6) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                vu6 vu6Var2 = au6Var.y0;
                au6Var.j0 = false;
                if (tL_error10 == null) {
                    au6Var.u0 = bundle2;
                    if (tLObject8 instanceof TLRPC.TL_auth_sentCode) {
                        TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject8;
                        au6Var.v0 = tL_auth_sentCode;
                        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                            au6Var.m0 = 17;
                        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                            au6Var.m0 = 16;
                        }
                        vu6Var2.F1(bundle2, tL_auth_sentCode, true);
                    } else if (tLObject8 instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
                        TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) tLObject8;
                        bundle2.putString("product", tL_auth_sentCodePaymentRequired.store_product);
                        bundle2.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
                        bundle2.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
                        bundle2.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
                        bundle2.putString("currency", tL_auth_sentCodePaymentRequired.currency);
                        bundle2.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
                        bundle2.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
                        vu6Var2.a2(18, true, bundle2, true);
                    }
                } else {
                    String str11 = tL_error10.text;
                    if (str11 != null) {
                        if (str11.contains("PHONE_NUMBER_INVALID")) {
                            vu6Var2.P1(oo6.M0(2131745632, null), oo6.M0(2131748821, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                            vu6Var2.P1(oo6.M0(2131745632, null), oo6.M0(2131748825, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                            au6Var.c(true);
                            vu6Var2.a2(0, true, null, true);
                            vu6Var2.P1(oo6.M0(2131745632, null), oo6.M0(2131751944, null));
                        } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                            vu6Var2.P1(oo6.M0(2131745632, null), oo6.M0(2131750605, null));
                        } else if (tL_error10.code != -1000) {
                            vu6Var2.P1(oo6.M0(2131745632, null), oo6.M0(2131751028, null) + "\n" + tL_error10.text);
                        }
                    }
                }
                au6Var.y(false);
                break;
            case 18:
                ((fu6) this.b).n((String) this.e, (String) this.c, (String) this.d);
                break;
            case 19:
                fu6 fu6Var = (fu6) this.b;
                x49 x49Var = (x49) this.c;
                dq3 dq3Var = (dq3) this.d;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                vu6 vu6Var3 = fu6Var.w;
                vu6Var3.e = true;
                vk0.h().c(x49Var.c, new ey(dq3Var, b4));
                vk0.h().h = new eu6(dq3Var, r13);
                vk0 h = vk0.h();
                Activity parentActivity = vu6Var3.getParentActivity();
                i3 = ((e) vu6Var3).currentAccount;
                k5 a = k5.a(i3);
                rl2 rl2Var = new rl2(b3, (boolean) r13);
                rl2Var.c0(x49Var);
                h.k(parentActivity, a, tL_inputStorePaymentAuthCode, Collections.singletonList(rl2Var.k()));
                break;
            case 20:
                uu6 uu6Var = (uu6) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                String str12 = (String) this.e;
                uu6Var.Q = false;
                vu6 vu6Var4 = uu6Var.m0;
                vu6Var4.b2(false, true);
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject9;
                    if (TwoStepVerificationActivity.j0(password, true)) {
                        Bundle bundle3 = new Bundle();
                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                        password.serializeToStream(serializedData);
                        bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle3.putString("phoneFormated", str12);
                        vu6Var4.a2(6, true, bundle3, false);
                        break;
                    } else {
                        dl.u0(vu6Var4.getParentActivity(), oo6.M0(2131743269, "UpdateAppAlert"), true);
                        break;
                    }
                } else {
                    vu6Var4.P1(oo6.M0(2131745632, null), tL_error11.text);
                    break;
                }
            case 21:
                jz6 jz6Var = (jz6) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                boolean[] zArr2 = (boolean[]) this.e;
                zArr[0] = true;
                an.r(jz6Var.U);
                for (int i14 = 0; i14 < arrayList17.size(); i14++) {
                    ((TL_stories.StoryItem) arrayList17.get(i14)).pinned = zArr2[i14];
                }
                jz6Var.getMessagesController().S1().q0(jz6Var.e, arrayList17, false);
                break;
            case 22:
                try {
                    an.h3(new mi5(this.b, (String) this.c, (Serializable) MediaController.getWaveform((String) this.e), this.d, (byte) 23));
                    break;
                } catch (Exception e4) {
                    lk4.g(e4, true);
                    return;
                }
            case 23:
                MediaController mediaController = (MediaController) this.b;
                String str13 = (String) this.e;
                byte[] bArr = (byte[]) this.c;
                hh7 hh7Var = (hh7) this.d;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                hh7 hh7Var2 = (hh7) mediaController.g0.remove(str13);
                if (hh7Var2 != null) {
                    int i15 = hh7Var2.K1;
                    if (bArr != null && hh7Var2.I0() != null) {
                        int i16 = 0;
                        while (true) {
                            if (i16 < hh7Var2.I0().attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = hh7Var2.I0().attributes.get(i16);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                    documentAttribute.waveform = bArr;
                                    documentAttribute.flags |= 4;
                                } else {
                                    i16++;
                                }
                            }
                        }
                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                        tL_messages_messages.messages.add(hh7Var2.k);
                        ms7.b0(i15).m1(-1, 0, hh7Var.r1 ? 1 : 0, hh7.E0(hh7Var2.k), 0L, tL_messages_messages, false);
                        q28.f(i15).k(52, Long.valueOf(hh7.E0(hh7Var2.k)), cz6.s(hh7Var2));
                        break;
                    }
                }
                break;
            case 24:
                boolean[] zArr3 = (boolean[]) this.b;
                df dfVar2 = (df) this.c;
                Uri uri = (Uri) this.d;
                bo1 bo1Var = (bo1) this.e;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                zArr3[0] = true;
                try {
                    if (dfVar2.isShowing()) {
                        dfVar2.dismiss();
                    }
                } catch (Exception e5) {
                    lk4.g(e5, true);
                }
                if (uri != null) {
                    bo1Var.a(uri);
                    break;
                }
                break;
            case 25:
                c57 c57Var = (c57) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                ArrayList arrayList18 = c57Var.K1;
                if (tL_error12 == null && (tLObject10 instanceof mlc)) {
                    mlc mlcVar = (mlc) tLObject10;
                    arrayList18.clear();
                    arrayList18.addAll(mlcVar.reactions);
                    c57.X1(sharedPreferences, mlcVar.hash, mlcVar.reactions);
                    c57Var.getNotificationCenter().k(q28.n3, 0L);
                }
                c57Var.N1 = false;
                break;
            case 26:
                ((c57) this.b).e1(5, true, false, false, new ho7((boolean[]) this.c, (ArrayList[]) this.d, (s37) this.e, (byte) 28));
                break;
            case 27:
                c57 c57Var2 = (c57) this.b;
                String[] strArr = (String[]) this.c;
                z47 z47Var = (z47) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                for (String str14 : strArr) {
                    if (c57Var2.F1.get(str14) != null) {
                        break;
                    }
                }
                z47Var.c(null, arrayList19);
                break;
            case 28:
                a();
                break;
            default:
                ma7 ma7Var = (ma7) this.b;
                au9 au9Var = (au9) this.c;
                try {
                    au9Var.m(ma7Var.b((l97) this.d, (as6) this.e));
                    break;
                } catch (RuntimeException e6) {
                    au9Var.l(e6);
                }
        }
    }

    public /* synthetic */ mi5(zs6 zs6Var, TLObject tLObject, String str, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = zs6Var;
        this.c = tLObject;
        this.e = str;
        this.d = tL_error;
    }

    public /* synthetic */ mi5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ mi5(Object obj, String str, Serializable serializable, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.e = str;
        this.c = serializable;
        this.d = obj2;
    }

    public /* synthetic */ mi5(String str, ArrayList arrayList, ArrayList arrayList2, aha ahaVar) {
        this.a = (byte) 28;
        this.e = str;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = ahaVar;
    }
}
