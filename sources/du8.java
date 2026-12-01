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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class du8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ du8(hca hcaVar, TLRPC.TL_error tL_error, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet, TLObject tLObject) {
        this.a = (byte) 19;
        this.b = hcaVar;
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
                    p31.b0(profileActivity).g0(tL_error, false);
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
                        Toast.makeText(activity, ve6.M0(2131751062, null), 0).show();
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
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + ve6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        ae4.g(e, true);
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
                uv8 uv8Var = (uv8) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                bgc bgcVar = (bgc) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity3 = uv8Var.b;
                profileActivity3.o0.d1--;
                if (tLObject3 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject3;
                    profileActivity3.getMessagesController().j4(tL_photos_photo.users, false);
                    TLRPC.User X1 = profileActivity3.getMessagesController().X1(Long.valueOf(bgcVar.n));
                    TLRPC.Photo photo2 = tL_photos_photo.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity3.o0.W0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (X1 != null) {
                            X1.photo.photo_id = tL_photos_photo.photo.id;
                            bgcVar.v(X1);
                            bgcVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                gw8 gw8Var = (gw8) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                ProfileActivity profileActivity4 = gw8Var.c.e;
                profileActivity4.v3(null);
                if (!(tLObject4 instanceof TL_fragment.TL_collectibleInfo)) {
                    p31.e0(tL_error3);
                    return;
                }
                TLObject X12 = profileActivity4.e1 != 0 ? profileActivity4.getMessagesController().X1(Long.valueOf(profileActivity4.e1)) : profileActivity4.getMessagesController().M0(Long.valueOf(profileActivity4.f1));
                if (profileActivity4.getParentActivity() != null) {
                    at4.a(profileActivity4.getParentActivity(), 0, tL_username.username, X12, (TL_fragment.TL_collectibleInfo) tLObject4, profileActivity4.A0);
                    return;
                }
                return;
            case 5:
                final sy8 sy8Var = (sy8) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                h05 h05Var = (h05) this.d;
                final View view = (View) this.e;
                bla blaVar = sy8Var.a;
                if (savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    h05Var.i(savedStarGift, true, false);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = sy8Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(sy8Var.b).sendRequest(savestargift, null, 64);
                }
                boolean z2 = savedStarGift.pinned_to_top;
                final boolean z3 = !z2;
                if (sy8Var.e.q(savedStarGift, z3, false)) {
                    new vy8(sy8Var.getContext(), blaVar.c, savedStarGift, sy8Var.c, new khc() { // from class: my8
                        @Override // khc
                        public final Object run() {
                            ((h05) view).d(z3, true);
                            sy8 sy8Var2 = sy8.this;
                            sy8Var2.f.z0(0);
                            return p31.b0(sy8Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z2) {
                    et2.u(null, 2131749818, p31.b0(blaVar.a), R.raw.ic_unpin, 36);
                } else {
                    p31.b0(blaVar.a).I(R.raw.ic_pin, ve6.M0(2131750026, null), ve6.M0(2131750027, null)).j();
                }
                ((h05) view).d(z3, true);
                sy8Var.f.z0(0);
                return;
            case 6:
                qec qecVar = (qec) this.b;
                a49 a49Var = (a49) this.c;
                thc thcVar = (thc) this.d;
                shc shcVar = (shc) this.e;
                if (a49.d(qecVar.getParentActivity())) {
                    a49Var.e();
                    fc8 fc8Var = new fc8(10, false, false, null);
                    fc8Var.J = (byte) 1;
                    fc8Var.K = false;
                    fc8Var.F = false;
                    fc8Var.Y = new vn3((Object) thcVar, (Object) qecVar, (Object) shcVar, (byte) 26);
                    qecVar.presentFragment(fc8Var);
                    return;
                }
                return;
            case 7:
                String str3 = (String) this.b;
                thc thcVar2 = (thc) this.c;
                e eVar = (e) this.d;
                shc shcVar2 = (shc) this.e;
                try {
                    Point c1 = gl.c1();
                    Bitmap G = iq5.G(str3, null, c1.x, c1.y, true);
                    if (G != null) {
                        str = a49.l(G, thcVar2);
                        G.recycle();
                    }
                } catch (Throwable th) {
                    ae4.g(th, true);
                }
                gl.d3(new y39(eVar, str, shcVar2));
                return;
            case 8:
                r59 r59Var = (r59) this.b;
                vi7 vi7Var = (vi7) this.c;
                q59 q59Var = (q59) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        sQLiteCursor = vi7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(q59Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(0)));
                        }
                    } catch (Exception e2) {
                        ae4.g(e2, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    gl.d3(new du8((Object) r59Var, (Object) arrayList2, (Object) q59Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 9));
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th2;
                }
            case 9:
                r59 r59Var2 = (r59) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                q59 q59Var2 = (q59) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages2 = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                int i2 = r59Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < q59Var2.a()) {
                    TLRPC.TL_messages_getQuickReplyMessages tL_messages_getQuickReplyMessages = new TLRPC.TL_messages_getQuickReplyMessages();
                    tL_messages_getQuickReplyMessages.shortcut_id = q59Var2.a;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_messages_getQuickReplyMessages, new cs8(r59Var2, arrayList3, tL_messages_sendQuickReplyMessages2, (byte) 6));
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
                d66 d66Var = (d66) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str4 = (String) this.d;
                we9 we9Var = (we9) this.e;
                if (d66Var != null && ((n66) d66Var).b.compareTo(c66.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str4, we9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str4, new IllegalStateException("Lifecycle is not at least created when dispatching " + we9Var));
                return;
            case 11:
                ii9 ii9Var = (ii9) this.b;
                ix5 ix5Var = (ix5) this.c;
                qh2 qh2Var = (qh2) this.d;
                a8[] a8VarArr = (a8[]) this.e;
                ix5Var.y0 = true;
                zh9 zh9Var = ii9Var.e;
                qh2Var.a(zh9Var.m(), true);
                a8 a8Var = a8VarArr[1];
                if (a8Var != null) {
                    a8Var.setChecked(zh9Var.s);
                }
                a8 a8Var2 = a8VarArr[2];
                if (a8Var2 != null) {
                    a8Var2.setChecked(zh9Var.t);
                }
                a8 a8Var3 = a8VarArr[3];
                if (a8Var3 != null) {
                    a8Var3.setChecked(zh9Var.u);
                    return;
                }
                return;
            case 12:
                ss9 ss9Var = (ss9) this.b;
                vt9 vt9Var = (vt9) this.c;
                vt9 vt9Var2 = (vt9) this.d;
                Handler handler = (Handler) this.e;
                if (ss9Var.r0 && ss9Var.W == 0 && ss9Var.T) {
                    ss9Var.N.f(ss9Var.L, ss9Var.D, false);
                    ss9Var.U = false;
                    ss9Var.V = false;
                    ss9Var.c0 = 0.0f;
                    ss9Var.W = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    ss9Var.X = elapsedRealtimeNanos;
                    ss9Var.Y = elapsedRealtimeNanos;
                    ss9Var.d0 = vt9Var;
                    ss9Var.e0 = vt9Var2;
                    String[] strArr = fu9.a;
                    synchronized (fu9.class) {
                        fu9.b();
                        if (vt9Var == vt9Var2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = fu9.a(vt9Var == vt9.b ? 0 : 1);
                    }
                    ss9Var.b0 = a;
                    ss9Var.Z = ((Math.max(210, Math.min(nr7.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    ss9Var.a0 = (r3 - r5) * 1000000;
                    ss9Var.i.b("synthetic camera switch started: from=" + vt9Var + ", to=" + vt9Var2 + ", expectedWaitMs=" + ss9Var.b0 + ", targetBlurRadiusPx=" + (((ss9Var.N.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((ss9Var.Z + ss9Var.a0) / 1000000));
                    ss9Var.Q = -1L;
                    handler.removeCallbacks(ss9Var.y0);
                    handler.post(ss9Var.y0);
                    return;
                }
                return;
            case 13:
                gy9 gy9Var = (gy9) this.b;
                ey9 ey9Var = gy9Var.n;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList4 = (ArrayList) this.e;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                ArrayList arrayList5 = gy9Var.i;
                ArrayList arrayList6 = gy9Var.c;
                int i4 = gy9Var.a;
                boolean z4 = gy9Var.b;
                if (tLObject5 instanceof TLRPC.TL_messages_savedDialogs) {
                    gy9Var.e = true;
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject5;
                    fg7.s1(i4).j4(tL_messages_savedDialogs.users, false);
                    fg7.s1(i4).c4(tL_messages_savedDialogs.chats, false);
                    vi7.a0(i4).n1(tL_messages_savedDialogs.users, tL_messages_savedDialogs.chats, true, true);
                    vi7.a0(i4).k1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 3, 0L);
                    for (int i5 = 0; i5 < tL_messages_savedDialogs.dialogs.size(); i5++) {
                        fy9 b = fy9.b(i4, tL_messages_savedDialogs.dialogs.get(i5), tL_messages_savedDialogs.messages);
                        int i6 = 0;
                        while (true) {
                            if (i6 < arrayList6.size()) {
                                if (((fy9) arrayList6.get(i6)).a == b.a) {
                                    b.e = ((fy9) arrayList6.get(i6)).e;
                                    ((fy9) arrayList6.get(i6)).b = b.b;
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
                                    gy9Var.h++;
                                }
                            } else if (((fy9) arrayList5.get(i7)).a != b.a) {
                                i7++;
                            }
                        }
                    }
                    gy9Var.f = true;
                    gy9Var.g = tL_messages_savedDialogs.dialogs.size();
                    gy9Var.l();
                    gl.r(ey9Var);
                    gl.e3(ey9Var, 450L);
                    gy9Var.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsSlice) {
                    gy9Var.e = true;
                    TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice = (TLRPC.TL_messages_savedDialogsSlice) tLObject5;
                    fg7.s1(i4).j4(tL_messages_savedDialogsSlice.users, false);
                    fg7.s1(i4).c4(tL_messages_savedDialogsSlice.chats, false);
                    vi7.a0(i4).n1(tL_messages_savedDialogsSlice.users, tL_messages_savedDialogsSlice.chats, true, true);
                    vi7.a0(i4).k1(tL_messages_savedDialogsSlice.messages, false, true, false, 0, false, 3, 0L);
                    for (int i8 = 0; i8 < tL_messages_savedDialogsSlice.dialogs.size(); i8++) {
                        fy9 b2 = fy9.b(i4, tL_messages_savedDialogsSlice.dialogs.get(i8), tL_messages_savedDialogsSlice.messages);
                        int i9 = 0;
                        while (true) {
                            if (i9 < arrayList6.size()) {
                                if (((fy9) arrayList6.get(i9)).a == b2.a) {
                                    b2.e = ((fy9) arrayList6.get(i9)).e;
                                    ((fy9) arrayList6.get(i9)).b = b2.b;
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
                                    gy9Var.h++;
                                }
                            } else if (((fy9) arrayList5.get(i10)).a != b2.a) {
                                i10++;
                            }
                        }
                    }
                    gy9Var.g = tL_messages_savedDialogsSlice.count;
                    ArrayList arrayList7 = gy9Var.j;
                    int i11 = 0;
                    for (int i12 = 0; i12 < arrayList7.size(); i12++) {
                        if (((fy9) arrayList7.get(i12)).b) {
                            i11++;
                        }
                    }
                    if (arrayList5.size() + i11 < gy9Var.g && tL_messages_savedDialogsSlice.dialogs.size() != 0) {
                        z = false;
                    }
                    gy9Var.f = z;
                    gy9Var.l();
                    gl.r(ey9Var);
                    gl.e3(ey9Var, 450L);
                    gy9Var.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsNotModified) {
                    gy9Var.e = true;
                    arrayList5.addAll(arrayList4);
                    gy9Var.g = ((TLRPC.TL_messages_savedDialogsNotModified) tLObject5).count;
                    gy9Var.h = 0;
                    for (int i13 = 0; i13 < arrayList4.size(); i13++) {
                        if (((fy9) arrayList4.get(i13)).d()) {
                            gy9Var.h++;
                        }
                    }
                    boolean z5 = gy9Var.f;
                    boolean z6 = arrayList5.size() >= gy9Var.g;
                    gy9Var.f = z6;
                    gy9Var.b = false;
                    if (z6 && !z5) {
                        gy9Var.l();
                    }
                } else if (tL_error4 != null) {
                    gy9Var.e = true;
                    if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error4.text)) {
                        gy9Var.b = true;
                    }
                }
                if (gy9Var.b != z4) {
                    fg7.s1(i4).Y3.edit().putBoolean("savedMessagesUnsupported", gy9Var.b).apply();
                }
                gy9Var.d = false;
                return;
            case 14:
                b2a b2aVar = (b2a) this.b;
                yk3 yk3Var = (yk3) this.c;
                Activity activity2 = (Activity) this.d;
                ix5 ix5Var2 = (ix5) this.e;
                yk3Var.showDialog(new xg5(activity2, yk3Var.getResourceProvider(), new iq9(b2aVar, yk3Var, (byte) 19)));
                ix5Var2.v();
                return;
            case 15:
                b2a b2aVar2 = (b2a) this.b;
                yk3 yk3Var2 = (yk3) this.c;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.d;
                ix5 ix5Var3 = (ix5) this.e;
                byte[] bArr = tL_sponsoredPeer.random_id;
                ysb resourceProvider = yk3Var2.getResourceProvider();
                iq9 iq9Var = new iq9(b2aVar2, tL_sponsoredPeer, (byte) 18);
                int i14 = ig9.r1;
                int currentAccount = yk3Var2.getCurrentAccount();
                Activity parentActivity = yk3Var2.getParentActivity();
                if (parentActivity != null) {
                    TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
                    tL_messages_reportSponsoredMessage.random_id = bArr;
                    tL_messages_reportSponsoredMessage.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new pt(parentActivity, resourceProvider, bArr, yk3Var2, iq9Var, currentAccount));
                }
                ix5Var3.v();
                return;
            case 16:
                nca ncaVar = (nca) this.b;
                yba ybaVar = (yba) this.c;
                File file2 = (File) this.d;
                a87 a87Var = (a87) this.e;
                TLRPC.Document F0 = ybaVar.m.F0();
                if (F0.thumbs.isEmpty() || (F0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap G2 = iq5.G(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (G2 != null) {
                            F0.thumbs.clear();
                            F0.thumbs.add(iq5.U(G2, 90.0f, 90.0f, 55, ybaVar.d != null));
                            G2.recycle();
                        }
                    } catch (Exception e3) {
                        F0.thumbs.clear();
                        ae4.g(e3, true);
                    }
                }
                gl.d3(new it7(ncaVar, ybaVar, file2, F0, a87Var, (byte) 23));
                return;
            case 17:
                nca ncaVar2 = (nca) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                yba ybaVar2 = (yba) this.d;
                String str5 = (String) this.e;
                if (tLObject6 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    ov6 mediaDataController = ncaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.J.k(stickerSet.id, tL_messages_stickerSet);
                        String str6 = tL_messages_stickerSet.set.short_name;
                        if (str6 != null) {
                            mediaDataController.O.put(str6.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) ybaVar2.h;
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_documentAttributeSticker_layer55.stickerset = tL_inputStickerSetShortName;
                    tL_inputStickerSetShortName.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    c = 0;
                }
                ArrayList arrayList8 = (ArrayList) ncaVar2.a.remove(str5);
                if (arrayList8 == null || arrayList8.isEmpty()) {
                    return;
                }
                if (c != 0) {
                    ncaVar2.getMessagesStorage().s1(((yba) arrayList8.get(0)).m.k, null, null, false);
                }
                q2a secretChatHelper = ncaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) ybaVar2.d;
                a87 a87Var2 = ybaVar2.m;
                secretChatHelper.j(decryptedMessage, a87Var2.k, ybaVar2.n, null, null, a87Var2);
                return;
            case 18:
                aca acaVar = (aca) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport = (TLRPC.TL_messages_initHistoryImport) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                boolean z7 = tLObject7 instanceof TLRPC.TL_messages_historyImport;
                eca ecaVar = acaVar.b;
                nca ncaVar3 = ecaVar.q;
                if (!z7) {
                    ncaVar3.E.l(ecaVar.j);
                    ncaVar3.getNotificationCenter().k(nr7.v1, Long.valueOf(ecaVar.j), tL_messages_initHistoryImport, tL_error5);
                    return;
                }
                ecaVar.k = ((TLRPC.TL_messages_historyImport) tLObject7).id;
                ArrayList arrayList9 = ecaVar.f;
                HashSet hashSet = ecaVar.c;
                hashSet.remove(ecaVar.a);
                ncaVar3.getNotificationCenter().k(nr7.v1, Long.valueOf(ecaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = ecaVar.g;
                    tL_messages_startHistoryImport.import_id = ecaVar.k;
                    ncaVar3.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new dca(ecaVar, tL_messages_startHistoryImport));
                }
                ecaVar.n = SystemClock.elapsedRealtime();
                int size = arrayList9.size();
                for (int i15 = 0; i15 < size; i15++) {
                    ncaVar3.getFileLoader().j0(false, 67108864, (String) arrayList9.get(i15), true);
                }
                return;
            case 19:
                hca hcaVar = (hca) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = (TLRPC.TL_stickers_createStickerSet) this.e;
                TLObject tLObject8 = (TLObject) this.c;
                ica icaVar = hcaVar.b;
                nca ncaVar4 = icaVar.o;
                ncaVar4.G.remove(icaVar.e);
                if (tL_error6 == null) {
                    ncaVar4.getNotificationCenter().k(nr7.w1, icaVar.e);
                } else {
                    ncaVar4.getNotificationCenter().k(nr7.w1, icaVar.e, tL_stickers_createStickerSet, tL_error6);
                }
                if (tLObject8 instanceof TLRPC.TL_messages_stickerSet) {
                    if (ncaVar4.getNotificationCenter().a.indexOfKey(nr7.x1) >= 0) {
                        ncaVar4.getNotificationCenter().k(nr7.x1, tLObject8);
                        return;
                    } else {
                        ncaVar4.getMediaDataController().i2(null, tLObject8, 2, null, false, false);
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
                    ae4.g(e4, true);
                }
                if (tL_error7 == null) {
                    sessionsActivity.d.remove(tL_webAuthorization);
                    sessionsActivity.q0();
                    ufa ufaVar = sessionsActivity.a;
                    if (ufaVar != null) {
                        ufaVar.f();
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
                    ae4.g(e5, true);
                }
                if (tL_error8 == null) {
                    sessionsActivity2.d.remove(tL_authorization);
                    sessionsActivity2.e.remove(tL_authorization);
                    sessionsActivity2.q0();
                    ufa ufaVar2 = sessionsActivity2.a;
                    if (ufaVar2 != null) {
                        ufaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                tfa tfaVar = (tfa) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.d;
                ra1 ra1Var = (ra1) this.e;
                tfaVar.a = tLObject9;
                tfaVar.b = tL_error9;
                ra1Var.run();
                return;
            case 23:
                ((qga) this.b).d0((TLRPC.TL_error) this.d, (TLObject) this.c, (String) this.e);
                return;
            case 24:
                TLObject tLObject10 = (TLObject) this.c;
                boolean[] zArr2 = (boolean[]) this.b;
                ku0 ku0Var = (ku0) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.e;
                if (!(tLObject10 instanceof TLRPC.TL_boolTrue)) {
                    if (zArr2[0]) {
                        return;
                    }
                    zArr2[0] = true;
                    ku0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                userFull.bot_can_manage_emoji_status = true;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                ku0Var.a(Boolean.TRUE, "allowed");
                return;
            case 25:
                ija ijaVar = (ija) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                qia qiaVar = (qia) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                atomicReference.set(null);
                qiaVar.didReceivedNotification(nr7.t5, ijaVar.a, Long.valueOf(-dialog.id));
                return;
            case 26:
                wza wzaVar = (wza) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.d;
                k51[] k51VarArr = (k51[]) this.e;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                TL_stars.StarGift m1 = wzaVar.m1();
                dy4.c(wzaVar.a).j(m1.gift_id, new tu0(wzaVar, m1, starGiftAttribute, k51VarArr, zArr3, (byte) 8));
                return;
            case 27:
                wza wzaVar2 = (wza) this.b;
                TLObject tLObject11 = (TLObject) this.c;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
                String str7 = (String) this.e;
                if (tLObject11 instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject11;
                    if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !wzaVar2.I && wzaVar2.W2 == nftitem && TextUtils.equals(wzaVar2.z2, str7)) {
                        fg7.s1(wzaVar2.a).j4(tL_payments_uniqueStarGift.users, false);
                        fg7.s1(wzaVar2.a).c4(tL_payments_uniqueStarGift.chats, false);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                        nftitem.gift = tL_starGiftUnique;
                        wzaVar2.h2(str7, tL_starGiftUnique, wzaVar2.x2);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                wza wzaVar3 = (wza) this.b;
                TLObject tLObject12 = (TLObject) this.c;
                os9 os9Var = (os9) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.d;
                if (!(tLObject12 instanceof TLRPC.TL_messages_chatFull)) {
                    h31 Z = wzaVar3.j().Z(tL_error10);
                    Z.u = true;
                    Z.j();
                    return;
                }
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject12;
                fg7.s1(wzaVar3.a).j4(tL_messages_chatFull.users, false);
                fg7.s1(wzaVar3.a).c4(tL_messages_chatFull.chats, false);
                fg7.s1(wzaVar3.a).b4(tL_messages_chatFull.full_chat);
                if (tL_messages_chatFull.full_chat.stargifts_available) {
                    os9Var.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wzaVar3.H0, wzaVar3.getContext());
                alertDialog$Builder.a.S = ve6.M0(2131750213, null);
                alertDialog$Builder.a.U = ve6.M0(2131750214, null);
                m00.u(null, 2131747550, alertDialog$Builder, null);
                return;
            default:
                wza wzaVar4 = (wza) this.b;
                a87 a87Var3 = (a87) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                wzaVar4.f3 = true;
                wzaVar4.g2(a87Var3, null);
                wzaVar4.u2(0, true, null);
                sl4 sl4Var = wzaVar4.R1;
                if (sl4Var != null) {
                    sl4Var.c(true);
                }
                i2b.v(wzaVar4.a, false).L();
                z1b D = i2b.v(wzaVar4.a, false).D(bgc.h(wzaVar4.a).e(), false);
                if (D != null) {
                    D.l(arrayList10, starGift);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ du8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ du8(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
        this.e = obj2;
        this.d = tL_error;
    }

    public /* synthetic */ du8(TLObject tLObject, boolean[] zArr, ku0 ku0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 24;
        this.c = tLObject;
        this.b = zArr;
        this.d = ku0Var;
        this.e = userFull;
    }

    public /* synthetic */ du8(e eVar, TLRPC.TL_error tL_error, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = tL_error;
        this.c = tLObject;
        this.e = str;
    }
}
