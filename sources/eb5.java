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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ eb5(qb5 qb5Var, o61 o61Var, int[] iArr, o61 o61Var2) {
        this.a = (byte) 0;
        this.b = qb5Var;
        this.c = o61Var;
        this.e = iArr;
        this.d = o61Var2;
    }

    private final void a() {
        MediaController mediaController = (MediaController) this.b;
        String str = (String) this.c;
        byte[] bArr = (byte[]) this.d;
        xa7 xa7Var = (xa7) this.e;
        ConcurrentHashMap concurrentHashMap = MediaController.J1;
        xa7 xa7Var2 = (xa7) mediaController.d0.remove(str);
        if (xa7Var2 != null) {
            int i = xa7Var2.K1;
            if (bArr == null || xa7Var2.F0() == null) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= xa7Var2.F0().attributes.size()) {
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = xa7Var2.F0().attributes.get(i2);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    documentAttribute.waveform = bArr;
                    documentAttribute.flags |= 4;
                    break;
                }
                i2++;
            }
            TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
            tL_messages_messages.messages.add(xa7Var2.k);
            wl7.a0(i).k1(-1, 0, xa7Var.r1 ? 1 : 0, xa7.B0(xa7Var2.k), 0L, tL_messages_messages, false);
            ov7.f(i).k(ov7.o0, Long.valueOf(xa7.B0(xa7Var2.k)), go4.t(xa7Var2));
        }
    }

    private final void b() {
        my6 my6Var = (my6) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        SharedPreferences sharedPreferences = (SharedPreferences) this.e;
        ArrayList arrayList = my6Var.H1;
        if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_reactions)) {
            TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject;
            arrayList.clear();
            arrayList.addAll(tL_messages_reactions.reactions);
            my6.W1(sharedPreferences, tL_messages_reactions.hash, tL_messages_reactions.reactions);
            my6Var.getNotificationCenter().k(ov7.k3, 0L);
        }
        my6Var.K1 = false;
    }

    private final void c() {
        ((my6) this.b).d1(5, true, false, false, new rd((boolean[]) this.c, (ArrayList[]) this.d, (gx6) this.e, (byte) 27));
    }

    private final void d() {
        my6 my6Var = (my6) this.b;
        String[] strArr = (String[]) this.c;
        jy6 jy6Var = (jy6) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        for (String str : strArr) {
            if (my6Var.C1.get(str) != null) {
                return;
            }
        }
        jy6Var.i(null, arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:306:0x088c, code lost:
    
        if (klc.z(r11) != false) goto L259;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean z2;
        int b;
        ro6 ro6Var;
        ArrayList arrayList;
        boolean z3;
        ro6 ro6Var2;
        String a0;
        int i;
        int i2;
        int i3;
        byte b2 = 9;
        byte b3 = 16;
        byte b4 = 10;
        byte b5 = 2;
        boolean z4 = true;
        z4 = true;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        switch (this.a) {
            case 0:
                qb5 qb5Var = (qb5) this.b;
                o61 o61Var = (o61) this.c;
                int[] iArr = (int[]) this.e;
                o61 o61Var2 = (o61) this.d;
                boolean a = qb5Var.a();
                o61Var.setText(fi6.M0(iArr[0] == 2 ? 2131742461 : 2131742721, null));
                if (!a && !qb5Var.d) {
                    int i4 = iArr[0];
                    z = true;
                    if (i4 == 1 || i4 == 2) {
                        z2 = true;
                        o61Var.setEnabled(z2);
                        if (!a || qb5Var.d) {
                            z = false;
                        }
                        o61Var2.setEnabled(z);
                        break;
                    }
                } else {
                    z = true;
                }
                z2 = false;
                o61Var.setEnabled(z2);
                if (!a) {
                }
                z = false;
                o61Var2.setEnabled(z);
                break;
            case 1:
                sf5 sf5Var = (sf5) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                TL_update.TL_updateGroupCall tL_updateGroupCall = (TL_update.TL_updateGroupCall) this.e;
                k5 k5Var = sf5Var.j1;
                ze2 ze2Var = new ze2();
                sf5Var.P2 = ze2Var;
                ze2Var.b = new TLRPC.TL_groupCall();
                ze2 ze2Var2 = sf5Var.P2;
                TLRPC.GroupCall groupCall = ze2Var2.b;
                groupCall.participants_count = 0;
                groupCall.version = 1;
                groupCall.can_start_video = true;
                groupCall.can_change_join_muted = true;
                ze2Var2.c = chat == null ? 0L : chat.id;
                groupCall.schedule_date = sf5Var.Y3;
                groupCall.flags |= 128;
                ze2Var2.C = k5Var;
                ze2Var2.y(inputPeer);
                ze2 ze2Var3 = sf5Var.P2;
                TLRPC.GroupCall groupCall2 = ze2Var3.b;
                TLRPC.GroupCall groupCall3 = tL_updateGroupCall.call;
                groupCall2.access_hash = groupCall3.access_hash;
                groupCall2.id = groupCall3.id;
                ze2Var3.f();
                yf5 yf5Var = sf5Var.d4;
                ze2 ze2Var4 = sf5Var.P2;
                yf5Var.c = ze2Var4;
                sf5Var.P3.setGroupCall(ze2Var4);
                ai5 ai5Var = sf5Var.c4;
                ze2 ze2Var5 = sf5Var.P2;
                ai5Var.c = ze2Var5;
                sf5Var.R1.I0(k5Var.a, ze2Var5.h(false));
                ij7 s1 = ij7.s1(k5Var.a);
                ze2 ze2Var6 = sf5Var.P2;
                s1.i4(ze2Var6.c, ze2Var6);
                break;
            case 2:
                sf5 sf5Var2 = (sf5) this.b;
                HashSet hashSet = (HashSet) this.c;
                ze2 ze2Var7 = (ze2) this.d;
                String str = (String) this.e;
                sf5Var2.getClass();
                TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    long longValue = l.longValue();
                    if (ze2Var7 != null) {
                        ze2Var7.u(longValue);
                    }
                    arrayList2.add(ij7.s1(sf5Var2.a).X1(l));
                    ArrayList<TLRPC.InputUser> arrayList5 = getrequirementstocontact.id;
                    ij7 s12 = ij7.s1(sf5Var2.a);
                    arrayList5.add(s12.q1(s12.X1(l)));
                }
                j25 j25Var = new j25((Object) sf5Var2, (Object) arrayList2, (Object) arrayList3, (Object) arrayList4, (Object) str, (byte) 6);
                if (wkc.h(sf5Var2.a).p()) {
                    j25Var.run();
                    break;
                } else {
                    ConnectionsManager.getInstance(sf5Var2.a).sendRequest(getrequirementstocontact, new uc5(arrayList2, arrayList3, j25Var, (byte) 0));
                    break;
                }
            case 3:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                j25 j25Var2 = (j25) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i5 = 0; i5 < Math.min(arrayList6.size(), vector.objects.size()); i5++) {
                        if (vector.objects.get(i5) instanceof TL_account.requirementToContactPremium) {
                            arrayList7.add(Long.valueOf(((TLRPC.User) arrayList6.get(i5)).id));
                        }
                    }
                }
                j25Var2.run();
                break;
            case 4:
                df5 df5Var = (df5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                sf5 sf5Var3 = df5Var.f;
                k5 k5Var2 = sf5Var3.j1;
                qd5 qd5Var = sf5Var3.h1;
                qt5 qt5Var = df5Var.d;
                if (qt5Var != null) {
                    qd5Var.L0 = qt5Var;
                    qd5Var.r1 = null;
                    qd5Var.s1 = null;
                    df5Var.d = null;
                }
                if (tL_error == null) {
                    ij7 s13 = ij7.s1(k5Var2.a);
                    int i6 = k5Var2.a;
                    int i7 = k5Var2.a;
                    TLRPC.User X1 = s13.X1(Long.valueOf(wkc.h(i6).e()));
                    if (X1 == null) {
                        X1 = wkc.h(i7).f();
                        if (X1 != null) {
                            ij7.s1(i7).j4(X1, false, false);
                        }
                    } else {
                        wkc.h(i7).v(X1);
                    }
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize x = uf4.x(arrayList8, ov7.f2, false, null, false);
                    TLRPC.PhotoSize x2 = uf4.x(arrayList8, 800, false, null, false);
                    TLRPC.VideoSize videoSize = tL_photos_photo.photo.video_sizes.isEmpty() ? null : tL_photos_photo.photo.video_sizes.get(0);
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    X1.photo = tL_userProfilePhoto;
                    TLRPC.VideoSize videoSize2 = videoSize;
                    tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                    if (x != null) {
                        tL_userProfilePhoto.photo_small = x.location;
                    }
                    if (x2 != null) {
                        tL_userProfilePhoto.photo_big = x2.location;
                    }
                    if (x != null && df5Var.c != null) {
                        uf4.H(sf5Var3.a);
                        File L = uf4.L(x, null, true, true);
                        uf4.H(sf5Var3.a);
                        uf4.L(df5Var.c, null, true, true).renameTo(L);
                        StringBuilder sb = new StringBuilder();
                        sb.append(df5Var.c.volume_id);
                        sb.append("_");
                        String k = ms9.k(sb, df5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        z4 = true;
                        pt5.z().P(k, ms9.k(sb2, x.location.local_id, "@50_50"), qt5.l(sf5Var3.a, 1, X1));
                    }
                    if (x2 != null && df5Var.b != null) {
                        uf4.H(sf5Var3.a);
                        File L2 = uf4.L(x2, null, z4, z4);
                        uf4.H(sf5Var3.a);
                        uf4.L(df5Var.b, null, z4, z4).renameTo(L2);
                    }
                    if (videoSize2 != null && str2 != null) {
                        uf4.H(sf5Var3.a);
                        new File(str2).renameTo(uf4.L(videoSize2, "mp4", z4, z4));
                    }
                    ij7.s1(i7).U0(X1.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(X1);
                    wl7.a0(i7).p1(arrayList9, null, false, true);
                    TLRPC.User X12 = ij7.s1(i7).X1(Long.valueOf(df5Var.e));
                    qt5 l2 = qt5.l(i7, 0, X12);
                    qt5 l3 = qt5.l(i7, 1, X12);
                    if (qt5.e(df5Var.b) == null) {
                        l3 = qt5.e(df5Var.c);
                    }
                    qd5Var.setCreateThumbFromParent(false);
                    qd5Var.H(null, l2, l3, true);
                    df5Var.c = null;
                    df5Var.b = null;
                    bm.Y3(sf5Var3.F1);
                    df5Var.a(1.0f);
                }
                ov7 f = ov7.f(k5Var2.a);
                int i8 = ij7.w5;
                f.k(2, Integer.valueOf(ij7.w5));
                ov7.f(k5Var2.a).k(49, new Object[0]);
                wkc.h(k5Var2.a).u(true);
                break;
            case 5:
                ((ej5) this.b).e0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                break;
            case 6:
                tj5 tj5Var = (tj5) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                String str3 = (String) this.e;
                tj5Var.d = arrayList10;
                tj5Var.e = arrayList11;
                tj5Var.f();
                uj5 uj5Var = tj5Var.r;
                uj5Var.b.d.setVisibility(8);
                uj5Var.b.e.setText(fi6.a0(null, null, 2131752076, str3));
                uj5Var.b.e(false, true);
                break;
            case 7:
                zj5 zj5Var = (zj5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) this.e;
                tcb tcbVar = zj5Var.p1;
                ro6 ro6Var3 = zj5Var.Q1;
                ro6 ro6Var4 = zj5Var.R1;
                ArrayList arrayList12 = zj5Var.N1;
                if (tL_error2 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                    ij7.s1(zj5Var.a).k4(tL_channels_channelParticipants.users, false);
                    ij7.s1(zj5Var.a).d4(tL_channels_channelParticipants.chats, false);
                    long e = wkc.h(zj5Var.a).e();
                    int i9 = 0;
                    while (true) {
                        if (i9 < tL_channels_channelParticipants.participants.size()) {
                            if (xa7.C1(tL_channels_channelParticipants.participants.get(i9).peer) == e) {
                                tL_channels_channelParticipants.participants.remove(i9);
                            } else {
                                i9++;
                            }
                        }
                    }
                    zj5Var.K1--;
                    if (tL_channels_getParticipants.filter instanceof TLRPC.TL_channelParticipantsContacts) {
                        arrayList = zj5Var.O1;
                        ro6Var = ro6Var4;
                    } else {
                        ro6Var = ro6Var3;
                        arrayList = arrayList12;
                    }
                    arrayList.clear();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    int size = tL_channels_channelParticipants.participants.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i10);
                        ro6Var.k(xa7.C1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList12.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        long C1 = xa7.C1(((TLRPC.ChannelParticipant) arrayList12.get(i11)).peer);
                        boolean z9 = ro6Var4.f(C1) != null || ((ro6Var2 = zj5Var.U1) != null && ro6Var2.h(C1) >= 0);
                        TLRPC.User X13 = ij7.s1(zj5Var.a).X1(Long.valueOf(C1));
                        if (X13 == null || !X13.bot) {
                            z3 = z9;
                            break;
                        }
                        z3 = true;
                        if (z3) {
                            arrayList12.remove(i11);
                            ro6Var3.l(C1);
                            i11--;
                            size2--;
                        }
                        i11++;
                    }
                    try {
                        if (zj5Var.M1.participants_count <= 200) {
                            Collections.sort(arrayList, new ph2(zj5Var, ConnectionsManager.getInstance(zj5Var.a).getCurrentTime(), z4 ? (byte) 1 : (byte) 0));
                        }
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                    }
                }
                if (zj5Var.K1 <= 0) {
                    zj5Var.S1 = false;
                    zj5Var.T1 = true;
                    if (zj5Var.g2 == 1) {
                        b = 1;
                    } else {
                        zf9 zf9Var = zj5Var.l1;
                        b = zf9Var != null ? zf9Var.b() - 1 : 0;
                    }
                    zj5Var.E0(b);
                    if (arrayList12.isEmpty()) {
                        zj5Var.X1 = true;
                        zj5Var.H0();
                    }
                }
                zj5Var.J0();
                zf9 zf9Var2 = zj5Var.l1;
                if (zf9Var2 != null) {
                    zf9Var2.f();
                    if (tcbVar != null && zj5Var.l1.b() == 0 && zj5Var.T1) {
                        tcbVar.e(false, true);
                        break;
                    }
                }
                break;
            case 8:
                ((pt5) this.b).P((String) this.c, (String) this.d, (qt5) this.e);
                break;
            case 9:
                t26 t26Var = (t26) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = t26Var.j1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        "USER_ALREADY_PARTICIPANT".equals(tL_error3.text);
                        dk.c0(t26Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        break;
                    } else if (updates != null && !updates.chats.isEmpty()) {
                        TLRPC.Chat chat2 = updates.chats.get(0);
                        chat2.left = false;
                        chat2.kicked = false;
                        ij7.s1(t26Var.a).k4(updates.users, false);
                        ij7.s1(t26Var.a).d4(updates.chats, false);
                        long j = chat2.id;
                        boolean z10 = !bf2.V(chat2);
                        Bundle k2 = a37.k(j, "chat_id");
                        ij7 s14 = ij7.s1(t26Var.a);
                        e eVar2 = t26Var.j1;
                        if (s14.C(k2, eVar2, null, null)) {
                            eVar2.presentFragment(new s26(t26Var, k2, z10, j), eVar2 instanceof gw1);
                            break;
                        }
                    }
                }
                break;
            case 10:
                de deVar = (de) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                x8 x8Var = (x8) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                String str4 = LaunchActivity.D1;
                try {
                    deVar.dismiss();
                } catch (Exception unused) {
                }
                if (!(tLObject4 instanceof TLRPC.TL_authorization)) {
                    bm.f3(new pj5(x8Var, tL_error4, (byte) 24));
                    break;
                }
                break;
            case 11:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                x76 x76Var = (x76) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                String str5 = LaunchActivity.D1;
                try {
                    x76Var.run();
                } catch (Exception e3) {
                    zf4.g(e3, true);
                }
                if (tLObject5 instanceof TLRPC.TL_langPackLanguage) {
                    TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) tLObject5;
                    Pattern pattern = dk.a;
                    tL_langPackLanguage.lang_code = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                    tL_langPackLanguage.plural_code = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                    String str6 = tL_langPackLanguage.base_lang_code;
                    if (str6 != null) {
                        tL_langPackLanguage.base_lang_code = str6.replace('-', '_').toLowerCase();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    if (fi6.D0().B.c.equals(tL_langPackLanguage.lang_code)) {
                        alertDialog$Builder.a.S = fi6.M0(2131748775, null);
                        a0 = fi6.a0("LanguageSame", null, 2131748766, tL_langPackLanguage.name);
                        alertDialog$Builder.g(fi6.M0(2131747473, null), null);
                        alertDialog$Builder.h(fi6.M0(2131745623, null), new ke(launchActivity, z4 ? (byte) 1 : (byte) 0));
                    } else if (tL_langPackLanguage.strings_count == 0) {
                        alertDialog$Builder.a.S = fi6.M0(2131748763, null);
                        a0 = fi6.a0("LanguageUnknownCustomAlert", null, 2131748764, tL_langPackLanguage.name);
                        alertDialog$Builder.g(fi6.M0(2131747473, null), null);
                    } else {
                        alertDialog$Builder.a.S = fi6.M0(2131748765, null);
                        boolean z11 = tL_langPackLanguage.official;
                        String str7 = tL_langPackLanguage.name;
                        int i12 = tL_langPackLanguage.translated_count;
                        int i13 = tL_langPackLanguage.strings_count;
                        a0 = z11 ? fi6.a0("LanguageAlert", null, 2131748774, str7, Integer.valueOf((int) Math.ceil((i12 / i13) * 100.0f))) : fi6.a0("LanguageCustomAlert", null, 2131748771, str7, Integer.valueOf((int) Math.ceil((i12 / i13) * 100.0f)));
                        alertDialog$Builder.j(fi6.M0(2131752527, null), new o(tL_langPackLanguage, launchActivity, b5));
                        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.V2(a0));
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '[');
                    if (indexOf != -1) {
                        int i14 = indexOf + 1;
                        i = TextUtils.indexOf((CharSequence) spannableStringBuilder, ']', i14);
                        if (i != -1) {
                            spannableStringBuilder.delete(i, i + 1);
                            spannableStringBuilder.delete(indexOf, i14);
                        }
                    } else {
                        i = -1;
                    }
                    if (indexOf != -1 && i != -1) {
                        spannableStringBuilder.setSpan(new si(tL_langPackLanguage.translations_url, alertDialog$Builder), indexOf, i - 1, 33);
                    }
                    TextView textView = new TextView(launchActivity);
                    textView.setText(spannableStringBuilder);
                    textView.setTextSize(1, 16.0f);
                    xyb.G(textView, vxb.e5, null);
                    xyb.C(textView, vxb.f5, null);
                    textView.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
                    textView.setMovementMethod(new xl((byte) 0));
                    xyb.X(textView, vxb.d5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.F0(alertDialog$Builder);
                    break;
                } else if (tL_error5 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error5.text)) {
                        launchActivity.F0(dk.K(launchActivity, null, fi6.M0(2131748762, null)));
                        break;
                    } else {
                        launchActivity.F0(dk.K(launchActivity, null, fi6.M0(2131751064, null) + "\n" + tL_error5.text));
                        break;
                    }
                }
                break;
            case 12:
                xb6 xb6Var = (xb6) this.b;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                xb6Var.E = false;
                xb6Var.M = tL_chatInviteExported.link;
                if (tL_error6 == null) {
                    TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject6;
                    ArrayList<TLRPC.User> arrayList13 = tL_chatInviteExported.importers;
                    if (arrayList13 == null) {
                        arrayList13 = new ArrayList<>(3);
                        tL_chatInviteExported.importers = arrayList13;
                    }
                    arrayList13.clear();
                    for (int i15 = 0; i15 < tL_messages_chatInviteImporters.users.size(); i15++) {
                        tL_chatInviteExported.importers.addAll(tL_messages_chatInviteImporters.users);
                    }
                    xb6Var.e(tL_chatInviteExported.usage, tL_chatInviteExported.importers, true);
                    break;
                }
                break;
            case 13:
                sc6 sc6Var = (sc6) this.b;
                e eVar3 = (e) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.d;
                l33.e(eVar3.getContext(), sc6Var.b, userArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new j85(sc6Var, userArr, b2), eVar3.getResourceProvider(), sc6.d());
                break;
            case 14:
                ((pc6) this.b).A0((TLObject) this.c, (HashSet) this.d, (TLRPC.TL_error) this.e);
                break;
            case 15:
                zj6 zj6Var = (zj6) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                zj6Var.getMessagesController().k4(arrayList14, true);
                zj6Var.getMessagesController().d4(arrayList15, true);
                Utilities.d.b(new vj6(zj6Var, arrayList16, z5 ? 1 : 0));
                break;
            case 16:
                t28 t28Var = (t28) this.b;
                View view = (View) this.c;
                EditText editText = (EditText) this.d;
                b00 b00Var = (b00) this.e;
                t28Var.a(0.0f);
                view.setTag(R.id.timeout_callback, null);
                if (editText != null) {
                    editText.post(new x76(editText, b00Var, b3));
                    break;
                }
                break;
            case 17:
                am6 am6Var = (am6) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = (TLRPC.TL_auth_recoverPassword) this.e;
                byte[] j1 = str8 != null ? bm.j1(str8) : null;
                zl6 zl6Var = new zl6(am6Var, str8, str9, z6 ? 1 : 0);
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = am6Var.s.new_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    if (str8 != null) {
                        tL_auth_recoverPassword.new_settings.new_password_hash = y0a.b(j1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                        if (tL_auth_recoverPassword.new_settings.new_password_hash == null) {
                            TLRPC.TL_error tL_error7 = new TLRPC.TL_error();
                            tL_error7.text = "ALGO_INVALID";
                            zl6Var.run(null, tL_error7);
                        }
                    }
                    i2 = ((e) am6Var.H).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_recoverPassword, zl6Var, 10);
                    break;
                } else {
                    TLRPC.TL_error tL_error8 = new TLRPC.TL_error();
                    tL_error8.text = "PASSWORD_HASH_INVALID";
                    zl6Var.run(null, tL_error8);
                    break;
                }
            case 18:
                om6 om6Var = (om6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str10 = (String) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                io6 io6Var = om6Var.E;
                io6Var.z1(false, true);
                om6Var.n = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str10);
                    bundle.putString("password", om6Var.h);
                    io6Var.L1(9, true, bundle, false);
                    break;
                } else if (tL_error9 != null && !tL_error9.text.startsWith("CODE_INVALID")) {
                    if (tL_error9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error9.text).intValue();
                        io6Var.A1(fi6.M0(2131745710, null), fi6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? fi6.G(intValue, "Seconds", new Object[0]) : fi6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    } else {
                        io6Var.A1(fi6.M0(2131745710, null), tL_error9.text);
                        break;
                    }
                } else {
                    om6Var.n(true);
                    break;
                }
                break;
            case 19:
                mn6 mn6Var = (mn6) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                io6 io6Var2 = mn6Var.v0;
                mn6Var.g0 = false;
                if (tL_error10 == null) {
                    mn6Var.r0 = bundle2;
                    if (tLObject8 instanceof TLRPC.TL_auth_sentCode) {
                        TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject8;
                        mn6Var.s0 = tL_auth_sentCode;
                        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                            mn6Var.j0 = 17;
                        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                            mn6Var.j0 = 16;
                        }
                        io6Var2.r1(bundle2, tL_auth_sentCode, true);
                    } else if (tLObject8 instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
                        TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) tLObject8;
                        bundle2.putString("product", tL_auth_sentCodePaymentRequired.store_product);
                        bundle2.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
                        bundle2.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
                        bundle2.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
                        bundle2.putString("currency", tL_auth_sentCodePaymentRequired.currency);
                        bundle2.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
                        bundle2.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
                        io6Var2.L1(18, true, bundle2, true);
                    }
                } else {
                    String str11 = tL_error10.text;
                    if (str11 != null) {
                        if (str11.contains("PHONE_NUMBER_INVALID")) {
                            io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131748900, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                            io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131748904, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                            mn6Var.c(true);
                            io6Var2.L1(0, true, null, true);
                            io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131751980, null));
                        } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                            io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131750641, null));
                        } else if (tL_error10.code != -1000) {
                            io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131751064, null) + "\n" + tL_error10.text);
                        }
                    }
                }
                mn6Var.x(false);
                break;
            case 20:
                ((sn6) this.b).n((String) this.c, (String) this.d, (String) this.e);
                break;
            case 21:
                sn6 sn6Var = (sn6) this.b;
                ox8 ox8Var = (ox8) this.c;
                sm3 sm3Var = (sm3) this.d;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                io6 io6Var3 = sn6Var.w;
                io6Var3.e = true;
                mj0.h().c(ox8Var.c, new dx(sm3Var, b4));
                mj0.h().h = new qn6(sm3Var, z8 ? 1 : 0);
                mj0 h = mj0.h();
                Activity parentActivity = io6Var3.getParentActivity();
                i3 = ((e) io6Var3).currentAccount;
                k5 a2 = k5.a(i3);
                r37 r37Var = new r37((byte) 7, z7 ? 1 : 0);
                r37Var.T(ox8Var);
                h.k(parentActivity, a2, tL_inputStorePaymentAuthCode, Collections.singletonList(r37Var.h()));
                break;
            case 22:
                ho6 ho6Var = (ho6) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                String str12 = (String) this.e;
                ho6Var.N = false;
                io6 io6Var4 = ho6Var.h0;
                io6Var4.M1(false, true);
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject9;
                    if (TwoStepVerificationActivity.c0(password, true)) {
                        Bundle bundle3 = new Bundle();
                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                        password.serializeToStream(serializedData);
                        bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle3.putString("phoneFormated", str12);
                        io6Var4.L1(6, true, bundle3, false);
                        break;
                    } else {
                        dk.u0(io6Var4.getParentActivity(), fi6.M0(2131743378, "UpdateAppAlert"), true);
                        break;
                    }
                } else {
                    io6Var4.A1(fi6.M0(2131745710, null), tL_error11.text);
                    break;
                }
            case 23:
                us6 us6Var = (us6) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                boolean[] zArr2 = (boolean[]) this.e;
                zArr[0] = true;
                bm.r(us6Var.R);
                for (int i16 = 0; i16 < arrayList17.size(); i16++) {
                    ((TL_stories.StoryItem) arrayList17.get(i16)).pinned = zArr2[i16];
                }
                us6Var.getMessagesController().O1().q0(us6Var.e, arrayList17, false);
                break;
            case 24:
                try {
                    bm.f3(new eb5((MediaController) this.b, (String) this.d, MediaController.getWaveform((String) this.c), (xa7) this.e, (byte) 25));
                    break;
                } catch (Exception e4) {
                    zf4.g(e4, true);
                    return;
                }
            case 25:
                a();
                break;
            case 26:
                b();
                break;
            case 27:
                c();
                break;
            case 28:
                d();
                break;
            default:
                String str13 = (String) this.b;
                ArrayList arrayList18 = (ArrayList) this.c;
                ArrayList arrayList19 = (ArrayList) this.d;
                s8a s8aVar = (s8a) this.e;
                ArrayList arrayList20 = new ArrayList();
                ArrayList arrayList21 = new ArrayList();
                String lowerCase = str13.toLowerCase();
                for (int i17 = 0; i17 < arrayList18.size(); i17++) {
                    if (((TLRPC.TL_messages_stickerSet) arrayList18.get(i17)).keywords != null) {
                        ArrayList<TLRPC.TL_stickerKeyword> arrayList22 = ((TLRPC.TL_messages_stickerSet) arrayList18.get(i17)).keywords;
                        for (int i18 = 0; i18 < arrayList22.size(); i18++) {
                            for (int i19 = 0; i19 < arrayList22.get(i18).keyword.size(); i19++) {
                                String str14 = arrayList22.get(i18).keyword.get(i19);
                                if (lowerCase.equals(str14)) {
                                    arrayList20.add(Long.valueOf(arrayList22.get(i18).document_id));
                                } else if (lowerCase.contains(str14) || str14.contains(lowerCase)) {
                                    arrayList21.add(Long.valueOf(arrayList22.get(i18).document_id));
                                }
                            }
                        }
                    }
                }
                for (int i20 = 0; i20 < arrayList19.size(); i20++) {
                    if ((arrayList19.get(i20) instanceof TLRPC.TL_stickerSetFullCovered) && ((TLRPC.TL_stickerSetFullCovered) arrayList19.get(i20)).keywords != null) {
                        ArrayList<TLRPC.TL_stickerKeyword> arrayList23 = ((TLRPC.TL_stickerSetFullCovered) arrayList19.get(i20)).keywords;
                        for (int i21 = 0; i21 < arrayList23.size(); i21++) {
                            for (int i22 = 0; i22 < arrayList23.get(i21).keyword.size(); i22++) {
                                String str15 = arrayList23.get(i21).keyword.get(i22);
                                if (lowerCase.equals(str15)) {
                                    arrayList20.add(Long.valueOf(arrayList23.get(i21).document_id));
                                } else if (lowerCase.contains(str15) || str15.contains(lowerCase)) {
                                    arrayList21.add(Long.valueOf(arrayList23.get(i21).document_id));
                                }
                            }
                        }
                    }
                }
                arrayList20.addAll(arrayList21);
                s8aVar.a(arrayList20);
                break;
        }
    }

    public /* synthetic */ eb5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
