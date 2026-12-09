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
import java.util.HashMap;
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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ nx8(String str, hlc hlcVar, e eVar, glc glcVar) {
        this.a = (byte) 7;
        this.d = str;
        this.b = hlcVar;
        this.c = eVar;
        this.e = glcVar;
    }

    private final void a() {
        h3b h3bVar = (h3b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.e;
        String str = (String) this.d;
        if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
            TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
            if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !h3bVar.I && h3bVar.X2 == nftitem && TextUtils.equals(h3bVar.z2, str)) {
                xi7.s1(h3bVar.a).k4(tL_payments_uniqueStarGift.users, false);
                xi7.s1(h3bVar.a).d4(tL_payments_uniqueStarGift.chats, false);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                nftitem.gift = tL_starGiftUnique;
                h3bVar.h2(str, tL_starGiftUnique, h3bVar.x2);
            }
        }
    }

    private final void b() {
        h3b h3bVar = (h3b) this.b;
        pa7 pa7Var = (pa7) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
        h3bVar.g3 = true;
        h3bVar.g2(pa7Var, null);
        h3bVar.v2(0, true, null);
        bn4 bn4Var = h3bVar.R1;
        if (bn4Var != null) {
            bn4Var.c(true);
        }
        s5b.v(h3bVar.a, false).L();
        j5b D = s5b.v(h3bVar.a, false).D(njc.h(h3bVar.a).e(), false);
        if (D != null) {
            D.m(arrayList, starGift);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:274:0x0757, code lost:
    
        if (r8 < 0.0d) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x08c5, code lost:
    
        if (r5 == null) goto L285;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Uri fromFile;
        int indexOf;
        double d;
        int a;
        byte b = 6;
        byte b2 = 3;
        String str = null;
        r5 = null;
        SQLiteCursor sQLiteCursor = null;
        str = null;
        char c = 1;
        r6 = true;
        boolean z = true;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                String[] strArr = (String[]) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                RectF rectF = ProfileActivity.s7;
                if (bm.F1(profileActivity.getParentActivity())) {
                    dcc.M0(profileActivity.getParentActivity(), profileActivity, strArr[0], str2, str3, new h32(profileActivity, b), null);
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
                    m41.b0(profileActivity2).g0(tL_error, false);
                }
                if (profileActivity2.r4 == iArr[0]) {
                    profileActivity2.r4 = 0;
                    return;
                }
                return;
            case 2:
                de deVar = (de) this.b;
                boolean[] zArr = (boolean[]) this.c;
                Activity activity = (Activity) this.d;
                File file = (File) this.e;
                RectF rectF3 = ProfileActivity.s7;
                try {
                    deVar.dismiss();
                } catch (Exception unused) {
                }
                if (!zArr[0]) {
                    if (activity != null) {
                        Toast.makeText(activity, kh6.M0(2131751063, null), 0).show();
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
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + kh6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        return;
                    }
                }
                return;
            case 3:
                iz8 iz8Var = (iz8) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                njc njcVar = (njc) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity3 = iz8Var.b;
                profileActivity3.o0.d1--;
                if (tLObject2 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    profileActivity3.getMessagesController().k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = profileActivity3.getMessagesController().X1(Long.valueOf(njcVar.n));
                    TLRPC.Photo photo2 = tL_photos_photo.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity3.o0.W0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (X1 != null) {
                            X1.photo.photo_id = tL_photos_photo.photo.id;
                            njcVar.v(X1);
                            njcVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                vz8 vz8Var = (vz8) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                ProfileActivity profileActivity4 = vz8Var.c.f;
                profileActivity4.G3(null);
                if (!(tLObject3 instanceof TL_fragment.TL_collectibleInfo)) {
                    m41.e0(tL_error2);
                    return;
                }
                TLObject X12 = profileActivity4.e1 != 0 ? profileActivity4.getMessagesController().X1(Long.valueOf(profileActivity4.e1)) : profileActivity4.getMessagesController().M0(Long.valueOf(profileActivity4.f1));
                if (profileActivity4.getParentActivity() != null) {
                    lu4.a(profileActivity4.getParentActivity(), 0, tL_username.username, X12, (TL_fragment.TL_collectibleInfo) tLObject3, profileActivity4.A0);
                    return;
                }
                return;
            case 5:
                final k29 k29Var = (k29) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                u25 u25Var = (u25) this.d;
                final View view = (View) this.e;
                goa goaVar = k29Var.a;
                if (savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    u25Var.i(savedStarGift, true, false);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = k29Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(k29Var.b).sendRequest(savestargift, null, 64);
                }
                boolean z2 = savedStarGift.pinned_to_top;
                final boolean z3 = !z2;
                if (k29Var.e.r(savedStarGift, z3, false)) {
                    new n29(k29Var.getContext(), goaVar.c, savedStarGift, nwb.b1(k29Var.c), new ykc() { // from class: e29
                        @Override // ykc
                        public final Object run() {
                            ((u25) view).d(z3, true);
                            k29 k29Var2 = k29.this;
                            k29Var2.f.z0(0);
                            return m41.b0(k29Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z2) {
                    lu2.u(null, 2131749820, m41.b0(goaVar.a), R.raw.ic_unpin, 36);
                } else {
                    m41.b0(goaVar.a).I(R.raw.ic_pin, kh6.M0(2131750027, null), kh6.M0(2131750028, null)).j();
                }
                ((u25) view).d(z3, true);
                k29Var.f.z0(0);
                return;
            case 6:
                dic dicVar = (dic) this.b;
                s79 s79Var = (s79) this.c;
                hlc hlcVar = (hlc) this.d;
                glc glcVar = (glc) this.e;
                if (s79.d(dicVar.getParentActivity())) {
                    s79Var.e();
                    qf8 qf8Var = new qf8(10, false, false, null);
                    qf8Var.J = (byte) 1;
                    qf8Var.K = false;
                    qf8Var.F = false;
                    qf8Var.Y = new xo3((Object) hlcVar, (Object) dicVar, (Object) glcVar, (byte) 26);
                    dicVar.presentFragment(qf8Var);
                    return;
                }
                return;
            case 7:
                String str4 = (String) this.d;
                hlc hlcVar2 = (hlc) this.b;
                e eVar = (e) this.c;
                glc glcVar2 = (glc) this.e;
                try {
                    Point e1 = bm.e1();
                    Bitmap H = vs5.H(str4, null, e1.x, e1.y, true);
                    if (H != null) {
                        str = s79.l(H, hlcVar2);
                        H.recycle();
                    }
                } catch (Throwable th) {
                    mf4.g(th, true);
                }
                bm.f3(new q79(eVar, str, glcVar2));
                return;
            case 8:
                i99 i99Var = (i99) this.b;
                ml7 ml7Var = (ml7) this.c;
                h99 h99Var = (h99) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        sQLiteCursor = ml7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(h99Var.a));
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
                    mf4.g(e2, true);
                    break;
                }
                sQLiteCursor.dispose();
                bm.f3(new nx8((Object) i99Var, (Object) arrayList2, (Object) h99Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 9));
                return;
            case 9:
                i99 i99Var2 = (i99) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                h99 h99Var2 = (h99) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages2 = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                int i2 = i99Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < h99Var2.a()) {
                    TLRPC.TL_messages_getQuickReplyMessages tL_messages_getQuickReplyMessages = new TLRPC.TL_messages_getQuickReplyMessages();
                    tL_messages_getQuickReplyMessages.shortcut_id = h99Var2.a;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_messages_getQuickReplyMessages, new ov8(i99Var2, arrayList3, tL_messages_sendQuickReplyMessages2, b));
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
                t86 t86Var = (t86) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str5 = (String) this.d;
                gi9 gi9Var = (gi9) this.e;
                if (t86Var != null && ((d96) t86Var).b.compareTo(s86.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str5, gi9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str5, new IllegalStateException("Lifecycle is not at least created when dispatching " + gi9Var));
                return;
            case 11:
                TLObject tLObject4 = (TLObject) this.b;
                HashMap hashMap = (HashMap) this.c;
                c05 c05Var = (c05) this.d;
                g05 g05Var = (g05) this.e;
                if (tLObject4 instanceof TL_stars.resaleStarGifts) {
                    ArrayList<TL_stars.StarGift> arrayList4 = ((TL_stars.resaleStarGifts) tLObject4).gifts;
                    int size = arrayList4.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            TL_stars.StarGift starGift = arrayList4.get(i4);
                            i4++;
                            TL_stars.StarGift starGift2 = starGift;
                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                ik resellAmount = tL_starGiftUnique.getResellAmount(jk.b);
                                d = !resellAmount.l() ? resellAmount.c() : jl9.t0(tL_starGiftUnique.getResellAmount(jk.a).a());
                                break;
                            }
                        }
                    }
                }
                d = -2.0d;
                hashMap.put(Long.valueOf(c05Var.a), Double.valueOf(d));
                long j = c05Var.a;
                wy0 wy0Var = g05Var.q1;
                ArrayList arrayList5 = g05Var.j1;
                ArrayList arrayList6 = g05Var.i1;
                int size2 = arrayList6.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList6.get(i5);
                        i5++;
                        c05 c05Var2 = (c05) obj;
                        if (c05Var2.a == j) {
                            c05Var2.h = d;
                        }
                    }
                }
                if (g05Var.B0() && g05Var.v1 != 0) {
                    ArrayList arrayList7 = new ArrayList(arrayList5.size());
                    int size3 = arrayList5.size();
                    int i6 = 0;
                    while (i6 < size3) {
                        Object obj2 = arrayList5.get(i6);
                        i6++;
                        arrayList7.add(Long.valueOf(((c05) obj2).a));
                    }
                    g05Var.A0();
                    if (arrayList7.isEmpty() != arrayList5.isEmpty()) {
                        wy0Var.f();
                    } else {
                        x58.a(new d72(g05Var, arrayList7, b2), true).b(new cv4(g05Var));
                    }
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    if (((c05) arrayList5.get(i7)).a == j) {
                        wy0Var.h(i7 + 1, g05.M1);
                        return;
                    }
                }
                return;
            case 12:
                vv9 vv9Var = (vv9) this.b;
                yw9 yw9Var = (yw9) this.c;
                yw9 yw9Var2 = (yw9) this.d;
                Handler handler = (Handler) this.e;
                if (vv9Var.r0 && vv9Var.W == 0 && vv9Var.T) {
                    vv9Var.N.f(vv9Var.L, vv9Var.D, false);
                    vv9Var.U = false;
                    vv9Var.V = false;
                    vv9Var.c0 = 0.0f;
                    vv9Var.W = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    vv9Var.X = elapsedRealtimeNanos;
                    vv9Var.Y = elapsedRealtimeNanos;
                    vv9Var.d0 = yw9Var;
                    vv9Var.e0 = yw9Var2;
                    String[] strArr2 = kx9.a;
                    synchronized (kx9.class) {
                        kx9.b();
                        if (yw9Var == yw9Var2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = kx9.a(yw9Var == yw9.b ? 0 : 1);
                    }
                    vv9Var.b0 = a;
                    vv9Var.Z = ((Math.max(dv7.n3, Math.min(dv7.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    vv9Var.a0 = (r4 - r5) * 1000000;
                    vv9Var.i.b("synthetic camera switch started: from=" + yw9Var + ", to=" + yw9Var2 + ", expectedWaitMs=" + vv9Var.b0 + ", targetBlurRadiusPx=" + (((vv9Var.N.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((vv9Var.Z + vv9Var.a0) / 1000000));
                    vv9Var.Q = -1L;
                    handler.removeCallbacks(vv9Var.y0);
                    handler.post(vv9Var.y0);
                    return;
                }
                return;
            case 13:
                k1a k1aVar = (k1a) this.b;
                i1a i1aVar = k1aVar.n;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                ArrayList arrayList9 = k1aVar.i;
                ArrayList arrayList10 = k1aVar.c;
                int i8 = k1aVar.a;
                boolean z4 = k1aVar.b;
                if (tLObject5 instanceof TLRPC.TL_messages_savedDialogs) {
                    k1aVar.e = true;
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject5;
                    xi7.s1(i8).k4(tL_messages_savedDialogs.users, false);
                    xi7.s1(i8).d4(tL_messages_savedDialogs.chats, false);
                    ml7.a0(i8).o1(tL_messages_savedDialogs.users, tL_messages_savedDialogs.chats, true, true);
                    ml7.a0(i8).l1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 3, 0L);
                    for (int i9 = 0; i9 < tL_messages_savedDialogs.dialogs.size(); i9++) {
                        j1a b3 = j1a.b(i8, tL_messages_savedDialogs.dialogs.get(i9), tL_messages_savedDialogs.messages);
                        int i10 = 0;
                        while (true) {
                            if (i10 < arrayList10.size()) {
                                if (((j1a) arrayList10.get(i10)).a == b3.a) {
                                    b3.e = ((j1a) arrayList10.get(i10)).e;
                                    ((j1a) arrayList10.get(i10)).b = b3.b;
                                } else {
                                    i10++;
                                }
                            }
                        }
                        int i11 = 0;
                        while (true) {
                            if (i11 >= arrayList9.size()) {
                                arrayList9.add(b3);
                                if (b3.d()) {
                                    k1aVar.h++;
                                }
                            } else if (((j1a) arrayList9.get(i11)).a != b3.a) {
                                i11++;
                            }
                        }
                    }
                    k1aVar.f = true;
                    k1aVar.g = tL_messages_savedDialogs.dialogs.size();
                    k1aVar.l();
                    bm.r(i1aVar);
                    bm.g3(i1aVar, 450L);
                    k1aVar.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsSlice) {
                    k1aVar.e = true;
                    TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice = (TLRPC.TL_messages_savedDialogsSlice) tLObject5;
                    xi7.s1(i8).k4(tL_messages_savedDialogsSlice.users, false);
                    xi7.s1(i8).d4(tL_messages_savedDialogsSlice.chats, false);
                    ml7.a0(i8).o1(tL_messages_savedDialogsSlice.users, tL_messages_savedDialogsSlice.chats, true, true);
                    ml7.a0(i8).l1(tL_messages_savedDialogsSlice.messages, false, true, false, 0, false, 3, 0L);
                    for (int i12 = 0; i12 < tL_messages_savedDialogsSlice.dialogs.size(); i12++) {
                        j1a b4 = j1a.b(i8, tL_messages_savedDialogsSlice.dialogs.get(i12), tL_messages_savedDialogsSlice.messages);
                        int i13 = 0;
                        while (true) {
                            if (i13 < arrayList10.size()) {
                                if (((j1a) arrayList10.get(i13)).a == b4.a) {
                                    b4.e = ((j1a) arrayList10.get(i13)).e;
                                    ((j1a) arrayList10.get(i13)).b = b4.b;
                                } else {
                                    i13++;
                                }
                            }
                        }
                        int i14 = 0;
                        while (true) {
                            if (i14 >= arrayList9.size()) {
                                arrayList9.add(b4);
                                if (b4.d()) {
                                    k1aVar.h++;
                                }
                            } else if (((j1a) arrayList9.get(i14)).a != b4.a) {
                                i14++;
                            }
                        }
                    }
                    k1aVar.g = tL_messages_savedDialogsSlice.count;
                    ArrayList arrayList11 = k1aVar.j;
                    int i15 = 0;
                    for (int i16 = 0; i16 < arrayList11.size(); i16++) {
                        if (((j1a) arrayList11.get(i16)).b) {
                            i15++;
                        }
                    }
                    if (arrayList9.size() + i15 < k1aVar.g && tL_messages_savedDialogsSlice.dialogs.size() != 0) {
                        z = false;
                    }
                    k1aVar.f = z;
                    k1aVar.l();
                    bm.r(i1aVar);
                    bm.g3(i1aVar, 450L);
                    k1aVar.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsNotModified) {
                    k1aVar.e = true;
                    arrayList9.addAll(arrayList8);
                    k1aVar.g = ((TLRPC.TL_messages_savedDialogsNotModified) tLObject5).count;
                    k1aVar.h = 0;
                    for (int i17 = 0; i17 < arrayList8.size(); i17++) {
                        if (((j1a) arrayList8.get(i17)).d()) {
                            k1aVar.h++;
                        }
                    }
                    boolean z5 = k1aVar.f;
                    boolean z6 = arrayList9.size() >= k1aVar.g;
                    k1aVar.f = z6;
                    k1aVar.b = false;
                    if (z6 && !z5) {
                        k1aVar.l();
                    }
                } else if (tL_error3 != null) {
                    k1aVar.e = true;
                    if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error3.text)) {
                        k1aVar.b = true;
                    }
                }
                if (k1aVar.b != z4) {
                    xi7.s1(i8).a4.edit().putBoolean("savedMessagesUnsupported", k1aVar.b).apply();
                }
                k1aVar.d = false;
                return;
            case 14:
                d5a d5aVar = (d5a) this.b;
                bm3 bm3Var = (bm3) this.c;
                Activity activity2 = (Activity) this.d;
                wz5 wz5Var = (wz5) this.e;
                bm3Var.showDialog(new kj5(activity2, bm3Var.getResourceProvider(), new wx9((Object) d5aVar, (Object) bm3Var, (byte) 8)));
                wz5Var.v();
                return;
            case 15:
                d5a d5aVar2 = (d5a) this.b;
                bm3 bm3Var2 = (bm3) this.c;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.d;
                wz5 wz5Var2 = (wz5) this.e;
                byte[] bArr = tL_sponsoredPeer.random_id;
                iwb resourceProvider = bm3Var2.getResourceProvider();
                wx9 wx9Var = new wx9((Object) d5aVar2, (Object) tL_sponsoredPeer, (byte) 7);
                int i18 = tj9.r1;
                int currentAccount = bm3Var2.getCurrentAccount();
                Activity parentActivity = bm3Var2.getParentActivity();
                if (parentActivity != null) {
                    TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
                    tL_messages_reportSponsoredMessage.random_id = bArr;
                    tL_messages_reportSponsoredMessage.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new nu(parentActivity, resourceProvider, bArr, bm3Var2, wx9Var, currentAccount));
                }
                wz5Var2.v();
                return;
            case 16:
                qfa qfaVar = (qfa) this.b;
                cfa cfaVar = (cfa) this.c;
                File file2 = (File) this.d;
                pa7 pa7Var = (pa7) this.e;
                TLRPC.Document F0 = cfaVar.m.F0();
                if (F0.thumbs.isEmpty() || (F0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap H2 = vs5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (H2 != null) {
                            F0.thumbs.clear();
                            F0.thumbs.add(vs5.V(H2, 90.0f, 90.0f, 55, cfaVar.d != null));
                            H2.recycle();
                        }
                    } catch (Exception e3) {
                        F0.thumbs.clear();
                        mf4.g(e3, true);
                    }
                }
                bm.f3(new ww7(qfaVar, cfaVar, file2, F0, pa7Var, (byte) 25));
                return;
            case 17:
                qfa qfaVar2 = (qfa) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                cfa cfaVar2 = (cfa) this.e;
                String str6 = (String) this.d;
                if (tLObject6 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    dy6 mediaDataController = qfaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.J.k(stickerSet.id, tL_messages_stickerSet);
                        String str7 = tL_messages_stickerSet.set.short_name;
                        if (str7 != null) {
                            mediaDataController.O.put(str7.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) cfaVar2.h;
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_documentAttributeSticker_layer55.stickerset = tL_inputStickerSetShortName;
                    tL_inputStickerSetShortName.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    c = 0;
                }
                ArrayList arrayList12 = (ArrayList) qfaVar2.a.remove(str6);
                if (arrayList12 == null || arrayList12.isEmpty()) {
                    return;
                }
                if (c != 0) {
                    qfaVar2.getMessagesStorage().t1(((cfa) arrayList12.get(0)).m.k, null, null, false);
                }
                t5a secretChatHelper = qfaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) cfaVar2.d;
                pa7 pa7Var2 = cfaVar2.m;
                secretChatHelper.j(decryptedMessage, pa7Var2.k, cfaVar2.n, null, null, pa7Var2);
                return;
            case 18:
                efa efaVar = (efa) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport = (TLRPC.TL_messages_initHistoryImport) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z7 = tLObject7 instanceof TLRPC.TL_messages_historyImport;
                hfa hfaVar = efaVar.b;
                qfa qfaVar3 = hfaVar.q;
                if (!z7) {
                    qfaVar3.E.l(hfaVar.j);
                    qfaVar3.getNotificationCenter().k(dv7.x1, Long.valueOf(hfaVar.j), tL_messages_initHistoryImport, tL_error4);
                    return;
                }
                hfaVar.k = ((TLRPC.TL_messages_historyImport) tLObject7).id;
                ArrayList arrayList13 = hfaVar.f;
                HashSet hashSet = hfaVar.c;
                hashSet.remove(hfaVar.a);
                qfaVar3.getNotificationCenter().k(dv7.x1, Long.valueOf(hfaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = hfaVar.g;
                    tL_messages_startHistoryImport.import_id = hfaVar.k;
                    qfaVar3.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new gfa(hfaVar, tL_messages_startHistoryImport));
                }
                hfaVar.n = SystemClock.elapsedRealtime();
                int size4 = arrayList13.size();
                for (int i19 = 0; i19 < size4; i19++) {
                    qfaVar3.getFileLoader().j0(false, 67108864, (String) arrayList13.get(i19), true);
                }
                return;
            case 19:
                kfa kfaVar = (kfa) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = (TLRPC.TL_stickers_createStickerSet) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                lfa lfaVar = kfaVar.b;
                qfa qfaVar4 = lfaVar.o;
                qfaVar4.G.remove(lfaVar.e);
                if (tL_error5 == null) {
                    qfaVar4.getNotificationCenter().k(dv7.y1, lfaVar.e);
                } else {
                    qfaVar4.getNotificationCenter().k(dv7.y1, lfaVar.e, tL_stickers_createStickerSet, tL_error5);
                }
                if (tLObject8 instanceof TLRPC.TL_messages_stickerSet) {
                    if (qfaVar4.getNotificationCenter().a.indexOfKey(dv7.z1) >= 0) {
                        qfaVar4.getNotificationCenter().k(dv7.z1, tLObject8);
                        return;
                    } else {
                        qfaVar4.getMediaDataController().i2(null, tLObject8, 2, null, false, false);
                        return;
                    }
                }
                return;
            case 20:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                de deVar2 = (de) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.e;
                sessionsActivity.getClass();
                try {
                    deVar2.dismiss();
                } catch (Exception e4) {
                    mf4.g(e4, true);
                }
                if (tL_error6 == null) {
                    sessionsActivity.d.remove(tL_webAuthorization);
                    sessionsActivity.r0();
                    xia xiaVar = sessionsActivity.a;
                    if (xiaVar != null) {
                        xiaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                de deVar3 = (de) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.e;
                sessionsActivity2.getClass();
                try {
                    deVar3.dismiss();
                } catch (Exception e5) {
                    mf4.g(e5, true);
                }
                if (tL_error7 == null) {
                    sessionsActivity2.d.remove(tL_authorization);
                    sessionsActivity2.e.remove(tL_authorization);
                    sessionsActivity2.r0();
                    xia xiaVar2 = sessionsActivity2.a;
                    if (xiaVar2 != null) {
                        xiaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                wia wiaVar = (wia) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.d;
                ob1 ob1Var = (ob1) this.e;
                wiaVar.a = tLObject9;
                wiaVar.b = tL_error8;
                ob1Var.run();
                return;
            case 23:
                ((tja) this.b).e0((TLRPC.TL_error) this.c, (TLObject) this.e, (String) this.d);
                return;
            case 24:
                TLObject tLObject10 = (TLObject) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                hv0 hv0Var = (hv0) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.e;
                if (!(tLObject10 instanceof TLRPC.TL_boolTrue)) {
                    if (zArr2[0]) {
                        return;
                    }
                    zArr2[0] = true;
                    hv0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                userFull.bot_can_manage_emoji_status = true;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                hv0Var.a(Boolean.TRUE, "allowed");
                return;
            case 25:
                nma nmaVar = (nma) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                ula ulaVar = (ula) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                atomicReference.set(null);
                ulaVar.didReceivedNotification(dv7.v5, nmaVar.a, Long.valueOf(-dialog.id));
                return;
            case 26:
                h3b h3bVar = (h3b) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.d;
                h61[] h61VarArr = (h61[]) this.e;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                TL_stars.StarGift m1 = h3bVar.m1();
                qz4.c(h3bVar.a).j(m1.gift_id, new qv0(h3bVar, m1, starGiftAttribute, h61VarArr, zArr3, (byte) 8));
                return;
            case 27:
                a();
                return;
            case 28:
                b();
                return;
            default:
                h3b h3bVar2 = (h3b) this.b;
                TLObject tLObject11 = (TLObject) this.c;
                zt9 zt9Var = (zt9) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                if (!(tLObject11 instanceof TLRPC.TL_messages_chatFull)) {
                    e41 Z = h3bVar2.j().Z(tL_error9);
                    Z.u = true;
                    Z.j();
                    return;
                }
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject11;
                xi7.s1(h3bVar2.a).k4(tL_messages_chatFull.users, false);
                xi7.s1(h3bVar2.a).d4(tL_messages_chatFull.chats, false);
                xi7.s1(h3bVar2.a).c4(tL_messages_chatFull.full_chat);
                if (tL_messages_chatFull.full_chat.stargifts_available) {
                    zt9Var.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h3bVar2.H0, h3bVar2.getContext());
                alertDialog$Builder.a.S = kh6.M0(2131750214, null);
                alertDialog$Builder.a.U = kh6.M0(2131750215, null);
                k10.u(null, 2131747497, alertDialog$Builder, null);
                return;
        }
    }

    public /* synthetic */ nx8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ nx8(zu7 zu7Var, TLObject tLObject, Object obj, String str, byte b) {
        this.a = b;
        this.b = zu7Var;
        this.c = tLObject;
        this.e = obj;
        this.d = str;
    }
}
