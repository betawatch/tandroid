// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bh9(mh9 mh9Var, eh9 eh9Var) {
        this.a = (byte) 4;
        this.b = mh9Var;
        this.c = eh9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03d6  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        kg9 kg9Var;
        TLRPC.Message message;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        switch (this.a) {
            case 0:
                eh9 eh9Var = (eh9) this.c;
                aj4 aj4Var = (aj4) this.b;
                if (eh9Var.c0) {
                    return;
                }
                eh9Var.e();
                eh9Var.a.f((String) aj4Var.b);
                return;
            case 1:
                kk7 kk7Var = (kk7) this.c;
                aj4 aj4Var2 = (aj4) this.b;
                eh9 eh9Var2 = (eh9) kk7Var.b;
                if (eh9Var2.p0 || eh9Var2.c0 || eh9Var2.b0) {
                    return;
                }
                eh9Var2.p0 = true;
                eh9Var2.l0 = false;
                eh9Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) aj4Var2.c;
                r8 = pointFArr.length < 3 ? (byte) 0 : (byte) 1;
                if (r8 != 0) {
                    eh9Var2.q0 = pointFArr;
                    eh9Var2.invalidate();
                }
                cn.h3(new bh9(eh9Var2, aj4Var2, z ? (byte) 1 : (byte) 0), r8 != 0 ? 450L : 0L);
                return;
            case 2:
                ((mh9) this.c).i0((AnimatorSet) this.b);
                return;
            case 3:
                mh9 mh9Var = (mh9) this.c;
                Bitmap bitmap = (Bitmap) this.b;
                File file = new File(cn.F0(), "qr_code_" + System.currentTimeMillis() + ".png");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        z = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                    } finally {
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                bitmap.recycle();
                if (z) {
                    cn.g3(new bh9(mh9Var, file, (byte) 5));
                    return;
                }
                return;
            case 4:
                final mh9 mh9Var2 = (mh9) this.b;
                eh9 eh9Var3 = (eh9) this.c;
                if (eh9.d(mh9Var2.getParentActivity())) {
                    eh9Var3.e();
                    vb vbVar = new vb((byte) 9);
                    final byte b = z ? (byte) 1 : (byte) 0;
                    kyc kycVar = new kyc() { // from class: hh9
                        @Override // kyc
                        public final void a(Object obj) {
                            byte b2 = b;
                            mh9 mh9Var3 = mh9Var2;
                            switch (b2) {
                                case 0:
                                    String str = (String) obj;
                                    if (mh9Var3.getParentActivity() != null) {
                                        m31.u(mh9Var3.getParentActivity(), str);
                                        break;
                                    }
                                    break;
                                default:
                                    bi9 bi9Var = mh9Var3.d;
                                    if (bi9Var != null && !mh9Var3.isFinished) {
                                        bi9Var.d1(R.drawable.msg_download, xo6.M0(2131746032, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    ro8 ro8Var = new ro8(10, false, false, null);
                    ro8Var.M = (byte) 1;
                    ro8Var.N = false;
                    ro8Var.I = false;
                    ro8Var.b0 = new xh8(vbVar, mh9Var2, kycVar, false, (byte) 2);
                    mh9Var2.presentFragment(ro8Var);
                    return;
                }
                return;
            case 5:
                final mh9 mh9Var3 = (mh9) this.c;
                File file2 = (File) this.b;
                Activity parentActivity = mh9Var3.getParentActivity();
                if (parentActivity != null) {
                    MediaController.b0(file2.getAbsolutePath(), parentActivity, 0, file2.getName(), "image/png", new kyc() { // from class: hh9
                        @Override // kyc
                        public final void a(Object obj) {
                            byte b2 = r2;
                            mh9 mh9Var32 = mh9Var3;
                            switch (b2) {
                                case 0:
                                    String str = (String) obj;
                                    if (mh9Var32.getParentActivity() != null) {
                                        m31.u(mh9Var32.getParentActivity(), str);
                                        break;
                                    }
                                    break;
                                default:
                                    bi9 bi9Var = mh9Var32.d;
                                    if (bi9Var != null && !mh9Var32.isFinished) {
                                        bi9Var.d1(R.drawable.msg_download, xo6.M0(2131746032, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            case 6:
                bi9 bi9Var = (bi9) this.c;
                kg9 kg9Var2 = (kg9) this.b;
                lg9 lg9Var = bi9Var.w0;
                if (lg9Var.q == 2 && lg9Var.o < 1.0f) {
                    lg9Var.m = kg9Var2;
                    bi9Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                bi9Var.u2 = bi9.j(bi9Var.s2, 0.03f, 0.005f);
                bi9Var.s2 = currentAnimationTimeMillis;
                kg9 kg9Var3 = lg9Var.m;
                if (kg9Var3 == null) {
                    lg9Var.m = kg9Var2;
                    lg9Var.n = null;
                    lg9Var.o = 1.0f;
                    return;
                }
                int i = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (lg9Var.o < 1.0f && (kg9Var = lg9Var.n) != null) {
                    kg9Var3 = kg9Var;
                }
                lg9Var.n = kg9Var3;
                lg9Var.m = kg9Var2;
                lg9Var.o = 0.0f;
                lg9Var.q = i;
                lg9Var.p = System.currentTimeMillis();
                boolean[] zArr = lg9Var.s;
                if (zArr != null) {
                    int length = zArr.length;
                    int i2 = lg9Var.n.e;
                    if (length >= i2 * i2) {
                        Arrays.fill(zArr, false);
                        lg9Var.G = i == 1;
                        return;
                    }
                }
                int i3 = lg9Var.n.e;
                lg9Var.s = new boolean[i3 * i3];
                lg9Var.G = i == 1;
                return;
            case 7:
                ((kyc) this.c).a((kg9) this.b);
                return;
            case 8:
                et7 et7Var = (et7) this.c;
                ui9 ui9Var = (ui9) this.b;
                try {
                    try {
                        sQLitePreparedStatement = et7Var.b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, ui9Var.a);
                        sQLitePreparedStatement.bindString(2, ui9Var.b);
                        sQLitePreparedStatement.bindInteger(3, ui9Var.c);
                        sQLitePreparedStatement.bindInteger(4, ui9Var.f);
                        sQLitePreparedStatement.step();
                    } catch (Exception e2) {
                        tk4.g(e2, true);
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement.dispose();
                    return;
                } finally {
                }
            case 9:
                vi9 vi9Var = (vi9) this.c;
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList = vi9Var.b;
                int i4 = vi9Var.a;
                if (tLObject instanceof TLRPC.TL_messages_quickReplies) {
                    TLRPC.TL_messages_quickReplies tL_messages_quickReplies = (TLRPC.TL_messages_quickReplies) tLObject;
                    pq7.v1(i4).o4(tL_messages_quickReplies.users, false);
                    pq7.v1(i4).h4(tL_messages_quickReplies.chats, false);
                    et7.a0(i4).q1(tL_messages_quickReplies.users, tL_messages_quickReplies.chats, true, true);
                    ArrayList arrayList2 = new ArrayList();
                    for (int i5 = 0; i5 < tL_messages_quickReplies.quick_replies.size(); i5++) {
                        TLRPC.TL_quickReply tL_quickReply = tL_messages_quickReplies.quick_replies.get(i5);
                        ui9 ui9Var2 = new ui9();
                        ui9Var2.a = tL_quickReply.shortcut_id;
                        ui9Var2.b = tL_quickReply.shortcut;
                        ui9Var2.f = tL_quickReply.count;
                        ui9Var2.d = tL_quickReply.top_message;
                        ui9Var2.c = i5;
                        int i6 = 0;
                        while (true) {
                            if (i6 < tL_messages_quickReplies.messages.size()) {
                                message = tL_messages_quickReplies.messages.get(i6);
                                if (message.id != tL_quickReply.top_message) {
                                    i6++;
                                }
                            } else {
                                message = null;
                            }
                        }
                        if (message != null) {
                            fi7 fi7Var = new fi7(i4, message, false, true);
                            ui9Var2.e = fi7Var;
                            fi7Var.s0(false);
                            ui9Var2.e.l(tL_quickReply.shortcut_id, tL_quickReply.shortcut);
                        }
                        arrayList2.add(ui9Var2);
                    }
                    sQLitePreparedStatement = arrayList2;
                }
                vi9Var.e = false;
                if (sQLitePreparedStatement != null) {
                    arrayList.clear();
                    arrayList.addAll(sQLitePreparedStatement);
                }
                vi9Var.f = true;
                vi9Var.l();
                j38.f(i4).k(j38.H1, new Object[0]);
                return;
            case 10:
                vi9 vi9Var2 = (vi9) this.c;
                et7 et7Var2 = (et7) this.b;
                ArrayList arrayList3 = vi9Var2.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = et7Var2.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            ui9 ui9Var3 = (ui9) arrayList3.get(i7);
                            sQLitePreparedStatement.requery();
                            sQLitePreparedStatement.bindInteger(1, ui9Var3.a);
                            sQLitePreparedStatement.bindString(2, ui9Var3.b);
                            sQLitePreparedStatement.bindInteger(3, ui9Var3.c);
                            sQLitePreparedStatement.bindInteger(4, ui9Var3.f);
                            sQLitePreparedStatement.step();
                        }
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    } catch (Exception e3) {
                        tk4.g(e3, true);
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement.dispose();
                    return;
                } finally {
                }
            case 11:
                dj9 dj9Var = (dj9) this.c;
                dj9Var.b.add((String) this.b);
                dj9Var.invalidate();
                return;
            case 12:
                RLottieNative rLottieNative = (RLottieNative) this.c;
                RLottieNative rLottieNative2 = (RLottieNative) this.b;
                if (rLottieNative != null) {
                    rLottieNative.d();
                }
                if (rLottieNative2 != null) {
                    rLottieNative2.d();
                    return;
                }
                return;
            case 13:
                xk9 xk9Var = (xk9) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                ArrayList arrayList5 = xk9Var.r;
                xk9Var.n.addAll(arrayList4);
                int size = arrayList4.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList4.get(i8);
                    i8++;
                    wk9 wk9Var = (wk9) obj;
                    int i9 = 0;
                    while (true) {
                        if (i9 < arrayList5.size()) {
                            TLObject tLObject2 = ((wk9) arrayList5.get(i9)).a;
                            long j = tLObject2 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject2).id : tLObject2 instanceof TLRPC.User ? ((TLRPC.User) tLObject2).id : 0L;
                            TLObject tLObject3 = wk9Var.a;
                            if (j != (tLObject3 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject3).id : tLObject3 instanceof TLRPC.User ? ((TLRPC.User) tLObject3).id : 0L)) {
                                i9++;
                            } else if (wk9Var.c > 0) {
                                ((wk9) arrayList5.get(i9)).c = wk9Var.c;
                            }
                        } else {
                            arrayList5.add(wk9Var);
                        }
                    }
                }
                oy2 oy2Var = xk9Var.x;
                if (oy2Var != null) {
                    oy2Var.accept(arrayList4);
                }
                xk9Var.a();
                return;
            case 14:
                qm9 qm9Var = (qm9) this.c;
                nm9 nm9Var = (nm9) this.b;
                qm9Var.getClass();
                ((ax5) qm9Var.w).c(nm9Var.a, true, 0.0f, 0.0f);
                nm9Var.X.c(false);
                qm9Var.Q = null;
                qm9Var.R = false;
                qm9Var.S = null;
                return;
            case 15:
                fs9 fs9Var = (fs9) this.c;
                Runnable runnable = (Runnable) this.b;
                ds9 ds9Var = fs9Var.d;
                if (ds9Var == null || !ds9Var.f) {
                    return;
                }
                ds9Var.a();
                runnable.run();
                return;
            case 16:
                View[] viewArr = (View[]) this.c;
                TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = (TLRPC.TL_reportResultChooseOption) this.b;
                ft9 ft9Var = (ft9) viewArr[0];
                ft9Var.b = null;
                ft9Var.c = tL_reportResultChooseOption;
                ft9Var.d = null;
                ft9Var.f.j3.O(false);
                return;
            case 17:
                View[] viewArr2 = (View[]) this.c;
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.b;
                ft9 ft9Var2 = (ft9) viewArr2[0];
                ft9Var2.b = tL_channels_sponsoredMessageReportResultChooseOption;
                ft9Var2.c = null;
                ft9Var2.d = null;
                ft9Var2.f.j3.O(false);
                return;
            case 18:
                ((ft9) ((View[]) this.c)[0]).b((TLRPC.TL_reportResultAddComment) this.b);
                return;
            case 19:
                Runnable runnable2 = (Runnable) this.c;
                d61 d61Var = (d61) this.b;
                runnable2.run();
                d61Var.c(xo6.M0(2131754481, null)).j();
                return;
            case 20:
                e eVar = (e) this.c;
                hw9 hw9Var = (hw9) this.b;
                d61.b0(eVar).c(xo6.M0(2131754481, null)).j();
                cn.g3(hw9Var);
                return;
            case 21:
                kt9 kt9Var = (kt9) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                try {
                    oqc.a().d.a(kt9Var.h.a.b(v39.c), 1);
                } catch (Exception unused) {
                }
                countDownLatch.countDown();
                return;
            case 22:
                ((j65) this.b).E0(((zu9) this.c).k0());
                return;
            case 23:
                j65 j65Var = (j65) this.c;
                Runnable runnable3 = (Runnable) this.b;
                if (j65Var.isShowing()) {
                    runnable3.run();
                    return;
                }
                return;
            case 24:
                zu9 zu9Var = (zu9) this.c;
                if (zu9Var.M == ((bh9) this.b)) {
                    zu9Var.M = null;
                }
                zu9Var.i0();
                return;
            case 25:
                zu9 zu9Var2 = (zu9) this.c;
                zu9Var2.d.w((ou9) this.b);
                zu9Var2.L0();
                return;
            case 26:
                ((j38) this.c).n((yt9) this.b, j38.L3);
                return;
            case 27:
                ((k85) this.b).a(ud5.c(((du9) this.c).a) ? new ied() : new d2c());
                return;
            case 28:
                ((js) this.c).l((Typeface) this.b);
                return;
            default:
                ((i73) this.c).onResult((z45) this.b);
                return;
        }
    }

    public /* synthetic */ bh9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
