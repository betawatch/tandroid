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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class fg implements vd, ue6, au5, t57, w57, am7, ew2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fg(int i, long j, db7 db7Var) {
        this.a = (byte) 8;
        this.c = i;
        this.d = db7Var;
        this.b = j;
    }

    @Override // am7
    public final void a(String str) {
        ((tsa) this.d).J0(this.c, str, this.b);
    }

    @Override // ew2
    public final void accept(Object obj) {
        zob zobVar = (zob) this.d;
        k73 k73Var = (k73) obj;
        zobVar.h.getClass();
        byte[] l3 = cif.l3(k73Var.a, k73Var.c);
        v68 v68Var = zobVar.c;
        v68Var.L(l3.length, l3);
        zobVar.a.e(l3.length, v68Var);
        long j = k73Var.b;
        is4 is4Var = zobVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            o7f.p(is4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = is4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        zobVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    public final void b(String str) {
        db7 db7Var = (db7) this.d;
        long j = this.b;
        if (zpc.a(db7Var, j)) {
            String str2 = j + "|" + oj7.e1().getInt("videoCaptionsEpoch", 0) + "|" + str;
            if (str2.equals(db7Var.k.videoSpeechLanguage)) {
                return;
            }
            db7Var.k.videoSpeechLanguage = str2;
            cm7.a0(this.c).c2(db7.B0(db7Var.k), db7Var.k);
        }
    }

    @Override // t57
    public final void f(lp8 lp8Var, d37 d37Var) {
        z57 z57Var = (z57) this.d;
        lp8Var.p(z57Var.f(d37Var, lp8Var, this.c), this.b);
    }

    @Override // ue6
    public final void invoke(Object obj) {
        ((pk) obj).n((ok) this.d, this.c, this.b);
    }

    @Override // w57
    public final Object k(g47 g47Var, d37 d37Var, int i) {
        long j;
        try {
            bv5 a = o41.a((IBinder) this.d);
            yu5 p = bv5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(nz6.a(d37Var.c, bundle));
            }
            li9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                g47Var.t();
                i3 = g47Var.t.l0();
                g47Var.t();
                j = g47Var.t.n();
            } else {
                j = this.b;
            }
            return g47Var.o(d37Var, f, i3, j);
        } catch (RuntimeException e) {
            nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return rye.b(e);
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                if (j > 0) {
                    TLRPC.UserFull Y1 = oj7.s1(i2).Y1(ilc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str = Y1.about;
                        if ((str != null ? str : "").equals(trim)) {
                            bm.w1(editText);
                            deVar.dismiss();
                            break;
                        } else {
                            Y1.about = trim;
                            uv7.f(i2).k(70, Long.valueOf(j), Y1);
                        }
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    uv7.e().k(uv7.U4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new eh2(b2), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = oj7.s1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str2 = N0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            bm.w1(editText);
                            deVar.dismiss();
                            break;
                        } else {
                            N0.about = obj2;
                            uv7 f = uv7.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, N0, 0, bool, bool);
                        }
                    }
                    uv7.e().k(uv7.U4, 2, Long.valueOf(j));
                    oj7 s1 = oj7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new zc5(s1, N0, obj2, (byte) 20), 64);
                }
                deVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = oj7.s1(ilc.t0).Z3.edit();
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

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // au5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        cnc cncVar = (cnc) this.d;
        int i = this.c;
        long j = this.b;
        yt5 p = imageReceiver.p();
        yt5 u = imageReceiver.u();
        if (!z || p == null) {
            return;
        }
        if (u != null) {
            Drawable drawable = u.d;
            if (drawable instanceof j6d) {
                list = ((j6d) drawable).a;
                bitmap = p.c;
                if (bitmap == null) {
                    Drawable drawable2 = p.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                cncVar.a(new b6d(bitmap, 0, list));
                hh2.e(i);
                hh2.s.b(new dh2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = p.c;
        if (bitmap == null) {
        }
        cncVar.a(new b6d(bitmap, 0, list));
        hh2.e(i);
        hh2.s.b(new dh2(j, bitmap, (byte) 0));
    }

    public /* synthetic */ fg(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public /* synthetic */ fg(ok okVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = okVar;
        this.c = i;
        this.b = j;
    }

    public /* synthetic */ fg(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public /* synthetic */ fg(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // au5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // au5
    public final void x(int i, Drawable drawable) {
    }
}
