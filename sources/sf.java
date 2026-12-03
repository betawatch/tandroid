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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf implements md, yb6, hr5, i37, l37, mj7, kv2 {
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
    @Override // hr5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        pic picVar = (pic) this.d;
        int i = this.c;
        long j = this.b;
        fr5 p = imageReceiver.p();
        fr5 u = imageReceiver.u();
        if (!z || p == null) {
            return;
        }
        if (u != null) {
            Drawable drawable = u.d;
            if (drawable instanceof t1d) {
                list = ((t1d) drawable).a;
                bitmap = p.c;
                if (bitmap == null) {
                    Drawable drawable2 = p.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                picVar.a(new l1d(bitmap, 0, list));
                qg2.e(i);
                qg2.s.c(new mg2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = p.c;
        if (bitmap == null) {
        }
        picVar.a(new l1d(bitmap, 0, list));
        qg2.e(i);
        qg2.s.c(new mg2(j, bitmap, (byte) 0));
    }

    @Override // mj7
    public final void a(String str) {
        ((toa) this.d).F0(this.c, str, this.b);
    }

    @Override // kv2
    public final void accept(Object obj) {
        okb okbVar = (okb) this.d;
        o63 o63Var = (o63) obj;
        okbVar.h.getClass();
        byte[] l3 = qdf.l3(o63Var.a, o63Var.c);
        c38 c38Var = okbVar.c;
        c38Var.L(l3.length, l3);
        okbVar.a.e(l3.length, c38Var);
        long j = o63Var.b;
        cr4 cr4Var = okbVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            v2f.p(cr4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = cr4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        okbVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    @Override // i37
    public final void e(tl8 tl8Var, t07 t07Var) {
        o37 o37Var = (o37) this.d;
        tl8Var.p(o37Var.f(t07Var, tl8Var, this.c), this.b);
    }

    @Override // yb6
    public final void invoke(Object obj) {
        ((ck) obj).n((bk) this.d, this.c, this.b);
    }

    @Override // l37
    public final Object l(u17 u17Var, t07 t07Var, int i) {
        long j;
        try {
            is5 a = d41.a((IBinder) this.d);
            fs5 p = is5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(bx6.a(t07Var.c, bundle));
            }
            se9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                u17Var.t();
                i3 = u17Var.t.l0();
                u17Var.t();
                j = u17Var.t.k();
            } else {
                j = this.b;
            }
            return u17Var.o(t07Var, f, i3, j);
        } catch (RuntimeException e) {
            amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return due.b(e);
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
                    TLRPC.UserFull Y1 = yg7.s1(i2).Y1(xgc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str = Y1.about;
                        if ((str != null ? str : "").equals(trim)) {
                            ol.u1(editText);
                            pdVar.dismiss();
                            break;
                        } else {
                            Y1.about = trim;
                            ds7.f(i2).k(68, Long.valueOf(j), Y1);
                        }
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    ds7.e().k(ds7.S4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new ng2(b2), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = yg7.s1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str2 = N0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            ol.u1(editText);
                            pdVar.dismiss();
                            break;
                        } else {
                            N0.about = obj2;
                            ds7 f = ds7.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(31, N0, 0, bool, bool);
                        }
                    }
                    ds7.e().k(ds7.S4, 2, Long.valueOf(j));
                    yg7 s1 = yg7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new ea5(s1, N0, obj2, (byte) 20), 64);
                }
                pdVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = yg7.s1(xgc.t0).X3.edit();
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

    @Override // hr5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // hr5
    public final void H(int i, Drawable drawable) {
    }
}
