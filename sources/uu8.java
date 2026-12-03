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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uu8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ uu8(wca wcaVar, TLRPC.TL_error tL_error, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet, TLObject tLObject) {
        this.a = (byte) 19;
        this.b = wcaVar;
        this.d = tL_error;
        this.e = tL_stickers_createStickerSet;
        this.c = tLObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:333:0x0899, code lost:
    
        if (r5 == null) goto L274;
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
        r5 = null;
        SQLiteCursor sQLiteCursor = null;
        str = null;
        char c = 1;
        r7 = true;
        boolean z = true;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                int[] iArr = (int[]) this.e;
                RectF rectF = ProfileActivity.Z6;
                if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                    profileActivity.getClass();
                    b41.b0(profileActivity).g0(tL_error, false);
                }
                if (profileActivity.r4 == iArr[0]) {
                    profileActivity.r4 = 0;
                    return;
                }
                return;
            case 1:
                pd pdVar = (pd) this.b;
                boolean[] zArr = (boolean[]) this.c;
                Activity activity = (Activity) this.d;
                File file = (File) this.e;
                RectF rectF2 = ProfileActivity.Z6;
                try {
                    pdVar.dismiss();
                } catch (Exception unused) {
                }
                if (!zArr[0]) {
                    if (activity != null) {
                        Toast.makeText(activity, of6.M0(2131751062, null), 0).show();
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
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + of6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        ue4.g(e, true);
                        return;
                    }
                }
                return;
            case 2:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.c;
                String str2 = (String) this.e;
                RectF rectF3 = ProfileActivity.Z6;
                profileActivity2.B2(tL_error2, tLObject2, str2);
                return;
            case 3:
                lw8 lw8Var = (lw8) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                xgc xgcVar = (xgc) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity3 = lw8Var.b;
                profileActivity3.o0.d1--;
                if (tLObject3 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject3;
                    profileActivity3.getMessagesController().i4(tL_photos_photo.users, false);
                    TLRPC.User X1 = profileActivity3.getMessagesController().X1(Long.valueOf(xgcVar.n));
                    TLRPC.Photo photo2 = tL_photos_photo.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity3.o0.W0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (X1 != null) {
                            X1.photo.photo_id = tL_photos_photo.photo.id;
                            xgcVar.v(X1);
                            xgcVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                xw8 xw8Var = (xw8) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                ProfileActivity profileActivity4 = xw8Var.c.e;
                profileActivity4.w3(null);
                if (!(tLObject4 instanceof TL_fragment.TL_collectibleInfo)) {
                    b41.e0(tL_error3);
                    return;
                }
                TLObject X12 = profileActivity4.e1 != 0 ? profileActivity4.getMessagesController().X1(Long.valueOf(profileActivity4.e1)) : profileActivity4.getMessagesController().M0(Long.valueOf(profileActivity4.f1));
                if (profileActivity4.getParentActivity() != null) {
                    st4.a(profileActivity4.getParentActivity(), 0, tL_username.username, X12, (TL_fragment.TL_collectibleInfo) tLObject4, profileActivity4.A0);
                    return;
                }
                return;
            case 5:
                final jz8 jz8Var = (jz8) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                a15 a15Var = (a15) this.d;
                final View view = (View) this.e;
                qla qlaVar = jz8Var.a;
                if (savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    a15Var.i(savedStarGift, true, false);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = jz8Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(jz8Var.b).sendRequest(savestargift, null, 64);
                }
                boolean z2 = savedStarGift.pinned_to_top;
                final boolean z3 = !z2;
                if (jz8Var.e.q(savedStarGift, z3, false)) {
                    new mz8(jz8Var.getContext(), qlaVar.c, savedStarGift, jz8Var.c, new hic() { // from class: dz8
                        @Override // hic
                        public final Object run() {
                            ((a15) view).d(z3, true);
                            jz8 jz8Var2 = jz8.this;
                            jz8Var2.f.z0(0);
                            return b41.b0(jz8Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z2) {
                    wt2.v(null, 2131749818, b41.b0(qlaVar.a), R.raw.ic_unpin, 36);
                } else {
                    b41.b0(qlaVar.a).I(R.raw.ic_pin, of6.M0(2131750026, null), of6.M0(2131750027, null)).j();
                }
                ((a15) view).d(z3, true);
                jz8Var.f.z0(0);
                return;
            case 6:
                mfc mfcVar = (mfc) this.b;
                t49 t49Var = (t49) this.c;
                qic qicVar = (qic) this.d;
                pic picVar = (pic) this.e;
                if (t49.d(mfcVar.getParentActivity())) {
                    t49Var.e();
                    vc8 vc8Var = new vc8(10, false, false, null);
                    vc8Var.J = (byte) 1;
                    vc8Var.K = false;
                    vc8Var.F = false;
                    vc8Var.Y = new no3((Object) qicVar, (Object) mfcVar, (Object) picVar, (byte) 26);
                    mfcVar.presentFragment(vc8Var);
                    return;
                }
                return;
            case 7:
                String str3 = (String) this.b;
                qic qicVar2 = (qic) this.c;
                e eVar = (e) this.d;
                pic picVar2 = (pic) this.e;
                try {
                    Point c1 = ol.c1();
                    Bitmap H = br5.H(str3, null, c1.x, c1.y, true);
                    if (H != null) {
                        str = t49.l(H, qicVar2);
                        H.recycle();
                    }
                } catch (Throwable th) {
                    ue4.g(th, true);
                }
                ol.d3(new q49(eVar, str, picVar2));
                return;
            case 8:
                k69 k69Var = (k69) this.b;
                oj7 oj7Var = (oj7) this.c;
                j69 j69Var = (j69) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        sQLiteCursor = oj7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(j69Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(0)));
                        }
                    } catch (Exception e2) {
                        ue4.g(e2, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    ol.d3(new uu8((Object) k69Var, (Object) arrayList2, (Object) j69Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 9));
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th2;
                }
            case 9:
                k69 k69Var2 = (k69) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                j69 j69Var2 = (j69) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages2 = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                int i2 = k69Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < j69Var2.a()) {
                    TLRPC.TL_messages_getQuickReplyMessages tL_messages_getQuickReplyMessages = new TLRPC.TL_messages_getQuickReplyMessages();
                    tL_messages_getQuickReplyMessages.shortcut_id = j69Var2.a;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_messages_getQuickReplyMessages, new ss8(k69Var2, arrayList3, tL_messages_sendQuickReplyMessages2, (byte) 6));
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
                w66 w66Var = (w66) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str4 = (String) this.d;
                mf9 mf9Var = (mf9) this.e;
                if (w66Var != null && ((g76) w66Var).b.compareTo(v66.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str4, mf9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str4, new IllegalStateException("Lifecycle is not at least created when dispatching " + mf9Var));
                return;
            case 11:
                xi9 xi9Var = (xi9) this.b;
                by5 by5Var = (by5) this.c;
                di2 di2Var = (di2) this.d;
                a8[] a8VarArr = (a8[]) this.e;
                by5Var.y0 = true;
                oi9 oi9Var = xi9Var.e;
                di2Var.a(oi9Var.m(), true);
                a8 a8Var = a8VarArr[1];
                if (a8Var != null) {
                    a8Var.setChecked(oi9Var.s);
                }
                a8 a8Var2 = a8VarArr[2];
                if (a8Var2 != null) {
                    a8Var2.setChecked(oi9Var.t);
                }
                a8 a8Var3 = a8VarArr[3];
                if (a8Var3 != null) {
                    a8Var3.setChecked(oi9Var.u);
                    return;
                }
                return;
            case 12:
                it9 it9Var = (it9) this.b;
                lu9 lu9Var = (lu9) this.c;
                lu9 lu9Var2 = (lu9) this.d;
                Handler handler = (Handler) this.e;
                if (it9Var.r0 && it9Var.W == 0 && it9Var.T) {
                    it9Var.N.f(it9Var.L, it9Var.D, false);
                    it9Var.U = false;
                    it9Var.V = false;
                    it9Var.c0 = 0.0f;
                    it9Var.W = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    it9Var.X = elapsedRealtimeNanos;
                    it9Var.Y = elapsedRealtimeNanos;
                    it9Var.d0 = lu9Var;
                    it9Var.e0 = lu9Var2;
                    String[] strArr = vu9.a;
                    synchronized (vu9.class) {
                        vu9.b();
                        if (lu9Var == lu9Var2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = vu9.a(lu9Var == lu9.b ? 0 : 1);
                    }
                    it9Var.b0 = a;
                    it9Var.Z = ((Math.max(210, Math.min(ds7.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    it9Var.a0 = (r2 - r4) * 1000000;
                    it9Var.i.b("synthetic camera switch started: from=" + lu9Var + ", to=" + lu9Var2 + ", expectedWaitMs=" + it9Var.b0 + ", targetBlurRadiusPx=" + (((it9Var.N.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((it9Var.Z + it9Var.a0) / 1000000));
                    it9Var.Q = -1L;
                    handler.removeCallbacks(it9Var.y0);
                    handler.post(it9Var.y0);
                    return;
                }
                return;
            case 13:
                wy9 wy9Var = (wy9) this.b;
                uy9 uy9Var = wy9Var.n;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList4 = (ArrayList) this.e;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                ArrayList arrayList5 = wy9Var.i;
                ArrayList arrayList6 = wy9Var.c;
                int i4 = wy9Var.a;
                boolean z4 = wy9Var.b;
                if (tLObject5 instanceof TLRPC.TL_messages_savedDialogs) {
                    wy9Var.e = true;
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject5;
                    yg7.s1(i4).i4(tL_messages_savedDialogs.users, false);
                    yg7.s1(i4).b4(tL_messages_savedDialogs.chats, false);
                    oj7.a0(i4).n1(tL_messages_savedDialogs.users, tL_messages_savedDialogs.chats, true, true);
                    oj7.a0(i4).k1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 3, 0L);
                    for (int i5 = 0; i5 < tL_messages_savedDialogs.dialogs.size(); i5++) {
                        vy9 b2 = vy9.b(i4, tL_messages_savedDialogs.dialogs.get(i5), tL_messages_savedDialogs.messages);
                        int i6 = 0;
                        while (true) {
                            if (i6 < arrayList6.size()) {
                                if (((vy9) arrayList6.get(i6)).a == b2.a) {
                                    b2.e = ((vy9) arrayList6.get(i6)).e;
                                    ((vy9) arrayList6.get(i6)).b = b2.b;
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
                                    wy9Var.h++;
                                }
                            } else if (((vy9) arrayList5.get(i7)).a != b2.a) {
                                i7++;
                            }
                        }
                    }
                    wy9Var.f = true;
                    wy9Var.g = tL_messages_savedDialogs.dialogs.size();
                    wy9Var.l();
                    ol.r(uy9Var);
                    ol.e3(uy9Var, 450L);
                    wy9Var.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsSlice) {
                    wy9Var.e = true;
                    TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice = (TLRPC.TL_messages_savedDialogsSlice) tLObject5;
                    yg7.s1(i4).i4(tL_messages_savedDialogsSlice.users, false);
                    yg7.s1(i4).b4(tL_messages_savedDialogsSlice.chats, false);
                    oj7.a0(i4).n1(tL_messages_savedDialogsSlice.users, tL_messages_savedDialogsSlice.chats, true, true);
                    oj7.a0(i4).k1(tL_messages_savedDialogsSlice.messages, false, true, false, 0, false, 3, 0L);
                    for (int i8 = 0; i8 < tL_messages_savedDialogsSlice.dialogs.size(); i8++) {
                        vy9 b3 = vy9.b(i4, tL_messages_savedDialogsSlice.dialogs.get(i8), tL_messages_savedDialogsSlice.messages);
                        int i9 = 0;
                        while (true) {
                            if (i9 < arrayList6.size()) {
                                if (((vy9) arrayList6.get(i9)).a == b3.a) {
                                    b3.e = ((vy9) arrayList6.get(i9)).e;
                                    ((vy9) arrayList6.get(i9)).b = b3.b;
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
                                    wy9Var.h++;
                                }
                            } else if (((vy9) arrayList5.get(i10)).a != b3.a) {
                                i10++;
                            }
                        }
                    }
                    wy9Var.g = tL_messages_savedDialogsSlice.count;
                    ArrayList arrayList7 = wy9Var.j;
                    int i11 = 0;
                    for (int i12 = 0; i12 < arrayList7.size(); i12++) {
                        if (((vy9) arrayList7.get(i12)).b) {
                            i11++;
                        }
                    }
                    if (arrayList5.size() + i11 < wy9Var.g && tL_messages_savedDialogsSlice.dialogs.size() != 0) {
                        z = false;
                    }
                    wy9Var.f = z;
                    wy9Var.l();
                    ol.r(uy9Var);
                    ol.e3(uy9Var, 450L);
                    wy9Var.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsNotModified) {
                    wy9Var.e = true;
                    arrayList5.addAll(arrayList4);
                    wy9Var.g = ((TLRPC.TL_messages_savedDialogsNotModified) tLObject5).count;
                    wy9Var.h = 0;
                    for (int i13 = 0; i13 < arrayList4.size(); i13++) {
                        if (((vy9) arrayList4.get(i13)).d()) {
                            wy9Var.h++;
                        }
                    }
                    boolean z5 = wy9Var.f;
                    boolean z6 = arrayList5.size() >= wy9Var.g;
                    wy9Var.f = z6;
                    wy9Var.b = false;
                    if (z6 && !z5) {
                        wy9Var.l();
                    }
                } else if (tL_error4 != null) {
                    wy9Var.e = true;
                    if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error4.text)) {
                        wy9Var.b = true;
                    }
                }
                if (wy9Var.b != z4) {
                    yg7.s1(i4).Y3.edit().putBoolean("savedMessagesUnsupported", wy9Var.b).apply();
                }
                wy9Var.d = false;
                return;
            case 14:
                r2a r2aVar = (r2a) this.b;
                rl3 rl3Var = (rl3) this.c;
                Activity activity2 = (Activity) this.d;
                by5 by5Var2 = (by5) this.e;
                rl3Var.showDialog(new qh5(activity2, rl3Var.getResourceProvider(), new zo9(r2aVar, rl3Var, b)));
                by5Var2.v();
                return;
            case 15:
                r2a r2aVar2 = (r2a) this.b;
                rl3 rl3Var2 = (rl3) this.c;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.d;
                by5 by5Var3 = (by5) this.e;
                byte[] bArr = tL_sponsoredPeer.random_id;
                rtb resourceProvider = rl3Var2.getResourceProvider();
                zo9 zo9Var = new zo9(r2aVar2, tL_sponsoredPeer, (byte) 19);
                int i14 = xg9.r1;
                int currentAccount = rl3Var2.getCurrentAccount();
                Activity parentActivity = rl3Var2.getParentActivity();
                if (parentActivity != null) {
                    TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
                    tL_messages_reportSponsoredMessage.random_id = bArr;
                    tL_messages_reportSponsoredMessage.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new cu(parentActivity, resourceProvider, bArr, rl3Var2, zo9Var, currentAccount));
                }
                by5Var3.v();
                return;
            case 16:
                cda cdaVar = (cda) this.b;
                oca ocaVar = (oca) this.c;
                File file2 = (File) this.d;
                s87 s87Var = (s87) this.e;
                TLRPC.Document F0 = ocaVar.m.F0();
                if (F0.thumbs.isEmpty() || (F0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap H2 = br5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (H2 != null) {
                            F0.thumbs.clear();
                            F0.thumbs.add(br5.V(H2, 90.0f, 90.0f, 55, ocaVar.d != null));
                            H2.recycle();
                        }
                    } catch (Exception e3) {
                        F0.thumbs.clear();
                        ue4.g(e3, true);
                    }
                }
                ol.d3(new yt7(cdaVar, ocaVar, file2, F0, s87Var, (byte) 23));
                return;
            case 17:
                cda cdaVar2 = (cda) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                oca ocaVar2 = (oca) this.d;
                String str5 = (String) this.e;
                if (tLObject6 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    gw6 mediaDataController = cdaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.J.k(stickerSet.id, tL_messages_stickerSet);
                        String str6 = tL_messages_stickerSet.set.short_name;
                        if (str6 != null) {
                            mediaDataController.O.put(str6.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) ocaVar2.h;
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_documentAttributeSticker_layer55.stickerset = tL_inputStickerSetShortName;
                    tL_inputStickerSetShortName.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    c = 0;
                }
                ArrayList arrayList8 = (ArrayList) cdaVar2.a.remove(str5);
                if (arrayList8 == null || arrayList8.isEmpty()) {
                    return;
                }
                if (c != 0) {
                    cdaVar2.getMessagesStorage().s1(((oca) arrayList8.get(0)).m.k, null, null, false);
                }
                g3a secretChatHelper = cdaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) ocaVar2.d;
                s87 s87Var2 = ocaVar2.m;
                secretChatHelper.j(decryptedMessage, s87Var2.k, ocaVar2.n, null, null, s87Var2);
                return;
            case 18:
                qca qcaVar = (qca) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport = (TLRPC.TL_messages_initHistoryImport) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                boolean z7 = tLObject7 instanceof TLRPC.TL_messages_historyImport;
                tca tcaVar = qcaVar.b;
                cda cdaVar3 = tcaVar.q;
                if (!z7) {
                    cdaVar3.E.l(tcaVar.j);
                    cdaVar3.getNotificationCenter().k(ds7.v1, Long.valueOf(tcaVar.j), tL_messages_initHistoryImport, tL_error5);
                    return;
                }
                tcaVar.k = ((TLRPC.TL_messages_historyImport) tLObject7).id;
                ArrayList arrayList9 = tcaVar.f;
                HashSet hashSet = tcaVar.c;
                hashSet.remove(tcaVar.a);
                cdaVar3.getNotificationCenter().k(ds7.v1, Long.valueOf(tcaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = tcaVar.g;
                    tL_messages_startHistoryImport.import_id = tcaVar.k;
                    cdaVar3.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new sca(tcaVar, tL_messages_startHistoryImport));
                }
                tcaVar.n = SystemClock.elapsedRealtime();
                int size = arrayList9.size();
                for (int i15 = 0; i15 < size; i15++) {
                    cdaVar3.getFileLoader().j0(false, 67108864, (String) arrayList9.get(i15), true);
                }
                return;
            case 19:
                wca wcaVar = (wca) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = (TLRPC.TL_stickers_createStickerSet) this.e;
                TLObject tLObject8 = (TLObject) this.c;
                xca xcaVar = wcaVar.b;
                cda cdaVar4 = xcaVar.o;
                cdaVar4.G.remove(xcaVar.e);
                if (tL_error6 == null) {
                    cdaVar4.getNotificationCenter().k(ds7.w1, xcaVar.e);
                } else {
                    cdaVar4.getNotificationCenter().k(ds7.w1, xcaVar.e, tL_stickers_createStickerSet, tL_error6);
                }
                if (tLObject8 instanceof TLRPC.TL_messages_stickerSet) {
                    if (cdaVar4.getNotificationCenter().a.indexOfKey(ds7.x1) >= 0) {
                        cdaVar4.getNotificationCenter().k(ds7.x1, tLObject8);
                        return;
                    } else {
                        cdaVar4.getMediaDataController().i2(null, tLObject8, 2, null, false, false);
                        return;
                    }
                }
                return;
            case 20:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                pd pdVar2 = (pd) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.d;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.e;
                sessionsActivity.getClass();
                try {
                    pdVar2.dismiss();
                } catch (Exception e4) {
                    ue4.g(e4, true);
                }
                if (tL_error7 == null) {
                    sessionsActivity.d.remove(tL_webAuthorization);
                    sessionsActivity.r0();
                    jga jgaVar = sessionsActivity.a;
                    if (jgaVar != null) {
                        jgaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                pd pdVar3 = (pd) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.e;
                sessionsActivity2.getClass();
                try {
                    pdVar3.dismiss();
                } catch (Exception e5) {
                    ue4.g(e5, true);
                }
                if (tL_error8 == null) {
                    sessionsActivity2.d.remove(tL_authorization);
                    sessionsActivity2.e.remove(tL_authorization);
                    sessionsActivity2.r0();
                    jga jgaVar2 = sessionsActivity2.a;
                    if (jgaVar2 != null) {
                        jgaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                iga igaVar = (iga) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.d;
                db1 db1Var = (db1) this.e;
                igaVar.a = tLObject9;
                igaVar.b = tL_error9;
                db1Var.run();
                return;
            case 23:
                ((fha) this.b).e0((TLRPC.TL_error) this.d, (TLObject) this.c, (String) this.e);
                return;
            case 24:
                TLObject tLObject10 = (TLObject) this.c;
                boolean[] zArr2 = (boolean[]) this.b;
                wu0 wu0Var = (wu0) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.e;
                if (!(tLObject10 instanceof TLRPC.TL_boolTrue)) {
                    if (zArr2[0]) {
                        return;
                    }
                    zArr2[0] = true;
                    wu0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                userFull.bot_can_manage_emoji_status = true;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                wu0Var.a(Boolean.TRUE, "allowed");
                return;
            case 25:
                yja yjaVar = (yja) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                gja gjaVar = (gja) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                atomicReference.set(null);
                gjaVar.didReceivedNotification(ds7.t5, yjaVar.a, Long.valueOf(-dialog.id));
                return;
            case 26:
                p0b p0bVar = (p0b) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.d;
                w51[] w51VarArr = (w51[]) this.e;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                TL_stars.StarGift m1 = p0bVar.m1();
                wy4.c(p0bVar.a).j(m1.gift_id, new fv0(p0bVar, m1, starGiftAttribute, w51VarArr, zArr3, (byte) 8));
                return;
            case 27:
                p0b p0bVar2 = (p0b) this.b;
                TLObject tLObject11 = (TLObject) this.c;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
                String str7 = (String) this.e;
                if (tLObject11 instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject11;
                    if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !p0bVar2.I && p0bVar2.W2 == nftitem && TextUtils.equals(p0bVar2.z2, str7)) {
                        yg7.s1(p0bVar2.a).i4(tL_payments_uniqueStarGift.users, false);
                        yg7.s1(p0bVar2.a).b4(tL_payments_uniqueStarGift.chats, false);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                        nftitem.gift = tL_starGiftUnique;
                        p0bVar2.h2(str7, tL_starGiftUnique, p0bVar2.x2);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                p0b p0bVar3 = (p0b) this.b;
                TLObject tLObject12 = (TLObject) this.c;
                hs9 hs9Var = (hs9) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.d;
                if (!(tLObject12 instanceof TLRPC.TL_messages_chatFull)) {
                    t31 Z = p0bVar3.j().Z(tL_error10);
                    Z.u = true;
                    Z.j();
                    return;
                }
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject12;
                yg7.s1(p0bVar3.a).i4(tL_messages_chatFull.users, false);
                yg7.s1(p0bVar3.a).b4(tL_messages_chatFull.chats, false);
                yg7.s1(p0bVar3.a).a4(tL_messages_chatFull.full_chat);
                if (tL_messages_chatFull.full_chat.stargifts_available) {
                    hs9Var.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, p0bVar3.H0, p0bVar3.getContext());
                alertDialog$Builder.a.S = of6.M0(2131750213, null);
                alertDialog$Builder.a.U = of6.M0(2131750214, null);
                z00.u(null, 2131747545, alertDialog$Builder, null);
                return;
            default:
                p0b p0bVar4 = (p0b) this.b;
                s87 s87Var3 = (s87) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                p0bVar4.f3 = true;
                p0bVar4.g2(s87Var3, null);
                p0bVar4.u2(0, true, null);
                lm4 lm4Var = p0bVar4.R1;
                if (lm4Var != null) {
                    lm4Var.c(true);
                }
                b3b.v(p0bVar4.a, false).L();
                s2b D = b3b.v(p0bVar4.a, false).D(xgc.h(p0bVar4.a).e(), false);
                if (D != null) {
                    D.l(arrayList10, starGift);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ uu8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ uu8(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
        this.e = obj2;
        this.d = tL_error;
    }

    public /* synthetic */ uu8(TLObject tLObject, boolean[] zArr, wu0 wu0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 24;
        this.c = tLObject;
        this.b = zArr;
        this.d = wu0Var;
        this.e = userFull;
    }

    public /* synthetic */ uu8(e eVar, TLRPC.TL_error tL_error, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = tL_error;
        this.c = tLObject;
        this.e = str;
    }
}
