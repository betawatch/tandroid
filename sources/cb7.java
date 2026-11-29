// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.c;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ cb7(i37 i37Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, ye7 ye7Var, nh7 nh7Var) {
        this.a = (byte) 17;
        this.c = i37Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = ye7Var;
        this.f = nh7Var;
    }

    private final void a() {
        gw9 gw9Var = (gw9) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.e;
        ArrayList arrayList4 = (ArrayList) this.f;
        ew9 ew9Var = (ew9) this.h;
        gw9Var.k = false;
        gw9Var.l = true;
        int i = gw9Var.a;
        ye7.t1(i).k4(arrayList, true);
        ye7.t1(i).d4(arrayList2, true);
        wm.g(i).d(arrayList3);
        ArrayList arrayList5 = gw9Var.c;
        arrayList5.clear();
        arrayList5.addAll(arrayList4);
        gw9Var.l();
        if (gw9Var.m) {
            return;
        }
        ew9Var.run();
    }

    private final void b() {
        gw9 gw9Var = (gw9) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.e;
        ArrayList arrayList4 = (ArrayList) this.f;
        zj6 zj6Var = (zj6) this.h;
        ArrayList arrayList5 = gw9Var.c;
        ArrayList arrayList6 = gw9Var.i;
        int i = gw9Var.a;
        ye7.t1(i).k4(arrayList, true);
        ye7.t1(i).d4(arrayList2, true);
        wm.g(i).d(arrayList3);
        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
            gw9Var.i(((Long) arrayList4.get(i2)).longValue());
        }
        for (int i3 = 0; i3 < zj6Var.m(); i3++) {
            long j = zj6Var.j(i3);
            s67 s67Var = new s67(gw9Var.a, (TLRPC.Message) zj6Var.n(i3), null, null, null, null, null, false, false, 0L, false, false, true, 0);
            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                fw9 fw9Var = (fw9) arrayList6.get(i4);
                if (fw9Var.a == j) {
                    fw9Var.c = s67Var.e1();
                    fw9Var.d = s67Var;
                }
            }
            for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                fw9 fw9Var2 = (fw9) arrayList5.get(i5);
                if (fw9Var2.a == j) {
                    fw9Var2.c = s67Var.e1();
                    fw9Var2.d = s67Var;
                }
            }
        }
        gw9Var.k();
    }

    private final void c() {
        p0a p0aVar = (p0a) this.b;
        Activity activity = (Activity) this.c;
        ie ieVar = (ie) this.d;
        TLObject tLObject = (TLObject) this.e;
        byte[] bArr = (byte[]) this.f;
        TLRPC.User user = (TLRPC.User) this.h;
        p0aVar.n = false;
        if (!activity.isFinishing()) {
            try {
                ieVar.dismiss();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
        encryptedChat.user_id = encryptedChat.participant_id;
        encryptedChat.seq_in = -2;
        encryptedChat.seq_out = 1;
        encryptedChat.a_or_b = bArr;
        p0aVar.getMessagesController().g4(encryptedChat, false);
        TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
        tL_dialog.id = fh3.E(encryptedChat.id);
        tL_dialog.unread_count = 0;
        tL_dialog.top_message = 0;
        tL_dialog.last_message_date = p0aVar.getConnectionsManager().getCurrentTime();
        p0aVar.getMessagesController().R.k(tL_dialog.id, tL_dialog);
        p0aVar.getMessagesController().y.add(tL_dialog);
        p0aVar.getMessagesController().i5(null);
        nh7 messagesStorage = p0aVar.getMessagesStorage();
        messagesStorage.a.c(new l07(messagesStorage, encryptedChat, user, tL_dialog, (byte) 10));
        p0aVar.getNotificationCenter().k(op7.r, new Object[0]);
        p0aVar.getNotificationCenter().k(op7.a0, encryptedChat);
        Utilities.d.c(new xy9(p0aVar, (byte) 2));
    }

    private final void d() {
        int i;
        final u4a u4aVar = (u4a) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) this.d;
        TLRPC.User user = (TLRPC.User) this.e;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
        TLRPC.TL_channels_editCreator tL_channels_editCreator = (TLRPC.TL_channels_editCreator) this.h;
        if (tL_error == null) {
            if (tL_inputCheckPasswordSRP != null) {
                ze zeVar = u4aVar.U1;
                if (zeVar != null) {
                    zeVar.run();
                }
                u4aVar.dismiss();
                twoStepVerificationActivity.t0();
                twoStepVerificationActivity.finishFragment();
                return;
            }
            return;
        }
        if (u4aVar.e2 != null) {
            byte b = 3;
            final byte b2 = 0;
            if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                if (tL_inputCheckPasswordSRP == null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u4aVar.e2);
                    String M0 = nd6.M0(de2.V(u4aVar.S1) ? 2131751255 : 2131751248, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    ieVar.U = hm.S2(nd6.a0(null, null, 2131751225, u4aVar.S1.title, nec.k(user, true)));
                    alertDialog$Builder.j(nd6.M0(2131751229, null), new sz9(u4aVar, user, b));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), new fe() { // from class: l4a
                        @Override // fe
                        public final void v(ie ieVar2, int i2) {
                            byte b3 = b2;
                            u4a u4aVar2 = u4aVar;
                            switch (b3) {
                                case 0:
                                    u4aVar2.c2.setLoading(false);
                                    break;
                                case 1:
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        u4aVar2.dismiss();
                                        S.presentFragment(new rac(6, null));
                                        break;
                                    }
                                    break;
                                case 2:
                                    u4aVar2.c2.setLoading(false);
                                    break;
                                default:
                                    u4aVar2.c2.setLoading(false);
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.o();
                    return;
                }
                return;
            }
            if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                    ConnectionsManager.getInstance(u4aVar.a).sendRequest(new TL_account.getPassword(), new dq8((Object) u4aVar, (Object) twoStepVerificationActivity, (Object) user, (byte) 6), 8);
                    return;
                }
                if (!tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                    if (twoStepVerificationActivity != null) {
                        twoStepVerificationActivity.t0();
                        twoStepVerificationActivity.finishFragment();
                    }
                    e S = LaunchActivity.S();
                    if (S != null) {
                        jk.e0(tL_error, S, de2.V(u4aVar.S1), de2.Y(u4aVar.S1), tL_channels_editCreator);
                        return;
                    }
                    return;
                }
                if (u4aVar.e2 != null && !aec.h(k5.a(u4aVar.a).a).p()) {
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        new j66(5, u4aVar.a, null, u4aVar.e2, S2);
                        return;
                    }
                    return;
                }
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    u4aVar.dismiss();
                    S3.presentFragment(new b0c(1));
                    return;
                }
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(u4aVar.e2);
            alertDialog$Builder2.a.S = nd6.M0(2131751230, null);
            LinearLayout linearLayout = new LinearLayout(u4aVar.e2);
            linearLayout.setPadding(hm.L(24.0f), hm.L(2.0f), hm.L(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder2.n(linearLayout);
            TextView textView = new TextView(u4aVar.e2);
            int i2 = brb.j5;
            asb.X(textView, i2, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((nd6.a0 ? 5 : 3) | 48);
            if (de2.V(u4aVar.S1)) {
                mk9.r(null, null, 2131751216, new Object[]{nec.k(user, true)}, textView);
            } else {
                mk9.r(null, null, 2131751234, new Object[]{nec.k(user, true)}, textView);
            }
            linearLayout.addView(textView, dve.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(u4aVar.e2);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(u4aVar.e2);
            imageView.setImageResource(R.drawable.list_circle);
            imageView.setPadding(nd6.a0 ? hm.L(11.0f) : 0, hm.L(9.0f), nd6.a0 ? 0 : hm.L(11.0f), 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            asb.s(imageView, i2, null, mode);
            TextView textView2 = new TextView(u4aVar.e2);
            asb.X(textView2, i2, null);
            textView2.setTextSize(1, 16.0f);
            textView2.setGravity((nd6.a0 ? 5 : 3) | 48);
            textView2.setText(hm.S2(nd6.M0(2131751233, null)));
            if (nd6.a0) {
                linearLayout2.addView(textView2, dve.o(-1, -2));
                linearLayout2.addView(imageView, dve.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, dve.o(-2, -2));
                linearLayout2.addView(textView2, dve.o(-1, -2));
            }
            LinearLayout linearLayout3 = new LinearLayout(u4aVar.e2);
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(u4aVar.e2);
            imageView2.setImageResource(R.drawable.list_circle);
            imageView2.setPadding(nd6.a0 ? hm.L(11.0f) : 0, hm.L(9.0f), nd6.a0 ? 0 : hm.L(11.0f), 0);
            asb.s(imageView2, i2, null, mode);
            TextView textView3 = new TextView(u4aVar.e2);
            asb.X(textView3, i2, null);
            textView3.setTextSize(1, 16.0f);
            textView3.setGravity((nd6.a0 ? 5 : 3) | 48);
            textView3.setText(hm.S2(nd6.M0(2131751232, null)));
            if (nd6.a0) {
                linearLayout3.addView(textView3, dve.o(-1, -2));
                i = 5;
                linearLayout3.addView(imageView2, dve.r(-2, -2, 5));
            } else {
                i = 5;
                linearLayout3.addView(imageView2, dve.o(-2, -2));
                linearLayout3.addView(textView3, dve.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                final byte b3 = 1;
                alertDialog$Builder2.j(nd6.M0(2131751224, null), new fe() { // from class: l4a
                    @Override // fe
                    public final void v(ie ieVar2, int i22) {
                        byte b32 = b3;
                        u4a u4aVar2 = u4aVar;
                        switch (b32) {
                            case 0:
                                u4aVar2.c2.setLoading(false);
                                break;
                            case 1:
                                e S4 = LaunchActivity.S();
                                if (S4 != null) {
                                    u4aVar2.dismiss();
                                    S4.presentFragment(new rac(6, null));
                                    break;
                                }
                                break;
                            case 2:
                                u4aVar2.c2.setLoading(false);
                                break;
                            default:
                                u4aVar2.c2.setLoading(false);
                                break;
                        }
                    }
                });
                final byte b4 = 2;
                alertDialog$Builder2.g(nd6.M0(2131752538, null), new fe() { // from class: l4a
                    @Override // fe
                    public final void v(ie ieVar2, int i22) {
                        byte b32 = b4;
                        u4a u4aVar2 = u4aVar;
                        switch (b32) {
                            case 0:
                                u4aVar2.c2.setLoading(false);
                                break;
                            case 1:
                                e S4 = LaunchActivity.S();
                                if (S4 != null) {
                                    u4aVar2.dismiss();
                                    S4.presentFragment(new rac(6, null));
                                    break;
                                }
                                break;
                            case 2:
                                u4aVar2.c2.setLoading(false);
                                break;
                            default:
                                u4aVar2.c2.setLoading(false);
                                break;
                        }
                    }
                });
            } else {
                TextView textView4 = new TextView(u4aVar.e2);
                asb.X(textView4, i2, null);
                textView4.setTextSize(1, 16.0f);
                mk9.q(textView4, (nd6.a0 ? i : 3) | 48, null, 2131751231);
                linearLayout.addView(textView4, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                final byte b5 = 3;
                alertDialog$Builder2.g(nd6.M0(2131747526, null), new fe() { // from class: l4a
                    @Override // fe
                    public final void v(ie ieVar2, int i22) {
                        byte b32 = b5;
                        u4a u4aVar2 = u4aVar;
                        switch (b32) {
                            case 0:
                                u4aVar2.c2.setLoading(false);
                                break;
                            case 1:
                                e S4 = LaunchActivity.S();
                                if (S4 != null) {
                                    u4aVar2.dismiss();
                                    S4.presentFragment(new rac(6, null));
                                    break;
                                }
                                break;
                            case 2:
                                u4aVar2.c2.setLoading(false);
                                break;
                            default:
                                u4aVar2.c2.setLoading(false);
                                break;
                        }
                    }
                });
            }
            alertDialog$Builder2.o();
        }
    }

    private final void e() {
        jaa jaaVar = (jaa) this.b;
        String str = (String) this.h;
        String str2 = (String) this.c;
        String str3 = (String) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        a7b a7bVar = (a7b) this.f;
        eaa eaaVar = new eaa(jaaVar);
        eaaVar.f = str;
        eaaVar.e = str2;
        eaaVar.g = str3;
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            caa caaVar = (caa) arrayList.get(i);
            File file = new File(caaVar.a);
            if (file.exists()) {
                long length = file.length();
                if (length != 0) {
                    eaaVar.h += length;
                    eaaVar.d.add(caaVar);
                    eaaVar.a.put(caaVar.a, caaVar);
                    hashMap.put(caaVar.a, eaaVar);
                }
            }
            if (i == 0) {
                hm.c3(new xy9(a7bVar, (byte) 16));
                return;
            }
        }
        hm.c3(new hr7(jaaVar, eaaVar, hashMap, str2, a7bVar, (byte) 22));
    }

    private final void f() {
        jaa jaaVar = (jaa) this.b;
        TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.c;
        s67 s67Var = (s67) this.d;
        File file = (File) this.f;
        v9a v9aVar = (v9a) this.e;
        String str = (String) this.h;
        if (tL_photo == null) {
            if (f21.a) {
                StringBuilder p = um8.p("can't load image ", str, " to file ");
                p.append(file.toString());
                fd4.d(p.toString());
            }
            v9aVar.c();
            return;
        }
        TLRPC.Message message = s67Var.k;
        message.media.photo = tL_photo;
        message.attachPath = file.toString();
        ArrayList arrayList = new ArrayList();
        arrayList.add(s67Var.k);
        jaaVar.getMessagesStorage().k1(arrayList, false, true, false, 0, false, s67Var.r1 ? 1 : 0, 0L);
        jaaVar.getNotificationCenter().k(op7.l0, s67Var.k);
        v9aVar.g = (TLRPC.PhotoSize) b10.g(1, tL_photo.sizes);
        v9aVar.h = tL_photo;
        v9aVar.l = null;
        if (v9aVar.e != 4) {
            jaaVar.L(v9aVar, -1);
        } else {
            v9aVar.p = true;
            jaaVar.L(v9aVar, v9aVar.x.indexOf(s67Var));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:328:0x0848, code lost:
    
        if (r8.creator == false) goto L308;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x0844, code lost:
    
        if ((r12 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L301;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0479 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:179:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        zqb zqbVar;
        HashMap<String, String> hashMap;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        TLRPC.ChatParticipants chatParticipants;
        boolean z;
        boolean z2;
        boolean z3;
        de9 de9Var;
        de9 de9Var2;
        c61 c61Var;
        byte b = 6;
        int i2 = 33;
        Uri uri = null;
        r9 = null;
        TLRPC.PhotoSize photoSize = null;
        r9 = null;
        TLRPC.User user = null;
        uri = null;
        uri = null;
        uri = null;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                ye7 ye7Var = (ye7) this.b;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.c;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) this.d;
                vqb vqbVar = (vqb) this.e;
                File file = (File) this.f;
                String str = (String) this.h;
                if (ye7Var.J2 == null || ye7Var.K2.s == null || wallPaper == null) {
                    return;
                }
                wallPaper.settings = tL_wallPaperSettings;
                wallPaper.flags |= 4;
                vqbVar.c = wallPaper.slug;
                arb arbVar = vqbVar.p;
                if (arbVar != null && ((zqbVar = vqbVar.q) != null ? zqbVar.y == vqbVar : arbVar.j0 == vqbVar)) {
                    vqbVar.c();
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(wallPaper);
                ye7Var.getMessagesStorage().q1(2, arrayList3);
                TLRPC.PhotoSize w = ad4.w(wallPaper.document.thumbs, op7.q5, false, null, false);
                if (w != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(w.location.volume_id);
                    sb.append("_");
                    dp5.z().O(Utilities.a(file.getAbsolutePath()) + "@100_100", mk9.l(sb, w.location.local_id, "@100_100"), ep5.c(w, wallPaper.document));
                }
                op7.e().k(op7.i4, wallPaper.slug);
                ArrayList arrayList4 = ye7Var.K2.s;
                if (arrayList4 == null || vqbVar.n == 0) {
                    return;
                }
                arrayList4.add(Integer.valueOf(gg2.e(ye7Var.currentAccount).s(vqbVar.n, str, vqbVar, null, null)));
                return;
            case 1:
                jaa jaaVar = (jaa) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                ArrayList arrayList8 = (ArrayList) this.f;
                ArrayList arrayList9 = (ArrayList) this.h;
                boolean z4 = true;
                jaaVar.getMessagesController().k4(arrayList5, true);
                jaaVar.getMessagesController().d4(arrayList6, true);
                jaaVar.getMessagesController().h4(arrayList7);
                int size = arrayList8.size();
                int i3 = 0;
                while (i3 < size) {
                    s67 s67Var = new s67(jaaVar.currentAccount, (TLRPC.Message) arrayList8.get(i3), false, z4);
                    long c1 = s67Var.c1();
                    if (c1 != 0 && (hashMap = s67Var.k.params) != null && !hashMap.containsKey("final") && (i3 == size - 1 || ((TLRPC.Message) arrayList8.get(i3 + 1)).grouped_id != c1)) {
                        s67Var.k.params.put("final", "1");
                    }
                    jaaVar.j0(0L, s67Var, true);
                    i3++;
                    z4 = true;
                }
                if (arrayList9 != null) {
                    for (int i4 = 0; i4 < arrayList9.size(); i4++) {
                        s67 s67Var2 = new s67(jaaVar.currentAccount, (TLRPC.Message) arrayList9.get(i4), false, true);
                        s67Var2.r1 = true;
                        jaaVar.j0(0L, s67Var2, true);
                    }
                    return;
                }
                return;
            case 2:
                ((dj0) this.b).l((Activity) this.c, (k5) this.d, (TLRPC.InputStorePaymentPurpose) this.e, (List) this.f, (nnd) this.h, true);
                return;
            case 3:
                qw0 qw0Var = (qw0) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.d;
                String str2 = (String) this.h;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                String str3 = (String) this.f;
                wqb wqbVar = qw0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new d41(qw0Var, wqbVar).I(R.raw.error, nd6.M0(2131753089, null), hm.L2(brb.v0(brb.xj, wqbVar), nd6.a0(null, null, 2131753091, str3))).j();
                            return;
                        } else {
                            new d41(qw0Var, wqbVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    zs7.b(false, qw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, qw0Var);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    zs7.b(false, qw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, qw0Var);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        jk.m0(qw0Var.getContext(), str2, false, true, true, false, 0L, null, null, null);
                        return;
                    }
                    return;
                }
            case 4:
                qw0 qw0Var2 = (qw0) this.b;
                File file2 = (File) this.f;
                ie ieVar = (ie) this.c;
                String str4 = (String) this.h;
                String str5 = (String) this.d;
                String str6 = (String) this.e;
                if (file2 == null) {
                    ieVar.b(500L);
                    return;
                } else {
                    int[] iArr = new int[11];
                    Utilities.e.c(new bu6(file2, iArr, new vc7((Object) qw0Var2, (Object) iArr, (Object) file2, (Object) ieVar, (Object) str4, (Object) str5, (Object) str6, (byte) 4), (byte) 28));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                n86 n86Var = (n86) this.e;
                my0 my0Var = (my0) this.f;
                wqb wqbVar2 = (wqb) this.h;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    String str7 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                    strArr[0] = str7;
                    if (str7.startsWith("https://")) {
                        str7 = str7.substring(8);
                    }
                    String str8 = str7;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new s91(frameLayout, atomicBoolean, n86Var, str8, (byte) 0));
                    duration.addListener(new ca1(atomicBoolean, n86Var, str8));
                    duration.start();
                    new d41(my0Var.F, wqbVar2).I(R.raw.linkbroken, nd6.M0(2131749197, null), nd6.M0(2131749198, null)).j();
                    return;
                }
                return;
            case 6:
                wg1 wg1Var = (wg1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                ArrayList arrayList12 = (ArrayList) this.f;
                dg1 dg1Var = (dg1) this.h;
                TLRPC.Chat chat = wg1Var.f;
                wg1Var.a0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof TLRPC.TL_peerUser) {
                        if (!de2.T(chat)) {
                            TLRPC.ChatFull O0 = wg1Var.getMessagesController().O0(chat.id);
                            if (O0 != null && (chatParticipants = O0.participants) != null) {
                                int size2 = chatParticipants.participants.size();
                                while (b2 < size2) {
                                    TLRPC.ChatParticipant chatParticipant = O0.participants.participants.get(b2);
                                    i = i2;
                                    arrayList = arrayList11;
                                    if (chatParticipant.user_id == channelParticipant.peer.user_id) {
                                        if (!(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                            break;
                                        }
                                    } else {
                                        i2 = i;
                                        arrayList11 = arrayList;
                                        b2++;
                                    }
                                }
                            }
                        } else {
                            ye7 messagesController = wg1Var.getMessagesController();
                            long j = channelParticipant.peer.user_id;
                            zj6 zj6Var = (zj6) messagesController.q1.f(chat.id);
                            TLRPC.ChannelParticipant channelParticipant2 = zj6Var == null ? null : (TLRPC.ChannelParticipant) zj6Var.f(j);
                            if (channelParticipant2 != null && ((channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) || channelParticipant2.admin_rights.manage_call)) {
                                i = 33;
                                arrayList = arrayList11;
                                break;
                            }
                        }
                    }
                    i = i2;
                    arrayList = arrayList11;
                    if (de2.x(chat, channelParticipant, 6) || de2.x(chat, channelParticipant, 7)) {
                        arrayList2 = arrayList;
                        b10.s(null, 2131745758, arrayList10, R.drawable.msg_block2, arrayList2);
                        arrayList12.add(Integer.valueOf(i));
                    } else {
                        arrayList2 = arrayList;
                    }
                    b10.s(null, 2131753690, arrayList10, R.drawable.msg_block, arrayList2);
                    arrayList12.add(35);
                }
                dg1Var.run();
                return;
            case 7:
                zv1 zv1Var = (zv1) this.b;
                cr1 cr1Var = (cr1) this.c;
                bd2 bd2Var = (bd2) this.d;
                String str9 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                cr1Var.c(false);
                bw5 J = bw5.J(zv1Var, bd2Var);
                ex9 ex9Var = new ex9(zv1Var.getParentActivity(), zv1Var.Ca);
                J.p = new dn1(ex9Var, b2);
                J.b(R.drawable.msg_copy, nd6.M0(2131751699, null), new mn1(zv1Var, ex9Var, str9, (byte) 2), false);
                if (tLObject3 instanceof TLRPC.TL_payments_bankCardData) {
                    TLRPC.TL_payments_bankCardData tL_payments_bankCardData = (TLRPC.TL_payments_bankCardData) tLObject3;
                    ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList13 = tL_payments_bankCardData.open_urls;
                    int size3 = arrayList13.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl = arrayList13.get(i5);
                        i5++;
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl2 = tL_bankCardOpenUrl;
                        J.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl2.name, new vj1(zv1Var, tL_bankCardOpenUrl2, (byte) 10), false);
                    }
                    if (!TextUtils.isEmpty(tL_payments_bankCardData.title)) {
                        J.j();
                        J.o(13, hm.L(200.0f), tL_payments_bankCardData.title);
                    }
                }
                ex9Var.e(J);
                ex9Var.f(bd2Var, characterStyle, null, false);
                zv1Var.showDialog(ex9Var);
                return;
            case 8:
                c cVar = (c) this.b;
                oqc oqcVar = (oqc) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                ez1 ez1Var = (ez1) this.e;
                RectF rectF = (RectF) this.f;
                kk9 kk9Var = (kk9) this.h;
                cVar.getClass();
                oqcVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ez1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r2[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r2[1]);
                ez1Var.setLayoutParams(layoutParams);
                ez1Var.post(new pc7((Object) cVar, (Object) frameLayout2, (Object) ez1Var, (Object) kk9Var, (Object) oqcVar, (byte) 20));
                return;
            case 9:
                final rz4 rz4Var = (rz4) this.b;
                ie ieVar2 = (ie) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                o97 o97Var = (o97) this.e;
                final rfc rfcVar = (rfc) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                ieVar2.dismiss();
                if (tLObject4 instanceof TL_stars.checkCanSendGiftResultOk) {
                    o97Var.run();
                    return;
                }
                if (!(tLObject4 instanceof TL_stars.checkCanSendGiftResultFail)) {
                    if (tL_error2 != null) {
                        new d41(rz4Var.c, rz4Var.J0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rz4Var.J0, rz4Var.getContext());
                alertDialog$Builder.a.S = nd6.M0(2131749665, null);
                alertDialog$Builder.a.U = s67.h0(((TL_stars.checkCanSendGiftResultFail) tLObject4).reason, false);
                alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                final ie o = alertDialog$Builder.o();
                final zv3 zv3Var = o.n;
                if (zv3Var != null) {
                    zv3Var.setOnLinkPressListener(new m86() { // from class: az4
                        @Override // m86
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            rfc rfcVar2 = rfcVar;
                            if (rfcVar2 != null) {
                                rfcVar2.a(Boolean.FALSE);
                            }
                            rz4.this.dismiss();
                            clickableSpan.onClick(zv3Var);
                        }
                    });
                    return;
                }
                return;
            case 10:
                s65 s65Var = (s65) this.b;
                String str10 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                i45 i45Var = (i45) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                p65 p65Var = (p65) this.f;
                org.telegram.ui.Wallet.c cVar2 = s65Var.b;
                if (!TextUtils.equals(str10, cVar2.x()) || !Arrays.equals(bArr, cVar2.D())) {
                    i45Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                tonconnectclosesession.session_id = tonconnectsession.id;
                tonconnectclosesession.body = p65Var.c;
                s65Var.f.sendRequestTyped(tonconnectclosesession, new lc((byte) 0), new iv4(i45Var, b));
                return;
            case 11:
                s65 s65Var2 = (s65) this.b;
                String str11 = (String) this.h;
                rfc rfcVar2 = (rfc) this.c;
                o65 o65Var = (o65) this.d;
                v45 v45Var = (v45) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.f;
                if (str11 != null) {
                    rfcVar2.a(str11);
                    return;
                } else if (!s65Var2.A(o65Var) || s65Var2.i(o65Var)) {
                    rfcVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    s65Var2.f.sendRequestTyped(sendtransfer, new lc((byte) 0), new pn1(s65Var2, rfcVar2, o65Var, v45Var, sendtransfer, (byte) 6));
                    return;
                }
            case 12:
                s65 s65Var3 = (s65) this.b;
                String str12 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                p65 p65Var2 = (p65) this.d;
                byte[] bArr3 = p65Var2.b;
                wf2 wf2Var = (wf2) this.e;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.f;
                org.telegram.ui.Wallet.c cVar3 = s65Var3.b;
                if (!TextUtils.equals(str12, cVar3.x()) || !Arrays.equals(bArr2, cVar3.D())) {
                    Arrays.fill(bArr3, (byte) 0);
                    wf2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = new TL_wallet.inputTonConnectOauthSession();
                inputtonconnectoauthsession.session_id = tonconnectsession2.id;
                inputtonconnectoauthsession.challenge_answer = bArr3;
                inputtonconnectoauthsession.body = p65Var2.c;
                inputtonconnectoauthsession.proof = p65Var2.d;
                wf2Var.a(inputtonconnectoauthsession, null);
                return;
            case 13:
                s65 s65Var4 = (s65) this.b;
                o65 o65Var2 = (o65) this.c;
                v45 v45Var2 = (v45) this.d;
                i45 i45Var2 = (i45) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str13 = (String) this.h;
                if (!s65Var4.A(o65Var2) || s65Var4.i(o65Var2)) {
                    s65Var4.y(o65Var2, v45Var2, null, 0, "Request expired or wallet changed", i45Var2);
                    return;
                } else {
                    s65Var4.y(o65Var2, v45Var2, jSONObject, jSONObject != null ? -1 : 0, str13, i45Var2);
                    return;
                }
            case 14:
                f75 f75Var = (f75) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                bp1 bp1Var = (bp1) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                r65 r65Var = (r65) this.h;
                if (f75Var.e || f75Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new xc6(hm.L(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(nd6.V(null, null, 2131742738, spannableStringBuilder));
                bp1Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(r65Var, new s55((Object) f75Var, (Object) iArr2, (Object) cVar4, (Object) textView, (Object) r65Var, (Object) bp1Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(nd6.M0(2131742585, null));
                bp1Var.run();
                return;
            case 15:
                ue6 ue6Var = (ue6) this.b;
                String str14 = (String) this.h;
                String str15 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                hf6.R.remove(ue6Var);
                ue6Var.K(str14, str15, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 16:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr = (boolean[]) this.c;
                rfc rfcVar3 = (rfc) this.d;
                ie ieVar3 = (ie) this.e;
                boolean[] zArr2 = (boolean[]) this.h;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                } catch (Exception e) {
                    e = e;
                    z = true;
                }
                try {
                } catch (Exception e2) {
                    e = e2;
                    z2 = false;
                    fd4.g(e, z);
                    z3 = z2;
                    if (z3) {
                    }
                    if (ieVar3 != null) {
                    }
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    String p0 = hm.p0(0, "jpg");
                    ContentValues contentValues = new ContentValues();
                    Uri contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                    z = true;
                    contentValues.put("relative_path", new File(Environment.DIRECTORY_PICTURES, "Telegram") + File.separator);
                    contentValues.put("_display_name", p0);
                    contentValues.put("mime_type", "image/jpeg");
                    contentValues.put("mime_type", "image/jpeg");
                    Uri insert = a.b.getContentResolver().insert(contentUri, contentValues);
                    if (insert != null) {
                        OutputStream openOutputStream = a.b.getContentResolver().openOutputStream(insert);
                        if (openOutputStream != null) {
                            try {
                                MediaController.M0(file3, file4, openOutputStream, zArr);
                                z2 = !zArr[0];
                            } finally {
                            }
                        } else {
                            z2 = false;
                        }
                        if (openOutputStream != null) {
                            try {
                                openOutputStream.close();
                            } catch (Exception e3) {
                                e = e3;
                                fd4.g(e, z);
                                z3 = z2;
                                if (z3) {
                                }
                                if (ieVar3 != null) {
                                }
                            }
                        }
                        if (z2) {
                            uri = insert;
                        } else {
                            try {
                                a.b.getContentResolver().delete(insert, null, null);
                            } catch (Exception unused) {
                            }
                        }
                        z3 = z2;
                        if (z3 && rfcVar3 != null) {
                            hm.c3(new jp6(rfcVar3, uri, b2));
                        }
                        if (ieVar3 != null) {
                            hm.c3(new hp6(ieVar3, zArr2, (byte) 2));
                            return;
                        }
                        return;
                    }
                } else {
                    z = true;
                    File file5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                    file5.mkdirs();
                    File file6 = new File(file5, hm.p0(0, "jpg"));
                    if (!file6.exists()) {
                        file6.createNewFile();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file6);
                    try {
                        MediaController.M0(file3, file4, fileOutputStream, zArr);
                        fileOutputStream.close();
                        if (zArr[0]) {
                            file6.delete();
                        } else {
                            hm.d(file6.getAbsoluteFile());
                            uri = Uri.fromFile(file6);
                            z3 = true;
                            if (z3) {
                                hm.c3(new jp6(rfcVar3, uri, b2));
                            }
                            if (ieVar3 != null) {
                            }
                        }
                    } finally {
                    }
                }
                z3 = false;
                if (z3) {
                }
                if (ieVar3 != null) {
                }
            case 17:
                i37 i37Var = (i37) this.c;
                String str16 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                ye7 ye7Var2 = (ye7) this.b;
                nh7 nh7Var = (nh7) this.f;
                p37 p37Var = i37Var.e;
                String str17 = p37Var.r0;
                if (str17 == null || !str17.equals(str16)) {
                    return;
                }
                if (tL_error3 == null) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject5;
                    if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                        TLRPC.User user2 = tL_contacts_resolvedPeer.users.get(0);
                        ye7Var2.j4(user2, false, false);
                        nh7Var.n1(tL_contacts_resolvedPeer.users, null, true, true);
                        user = user2;
                    }
                }
                p37Var.R(user);
                p37Var.u0 = 0;
                return;
            case 18:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                wqb wqbVar3 = (wqb) this.d;
                c61 c61Var2 = (c61) this.e;
                q71 q71Var = (q71) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new d41(o21.a(context), wqbVar3).g0(tL_error4, false);
                    return;
                }
                c61Var2.setLoading(false);
                q71Var.dismiss();
                ht2.v(null, 2131746650, new d41(o21.a(context), wqbVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 19:
                ye7 ye7Var3 = (ye7) this.b;
                ie ieVar4 = (ie) this.c;
                dr1 dr1Var = (dr1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (ieVar4 != null) {
                    try {
                        ieVar4.dismiss();
                    } catch (Exception e4) {
                        fd4.g(e4, true);
                    }
                }
                if (dr1Var != null) {
                    dr1Var.c(false);
                }
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject6;
                ye7Var3.k4(messages_messages.users, false);
                ye7Var3.d4(messages_messages.chats, false);
                ye7Var3.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
                eVar.presentFragment(new zv1(bundle), true);
                return;
            case 20:
                ((j38) this.b).y1((TLRPC.TL_error) this.c, (String) this.h, (r28) this.d, (TLObject) this.e, (TL_account.sendVerifyPhoneCode) this.f);
                return;
            case 21:
                he9 he9Var = (he9) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                CharSequence charSequence = (CharSequence) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                byte[] bArr4 = (byte[]) this.f;
                String str18 = (String) this.h;
                is1 is1Var = he9Var.l1;
                if ((is1Var.getCurrentView() instanceof ge9) && (c61Var = ((ge9) is1Var.getCurrentView()).s) != null) {
                    c61Var.setLoading(false);
                }
                if (tLObject7 == null) {
                    if (tL_error5 != null) {
                        if (!he9Var.o1 && "MESSAGE_ID_REQUIRED".equals(tL_error5.text)) {
                            long j2 = he9Var.t1;
                            String charSequence2 = charSequence.toString();
                            int i6 = zv1.Dd;
                            e S = LaunchActivity.S();
                            if (S != null) {
                                Bundle bundle2 = new Bundle();
                                if (fh3.D(j2)) {
                                    bundle2.putLong("user_id", j2);
                                } else {
                                    bundle2.putLong("chat_id", -j2);
                                }
                                bundle2.putString("reportTitle", charSequence2);
                                bundle2.putByteArray("reportOption", bArr4);
                                bundle2.putString("reportMessage", str18);
                                S.presentFragment(new zv1(bundle2));
                            }
                        } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error5.text)) {
                            de9 de9Var3 = he9Var.u1;
                            if (de9Var3 != null) {
                                de9Var3.i();
                            }
                        } else if ("AD_EXPIRED".equals(tL_error5.text) && (de9Var = he9Var.u1) != null) {
                            de9Var.d();
                        }
                        he9Var.dismiss();
                        return;
                    }
                    return;
                }
                boolean z5 = tLObject7 instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
                if (!z5 && !(tLObject7 instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject7 instanceof TLRPC.TL_reportResultAddComment)) {
                    if (tLObject7 instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        ye7.t1(he9Var.a).n0(false);
                        de9 de9Var4 = he9Var.u1;
                        if (de9Var4 != null) {
                            de9Var4.f();
                            he9Var.dismiss();
                            return;
                        }
                        return;
                    }
                    if (((tLObject7 instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject7 instanceof TLRPC.TL_reportResultReported)) && (de9Var2 = he9Var.u1) != null) {
                        de9Var2.d();
                        he9Var.dismiss();
                        return;
                    }
                    return;
                }
                is1Var.F(is1Var.b + 1);
                ge9 ge9Var = (ge9) is1Var.getViewPages()[1];
                if (ge9Var != null) {
                    scc sccVar = ge9Var.f;
                    if (tLObject7 instanceof TLRPC.TL_reportResultChooseOption) {
                        ge9Var.b = null;
                        ge9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject7;
                        ge9Var.d = null;
                        sccVar.g3.O(false);
                    } else if (tLObject7 instanceof TLRPC.TL_reportResultAddComment) {
                        ge9Var.b((TLRPC.TL_reportResultAddComment) tLObject7);
                    } else if (z5) {
                        ge9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject7;
                        ge9Var.c = null;
                        ge9Var.d = null;
                        sccVar.g3.O(false);
                    }
                    if (charSequence != null) {
                        jp0 jp0Var = ge9Var.h;
                        ((TextView) jp0Var.b).setText(charSequence);
                        ((TextView) jp0Var.b).getText();
                        jp0Var.measure(View.MeasureSpec.makeMeasureSpec(hm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(120.0f), TLObject.FLAG_31));
                        if (sccVar != null) {
                            sccVar.g3.O(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 22:
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.b;
                Context context2 = (Context) this.c;
                wqb wqbVar4 = (wqb) this.d;
                byte[] bArr5 = (byte[]) this.e;
                e eVar2 = (e) this.f;
                op9 op9Var = (op9) this.h;
                he9 he9Var2 = new he9(context2, wqbVar4, 0L, bArr5);
                he9Var2.J0(tL_channels_sponsoredMessageReportResultChooseOption);
                he9Var2.u1 = new nba(eVar2, context2, wqbVar4, op9Var);
                he9Var2.show();
                return;
            case 23:
                a();
                return;
            case 24:
                b();
                return;
            case 25:
                c();
                return;
            case 26:
                d();
                return;
            case 27:
                e();
                return;
            case 28:
                f();
                return;
            default:
                jaa jaaVar2 = (jaa) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                v9a v9aVar = (v9a) this.e;
                String str19 = (String) this.h;
                s67 s67Var3 = (s67) this.f;
                if (!(tLObject8 instanceof TLRPC.TL_messageMediaPhoto)) {
                    v9aVar.c();
                    return;
                }
                TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject8).photo;
                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                tL_inputPhoto.id = photo.id;
                tL_inputPhoto.access_hash = photo.access_hash;
                tL_inputPhoto.file_reference = photo.file_reference;
                if (inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument) {
                    inputMedia.flags |= 64;
                    inputMedia.video_cover = tL_inputPhoto;
                } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                    inputMedia.flags |= 8;
                    inputMedia.video_cover = tL_inputPhoto;
                }
                v9aVar.j = null;
                v9aVar.i = null;
                HashMap hashMap2 = v9aVar.E;
                if (hashMap2 != null) {
                    hashMap2.remove(str19 + "_ct");
                }
                int indexOf = v9aVar.x.indexOf(s67Var3);
                ArrayList arrayList14 = v9aVar.A;
                if (arrayList14 != null && indexOf >= 0 && indexOf < arrayList14.size()) {
                    TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) v9aVar.A.get(indexOf);
                    if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                        inputMedia2.flags |= 64;
                        inputMedia2.video_cover = tL_inputPhoto;
                    }
                }
                HashMap hashMap3 = v9aVar.E;
                if (hashMap3 != null) {
                    if (hashMap3.containsKey(str19 + "_t")) {
                        photoSize = (TLRPC.PhotoSize) v9aVar.E.get(str19 + "_t");
                    }
                }
                v9aVar.g = photoSize;
                if (inputMedia.thumb != null || photoSize == null || photoSize.location == null) {
                    jaaVar2.s0(v9aVar, false);
                    return;
                } else {
                    v9aVar.p = true;
                    jaaVar2.L(v9aVar, indexOf);
                    return;
                }
        }
    }

    public /* synthetic */ cb7(qw0 qw0Var, File file, ie ieVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = qw0Var;
        this.f = file;
        this.c = ieVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ cb7(kp7 kp7Var, Object obj, Object obj2, String str, TLObject tLObject, Object obj3, byte b) {
        this.a = b;
        this.b = kp7Var;
        this.c = obj;
        this.d = obj2;
        this.h = str;
        this.e = tLObject;
        this.f = obj3;
    }

    public /* synthetic */ cb7(j38 j38Var, TLRPC.TL_error tL_error, String str, r28 r28Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 20;
        this.b = j38Var;
        this.c = tL_error;
        this.h = str;
        this.d = r28Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public /* synthetic */ cb7(jaa jaaVar, TLObject tLObject, TLRPC.InputMedia inputMedia, v9a v9aVar, String str, s67 s67Var) {
        this.a = (byte) 29;
        this.b = jaaVar;
        this.c = tLObject;
        this.d = inputMedia;
        this.e = v9aVar;
        this.h = str;
        this.f = s67Var;
    }

    public /* synthetic */ cb7(jaa jaaVar, TLRPC.TL_photo tL_photo, s67 s67Var, File file, v9a v9aVar, String str) {
        this.a = (byte) 28;
        this.b = jaaVar;
        this.c = tL_photo;
        this.d = s67Var;
        this.f = file;
        this.e = v9aVar;
        this.h = str;
    }

    public /* synthetic */ cb7(File file, File file2, boolean[] zArr, rfc rfcVar, ie ieVar, boolean[] zArr2) {
        this.a = (byte) 16;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = rfcVar;
        this.e = ieVar;
        this.h = zArr2;
    }

    public /* synthetic */ cb7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ cb7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
