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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf implements md, zb6, ir5, j37, m37, nj7, kv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sf(bk bkVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = bkVar;
        this.c = i;
        this.b = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // ir5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        qic qicVar = (qic) this.d;
        int i = this.c;
        long j = this.b;
        gr5 p = imageReceiver.p();
        gr5 u = imageReceiver.u();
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
                qg2.e(i);
                qg2.s.c(new mg2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = p.c;
        if (bitmap == null) {
        }
        qicVar.a(new m1d(bitmap, 0, list));
        qg2.e(i);
        qg2.s.c(new mg2(j, bitmap, (byte) 0));
    }

    @Override // nj7
    public final void a(String str) {
        ((uoa) this.d).F0(this.c, str, this.b);
    }

    @Override // kv2
    public final void accept(Object obj) {
        pkb pkbVar = (pkb) this.d;
        o63 o63Var = (o63) obj;
        pkbVar.h.getClass();
        byte[] l3 = rdf.l3(o63Var.a, o63Var.c);
        d38 d38Var = pkbVar.c;
        d38Var.L(l3.length, l3);
        pkbVar.a.e(l3.length, d38Var);
        long j = o63Var.b;
        dr4 dr4Var = pkbVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            w2f.p(dr4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = dr4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        pkbVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    @Override // j37
    public final void e(ul8 ul8Var, u07 u07Var) {
        p37 p37Var = (p37) this.d;
        ul8Var.p(p37Var.f(u07Var, ul8Var, this.c), this.b);
    }

    @Override // zb6
    public final void invoke(Object obj) {
        ((ck) obj).n((bk) this.d, this.c, this.b);
    }

    @Override // m37
    public final Object l(v17 v17Var, u07 u07Var, int i) {
        long j;
        try {
            js5 a = d41.a((IBinder) this.d);
            gs5 p = js5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(cx6.a(u07Var.c, bundle));
            }
            te9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                v17Var.t();
                i3 = v17Var.t.l0();
                v17Var.t();
                j = v17Var.t.k();
            } else {
                j = this.b;
            }
            return v17Var.o(u07Var, f, i3, j);
        } catch (RuntimeException e) {
            bmd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return eue.b(e);
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                if (j > 0) {
                    TLRPC.UserFull Y1 = zg7.s1(i2).Y1(ygc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str = Y1.about;
                        if ((str != null ? str : "").equals(trim)) {
                            ol.u1(editText);
                            pdVar.dismiss();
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
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new ng2(b2), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = zg7.s1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str2 = N0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            ol.u1(editText);
                            pdVar.dismiss();
                            break;
                        } else {
                            N0.about = obj2;
                            es7 f = es7.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(31, N0, 0, bool, bool);
                        }
                    }
                    es7.e().k(es7.S4, 2, Long.valueOf(j));
                    zg7 s1 = zg7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new fa5(s1, N0, obj2, (byte) 20), 64);
                }
                pdVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = zg7.s1(ygc.t0).X3.edit();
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

    public /* synthetic */ sf(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public /* synthetic */ sf(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public /* synthetic */ sf(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // ir5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // ir5
    public final void H(int i, Drawable drawable) {
    }
}
