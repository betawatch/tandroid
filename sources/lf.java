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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf implements fd, ha6, rp5, r17, u17, sh7, xt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lf(uj ujVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = ujVar;
        this.c = i;
        this.b = j;
    }

    @Override // sh7
    public final void a(String str) {
        ((yma) this.d).F0(this.c, str, this.b);
    }

    @Override // xt2
    public final void accept(Object obj) {
        qib qibVar = (qib) this.d;
        a53 a53Var = (a53) obj;
        qibVar.h.getClass();
        byte[] l3 = obf.l3(a53Var.a, a53Var.c);
        i18 i18Var = qibVar.c;
        i18Var.L(l3.length, l3);
        qibVar.a.e(l3.length, i18Var);
        long j = a53Var.b;
        np4 np4Var = qibVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            u0f.p(np4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = np4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        qibVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    @Override // r17
    public final void e(yj8 yj8Var, cz6 cz6Var) {
        x17 x17Var = (x17) this.d;
        yj8Var.p(x17Var.f(cz6Var, yj8Var, this.c), this.b);
    }

    @Override // ha6
    public final void invoke(Object obj) {
        ((vj) obj).n((uj) this.d, this.c, this.b);
    }

    @Override // u17
    public final Object l(d07 d07Var, cz6 cz6Var, int i) {
        long j;
        try {
            sq5 a = g31.a((IBinder) this.d);
            pq5 p = sq5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(lv6.a(cz6Var.c, bundle));
            }
            yc9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                d07Var.t();
                i3 = d07Var.t.l0();
                d07Var.t();
                j = d07Var.t.k();
            } else {
                j = this.b;
            }
            return d07Var.o(cz6Var, f, i3, j);
        } catch (RuntimeException e) {
            xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return zre.b(e);
        }
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                if (j > 0) {
                    TLRPC.UserFull Y1 = ef7.s1(i2).Y1(wec.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str = Y1.about;
                        if ((str != null ? str : "").equals(trim)) {
                            hl.u1(editText);
                            idVar.dismiss();
                            break;
                        } else {
                            Y1.about = trim;
                            lq7.f(i2).k(68, Long.valueOf(j), Y1);
                        }
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    lq7.e().k(lq7.S4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new hf2(b2), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = ef7.s1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str2 = N0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            hl.u1(editText);
                            idVar.dismiss();
                            break;
                        } else {
                            N0.about = obj2;
                            lq7 f = lq7.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(31, N0, 0, bool, bool);
                        }
                    }
                    lq7.e().k(lq7.S4, 2, Long.valueOf(j));
                    ef7 s1 = ef7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new n85(s1, N0, obj2, (byte) 20), 64);
                }
                idVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = ef7.s1(wec.t0).X3.edit();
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
    @Override // rp5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        ngc ngcVar = (ngc) this.d;
        int i = this.c;
        long j = this.b;
        pp5 p = imageReceiver.p();
        pp5 u = imageReceiver.u();
        if (!z || p == null) {
            return;
        }
        if (u != null) {
            Drawable drawable = u.d;
            if (drawable instanceof uzc) {
                list = ((uzc) drawable).a;
                bitmap = p.c;
                if (bitmap == null) {
                    Drawable drawable2 = p.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                ngcVar.a(new nzc(bitmap, 0, list));
                kf2.e(i);
                kf2.s.c(new gf2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = p.c;
        if (bitmap == null) {
        }
        ngcVar.a(new nzc(bitmap, 0, list));
        kf2.e(i);
        kf2.s.c(new gf2(j, bitmap, (byte) 0));
    }

    public /* synthetic */ lf(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public /* synthetic */ lf(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public /* synthetic */ lf(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // rp5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // rp5
    public final void G(int i, Drawable drawable) {
    }
}
