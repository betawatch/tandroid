// default package

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.car.app.IOnDoneCallback;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uu8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ uu8(xca xcaVar, TLRPC.TL_error tL_error, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet, TLObject tLObject) {
        this.a = (byte) 19;
        this.b = xcaVar;
        this.d = tL_error;
        this.e = tL_stickers_createStickerSet;
        this.c = tLObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:329:0x089c, code lost:
    
        if (r7 == null) goto L274;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Uri fromFile;
        int indexOf;
        int a;
        byte b = 20;
        String str = null;
        r7 = null;
        SQLiteCursor sQLiteCursor = null;
        str = null;
        char c = 1;
        r9 = true;
        boolean z = true;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                RectF rectF = ProfileActivity.a7;
                if (tLObject instanceof TL_fragment.TL_collectibleInfo) {
                    ut4.a(profileActivity.getParentActivity(), 0, tL_username.username, profileActivity.e1 != 0 ? profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)) : profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1)), (TL_fragment.TL_collectibleInfo) tLObject, profileActivity.A0);
                    return;
                } else {
                    c41.e0(tL_error);
                    return;
                }
            case 1:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                int[] iArr = (int[]) this.e;
                RectF rectF2 = ProfileActivity.a7;
                if (!(tLObject2 instanceof TLRPC.TL_boolTrue)) {
                    profileActivity2.getClass();
                    c41.b0(profileActivity2).g0(tL_error2, false);
                }
                if (profileActivity2.r4 == iArr[0]) {
                    profileActivity2.r4 = 0;
                    return;
                }
                return;
            case 2:
                qd qdVar = (qd) this.b;
                boolean[] zArr = (boolean[]) this.c;
                Activity activity = (Activity) this.e;
                File file = (File) this.d;
                RectF rectF3 = ProfileActivity.a7;
                try {
                    qdVar.dismiss();
                } catch (Exception unused) {
                }
                if (!zArr[0]) {
                    if (activity != null) {
                        Toast.makeText(activity, qf6.M0(2131751062, null), 0).show();
                        return;
                    }
                    return;
                }
                int i = Build.VERSION.SDK_INT;
                if (i >= 24) {
                    a.d();
                    fromFile = FileProvider.c(activity, "org.telegram.messenger.beta.provider", file);
                } else {
                    fromFile = Uri.fromFile(file);
                }
                Intent intent = new Intent("android.intent.action.SEND");
                if (i >= 24) {
                    intent.addFlags(1);
                }
                intent.setType("message/rfc822");
                intent.putExtra("android.intent.extra.EMAIL", "");
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + qf6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                return;
            case 3:
                mw8 mw8Var = (mw8) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ygc ygcVar = (ygc) this.e;
                TLRPC.Photo photo = (TLRPC.Photo) this.d;
                ProfileActivity profileActivity3 = mw8Var.b;
                profileActivity3.o0.d1--;
                if (tLObject3 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject3;
                    profileActivity3.getMessagesController().k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = profileActivity3.getMessagesController().X1(Long.valueOf(ygcVar.n));
                    TLRPC.Photo photo2 = tL_photos_photo.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity3.o0.W0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (X1 != null) {
                            X1.photo.photo_id = tL_photos_photo.photo.id;
                            ygcVar.v(X1);
                            ygcVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                yw8 yw8Var = (yw8) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_username tL_username2 = (TLRPC.TL_username) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                ProfileActivity profileActivity4 = yw8Var.c.e;
                profileActivity4.w3(null);
                if (!(tLObject4 instanceof TL_fragment.TL_collectibleInfo)) {
                    c41.e0(tL_error3);
                    return;
                }
                TLObject X12 = profileActivity4.e1 != 0 ? profileActivity4.getMessagesController().X1(Long.valueOf(profileActivity4.e1)) : profileActivity4.getMessagesController().M0(Long.valueOf(profileActivity4.f1));
                if (profileActivity4.getParentActivity() != null) {
                    ut4.a(profileActivity4.getParentActivity(), 0, tL_username2.username, X12, (TL_fragment.TL_collectibleInfo) tLObject4, profileActivity4.A0);
                    return;
                }
                return;
            case 5:
                final lz8 lz8Var = (lz8) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                c15 c15Var = (c15) this.e;
                final View view = (View) this.d;
                sla slaVar = lz8Var.a;
                if (savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    c15Var.i(savedStarGift, true, false);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = lz8Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(lz8Var.b).sendRequest(savestargift, null, 64);
                }
                boolean z2 = savedStarGift.pinned_to_top;
                final boolean z3 = !z2;
                if (lz8Var.e.r(savedStarGift, z3, false)) {
                    new oz8(lz8Var.getContext(), slaVar.c, savedStarGift, lz8Var.c, new iic() { // from class: fz8
                        @Override // iic
                        public final Object run() {
                            ((c15) view).d(z3, true);
                            lz8 lz8Var2 = lz8.this;
                            lz8Var2.f.z0(0);
                            return c41.b0(lz8Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z2) {
                    zt2.v(null, 2131749818, c41.b0(slaVar.a), R.raw.ic_unpin, 36);
                } else {
                    c41.b0(slaVar.a).I(R.raw.ic_pin, qf6.M0(2131750026, null), qf6.M0(2131750027, null)).j();
                }
                ((c15) view).d(z3, true);
                lz8Var.f.z0(0);
                return;
            case 6:
                nfc nfcVar = (nfc) this.b;
                u49 u49Var = (u49) this.c;
                ric ricVar = (ric) this.e;
                qic qicVar = (qic) this.d;
                if (u49.d(nfcVar.getParentActivity())) {
                    u49Var.e();
                    wc8 wc8Var = new wc8(10, false, false, null);
                    wc8Var.J = (byte) 1;
                    wc8Var.K = false;
                    wc8Var.F = false;
                    wc8Var.Y = new oo3((Object) ricVar, (Object) nfcVar, (Object) qicVar, (byte) 26);
                    nfcVar.presentFragment(wc8Var);
                    return;
                }
                return;
            case 7:
                String str2 = (String) this.b;
                ric ricVar2 = (ric) this.c;
                e eVar = (e) this.e;
                qic qicVar2 = (qic) this.d;
                try {
                    Point d1 = pl.d1();
                    Bitmap H = dr5.H(str2, null, d1.x, d1.y, true);
                    if (H != null) {
                        str = u49.l(H, ricVar2);
                        H.recycle();
                    }
                } catch (Throwable th) {
                    ve4.g(th, true);
                }
                pl.e3(new r49(eVar, str, qicVar2));
                return;
            case 8:
                l69 l69Var = (l69) this.b;
                pj7 pj7Var = (pj7) this.c;
                k69 k69Var = (k69) this.e;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.d;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        sQLiteCursor = pj7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(k69Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(0)));
                        }
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    pl.e3(new uu8((Object) l69Var, (Object) arrayList2, (Object) k69Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 9));
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th2;
                }
            case 9:
                l69 l69Var2 = (l69) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                k69 k69Var2 = (k69) this.e;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages2 = (TLRPC.TL_messages_sendQuickReplyMessages) this.d;
                int i2 = l69Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < k69Var2.a()) {
                    TLRPC.TL_messages_getQuickReplyMessages tL_messages_getQuickReplyMessages = new TLRPC.TL_messages_getQuickReplyMessages();
                    tL_messages_getQuickReplyMessages.shortcut_id = k69Var2.a;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_messages_getQuickReplyMessages, new ts8(l69Var2, arrayList3, tL_messages_sendQuickReplyMessages2, (byte) 6));
                    return;
                } else {
                    tL_messages_sendQuickReplyMessages2.id = arrayList3;
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        tL_messages_sendQuickReplyMessages2.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(i2).sendRequest(tL_messages_sendQuickReplyMessages2, null);
                    return;
                }
            case 10:
                y66 y66Var = (y66) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str3 = (String) this.e;
                nf9 nf9Var = (nf9) this.d;
                if (y66Var != null && ((i76) y66Var).b.compareTo(x66.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str3, nf9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str3, new IllegalStateException("Lifecycle is not at least created when dispatching " + nf9Var));
                return;
            case 11:
                yi9 yi9Var = (yi9) this.b;
                dy5 dy5Var = (dy5) this.c;
                ei2 ei2Var = (ei2) this.e;
                a8[] a8VarArr = (a8[]) this.d;
                dy5Var.y0 = true;
                pi9 pi9Var = yi9Var.e;
                ei2Var.a(pi9Var.m(), true);
                a8 a8Var = a8VarArr[1];
                if (a8Var != null) {
                    a8Var.setChecked(pi9Var.s);
                }
                a8 a8Var2 = a8VarArr[2];
                if (a8Var2 != null) {
                    a8Var2.setChecked(pi9Var.t);
                }
                a8 a8Var3 = a8VarArr[3];
                if (a8Var3 != null) {
                    a8Var3.setChecked(pi9Var.u);
                    return;
                }
                return;
            case 12:
                jt9 jt9Var = (jt9) this.b;
                mu9 mu9Var = (mu9) this.c;
                mu9 mu9Var2 = (mu9) this.e;
                Handler handler = (Handler) this.d;
                if (jt9Var.r0 && jt9Var.W == 0 && jt9Var.T) {
                    jt9Var.N.f(jt9Var.L, jt9Var.D, false);
                    jt9Var.U = false;
                    jt9Var.V = false;
                    jt9Var.c0 = 0.0f;
                    jt9Var.W = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    jt9Var.X = elapsedRealtimeNanos;
                    jt9Var.Y = elapsedRealtimeNanos;
                    jt9Var.d0 = mu9Var;
                    jt9Var.e0 = mu9Var2;
                    String[] strArr = wu9.a;
                    synchronized (wu9.class) {
                        wu9.b();
                        if (mu9Var == mu9Var2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = wu9.a(mu9Var == mu9.b ? 0 : 1);
                    }
                    jt9Var.b0 = a;
                    jt9Var.Z = ((Math.max(210, Math.min(es7.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    jt9Var.a0 = (r4 - r5) * 1000000;
                    jt9Var.i.b("synthetic camera switch started: from=" + mu9Var + ", to=" + mu9Var2 + ", expectedWaitMs=" + jt9Var.b0 + ", targetBlurRadiusPx=" + (((jt9Var.N.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((jt9Var.Z + jt9Var.a0) / 1000000));
                    jt9Var.Q = -1L;
                    handler.removeCallbacks(jt9Var.y0);
                    handler.post(jt9Var.y0);
                    return;
                }
                return;
            case 13:
                xy9 xy9Var = (xy9) this.b;
                vy9 vy9Var = xy9Var.n;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList4 = (ArrayList) this.e;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                ArrayList arrayList5 = xy9Var.i;
                ArrayList arrayList6 = xy9Var.c;
                int i4 = xy9Var.a;
                boolean z4 = xy9Var.b;
                if (tLObject5 instanceof TLRPC.TL_messages_savedDialogs) {
                    xy9Var.e = true;
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject5;
                    ah7.s1(i4).k4(tL_messages_savedDialogs.users, false);
                    ah7.s1(i4).d4(tL_messages_savedDialogs.chats, false);
                    pj7.a0(i4).o1(tL_messages_savedDialogs.users, tL_messages_savedDialogs.chats, true, true);
                    pj7.a0(i4).l1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 3, 0L);
                    for (int i5 = 0; i5 < tL_messages_savedDialogs.dialogs.size(); i5++) {
                        wy9 b2 = wy9.b(i4, tL_messages_savedDialogs.dialogs.get(i5), tL_messages_savedDialogs.messages);
                        int i6 = 0;
                        while (true) {
                            if (i6 < arrayList6.size()) {
                                if (((wy9) arrayList6.get(i6)).a == b2.a) {
                                    b2.e = ((wy9) arrayList6.get(i6)).e;
                                    ((wy9) arrayList6.get(i6)).b = b2.b;
                                } else {
                                    i6++;
                                }
                            }
                        }
                        int i7 = 0;
                        while (true) {
                            if (i7 >= arrayList5.size()) {
                                arrayList5.add(b2);
                                if (b2.d()) {
                                    xy9Var.h++;
                                }
                            } else if (((wy9) arrayList5.get(i7)).a != b2.a) {
                                i7++;
                            }
                        }
                    }
                    xy9Var.f = true;
                    xy9Var.g = tL_messages_savedDialogs.dialogs.size();
                    xy9Var.l();
                    pl.r(vy9Var);
                    pl.f3(vy9Var, 450L);
                    xy9Var.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsSlice) {
                    xy9Var.e = true;
                    TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice = (TLRPC.TL_messages_savedDialogsSlice) tLObject5;
                    ah7.s1(i4).k4(tL_messages_savedDialogsSlice.users, false);
                    ah7.s1(i4).d4(tL_messages_savedDialogsSlice.chats, false);
                    pj7.a0(i4).o1(tL_messages_savedDialogsSlice.users, tL_messages_savedDialogsSlice.chats, true, true);
                    pj7.a0(i4).l1(tL_messages_savedDialogsSlice.messages, false, true, false, 0, false, 3, 0L);
                    for (int i8 = 0; i8 < tL_messages_savedDialogsSlice.dialogs.size(); i8++) {
                        wy9 b3 = wy9.b(i4, tL_messages_savedDialogsSlice.dialogs.get(i8), tL_messages_savedDialogsSlice.messages);
                        int i9 = 0;
                        while (true) {
                            if (i9 < arrayList6.size()) {
                                if (((wy9) arrayList6.get(i9)).a == b3.a) {
                                    b3.e = ((wy9) arrayList6.get(i9)).e;
                                    ((wy9) arrayList6.get(i9)).b = b3.b;
                                } else {
                                    i9++;
                                }
                            }
                        }
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList5.size()) {
                                arrayList5.add(b3);
                                if (b3.d()) {
                                    xy9Var.h++;
                                }
                            } else if (((wy9) arrayList5.get(i10)).a != b3.a) {
                                i10++;
                            }
                        }
                    }
                    xy9Var.g = tL_messages_savedDialogsSlice.count;
                    ArrayList arrayList7 = xy9Var.j;
                    int i11 = 0;
                    for (int i12 = 0; i12 < arrayList7.size(); i12++) {
                        if (((wy9) arrayList7.get(i12)).b) {
                            i11++;
                        }
                    }
                    if (arrayList5.size() + i11 < xy9Var.g && tL_messages_savedDialogsSlice.dialogs.size() != 0) {
                        z = false;
                    }
                    xy9Var.f = z;
                    xy9Var.l();
                    pl.r(vy9Var);
                    pl.f3(vy9Var, 450L);
                    xy9Var.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsNotModified) {
                    xy9Var.e = true;
                    arrayList5.addAll(arrayList4);
                    xy9Var.g = ((TLRPC.TL_messages_savedDialogsNotModified) tLObject5).count;
                    xy9Var.h = 0;
                    for (int i13 = 0; i13 < arrayList4.size(); i13++) {
                        if (((wy9) arrayList4.get(i13)).d()) {
                            xy9Var.h++;
                        }
                    }
                    boolean z5 = xy9Var.f;
                    boolean z6 = arrayList5.size() >= xy9Var.g;
                    xy9Var.f = z6;
                    xy9Var.b = false;
                    if (z6 && !z5) {
                        xy9Var.l();
                    }
                } else if (tL_error4 != null) {
                    xy9Var.e = true;
                    if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error4.text)) {
                        xy9Var.b = true;
                    }
                }
                if (xy9Var.b != z4) {
                    ah7.s1(i4).a4.edit().putBoolean("savedMessagesUnsupported", xy9Var.b).apply();
                }
                xy9Var.d = false;
                return;
            case 14:
                s2a s2aVar = (s2a) this.b;
                sl3 sl3Var = (sl3) this.c;
                Activity activity2 = (Activity) this.e;
                dy5 dy5Var2 = (dy5) this.d;
                sl3Var.showDialog(new sh5(activity2, sl3Var.getResourceProvider(), new zo9(s2aVar, sl3Var, b)));
                dy5Var2.v();
                return;
            case 15:
                s2a s2aVar2 = (s2a) this.b;
                sl3 sl3Var2 = (sl3) this.c;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.e;
                dy5 dy5Var3 = (dy5) this.d;
                byte[] bArr = tL_sponsoredPeer.random_id;
                stb resourceProvider = sl3Var2.getResourceProvider();
                zo9 zo9Var = new zo9(s2aVar2, tL_sponsoredPeer, (byte) 19);
                int i14 = yg9.r1;
                int currentAccount = sl3Var2.getCurrentAccount();
                Activity parentActivity = sl3Var2.getParentActivity();
                if (parentActivity != null) {
                    TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
                    tL_messages_reportSponsoredMessage.random_id = bArr;
                    tL_messages_reportSponsoredMessage.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new du(parentActivity, resourceProvider, bArr, sl3Var2, zo9Var, currentAccount));
                }
                dy5Var3.v();
                return;
            case 16:
                dda ddaVar = (dda) this.b;
                pca pcaVar = (pca) this.c;
                File file2 = (File) this.e;
                u87 u87Var = (u87) this.d;
                TLRPC.Document F0 = pcaVar.m.F0();
                if (F0.thumbs.isEmpty() || (F0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap H2 = dr5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (H2 != null) {
                            F0.thumbs.clear();
                            F0.thumbs.add(dr5.V(H2, 90.0f, 90.0f, 55, pcaVar.d != null));
                            H2.recycle();
                        }
                    } catch (Exception e3) {
                        F0.thumbs.clear();
                        ve4.g(e3, true);
                    }
                }
                pl.e3(new zt7(ddaVar, pcaVar, file2, F0, u87Var, (byte) 23));
                return;
            case 17:
                dda ddaVar2 = (dda) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                pca pcaVar2 = (pca) this.e;
                String str4 = (String) this.d;
                if (tLObject6 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    iw6 mediaDataController = ddaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.J.k(stickerSet.id, tL_messages_stickerSet);
                        String str5 = tL_messages_stickerSet.set.short_name;
                        if (str5 != null) {
                            mediaDataController.O.put(str5.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) pcaVar2.h;
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_documentAttributeSticker_layer55.stickerset = tL_inputStickerSetShortName;
                    tL_inputStickerSetShortName.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    c = 0;
                }
                ArrayList arrayList8 = (ArrayList) ddaVar2.a.remove(str4);
                if (arrayList8 == null || arrayList8.isEmpty()) {
                    return;
                }
                if (c != 0) {
                    ddaVar2.getMessagesStorage().t1(((pca) arrayList8.get(0)).m.k, null, null, false);
                }
                h3a secretChatHelper = ddaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) pcaVar2.d;
                u87 u87Var2 = pcaVar2.m;
                secretChatHelper.j(decryptedMessage, u87Var2.k, pcaVar2.n, null, null, u87Var2);
                return;
            case 18:
                rca rcaVar = (rca) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport = (TLRPC.TL_messages_initHistoryImport) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                boolean z7 = tLObject7 instanceof TLRPC.TL_messages_historyImport;
                uca ucaVar = rcaVar.b;
                dda ddaVar3 = ucaVar.q;
                if (!z7) {
                    ddaVar3.E.l(ucaVar.j);
                    ddaVar3.getNotificationCenter().k(es7.v1, Long.valueOf(ucaVar.j), tL_messages_initHistoryImport, tL_error5);
                    return;
                }
                ucaVar.k = ((TLRPC.TL_messages_historyImport) tLObject7).id;
                ArrayList arrayList9 = ucaVar.f;
                HashSet hashSet = ucaVar.c;
                hashSet.remove(ucaVar.a);
                ddaVar3.getNotificationCenter().k(es7.v1, Long.valueOf(ucaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = ucaVar.g;
                    tL_messages_startHistoryImport.import_id = ucaVar.k;
                    ddaVar3.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new tca(ucaVar, tL_messages_startHistoryImport));
                }
                ucaVar.n = SystemClock.elapsedRealtime();
                int size = arrayList9.size();
                for (int i15 = 0; i15 < size; i15++) {
                    ddaVar3.getFileLoader().j0(false, 67108864, (String) arrayList9.get(i15), true);
                }
                return;
            case 19:
                xca xcaVar = (xca) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = (TLRPC.TL_stickers_createStickerSet) this.e;
                TLObject tLObject8 = (TLObject) this.c;
                yca ycaVar = xcaVar.b;
                dda ddaVar4 = ycaVar.o;
                ddaVar4.G.remove(ycaVar.e);
                if (tL_error6 == null) {
                    ddaVar4.getNotificationCenter().k(es7.w1, ycaVar.e);
                } else {
                    ddaVar4.getNotificationCenter().k(es7.w1, ycaVar.e, tL_stickers_createStickerSet, tL_error6);
                }
                if (tLObject8 instanceof TLRPC.TL_messages_stickerSet) {
                    if (ddaVar4.getNotificationCenter().a.indexOfKey(es7.x1) >= 0) {
                        ddaVar4.getNotificationCenter().k(es7.x1, tLObject8);
                        return;
                    } else {
                        ddaVar4.getMediaDataController().i2(null, tLObject8, 2, null, false, false);
                        return;
                    }
                }
                return;
            case 20:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                qd qdVar2 = (qd) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.d;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.e;
                sessionsActivity.getClass();
                try {
                    qdVar2.dismiss();
                } catch (Exception e4) {
                    ve4.g(e4, true);
                }
                if (tL_error7 == null) {
                    sessionsActivity.d.remove(tL_webAuthorization);
                    sessionsActivity.r0();
                    kga kgaVar = sessionsActivity.a;
                    if (kgaVar != null) {
                        kgaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                qd qdVar3 = (qd) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.e;
                sessionsActivity2.getClass();
                try {
                    qdVar3.dismiss();
                } catch (Exception e5) {
                    ve4.g(e5, true);
                }
                if (tL_error8 == null) {
                    sessionsActivity2.d.remove(tL_authorization);
                    sessionsActivity2.e.remove(tL_authorization);
                    sessionsActivity2.r0();
                    kga kgaVar2 = sessionsActivity2.a;
                    if (kgaVar2 != null) {
                        kgaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                jga jgaVar = (jga) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.d;
                eb1 eb1Var = (eb1) this.e;
                jgaVar.a = tLObject9;
                jgaVar.b = tL_error9;
                eb1Var.run();
                return;
            case 23:
                ((gha) this.b).e0((TLRPC.TL_error) this.d, (TLObject) this.c, (String) this.e);
                return;
            case 24:
                TLObject tLObject10 = (TLObject) this.c;
                boolean[] zArr2 = (boolean[]) this.b;
                xu0 xu0Var = (xu0) this.e;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                if (!(tLObject10 instanceof TLRPC.TL_boolTrue)) {
                    if (zArr2[0]) {
                        return;
                    }
                    zArr2[0] = true;
                    xu0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                userFull.bot_can_manage_emoji_status = true;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                xu0Var.a(Boolean.TRUE, "allowed");
                return;
            case 25:
                zja zjaVar = (zja) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                hja hjaVar = (hja) this.e;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                atomicReference.set(null);
                hjaVar.didReceivedNotification(es7.t5, zjaVar.a, Long.valueOf(-dialog.id));
                return;
            case 26:
                q0b q0bVar = (q0b) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.e;
                x51[] x51VarArr = (x51[]) this.d;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                TL_stars.StarGift m1 = q0bVar.m1();
                yy4.c(q0bVar.a).j(m1.gift_id, new gv0(q0bVar, m1, starGiftAttribute, x51VarArr, zArr3, (byte) 8));
                return;
            case 27:
                q0b q0bVar2 = (q0b) this.b;
                TLObject tLObject11 = (TLObject) this.c;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.e;
                String str6 = (String) this.d;
                if (tLObject11 instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject11;
                    if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !q0bVar2.I && q0bVar2.W2 == nftitem && TextUtils.equals(q0bVar2.z2, str6)) {
                        ah7.s1(q0bVar2.a).k4(tL_payments_uniqueStarGift.users, false);
                        ah7.s1(q0bVar2.a).d4(tL_payments_uniqueStarGift.chats, false);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                        nftitem.gift = tL_starGiftUnique;
                        q0bVar2.h2(str6, tL_starGiftUnique, q0bVar2.x2);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                q0b q0bVar3 = (q0b) this.b;
                TLObject tLObject12 = (TLObject) this.c;
                is9 is9Var = (is9) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.d;
                if (!(tLObject12 instanceof TLRPC.TL_messages_chatFull)) {
                    u31 Z = q0bVar3.j().Z(tL_error10);
                    Z.u = true;
                    Z.j();
                    return;
                }
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject12;
                ah7.s1(q0bVar3.a).k4(tL_messages_chatFull.users, false);
                ah7.s1(q0bVar3.a).d4(tL_messages_chatFull.chats, false);
                ah7.s1(q0bVar3.a).c4(tL_messages_chatFull.full_chat);
                if (tL_messages_chatFull.full_chat.stargifts_available) {
                    is9Var.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, q0bVar3.H0, q0bVar3.getContext());
                alertDialog$Builder.a.S = qf6.M0(2131750213, null);
                alertDialog$Builder.a.U = qf6.M0(2131750214, null);
                a10.u(null, 2131747545, alertDialog$Builder, null);
                return;
            default:
                q0b q0bVar4 = (q0b) this.b;
                u87 u87Var3 = (u87) this.c;
                ArrayList arrayList10 = (ArrayList) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                q0bVar4.f3 = true;
                q0bVar4.g2(u87Var3, null);
                q0bVar4.u2(0, true, null);
                mm4 mm4Var = q0bVar4.R1;
                if (mm4Var != null) {
                    mm4Var.c(true);
                }
                c3b.v(q0bVar4.a, false).L();
                t2b D = c3b.v(q0bVar4.a, false).D(ygc.h(q0bVar4.a).e(), false);
                if (D != null) {
                    D.m(arrayList10, starGift);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ uu8(gha ghaVar, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.a = (byte) 23;
        this.b = ghaVar;
        this.d = tL_error;
        this.c = tLObject;
        this.e = str;
    }

    public /* synthetic */ uu8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.d = obj4;
    }

    public /* synthetic */ uu8(Object obj, Object obj2, TLRPC.TL_error tL_error, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = tL_error;
        this.e = obj3;
    }

    public /* synthetic */ uu8(TLObject tLObject, boolean[] zArr, xu0 xu0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 24;
        this.c = tLObject;
        this.b = zArr;
        this.e = xu0Var;
        this.d = userFull;
    }
}
