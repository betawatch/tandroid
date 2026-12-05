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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bw8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bw8(eea eeaVar, TLRPC.TL_error tL_error, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet, TLObject tLObject) {
        this.a = (byte) 19;
        this.b = eeaVar;
        this.d = tL_error;
        this.e = tL_stickers_createStickerSet;
        this.c = tLObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:333:0x089a, code lost:
    
        if (r6 == null) goto L274;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Uri fromFile;
        int indexOf;
        int a;
        String str = null;
        r6 = null;
        SQLiteCursor sQLiteCursor = null;
        str = null;
        byte b = 0;
        boolean z = true;
        r8 = true;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                RectF rectF = ProfileActivity.a7;
                if (tLObject instanceof TL_fragment.TL_collectibleInfo) {
                    cu4.a(profileActivity.getParentActivity(), 0, tL_username.username, profileActivity.e1 != 0 ? profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)) : profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1)), (TL_fragment.TL_collectibleInfo) tLObject, profileActivity.A0);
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
                        Toast.makeText(activity, ag6.M0(2131751062, null), 0).show();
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
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + ag6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        ef4.g(e, true);
                        return;
                    }
                }
                return;
            case 3:
                sx8 sx8Var = (sx8) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                nic nicVar = (nic) this.e;
                TLRPC.Photo photo = (TLRPC.Photo) this.d;
                ProfileActivity profileActivity3 = sx8Var.b;
                profileActivity3.o0.d1--;
                if (tLObject3 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject3;
                    profileActivity3.getMessagesController().k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = profileActivity3.getMessagesController().X1(Long.valueOf(nicVar.n));
                    TLRPC.Photo photo2 = tL_photos_photo.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity3.o0.W0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (X1 != null) {
                            X1.photo.photo_id = tL_photos_photo.photo.id;
                            nicVar.v(X1);
                            nicVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ey8 ey8Var = (ey8) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_username tL_username2 = (TLRPC.TL_username) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                ProfileActivity profileActivity4 = ey8Var.c.e;
                profileActivity4.w3(null);
                if (!(tLObject4 instanceof TL_fragment.TL_collectibleInfo)) {
                    c41.e0(tL_error3);
                    return;
                }
                TLObject X12 = profileActivity4.e1 != 0 ? profileActivity4.getMessagesController().X1(Long.valueOf(profileActivity4.e1)) : profileActivity4.getMessagesController().M0(Long.valueOf(profileActivity4.f1));
                if (profileActivity4.getParentActivity() != null) {
                    cu4.a(profileActivity4.getParentActivity(), 0, tL_username2.username, X12, (TL_fragment.TL_collectibleInfo) tLObject4, profileActivity4.A0);
                    return;
                }
                return;
            case 5:
                final s09 s09Var = (s09) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                k15 k15Var = (k15) this.e;
                final View view = (View) this.d;
                ana anaVar = s09Var.a;
                if (savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    k15Var.i(savedStarGift, true, false);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = s09Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(s09Var.b).sendRequest(savestargift, null, 64);
                }
                boolean z3 = savedStarGift.pinned_to_top;
                final boolean z4 = !z3;
                if (s09Var.e.r(savedStarGift, z4, false)) {
                    new v09(s09Var.getContext(), anaVar.c, savedStarGift, s09Var.c, new xjc() { // from class: m09
                        @Override // xjc
                        public final Object run() {
                            ((k15) view).d(z4, true);
                            s09 s09Var2 = s09.this;
                            s09Var2.f.z0(0);
                            return c41.b0(s09Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z3) {
                    zt2.u(null, 2131749818, c41.b0(anaVar.a), R.raw.ic_unpin, 36);
                } else {
                    c41.b0(anaVar.a).I(R.raw.ic_pin, ag6.M0(2131750026, null), ag6.M0(2131750027, null)).j();
                }
                ((k15) view).d(z4, true);
                s09Var.f.z0(0);
                return;
            case 6:
                chc chcVar = (chc) this.b;
                d69 d69Var = (d69) this.c;
                gkc gkcVar = (gkc) this.e;
                fkc fkcVar = (fkc) this.d;
                if (d69.d(chcVar.getParentActivity())) {
                    d69Var.e();
                    ee8 ee8Var = new ee8(10, false, false, null);
                    ee8Var.J = (byte) 1;
                    ee8Var.K = false;
                    ee8Var.F = false;
                    ee8Var.Y = new oo3((Object) gkcVar, (Object) chcVar, (Object) fkcVar, (byte) 26);
                    chcVar.presentFragment(ee8Var);
                    return;
                }
                return;
            case 7:
                String str2 = (String) this.b;
                gkc gkcVar2 = (gkc) this.c;
                e eVar = (e) this.e;
                fkc fkcVar2 = (fkc) this.d;
                try {
                    Point d1 = pl.d1();
                    Bitmap H = kr5.H(str2, null, d1.x, d1.y, true);
                    if (H != null) {
                        str = d69.l(H, gkcVar2);
                        H.recycle();
                    }
                } catch (Throwable th) {
                    ef4.g(th, true);
                }
                pl.e3(new b69(eVar, str, fkcVar2));
                return;
            case 8:
                u79 u79Var = (u79) this.b;
                ak7 ak7Var = (ak7) this.c;
                t79 t79Var = (t79) this.e;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.d;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        sQLiteCursor = ak7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(t79Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(0)));
                        }
                    } catch (Exception e2) {
                        ef4.g(e2, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    pl.e3(new bw8((Object) u79Var, (Object) arrayList2, (Object) t79Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 9));
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th2;
                }
            case 9:
                u79 u79Var2 = (u79) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                t79 t79Var2 = (t79) this.e;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages2 = (TLRPC.TL_messages_sendQuickReplyMessages) this.d;
                int i2 = u79Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < t79Var2.a()) {
                    TLRPC.TL_messages_getQuickReplyMessages tL_messages_getQuickReplyMessages = new TLRPC.TL_messages_getQuickReplyMessages();
                    tL_messages_getQuickReplyMessages.shortcut_id = t79Var2.a;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_messages_getQuickReplyMessages, new du8(u79Var2, arrayList3, tL_messages_sendQuickReplyMessages2, (byte) 6));
                    return;
                } else {
                    tL_messages_sendQuickReplyMessages2.id = arrayList3;
                    while (b < arrayList3.size()) {
                        tL_messages_sendQuickReplyMessages2.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                        b++;
                    }
                    ConnectionsManager.getInstance(i2).sendRequest(tL_messages_sendQuickReplyMessages2, null);
                    return;
                }
            case 10:
                h76 h76Var = (h76) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str3 = (String) this.e;
                sg9 sg9Var = (sg9) this.d;
                if (h76Var != null && ((r76) h76Var).b.compareTo(g76.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str3, sg9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str3, new IllegalStateException("Lifecycle is not at least created when dispatching " + sg9Var));
                return;
            case 11:
                ek9 ek9Var = (ek9) this.b;
                ny5 ny5Var = (ny5) this.c;
                di2 di2Var = (di2) this.e;
                b8[] b8VarArr = (b8[]) this.d;
                ny5Var.F0 = true;
                vj9 vj9Var = ek9Var.e;
                di2Var.a(vj9Var.m(), true);
                b8 b8Var = b8VarArr[1];
                if (b8Var != null) {
                    b8Var.setChecked(vj9Var.s);
                }
                b8 b8Var2 = b8VarArr[2];
                if (b8Var2 != null) {
                    b8Var2.setChecked(vj9Var.t);
                }
                b8 b8Var3 = b8VarArr[3];
                if (b8Var3 != null) {
                    b8Var3.setChecked(vj9Var.u);
                    return;
                }
                return;
            case 12:
                ou9 ou9Var = (ou9) this.b;
                rv9 rv9Var = (rv9) this.c;
                rv9 rv9Var2 = (rv9) this.e;
                Handler handler = (Handler) this.d;
                if (ou9Var.r0 && ou9Var.W == 0 && ou9Var.T) {
                    ou9Var.N.f(ou9Var.L, ou9Var.D, false);
                    ou9Var.U = false;
                    ou9Var.V = false;
                    ou9Var.c0 = 0.0f;
                    ou9Var.W = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    ou9Var.X = elapsedRealtimeNanos;
                    ou9Var.Y = elapsedRealtimeNanos;
                    ou9Var.d0 = rv9Var;
                    ou9Var.e0 = rv9Var2;
                    String[] strArr = dw9.a;
                    synchronized (dw9.class) {
                        dw9.b();
                        if (rv9Var == rv9Var2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = dw9.a(rv9Var == rv9.b ? 0 : 1);
                    }
                    ou9Var.b0 = a;
                    ou9Var.Z = ((Math.max(rt7.n3, Math.min(rt7.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    ou9Var.a0 = (r4 - r5) * 1000000;
                    ou9Var.i.b("synthetic camera switch started: from=" + rv9Var + ", to=" + rv9Var2 + ", expectedWaitMs=" + ou9Var.b0 + ", targetBlurRadiusPx=" + (((ou9Var.N.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((ou9Var.Z + ou9Var.a0) / 1000000));
                    ou9Var.Q = -1L;
                    handler.removeCallbacks(ou9Var.y0);
                    handler.post(ou9Var.y0);
                    return;
                }
                return;
            case 13:
                e0a e0aVar = (e0a) this.b;
                c0a c0aVar = e0aVar.n;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList4 = (ArrayList) this.e;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                ArrayList arrayList5 = e0aVar.i;
                ArrayList arrayList6 = e0aVar.c;
                int i3 = e0aVar.a;
                boolean z5 = e0aVar.b;
                if (tLObject5 instanceof TLRPC.TL_messages_savedDialogs) {
                    e0aVar.e = true;
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject5;
                    kh7.s1(i3).k4(tL_messages_savedDialogs.users, false);
                    kh7.s1(i3).d4(tL_messages_savedDialogs.chats, false);
                    ak7.a0(i3).o1(tL_messages_savedDialogs.users, tL_messages_savedDialogs.chats, true, true);
                    ak7.a0(i3).l1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 3, 0L);
                    for (int i4 = 0; i4 < tL_messages_savedDialogs.dialogs.size(); i4++) {
                        d0a b2 = d0a.b(i3, tL_messages_savedDialogs.dialogs.get(i4), tL_messages_savedDialogs.messages);
                        int i5 = 0;
                        while (true) {
                            if (i5 < arrayList6.size()) {
                                if (((d0a) arrayList6.get(i5)).a == b2.a) {
                                    b2.e = ((d0a) arrayList6.get(i5)).e;
                                    ((d0a) arrayList6.get(i5)).b = b2.b;
                                } else {
                                    i5++;
                                }
                            }
                        }
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList5.size()) {
                                arrayList5.add(b2);
                                if (b2.d()) {
                                    e0aVar.h++;
                                }
                            } else if (((d0a) arrayList5.get(i6)).a != b2.a) {
                                i6++;
                            }
                        }
                    }
                    e0aVar.f = true;
                    e0aVar.g = tL_messages_savedDialogs.dialogs.size();
                    e0aVar.l();
                    pl.r(c0aVar);
                    pl.f3(c0aVar, 450L);
                    e0aVar.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsSlice) {
                    e0aVar.e = true;
                    TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice = (TLRPC.TL_messages_savedDialogsSlice) tLObject5;
                    kh7.s1(i3).k4(tL_messages_savedDialogsSlice.users, false);
                    kh7.s1(i3).d4(tL_messages_savedDialogsSlice.chats, false);
                    ak7.a0(i3).o1(tL_messages_savedDialogsSlice.users, tL_messages_savedDialogsSlice.chats, true, true);
                    ak7.a0(i3).l1(tL_messages_savedDialogsSlice.messages, false, true, false, 0, false, 3, 0L);
                    for (int i7 = 0; i7 < tL_messages_savedDialogsSlice.dialogs.size(); i7++) {
                        d0a b3 = d0a.b(i3, tL_messages_savedDialogsSlice.dialogs.get(i7), tL_messages_savedDialogsSlice.messages);
                        int i8 = 0;
                        while (true) {
                            if (i8 < arrayList6.size()) {
                                if (((d0a) arrayList6.get(i8)).a == b3.a) {
                                    b3.e = ((d0a) arrayList6.get(i8)).e;
                                    ((d0a) arrayList6.get(i8)).b = b3.b;
                                } else {
                                    i8++;
                                }
                            }
                        }
                        int i9 = 0;
                        while (true) {
                            if (i9 >= arrayList5.size()) {
                                arrayList5.add(b3);
                                if (b3.d()) {
                                    e0aVar.h++;
                                }
                            } else if (((d0a) arrayList5.get(i9)).a != b3.a) {
                                i9++;
                            }
                        }
                    }
                    e0aVar.g = tL_messages_savedDialogsSlice.count;
                    ArrayList arrayList7 = e0aVar.j;
                    int i10 = 0;
                    for (int i11 = 0; i11 < arrayList7.size(); i11++) {
                        if (((d0a) arrayList7.get(i11)).b) {
                            i10++;
                        }
                    }
                    if (arrayList5.size() + i10 < e0aVar.g && tL_messages_savedDialogsSlice.dialogs.size() != 0) {
                        z2 = false;
                    }
                    e0aVar.f = z2;
                    e0aVar.l();
                    pl.r(c0aVar);
                    pl.f3(c0aVar, 450L);
                    e0aVar.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsNotModified) {
                    e0aVar.e = true;
                    arrayList5.addAll(arrayList4);
                    e0aVar.g = ((TLRPC.TL_messages_savedDialogsNotModified) tLObject5).count;
                    e0aVar.h = 0;
                    for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                        if (((d0a) arrayList4.get(i12)).d()) {
                            e0aVar.h++;
                        }
                    }
                    boolean z6 = e0aVar.f;
                    boolean z7 = arrayList5.size() >= e0aVar.g;
                    e0aVar.f = z7;
                    e0aVar.b = false;
                    if (z7 && !z6) {
                        e0aVar.l();
                    }
                } else if (tL_error4 != null) {
                    e0aVar.e = true;
                    if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error4.text)) {
                        e0aVar.b = true;
                    }
                }
                if (e0aVar.b != z5) {
                    kh7.s1(i3).a4.edit().putBoolean("savedMessagesUnsupported", e0aVar.b).apply();
                }
                e0aVar.d = false;
                return;
            case 14:
                z3a z3aVar = (z3a) this.b;
                rl3 rl3Var = (rl3) this.c;
                Activity activity2 = (Activity) this.e;
                ny5 ny5Var2 = (ny5) this.d;
                rl3Var.showDialog(new ai5(activity2, rl3Var.getResourceProvider(), new r3a(z3aVar, rl3Var, b)));
                ny5Var2.v();
                return;
            case 15:
                z3a z3aVar2 = (z3a) this.b;
                rl3 rl3Var2 = (rl3) this.c;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.e;
                ny5 ny5Var3 = (ny5) this.d;
                byte[] bArr = tL_sponsoredPeer.random_id;
                hvb resourceProvider = rl3Var2.getResourceProvider();
                hi9 hi9Var = new hi9(z3aVar2, tL_sponsoredPeer, (byte) 29);
                int i13 = di9.r1;
                int currentAccount = rl3Var2.getCurrentAccount();
                Activity parentActivity = rl3Var2.getParentActivity();
                if (parentActivity != null) {
                    TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
                    tL_messages_reportSponsoredMessage.random_id = bArr;
                    tL_messages_reportSponsoredMessage.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new du(parentActivity, resourceProvider, bArr, rl3Var2, hi9Var, currentAccount));
                }
                ny5Var3.v();
                return;
            case 16:
                kea keaVar = (kea) this.b;
                wda wdaVar = (wda) this.c;
                File file2 = (File) this.e;
                e97 e97Var = (e97) this.d;
                TLRPC.Document F0 = wdaVar.m.F0();
                if (F0.thumbs.isEmpty() || (F0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap H2 = kr5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (H2 != null) {
                            F0.thumbs.clear();
                            F0.thumbs.add(kr5.V(H2, 90.0f, 90.0f, 55, wdaVar.d != null));
                            H2.recycle();
                        }
                    } catch (Exception e3) {
                        F0.thumbs.clear();
                        ef4.g(e3, true);
                    }
                }
                pl.e3(new kv7(keaVar, wdaVar, file2, F0, e97Var, (byte) 23));
                return;
            case 17:
                kea keaVar2 = (kea) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                wda wdaVar2 = (wda) this.e;
                String str4 = (String) this.d;
                if (tLObject6 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    sw6 mediaDataController = keaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.J.k(stickerSet.id, tL_messages_stickerSet);
                        String str5 = tL_messages_stickerSet.set.short_name;
                        if (str5 != null) {
                            mediaDataController.O.put(str5.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) wdaVar2.h;
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_documentAttributeSticker_layer55.stickerset = tL_inputStickerSetShortName;
                    tL_inputStickerSetShortName.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    z = false;
                }
                ArrayList arrayList8 = (ArrayList) keaVar2.a.remove(str4);
                if (arrayList8 == null || arrayList8.isEmpty()) {
                    return;
                }
                if (z) {
                    keaVar2.getMessagesStorage().t1(((wda) arrayList8.get(0)).m.k, null, null, false);
                }
                p4a secretChatHelper = keaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) wdaVar2.d;
                e97 e97Var2 = wdaVar2.m;
                secretChatHelper.j(decryptedMessage, e97Var2.k, wdaVar2.n, null, null, e97Var2);
                return;
            case 18:
                yda ydaVar = (yda) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport = (TLRPC.TL_messages_initHistoryImport) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                boolean z8 = tLObject7 instanceof TLRPC.TL_messages_historyImport;
                bea beaVar = ydaVar.b;
                kea keaVar3 = beaVar.q;
                if (!z8) {
                    keaVar3.E.l(beaVar.j);
                    keaVar3.getNotificationCenter().k(rt7.x1, Long.valueOf(beaVar.j), tL_messages_initHistoryImport, tL_error5);
                    return;
                }
                beaVar.k = ((TLRPC.TL_messages_historyImport) tLObject7).id;
                ArrayList arrayList9 = beaVar.f;
                HashSet hashSet = beaVar.c;
                hashSet.remove(beaVar.a);
                keaVar3.getNotificationCenter().k(rt7.x1, Long.valueOf(beaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = beaVar.g;
                    tL_messages_startHistoryImport.import_id = beaVar.k;
                    keaVar3.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new aea(beaVar, tL_messages_startHistoryImport));
                }
                beaVar.n = SystemClock.elapsedRealtime();
                int size = arrayList9.size();
                for (int i14 = 0; i14 < size; i14++) {
                    keaVar3.getFileLoader().j0(false, 67108864, (String) arrayList9.get(i14), true);
                }
                return;
            case 19:
                eea eeaVar = (eea) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = (TLRPC.TL_stickers_createStickerSet) this.e;
                TLObject tLObject8 = (TLObject) this.c;
                fea feaVar = eeaVar.b;
                kea keaVar4 = feaVar.o;
                keaVar4.G.remove(feaVar.e);
                if (tL_error6 == null) {
                    keaVar4.getNotificationCenter().k(rt7.y1, feaVar.e);
                } else {
                    keaVar4.getNotificationCenter().k(rt7.y1, feaVar.e, tL_stickers_createStickerSet, tL_error6);
                }
                if (tLObject8 instanceof TLRPC.TL_messages_stickerSet) {
                    if (keaVar4.getNotificationCenter().a.indexOfKey(rt7.z1) >= 0) {
                        keaVar4.getNotificationCenter().k(rt7.z1, tLObject8);
                        return;
                    } else {
                        keaVar4.getMediaDataController().i2(null, tLObject8, 2, null, false, false);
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
                    ef4.g(e4, true);
                }
                if (tL_error7 == null) {
                    sessionsActivity.d.remove(tL_webAuthorization);
                    sessionsActivity.r0();
                    rha rhaVar = sessionsActivity.a;
                    if (rhaVar != null) {
                        rhaVar.f();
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
                    ef4.g(e5, true);
                }
                if (tL_error8 == null) {
                    sessionsActivity2.d.remove(tL_authorization);
                    sessionsActivity2.e.remove(tL_authorization);
                    sessionsActivity2.r0();
                    rha rhaVar2 = sessionsActivity2.a;
                    if (rhaVar2 != null) {
                        rhaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                qha qhaVar = (qha) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.d;
                eb1 eb1Var = (eb1) this.e;
                qhaVar.a = tLObject9;
                qhaVar.b = tL_error9;
                eb1Var.run();
                return;
            case 23:
                ((nia) this.b).e0((TLRPC.TL_error) this.d, (TLObject) this.c, (String) this.e);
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
                fla flaVar = (fla) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                nka nkaVar = (nka) this.e;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                atomicReference.set(null);
                nkaVar.didReceivedNotification(rt7.v5, flaVar.a, Long.valueOf(-dialog.id));
                return;
            case 26:
                d2b d2bVar = (d2b) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.e;
                x51[] x51VarArr = (x51[]) this.d;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                TL_stars.StarGift m1 = d2bVar.m1();
                gz4.c(d2bVar.a).j(m1.gift_id, new gv0(d2bVar, m1, starGiftAttribute, x51VarArr, zArr3, (byte) 8));
                return;
            case 27:
                d2b d2bVar2 = (d2b) this.b;
                TLObject tLObject11 = (TLObject) this.c;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.e;
                String str6 = (String) this.d;
                if (tLObject11 instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject11;
                    if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !d2bVar2.I && d2bVar2.W2 == nftitem && TextUtils.equals(d2bVar2.z2, str6)) {
                        kh7.s1(d2bVar2.a).k4(tL_payments_uniqueStarGift.users, false);
                        kh7.s1(d2bVar2.a).d4(tL_payments_uniqueStarGift.chats, false);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                        nftitem.gift = tL_starGiftUnique;
                        d2bVar2.h2(str6, tL_starGiftUnique, d2bVar2.x2);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                d2b d2bVar3 = (d2b) this.b;
                TLObject tLObject12 = (TLObject) this.c;
                ts9 ts9Var = (ts9) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.d;
                if (!(tLObject12 instanceof TLRPC.TL_messages_chatFull)) {
                    u31 Z = d2bVar3.j().Z(tL_error10);
                    Z.u = true;
                    Z.j();
                    return;
                }
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject12;
                kh7.s1(d2bVar3.a).k4(tL_messages_chatFull.users, false);
                kh7.s1(d2bVar3.a).d4(tL_messages_chatFull.chats, false);
                kh7.s1(d2bVar3.a).c4(tL_messages_chatFull.full_chat);
                if (tL_messages_chatFull.full_chat.stargifts_available) {
                    ts9Var.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d2bVar3.H0, d2bVar3.getContext());
                alertDialog$Builder.a.S = ag6.M0(2131750213, null);
                alertDialog$Builder.a.U = ag6.M0(2131750214, null);
                a10.u(null, 2131747505, alertDialog$Builder, null);
                return;
            default:
                d2b d2bVar4 = (d2b) this.b;
                e97 e97Var3 = (e97) this.c;
                ArrayList arrayList10 = (ArrayList) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                d2bVar4.f3 = true;
                d2bVar4.g2(e97Var3, null);
                d2bVar4.u2(0, true, null);
                vm4 vm4Var = d2bVar4.R1;
                if (vm4Var != null) {
                    vm4Var.c(true);
                }
                o4b.v(d2bVar4.a, false).L();
                f4b D = o4b.v(d2bVar4.a, false).D(nic.h(d2bVar4.a).e(), false);
                if (D != null) {
                    D.m(arrayList10, starGift);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ bw8(nia niaVar, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.a = (byte) 23;
        this.b = niaVar;
        this.d = tL_error;
        this.c = tLObject;
        this.e = str;
    }

    public /* synthetic */ bw8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.d = obj4;
    }

    public /* synthetic */ bw8(Object obj, Object obj2, TLRPC.TL_error tL_error, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = tL_error;
        this.e = obj3;
    }

    public /* synthetic */ bw8(TLObject tLObject, boolean[] zArr, xu0 xu0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 24;
        this.c = tLObject;
        this.b = zArr;
        this.e = xu0Var;
        this.d = userFull;
    }
}
