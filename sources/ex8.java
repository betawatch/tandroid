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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ex8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ex8(String str, ykc ykcVar, e eVar, xkc xkcVar) {
        this.a = (byte) 7;
        this.d = str;
        this.b = ykcVar;
        this.c = eVar;
        this.e = xkcVar;
    }

    private final void a() {
        d3b d3bVar = (d3b) this.b;
        TLObject tLObject = (TLObject) this.c;
        ep9 ep9Var = (ep9) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (!(tLObject instanceof TLRPC.TL_messages_chatFull)) {
            e41 Z = d3bVar.j().Z(tL_error);
            Z.u = true;
            Z.j();
            return;
        }
        TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject;
        li7.s1(d3bVar.a).k4(tL_messages_chatFull.users, false);
        li7.s1(d3bVar.a).d4(tL_messages_chatFull.chats, false);
        li7.s1(d3bVar.a).c4(tL_messages_chatFull.full_chat);
        if (tL_messages_chatFull.full_chat.stargifts_available) {
            ep9Var.run();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d3bVar.H0, d3bVar.getContext());
        String M0 = jh6.M0(2131750215, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131750216, null);
        j10.u(null, 2131747489, alertDialog$Builder, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:287:0x076b, code lost:
    
        if (r4 < 0.0d) goto L242;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x0899, code lost:
    
        if (r5 == null) goto L288;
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
        byte b = 7;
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
                if (am.F1(profileActivity.getParentActivity())) {
                    xbc.M0(profileActivity.getParentActivity(), profileActivity, strArr[0], str2, str3, new d32(profileActivity, b), null);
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
                ce ceVar = (ce) this.b;
                boolean[] zArr = (boolean[]) this.c;
                Activity activity = (Activity) this.d;
                File file = (File) this.e;
                RectF rectF3 = ProfileActivity.s7;
                try {
                    ceVar.dismiss();
                } catch (Exception unused) {
                }
                if (!zArr[0]) {
                    if (activity != null) {
                        Toast.makeText(activity, jh6.M0(2131751064, null), 0).show();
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
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + jh6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        return;
                    }
                }
                return;
            case 3:
                zy8 zy8Var = (zy8) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                djc djcVar = (djc) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity3 = zy8Var.b;
                profileActivity3.o0.d1--;
                if (tLObject2 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    profileActivity3.getMessagesController().k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = profileActivity3.getMessagesController().X1(Long.valueOf(djcVar.n));
                    TLRPC.Photo photo2 = tL_photos_photo.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity3.o0.W0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (X1 != null) {
                            X1.photo.photo_id = tL_photos_photo.photo.id;
                            djcVar.v(X1);
                            djcVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                mz8 mz8Var = (mz8) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                ProfileActivity profileActivity4 = mz8Var.c.f;
                profileActivity4.H3(null);
                if (!(tLObject3 instanceof TL_fragment.TL_collectibleInfo)) {
                    m41.e0(tL_error2);
                    return;
                }
                TLObject X12 = profileActivity4.e1 != 0 ? profileActivity4.getMessagesController().X1(Long.valueOf(profileActivity4.e1)) : profileActivity4.getMessagesController().M0(Long.valueOf(profileActivity4.f1));
                if (profileActivity4.getParentActivity() != null) {
                    ju4.a(profileActivity4.getParentActivity(), 0, tL_username.username, X12, (TL_fragment.TL_collectibleInfo) tLObject3, profileActivity4.A0);
                    return;
                }
                return;
            case 5:
                final z19 z19Var = (z19) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                u25 u25Var = (u25) this.d;
                final View view = (View) this.e;
                aoa aoaVar = z19Var.a;
                if (savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    u25Var.i(savedStarGift, true, false);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = z19Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(z19Var.b).sendRequest(savestargift, null, 64);
                }
                boolean z2 = savedStarGift.pinned_to_top;
                final boolean z3 = !z2;
                if (z19Var.e.r(savedStarGift, z3, false)) {
                    new c29(z19Var.getContext(), aoaVar.c, savedStarGift, jwb.b1(z19Var.c), new pkc() { // from class: t19
                        @Override // pkc
                        public final Object run() {
                            ((u25) view).d(z3, true);
                            z19 z19Var2 = z19.this;
                            z19Var2.f.z0(0);
                            return m41.b0(z19Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z2) {
                    ku2.u(null, 2131749821, m41.b0(aoaVar.a), R.raw.ic_unpin, 36);
                } else {
                    m41.b0(aoaVar.a).I(R.raw.ic_pin, jh6.M0(2131750028, null), jh6.M0(2131750029, null)).j();
                }
                ((u25) view).d(z3, true);
                z19Var.f.z0(0);
                return;
            case 6:
                thc thcVar = (thc) this.b;
                i79 i79Var = (i79) this.c;
                ykc ykcVar = (ykc) this.d;
                xkc xkcVar = (xkc) this.e;
                if (i79.d(thcVar.getParentActivity())) {
                    i79Var.e();
                    hf8 hf8Var = new hf8(10, false, false, null);
                    hf8Var.J = (byte) 1;
                    hf8Var.K = false;
                    hf8Var.F = false;
                    hf8Var.Y = new wo3((Object) ykcVar, (Object) thcVar, (Object) xkcVar, (byte) 26);
                    thcVar.presentFragment(hf8Var);
                    return;
                }
                return;
            case 7:
                String str4 = (String) this.d;
                ykc ykcVar2 = (ykc) this.b;
                e eVar = (e) this.c;
                xkc xkcVar2 = (xkc) this.e;
                try {
                    Point e1 = am.e1();
                    Bitmap H = us5.H(str4, null, e1.x, e1.y, true);
                    if (H != null) {
                        str = i79.l(H, ykcVar2);
                        H.recycle();
                    }
                } catch (Throwable th) {
                    lf4.g(th, true);
                }
                am.f3(new g79(eVar, str, xkcVar2));
                return;
            case 8:
                z89 z89Var = (z89) this.b;
                zk7 zk7Var = (zk7) this.c;
                y89 y89Var = (y89) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        sQLiteCursor = zk7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(y89Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(0)));
                        }
                    } catch (Exception e2) {
                        lf4.g(e2, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    am.f3(new ex8((Object) z89Var, (Object) arrayList2, (Object) y89Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 9));
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th2;
                }
            case 9:
                z89 z89Var2 = (z89) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                y89 y89Var2 = (y89) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages2 = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                int i2 = z89Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < y89Var2.a()) {
                    TLRPC.TL_messages_getQuickReplyMessages tL_messages_getQuickReplyMessages = new TLRPC.TL_messages_getQuickReplyMessages();
                    tL_messages_getQuickReplyMessages.shortcut_id = y89Var2.a;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_messages_getQuickReplyMessages, new fv8(z89Var2, arrayList3, tL_messages_sendQuickReplyMessages2, (byte) 6));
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
                r86 r86Var = (r86) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str5 = (String) this.d;
                xh9 xh9Var = (xh9) this.e;
                if (r86Var != null && ((b96) r86Var).b.compareTo(q86.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str5, xh9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str5, new IllegalStateException("Lifecycle is not at least created when dispatching " + xh9Var));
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
                                hk resellAmount = tL_starGiftUnique.getResellAmount(ik.b);
                                d = !resellAmount.l() ? resellAmount.c() : bl9.z0(tL_starGiftUnique.getResellAmount(ik.a).a());
                                break;
                            }
                        }
                    }
                }
                d = -2.0d;
                hashMap.put(Long.valueOf(c05Var.a), Double.valueOf(d));
                long j = c05Var.a;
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
                if (g05Var.B0() && g05Var.w1 != 0) {
                    g05Var.F0();
                }
                for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                    if (((c05) arrayList5.get(i6)).a == j) {
                        g05Var.r1.h(i6 + 1, g05.N1);
                        return;
                    }
                }
                return;
            case 12:
                lv9 lv9Var = (lv9) this.b;
                pw9 pw9Var = (pw9) this.c;
                pw9 pw9Var2 = (pw9) this.d;
                Handler handler = (Handler) this.e;
                if (lv9Var.r0 && lv9Var.W == 0 && lv9Var.T) {
                    lv9Var.N.f(lv9Var.L, lv9Var.D, false);
                    lv9Var.U = false;
                    lv9Var.V = false;
                    lv9Var.c0 = 0.0f;
                    lv9Var.W = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    lv9Var.X = elapsedRealtimeNanos;
                    lv9Var.Y = elapsedRealtimeNanos;
                    lv9Var.d0 = pw9Var;
                    lv9Var.e0 = pw9Var2;
                    String[] strArr2 = bx9.a;
                    synchronized (bx9.class) {
                        bx9.b();
                        if (pw9Var == pw9Var2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = bx9.a(pw9Var == pw9.b ? 0 : 1);
                    }
                    lv9Var.b0 = a;
                    lv9Var.Z = ((Math.max(ru7.n3, Math.min(ru7.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    lv9Var.a0 = (r4 - r5) * 1000000;
                    lv9Var.i.b("synthetic camera switch started: from=" + pw9Var + ", to=" + pw9Var2 + ", expectedWaitMs=" + lv9Var.b0 + ", targetBlurRadiusPx=" + (((lv9Var.N.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((lv9Var.Z + lv9Var.a0) / 1000000));
                    lv9Var.Q = -1L;
                    handler.removeCallbacks(lv9Var.y0);
                    handler.post(lv9Var.y0);
                    return;
                }
                return;
            case 13:
                b1a b1aVar = (b1a) this.b;
                z0a z0aVar = b1aVar.n;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                ArrayList arrayList8 = b1aVar.i;
                ArrayList arrayList9 = b1aVar.c;
                int i7 = b1aVar.a;
                boolean z4 = b1aVar.b;
                if (tLObject5 instanceof TLRPC.TL_messages_savedDialogs) {
                    b1aVar.e = true;
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject5;
                    li7.s1(i7).k4(tL_messages_savedDialogs.users, false);
                    li7.s1(i7).d4(tL_messages_savedDialogs.chats, false);
                    zk7.a0(i7).o1(tL_messages_savedDialogs.users, tL_messages_savedDialogs.chats, true, true);
                    zk7.a0(i7).l1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 3, 0L);
                    for (int i8 = 0; i8 < tL_messages_savedDialogs.dialogs.size(); i8++) {
                        a1a b2 = a1a.b(i7, tL_messages_savedDialogs.dialogs.get(i8), tL_messages_savedDialogs.messages);
                        int i9 = 0;
                        while (true) {
                            if (i9 < arrayList9.size()) {
                                if (((a1a) arrayList9.get(i9)).a == b2.a) {
                                    b2.e = ((a1a) arrayList9.get(i9)).e;
                                    ((a1a) arrayList9.get(i9)).b = b2.b;
                                } else {
                                    i9++;
                                }
                            }
                        }
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList8.size()) {
                                arrayList8.add(b2);
                                if (b2.d()) {
                                    b1aVar.h++;
                                }
                            } else if (((a1a) arrayList8.get(i10)).a != b2.a) {
                                i10++;
                            }
                        }
                    }
                    b1aVar.f = true;
                    b1aVar.g = tL_messages_savedDialogs.dialogs.size();
                    b1aVar.l();
                    am.r(z0aVar);
                    am.g3(z0aVar, 450L);
                    b1aVar.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsSlice) {
                    b1aVar.e = true;
                    TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice = (TLRPC.TL_messages_savedDialogsSlice) tLObject5;
                    li7.s1(i7).k4(tL_messages_savedDialogsSlice.users, false);
                    li7.s1(i7).d4(tL_messages_savedDialogsSlice.chats, false);
                    zk7.a0(i7).o1(tL_messages_savedDialogsSlice.users, tL_messages_savedDialogsSlice.chats, true, true);
                    zk7.a0(i7).l1(tL_messages_savedDialogsSlice.messages, false, true, false, 0, false, 3, 0L);
                    for (int i11 = 0; i11 < tL_messages_savedDialogsSlice.dialogs.size(); i11++) {
                        a1a b3 = a1a.b(i7, tL_messages_savedDialogsSlice.dialogs.get(i11), tL_messages_savedDialogsSlice.messages);
                        int i12 = 0;
                        while (true) {
                            if (i12 < arrayList9.size()) {
                                if (((a1a) arrayList9.get(i12)).a == b3.a) {
                                    b3.e = ((a1a) arrayList9.get(i12)).e;
                                    ((a1a) arrayList9.get(i12)).b = b3.b;
                                } else {
                                    i12++;
                                }
                            }
                        }
                        int i13 = 0;
                        while (true) {
                            if (i13 >= arrayList8.size()) {
                                arrayList8.add(b3);
                                if (b3.d()) {
                                    b1aVar.h++;
                                }
                            } else if (((a1a) arrayList8.get(i13)).a != b3.a) {
                                i13++;
                            }
                        }
                    }
                    b1aVar.g = tL_messages_savedDialogsSlice.count;
                    ArrayList arrayList10 = b1aVar.j;
                    int i14 = 0;
                    for (int i15 = 0; i15 < arrayList10.size(); i15++) {
                        if (((a1a) arrayList10.get(i15)).b) {
                            i14++;
                        }
                    }
                    if (arrayList8.size() + i14 < b1aVar.g && tL_messages_savedDialogsSlice.dialogs.size() != 0) {
                        z = false;
                    }
                    b1aVar.f = z;
                    b1aVar.l();
                    am.r(z0aVar);
                    am.g3(z0aVar, 450L);
                    b1aVar.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsNotModified) {
                    b1aVar.e = true;
                    arrayList8.addAll(arrayList7);
                    b1aVar.g = ((TLRPC.TL_messages_savedDialogsNotModified) tLObject5).count;
                    b1aVar.h = 0;
                    for (int i16 = 0; i16 < arrayList7.size(); i16++) {
                        if (((a1a) arrayList7.get(i16)).d()) {
                            b1aVar.h++;
                        }
                    }
                    boolean z5 = b1aVar.f;
                    boolean z6 = arrayList8.size() >= b1aVar.g;
                    b1aVar.f = z6;
                    b1aVar.b = false;
                    if (z6 && !z5) {
                        b1aVar.l();
                    }
                } else if (tL_error3 != null) {
                    b1aVar.e = true;
                    if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error3.text)) {
                        b1aVar.b = true;
                    }
                }
                if (b1aVar.b != z4) {
                    li7.s1(i7).a4.edit().putBoolean("savedMessagesUnsupported", b1aVar.b).apply();
                }
                b1aVar.d = false;
                return;
            case 14:
                v4a v4aVar = (v4a) this.b;
                am3 am3Var = (am3) this.c;
                Activity activity2 = (Activity) this.d;
                uz5 uz5Var = (uz5) this.e;
                am3Var.showDialog(new jj5(activity2, am3Var.getResourceProvider(), new nx9((Object) v4aVar, (Object) am3Var, (byte) 8)));
                uz5Var.v();
                return;
            case 15:
                v4a v4aVar2 = (v4a) this.b;
                am3 am3Var2 = (am3) this.c;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.d;
                uz5 uz5Var2 = (uz5) this.e;
                byte[] bArr = tL_sponsoredPeer.random_id;
                ewb resourceProvider = am3Var2.getResourceProvider();
                nx9 nx9Var = new nx9(v4aVar2, tL_sponsoredPeer, b);
                int i17 = kj9.r1;
                int currentAccount = am3Var2.getCurrentAccount();
                Activity parentActivity = am3Var2.getParentActivity();
                if (parentActivity != null) {
                    TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
                    tL_messages_reportSponsoredMessage.random_id = bArr;
                    tL_messages_reportSponsoredMessage.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new nu(parentActivity, resourceProvider, bArr, am3Var2, nx9Var, currentAccount));
                }
                uz5Var2.v();
                return;
            case 16:
                ifa ifaVar = (ifa) this.b;
                uea ueaVar = (uea) this.c;
                File file2 = (File) this.d;
                ca7 ca7Var = (ca7) this.e;
                TLRPC.Document F0 = ueaVar.m.F0();
                if (F0.thumbs.isEmpty() || (F0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap H2 = us5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (H2 != null) {
                            F0.thumbs.clear();
                            F0.thumbs.add(us5.V(H2, 90.0f, 90.0f, 55, ueaVar.d != null));
                            H2.recycle();
                        }
                    } catch (Exception e3) {
                        F0.thumbs.clear();
                        lf4.g(e3, true);
                    }
                }
                am.f3(new w78((Object) ifaVar, (Object) ueaVar, (Object) file2, (Object) F0, (Object) ca7Var, (byte) 23));
                return;
            case 17:
                ifa ifaVar2 = (ifa) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                uea ueaVar2 = (uea) this.e;
                String str6 = (String) this.d;
                if (tLObject6 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    rx6 mediaDataController = ifaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.J.k(stickerSet.id, tL_messages_stickerSet);
                        String str7 = tL_messages_stickerSet.set.short_name;
                        if (str7 != null) {
                            mediaDataController.O.put(str7.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) ueaVar2.h;
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_documentAttributeSticker_layer55.stickerset = tL_inputStickerSetShortName;
                    tL_inputStickerSetShortName.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    c = 0;
                }
                ArrayList arrayList11 = (ArrayList) ifaVar2.a.remove(str6);
                if (arrayList11 == null || arrayList11.isEmpty()) {
                    return;
                }
                if (c != 0) {
                    ifaVar2.getMessagesStorage().t1(((uea) arrayList11.get(0)).m.k, null, null, false);
                }
                l5a secretChatHelper = ifaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) ueaVar2.d;
                ca7 ca7Var2 = ueaVar2.m;
                secretChatHelper.j(decryptedMessage, ca7Var2.k, ueaVar2.n, null, null, ca7Var2);
                return;
            case 18:
                wea weaVar = (wea) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport = (TLRPC.TL_messages_initHistoryImport) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z7 = tLObject7 instanceof TLRPC.TL_messages_historyImport;
                zea zeaVar = weaVar.b;
                ifa ifaVar3 = zeaVar.q;
                if (!z7) {
                    ifaVar3.E.l(zeaVar.j);
                    ifaVar3.getNotificationCenter().k(ru7.x1, Long.valueOf(zeaVar.j), tL_messages_initHistoryImport, tL_error4);
                    return;
                }
                zeaVar.k = ((TLRPC.TL_messages_historyImport) tLObject7).id;
                ArrayList arrayList12 = zeaVar.f;
                HashSet hashSet = zeaVar.c;
                hashSet.remove(zeaVar.a);
                ifaVar3.getNotificationCenter().k(ru7.x1, Long.valueOf(zeaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = zeaVar.g;
                    tL_messages_startHistoryImport.import_id = zeaVar.k;
                    ifaVar3.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new yea(zeaVar, tL_messages_startHistoryImport));
                }
                zeaVar.n = SystemClock.elapsedRealtime();
                int size3 = arrayList12.size();
                for (int i18 = 0; i18 < size3; i18++) {
                    ifaVar3.getFileLoader().j0(false, 67108864, (String) arrayList12.get(i18), true);
                }
                return;
            case 19:
                cfa cfaVar = (cfa) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = (TLRPC.TL_stickers_createStickerSet) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                dfa dfaVar = cfaVar.b;
                ifa ifaVar4 = dfaVar.o;
                ifaVar4.G.remove(dfaVar.e);
                if (tL_error5 == null) {
                    ifaVar4.getNotificationCenter().k(ru7.y1, dfaVar.e);
                } else {
                    ifaVar4.getNotificationCenter().k(ru7.y1, dfaVar.e, tL_stickers_createStickerSet, tL_error5);
                }
                if (tLObject8 instanceof TLRPC.TL_messages_stickerSet) {
                    if (ifaVar4.getNotificationCenter().a.indexOfKey(ru7.z1) >= 0) {
                        ifaVar4.getNotificationCenter().k(ru7.z1, tLObject8);
                        return;
                    } else {
                        ifaVar4.getMediaDataController().i2(null, tLObject8, 2, null, false, false);
                        return;
                    }
                }
                return;
            case 20:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                ce ceVar2 = (ce) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.e;
                sessionsActivity.getClass();
                try {
                    ceVar2.dismiss();
                } catch (Exception e4) {
                    lf4.g(e4, true);
                }
                if (tL_error6 == null) {
                    sessionsActivity.d.remove(tL_webAuthorization);
                    sessionsActivity.s0();
                    qia qiaVar = sessionsActivity.a;
                    if (qiaVar != null) {
                        qiaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                ce ceVar3 = (ce) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.e;
                sessionsActivity2.getClass();
                try {
                    ceVar3.dismiss();
                } catch (Exception e5) {
                    lf4.g(e5, true);
                }
                if (tL_error7 == null) {
                    sessionsActivity2.d.remove(tL_authorization);
                    sessionsActivity2.e.remove(tL_authorization);
                    sessionsActivity2.s0();
                    qia qiaVar2 = sessionsActivity2.a;
                    if (qiaVar2 != null) {
                        qiaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                pia piaVar = (pia) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.d;
                ob1 ob1Var = (ob1) this.e;
                piaVar.a = tLObject9;
                piaVar.b = tL_error8;
                ob1Var.run();
                return;
            case 23:
                ((mja) this.b).f0((TLRPC.TL_error) this.c, (TLObject) this.e, (String) this.d);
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
                gma gmaVar = (gma) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                nla nlaVar = (nla) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                atomicReference.set(null);
                nlaVar.didReceivedNotification(ru7.v5, gmaVar.a, Long.valueOf(-dialog.id));
                return;
            case 26:
                d3b d3bVar = (d3b) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.d;
                h61[] h61VarArr = (h61[]) this.e;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                TL_stars.StarGift n1 = d3bVar.n1();
                oz4.c(d3bVar.a).j(n1.gift_id, new qv0(d3bVar, n1, starGiftAttribute, h61VarArr, zArr3, (byte) 8));
                return;
            case 27:
                d3b d3bVar2 = (d3b) this.b;
                TLObject tLObject11 = (TLObject) this.c;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.e;
                String str8 = (String) this.d;
                if (tLObject11 instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject11;
                    if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !d3bVar2.I && d3bVar2.a3 == nftitem && TextUtils.equals(d3bVar2.C2, str8)) {
                        li7.s1(d3bVar2.a).k4(tL_payments_uniqueStarGift.users, false);
                        li7.s1(d3bVar2.a).d4(tL_payments_uniqueStarGift.chats, false);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                        nftitem.gift = tL_starGiftUnique2;
                        d3bVar2.j2(str8, tL_starGiftUnique2, d3bVar2.A2);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                a();
                return;
            default:
                d3b d3bVar3 = (d3b) this.b;
                ca7 ca7Var3 = (ca7) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                TL_stars.StarGift starGift3 = (TL_stars.StarGift) this.e;
                d3bVar3.j3 = true;
                d3bVar3.i2(ca7Var3, null);
                d3bVar3.x2(0, true, null);
                an4 an4Var = d3bVar3.R1;
                if (an4Var != null) {
                    an4Var.c(true);
                }
                o5b.v(d3bVar3.a, false).L();
                f5b D = o5b.v(d3bVar3.a, false).D(djc.h(d3bVar3.a).e(), false);
                if (D != null) {
                    D.m(arrayList13, starGift3);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ex8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ ex8(nu7 nu7Var, TLObject tLObject, Object obj, String str, byte b) {
        this.a = b;
        this.b = nu7Var;
        this.c = tLObject;
        this.e = obj;
        this.d = str;
    }
}
