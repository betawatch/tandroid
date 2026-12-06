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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class iw8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ iw8(String str, nkc nkcVar, e eVar, mkc mkcVar) {
        this.a = (byte) 7;
        this.d = str;
        this.b = nkcVar;
        this.c = eVar;
        this.e = mkcVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:333:0x0898, code lost:
    
        if (r5 == null) goto L274;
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
        byte b = 6;
        String str = null;
        r5 = null;
        SQLiteCursor sQLiteCursor = null;
        str = null;
        boolean z = true;
        r6 = true;
        boolean z2 = true;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                String[] strArr = (String[]) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                RectF rectF = ProfileActivity.s7;
                if (ul.E1(profileActivity.getParentActivity())) {
                    jbc.M0(profileActivity.getParentActivity(), profileActivity, strArr[0], str2, str3, new d32(profileActivity, b), null);
                    return;
                }
                return;
            case 1:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                int[] iArr = (int[]) this.e;
                RectF rectF2 = ProfileActivity.s7;
                if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                    profileActivity2.getClass();
                    h41.b0(profileActivity2).g0(tL_error, false);
                }
                if (profileActivity2.r4 == iArr[0]) {
                    profileActivity2.r4 = 0;
                    return;
                }
                return;
            case 2:
                wd wdVar = (wd) this.b;
                boolean[] zArr = (boolean[]) this.c;
                Activity activity = (Activity) this.d;
                File file = (File) this.e;
                RectF rectF3 = ProfileActivity.s7;
                try {
                    wdVar.dismiss();
                } catch (Exception unused) {
                }
                if (!zArr[0]) {
                    if (activity != null) {
                        Toast.makeText(activity, fg6.M0(2131751063, null), 0).show();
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
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + fg6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        if4.g(e, true);
                        return;
                    }
                }
                return;
            case 3:
                cy8 cy8Var = (cy8) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                uic uicVar = (uic) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity3 = cy8Var.b;
                profileActivity3.o0.d1--;
                if (tLObject2 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    profileActivity3.getMessagesController().k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = profileActivity3.getMessagesController().X1(Long.valueOf(uicVar.n));
                    TLRPC.Photo photo2 = tL_photos_photo.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity3.o0.W0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (X1 != null) {
                            X1.photo.photo_id = tL_photos_photo.photo.id;
                            uicVar.v(X1);
                            uicVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ny8 ny8Var = (ny8) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                ProfileActivity profileActivity4 = ny8Var.c.f;
                profileActivity4.G3(null);
                if (!(tLObject3 instanceof TL_fragment.TL_collectibleInfo)) {
                    h41.e0(tL_error2);
                    return;
                }
                TLObject X12 = profileActivity4.e1 != 0 ? profileActivity4.getMessagesController().X1(Long.valueOf(profileActivity4.e1)) : profileActivity4.getMessagesController().M0(Long.valueOf(profileActivity4.f1));
                if (profileActivity4.getParentActivity() != null) {
                    gu4.a(profileActivity4.getParentActivity(), 0, tL_username.username, X12, (TL_fragment.TL_collectibleInfo) tLObject3, profileActivity4.A0);
                    return;
                }
                return;
            case 5:
                final b19 b19Var = (b19) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                q15 q15Var = (q15) this.d;
                final View view = (View) this.e;
                mna mnaVar = b19Var.a;
                if (savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    q15Var.i(savedStarGift, true, false);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = b19Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(b19Var.b).sendRequest(savestargift, null, 64);
                }
                boolean z3 = savedStarGift.pinned_to_top;
                final boolean z4 = !z3;
                if (b19Var.e.r(savedStarGift, z4, false)) {
                    new e19(b19Var.getContext(), mnaVar.c, savedStarGift, svb.b1(b19Var.c), new ekc() { // from class: v09
                        @Override // ekc
                        public final Object run() {
                            ((q15) view).d(z4, true);
                            b19 b19Var2 = b19.this;
                            b19Var2.f.z0(0);
                            return h41.b0(b19Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z3) {
                    gu2.u(null, 2131749819, h41.b0(mnaVar.a), R.raw.ic_unpin, 36);
                } else {
                    h41.b0(mnaVar.a).I(R.raw.ic_pin, fg6.M0(2131750027, null), fg6.M0(2131750028, null)).j();
                }
                ((q15) view).d(z4, true);
                b19Var.f.z0(0);
                return;
            case 6:
                jhc jhcVar = (jhc) this.b;
                m69 m69Var = (m69) this.c;
                nkc nkcVar = (nkc) this.d;
                mkc mkcVar = (mkc) this.e;
                if (m69.d(jhcVar.getParentActivity())) {
                    m69Var.e();
                    le8 le8Var = new le8(10, false, false, null);
                    le8Var.J = (byte) 1;
                    le8Var.K = false;
                    le8Var.F = false;
                    le8Var.Y = new uo3((Object) nkcVar, (Object) jhcVar, (Object) mkcVar, (byte) 26);
                    jhcVar.presentFragment(le8Var);
                    return;
                }
                return;
            case 7:
                String str4 = (String) this.d;
                nkc nkcVar2 = (nkc) this.b;
                e eVar = (e) this.c;
                mkc mkcVar2 = (mkc) this.e;
                try {
                    Point d1 = ul.d1();
                    Bitmap H = rr5.H(str4, null, d1.x, d1.y, true);
                    if (H != null) {
                        str = m69.l(H, nkcVar2);
                        H.recycle();
                    }
                } catch (Throwable th) {
                    if4.g(th, true);
                }
                ul.e3(new k69(eVar, str, mkcVar2));
                return;
            case 8:
                d89 d89Var = (d89) this.b;
                gk7 gk7Var = (gk7) this.c;
                c89 c89Var = (c89) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        sQLiteCursor = gk7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(c89Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(0)));
                        }
                    } catch (Exception e2) {
                        if4.g(e2, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    ul.e3(new iw8((Object) d89Var, (Object) arrayList2, (Object) c89Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 9));
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th2;
                }
            case 9:
                d89 d89Var2 = (d89) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                c89 c89Var2 = (c89) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages2 = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                int i2 = d89Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < c89Var2.a()) {
                    TLRPC.TL_messages_getQuickReplyMessages tL_messages_getQuickReplyMessages = new TLRPC.TL_messages_getQuickReplyMessages();
                    tL_messages_getQuickReplyMessages.shortcut_id = c89Var2.a;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_messages_getQuickReplyMessages, new ju8(d89Var2, arrayList3, tL_messages_sendQuickReplyMessages2, b));
                    return;
                } else {
                    tL_messages_sendQuickReplyMessages2.id = arrayList3;
                    while (b2 < arrayList3.size()) {
                        tL_messages_sendQuickReplyMessages2.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                        b2++;
                    }
                    ConnectionsManager.getInstance(i2).sendRequest(tL_messages_sendQuickReplyMessages2, null);
                    return;
                }
            case 10:
                m76 m76Var = (m76) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str5 = (String) this.d;
                dh9 dh9Var = (dh9) this.e;
                if (m76Var != null && ((w76) m76Var).b.compareTo(l76.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str5, dh9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str5, new IllegalStateException("Lifecycle is not at least created when dispatching " + dh9Var));
                return;
            case 11:
                pk9 pk9Var = (pk9) this.b;
                sy5 sy5Var = (sy5) this.c;
                ii2 ii2Var = (ii2) this.d;
                c8[] c8VarArr = (c8[]) this.e;
                sy5Var.G0 = true;
                gk9 gk9Var = pk9Var.e;
                ii2Var.a(gk9Var.m(), true);
                c8 c8Var = c8VarArr[1];
                if (c8Var != null) {
                    c8Var.setChecked(gk9Var.s);
                }
                c8 c8Var2 = c8VarArr[2];
                if (c8Var2 != null) {
                    c8Var2.setChecked(gk9Var.t);
                }
                c8 c8Var3 = c8VarArr[3];
                if (c8Var3 != null) {
                    c8Var3.setChecked(gk9Var.u);
                    return;
                }
                return;
            case 12:
                zu9 zu9Var = (zu9) this.b;
                cw9 cw9Var = (cw9) this.c;
                cw9 cw9Var2 = (cw9) this.d;
                Handler handler = (Handler) this.e;
                if (zu9Var.r0 && zu9Var.W == 0 && zu9Var.T) {
                    zu9Var.N.f(zu9Var.L, zu9Var.D, false);
                    zu9Var.U = false;
                    zu9Var.V = false;
                    zu9Var.c0 = 0.0f;
                    zu9Var.W = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    zu9Var.X = elapsedRealtimeNanos;
                    zu9Var.Y = elapsedRealtimeNanos;
                    zu9Var.d0 = cw9Var;
                    zu9Var.e0 = cw9Var2;
                    String[] strArr2 = ow9.a;
                    synchronized (ow9.class) {
                        ow9.b();
                        if (cw9Var == cw9Var2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = ow9.a(cw9Var == cw9.b ? 0 : 1);
                    }
                    zu9Var.b0 = a;
                    zu9Var.Z = ((Math.max(yt7.n3, Math.min(yt7.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    zu9Var.a0 = (r4 - r5) * 1000000;
                    zu9Var.i.b("synthetic camera switch started: from=" + cw9Var + ", to=" + cw9Var2 + ", expectedWaitMs=" + zu9Var.b0 + ", targetBlurRadiusPx=" + (((zu9Var.N.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((zu9Var.Z + zu9Var.a0) / 1000000));
                    zu9Var.Q = -1L;
                    handler.removeCallbacks(zu9Var.y0);
                    handler.post(zu9Var.y0);
                    return;
                }
                return;
            case 13:
                p0a p0aVar = (p0a) this.b;
                n0a n0aVar = p0aVar.n;
                TLObject tLObject4 = (TLObject) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                ArrayList arrayList5 = p0aVar.i;
                ArrayList arrayList6 = p0aVar.c;
                int i3 = p0aVar.a;
                boolean z5 = p0aVar.b;
                if (tLObject4 instanceof TLRPC.TL_messages_savedDialogs) {
                    p0aVar.e = true;
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject4;
                    qh7.s1(i3).k4(tL_messages_savedDialogs.users, false);
                    qh7.s1(i3).d4(tL_messages_savedDialogs.chats, false);
                    gk7.a0(i3).o1(tL_messages_savedDialogs.users, tL_messages_savedDialogs.chats, true, true);
                    gk7.a0(i3).l1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 3, 0L);
                    for (int i4 = 0; i4 < tL_messages_savedDialogs.dialogs.size(); i4++) {
                        o0a b3 = o0a.b(i3, tL_messages_savedDialogs.dialogs.get(i4), tL_messages_savedDialogs.messages);
                        int i5 = 0;
                        while (true) {
                            if (i5 < arrayList6.size()) {
                                if (((o0a) arrayList6.get(i5)).a == b3.a) {
                                    b3.e = ((o0a) arrayList6.get(i5)).e;
                                    ((o0a) arrayList6.get(i5)).b = b3.b;
                                } else {
                                    i5++;
                                }
                            }
                        }
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList5.size()) {
                                arrayList5.add(b3);
                                if (b3.d()) {
                                    p0aVar.h++;
                                }
                            } else if (((o0a) arrayList5.get(i6)).a != b3.a) {
                                i6++;
                            }
                        }
                    }
                    p0aVar.f = true;
                    p0aVar.g = tL_messages_savedDialogs.dialogs.size();
                    p0aVar.l();
                    ul.r(n0aVar);
                    ul.f3(n0aVar, 450L);
                    p0aVar.b = false;
                } else if (tLObject4 instanceof TLRPC.TL_messages_savedDialogsSlice) {
                    p0aVar.e = true;
                    TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice = (TLRPC.TL_messages_savedDialogsSlice) tLObject4;
                    qh7.s1(i3).k4(tL_messages_savedDialogsSlice.users, false);
                    qh7.s1(i3).d4(tL_messages_savedDialogsSlice.chats, false);
                    gk7.a0(i3).o1(tL_messages_savedDialogsSlice.users, tL_messages_savedDialogsSlice.chats, true, true);
                    gk7.a0(i3).l1(tL_messages_savedDialogsSlice.messages, false, true, false, 0, false, 3, 0L);
                    for (int i7 = 0; i7 < tL_messages_savedDialogsSlice.dialogs.size(); i7++) {
                        o0a b4 = o0a.b(i3, tL_messages_savedDialogsSlice.dialogs.get(i7), tL_messages_savedDialogsSlice.messages);
                        int i8 = 0;
                        while (true) {
                            if (i8 < arrayList6.size()) {
                                if (((o0a) arrayList6.get(i8)).a == b4.a) {
                                    b4.e = ((o0a) arrayList6.get(i8)).e;
                                    ((o0a) arrayList6.get(i8)).b = b4.b;
                                } else {
                                    i8++;
                                }
                            }
                        }
                        int i9 = 0;
                        while (true) {
                            if (i9 >= arrayList5.size()) {
                                arrayList5.add(b4);
                                if (b4.d()) {
                                    p0aVar.h++;
                                }
                            } else if (((o0a) arrayList5.get(i9)).a != b4.a) {
                                i9++;
                            }
                        }
                    }
                    p0aVar.g = tL_messages_savedDialogsSlice.count;
                    ArrayList arrayList7 = p0aVar.j;
                    int i10 = 0;
                    for (int i11 = 0; i11 < arrayList7.size(); i11++) {
                        if (((o0a) arrayList7.get(i11)).b) {
                            i10++;
                        }
                    }
                    if (arrayList5.size() + i10 < p0aVar.g && tL_messages_savedDialogsSlice.dialogs.size() != 0) {
                        z2 = false;
                    }
                    p0aVar.f = z2;
                    p0aVar.l();
                    ul.r(n0aVar);
                    ul.f3(n0aVar, 450L);
                    p0aVar.b = false;
                } else if (tLObject4 instanceof TLRPC.TL_messages_savedDialogsNotModified) {
                    p0aVar.e = true;
                    arrayList5.addAll(arrayList4);
                    p0aVar.g = ((TLRPC.TL_messages_savedDialogsNotModified) tLObject4).count;
                    p0aVar.h = 0;
                    for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                        if (((o0a) arrayList4.get(i12)).d()) {
                            p0aVar.h++;
                        }
                    }
                    boolean z6 = p0aVar.f;
                    boolean z7 = arrayList5.size() >= p0aVar.g;
                    p0aVar.f = z7;
                    p0aVar.b = false;
                    if (z7 && !z6) {
                        p0aVar.l();
                    }
                } else if (tL_error3 != null) {
                    p0aVar.e = true;
                    if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error3.text)) {
                        p0aVar.b = true;
                    }
                }
                if (p0aVar.b != z5) {
                    qh7.s1(i3).a4.edit().putBoolean("savedMessagesUnsupported", p0aVar.b).apply();
                }
                p0aVar.d = false;
                return;
            case 14:
                j4a j4aVar = (j4a) this.b;
                xl3 xl3Var = (xl3) this.c;
                Activity activity2 = (Activity) this.d;
                sy5 sy5Var2 = (sy5) this.e;
                xl3Var.showDialog(new gi5(activity2, xl3Var.getResourceProvider(), new b4a(j4aVar, xl3Var, b2)));
                sy5Var2.v();
                return;
            case 15:
                j4a j4aVar2 = (j4a) this.b;
                xl3 xl3Var2 = (xl3) this.c;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.d;
                sy5 sy5Var3 = (sy5) this.e;
                byte[] bArr = tL_sponsoredPeer.random_id;
                nvb resourceProvider = xl3Var2.getResourceProvider();
                si9 si9Var = new si9(j4aVar2, tL_sponsoredPeer, (byte) 29);
                int i13 = oi9.r1;
                int currentAccount = xl3Var2.getCurrentAccount();
                Activity parentActivity = xl3Var2.getParentActivity();
                if (parentActivity != null) {
                    TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
                    tL_messages_reportSponsoredMessage.random_id = bArr;
                    tL_messages_reportSponsoredMessage.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new iu(parentActivity, resourceProvider, bArr, xl3Var2, si9Var, currentAccount));
                }
                sy5Var3.v();
                return;
            case 16:
                vea veaVar = (vea) this.b;
                hea heaVar = (hea) this.c;
                File file2 = (File) this.d;
                k97 k97Var = (k97) this.e;
                TLRPC.Document F0 = heaVar.m.F0();
                if (F0.thumbs.isEmpty() || (F0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap H2 = rr5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (H2 != null) {
                            F0.thumbs.clear();
                            F0.thumbs.add(rr5.V(H2, 90.0f, 90.0f, 55, heaVar.d != null));
                            H2.recycle();
                        }
                    } catch (Exception e3) {
                        F0.thumbs.clear();
                        if4.g(e3, true);
                    }
                }
                ul.e3(new rv7(veaVar, heaVar, file2, F0, k97Var, (byte) 23));
                return;
            case 17:
                vea veaVar2 = (vea) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                hea heaVar2 = (hea) this.e;
                String str6 = (String) this.d;
                if (tLObject5 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject5;
                    yw6 mediaDataController = veaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.J.k(stickerSet.id, tL_messages_stickerSet);
                        String str7 = tL_messages_stickerSet.set.short_name;
                        if (str7 != null) {
                            mediaDataController.O.put(str7.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) heaVar2.h;
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_documentAttributeSticker_layer55.stickerset = tL_inputStickerSetShortName;
                    tL_inputStickerSetShortName.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    z = false;
                }
                ArrayList arrayList8 = (ArrayList) veaVar2.a.remove(str6);
                if (arrayList8 == null || arrayList8.isEmpty()) {
                    return;
                }
                if (z) {
                    veaVar2.getMessagesStorage().t1(((hea) arrayList8.get(0)).m.k, null, null, false);
                }
                z4a secretChatHelper = veaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) heaVar2.d;
                k97 k97Var2 = heaVar2.m;
                secretChatHelper.j(decryptedMessage, k97Var2.k, heaVar2.n, null, null, k97Var2);
                return;
            case 18:
                jea jeaVar = (jea) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport = (TLRPC.TL_messages_initHistoryImport) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z8 = tLObject6 instanceof TLRPC.TL_messages_historyImport;
                mea meaVar = jeaVar.b;
                vea veaVar3 = meaVar.q;
                if (!z8) {
                    veaVar3.E.l(meaVar.j);
                    veaVar3.getNotificationCenter().k(yt7.x1, Long.valueOf(meaVar.j), tL_messages_initHistoryImport, tL_error4);
                    return;
                }
                meaVar.k = ((TLRPC.TL_messages_historyImport) tLObject6).id;
                ArrayList arrayList9 = meaVar.f;
                HashSet hashSet = meaVar.c;
                hashSet.remove(meaVar.a);
                veaVar3.getNotificationCenter().k(yt7.x1, Long.valueOf(meaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = meaVar.g;
                    tL_messages_startHistoryImport.import_id = meaVar.k;
                    veaVar3.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new lea(meaVar, tL_messages_startHistoryImport));
                }
                meaVar.n = SystemClock.elapsedRealtime();
                int size = arrayList9.size();
                for (int i14 = 0; i14 < size; i14++) {
                    veaVar3.getFileLoader().j0(false, 67108864, (String) arrayList9.get(i14), true);
                }
                return;
            case 19:
                pea peaVar = (pea) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = (TLRPC.TL_stickers_createStickerSet) this.d;
                TLObject tLObject7 = (TLObject) this.e;
                qea qeaVar = peaVar.b;
                vea veaVar4 = qeaVar.o;
                veaVar4.G.remove(qeaVar.e);
                if (tL_error5 == null) {
                    veaVar4.getNotificationCenter().k(yt7.y1, qeaVar.e);
                } else {
                    veaVar4.getNotificationCenter().k(yt7.y1, qeaVar.e, tL_stickers_createStickerSet, tL_error5);
                }
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    if (veaVar4.getNotificationCenter().a.indexOfKey(yt7.z1) >= 0) {
                        veaVar4.getNotificationCenter().k(yt7.z1, tLObject7);
                        return;
                    } else {
                        veaVar4.getMediaDataController().i2(null, tLObject7, 2, null, false, false);
                        return;
                    }
                }
                return;
            case 20:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                wd wdVar2 = (wd) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.e;
                sessionsActivity.getClass();
                try {
                    wdVar2.dismiss();
                } catch (Exception e4) {
                    if4.g(e4, true);
                }
                if (tL_error6 == null) {
                    sessionsActivity.d.remove(tL_webAuthorization);
                    sessionsActivity.r0();
                    cia ciaVar = sessionsActivity.a;
                    if (ciaVar != null) {
                        ciaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                wd wdVar3 = (wd) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.e;
                sessionsActivity2.getClass();
                try {
                    wdVar3.dismiss();
                } catch (Exception e5) {
                    if4.g(e5, true);
                }
                if (tL_error7 == null) {
                    sessionsActivity2.d.remove(tL_authorization);
                    sessionsActivity2.e.remove(tL_authorization);
                    sessionsActivity2.r0();
                    cia ciaVar2 = sessionsActivity2.a;
                    if (ciaVar2 != null) {
                        ciaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                bia biaVar = (bia) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.d;
                jb1 jb1Var = (jb1) this.e;
                biaVar.a = tLObject8;
                biaVar.b = tL_error8;
                jb1Var.run();
                return;
            case 23:
                ((yia) this.b).e0((TLRPC.TL_error) this.c, (TLObject) this.e, (String) this.d);
                return;
            case 24:
                TLObject tLObject9 = (TLObject) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                cv0 cv0Var = (cv0) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.e;
                if (!(tLObject9 instanceof TLRPC.TL_boolTrue)) {
                    if (zArr2[0]) {
                        return;
                    }
                    zArr2[0] = true;
                    cv0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                userFull.bot_can_manage_emoji_status = true;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                cv0Var.a(Boolean.TRUE, "allowed");
                return;
            case 25:
                qla qlaVar = (qla) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                yka ykaVar = (yka) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                atomicReference.set(null);
                ykaVar.didReceivedNotification(yt7.v5, qlaVar.a, Long.valueOf(-dialog.id));
                return;
            case 26:
                m2b m2bVar = (m2b) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.d;
                c61[] c61VarArr = (c61[]) this.e;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                TL_stars.StarGift m1 = m2bVar.m1();
                mz4.c(m2bVar.a).j(m1.gift_id, new lv0(m2bVar, m1, starGiftAttribute, c61VarArr, zArr3, (byte) 8));
                return;
            case 27:
                m2b m2bVar2 = (m2b) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.e;
                String str8 = (String) this.d;
                if (tLObject10 instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject10;
                    if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !m2bVar2.I && m2bVar2.W2 == nftitem && TextUtils.equals(m2bVar2.z2, str8)) {
                        qh7.s1(m2bVar2.a).k4(tL_payments_uniqueStarGift.users, false);
                        qh7.s1(m2bVar2.a).d4(tL_payments_uniqueStarGift.chats, false);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                        nftitem.gift = tL_starGiftUnique;
                        m2bVar2.h2(str8, tL_starGiftUnique, m2bVar2.x2);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                m2b m2bVar3 = (m2b) this.b;
                TLObject tLObject11 = (TLObject) this.c;
                et9 et9Var = (et9) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                if (!(tLObject11 instanceof TLRPC.TL_messages_chatFull)) {
                    z31 Z = m2bVar3.j().Z(tL_error9);
                    Z.u = true;
                    Z.j();
                    return;
                }
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject11;
                qh7.s1(m2bVar3.a).k4(tL_messages_chatFull.users, false);
                qh7.s1(m2bVar3.a).d4(tL_messages_chatFull.chats, false);
                qh7.s1(m2bVar3.a).c4(tL_messages_chatFull.full_chat);
                if (tL_messages_chatFull.full_chat.stargifts_available) {
                    et9Var.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m2bVar3.H0, m2bVar3.getContext());
                alertDialog$Builder.a.S = fg6.M0(2131750214, null);
                alertDialog$Builder.a.U = fg6.M0(2131750215, null);
                f10.u(null, 2131747506, alertDialog$Builder, null);
                return;
            default:
                m2b m2bVar4 = (m2b) this.b;
                k97 k97Var3 = (k97) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                m2bVar4.f3 = true;
                m2bVar4.g2(k97Var3, null);
                m2bVar4.u2(0, true, null);
                xm4 xm4Var = m2bVar4.R1;
                if (xm4Var != null) {
                    xm4Var.c(true);
                }
                x4b.v(m2bVar4.a, false).L();
                o4b D = x4b.v(m2bVar4.a, false).D(uic.h(m2bVar4.a).e(), false);
                if (D != null) {
                    D.m(arrayList10, starGift);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ iw8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ iw8(ut7 ut7Var, TLObject tLObject, Object obj, String str, byte b) {
        this.a = b;
        this.b = ut7Var;
        this.c = tLObject;
        this.e = obj;
        this.d = str;
    }
}
