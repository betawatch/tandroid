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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eu8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ eu8(ica icaVar, TLRPC.TL_error tL_error, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet, TLObject tLObject) {
        this.a = (byte) 19;
        this.b = icaVar;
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
                        Toast.makeText(activity, ue6.M0(2131751062, null), 0).show();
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
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + ue6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        zd4.g(e, true);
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
                vv8 vv8Var = (vv8) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                dgc dgcVar = (dgc) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity3 = vv8Var.b;
                profileActivity3.o0.d1--;
                if (tLObject3 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject3;
                    profileActivity3.getMessagesController().j4(tL_photos_photo.users, false);
                    TLRPC.User X1 = profileActivity3.getMessagesController().X1(Long.valueOf(dgcVar.n));
                    TLRPC.Photo photo2 = tL_photos_photo.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity3.o0.W0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (X1 != null) {
                            X1.photo.photo_id = tL_photos_photo.photo.id;
                            dgcVar.v(X1);
                            dgcVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                hw8 hw8Var = (hw8) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                ProfileActivity profileActivity4 = hw8Var.c.e;
                profileActivity4.w3(null);
                if (!(tLObject4 instanceof TL_fragment.TL_collectibleInfo)) {
                    p31.e0(tL_error3);
                    return;
                }
                TLObject X12 = profileActivity4.e1 != 0 ? profileActivity4.getMessagesController().X1(Long.valueOf(profileActivity4.e1)) : profileActivity4.getMessagesController().M0(Long.valueOf(profileActivity4.f1));
                if (profileActivity4.getParentActivity() != null) {
                    zs4.a(profileActivity4.getParentActivity(), 0, tL_username.username, X12, (TL_fragment.TL_collectibleInfo) tLObject4, profileActivity4.A0);
                    return;
                }
                return;
            case 5:
                final ty8 ty8Var = (ty8) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                g05 g05Var = (g05) this.d;
                final View view = (View) this.e;
                cla claVar = ty8Var.a;
                if (savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    g05Var.i(savedStarGift, true, false);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = ty8Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(ty8Var.b).sendRequest(savestargift, null, 64);
                }
                boolean z2 = savedStarGift.pinned_to_top;
                final boolean z3 = !z2;
                if (ty8Var.e.q(savedStarGift, z3, false)) {
                    new wy8(ty8Var.getContext(), claVar.c, savedStarGift, ty8Var.c, new nhc() { // from class: ny8
                        @Override // nhc
                        public final Object run() {
                            ((g05) view).d(z3, true);
                            ty8 ty8Var2 = ty8.this;
                            ty8Var2.f.z0(0);
                            return p31.b0(ty8Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z2) {
                    et2.u(null, 2131749818, p31.b0(claVar.a), R.raw.ic_unpin, 36);
                } else {
                    p31.b0(claVar.a).I(R.raw.ic_pin, ue6.M0(2131750026, null), ue6.M0(2131750027, null)).j();
                }
                ((g05) view).d(z3, true);
                ty8Var.f.z0(0);
                return;
            case 6:
                sec secVar = (sec) this.b;
                d49 d49Var = (d49) this.c;
                whc whcVar = (whc) this.d;
                vhc vhcVar = (vhc) this.e;
                if (d49.d(secVar.getParentActivity())) {
                    d49Var.e();
                    gc8 gc8Var = new gc8(10, false, false, null);
                    gc8Var.J = (byte) 1;
                    gc8Var.K = false;
                    gc8Var.F = false;
                    gc8Var.Y = new un3((Object) whcVar, (Object) secVar, (Object) vhcVar, (byte) 26);
                    secVar.presentFragment(gc8Var);
                    return;
                }
                return;
            case 7:
                String str3 = (String) this.b;
                whc whcVar2 = (whc) this.c;
                e eVar = (e) this.d;
                vhc vhcVar2 = (vhc) this.e;
                try {
                    Point c1 = gl.c1();
                    Bitmap G = hq5.G(str3, null, c1.x, c1.y, true);
                    if (G != null) {
                        str = d49.l(G, whcVar2);
                        G.recycle();
                    }
                } catch (Throwable th) {
                    zd4.g(th, true);
                }
                gl.d3(new a49(eVar, str, vhcVar2));
                return;
            case 8:
                t59 t59Var = (t59) this.b;
                vi7 vi7Var = (vi7) this.c;
                s59 s59Var = (s59) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        sQLiteCursor = vi7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(s59Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(0)));
                        }
                    } catch (Exception e2) {
                        zd4.g(e2, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    gl.d3(new eu8((Object) t59Var, (Object) arrayList2, (Object) s59Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 9));
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th2;
                }
            case 9:
                t59 t59Var2 = (t59) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                s59 s59Var2 = (s59) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages2 = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                int i2 = t59Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < s59Var2.a()) {
                    TLRPC.TL_messages_getQuickReplyMessages tL_messages_getQuickReplyMessages = new TLRPC.TL_messages_getQuickReplyMessages();
                    tL_messages_getQuickReplyMessages.shortcut_id = s59Var2.a;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_messages_getQuickReplyMessages, new es8(t59Var2, arrayList3, tL_messages_sendQuickReplyMessages2, (byte) 6));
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
                c66 c66Var = (c66) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str4 = (String) this.d;
                xe9 xe9Var = (xe9) this.e;
                if (c66Var != null && ((m66) c66Var).b.compareTo(b66.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str4, xe9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str4, new IllegalStateException("Lifecycle is not at least created when dispatching " + xe9Var));
                return;
            case 11:
                ii9 ii9Var = (ii9) this.b;
                hx5 hx5Var = (hx5) this.c;
                qh2 qh2Var = (qh2) this.d;
                a8[] a8VarArr = (a8[]) this.e;
                hx5Var.y0 = true;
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
                ts9 ts9Var = (ts9) this.b;
                wt9 wt9Var = (wt9) this.c;
                wt9 wt9Var2 = (wt9) this.d;
                Handler handler = (Handler) this.e;
                if (ts9Var.r0 && ts9Var.W == 0 && ts9Var.T) {
                    ts9Var.N.f(ts9Var.L, ts9Var.D, false);
                    ts9Var.U = false;
                    ts9Var.V = false;
                    ts9Var.c0 = 0.0f;
                    ts9Var.W = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    ts9Var.X = elapsedRealtimeNanos;
                    ts9Var.Y = elapsedRealtimeNanos;
                    ts9Var.d0 = wt9Var;
                    ts9Var.e0 = wt9Var2;
                    String[] strArr = gu9.a;
                    synchronized (gu9.class) {
                        gu9.b();
                        if (wt9Var == wt9Var2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = gu9.a(wt9Var == wt9.b ? 0 : 1);
                    }
                    ts9Var.b0 = a;
                    ts9Var.Z = ((Math.max(210, Math.min(or7.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    ts9Var.a0 = (r2 - r4) * 1000000;
                    ts9Var.i.b("synthetic camera switch started: from=" + wt9Var + ", to=" + wt9Var2 + ", expectedWaitMs=" + ts9Var.b0 + ", targetBlurRadiusPx=" + (((ts9Var.N.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((ts9Var.Z + ts9Var.a0) / 1000000));
                    ts9Var.Q = -1L;
                    handler.removeCallbacks(ts9Var.y0);
                    handler.post(ts9Var.y0);
                    return;
                }
                return;
            case 13:
                hy9 hy9Var = (hy9) this.b;
                fy9 fy9Var = hy9Var.n;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList4 = (ArrayList) this.e;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                ArrayList arrayList5 = hy9Var.i;
                ArrayList arrayList6 = hy9Var.c;
                int i4 = hy9Var.a;
                boolean z4 = hy9Var.b;
                if (tLObject5 instanceof TLRPC.TL_messages_savedDialogs) {
                    hy9Var.e = true;
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject5;
                    fg7.s1(i4).j4(tL_messages_savedDialogs.users, false);
                    fg7.s1(i4).c4(tL_messages_savedDialogs.chats, false);
                    vi7.a0(i4).n1(tL_messages_savedDialogs.users, tL_messages_savedDialogs.chats, true, true);
                    vi7.a0(i4).k1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 3, 0L);
                    for (int i5 = 0; i5 < tL_messages_savedDialogs.dialogs.size(); i5++) {
                        gy9 b2 = gy9.b(i4, tL_messages_savedDialogs.dialogs.get(i5), tL_messages_savedDialogs.messages);
                        int i6 = 0;
                        while (true) {
                            if (i6 < arrayList6.size()) {
                                if (((gy9) arrayList6.get(i6)).a == b2.a) {
                                    b2.e = ((gy9) arrayList6.get(i6)).e;
                                    ((gy9) arrayList6.get(i6)).b = b2.b;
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
                                    hy9Var.h++;
                                }
                            } else if (((gy9) arrayList5.get(i7)).a != b2.a) {
                                i7++;
                            }
                        }
                    }
                    hy9Var.f = true;
                    hy9Var.g = tL_messages_savedDialogs.dialogs.size();
                    hy9Var.l();
                    gl.r(fy9Var);
                    gl.e3(fy9Var, 450L);
                    hy9Var.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsSlice) {
                    hy9Var.e = true;
                    TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice = (TLRPC.TL_messages_savedDialogsSlice) tLObject5;
                    fg7.s1(i4).j4(tL_messages_savedDialogsSlice.users, false);
                    fg7.s1(i4).c4(tL_messages_savedDialogsSlice.chats, false);
                    vi7.a0(i4).n1(tL_messages_savedDialogsSlice.users, tL_messages_savedDialogsSlice.chats, true, true);
                    vi7.a0(i4).k1(tL_messages_savedDialogsSlice.messages, false, true, false, 0, false, 3, 0L);
                    for (int i8 = 0; i8 < tL_messages_savedDialogsSlice.dialogs.size(); i8++) {
                        gy9 b3 = gy9.b(i4, tL_messages_savedDialogsSlice.dialogs.get(i8), tL_messages_savedDialogsSlice.messages);
                        int i9 = 0;
                        while (true) {
                            if (i9 < arrayList6.size()) {
                                if (((gy9) arrayList6.get(i9)).a == b3.a) {
                                    b3.e = ((gy9) arrayList6.get(i9)).e;
                                    ((gy9) arrayList6.get(i9)).b = b3.b;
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
                                    hy9Var.h++;
                                }
                            } else if (((gy9) arrayList5.get(i10)).a != b3.a) {
                                i10++;
                            }
                        }
                    }
                    hy9Var.g = tL_messages_savedDialogsSlice.count;
                    ArrayList arrayList7 = hy9Var.j;
                    int i11 = 0;
                    for (int i12 = 0; i12 < arrayList7.size(); i12++) {
                        if (((gy9) arrayList7.get(i12)).b) {
                            i11++;
                        }
                    }
                    if (arrayList5.size() + i11 < hy9Var.g && tL_messages_savedDialogsSlice.dialogs.size() != 0) {
                        z = false;
                    }
                    hy9Var.f = z;
                    hy9Var.l();
                    gl.r(fy9Var);
                    gl.e3(fy9Var, 450L);
                    hy9Var.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsNotModified) {
                    hy9Var.e = true;
                    arrayList5.addAll(arrayList4);
                    hy9Var.g = ((TLRPC.TL_messages_savedDialogsNotModified) tLObject5).count;
                    hy9Var.h = 0;
                    for (int i13 = 0; i13 < arrayList4.size(); i13++) {
                        if (((gy9) arrayList4.get(i13)).d()) {
                            hy9Var.h++;
                        }
                    }
                    boolean z5 = hy9Var.f;
                    boolean z6 = arrayList5.size() >= hy9Var.g;
                    hy9Var.f = z6;
                    hy9Var.b = false;
                    if (z6 && !z5) {
                        hy9Var.l();
                    }
                } else if (tL_error4 != null) {
                    hy9Var.e = true;
                    if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error4.text)) {
                        hy9Var.b = true;
                    }
                }
                if (hy9Var.b != z4) {
                    fg7.s1(i4).Y3.edit().putBoolean("savedMessagesUnsupported", hy9Var.b).apply();
                }
                hy9Var.d = false;
                return;
            case 14:
                c2a c2aVar = (c2a) this.b;
                yk3 yk3Var = (yk3) this.c;
                Activity activity2 = (Activity) this.d;
                hx5 hx5Var2 = (hx5) this.e;
                yk3Var.showDialog(new wg5(activity2, yk3Var.getResourceProvider(), new ko9(c2aVar, yk3Var, b)));
                hx5Var2.v();
                return;
            case 15:
                c2a c2aVar2 = (c2a) this.b;
                yk3 yk3Var2 = (yk3) this.c;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.d;
                hx5 hx5Var3 = (hx5) this.e;
                byte[] bArr = tL_sponsoredPeer.random_id;
                atb resourceProvider = yk3Var2.getResourceProvider();
                ko9 ko9Var = new ko9(c2aVar2, tL_sponsoredPeer, (byte) 19);
                int i14 = ig9.r1;
                int currentAccount = yk3Var2.getCurrentAccount();
                Activity parentActivity = yk3Var2.getParentActivity();
                if (parentActivity != null) {
                    TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
                    tL_messages_reportSponsoredMessage.random_id = bArr;
                    tL_messages_reportSponsoredMessage.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new pt(parentActivity, resourceProvider, bArr, yk3Var2, ko9Var, currentAccount));
                }
                hx5Var3.v();
                return;
            case 16:
                oca ocaVar = (oca) this.b;
                aca acaVar = (aca) this.c;
                File file2 = (File) this.d;
                z77 z77Var = (z77) this.e;
                TLRPC.Document F0 = acaVar.m.F0();
                if (F0.thumbs.isEmpty() || (F0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap G2 = hq5.G(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (G2 != null) {
                            F0.thumbs.clear();
                            F0.thumbs.add(hq5.U(G2, 90.0f, 90.0f, 55, acaVar.d != null));
                            G2.recycle();
                        }
                    } catch (Exception e3) {
                        F0.thumbs.clear();
                        zd4.g(e3, true);
                    }
                }
                gl.d3(new jt7(ocaVar, acaVar, file2, F0, z77Var, (byte) 23));
                return;
            case 17:
                oca ocaVar2 = (oca) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                aca acaVar2 = (aca) this.d;
                String str5 = (String) this.e;
                if (tLObject6 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    nv6 mediaDataController = ocaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.J.k(stickerSet.id, tL_messages_stickerSet);
                        String str6 = tL_messages_stickerSet.set.short_name;
                        if (str6 != null) {
                            mediaDataController.O.put(str6.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) acaVar2.h;
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_documentAttributeSticker_layer55.stickerset = tL_inputStickerSetShortName;
                    tL_inputStickerSetShortName.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    c = 0;
                }
                ArrayList arrayList8 = (ArrayList) ocaVar2.a.remove(str5);
                if (arrayList8 == null || arrayList8.isEmpty()) {
                    return;
                }
                if (c != 0) {
                    ocaVar2.getMessagesStorage().s1(((aca) arrayList8.get(0)).m.k, null, null, false);
                }
                r2a secretChatHelper = ocaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) acaVar2.d;
                z77 z77Var2 = acaVar2.m;
                secretChatHelper.j(decryptedMessage, z77Var2.k, acaVar2.n, null, null, z77Var2);
                return;
            case 18:
                cca ccaVar = (cca) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport = (TLRPC.TL_messages_initHistoryImport) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                boolean z7 = tLObject7 instanceof TLRPC.TL_messages_historyImport;
                fca fcaVar = ccaVar.b;
                oca ocaVar3 = fcaVar.q;
                if (!z7) {
                    ocaVar3.E.l(fcaVar.j);
                    ocaVar3.getNotificationCenter().k(or7.v1, Long.valueOf(fcaVar.j), tL_messages_initHistoryImport, tL_error5);
                    return;
                }
                fcaVar.k = ((TLRPC.TL_messages_historyImport) tLObject7).id;
                ArrayList arrayList9 = fcaVar.f;
                HashSet hashSet = fcaVar.c;
                hashSet.remove(fcaVar.a);
                ocaVar3.getNotificationCenter().k(or7.v1, Long.valueOf(fcaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = fcaVar.g;
                    tL_messages_startHistoryImport.import_id = fcaVar.k;
                    ocaVar3.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new eca(fcaVar, tL_messages_startHistoryImport));
                }
                fcaVar.n = SystemClock.elapsedRealtime();
                int size = arrayList9.size();
                for (int i15 = 0; i15 < size; i15++) {
                    ocaVar3.getFileLoader().j0(false, 67108864, (String) arrayList9.get(i15), true);
                }
                return;
            case 19:
                ica icaVar = (ica) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = (TLRPC.TL_stickers_createStickerSet) this.e;
                TLObject tLObject8 = (TLObject) this.c;
                jca jcaVar = icaVar.b;
                oca ocaVar4 = jcaVar.o;
                ocaVar4.G.remove(jcaVar.e);
                if (tL_error6 == null) {
                    ocaVar4.getNotificationCenter().k(or7.w1, jcaVar.e);
                } else {
                    ocaVar4.getNotificationCenter().k(or7.w1, jcaVar.e, tL_stickers_createStickerSet, tL_error6);
                }
                if (tLObject8 instanceof TLRPC.TL_messages_stickerSet) {
                    if (ocaVar4.getNotificationCenter().a.indexOfKey(or7.x1) >= 0) {
                        ocaVar4.getNotificationCenter().k(or7.x1, tLObject8);
                        return;
                    } else {
                        ocaVar4.getMediaDataController().i2(null, tLObject8, 2, null, false, false);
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
                    zd4.g(e4, true);
                }
                if (tL_error7 == null) {
                    sessionsActivity.d.remove(tL_webAuthorization);
                    sessionsActivity.r0();
                    vfa vfaVar = sessionsActivity.a;
                    if (vfaVar != null) {
                        vfaVar.f();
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
                    zd4.g(e5, true);
                }
                if (tL_error8 == null) {
                    sessionsActivity2.d.remove(tL_authorization);
                    sessionsActivity2.e.remove(tL_authorization);
                    sessionsActivity2.r0();
                    vfa vfaVar2 = sessionsActivity2.a;
                    if (vfaVar2 != null) {
                        vfaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                ufa ufaVar = (ufa) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.d;
                ra1 ra1Var = (ra1) this.e;
                ufaVar.a = tLObject9;
                ufaVar.b = tL_error9;
                ra1Var.run();
                return;
            case 23:
                ((rga) this.b).e0((TLRPC.TL_error) this.d, (TLObject) this.c, (String) this.e);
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
                jja jjaVar = (jja) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                ria riaVar = (ria) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                atomicReference.set(null);
                riaVar.didReceivedNotification(or7.t5, jjaVar.a, Long.valueOf(-dialog.id));
                return;
            case 26:
                xza xzaVar = (xza) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.d;
                k51[] k51VarArr = (k51[]) this.e;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                TL_stars.StarGift m1 = xzaVar.m1();
                cy4.c(xzaVar.a).j(m1.gift_id, new tu0(xzaVar, m1, starGiftAttribute, k51VarArr, zArr3, (byte) 8));
                return;
            case 27:
                xza xzaVar2 = (xza) this.b;
                TLObject tLObject11 = (TLObject) this.c;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
                String str7 = (String) this.e;
                if (tLObject11 instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject11;
                    if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !xzaVar2.I && xzaVar2.W2 == nftitem && TextUtils.equals(xzaVar2.z2, str7)) {
                        fg7.s1(xzaVar2.a).j4(tL_payments_uniqueStarGift.users, false);
                        fg7.s1(xzaVar2.a).c4(tL_payments_uniqueStarGift.chats, false);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                        nftitem.gift = tL_starGiftUnique;
                        xzaVar2.h2(str7, tL_starGiftUnique, xzaVar2.x2);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                xza xzaVar3 = (xza) this.b;
                TLObject tLObject12 = (TLObject) this.c;
                sr9 sr9Var = (sr9) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.d;
                if (!(tLObject12 instanceof TLRPC.TL_messages_chatFull)) {
                    h31 Z = xzaVar3.j().Z(tL_error10);
                    Z.u = true;
                    Z.j();
                    return;
                }
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject12;
                fg7.s1(xzaVar3.a).j4(tL_messages_chatFull.users, false);
                fg7.s1(xzaVar3.a).c4(tL_messages_chatFull.chats, false);
                fg7.s1(xzaVar3.a).b4(tL_messages_chatFull.full_chat);
                if (tL_messages_chatFull.full_chat.stargifts_available) {
                    sr9Var.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xzaVar3.H0, xzaVar3.getContext());
                alertDialog$Builder.a.S = ue6.M0(2131750213, null);
                alertDialog$Builder.a.U = ue6.M0(2131750214, null);
                m00.u(null, 2131747545, alertDialog$Builder, null);
                return;
            default:
                xza xzaVar4 = (xza) this.b;
                z77 z77Var3 = (z77) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                xzaVar4.f3 = true;
                xzaVar4.g2(z77Var3, null);
                xzaVar4.u2(0, true, null);
                rl4 rl4Var = xzaVar4.R1;
                if (rl4Var != null) {
                    rl4Var.c(true);
                }
                j2b.v(xzaVar4.a, false).L();
                a2b D = j2b.v(xzaVar4.a, false).D(dgc.h(xzaVar4.a).e(), false);
                if (D != null) {
                    D.l(arrayList10, starGift);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ eu8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ eu8(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
        this.e = obj2;
        this.d = tL_error;
    }

    public /* synthetic */ eu8(TLObject tLObject, boolean[] zArr, ku0 ku0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 24;
        this.c = tLObject;
        this.b = zArr;
        this.d = ku0Var;
        this.e = userFull;
    }

    public /* synthetic */ eu8(e eVar, TLRPC.TL_error tL_error, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = tL_error;
        this.c = tLObject;
        this.e = str;
    }
}
