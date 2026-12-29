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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pz8(iha ihaVar, TLRPC.TL_error tL_error, qce qceVar, TLObject tLObject) {
        this.a = (byte) 19;
        this.b = ihaVar;
        this.e = tL_error;
        this.d = qceVar;
        this.c = tLObject;
    }

    private final void a() {
        yua yuaVar = (yua) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        jac jacVar = (jac) this.d;
        boolean z = false;
        yuaVar.y = false;
        int currentTime = yuaVar.getConnectionsManager().getCurrentTime();
        boolean z2 = true;
        if (tLObject instanceof y1d) {
            yuaVar.w = 0;
            yuaVar.h = currentTime;
            yuaVar.S = "ok";
            yuaVar.b((y1d) tLObject, "report");
            if (yuaVar.c != null && yuaVar.c.restricted) {
                yuaVar.S = "restricted";
            }
            z = true;
        } else {
            if (tL_error != null) {
                yuaVar.v("report error " + tL_error.text);
                String h = ava.h(tL_error);
                if (h != null) {
                    yuaVar.S = h;
                }
                String str = tL_error.text;
                if (str == null || !str.startsWith("FLOOD_WAIT_")) {
                    int i = tL_error.code;
                    if (i == 400 || i == 403 || "SIM_BIND_NOT_IN_SCOPE".equals(tL_error.text) || "SIM_BIND_MOBILE_REQUIRED".equals(tL_error.text)) {
                        z2 = false;
                        z = true;
                    } else {
                        yuaVar.w = currentTime + 60;
                    }
                } else {
                    yuaVar.s = Math.max(60, Utilities.A(tL_error.text).intValue()) + currentTime;
                }
            }
            z2 = false;
        }
        if (z) {
            yuaVar.f.remove(jacVar);
        }
        yuaVar.D();
        ubf ubfVar = yuaVar.L;
        if (ubfVar != null && yuaVar.K == jacVar.seq) {
            yuaVar.L = null;
            yuaVar.K = 0L;
            ubfVar.a(Boolean.valueOf(z2));
        }
        if (z) {
            yuaVar.m();
        }
    }

    private final void b() {
        yua yuaVar = (yua) this.b;
        String str = (String) this.c;
        jac jacVar = (jac) this.d;
        fq9 fq9Var = (fq9) this.e;
        umd umdVar = new umd();
        umdVar.nonce = str;
        umdVar.status = jacVar;
        yuaVar.getConnectionsManager().sendRequest(umdVar, new ci2((Object) yuaVar, (Object) jacVar, (Object) fq9Var, false, (Object) str, (byte) 5), 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:339:0x0867, code lost:
    
        if (r6 == null) goto L282;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23, types: [int] */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r6v24, types: [java.util.ArrayList] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        Uri fromFile;
        int indexOf;
        int a;
        int i2;
        int i3;
        int i4;
        jac jacVar;
        String str = null;
        r6 = null;
        SQLiteCursor sQLiteCursor = null;
        str = null;
        boolean z = true;
        r7 = true;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                a4d a4dVar = (a4d) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                RectF rectF = ProfileActivity.o7;
                if (tLObject instanceof dbd) {
                    cw4.a(profileActivity.getParentActivity(), 0, a4dVar.username, profileActivity.h1 != 0 ? profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1)) : profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1)), (dbd) tLObject, profileActivity.D0);
                    return;
                } else {
                    v41.e0(tL_error);
                    return;
                }
            case 1:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String[] strArr = (String[]) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                RectF rectF2 = ProfileActivity.o7;
                if (nm.G1(profileActivity2.getParentActivity())) {
                    h2f.R0(profileActivity2.getParentActivity(), profileActivity2, strArr[0], str2, str3, new y22(profileActivity2, (byte) 7), null);
                    return;
                }
                return;
            case 2:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                int[] iArr = (int[]) this.d;
                RectF rectF3 = ProfileActivity.o7;
                if (mob.d(psb.b, tLObject2)) {
                    i = 0;
                } else {
                    profileActivity3.getClass();
                    i = 0;
                    v41.b0(profileActivity3).g0(tL_error2, false);
                }
                if (profileActivity3.z4 == iArr[i]) {
                    profileActivity3.z4 = i;
                    return;
                }
                return;
            case 3:
                ze zeVar = (ze) this.b;
                boolean[] zArr = (boolean[]) this.c;
                Activity activity = (Activity) this.d;
                File file = (File) this.e;
                RectF rectF4 = ProfileActivity.o7;
                try {
                    zeVar.dismiss();
                } catch (Exception unused) {
                }
                if (!zArr[0]) {
                    if (activity != null) {
                        Toast.makeText(activity, fj6.M0(2131751028, null), 0).show();
                        return;
                    }
                    return;
                }
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 24) {
                    a.d();
                    fromFile = FileProvider.c(activity, "org.telegram.messenger.beta.provider", file);
                } else {
                    fromFile = Uri.fromFile(file);
                }
                Intent intent = new Intent("android.intent.action.SEND");
                if (i5 >= 24) {
                    intent.addFlags(1);
                }
                intent.setType("message/rfc822");
                intent.putExtra("android.intent.extra.EMAIL", "");
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + fj6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                h19 h19Var = (h19) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                t9f t9fVar = (t9f) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity4 = h19Var.b;
                profileActivity4.r0.g1--;
                if (tLObject3 instanceof pjd) {
                    pjd pjdVar = (pjd) tLObject3;
                    profileActivity4.getMessagesController().o4(pjdVar.users, false);
                    k2d b2 = profileActivity4.getMessagesController().b2(Long.valueOf(t9fVar.n));
                    TLRPC.Photo photo2 = pjdVar.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity4.r0.Z0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (b2 != null) {
                            b2.photo.photo_id = pjdVar.photo.id;
                            t9fVar.v(b2);
                            t9fVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                r19 r19Var = (r19) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                a4d a4dVar2 = (a4d) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                ProfileActivity profileActivity5 = r19Var.c.e;
                profileActivity5.T3(null);
                if (!(tLObject4 instanceof dbd)) {
                    v41.e0(tL_error3);
                    return;
                }
                TLObject b22 = profileActivity5.h1 != 0 ? profileActivity5.getMessagesController().b2(Long.valueOf(profileActivity5.h1)) : profileActivity5.getMessagesController().O0(Long.valueOf(profileActivity5.i1));
                if (profileActivity5.getParentActivity() != null) {
                    cw4.a(profileActivity5.getParentActivity(), 0, a4dVar2.username, b22, (dbd) tLObject4, profileActivity5.D0);
                    return;
                }
                return;
            case 6:
                final i49 i49Var = (i49) this.b;
                voc vocVar = (voc) this.c;
                q45 q45Var = (q45) this.d;
                final View view = (View) this.e;
                eqa eqaVar = i49Var.a;
                if (vocVar.unsaved) {
                    vocVar.unsaved = false;
                    q45Var.i(vocVar, true, false);
                    s9e s9eVar = new s9e();
                    s9eVar.stargift = i49Var.e.h(vocVar);
                    s9eVar.unsave = vocVar.unsaved;
                    ConnectionsManager.getInstance(i49Var.b).sendRequest(s9eVar, null, 64);
                }
                boolean z3 = vocVar.pinned_to_top;
                final boolean z4 = !z3;
                if (i49Var.e.r(vocVar, z4, false)) {
                    new k49(i49Var.getContext(), eqaVar.c, vocVar, i49Var.c, new mbf() { // from class: c49
                        @Override // mbf
                        public final Object run() {
                            ((q45) view).d(z4, true);
                            i49 i49Var2 = i49.this;
                            i49Var2.f.B0(0);
                            return v41.b0(i49Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z3) {
                    eu2.v(null, 2131749746, v41.b0(eqaVar.a), R.raw.ic_unpin, 36);
                } else {
                    v41.b0(eqaVar.a).I(R.raw.ic_pin, fj6.M0(2131749953, null), fj6.M0(2131749954, null)).j();
                }
                ((q45) view).d(z4, true);
                i49Var.f.B0(0);
                return;
            case 7:
                i8f i8fVar = (i8f) this.b;
                t99 t99Var = (t99) this.c;
                vbf vbfVar = (vbf) this.d;
                ubf ubfVar = (ubf) this.e;
                if (t99.d(i8fVar.getParentActivity())) {
                    t99Var.e();
                    wh8 wh8Var = new wh8(10, false, false, null);
                    wh8Var.M = (byte) 1;
                    wh8Var.N = false;
                    wh8Var.I = false;
                    wh8Var.b0 = new cc7((Object) vbfVar, (Object) i8fVar, (Object) ubfVar, (byte) 6);
                    i8fVar.presentFragment(wh8Var);
                    return;
                }
                return;
            case 8:
                String str4 = (String) this.b;
                vbf vbfVar2 = (vbf) this.c;
                e eVar = (e) this.d;
                ubf ubfVar2 = (ubf) this.e;
                try {
                    Point f1 = nm.f1();
                    Bitmap H = zt5.H(str4, null, f1.x, f1.y, true);
                    if (H != null) {
                        str = t99.l(H, vbfVar2);
                        H.recycle();
                    }
                } catch (Throwable th) {
                    ug4.g(th, true);
                }
                nm.h3(new r99(eVar, str, ubfVar2));
                return;
            case 9:
                jb9 jb9Var = (jb9) this.b;
                cn7 cn7Var = (cn7) this.c;
                ib9 ib9Var = (ib9) this.d;
                x5e x5eVar = (x5e) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        int i6 = 0;
                        sQLiteCursor = cn7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(ib9Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(i6)));
                            i6 = 0;
                        }
                    } catch (Throwable th2) {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        throw th2;
                    }
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    break;
                }
                sQLiteCursor.dispose();
                nm.h3(new pz8((Object) jb9Var, (Object) arrayList2, (Object) ib9Var, (Object) x5eVar, (byte) 10));
                return;
            case 10:
                jb9 jb9Var2 = (jb9) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                ib9 ib9Var2 = (ib9) this.d;
                x5e x5eVar2 = (x5e) this.e;
                int i7 = jb9Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < ib9Var2.a()) {
                    m2e m2eVar = new m2e();
                    m2eVar.shortcut_id = ib9Var2.a;
                    ConnectionsManager.getInstance(i7).sendRequest(m2eVar, new pc8((Object) jb9Var2, (Object) arrayList3, (Object) x5eVar2, (byte) 9));
                    return;
                } else {
                    x5eVar2.id = arrayList3;
                    for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                        x5eVar2.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(i7).sendRequest(x5eVar2, null);
                    return;
                }
            case 11:
                z96 z96Var = (z96) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str5 = (String) this.d;
                ak9 ak9Var = (ak9) this.e;
                if (z96Var != null && ((ja6) z96Var).b.compareTo(y96.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str5, ak9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str5, new IllegalStateException("Lifecycle is not at least created when dispatching " + ak9Var));
                return;
            case 12:
                yx9 yx9Var = (yx9) this.b;
                cz9 cz9Var = (cz9) this.c;
                cz9 cz9Var2 = (cz9) this.d;
                Handler handler = (Handler) this.e;
                if (yx9Var.W0 && yx9Var.z0 == 0 && yx9Var.w0) {
                    yx9Var.X.g(yx9Var.V, yx9Var.N, false);
                    yx9Var.x0 = false;
                    yx9Var.y0 = false;
                    yx9Var.F0 = 0.0f;
                    yx9Var.z0 = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    yx9Var.A0 = elapsedRealtimeNanos;
                    yx9Var.B0 = elapsedRealtimeNanos;
                    yx9Var.N0 = yx9Var.O0;
                    yx9Var.O0 = false;
                    yx9Var.i2 = 0L;
                    yx9Var.h2 = 0L;
                    yx9Var.g2 = 0L;
                    yx9Var.f2 = 0L;
                    yx9Var.G0 = cz9Var;
                    yx9Var.H0 = cz9Var2;
                    String[] strArr2 = oz9.a;
                    synchronized (oz9.class) {
                        oz9.b();
                        if (cz9Var == cz9Var2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = oz9.a(cz9Var == cz9.b ? 0 : 1);
                    }
                    yx9Var.E0 = a;
                    yx9Var.C0 = ((Math.max(ex7.n3, Math.min(ex7.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    yx9Var.D0 = (r2 - r3) * 1000000;
                    yx9Var.s.b("synthetic camera switch started: from=" + cz9Var + ", to=" + cz9Var2 + ", expectedWaitMs=" + yx9Var.E0 + ", targetBlurRadiusPx=" + (((yx9Var.X.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((yx9Var.C0 + yx9Var.D0) / 1000000));
                    yx9Var.t0 = -1L;
                    handler.removeCallbacks(yx9Var.d1);
                    handler.post(yx9Var.d1);
                    return;
                }
                return;
            case 13:
                n3a n3aVar = (n3a) this.b;
                j3a j3aVar = n3aVar.n;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                ArrayList arrayList5 = n3aVar.i;
                ?? r6 = n3aVar.c;
                int i9 = n3aVar.a;
                boolean z5 = n3aVar.b;
                if (tLObject5 instanceof cgd) {
                    n3aVar.e = true;
                    cgd cgdVar = (cgd) tLObject5;
                    mk7.w1(i9).o4(cgdVar.users, false);
                    mk7.w1(i9).h4(cgdVar.chats, false);
                    cn7.c0(i9).s1(cgdVar.users, cgdVar.chats, true, true);
                    cn7.c0(i9).p1(cgdVar.messages, false, true, false, 0, false, 3, 0L);
                    int i10 = 0;
                    while (i10 < cgdVar.dialogs.size()) {
                        m3a b = m3a.b(i9, cgdVar.dialogs.get(i10), cgdVar.messages);
                        ?? r11 = r8;
                        while (true) {
                            if (r11 < r6.size()) {
                                i3 = i9;
                                if (((m3a) r6.get(r11)).a == b.a) {
                                    b.e = ((m3a) r6.get(r11)).e;
                                    ((m3a) r6.get(r11)).b = b.b;
                                } else {
                                    i9 = i3;
                                    r11++;
                                }
                            } else {
                                i3 = i9;
                            }
                        }
                        while (true) {
                            if (i4 < arrayList5.size()) {
                                i4 = ((m3a) arrayList5.get(i4)).a != b.a ? i4 + 1 : 0;
                            } else {
                                arrayList5.add(b);
                                if (b.d()) {
                                    n3aVar.h++;
                                }
                            }
                        }
                        i10++;
                        i9 = i3;
                        r8 = false;
                    }
                    n3aVar.f = true;
                    n3aVar.g = cgdVar.dialogs.size();
                    n3aVar.l();
                    nm.r(j3aVar);
                    nm.i3(j3aVar, 450L);
                    n3aVar.b = false;
                } else {
                    int i11 = i9;
                    if (tLObject5 instanceof egd) {
                        n3aVar.e = true;
                        egd egdVar = (egd) tLObject5;
                        mk7.w1(i11).o4(egdVar.users, false);
                        mk7.w1(i11).h4(egdVar.chats, false);
                        cn7.c0(i11).s1(egdVar.users, egdVar.chats, true, true);
                        cn7.c0(i11).p1(egdVar.messages, false, true, false, 0, false, 3, 0L);
                        int i12 = 0;
                        while (i12 < egdVar.dialogs.size()) {
                            int i13 = i11;
                            m3a b3 = m3a.b(i13, egdVar.dialogs.get(i12), egdVar.messages);
                            int i14 = 0;
                            while (true) {
                                if (i14 < r6.size()) {
                                    if (((m3a) r6.get(i14)).a == b3.a) {
                                        b3.e = ((m3a) r6.get(i14)).e;
                                        ((m3a) r6.get(i14)).b = b3.b;
                                    } else {
                                        i14++;
                                    }
                                }
                            }
                            while (true) {
                                if (i2 < arrayList5.size()) {
                                    i2 = ((m3a) arrayList5.get(i2)).a != b3.a ? i2 + 1 : 0;
                                } else {
                                    arrayList5.add(b3);
                                    if (b3.d()) {
                                        n3aVar.h++;
                                    }
                                }
                            }
                            i12++;
                            i11 = i13;
                        }
                        i9 = i11;
                        n3aVar.g = egdVar.count;
                        ArrayList arrayList6 = n3aVar.j;
                        int i15 = 0;
                        for (int i16 = 0; i16 < arrayList6.size(); i16++) {
                            if (((m3a) arrayList6.get(i16)).b) {
                                i15++;
                            }
                        }
                        if (arrayList5.size() + i15 < n3aVar.g && egdVar.dialogs.size() != 0) {
                            z2 = false;
                        }
                        n3aVar.f = z2;
                        n3aVar.l();
                        nm.r(j3aVar);
                        nm.i3(j3aVar, 450L);
                        n3aVar.b = false;
                    } else {
                        i9 = i11;
                        if (tLObject5 instanceof dgd) {
                            n3aVar.e = true;
                            arrayList5.addAll(arrayList4);
                            n3aVar.g = ((dgd) tLObject5).count;
                            n3aVar.h = 0;
                            for (int i17 = 0; i17 < arrayList4.size(); i17++) {
                                if (((m3a) arrayList4.get(i17)).d()) {
                                    n3aVar.h++;
                                }
                            }
                            boolean z6 = n3aVar.f;
                            boolean z7 = arrayList5.size() >= n3aVar.g;
                            n3aVar.f = z7;
                            n3aVar.b = false;
                            if (z7 && !z6) {
                                n3aVar.l();
                            }
                        } else if (tL_error4 != null) {
                            n3aVar.e = true;
                            if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error4.text)) {
                                n3aVar.b = true;
                            }
                        }
                    }
                }
                if (n3aVar.b != z5) {
                    mk7.w1(i9).d4.edit().putBoolean("savedMessagesUnsupported", n3aVar.b).apply();
                }
                n3aVar.d = false;
                return;
            case 14:
                e7a e7aVar = (e7a) this.b;
                an3 an3Var = (an3) this.c;
                Activity activity2 = (Activity) this.d;
                h16 h16Var = (h16) this.e;
                an3Var.showDialog(new nk5(activity2, an3Var.getResourceProvider(), new po9(e7aVar, an3Var, (byte) 26)));
                h16Var.v();
                return;
            case 15:
                e7a e7aVar2 = (e7a) this.b;
                an3 an3Var2 = (an3) this.c;
                vrc vrcVar = (vrc) this.d;
                h16 h16Var2 = (h16) this.e;
                byte[] bArr = vrcVar.random_id;
                ule resourceProvider = an3Var2.getResourceProvider();
                po9 po9Var = new po9(e7aVar2, vrcVar, (byte) 25);
                int i18 = ml9.u1;
                int currentAccount = an3Var2.getCurrentAccount();
                Activity parentActivity = an3Var2.getParentActivity();
                if (parentActivity != null) {
                    y4e y4eVar = new y4e();
                    y4eVar.random_id = bArr;
                    y4eVar.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(y4eVar, new av(parentActivity, resourceProvider, bArr, an3Var2, po9Var, currentAccount));
                }
                h16Var2.v();
                return;
            case 16:
                oha ohaVar = (oha) this.b;
                aha ahaVar = (aha) this.c;
                File file2 = (File) this.d;
                dc7 dc7Var = (dc7) this.e;
                TLRPC.Document I0 = ahaVar.m.I0();
                if (I0.thumbs.isEmpty() || (I0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap H2 = zt5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (H2 != null) {
                            I0.thumbs.clear();
                            I0.thumbs.add(zt5.V(H2, 90.0f, 90.0f, 55, ahaVar.d != null));
                            H2.recycle();
                        }
                    } catch (Exception e3) {
                        I0.thumbs.clear();
                        ug4.g(e3, true);
                    }
                }
                nm.h3(new rm7(ohaVar, ahaVar, file2, I0, dc7Var, (byte) 25));
                return;
            case 17:
                oha ohaVar2 = (oha) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                aha ahaVar2 = (aha) this.d;
                String str6 = (String) this.e;
                if (tLObject6 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    zz6 mediaDataController = ohaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.M.k(stickerSet.id, tL_messages_stickerSet);
                        String str7 = tL_messages_stickerSet.set.short_name;
                        if (str7 != null) {
                            mediaDataController.R.put(str7.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) ahaVar2.h;
                    yac yacVar = new yac();
                    tL_documentAttributeSticker_layer55.stickerset = yacVar;
                    yacVar.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    z = false;
                }
                ArrayList arrayList7 = (ArrayList) ohaVar2.a.remove(str6);
                if (arrayList7 == null || arrayList7.isEmpty()) {
                    return;
                }
                if (z) {
                    ohaVar2.getMessagesStorage().x1(((aha) arrayList7.get(0)).m.k, null, null, false);
                }
                t7a secretChatHelper = ohaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) ahaVar2.d;
                dc7 dc7Var2 = ahaVar2.m;
                secretChatHelper.j(decryptedMessage, dc7Var2.k, ahaVar2.n, null, null, dc7Var2);
                return;
            case 18:
                cha chaVar = (cha) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                t3e t3eVar = (t3e) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                boolean z8 = tLObject7 instanceof bfd;
                fha fhaVar = chaVar.b;
                oha ohaVar3 = fhaVar.q;
                if (!z8) {
                    ohaVar3.H.l(fhaVar.j);
                    ohaVar3.getNotificationCenter().k(ex7.x1, Long.valueOf(fhaVar.j), t3eVar, tL_error5);
                    return;
                }
                fhaVar.k = ((bfd) tLObject7).id;
                ArrayList arrayList8 = fhaVar.f;
                HashSet hashSet = fhaVar.c;
                hashSet.remove(fhaVar.a);
                ohaVar3.getNotificationCenter().k(ex7.x1, Long.valueOf(fhaVar.j));
                if (hashSet.isEmpty()) {
                    m6e m6eVar = new m6e();
                    m6eVar.peer = fhaVar.g;
                    m6eVar.import_id = fhaVar.k;
                    ohaVar3.getConnectionsManager().sendRequest(m6eVar, new eha(fhaVar, m6eVar));
                }
                fhaVar.n = SystemClock.elapsedRealtime();
                int size = arrayList8.size();
                for (int i19 = 0; i19 < size; i19++) {
                    ohaVar3.getFileLoader().k0(false, 67108864, (String) arrayList8.get(i19), true);
                }
                return;
            case 19:
                iha ihaVar = (iha) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.e;
                qce qceVar = (qce) this.d;
                TLObject tLObject8 = (TLObject) this.c;
                jha jhaVar = ihaVar.b;
                oha ohaVar4 = jhaVar.o;
                ohaVar4.J.remove(jhaVar.e);
                if (tL_error6 == null) {
                    ohaVar4.getNotificationCenter().k(ex7.y1, jhaVar.e);
                } else {
                    ohaVar4.getNotificationCenter().k(ex7.y1, jhaVar.e, qceVar, tL_error6);
                }
                if (tLObject8 instanceof TLRPC.TL_messages_stickerSet) {
                    if (ohaVar4.getNotificationCenter().a.indexOfKey(ex7.z1) >= 0) {
                        ohaVar4.getNotificationCenter().k(ex7.z1, tLObject8);
                        return;
                    } else {
                        ohaVar4.getMediaDataController().j2(null, tLObject8, 2, null, false, false);
                        return;
                    }
                }
                return;
            case 20:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                ze zeVar2 = (ze) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.e;
                y4d y4dVar = (y4d) this.d;
                sessionsActivity.getClass();
                try {
                    zeVar2.dismiss();
                } catch (Exception e4) {
                    ug4.g(e4, true);
                }
                if (tL_error7 == null) {
                    sessionsActivity.d.remove(y4dVar);
                    sessionsActivity.z0();
                    n82 n82Var = sessionsActivity.a;
                    if (n82Var != null) {
                        n82Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                ze zeVar3 = (ze) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.e;
                isb isbVar = (isb) this.d;
                sessionsActivity2.getClass();
                try {
                    zeVar3.dismiss();
                } catch (Exception e5) {
                    ug4.g(e5, true);
                }
                if (tL_error8 == null) {
                    sessionsActivity2.d.remove(isbVar);
                    sessionsActivity2.e.remove(isbVar);
                    sessionsActivity2.z0();
                    n82 n82Var2 = sessionsActivity2.a;
                    if (n82Var2 != null) {
                        n82Var2.f();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                xka xkaVar = (xka) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                ub1 ub1Var = (ub1) this.d;
                xkaVar.a = tLObject9;
                xkaVar.b = tL_error9;
                ub1Var.run();
                return;
            case 23:
                ((ula) this.b).m0((TLRPC.TL_error) this.e, (TLObject) this.c, (String) this.d);
                return;
            case 24:
                TLObject tLObject10 = (TLObject) this.c;
                boolean[] zArr2 = (boolean[]) this.b;
                pv0 pv0Var = (pv0) this.d;
                l2d l2dVar = (l2d) this.e;
                if (!mob.d(psb.b, tLObject10)) {
                    if (zArr2[0]) {
                        return;
                    }
                    zArr2[0] = true;
                    pv0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                l2dVar.bot_can_manage_emoji_status = true;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                pv0Var.a(Boolean.TRUE, "allowed");
                return;
            case 25:
                noa noaVar = (noa) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                vna vnaVar = (vna) this.d;
                g0c g0cVar = (g0c) this.e;
                atomicReference.set(null);
                vnaVar.didReceivedNotification(ex7.z5, noaVar.a, Long.valueOf(-g0cVar.id));
                return;
            case 26:
                a();
                return;
            case 27:
                yua yuaVar = (yua) this.b;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.e;
                fq9 fq9Var = (fq9) this.d;
                String str8 = "fallback";
                if (!(tLObject11 instanceof e7d)) {
                    StringBuilder sb = new StringBuilder("requestSimBindNative error ");
                    sb.append(tL_error10 != null ? tL_error10.text : null);
                    yuaVar.v(sb.toString());
                    if (tL_error10 != null && !"SIM_BIND_UNAVAILABLE".equals(tL_error10.text)) {
                        str8 = tL_error10.text;
                    }
                    fq9Var.a(str8);
                    return;
                }
                String str9 = ((e7d) tLObject11).nonce;
                f51 m = t4.m(yuaVar.d, a.b, yuaVar.a());
                if (!m.b && (jacVar = (jac) m.c) != null && jacVar.status == src.a && !jacVar.ambiguous) {
                    if (((jacVar == null || (jacVar.flags & 2) == 0) ? -1 : jacVar.matched_subscription_id) > 0) {
                        jacVar.trigger = yuaVar.a ? "recovery" : "bind";
                        jacVar.seq = yuaVar.w();
                        jacVar.check_date = (int) (System.currentTimeMillis() / 1000);
                        jacVar.fresh = true;
                        umd umdVar = new umd();
                        umdVar.nonce = str9;
                        umdVar.status = jacVar;
                        yuaVar.getConnectionsManager().sendRequest(umdVar, new ci2((Object) yuaVar, (Object) jacVar, (Object) fq9Var, true, (Object) str9, (byte) 5), 2);
                        return;
                    }
                }
                yuaVar.v("native: no match on the live check");
                fq9Var.a("fallback");
                return;
            case 28:
                b();
                return;
            default:
                v4b v4bVar = (v4b) this.b;
                TLObject tLObject12 = (TLObject) this.c;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
                String str10 = (String) this.e;
                if (tLObject12 instanceof djd) {
                    djd djdVar = (djd) tLObject12;
                    if ((djdVar.gift instanceof TL_stars.TL_starGiftUnique) && !v4bVar.L && v4bVar.g3 == nftitem && TextUtils.equals(v4bVar.F2, str10)) {
                        mk7.w1(v4bVar.a).o4(djdVar.users, false);
                        mk7.w1(v4bVar.a).h4(djdVar.chats, false);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) djdVar.gift;
                        c.T(nftitem.gift, tL_starGiftUnique);
                        nftitem.gift = tL_starGiftUnique;
                        v4bVar.n2(str10, tL_starGiftUnique, v4bVar.D2);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ pz8(ula ulaVar, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.a = (byte) 23;
        this.b = ulaVar;
        this.e = tL_error;
        this.c = tLObject;
        this.d = str;
    }

    public /* synthetic */ pz8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ pz8(Object obj, Object obj2, TLRPC.TL_error tL_error, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = tL_error;
        this.d = obj3;
    }

    public /* synthetic */ pz8(TLObject tLObject, boolean[] zArr, pv0 pv0Var, l2d l2dVar) {
        this.a = (byte) 24;
        this.c = tLObject;
        this.b = zArr;
        this.d = pv0Var;
        this.e = l2dVar;
    }
}
