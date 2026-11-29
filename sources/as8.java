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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class as8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ as8(daa daaVar, TLRPC.TL_error tL_error, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet, TLObject tLObject) {
        this.a = (byte) 18;
        this.b = daaVar;
        this.d = tL_error;
        this.e = tL_stickers_createStickerSet;
        this.c = tLObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:341:0x08d6, code lost:
    
        if (r4 == null) goto L281;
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
                RectF rectF = ProfileActivity.e7;
                if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                    profileActivity.getClass();
                    d41.b0(profileActivity).g0(tL_error, false);
                }
                if (profileActivity.w4 == iArr[0]) {
                    profileActivity.w4 = 0;
                    return;
                }
                return;
            case 1:
                ie ieVar = (ie) this.b;
                boolean[] zArr = (boolean[]) this.c;
                Activity activity = (Activity) this.d;
                File file = (File) this.e;
                RectF rectF2 = ProfileActivity.e7;
                try {
                    ieVar.dismiss();
                } catch (Exception unused) {
                }
                if (!zArr[0]) {
                    if (activity != null) {
                        Toast.makeText(activity, nd6.M0(2131751038, null), 0).show();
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
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + nd6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        return;
                    }
                }
                return;
            case 2:
                rt8 rt8Var = (rt8) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                aec aecVar = (aec) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity2 = rt8Var.b;
                profileActivity2.o0.d1--;
                if (tLObject2 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    profileActivity2.getMessagesController().k4(tL_photos_photo.users, false);
                    TLRPC.User Y1 = profileActivity2.getMessagesController().Y1(Long.valueOf(aecVar.n));
                    TLRPC.Photo photo2 = tL_photos_photo.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity2.o0.W0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (Y1 != null) {
                            Y1.photo.photo_id = tL_photos_photo.photo.id;
                            aecVar.v(Y1);
                            aecVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                du8 du8Var = (du8) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                ProfileActivity profileActivity3 = du8Var.c.e;
                profileActivity3.z3(null);
                if (!(tLObject3 instanceof TL_fragment.TL_collectibleInfo)) {
                    d41.e0(tL_error2);
                    return;
                }
                TLObject Y12 = profileActivity3.e1 != 0 ? profileActivity3.getMessagesController().Y1(Long.valueOf(profileActivity3.e1)) : profileActivity3.getMessagesController().N0(Long.valueOf(profileActivity3.f1));
                if (profileActivity3.getParentActivity() != null) {
                    ds4.a(profileActivity3.getParentActivity(), 0, tL_username.username, Y12, (TL_fragment.TL_collectibleInfo) tLObject3, profileActivity3.A0);
                    return;
                }
                return;
            case 4:
                final qw8 qw8Var = (qw8) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                lz4 lz4Var = (lz4) this.d;
                final View view = (View) this.e;
                xia xiaVar = qw8Var.a;
                if (savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    lz4Var.i(savedStarGift, true, false);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = qw8Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(qw8Var.b).sendRequest(savestargift, null, 64);
                }
                boolean z2 = savedStarGift.pinned_to_top;
                final boolean z3 = !z2;
                if (qw8Var.e.q(savedStarGift, z3, false)) {
                    new tw8(qw8Var.getContext(), xiaVar.c, savedStarGift, qw8Var.c, new jfc() { // from class: kw8
                        @Override // jfc
                        public final Object run() {
                            ((lz4) view).d(z3, true);
                            qw8 qw8Var2 = qw8.this;
                            qw8Var2.f.x0(0);
                            return d41.b0(qw8Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z2) {
                    ht2.v(null, 2131749794, d41.b0(xiaVar.a), R.raw.ic_unpin, 36);
                } else {
                    d41.b0(xiaVar.a).I(R.raw.ic_pin, nd6.M0(2131750002, null), nd6.M0(2131750003, null)).j();
                }
                ((lz4) view).d(z3, true);
                qw8Var.f.x0(0);
                return;
            case 5:
                pcc pccVar = (pcc) this.b;
                y19 y19Var = (y19) this.c;
                sfc sfcVar = (sfc) this.d;
                rfc rfcVar = (rfc) this.e;
                if (y19.d(pccVar.getParentActivity())) {
                    y19Var.e();
                    fa8 fa8Var = new fa8(10, false, false, null);
                    fa8Var.J = (byte) 1;
                    fa8Var.K = false;
                    fa8Var.F = false;
                    fa8Var.Y = new wn3((Object) sfcVar, (Object) pccVar, (Object) rfcVar, (byte) 26);
                    pccVar.presentFragment(fa8Var);
                    return;
                }
                return;
            case 6:
                String str2 = (String) this.b;
                sfc sfcVar2 = (sfc) this.c;
                e eVar = (e) this.d;
                rfc rfcVar2 = (rfc) this.e;
                try {
                    Point b1 = hm.b1();
                    Bitmap G = dp5.G(str2, null, b1.x, b1.y, true);
                    if (G != null) {
                        str = y19.l(G, sfcVar2);
                        G.recycle();
                    }
                } catch (Throwable th) {
                    fd4.g(th, true);
                }
                hm.c3(new w19(eVar, str, rfcVar2));
                return;
            case 7:
                q39 q39Var = (q39) this.b;
                nh7 nh7Var = (nh7) this.c;
                p39 p39Var = (p39) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        sQLiteCursor = nh7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(p39Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(0)));
                        }
                    } catch (Throwable th2) {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        throw th2;
                    }
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    break;
                }
                sQLiteCursor.dispose();
                hm.c3(new as8((Object) q39Var, (Object) arrayList2, (Object) p39Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 8));
                return;
            case 8:
                q39 q39Var2 = (q39) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                p39 p39Var2 = (p39) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages2 = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                int i2 = q39Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < p39Var2.a()) {
                    TLRPC.TL_messages_getQuickReplyMessages tL_messages_getQuickReplyMessages = new TLRPC.TL_messages_getQuickReplyMessages();
                    tL_messages_getQuickReplyMessages.shortcut_id = p39Var2.a;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_messages_getQuickReplyMessages, new dq8((Object) q39Var2, (Object) arrayList3, (Object) tL_messages_sendQuickReplyMessages2, (byte) 5));
                    return;
                } else {
                    tL_messages_sendQuickReplyMessages2.id = arrayList3;
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        tL_messages_sendQuickReplyMessages2.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(i2).sendRequest(tL_messages_sendQuickReplyMessages2, null);
                    return;
                }
            case 9:
                x46 x46Var = (x46) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str3 = (String) this.d;
                vc9 vc9Var = (vc9) this.e;
                if (x46Var != null && ((h56) x46Var).b.compareTo(w46.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str3, vc9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str3, new IllegalStateException("Lifecycle is not at least created when dispatching " + vc9Var));
                return;
            case 10:
                hg9 hg9Var = (hg9) this.b;
                bw5 bw5Var = (bw5) this.c;
                vh2 vh2Var = (vh2) this.d;
                a8[] a8VarArr = (a8[]) this.e;
                bw5Var.t0 = true;
                yf9 yf9Var = hg9Var.e;
                vh2Var.a(yf9Var.m(), true);
                a8 a8Var = a8VarArr[1];
                if (a8Var != null) {
                    a8Var.setChecked(yf9Var.s);
                }
                a8 a8Var2 = a8VarArr[2];
                if (a8Var2 != null) {
                    a8Var2.setChecked(yf9Var.t);
                }
                a8 a8Var3 = a8VarArr[3];
                if (a8Var3 != null) {
                    a8Var3.setChecked(yf9Var.u);
                    return;
                }
                return;
            case 11:
                rq9 rq9Var = (rq9) this.b;
                ur9 ur9Var = (ur9) this.c;
                ur9 ur9Var2 = (ur9) this.d;
                Handler handler = (Handler) this.e;
                if (rq9Var.r0 && rq9Var.W == 0 && rq9Var.T) {
                    rq9Var.N.f(rq9Var.L, rq9Var.D, false);
                    rq9Var.U = false;
                    rq9Var.V = false;
                    rq9Var.c0 = 0.0f;
                    rq9Var.W = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    rq9Var.X = elapsedRealtimeNanos;
                    rq9Var.Y = elapsedRealtimeNanos;
                    rq9Var.d0 = ur9Var;
                    rq9Var.e0 = ur9Var2;
                    String[] strArr = es9.a;
                    synchronized (es9.class) {
                        es9.b();
                        if (ur9Var == ur9Var2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = es9.a(ur9Var == ur9.b ? 0 : 1);
                    }
                    rq9Var.b0 = a;
                    rq9Var.Z = ((Math.max(210, Math.min(op7.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    rq9Var.a0 = (r3 - r5) * 1000000;
                    rq9Var.i.b("synthetic camera switch started: from=" + ur9Var + ", to=" + ur9Var2 + ", expectedWaitMs=" + rq9Var.b0 + ", targetBlurRadiusPx=" + (((rq9Var.N.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((rq9Var.Z + rq9Var.a0) / 1000000));
                    rq9Var.Q = -1L;
                    handler.removeCallbacks(rq9Var.y0);
                    handler.post(rq9Var.y0);
                    return;
                }
                return;
            case 12:
                gw9 gw9Var = (gw9) this.b;
                ew9 ew9Var = gw9Var.n;
                TLObject tLObject4 = (TLObject) this.c;
                ArrayList arrayList4 = (ArrayList) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                ArrayList arrayList5 = gw9Var.i;
                ArrayList arrayList6 = gw9Var.c;
                int i4 = gw9Var.a;
                boolean z4 = gw9Var.b;
                if (tLObject4 instanceof TLRPC.TL_messages_savedDialogs) {
                    gw9Var.e = true;
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject4;
                    ye7.t1(i4).k4(tL_messages_savedDialogs.users, false);
                    ye7.t1(i4).d4(tL_messages_savedDialogs.chats, false);
                    nh7.a0(i4).n1(tL_messages_savedDialogs.users, tL_messages_savedDialogs.chats, true, true);
                    nh7.a0(i4).k1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 3, 0L);
                    for (int i5 = 0; i5 < tL_messages_savedDialogs.dialogs.size(); i5++) {
                        fw9 b = fw9.b(i4, tL_messages_savedDialogs.dialogs.get(i5), tL_messages_savedDialogs.messages);
                        int i6 = 0;
                        while (true) {
                            if (i6 < arrayList6.size()) {
                                if (((fw9) arrayList6.get(i6)).a == b.a) {
                                    b.e = ((fw9) arrayList6.get(i6)).e;
                                    ((fw9) arrayList6.get(i6)).b = b.b;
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
                                    gw9Var.h++;
                                }
                            } else if (((fw9) arrayList5.get(i7)).a != b.a) {
                                i7++;
                            }
                        }
                    }
                    gw9Var.f = true;
                    gw9Var.g = tL_messages_savedDialogs.dialogs.size();
                    gw9Var.l();
                    hm.r(ew9Var);
                    hm.d3(ew9Var, 450L);
                    gw9Var.b = false;
                } else if (tLObject4 instanceof TLRPC.TL_messages_savedDialogsSlice) {
                    gw9Var.e = true;
                    TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice = (TLRPC.TL_messages_savedDialogsSlice) tLObject4;
                    ye7.t1(i4).k4(tL_messages_savedDialogsSlice.users, false);
                    ye7.t1(i4).d4(tL_messages_savedDialogsSlice.chats, false);
                    nh7.a0(i4).n1(tL_messages_savedDialogsSlice.users, tL_messages_savedDialogsSlice.chats, true, true);
                    nh7.a0(i4).k1(tL_messages_savedDialogsSlice.messages, false, true, false, 0, false, 3, 0L);
                    for (int i8 = 0; i8 < tL_messages_savedDialogsSlice.dialogs.size(); i8++) {
                        fw9 b2 = fw9.b(i4, tL_messages_savedDialogsSlice.dialogs.get(i8), tL_messages_savedDialogsSlice.messages);
                        int i9 = 0;
                        while (true) {
                            if (i9 < arrayList6.size()) {
                                if (((fw9) arrayList6.get(i9)).a == b2.a) {
                                    b2.e = ((fw9) arrayList6.get(i9)).e;
                                    ((fw9) arrayList6.get(i9)).b = b2.b;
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
                                    gw9Var.h++;
                                }
                            } else if (((fw9) arrayList5.get(i10)).a != b2.a) {
                                i10++;
                            }
                        }
                    }
                    gw9Var.g = tL_messages_savedDialogsSlice.count;
                    ArrayList arrayList7 = gw9Var.j;
                    int i11 = 0;
                    for (int i12 = 0; i12 < arrayList7.size(); i12++) {
                        if (((fw9) arrayList7.get(i12)).b) {
                            i11++;
                        }
                    }
                    if (arrayList5.size() + i11 < gw9Var.g && tL_messages_savedDialogsSlice.dialogs.size() != 0) {
                        z = false;
                    }
                    gw9Var.f = z;
                    gw9Var.l();
                    hm.r(ew9Var);
                    hm.d3(ew9Var, 450L);
                    gw9Var.b = false;
                } else if (tLObject4 instanceof TLRPC.TL_messages_savedDialogsNotModified) {
                    gw9Var.e = true;
                    arrayList5.addAll(arrayList4);
                    gw9Var.g = ((TLRPC.TL_messages_savedDialogsNotModified) tLObject4).count;
                    gw9Var.h = 0;
                    for (int i13 = 0; i13 < arrayList4.size(); i13++) {
                        if (((fw9) arrayList4.get(i13)).d()) {
                            gw9Var.h++;
                        }
                    }
                    boolean z5 = gw9Var.f;
                    boolean z6 = arrayList5.size() >= gw9Var.g;
                    gw9Var.f = z6;
                    gw9Var.b = false;
                    if (z6 && !z5) {
                        gw9Var.l();
                    }
                } else if (tL_error3 != null) {
                    gw9Var.e = true;
                    if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error3.text)) {
                        gw9Var.b = true;
                    }
                }
                if (gw9Var.b != z4) {
                    ye7.t1(i4).Y3.edit().putBoolean("savedMessagesUnsupported", gw9Var.b).apply();
                }
                gw9Var.d = false;
                return;
            case 13:
                a0a a0aVar = (a0a) this.b;
                bl3 bl3Var = (bl3) this.c;
                Activity activity2 = (Activity) this.d;
                bw5 bw5Var2 = (bw5) this.e;
                bl3Var.showDialog(new qf5(activity2, bl3Var.getResourceProvider(), new op9(a0aVar, bl3Var, (byte) 16)));
                bw5Var2.u();
                return;
            case 14:
                a0a a0aVar2 = (a0a) this.b;
                bl3 bl3Var2 = (bl3) this.c;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.d;
                bw5 bw5Var3 = (bw5) this.e;
                byte[] bArr = tL_sponsoredPeer.random_id;
                wqb resourceProvider = bl3Var2.getResourceProvider();
                op9 op9Var = new op9(a0aVar2, tL_sponsoredPeer, (byte) 15);
                int i14 = he9.v1;
                int currentAccount = bl3Var2.getCurrentAccount();
                Activity parentActivity = bl3Var2.getParentActivity();
                if (parentActivity != null) {
                    TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
                    tL_messages_reportSponsoredMessage.random_id = bArr;
                    tL_messages_reportSponsoredMessage.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new qu(parentActivity, resourceProvider, bArr, bl3Var2, op9Var, currentAccount));
                }
                bw5Var3.u();
                return;
            case 15:
                jaa jaaVar = (jaa) this.b;
                v9a v9aVar = (v9a) this.c;
                File file2 = (File) this.d;
                s67 s67Var = (s67) this.e;
                TLRPC.Document F0 = v9aVar.m.F0();
                if (F0.thumbs.isEmpty() || (F0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap G2 = dp5.G(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (G2 != null) {
                            F0.thumbs.clear();
                            F0.thumbs.add(dp5.U(G2, 90.0f, 90.0f, 55, v9aVar.d != null));
                            G2.recycle();
                        }
                    } catch (Exception e3) {
                        F0.thumbs.clear();
                        fd4.g(e3, true);
                    }
                }
                hm.c3(new hr7(jaaVar, v9aVar, file2, F0, s67Var, (byte) 23));
                return;
            case 16:
                jaa jaaVar2 = (jaa) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                v9a v9aVar2 = (v9a) this.d;
                String str4 = (String) this.e;
                if (tLObject5 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject5;
                    iu6 mediaDataController = jaaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.J.k(stickerSet.id, tL_messages_stickerSet);
                        String str5 = tL_messages_stickerSet.set.short_name;
                        if (str5 != null) {
                            mediaDataController.O.put(str5.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) v9aVar2.h;
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_documentAttributeSticker_layer55.stickerset = tL_inputStickerSetShortName;
                    tL_inputStickerSetShortName.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    c = 0;
                }
                ArrayList arrayList8 = (ArrayList) jaaVar2.a.remove(str4);
                if (arrayList8 == null || arrayList8.isEmpty()) {
                    return;
                }
                if (c != 0) {
                    jaaVar2.getMessagesStorage().s1(((v9a) arrayList8.get(0)).m.k, null, null, false);
                }
                p0a secretChatHelper = jaaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) v9aVar2.d;
                s67 s67Var2 = v9aVar2.m;
                secretChatHelper.j(decryptedMessage, s67Var2.k, v9aVar2.n, null, null, s67Var2);
                return;
            case 17:
                x9a x9aVar = (x9a) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport = (TLRPC.TL_messages_initHistoryImport) this.e;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                boolean z7 = tLObject6 instanceof TLRPC.TL_messages_historyImport;
                aaa aaaVar = x9aVar.b;
                jaa jaaVar3 = aaaVar.q;
                if (!z7) {
                    jaaVar3.E.l(aaaVar.j);
                    jaaVar3.getNotificationCenter().k(op7.v1, Long.valueOf(aaaVar.j), tL_messages_initHistoryImport, tL_error4);
                    return;
                }
                aaaVar.k = ((TLRPC.TL_messages_historyImport) tLObject6).id;
                ArrayList arrayList9 = aaaVar.f;
                HashSet hashSet = aaaVar.c;
                hashSet.remove(aaaVar.a);
                jaaVar3.getNotificationCenter().k(op7.v1, Long.valueOf(aaaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = aaaVar.g;
                    tL_messages_startHistoryImport.import_id = aaaVar.k;
                    jaaVar3.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new z9a(aaaVar, tL_messages_startHistoryImport));
                }
                aaaVar.n = SystemClock.elapsedRealtime();
                int size = arrayList9.size();
                for (int i15 = 0; i15 < size; i15++) {
                    jaaVar3.getFileLoader().h0(false, 67108864, (String) arrayList9.get(i15), true);
                }
                return;
            case 18:
                daa daaVar = (daa) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = (TLRPC.TL_stickers_createStickerSet) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                eaa eaaVar = daaVar.b;
                jaa jaaVar4 = eaaVar.o;
                jaaVar4.G.remove(eaaVar.e);
                if (tL_error5 == null) {
                    jaaVar4.getNotificationCenter().k(op7.w1, eaaVar.e);
                } else {
                    jaaVar4.getNotificationCenter().k(op7.w1, eaaVar.e, tL_stickers_createStickerSet, tL_error5);
                }
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    if (jaaVar4.getNotificationCenter().a.indexOfKey(op7.x1) >= 0) {
                        jaaVar4.getNotificationCenter().k(op7.x1, tLObject7);
                        return;
                    } else {
                        jaaVar4.getMediaDataController().i2(null, tLObject7, 2, null, false, false);
                        return;
                    }
                }
                return;
            case 19:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                ie ieVar2 = (ie) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.e;
                sessionsActivity.getClass();
                try {
                    ieVar2.dismiss();
                } catch (Exception e4) {
                    fd4.g(e4, true);
                }
                if (tL_error6 == null) {
                    sessionsActivity.d.remove(tL_webAuthorization);
                    sessionsActivity.r0();
                    qda qdaVar = sessionsActivity.a;
                    if (qdaVar != null) {
                        qdaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 20:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                ie ieVar3 = (ie) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.e;
                sessionsActivity2.getClass();
                try {
                    ieVar3.dismiss();
                } catch (Exception e5) {
                    fd4.g(e5, true);
                }
                if (tL_error7 == null) {
                    sessionsActivity2.d.remove(tL_authorization);
                    sessionsActivity2.e.remove(tL_authorization);
                    sessionsActivity2.r0();
                    qda qdaVar2 = sessionsActivity2.a;
                    if (qdaVar2 != null) {
                        qdaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                pda pdaVar = (pda) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.d;
                fb1 fb1Var = (fb1) this.e;
                pdaVar.a = tLObject8;
                pdaVar.b = tL_error8;
                fb1Var.run();
                return;
            case 22:
                ((mea) this.b).e0((TLRPC.TL_error) this.d, (TLObject) this.c, (String) this.e);
                return;
            case 23:
                TLObject tLObject9 = (TLObject) this.c;
                boolean[] zArr2 = (boolean[]) this.b;
                yu0 yu0Var = (yu0) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.e;
                if (!(tLObject9 instanceof TLRPC.TL_boolTrue)) {
                    if (zArr2[0]) {
                        return;
                    }
                    zArr2[0] = true;
                    yu0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                userFull.bot_can_manage_emoji_status = true;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                yu0Var.a(Boolean.TRUE, "allowed");
                return;
            case 24:
                dha dhaVar = (dha) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                lga lgaVar = (lga) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                atomicReference.set(null);
                lgaVar.didReceivedNotification(op7.t5, dhaVar.a, Long.valueOf(-dialog.id));
                return;
            case 25:
                sxa sxaVar = (sxa) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.d;
                y51[] y51VarArr = (y51[]) this.e;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                TL_stars.StarGift s1 = sxaVar.s1();
                gx4.c(sxaVar.a).j(s1.gift_id, new hv0(sxaVar, s1, starGiftAttribute, y51VarArr, zArr3, (byte) 8));
                return;
            case 26:
                sxa sxaVar2 = (sxa) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
                String str6 = (String) this.e;
                if (tLObject10 instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject10;
                    if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !sxaVar2.J && sxaVar2.a3 == nftitem && TextUtils.equals(sxaVar2.D2, str6)) {
                        ye7.t1(sxaVar2.a).k4(tL_payments_uniqueStarGift.users, false);
                        ye7.t1(sxaVar2.a).d4(tL_payments_uniqueStarGift.chats, false);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                        nftitem.gift = tL_starGiftUnique;
                        sxaVar2.n2(str6, tL_starGiftUnique, sxaVar2.B2);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                sxa sxaVar3 = (sxa) this.b;
                TLObject tLObject11 = (TLObject) this.c;
                cu9 cu9Var = (cu9) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.d;
                if (!(tLObject11 instanceof TLRPC.TL_messages_chatFull)) {
                    v31 Z = sxaVar3.j().Z(tL_error9);
                    Z.u = true;
                    Z.j();
                    return;
                }
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject11;
                ye7.t1(sxaVar3.a).k4(tL_messages_chatFull.users, false);
                ye7.t1(sxaVar3.a).d4(tL_messages_chatFull.chats, false);
                ye7.t1(sxaVar3.a).c4(tL_messages_chatFull.full_chat);
                if (tL_messages_chatFull.full_chat.stargifts_available) {
                    cu9Var.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sxaVar3.J0, sxaVar3.getContext());
                alertDialog$Builder.a.S = nd6.M0(2131750189, null);
                alertDialog$Builder.a.U = nd6.M0(2131750190, null);
                b10.u(null, 2131747526, alertDialog$Builder, null);
                return;
            case 28:
                sxa sxaVar4 = (sxa) this.b;
                s67 s67Var3 = (s67) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                sxaVar4.j3 = true;
                sxaVar4.m2(s67Var3, null);
                sxaVar4.A2(0, true, null);
                xk4 xk4Var = sxaVar4.V1;
                if (xk4Var != null) {
                    xk4Var.c(true);
                }
                e0b.v(sxaVar4.a, false).L();
                vza D = e0b.v(sxaVar4.a, false).D(aec.h(sxaVar4.a).e(), false);
                if (D != null) {
                    D.l(arrayList10, starGift);
                    return;
                }
                return;
            default:
                sxa sxaVar5 = (sxa) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.d;
                TLObject tLObject12 = (TLObject) this.c;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.e;
                if (tL_error10 != null || !(tLObject12 instanceof TLRPC.Updates)) {
                    sxaVar5.j().g0(tL_error10, false);
                    return;
                }
                sxaVar5.m2 = true;
                sxaVar5.q3 = null;
                sxaVar5.d1(inputSavedStarGift, (TLRPC.Updates) tLObject12, new eua(sxaVar5, (byte) 13));
                Utilities.d.c(new naa((Object) sxaVar5, (Object) tLObject12, (byte) 17));
                return;
        }
    }

    public /* synthetic */ as8(kp7 kp7Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, byte b) {
        this.a = b;
        this.b = kp7Var;
        this.d = tL_error;
        this.c = tLObject;
        this.e = obj;
    }

    public /* synthetic */ as8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ as8(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
        this.e = obj2;
        this.d = tL_error;
    }

    public /* synthetic */ as8(TLObject tLObject, boolean[] zArr, yu0 yu0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 23;
        this.c = tLObject;
        this.b = zArr;
        this.d = yu0Var;
        this.e = userFull;
    }
}
