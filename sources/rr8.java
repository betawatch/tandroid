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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rr8(y9a y9aVar, TLRPC.TL_error tL_error, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet, TLObject tLObject) {
        this.a = (byte) 19;
        this.b = y9aVar;
        this.d = tL_error;
        this.e = tL_stickers_createStickerSet;
        this.c = tLObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:333:0x089a, code lost:
    
        if (r4 == null) goto L274;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Uri fromFile;
        int indexOf;
        int a;
        String str = null;
        r4 = null;
        SQLiteCursor sQLiteCursor = null;
        str = null;
        char c = 1;
        r6 = true;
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
                    e31.b0(profileActivity).g0(tL_error, false);
                }
                if (profileActivity.r4 == iArr[0]) {
                    profileActivity.r4 = 0;
                    return;
                }
                return;
            case 1:
                hd hdVar = (hd) this.b;
                boolean[] zArr = (boolean[]) this.c;
                Activity activity = (Activity) this.d;
                File file = (File) this.e;
                RectF rectF2 = ProfileActivity.Z6;
                try {
                    hdVar.dismiss();
                } catch (Exception unused) {
                }
                if (!zArr[0]) {
                    if (activity != null) {
                        Toast.makeText(activity, sc6.M0(2131751062, null), 0).show();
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
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + sc6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        yc4.g(e, true);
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
                profileActivity2.A2(tL_error2, tLObject2, str2);
                return;
            case 3:
                it8 it8Var = (it8) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                pdc pdcVar = (pdc) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity3 = it8Var.b;
                profileActivity3.o0.d1--;
                if (tLObject3 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject3;
                    profileActivity3.getMessagesController().j4(tL_photos_photo.users, false);
                    TLRPC.User X1 = profileActivity3.getMessagesController().X1(Long.valueOf(pdcVar.n));
                    TLRPC.Photo photo2 = tL_photos_photo.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity3.o0.W0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (X1 != null) {
                            X1.photo.photo_id = tL_photos_photo.photo.id;
                            pdcVar.v(X1);
                            pdcVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ut8 ut8Var = (ut8) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                ProfileActivity profileActivity4 = ut8Var.c.e;
                profileActivity4.v3(null);
                if (!(tLObject4 instanceof TL_fragment.TL_collectibleInfo)) {
                    e31.e0(tL_error3);
                    return;
                }
                TLObject X12 = profileActivity4.e1 != 0 ? profileActivity4.getMessagesController().X1(Long.valueOf(profileActivity4.e1)) : profileActivity4.getMessagesController().M0(Long.valueOf(profileActivity4.f1));
                if (profileActivity4.getParentActivity() != null) {
                    yr4.a(profileActivity4.getParentActivity(), 0, tL_username.username, X12, (TL_fragment.TL_collectibleInfo) tLObject4, profileActivity4.A0);
                    return;
                }
                return;
            case 5:
                final gw8 gw8Var = (gw8) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                py4 py4Var = (py4) this.d;
                final View view = (View) this.e;
                pia piaVar = gw8Var.a;
                if (savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    py4Var.i(savedStarGift, true, false);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = gw8Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(gw8Var.b).sendRequest(savestargift, null, 64);
                }
                boolean z2 = savedStarGift.pinned_to_top;
                final boolean z3 = !z2;
                if (gw8Var.e.q(savedStarGift, z3, false)) {
                    new jw8(gw8Var.getContext(), piaVar.c, savedStarGift, gw8Var.c, new yec() { // from class: aw8
                        @Override // yec
                        public final Object run() {
                            ((py4) view).d(z3, true);
                            gw8 gw8Var2 = gw8.this;
                            gw8Var2.f.y0(0);
                            return e31.b0(gw8Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z2) {
                    ks2.v(null, 2131749818, e31.b0(piaVar.a), R.raw.ic_unpin, 36);
                } else {
                    e31.b0(piaVar.a).I(R.raw.ic_pin, sc6.M0(2131750026, null), sc6.M0(2131750027, null)).j();
                }
                ((py4) view).d(z3, true);
                gw8Var.f.y0(0);
                return;
            case 6:
                ecc eccVar = (ecc) this.b;
                q19 q19Var = (q19) this.c;
                hfc hfcVar = (hfc) this.d;
                gfc gfcVar = (gfc) this.e;
                if (q19.d(eccVar.getParentActivity())) {
                    q19Var.e();
                    u98 u98Var = new u98(10, false, false, null);
                    u98Var.H = (byte) 1;
                    u98Var.I = false;
                    u98Var.y = false;
                    u98Var.W = new zm3((Object) hfcVar, (Object) eccVar, (Object) gfcVar, (byte) 25);
                    eccVar.presentFragment(u98Var);
                    return;
                }
                return;
            case 7:
                String str3 = (String) this.b;
                hfc hfcVar2 = (hfc) this.c;
                e eVar = (e) this.d;
                gfc gfcVar2 = (gfc) this.e;
                try {
                    Point c1 = gl.c1();
                    Bitmap G = ho5.G(str3, null, c1.x, c1.y, true);
                    if (G != null) {
                        str = q19.l(G, hfcVar2);
                        G.recycle();
                    }
                } catch (Throwable th) {
                    yc4.g(th, true);
                }
                gl.d3(new o19(eVar, str, gfcVar2));
                return;
            case 8:
                j39 j39Var = (j39) this.b;
                rg7 rg7Var = (rg7) this.c;
                i39 i39Var = (i39) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        sQLiteCursor = rg7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(i39Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(0)));
                        }
                    } catch (Exception e2) {
                        yc4.g(e2, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    gl.d3(new rr8((Object) j39Var, (Object) arrayList2, (Object) i39Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 9));
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th2;
                }
            case 9:
                j39 j39Var2 = (j39) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                i39 i39Var2 = (i39) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages2 = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                int i2 = j39Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < i39Var2.a()) {
                    TLRPC.TL_messages_getQuickReplyMessages tL_messages_getQuickReplyMessages = new TLRPC.TL_messages_getQuickReplyMessages();
                    tL_messages_getQuickReplyMessages.shortcut_id = i39Var2.a;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_messages_getQuickReplyMessages, new qp8(j39Var2, arrayList3, tL_messages_sendQuickReplyMessages2, (byte) 6));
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
                c46 c46Var = (c46) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str4 = (String) this.d;
                lc9 lc9Var = (lc9) this.e;
                if (c46Var != null && ((m46) c46Var).b.compareTo(b46.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str4, lc9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str4, new IllegalStateException("Lifecycle is not at least created when dispatching " + lc9Var));
                return;
            case 11:
                xf9 xf9Var = (xf9) this.b;
                gv5 gv5Var = (gv5) this.c;
                xg2 xg2Var = (xg2) this.d;
                a8[] a8VarArr = (a8[]) this.e;
                gv5Var.y0 = true;
                of9 of9Var = xf9Var.e;
                xg2Var.a(of9Var.m(), true);
                a8 a8Var = a8VarArr[1];
                if (a8Var != null) {
                    a8Var.setChecked(of9Var.s);
                }
                a8 a8Var2 = a8VarArr[2];
                if (a8Var2 != null) {
                    a8Var2.setChecked(of9Var.t);
                }
                a8 a8Var3 = a8VarArr[3];
                if (a8Var3 != null) {
                    a8Var3.setChecked(of9Var.u);
                    return;
                }
                return;
            case 12:
                hq9 hq9Var = (hq9) this.b;
                mr9 mr9Var = (mr9) this.c;
                mr9 mr9Var2 = (mr9) this.d;
                Handler handler = (Handler) this.e;
                if (hq9Var.r0 && hq9Var.W == 0 && hq9Var.T) {
                    hq9Var.N.f(hq9Var.L, hq9Var.D, false);
                    hq9Var.U = false;
                    hq9Var.V = false;
                    hq9Var.c0 = 0.0f;
                    hq9Var.W = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    hq9Var.X = elapsedRealtimeNanos;
                    hq9Var.Y = elapsedRealtimeNanos;
                    hq9Var.d0 = mr9Var;
                    hq9Var.e0 = mr9Var2;
                    String[] strArr = wr9.a;
                    synchronized (wr9.class) {
                        wr9.b();
                        if (mr9Var == mr9Var2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = wr9.a(mr9Var == mr9.b ? 0 : 1);
                    }
                    hq9Var.b0 = a;
                    hq9Var.Z = ((Math.max(ep7.n3, Math.min(ep7.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    hq9Var.a0 = (r3 - r5) * 1000000;
                    hq9Var.i.b("synthetic camera switch started: from=" + mr9Var + ", to=" + mr9Var2 + ", expectedWaitMs=" + hq9Var.b0 + ", targetBlurRadiusPx=" + (((hq9Var.N.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((hq9Var.Z + hq9Var.a0) / 1000000));
                    hq9Var.Q = -1L;
                    handler.removeCallbacks(hq9Var.y0);
                    handler.post(hq9Var.y0);
                    return;
                }
                return;
            case 13:
                wv9 wv9Var = (wv9) this.b;
                uv9 uv9Var = wv9Var.n;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList4 = (ArrayList) this.e;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                ArrayList arrayList5 = wv9Var.i;
                ArrayList arrayList6 = wv9Var.c;
                int i4 = wv9Var.a;
                boolean z4 = wv9Var.b;
                if (tLObject5 instanceof TLRPC.TL_messages_savedDialogs) {
                    wv9Var.e = true;
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject5;
                    ce7.s1(i4).j4(tL_messages_savedDialogs.users, false);
                    ce7.s1(i4).c4(tL_messages_savedDialogs.chats, false);
                    rg7.a0(i4).n1(tL_messages_savedDialogs.users, tL_messages_savedDialogs.chats, true, true);
                    rg7.a0(i4).k1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 3, 0L);
                    for (int i5 = 0; i5 < tL_messages_savedDialogs.dialogs.size(); i5++) {
                        vv9 b = vv9.b(i4, tL_messages_savedDialogs.dialogs.get(i5), tL_messages_savedDialogs.messages);
                        int i6 = 0;
                        while (true) {
                            if (i6 < arrayList6.size()) {
                                if (((vv9) arrayList6.get(i6)).a == b.a) {
                                    b.e = ((vv9) arrayList6.get(i6)).e;
                                    ((vv9) arrayList6.get(i6)).b = b.b;
                                } else {
                                    i6++;
                                }
                            }
                        }
                        int i7 = 0;
                        while (true) {
                            if (i7 >= arrayList5.size()) {
                                arrayList5.add(b);
                                if (b.d()) {
                                    wv9Var.h++;
                                }
                            } else if (((vv9) arrayList5.get(i7)).a != b.a) {
                                i7++;
                            }
                        }
                    }
                    wv9Var.f = true;
                    wv9Var.g = tL_messages_savedDialogs.dialogs.size();
                    wv9Var.l();
                    gl.r(uv9Var);
                    gl.e3(uv9Var, 450L);
                    wv9Var.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsSlice) {
                    wv9Var.e = true;
                    TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice = (TLRPC.TL_messages_savedDialogsSlice) tLObject5;
                    ce7.s1(i4).j4(tL_messages_savedDialogsSlice.users, false);
                    ce7.s1(i4).c4(tL_messages_savedDialogsSlice.chats, false);
                    rg7.a0(i4).n1(tL_messages_savedDialogsSlice.users, tL_messages_savedDialogsSlice.chats, true, true);
                    rg7.a0(i4).k1(tL_messages_savedDialogsSlice.messages, false, true, false, 0, false, 3, 0L);
                    for (int i8 = 0; i8 < tL_messages_savedDialogsSlice.dialogs.size(); i8++) {
                        vv9 b2 = vv9.b(i4, tL_messages_savedDialogsSlice.dialogs.get(i8), tL_messages_savedDialogsSlice.messages);
                        int i9 = 0;
                        while (true) {
                            if (i9 < arrayList6.size()) {
                                if (((vv9) arrayList6.get(i9)).a == b2.a) {
                                    b2.e = ((vv9) arrayList6.get(i9)).e;
                                    ((vv9) arrayList6.get(i9)).b = b2.b;
                                } else {
                                    i9++;
                                }
                            }
                        }
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList5.size()) {
                                arrayList5.add(b2);
                                if (b2.d()) {
                                    wv9Var.h++;
                                }
                            } else if (((vv9) arrayList5.get(i10)).a != b2.a) {
                                i10++;
                            }
                        }
                    }
                    wv9Var.g = tL_messages_savedDialogsSlice.count;
                    ArrayList arrayList7 = wv9Var.j;
                    int i11 = 0;
                    for (int i12 = 0; i12 < arrayList7.size(); i12++) {
                        if (((vv9) arrayList7.get(i12)).b) {
                            i11++;
                        }
                    }
                    if (arrayList5.size() + i11 < wv9Var.g && tL_messages_savedDialogsSlice.dialogs.size() != 0) {
                        z = false;
                    }
                    wv9Var.f = z;
                    wv9Var.l();
                    gl.r(uv9Var);
                    gl.e3(uv9Var, 450L);
                    wv9Var.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsNotModified) {
                    wv9Var.e = true;
                    arrayList5.addAll(arrayList4);
                    wv9Var.g = ((TLRPC.TL_messages_savedDialogsNotModified) tLObject5).count;
                    wv9Var.h = 0;
                    for (int i13 = 0; i13 < arrayList4.size(); i13++) {
                        if (((vv9) arrayList4.get(i13)).d()) {
                            wv9Var.h++;
                        }
                    }
                    boolean z5 = wv9Var.f;
                    boolean z6 = arrayList5.size() >= wv9Var.g;
                    wv9Var.f = z6;
                    wv9Var.b = false;
                    if (z6 && !z5) {
                        wv9Var.l();
                    }
                } else if (tL_error4 != null) {
                    wv9Var.e = true;
                    if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error4.text)) {
                        wv9Var.b = true;
                    }
                }
                if (wv9Var.b != z4) {
                    ce7.s1(i4).Y3.edit().putBoolean("savedMessagesUnsupported", wv9Var.b).apply();
                }
                wv9Var.d = false;
                return;
            case 14:
                sz9 sz9Var = (sz9) this.b;
                dk3 dk3Var = (dk3) this.c;
                Activity activity2 = (Activity) this.d;
                gv5 gv5Var2 = (gv5) this.e;
                dk3Var.showDialog(new ve5(activity2, dk3Var.getResourceProvider(), new ep9(sz9Var, dk3Var, (byte) 18)));
                gv5Var2.v();
                return;
            case 15:
                sz9 sz9Var2 = (sz9) this.b;
                dk3 dk3Var2 = (dk3) this.c;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.d;
                gv5 gv5Var3 = (gv5) this.e;
                byte[] bArr = tL_sponsoredPeer.random_id;
                kqb resourceProvider = dk3Var2.getResourceProvider();
                ep9 ep9Var = new ep9(sz9Var2, tL_sponsoredPeer, (byte) 17);
                int i14 = xd9.v1;
                int currentAccount = dk3Var2.getCurrentAccount();
                Activity parentActivity = dk3Var2.getParentActivity();
                if (parentActivity != null) {
                    TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
                    tL_messages_reportSponsoredMessage.random_id = bArr;
                    tL_messages_reportSponsoredMessage.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new qt(parentActivity, resourceProvider, bArr, dk3Var2, ep9Var, currentAccount));
                }
                gv5Var3.v();
                return;
            case 16:
                eaa eaaVar = (eaa) this.b;
                p9a p9aVar = (p9a) this.c;
                File file2 = (File) this.d;
                y57 y57Var = (y57) this.e;
                TLRPC.Document F0 = p9aVar.m.F0();
                if (F0.thumbs.isEmpty() || (F0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap G2 = ho5.G(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (G2 != null) {
                            F0.thumbs.clear();
                            F0.thumbs.add(ho5.U(G2, 90.0f, 90.0f, 55, p9aVar.d != null));
                            G2.recycle();
                        }
                    } catch (Exception e3) {
                        F0.thumbs.clear();
                        yc4.g(e3, true);
                    }
                }
                gl.d3(new xq7((Object) eaaVar, (Object) p9aVar, (Object) file2, (Object) F0, (Object) y57Var, (byte) 23));
                return;
            case 17:
                eaa eaaVar2 = (eaa) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                p9a p9aVar2 = (p9a) this.d;
                String str5 = (String) this.e;
                if (tLObject6 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    ot6 mediaDataController = eaaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.J.k(stickerSet.id, tL_messages_stickerSet);
                        String str6 = tL_messages_stickerSet.set.short_name;
                        if (str6 != null) {
                            mediaDataController.O.put(str6.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) p9aVar2.h;
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_documentAttributeSticker_layer55.stickerset = tL_inputStickerSetShortName;
                    tL_inputStickerSetShortName.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    c = 0;
                }
                ArrayList arrayList8 = (ArrayList) eaaVar2.a.remove(str5);
                if (arrayList8 == null || arrayList8.isEmpty()) {
                    return;
                }
                if (c != 0) {
                    eaaVar2.getMessagesStorage().s1(((p9a) arrayList8.get(0)).m.k, null, null, false);
                }
                h0a secretChatHelper = eaaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) p9aVar2.d;
                y57 y57Var2 = p9aVar2.m;
                secretChatHelper.j(decryptedMessage, y57Var2.k, p9aVar2.n, null, null, y57Var2);
                return;
            case 18:
                r9a r9aVar = (r9a) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport = (TLRPC.TL_messages_initHistoryImport) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                boolean z7 = tLObject7 instanceof TLRPC.TL_messages_historyImport;
                u9a u9aVar = r9aVar.b;
                eaa eaaVar3 = u9aVar.q;
                if (!z7) {
                    eaaVar3.E.l(u9aVar.j);
                    eaaVar3.getNotificationCenter().k(ep7.v1, Long.valueOf(u9aVar.j), tL_messages_initHistoryImport, tL_error5);
                    return;
                }
                u9aVar.k = ((TLRPC.TL_messages_historyImport) tLObject7).id;
                ArrayList arrayList9 = u9aVar.f;
                HashSet hashSet = u9aVar.c;
                hashSet.remove(u9aVar.a);
                eaaVar3.getNotificationCenter().k(ep7.v1, Long.valueOf(u9aVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = u9aVar.g;
                    tL_messages_startHistoryImport.import_id = u9aVar.k;
                    eaaVar3.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new t9a(u9aVar, tL_messages_startHistoryImport));
                }
                u9aVar.n = SystemClock.elapsedRealtime();
                int size = arrayList9.size();
                for (int i15 = 0; i15 < size; i15++) {
                    eaaVar3.getFileLoader().i0(false, 67108864, (String) arrayList9.get(i15), true);
                }
                return;
            case 19:
                y9a y9aVar = (y9a) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = (TLRPC.TL_stickers_createStickerSet) this.e;
                TLObject tLObject8 = (TLObject) this.c;
                z9a z9aVar = y9aVar.b;
                eaa eaaVar4 = z9aVar.o;
                eaaVar4.G.remove(z9aVar.e);
                if (tL_error6 == null) {
                    eaaVar4.getNotificationCenter().k(ep7.w1, z9aVar.e);
                } else {
                    eaaVar4.getNotificationCenter().k(ep7.w1, z9aVar.e, tL_stickers_createStickerSet, tL_error6);
                }
                if (tLObject8 instanceof TLRPC.TL_messages_stickerSet) {
                    if (eaaVar4.getNotificationCenter().a.indexOfKey(ep7.x1) >= 0) {
                        eaaVar4.getNotificationCenter().k(ep7.x1, tLObject8);
                        return;
                    } else {
                        eaaVar4.getMediaDataController().i2(null, tLObject8, 2, null, false, false);
                        return;
                    }
                }
                return;
            case 20:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                hd hdVar2 = (hd) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.d;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.e;
                sessionsActivity.getClass();
                try {
                    hdVar2.dismiss();
                } catch (Exception e4) {
                    yc4.g(e4, true);
                }
                if (tL_error7 == null) {
                    sessionsActivity.d.remove(tL_webAuthorization);
                    sessionsActivity.p0();
                    kda kdaVar = sessionsActivity.a;
                    if (kdaVar != null) {
                        kdaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                hd hdVar3 = (hd) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.e;
                sessionsActivity2.getClass();
                try {
                    hdVar3.dismiss();
                } catch (Exception e5) {
                    yc4.g(e5, true);
                }
                if (tL_error8 == null) {
                    sessionsActivity2.d.remove(tL_authorization);
                    sessionsActivity2.e.remove(tL_authorization);
                    sessionsActivity2.p0();
                    kda kdaVar2 = sessionsActivity2.a;
                    if (kdaVar2 != null) {
                        kdaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                jda jdaVar = (jda) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.d;
                fa1 fa1Var = (fa1) this.e;
                jdaVar.a = tLObject9;
                jdaVar.b = tL_error9;
                fa1Var.run();
                return;
            case 23:
                ((gea) this.b).c0((TLRPC.TL_error) this.d, (TLObject) this.c, (String) this.e);
                return;
            case 24:
                TLObject tLObject10 = (TLObject) this.c;
                boolean[] zArr2 = (boolean[]) this.b;
                yt0 yt0Var = (yt0) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.e;
                if (!(tLObject10 instanceof TLRPC.TL_boolTrue)) {
                    if (zArr2[0]) {
                        return;
                    }
                    zArr2[0] = true;
                    yt0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                userFull.bot_can_manage_emoji_status = true;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                yt0Var.a(Boolean.TRUE, "allowed");
                return;
            case 25:
                xga xgaVar = (xga) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                fga fgaVar = (fga) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                atomicReference.set(null);
                fgaVar.didReceivedNotification(ep7.t5, xgaVar.a, Long.valueOf(-dialog.id));
                return;
            case 26:
                kxa kxaVar = (kxa) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.d;
                z41[] z41VarArr = (z41[]) this.e;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                TL_stars.StarGift s1 = kxaVar.s1();
                lw4.c(kxaVar.a).j(s1.gift_id, new hu0(kxaVar, s1, starGiftAttribute, z41VarArr, zArr3, (byte) 8));
                return;
            case 27:
                kxa kxaVar2 = (kxa) this.b;
                TLObject tLObject11 = (TLObject) this.c;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
                String str7 = (String) this.e;
                if (tLObject11 instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject11;
                    if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !kxaVar2.J && kxaVar2.a3 == nftitem && TextUtils.equals(kxaVar2.D2, str7)) {
                        ce7.s1(kxaVar2.a).j4(tL_payments_uniqueStarGift.users, false);
                        ce7.s1(kxaVar2.a).c4(tL_payments_uniqueStarGift.chats, false);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                        nftitem.gift = tL_starGiftUnique;
                        kxaVar2.n2(str7, tL_starGiftUnique, kxaVar2.B2);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                kxa kxaVar3 = (kxa) this.b;
                TLObject tLObject12 = (TLObject) this.c;
                hp9 hp9Var = (hp9) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.d;
                if (!(tLObject12 instanceof TLRPC.TL_messages_chatFull)) {
                    w21 Z = kxaVar3.j().Z(tL_error10);
                    Z.u = true;
                    Z.j();
                    return;
                }
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject12;
                ce7.s1(kxaVar3.a).j4(tL_messages_chatFull.users, false);
                ce7.s1(kxaVar3.a).c4(tL_messages_chatFull.chats, false);
                ce7.s1(kxaVar3.a).b4(tL_messages_chatFull.full_chat);
                if (tL_messages_chatFull.full_chat.stargifts_available) {
                    hp9Var.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kxaVar3.J0, kxaVar3.getContext());
                alertDialog$Builder.a.S = sc6.M0(2131750213, null);
                alertDialog$Builder.a.U = sc6.M0(2131750214, null);
                b00.u(null, 2131747550, alertDialog$Builder, null);
                return;
            default:
                kxa kxaVar4 = (kxa) this.b;
                y57 y57Var3 = (y57) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                kxaVar4.j3 = true;
                kxaVar4.m2(y57Var3, null);
                kxaVar4.A2(0, true, null);
                pk4 pk4Var = kxaVar4.V1;
                if (pk4Var != null) {
                    pk4Var.c(true);
                }
                wza.v(kxaVar4.a, false).L();
                nza D = wza.v(kxaVar4.a, false).D(pdc.h(kxaVar4.a).e(), false);
                if (D != null) {
                    D.l(arrayList10, starGift);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ rr8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ rr8(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
        this.e = obj2;
        this.d = tL_error;
    }

    public /* synthetic */ rr8(TLObject tLObject, boolean[] zArr, yt0 yt0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 24;
        this.c = tLObject;
        this.b = zArr;
        this.d = yt0Var;
        this.e = userFull;
    }

    public /* synthetic */ rr8(e eVar, TLRPC.TL_error tL_error, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = tL_error;
        this.c = tLObject;
        this.e = str;
    }
}
