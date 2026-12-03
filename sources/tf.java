// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.widget.EditText;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf implements nd, ac6, jr5, k37, n37, nj7, lv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tf(ck ckVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = ckVar;
        this.c = i;
        this.b = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // jr5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        qic qicVar = (qic) this.d;
        int i = this.c;
        long j = this.b;
        hr5 p = imageReceiver.p();
        hr5 u = imageReceiver.u();
        if (!z || p == null) {
            return;
        }
        if (u != null) {
            Drawable drawable = u.d;
            if (drawable instanceof u1d) {
                list = ((u1d) drawable).a;
                bitmap = p.c;
                if (bitmap == null) {
                    Drawable drawable2 = p.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                qicVar.a(new m1d(bitmap, 0, list));
                rg2.e(i);
                rg2.s.b(new ng2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = p.c;
        if (bitmap == null) {
        }
        qicVar.a(new m1d(bitmap, 0, list));
        rg2.e(i);
        rg2.s.b(new ng2(j, bitmap, (byte) 0));
    }

    @Override // nj7
    public final void a(String str) {
        ((uoa) this.d).J0(this.c, str, this.b);
    }

    @Override // lv2
    public final void accept(Object obj) {
        pkb pkbVar = (pkb) this.d;
        p63 p63Var = (p63) obj;
        pkbVar.h.getClass();
        byte[] l3 = qdf.l3(p63Var.a, p63Var.c);
        d38 d38Var = pkbVar.c;
        d38Var.L(l3.length, l3);
        pkbVar.a.e(l3.length, d38Var);
        long j = p63Var.b;
        er4 er4Var = pkbVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            v2f.p(er4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = er4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        pkbVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    @Override // k37
    public final void e(ul8 ul8Var, u07 u07Var) {
        q37 q37Var = (q37) this.d;
        ul8Var.p(q37Var.f(u07Var, ul8Var, this.c), this.b);
    }

    @Override // ac6
    public final void invoke(Object obj) {
        ((dk) obj).n((ck) this.d, this.c, this.b);
    }

    @Override // n37
    public final Object l(w17 w17Var, u07 u07Var, int i) {
        long j;
        try {
            ks5 a = e41.a((IBinder) this.d);
            hs5 p = ks5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(dx6.a(u07Var.c, bundle));
            }
            te9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                w17Var.t();
                i3 = w17Var.t.l0();
                w17Var.t();
                j = w17Var.t.k();
            } else {
                j = this.b;
            }
            return w17Var.o(u07Var, f, i3, j);
        } catch (RuntimeException e) {
            amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return due.b(e);
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                if (j > 0) {
                    TLRPC.UserFull Y1 = ah7.s1(i2).Y1(ygc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str = Y1.about;
                        if ((str != null ? str : "").equals(trim)) {
                            pl.v1(editText);
                            qdVar.dismiss();
                            break;
                        } else {
                            Y1.about = trim;
                            es7.f(i2).k(68, Long.valueOf(j), Y1);
                        }
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    es7.e().k(es7.S4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new og2(b2), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = ah7.s1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str2 = N0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            pl.v1(editText);
                            qdVar.dismiss();
                            break;
                        } else {
                            N0.about = obj2;
                            es7 f = es7.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(31, N0, 0, bool, bool);
                        }
                    }
                    es7.e().k(es7.S4, 2, Long.valueOf(j));
                    ah7 s1 = ah7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new ga5(s1, N0, obj2, (byte) 20), 64);
                }
                qdVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = ah7.s1(ygc.t0).Z3.edit();
                if (j != 0) {
                    edit.putInt("color_" + j, 0);
                } else if (i2 == 1) {
                    edit.putInt("MessagesLed", 0);
                } else if (i2 == 0) {
                    edit.putInt("GroupLed", 0);
                } else if (i2 == 3) {
                    edit.putInt("StoriesLed", 0);
                } else if (i2 == 5 || i2 == 4) {
                    edit.putInt("ReactionsLed", 0);
                } else {
                    edit.putInt("ChannelLed", 0);
                }
                edit.commit();
                runnable.run();
                break;
        }
    }

    public /* synthetic */ tf(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public /* synthetic */ tf(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public /* synthetic */ tf(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // jr5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // jr5
    public final void H(int i, Drawable drawable) {
    }
}
