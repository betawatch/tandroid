// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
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
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hd5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hd5(gd6 gd6Var, TLObject tLObject, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 12;
        this.b = gd6Var;
        this.d = tLObject;
        this.c = hashSet;
        this.e = tL_error;
    }

    private final void a() {
        MediaController mediaController = (MediaController) this.b;
        String str = (String) this.e;
        byte[] bArr = (byte[]) this.c;
        fc7 fc7Var = (fc7) this.d;
        ConcurrentHashMap concurrentHashMap = MediaController.K1;
        fc7 fc7Var2 = (fc7) mediaController.d0.remove(str);
        if (fc7Var2 != null) {
            int i = fc7Var2.K1;
            if (bArr == null || fc7Var2.I0() == null) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= fc7Var2.I0().attributes.size()) {
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = fc7Var2.I0().attributes.get(i2);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    documentAttribute.waveform = bArr;
                    documentAttribute.flags |= 4;
                    break;
                }
                i2++;
            }
            TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
            tL_messages_messages.messages.add(fc7Var2.k);
            en7.a0(i).l1(-1, 0, fc7Var.r1 ? 1 : 0, fc7.E0(fc7Var2.k), 0L, tL_messages_messages, false);
            xw7.f(i).k(xw7.o0, Long.valueOf(fc7.E0(fc7Var2.k)), ho4.t(fc7Var2));
        }
    }

    private final void b() {
        ((uz6) this.b).e1(5, true, false, false, new rd((boolean[]) this.c, (ArrayList[]) this.d, (ly6) this.e, (byte) 27));
    }

    private final void c() {
        uz6 uz6Var = (uz6) this.b;
        String[] strArr = (String[]) this.c;
        rz6 rz6Var = (rz6) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        for (String str : strArr) {
            if (uz6Var.C1.get(str) != null) {
                return;
            }
        }
        rz6Var.c(null, arrayList);
    }

    private final void d() {
        String str = (String) this.e;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.c;
        taa taaVar = (taa) this.d;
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
        taaVar.a(arrayList3);
    }

    private final void e() {
        i57 i57Var = (i57) this.b;
        mo9 mo9Var = (mo9) this.c;
        try {
            mo9Var.m(i57Var.b((g47) this.d, (rq6) this.e));
        } catch (RuntimeException e) {
            mo9Var.l(e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0119  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29, types: [java.lang.String, vd] */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v60, types: [byte[], java.io.Serializable] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ?? r11;
        boolean z;
        ?? r3;
        int b;
        kp6 kp6Var;
        ArrayList arrayList;
        kp6 kp6Var2;
        byte b2;
        ?? r5;
        String a0;
        int i;
        int i2;
        int i3;
        char c;
        String G;
        int i4;
        Bitmap bitmap;
        Bundle bundle;
        lv5 lv5Var;
        Object[] objArr;
        Object[] objArr2;
        x07 x07Var;
        CharSequence charSequence;
        char c2;
        CharSequence charSequence2;
        byte b3 = 17;
        byte b4 = 10;
        int i5 = -1;
        switch (this.a) {
            case 0:
                jg5 jg5Var = (jg5) this.b;
                HashSet hashSet = (HashSet) this.c;
                ze2 ze2Var = (ze2) this.d;
                String str = (String) this.e;
                jg5Var.getClass();
                TLMethod_users_getRequirementsToContact tLMethod_users_getRequirementsToContact = new TLMethod_users_getRequirementsToContact();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    long longValue = l.longValue();
                    if (ze2Var != null) {
                        ze2Var.u(longValue);
                    }
                    arrayList2.add(pk7.u1(jg5Var.a).Z1(l));
                    ArrayList<TLRPC.InputUser> arrayList5 = tLMethod_users_getRequirementsToContact.id;
                    pk7 u1 = pk7.u1(jg5Var.a);
                    arrayList5.add(u1.s1(u1.Z1(l)));
                }
                n25 n25Var = new n25((Object) jg5Var, (Object) arrayList2, (Object) arrayList3, (Object) arrayList4, (Object) str, (byte) 7);
                if (znc.h(jg5Var.a).p()) {
                    n25Var.run();
                    return;
                } else {
                    ConnectionsManager.getInstance(jg5Var.a).sendRequest(tLMethod_users_getRequirementsToContact, new jd5(arrayList2, arrayList3, n25Var, (byte) 0));
                    return;
                }
            case 1:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                n25 n25Var2 = (n25) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i6 = 0; i6 < Math.min(arrayList6.size(), vector.objects.size()); i6++) {
                        if (vector.objects.get(i6) instanceof TL_account.requirementToContactPremium) {
                            arrayList7.add(Long.valueOf(((TLRPC.User) arrayList6.get(i6)).id));
                        }
                    }
                }
                n25Var2.run();
                return;
            case 2:
                tf5 tf5Var = (tf5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                jg5 jg5Var2 = tf5Var.f;
                k5 k5Var = jg5Var2.j1;
                fe5 fe5Var = jg5Var2.h1;
                gu5 gu5Var = tf5Var.d;
                if (gu5Var != null) {
                    fe5Var.L0 = gu5Var;
                    fe5Var.r1 = null;
                    fe5Var.s1 = null;
                    tf5Var.d = null;
                }
                if (tL_error == null) {
                    pk7 u12 = pk7.u1(k5Var.a);
                    int i7 = k5Var.a;
                    int i8 = k5Var.a;
                    TLRPC.User Z1 = u12.Z1(Long.valueOf(znc.h(i7).e()));
                    if (Z1 == null) {
                        Z1 = znc.h(i8).f();
                        if (Z1 == null) {
                            return;
                        }
                        r11 = 0;
                        pk7.u1(i8).l4(Z1, false, false);
                    } else {
                        r11 = 0;
                        znc.h(i8).v(Z1);
                    }
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize y = uf4.y(arrayList8, xw7.f2, r11, null, r11);
                    TLRPC.PhotoSize y2 = uf4.y(arrayList8, 800, r11, null, r11);
                    TLRPC.VideoSize videoSize = tL_photos_photo.photo.video_sizes.isEmpty() ? null : tL_photos_photo.photo.video_sizes.get(r11);
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    Z1.photo = tL_userProfilePhoto;
                    tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                    if (y != null) {
                        tL_userProfilePhoto.photo_small = y.location;
                    }
                    if (y2 != null) {
                        tL_userProfilePhoto.photo_big = y2.location;
                    }
                    if (y == null || tf5Var.c == null) {
                        z = true;
                    } else {
                        uf4.I(jg5Var2.a);
                        File M = uf4.M(y, null, true, true);
                        uf4.I(jg5Var2.a);
                        uf4.M(tf5Var.c, null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tf5Var.c.volume_id);
                        sb.append("_");
                        String l2 = nu9.l(sb, tf5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        String l3 = nu9.l(sb2, y.location.local_id, "@50_50");
                        z = true;
                        fu5.z().P(l2, l3, gu5.l(jg5Var2.a, 1, Z1));
                    }
                    if (y2 != null && tf5Var.b != null) {
                        uf4.I(jg5Var2.a);
                        File M2 = uf4.M(y2, null, z, z);
                        uf4.I(jg5Var2.a);
                        uf4.M(tf5Var.b, null, z, z).renameTo(M2);
                    }
                    if (videoSize != null && str2 != null) {
                        uf4.I(jg5Var2.a);
                        new File(str2).renameTo(uf4.M(videoSize, "mp4", z, z));
                    }
                    pk7.u1(i8).U0(Z1.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(Z1);
                    en7.a0(i8).q1(arrayList9, null, false, true);
                    TLRPC.User Z12 = pk7.u1(i8).Z1(Long.valueOf(tf5Var.e));
                    gu5 l4 = gu5.l(i8, 0, Z12);
                    gu5 l5 = gu5.l(i8, 1, Z12);
                    if (gu5.e(tf5Var.b) == null) {
                        l5 = gu5.e(tf5Var.c);
                    }
                    fe5Var.setCreateThumbFromParent(false);
                    fe5Var.H(null, l4, l5, true);
                    tf5Var.c = null;
                    tf5Var.b = null;
                    bm.Z3(jg5Var2.F1);
                    tf5Var.a(1.0f);
                }
                xw7 f = xw7.f(k5Var.a);
                int i9 = pk7.w5;
                f.k(2, Integer.valueOf(pk7.w5));
                xw7.f(k5Var.a).k(49, new Object[0]);
                znc.h(k5Var.a).u(true);
                return;
            case 3:
                ((uj5) this.b).d0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                return;
            case 4:
                jk5 jk5Var = (jk5) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                String str3 = (String) this.e;
                jk5Var.d = arrayList10;
                jk5Var.e = arrayList11;
                jk5Var.f();
                kk5 kk5Var = jk5Var.r;
                kk5Var.b.d.setVisibility(8);
                kk5Var.b.e.setText(wi6.a0(null, null, 2131752073, str3));
                kk5Var.b.e(false, true);
                return;
            case 5:
                pk5 pk5Var = (pk5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLMethod_channels_getParticipants tLMethod_channels_getParticipants = (TLMethod_channels_getParticipants) this.e;
                teb tebVar = pk5Var.p1;
                kp6 kp6Var3 = pk5Var.Q1;
                kp6 kp6Var4 = pk5Var.R1;
                ArrayList arrayList12 = pk5Var.N1;
                if (tL_error2 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                    pk7.u1(pk5Var.a).m4(tL_channels_channelParticipants.users, false);
                    pk7.u1(pk5Var.a).f4(tL_channels_channelParticipants.chats, false);
                    long e = znc.h(pk5Var.a).e();
                    int i10 = 0;
                    while (true) {
                        if (i10 < tL_channels_channelParticipants.participants.size()) {
                            if (fc7.F1(tL_channels_channelParticipants.participants.get(i10).peer) == e) {
                                tL_channels_channelParticipants.participants.remove(i10);
                            } else {
                                i10++;
                            }
                        }
                    }
                    pk5Var.K1--;
                    if (tLMethod_channels_getParticipants.filter instanceof TLRPC.TL_channelParticipantsContacts) {
                        arrayList = pk5Var.O1;
                        kp6Var = kp6Var4;
                    } else {
                        kp6Var = kp6Var3;
                        arrayList = arrayList12;
                    }
                    arrayList.clear();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    int size = tL_channels_channelParticipants.participants.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i11);
                        kp6Var.k(fc7.F1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList12.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        long F1 = fc7.F1(((TLRPC.ChannelParticipant) arrayList12.get(i12)).peer);
                        boolean z2 = kp6Var4.f(F1) != null || ((kp6Var2 = pk5Var.U1) != null && kp6Var2.h(F1) >= 0);
                        TLRPC.User Z13 = pk7.u1(pk5Var.a).Z1(Long.valueOf(F1));
                        if ((Z13 != null && Z13.bot) || moc.z(Z13)) {
                            z2 = true;
                        }
                        if (z2) {
                            arrayList12.remove(i12);
                            kp6Var3.l(F1);
                            i12--;
                            size2--;
                        }
                        i12++;
                    }
                    try {
                        if (pk5Var.M1.participants_count <= 200) {
                            Collections.sort(arrayList, new ph2(pk5Var, ConnectionsManager.getInstance(pk5Var.a).getCurrentTime(), (byte) 1));
                        }
                    } catch (Exception e2) {
                        r3 = 1;
                        zf4.g(e2, true);
                    }
                }
                r3 = 1;
                if (pk5Var.K1 <= 0) {
                    pk5Var.S1 = false;
                    pk5Var.T1 = r3;
                    if (pk5Var.g2 == r3) {
                        b = r3;
                    } else {
                        ai9 ai9Var = pk5Var.l1;
                        b = ai9Var != null ? ai9Var.b() - r3 : 0;
                    }
                    pk5Var.F0(b);
                    if (arrayList12.isEmpty()) {
                        pk5Var.X1 = r3;
                        pk5Var.I0();
                    }
                }
                pk5Var.K0();
                ai9 ai9Var2 = pk5Var.l1;
                if (ai9Var2 != null) {
                    ai9Var2.f();
                    if (tebVar != null && pk5Var.l1.b() == 0 && pk5Var.T1) {
                        tebVar.e(false, true);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ((fu5) this.b).P((String) this.e, (String) this.c, (gu5) this.d);
                return;
            case 7:
                j36 j36Var = (j36) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = (TLMethod_messages_importChatInvite) this.e;
                e eVar = j36Var.j1;
                if (eVar == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error3 != null) {
                    "USER_ALREADY_PARTICIPANT".equals(tL_error3.text);
                    dk.c0(j36Var.a, tL_error3, eVar, tLMethod_messages_importChatInvite, new Object[0]);
                    return;
                }
                if (updates == null || updates.chats.isEmpty()) {
                    return;
                }
                TLRPC.Chat chat = updates.chats.get(0);
                chat.left = false;
                chat.kicked = false;
                pk7.u1(j36Var.a).m4(updates.users, false);
                pk7.u1(j36Var.a).f4(updates.chats, false);
                long j = chat.id;
                boolean z3 = !bf2.V(chat);
                Bundle k = j47.k(j, "chat_id");
                pk7 u13 = pk7.u1(j36Var.a);
                e eVar2 = j36Var.j1;
                if (u13.C(k, eVar2, null, null)) {
                    eVar2.presentFragment(new i36(j36Var, k, z3, j), eVar2 instanceof zv1);
                    return;
                }
                return;
            case 8:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                n86 n86Var = (n86) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                String str4 = LaunchActivity.G1;
                try {
                    n86Var.run();
                } catch (Exception e3) {
                    zf4.g(e3, true);
                }
                if (!(tLObject4 instanceof TLRPC.TL_langPackLanguage)) {
                    if (tL_error4 != null) {
                        if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error4.text)) {
                            launchActivity.G0(dk.K(launchActivity, null, wi6.M0(2131748713, null)));
                            return;
                        }
                        launchActivity.G0(dk.K(launchActivity, null, wi6.M0(2131751061, null) + "\n" + tL_error4.text));
                        return;
                    }
                    return;
                }
                TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) tLObject4;
                Pattern pattern = dk.a;
                tL_langPackLanguage.lang_code = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                tL_langPackLanguage.plural_code = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                String str5 = tL_langPackLanguage.base_lang_code;
                if (str5 != null) {
                    tL_langPackLanguage.base_lang_code = str5.replace('-', '_').toLowerCase();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                if (wi6.D0().B.c.equals(tL_langPackLanguage.lang_code)) {
                    alertDialog$Builder.a.S = wi6.M0(2131748726, null);
                    a0 = wi6.a0("LanguageSame", null, 2131748717, tL_langPackLanguage.name);
                    alertDialog$Builder.g(wi6.M0(2131747424, null), null);
                    alertDialog$Builder.h(wi6.M0(2131745573, null), new ke(launchActivity, (byte) 1));
                } else if (tL_langPackLanguage.strings_count == 0) {
                    alertDialog$Builder.a.S = wi6.M0(2131748714, null);
                    a0 = wi6.a0("LanguageUnknownCustomAlert", null, 2131748715, tL_langPackLanguage.name);
                    alertDialog$Builder.g(wi6.M0(2131747424, null), null);
                } else {
                    alertDialog$Builder.a.S = wi6.M0(2131748716, null);
                    boolean z4 = tL_langPackLanguage.official;
                    String str6 = tL_langPackLanguage.name;
                    int i13 = tL_langPackLanguage.translated_count;
                    int i14 = tL_langPackLanguage.strings_count;
                    if (z4) {
                        Object[] objArr3 = {str6, Integer.valueOf((int) Math.ceil((i13 / i14) * 100.0f))};
                        r5 = 0;
                        a0 = wi6.a0("LanguageAlert", null, 2131748725, objArr3);
                        b2 = 2;
                    } else {
                        Integer valueOf = Integer.valueOf((int) Math.ceil((i13 / i14) * 100.0f));
                        b2 = 2;
                        Object[] objArr4 = {str6, valueOf};
                        r5 = 0;
                        a0 = wi6.a0("LanguageCustomAlert", null, 2131748722, objArr4);
                    }
                    alertDialog$Builder.j(wi6.M0(2131752527, r5), new o(tL_langPackLanguage, launchActivity, b2));
                    alertDialog$Builder.g(wi6.M0(2131752564, r5), r5);
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.W2(a0));
                int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '[');
                if (indexOf != -1) {
                    int i15 = indexOf + 1;
                    i = TextUtils.indexOf((CharSequence) spannableStringBuilder, ']', i15);
                    if (i != -1) {
                        spannableStringBuilder.delete(i, i + 1);
                        spannableStringBuilder.delete(indexOf, i15);
                    }
                } else {
                    i = -1;
                }
                if (indexOf == -1 || i == -1) {
                    i2 = 1;
                } else {
                    i2 = 1;
                    spannableStringBuilder.setSpan(new si(tL_langPackLanguage.translations_url, alertDialog$Builder), indexOf, i - 1, 33);
                }
                TextView textView = new TextView(launchActivity);
                textView.setText(spannableStringBuilder);
                textView.setTextSize(i2, 16.0f);
                r1c.G(textView, p0c.e5, null);
                r1c.C(textView, p0c.f5, null);
                textView.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
                textView.setMovementMethod(new xl((byte) 0));
                r1c.X(textView, p0c.d5, null);
                alertDialog$Builder.n(textView);
                launchActivity.G0(alertDialog$Builder);
                return;
            case 9:
                de deVar = (de) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                x8 x8Var = (x8) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                String str7 = LaunchActivity.G1;
                try {
                    deVar.dismiss();
                } catch (Exception unused) {
                }
                if (tLObject5 instanceof TLRPC.TL_authorization) {
                    return;
                }
                bm.g3(new ek5(x8Var, tL_error5, (byte) 24));
                return;
            case 10:
                oc6 oc6Var = (oc6) this.b;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                oc6Var.E = false;
                oc6Var.M = tL_chatInviteExported.link;
                if (tL_error6 == null) {
                    TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject6;
                    ArrayList<TLRPC.User> arrayList13 = tL_chatInviteExported.importers;
                    if (arrayList13 == null) {
                        arrayList13 = new ArrayList<>(3);
                        tL_chatInviteExported.importers = arrayList13;
                    }
                    arrayList13.clear();
                    for (int i16 = 0; i16 < tL_messages_chatInviteImporters.users.size(); i16++) {
                        tL_chatInviteExported.importers.addAll(tL_messages_chatInviteImporters.users);
                    }
                    oc6Var.e(tL_chatInviteExported.usage, tL_chatInviteExported.importers, true);
                    return;
                }
                return;
            case 11:
                jd6 jd6Var = (jd6) this.b;
                e eVar3 = (e) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.d;
                i33.e(eVar3.getContext(), jd6Var.b, userArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new w85(jd6Var, userArr, b4), eVar3.getResourceProvider(), jd6.d());
                return;
            case 12:
                ((gd6) this.b).A0((TLObject) this.d, (HashSet) this.c, (TLRPC.TL_error) this.e);
                return;
            case 13:
                qk6 qk6Var = (qk6) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                qk6Var.getMessagesController().m4(arrayList14, true);
                qk6Var.getMessagesController().f4(arrayList15, true);
                Utilities.d.b(new mk6(qk6Var, arrayList16, (byte) 0));
                return;
            case 14:
                n48 n48Var = (n48) this.b;
                View view = (View) this.c;
                EditText editText = (EditText) this.d;
                c00 c00Var = (c00) this.e;
                n48Var.a(0.0f);
                view.setTag(R.id.timeout_callback, null);
                if (editText != null) {
                    editText.post(new n86(editText, c00Var, b3));
                    return;
                }
                return;
            case 15:
                sm6 sm6Var = (sm6) this.b;
                String str8 = (String) this.e;
                String str9 = (String) this.c;
                TLMethod_auth_recoverPassword tLMethod_auth_recoverPassword = (TLMethod_auth_recoverPassword) this.d;
                byte[] k1 = str8 != null ? bm.k1(str8) : null;
                rm6 rm6Var = new rm6(sm6Var, str8, str9, (byte) 0);
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = sm6Var.s.new_algo;
                if (!(passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
                    TLRPC.TL_error tL_error7 = new TLRPC.TL_error();
                    tL_error7.text = "PASSWORD_HASH_INVALID";
                    rm6Var.run(null, tL_error7);
                    return;
                }
                if (str8 != null) {
                    tLMethod_auth_recoverPassword.new_settings.new_password_hash = x2a.b(k1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                    if (tLMethod_auth_recoverPassword.new_settings.new_password_hash == null) {
                        TLRPC.TL_error tL_error8 = new TLRPC.TL_error();
                        tL_error8.text = "ALGO_INVALID";
                        rm6Var.run(null, tL_error8);
                    }
                }
                i3 = ((e) sm6Var.H).currentAccount;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod_auth_recoverPassword, rm6Var, 10);
                return;
            case 16:
                gn6 gn6Var = (gn6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str10 = (String) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.d;
                cp6 cp6Var = gn6Var.E;
                cp6Var.H1(false, true);
                gn6Var.n = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("emailCode", str10);
                    bundle2.putString("password", gn6Var.h);
                    cp6Var.T1(9, true, bundle2, false);
                    return;
                }
                if (tL_error9 == null || tL_error9.text.startsWith("CODE_INVALID")) {
                    gn6Var.n(true);
                    return;
                }
                if (!tL_error9.text.startsWith("FLOOD_WAIT")) {
                    cp6Var.I1(wi6.M0(2131745660, null), tL_error9.text);
                    return;
                }
                int intValue = Utilities.z(tL_error9.text).intValue();
                if (intValue < 60) {
                    c = 0;
                    G = wi6.G(intValue, "Seconds", new Object[0]);
                } else {
                    c = 0;
                    G = wi6.G(intValue / 60, "Minutes", new Object[0]);
                }
                String M0 = wi6.M0(2131745660, null);
                Object[] objArr5 = new Object[1];
                objArr5[c] = G;
                cp6Var.I1(M0, wi6.a0("FloodWaitTime", null, 2131750637, objArr5));
                return;
            case 17:
                fo6 fo6Var = (fo6) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                Bundle bundle3 = (Bundle) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                cp6 cp6Var2 = fo6Var.v0;
                fo6Var.g0 = false;
                if (tL_error10 == null) {
                    fo6Var.r0 = bundle3;
                    if (tLObject8 instanceof TLRPC.TL_auth_sentCode) {
                        TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject8;
                        fo6Var.s0 = tL_auth_sentCode;
                        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                            fo6Var.j0 = 17;
                        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                            fo6Var.j0 = 16;
                        }
                        cp6Var2.y1(bundle3, tL_auth_sentCode, true);
                    } else if (tLObject8 instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
                        TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) tLObject8;
                        bundle3.putString("product", tL_auth_sentCodePaymentRequired.store_product);
                        bundle3.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
                        bundle3.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
                        bundle3.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
                        bundle3.putString("currency", tL_auth_sentCodePaymentRequired.currency);
                        bundle3.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
                        bundle3.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
                        cp6Var2.T1(18, true, bundle3, true);
                    }
                } else {
                    String str11 = tL_error10.text;
                    if (str11 != null) {
                        if (str11.contains("PHONE_NUMBER_INVALID")) {
                            cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131748851, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                            cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131748855, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                            fo6Var.c(true);
                            cp6Var2.T1(0, true, null, true);
                            cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, null));
                        } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                            cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131750638, null));
                        } else if (tL_error10.code != -1000) {
                            cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131751061, null) + "\n" + tL_error10.text);
                        }
                    }
                }
                fo6Var.z(false);
                return;
            case 18:
                ((ko6) this.b).n((String) this.e, (String) this.c, (String) this.d);
                return;
            case 19:
                ko6 ko6Var = (ko6) this.b;
                jz8 jz8Var = (jz8) this.c;
                zh3 zh3Var = (zh3) this.d;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                cp6 cp6Var3 = ko6Var.w;
                cp6Var3.e = true;
                mj0.h().c(jz8Var.c, new dx(zh3Var, b4));
                mj0.h().h = new jo6(zh3Var, (byte) 0);
                mj0 h = mj0.h();
                Activity parentActivity = cp6Var3.getParentActivity();
                i4 = ((e) cp6Var3).currentAccount;
                k5 a = k5.a(i4);
                a57 a57Var = new a57((byte) 7, (boolean) (null == true ? 1 : 0));
                a57Var.Y(jz8Var);
                h.k(parentActivity, a, tL_inputStorePaymentAuthCode, Collections.singletonList(a57Var.c()));
                return;
            case 20:
                bp6 bp6Var = (bp6) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                String str12 = (String) this.e;
                bp6Var.N = false;
                cp6 cp6Var4 = bp6Var.j0;
                cp6Var4.U1(false, true);
                if (tL_error11 != null) {
                    cp6Var4.I1(wi6.M0(2131745660, null), tL_error11.text);
                    return;
                }
                TL_account.Password password = (TL_account.Password) tLObject9;
                if (!TwoStepVerificationActivity.b0(password, true)) {
                    dk.u0(cp6Var4.getParentActivity(), wi6.M0(2131743297, "UpdateAppAlert"), true);
                    return;
                }
                Bundle bundle4 = new Bundle();
                SerializedData serializedData = new SerializedData(password.getObjectSize());
                password.serializeToStream(serializedData);
                bundle4.putString("password", Utilities.f(serializedData.toByteArray()));
                bundle4.putString("phoneFormated", str12);
                cp6Var4.T1(6, true, bundle4, false);
                return;
            case 21:
                bu6 bu6Var = (bu6) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                boolean[] zArr2 = (boolean[]) this.e;
                zArr[0] = true;
                bm.r(bu6Var.R);
                for (int i17 = 0; i17 < arrayList17.size(); i17++) {
                    ((TL_stories.StoryItem) arrayList17.get(i17)).pinned = zArr2[i17];
                }
                bu6Var.getMessagesController().Q1().q0(bu6Var.e, arrayList17, false);
                return;
            case 22:
                try {
                    bm.g3(new hd5(this.b, (String) this.c, (Serializable) MediaController.getWaveform((String) this.e), this.d, (byte) 23));
                    return;
                } catch (Exception e4) {
                    zf4.g(e4, true);
                    return;
                }
            case 23:
                a();
                return;
            case 24:
                uz6 uz6Var = (uz6) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                ArrayList arrayList18 = uz6Var.H1;
                if (tL_error12 == null && (tLObject10 instanceof TLRPC.TL_messages_reactions)) {
                    TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject10;
                    arrayList18.clear();
                    arrayList18.addAll(tL_messages_reactions.reactions);
                    uz6.X1(sharedPreferences, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                    uz6Var.getNotificationCenter().k(xw7.n3, 0L);
                }
                uz6Var.K1 = false;
                return;
            case 25:
                b();
                return;
            case 26:
                c();
                return;
            case 27:
                d();
                return;
            case 28:
                e();
                return;
            default:
                j80 j80Var = (j80) this.b;
                AtomicInteger atomicInteger = (AtomicInteger) this.c;
                ArrayList arrayList19 = (ArrayList) this.d;
                ArrayList arrayList20 = (ArrayList) this.e;
                if (atomicInteger.incrementAndGet() == arrayList19.size()) {
                    ArrayList arrayList21 = new ArrayList();
                    int i18 = 0;
                    while (i18 < arrayList20.size()) {
                        cf6 cf6Var = (cf6) arrayList20.get(i18);
                        if (cf6Var != null) {
                            try {
                                bitmap = (Bitmap) v1f.a(cf6Var);
                            } catch (CancellationException | ExecutionException e5) {
                                synchronized (rtd.a) {
                                    Log.d("MediaSessionLegacyStub", rtd.a("Failed to get bitmap", e5));
                                }
                            }
                            p07 p07Var = (p07) arrayList19.get(i18);
                            int i19 = r96.a;
                            String str13 = !p07Var.a.equals("") ? null : p07Var.a;
                            x07 x07Var2 = p07Var.d;
                            Bitmap bitmap2 = bitmap == null ? bitmap : null;
                            bundle = x07Var2.K;
                            CharSequence charSequence3 = x07Var2.a;
                            CharSequence charSequence4 = x07Var2.g;
                            CharSequence charSequence5 = x07Var2.f;
                            lv5Var = x07Var2.L;
                            Integer num = x07Var2.J;
                            Integer num2 = x07Var2.q;
                            if (bundle != null) {
                                bundle = new Bundle(bundle);
                            }
                            objArr = num2 == null && num2.intValue() != i5;
                            objArr2 = num == null;
                            if (!objArr == true || objArr2 == true) {
                                if (bundle == null) {
                                    bundle = new Bundle();
                                }
                                if (objArr == true) {
                                    x07Var = x07Var2;
                                } else {
                                    num2.getClass();
                                    x07Var = x07Var2;
                                    bundle.putLong("android.media.extra.BT_FOLDER_TYPE", r96.a(num2.intValue()));
                                }
                                if (objArr2 != false) {
                                    num.getClass();
                                    bundle.putLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", num.intValue());
                                }
                            } else {
                                x07Var = x07Var2;
                            }
                            if (!lv5Var.isEmpty()) {
                                if (bundle == null) {
                                    bundle = new Bundle();
                                }
                                bundle.putStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST", new ArrayList<>(lv5Var));
                            }
                            x07 x07Var3 = x07Var;
                            charSequence = x07Var3.e;
                            if (charSequence == null) {
                                if (bundle == null) {
                                    bundle = new Bundle();
                                }
                                bundle.putCharSequence("androidx.media3.mediadescriptioncompat.title", charSequence3);
                            } else {
                                CharSequence[] charSequenceArr = new CharSequence[3];
                                int i20 = 0;
                                int i21 = 0;
                                for (int i22 = 3; i20 < i22; i22 = 3) {
                                    String[] strArr = z07.d;
                                    if (i21 < strArr.length) {
                                        int i23 = i21 + 1;
                                        String str14 = strArr[i21];
                                        str14.getClass();
                                        switch (str14.hashCode()) {
                                            case -1853648227:
                                                if (str14.equals("android.media.metadata.ARTIST")) {
                                                    c2 = 0;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            case -1850878751:
                                                if (str14.equals("android.media.metadata.AUTHOR")) {
                                                    c2 = 1;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            case -1224124471:
                                                if (str14.equals("android.media.metadata.WRITER")) {
                                                    c2 = 2;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            case 194702059:
                                                if (str14.equals("android.media.metadata.DISPLAY_SUBTITLE")) {
                                                    c2 = 3;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            case 1058837545:
                                                if (str14.equals("android.media.metadata.DISPLAY_DESCRIPTION")) {
                                                    c2 = 4;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            case 1684534006:
                                                if (str14.equals("android.media.metadata.COMPOSER")) {
                                                    c2 = 5;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            case 1879671865:
                                                if (str14.equals("android.media.metadata.ALBUM")) {
                                                    c2 = 6;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            case 1897146402:
                                                if (str14.equals("android.media.metadata.TITLE")) {
                                                    c2 = 7;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            case 1965214221:
                                                if (str14.equals("android.media.metadata.ALBUM_ARTIST")) {
                                                    c2 = '\b';
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            default:
                                                c2 = 65535;
                                                break;
                                        }
                                        switch (c2) {
                                            case 0:
                                                charSequence2 = x07Var3.b;
                                                break;
                                            case 1:
                                            default:
                                                charSequence2 = null;
                                                break;
                                            case 2:
                                                charSequence2 = x07Var3.A;
                                                break;
                                            case 3:
                                                charSequence2 = charSequence5;
                                                break;
                                            case 4:
                                                charSequence2 = charSequence4;
                                                break;
                                            case 5:
                                                charSequence2 = x07Var3.B;
                                                break;
                                            case 6:
                                                charSequence2 = x07Var3.c;
                                                break;
                                            case 7:
                                                charSequence2 = charSequence3;
                                                break;
                                            case '\b':
                                                charSequence2 = x07Var3.d;
                                                break;
                                        }
                                        if (!TextUtils.isEmpty(charSequence2)) {
                                            charSequenceArr[i20] = charSequence2;
                                            i20++;
                                        }
                                        i21 = i23;
                                    } else {
                                        charSequence = charSequenceArr[0];
                                        charSequence5 = charSequenceArr[1];
                                        charSequence4 = charSequenceArr[2];
                                    }
                                }
                                charSequence = charSequenceArr[0];
                                charSequence5 = charSequenceArr[1];
                                charSequence4 = charSequenceArr[2];
                            }
                            arrayList21.add(new y47(new xz6(str13, charSequence, charSequence5, charSequence4, bitmap2, x07Var3.n, bundle, p07Var.f.a), i18 != -1 ? -1L : i18));
                            i18++;
                            i5 = -1;
                        }
                        bitmap = null;
                        p07 p07Var2 = (p07) arrayList19.get(i18);
                        int i192 = r96.a;
                        if (!p07Var2.a.equals("")) {
                        }
                        x07 x07Var22 = p07Var2.d;
                        if (bitmap == null) {
                        }
                        bundle = x07Var22.K;
                        CharSequence charSequence32 = x07Var22.a;
                        CharSequence charSequence42 = x07Var22.g;
                        CharSequence charSequence52 = x07Var22.f;
                        lv5Var = x07Var22.L;
                        Integer num3 = x07Var22.J;
                        Integer num22 = x07Var22.q;
                        if (bundle != null) {
                        }
                        if (num22 == null) {
                        }
                        if (num3 == null) {
                        }
                        if (objArr == true) {
                        }
                        if (bundle == null) {
                        }
                        if (objArr == true) {
                        }
                        if (objArr2 != false) {
                        }
                        if (!lv5Var.isEmpty()) {
                        }
                        x07 x07Var32 = x07Var;
                        charSequence = x07Var32.e;
                        if (charSequence == null) {
                        }
                        arrayList21.add(new y47(new xz6(str13, charSequence, charSequence52, charSequence42, bitmap2, x07Var32.n, bundle, p07Var2.f.a), i18 != -1 ? -1L : i18));
                        i18++;
                        i5 = -1;
                    }
                    ((z57) j80Var.e).p.Z(arrayList21);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ hd5(gn6 gn6Var, TLObject tLObject, String str, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = gn6Var;
        this.c = tLObject;
        this.e = str;
        this.d = tL_error;
    }

    public /* synthetic */ hd5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ hd5(Object obj, String str, Serializable serializable, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.e = str;
        this.c = serializable;
        this.d = obj2;
    }

    public /* synthetic */ hd5(String str, ArrayList arrayList, ArrayList arrayList2, taa taaVar) {
        this.a = (byte) 27;
        this.e = str;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = taaVar;
    }
}
