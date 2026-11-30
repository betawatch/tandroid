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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class at8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ at8(eba ebaVar, TLRPC.TL_error tL_error, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet, TLObject tLObject) {
        this.a = (byte) 19;
        this.b = ebaVar;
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
                id idVar = (id) this.b;
                boolean[] zArr = (boolean[]) this.c;
                Activity activity = (Activity) this.d;
                File file = (File) this.e;
                RectF rectF2 = ProfileActivity.Z6;
                try {
                    idVar.dismiss();
                } catch (Exception unused) {
                }
                if (!zArr[0]) {
                    if (activity != null) {
                        Toast.makeText(activity, xd6.M0(2131751062, null), 0).show();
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
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + xd6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        ed4.g(e, true);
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
                ru8 ru8Var = (ru8) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                wec wecVar = (wec) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity3 = ru8Var.b;
                profileActivity3.o0.d1--;
                if (tLObject3 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject3;
                    profileActivity3.getMessagesController().j4(tL_photos_photo.users, false);
                    TLRPC.User X1 = profileActivity3.getMessagesController().X1(Long.valueOf(wecVar.n));
                    TLRPC.Photo photo2 = tL_photos_photo.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity3.o0.W0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (X1 != null) {
                            X1.photo.photo_id = tL_photos_photo.photo.id;
                            wecVar.v(X1);
                            wecVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                dv8 dv8Var = (dv8) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                ProfileActivity profileActivity4 = dv8Var.c.e;
                profileActivity4.v3(null);
                if (!(tLObject4 instanceof TL_fragment.TL_collectibleInfo)) {
                    e31.e0(tL_error3);
                    return;
                }
                TLObject X12 = profileActivity4.e1 != 0 ? profileActivity4.getMessagesController().X1(Long.valueOf(profileActivity4.e1)) : profileActivity4.getMessagesController().M0(Long.valueOf(profileActivity4.f1));
                if (profileActivity4.getParentActivity() != null) {
                    ds4.a(profileActivity4.getParentActivity(), 0, tL_username.username, X12, (TL_fragment.TL_collectibleInfo) tLObject4, profileActivity4.A0);
                    return;
                }
                return;
            case 5:
                final px8 px8Var = (px8) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                kz4 kz4Var = (kz4) this.d;
                final View view = (View) this.e;
                wja wjaVar = px8Var.a;
                if (savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    kz4Var.i(savedStarGift, true, false);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = px8Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(px8Var.b).sendRequest(savestargift, null, 64);
                }
                boolean z2 = savedStarGift.pinned_to_top;
                final boolean z3 = !z2;
                if (px8Var.e.q(savedStarGift, z3, false)) {
                    new sx8(px8Var.getContext(), wjaVar.c, savedStarGift, px8Var.c, new fgc() { // from class: jx8
                        @Override // fgc
                        public final Object run() {
                            ((kz4) view).d(z3, true);
                            px8 px8Var2 = px8.this;
                            px8Var2.f.y0(0);
                            return e31.b0(px8Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z2) {
                    ls2.u(null, 2131749818, e31.b0(wjaVar.a), R.raw.ic_unpin, 36);
                } else {
                    e31.b0(wjaVar.a).I(R.raw.ic_pin, xd6.M0(2131750026, null), xd6.M0(2131750027, null)).j();
                }
                ((kz4) view).d(z3, true);
                px8Var.f.y0(0);
                return;
            case 6:
                ldc ldcVar = (ldc) this.b;
                x29 x29Var = (x29) this.c;
                ogc ogcVar = (ogc) this.d;
                ngc ngcVar = (ngc) this.e;
                if (x29.d(ldcVar.getParentActivity())) {
                    x29Var.e();
                    bb8 bb8Var = new bb8(10, false, false, null);
                    bb8Var.J = (byte) 1;
                    bb8Var.K = false;
                    bb8Var.F = false;
                    bb8Var.Y = new cn3((Object) ogcVar, (Object) ldcVar, (Object) ngcVar, (byte) 26);
                    ldcVar.presentFragment(bb8Var);
                    return;
                }
                return;
            case 7:
                String str3 = (String) this.b;
                ogc ogcVar2 = (ogc) this.c;
                e eVar = (e) this.d;
                ngc ngcVar2 = (ngc) this.e;
                try {
                    Point c1 = hl.c1();
                    Bitmap G = lp5.G(str3, null, c1.x, c1.y, true);
                    if (G != null) {
                        str = x29.l(G, ogcVar2);
                        G.recycle();
                    }
                } catch (Throwable th) {
                    ed4.g(th, true);
                }
                hl.d3(new v29(eVar, str, ngcVar2));
                return;
            case 8:
                p49 p49Var = (p49) this.b;
                uh7 uh7Var = (uh7) this.c;
                o49 o49Var = (o49) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        sQLiteCursor = uh7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(o49Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(0)));
                        }
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    hl.d3(new at8((Object) p49Var, (Object) arrayList2, (Object) o49Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 9));
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th2;
                }
            case 9:
                p49 p49Var2 = (p49) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                o49 o49Var2 = (o49) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages2 = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                int i2 = p49Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < o49Var2.a()) {
                    TLRPC.TL_messages_getQuickReplyMessages tL_messages_getQuickReplyMessages = new TLRPC.TL_messages_getQuickReplyMessages();
                    tL_messages_getQuickReplyMessages.shortcut_id = o49Var2.a;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_messages_getQuickReplyMessages, new yq8(p49Var2, arrayList3, tL_messages_sendQuickReplyMessages2, (byte) 6));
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
                f56 f56Var = (f56) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str4 = (String) this.d;
                sd9 sd9Var = (sd9) this.e;
                if (f56Var != null && ((p56) f56Var).b.compareTo(e56.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str4, sd9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str4, new IllegalStateException("Lifecycle is not at least created when dispatching " + sd9Var));
                return;
            case 11:
                eh9 eh9Var = (eh9) this.b;
                jw5 jw5Var = (jw5) this.c;
                yg2 yg2Var = (yg2) this.d;
                a8[] a8VarArr = (a8[]) this.e;
                jw5Var.y0 = true;
                vg9 vg9Var = eh9Var.e;
                yg2Var.a(vg9Var.m(), true);
                a8 a8Var = a8VarArr[1];
                if (a8Var != null) {
                    a8Var.setChecked(vg9Var.s);
                }
                a8 a8Var2 = a8VarArr[2];
                if (a8Var2 != null) {
                    a8Var2.setChecked(vg9Var.t);
                }
                a8 a8Var3 = a8VarArr[3];
                if (a8Var3 != null) {
                    a8Var3.setChecked(vg9Var.u);
                    return;
                }
                return;
            case 12:
                pr9 pr9Var = (pr9) this.b;
                ts9 ts9Var = (ts9) this.c;
                ts9 ts9Var2 = (ts9) this.d;
                Handler handler = (Handler) this.e;
                if (pr9Var.r0 && pr9Var.W == 0 && pr9Var.T) {
                    pr9Var.N.f(pr9Var.L, pr9Var.D, false);
                    pr9Var.U = false;
                    pr9Var.V = false;
                    pr9Var.c0 = 0.0f;
                    pr9Var.W = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    pr9Var.X = elapsedRealtimeNanos;
                    pr9Var.Y = elapsedRealtimeNanos;
                    pr9Var.d0 = ts9Var;
                    pr9Var.e0 = ts9Var2;
                    String[] strArr = dt9.a;
                    synchronized (dt9.class) {
                        dt9.b();
                        if (ts9Var == ts9Var2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = dt9.a(ts9Var == ts9.b ? 0 : 1);
                    }
                    pr9Var.b0 = a;
                    pr9Var.Z = ((Math.max(210, Math.min(lq7.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    pr9Var.a0 = (r3 - r5) * 1000000;
                    pr9Var.i.b("synthetic camera switch started: from=" + ts9Var + ", to=" + ts9Var2 + ", expectedWaitMs=" + pr9Var.b0 + ", targetBlurRadiusPx=" + (((pr9Var.N.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((pr9Var.Z + pr9Var.a0) / 1000000));
                    pr9Var.Q = -1L;
                    handler.removeCallbacks(pr9Var.y0);
                    handler.post(pr9Var.y0);
                    return;
                }
                return;
            case 13:
                ex9 ex9Var = (ex9) this.b;
                cx9 cx9Var = ex9Var.n;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList4 = (ArrayList) this.e;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                ArrayList arrayList5 = ex9Var.i;
                ArrayList arrayList6 = ex9Var.c;
                int i4 = ex9Var.a;
                boolean z4 = ex9Var.b;
                if (tLObject5 instanceof TLRPC.TL_messages_savedDialogs) {
                    ex9Var.e = true;
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject5;
                    ef7.s1(i4).j4(tL_messages_savedDialogs.users, false);
                    ef7.s1(i4).c4(tL_messages_savedDialogs.chats, false);
                    uh7.a0(i4).n1(tL_messages_savedDialogs.users, tL_messages_savedDialogs.chats, true, true);
                    uh7.a0(i4).k1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 3, 0L);
                    for (int i5 = 0; i5 < tL_messages_savedDialogs.dialogs.size(); i5++) {
                        dx9 b = dx9.b(i4, tL_messages_savedDialogs.dialogs.get(i5), tL_messages_savedDialogs.messages);
                        int i6 = 0;
                        while (true) {
                            if (i6 < arrayList6.size()) {
                                if (((dx9) arrayList6.get(i6)).a == b.a) {
                                    b.e = ((dx9) arrayList6.get(i6)).e;
                                    ((dx9) arrayList6.get(i6)).b = b.b;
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
                                    ex9Var.h++;
                                }
                            } else if (((dx9) arrayList5.get(i7)).a != b.a) {
                                i7++;
                            }
                        }
                    }
                    ex9Var.f = true;
                    ex9Var.g = tL_messages_savedDialogs.dialogs.size();
                    ex9Var.l();
                    hl.r(cx9Var);
                    hl.e3(cx9Var, 450L);
                    ex9Var.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsSlice) {
                    ex9Var.e = true;
                    TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice = (TLRPC.TL_messages_savedDialogsSlice) tLObject5;
                    ef7.s1(i4).j4(tL_messages_savedDialogsSlice.users, false);
                    ef7.s1(i4).c4(tL_messages_savedDialogsSlice.chats, false);
                    uh7.a0(i4).n1(tL_messages_savedDialogsSlice.users, tL_messages_savedDialogsSlice.chats, true, true);
                    uh7.a0(i4).k1(tL_messages_savedDialogsSlice.messages, false, true, false, 0, false, 3, 0L);
                    for (int i8 = 0; i8 < tL_messages_savedDialogsSlice.dialogs.size(); i8++) {
                        dx9 b2 = dx9.b(i4, tL_messages_savedDialogsSlice.dialogs.get(i8), tL_messages_savedDialogsSlice.messages);
                        int i9 = 0;
                        while (true) {
                            if (i9 < arrayList6.size()) {
                                if (((dx9) arrayList6.get(i9)).a == b2.a) {
                                    b2.e = ((dx9) arrayList6.get(i9)).e;
                                    ((dx9) arrayList6.get(i9)).b = b2.b;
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
                                    ex9Var.h++;
                                }
                            } else if (((dx9) arrayList5.get(i10)).a != b2.a) {
                                i10++;
                            }
                        }
                    }
                    ex9Var.g = tL_messages_savedDialogsSlice.count;
                    ArrayList arrayList7 = ex9Var.j;
                    int i11 = 0;
                    for (int i12 = 0; i12 < arrayList7.size(); i12++) {
                        if (((dx9) arrayList7.get(i12)).b) {
                            i11++;
                        }
                    }
                    if (arrayList5.size() + i11 < ex9Var.g && tL_messages_savedDialogsSlice.dialogs.size() != 0) {
                        z = false;
                    }
                    ex9Var.f = z;
                    ex9Var.l();
                    hl.r(cx9Var);
                    hl.e3(cx9Var, 450L);
                    ex9Var.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsNotModified) {
                    ex9Var.e = true;
                    arrayList5.addAll(arrayList4);
                    ex9Var.g = ((TLRPC.TL_messages_savedDialogsNotModified) tLObject5).count;
                    ex9Var.h = 0;
                    for (int i13 = 0; i13 < arrayList4.size(); i13++) {
                        if (((dx9) arrayList4.get(i13)).d()) {
                            ex9Var.h++;
                        }
                    }
                    boolean z5 = ex9Var.f;
                    boolean z6 = arrayList5.size() >= ex9Var.g;
                    ex9Var.f = z6;
                    ex9Var.b = false;
                    if (z6 && !z5) {
                        ex9Var.l();
                    }
                } else if (tL_error4 != null) {
                    ex9Var.e = true;
                    if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error4.text)) {
                        ex9Var.b = true;
                    }
                }
                if (ex9Var.b != z4) {
                    ef7.s1(i4).Y3.edit().putBoolean("savedMessagesUnsupported", ex9Var.b).apply();
                }
                ex9Var.d = false;
                return;
            case 14:
                z0a z0aVar = (z0a) this.b;
                gk3 gk3Var = (gk3) this.c;
                Activity activity2 = (Activity) this.d;
                jw5 jw5Var2 = (jw5) this.e;
                gk3Var.showDialog(new zf5(activity2, gk3Var.getResourceProvider(), new fp9(z0aVar, gk3Var, (byte) 19)));
                jw5Var2.v();
                return;
            case 15:
                z0a z0aVar2 = (z0a) this.b;
                gk3 gk3Var2 = (gk3) this.c;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.d;
                jw5 jw5Var3 = (jw5) this.e;
                byte[] bArr = tL_sponsoredPeer.random_id;
                trb resourceProvider = gk3Var2.getResourceProvider();
                fp9 fp9Var = new fp9(z0aVar2, tL_sponsoredPeer, (byte) 18);
                int i14 = ef9.v1;
                int currentAccount = gk3Var2.getCurrentAccount();
                Activity parentActivity = gk3Var2.getParentActivity();
                if (parentActivity != null) {
                    TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
                    tL_messages_reportSponsoredMessage.random_id = bArr;
                    tL_messages_reportSponsoredMessage.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new qt(parentActivity, resourceProvider, bArr, gk3Var2, fp9Var, currentAccount));
                }
                jw5Var3.v();
                return;
            case 16:
                kba kbaVar = (kba) this.b;
                vaa vaaVar = (vaa) this.c;
                File file2 = (File) this.d;
                a77 a77Var = (a77) this.e;
                TLRPC.Document F0 = vaaVar.m.F0();
                if (F0.thumbs.isEmpty() || (F0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap G2 = lp5.G(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (G2 != null) {
                            F0.thumbs.clear();
                            F0.thumbs.add(lp5.U(G2, 90.0f, 90.0f, 55, vaaVar.d != null));
                            G2.recycle();
                        }
                    } catch (Exception e3) {
                        F0.thumbs.clear();
                        ed4.g(e3, true);
                    }
                }
                hl.d3(new fs7(kbaVar, vaaVar, file2, F0, a77Var, (byte) 23));
                return;
            case 17:
                kba kbaVar2 = (kba) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                vaa vaaVar2 = (vaa) this.d;
                String str5 = (String) this.e;
                if (tLObject6 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    qu6 mediaDataController = kbaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.J.k(stickerSet.id, tL_messages_stickerSet);
                        String str6 = tL_messages_stickerSet.set.short_name;
                        if (str6 != null) {
                            mediaDataController.O.put(str6.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) vaaVar2.h;
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_documentAttributeSticker_layer55.stickerset = tL_inputStickerSetShortName;
                    tL_inputStickerSetShortName.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    c = 0;
                }
                ArrayList arrayList8 = (ArrayList) kbaVar2.a.remove(str5);
                if (arrayList8 == null || arrayList8.isEmpty()) {
                    return;
                }
                if (c != 0) {
                    kbaVar2.getMessagesStorage().s1(((vaa) arrayList8.get(0)).m.k, null, null, false);
                }
                o1a secretChatHelper = kbaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) vaaVar2.d;
                a77 a77Var2 = vaaVar2.m;
                secretChatHelper.j(decryptedMessage, a77Var2.k, vaaVar2.n, null, null, a77Var2);
                return;
            case 18:
                xaa xaaVar = (xaa) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport = (TLRPC.TL_messages_initHistoryImport) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                boolean z7 = tLObject7 instanceof TLRPC.TL_messages_historyImport;
                bba bbaVar = xaaVar.b;
                kba kbaVar3 = bbaVar.q;
                if (!z7) {
                    kbaVar3.E.l(bbaVar.j);
                    kbaVar3.getNotificationCenter().k(lq7.v1, Long.valueOf(bbaVar.j), tL_messages_initHistoryImport, tL_error5);
                    return;
                }
                bbaVar.k = ((TLRPC.TL_messages_historyImport) tLObject7).id;
                ArrayList arrayList9 = bbaVar.f;
                HashSet hashSet = bbaVar.c;
                hashSet.remove(bbaVar.a);
                kbaVar3.getNotificationCenter().k(lq7.v1, Long.valueOf(bbaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = bbaVar.g;
                    tL_messages_startHistoryImport.import_id = bbaVar.k;
                    kbaVar3.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new aba(bbaVar, tL_messages_startHistoryImport));
                }
                bbaVar.n = SystemClock.elapsedRealtime();
                int size = arrayList9.size();
                for (int i15 = 0; i15 < size; i15++) {
                    kbaVar3.getFileLoader().i0(false, 67108864, (String) arrayList9.get(i15), true);
                }
                return;
            case 19:
                eba ebaVar = (eba) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = (TLRPC.TL_stickers_createStickerSet) this.e;
                TLObject tLObject8 = (TLObject) this.c;
                fba fbaVar = ebaVar.b;
                kba kbaVar4 = fbaVar.o;
                kbaVar4.G.remove(fbaVar.e);
                if (tL_error6 == null) {
                    kbaVar4.getNotificationCenter().k(lq7.w1, fbaVar.e);
                } else {
                    kbaVar4.getNotificationCenter().k(lq7.w1, fbaVar.e, tL_stickers_createStickerSet, tL_error6);
                }
                if (tLObject8 instanceof TLRPC.TL_messages_stickerSet) {
                    if (kbaVar4.getNotificationCenter().a.indexOfKey(lq7.x1) >= 0) {
                        kbaVar4.getNotificationCenter().k(lq7.x1, tLObject8);
                        return;
                    } else {
                        kbaVar4.getMediaDataController().i2(null, tLObject8, 2, null, false, false);
                        return;
                    }
                }
                return;
            case 20:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                id idVar2 = (id) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.d;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.e;
                sessionsActivity.getClass();
                try {
                    idVar2.dismiss();
                } catch (Exception e4) {
                    ed4.g(e4, true);
                }
                if (tL_error7 == null) {
                    sessionsActivity.d.remove(tL_webAuthorization);
                    sessionsActivity.q0();
                    qea qeaVar = sessionsActivity.a;
                    if (qeaVar != null) {
                        qeaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                id idVar3 = (id) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.e;
                sessionsActivity2.getClass();
                try {
                    idVar3.dismiss();
                } catch (Exception e5) {
                    ed4.g(e5, true);
                }
                if (tL_error8 == null) {
                    sessionsActivity2.d.remove(tL_authorization);
                    sessionsActivity2.e.remove(tL_authorization);
                    sessionsActivity2.q0();
                    qea qeaVar2 = sessionsActivity2.a;
                    if (qeaVar2 != null) {
                        qeaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                pea peaVar = (pea) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.d;
                fa1 fa1Var = (fa1) this.e;
                peaVar.a = tLObject9;
                peaVar.b = tL_error9;
                fa1Var.run();
                return;
            case 23:
                ((mfa) this.b).d0((TLRPC.TL_error) this.d, (TLObject) this.c, (String) this.e);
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
                dia diaVar = (dia) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                lha lhaVar = (lha) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                atomicReference.set(null);
                lhaVar.didReceivedNotification(lq7.t5, diaVar.a, Long.valueOf(-dialog.id));
                return;
            case 26:
                sya syaVar = (sya) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.d;
                z41[] z41VarArr = (z41[]) this.e;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                TL_stars.StarGift s1 = syaVar.s1();
                gx4.c(syaVar.a).j(s1.gift_id, new hu0(syaVar, s1, starGiftAttribute, z41VarArr, zArr3, (byte) 8));
                return;
            case 27:
                sya syaVar2 = (sya) this.b;
                TLObject tLObject11 = (TLObject) this.c;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
                String str7 = (String) this.e;
                if (tLObject11 instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject11;
                    if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !syaVar2.J && syaVar2.a3 == nftitem && TextUtils.equals(syaVar2.D2, str7)) {
                        ef7.s1(syaVar2.a).j4(tL_payments_uniqueStarGift.users, false);
                        ef7.s1(syaVar2.a).c4(tL_payments_uniqueStarGift.chats, false);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                        nftitem.gift = tL_starGiftUnique;
                        syaVar2.n2(str7, tL_starGiftUnique, syaVar2.B2);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                sya syaVar3 = (sya) this.b;
                TLObject tLObject12 = (TLObject) this.c;
                oq9 oq9Var = (oq9) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.d;
                if (!(tLObject12 instanceof TLRPC.TL_messages_chatFull)) {
                    w21 Z = syaVar3.j().Z(tL_error10);
                    Z.u = true;
                    Z.j();
                    return;
                }
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject12;
                ef7.s1(syaVar3.a).j4(tL_messages_chatFull.users, false);
                ef7.s1(syaVar3.a).c4(tL_messages_chatFull.chats, false);
                ef7.s1(syaVar3.a).b4(tL_messages_chatFull.full_chat);
                if (tL_messages_chatFull.full_chat.stargifts_available) {
                    oq9Var.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, syaVar3.J0, syaVar3.getContext());
                alertDialog$Builder.a.S = xd6.M0(2131750213, null);
                alertDialog$Builder.a.U = xd6.M0(2131750214, null);
                b00.u(null, 2131747550, alertDialog$Builder, null);
                return;
            default:
                sya syaVar4 = (sya) this.b;
                a77 a77Var3 = (a77) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                syaVar4.j3 = true;
                syaVar4.m2(a77Var3, null);
                syaVar4.A2(0, true, null);
                uk4 uk4Var = syaVar4.V1;
                if (uk4Var != null) {
                    uk4Var.c(true);
                }
                e1b.v(syaVar4.a, false).L();
                v0b D = e1b.v(syaVar4.a, false).D(wec.h(syaVar4.a).e(), false);
                if (D != null) {
                    D.l(arrayList10, starGift);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ at8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ at8(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
        this.e = obj2;
        this.d = tL_error;
    }

    public /* synthetic */ at8(TLObject tLObject, boolean[] zArr, yt0 yt0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 24;
        this.c = tLObject;
        this.b = zArr;
        this.d = yt0Var;
        this.e = userFull;
    }

    public /* synthetic */ at8(e eVar, TLRPC.TL_error tL_error, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = tL_error;
        this.c = tLObject;
        this.e = str;
    }
}
