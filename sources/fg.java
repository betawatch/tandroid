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
import org.telegram.tlgen.TLMethod_account_updateProfile;
import org.telegram.tlgen.TLMethod_messages_editChatAbout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class fg implements vd, gf6, ku5, w67, z67, cn7, cw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fg(ok okVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = okVar;
        this.c = i;
        this.b = j;
    }

    @Override // cn7
    public final void a(String str) {
        ((kua) this.d).L0(this.c, str, this.b);
    }

    @Override // cw2
    public final void accept(Object obj) {
        grb grbVar = (grb) this.d;
        f73 f73Var = (f73) obj;
        grbVar.h.getClass();
        byte[] l3 = klf.l3(f73Var.a, f73Var.c);
        m88 m88Var = grbVar.c;
        m88Var.L(l3.length, l3);
        grbVar.a.e(l3.length, m88Var);
        long j = f73Var.b;
        is4 is4Var = grbVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            uaf.p(is4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = is4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        grbVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    @Override // w67
    public final void g(br8 br8Var, g47 g47Var) {
        c77 c77Var = (c77) this.d;
        br8Var.p(c77Var.f(g47Var, br8Var, this.c), this.b);
    }

    @Override // gf6
    public final void invoke(Object obj) {
        ((pk) obj).n((ok) this.d, this.c, this.b);
    }

    @Override // z67
    public final Object m(i57 i57Var, g47 g47Var, int i) {
        long j;
        try {
            lv5 a = l41.a((IBinder) this.d);
            iv5 p = lv5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(p07.a(g47Var.c, bundle));
            }
            gk9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                i57Var.t();
                i3 = i57Var.t.l0();
                i57Var.t();
                j = i57Var.t.k();
            } else {
                j = this.b;
            }
            return i57Var.o(g47Var, f, i3, j);
        } catch (RuntimeException e) {
            rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return v1f.b(e);
        }
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                if (j > 0) {
                    TLRPC.UserFull a2 = pk7.u1(i2).a2(znc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (a2 != null) {
                        String str = a2.about;
                        if ((str != null ? str : "").equals(trim)) {
                            bm.x1(editText);
                            deVar.dismiss();
                            break;
                        } else {
                            a2.about = trim;
                            xw7.f(i2).k(70, Long.valueOf(j), a2);
                        }
                    }
                    TLMethod_account_updateProfile tLMethod_account_updateProfile = new TLMethod_account_updateProfile();
                    tLMethod_account_updateProfile.about = trim;
                    xw7.e().k(xw7.X4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_updateProfile, new eh2(b2), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = pk7.u1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str2 = N0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            bm.x1(editText);
                            deVar.dismiss();
                            break;
                        } else {
                            N0.about = obj2;
                            xw7 f = xw7.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, N0, 0, bool, bool);
                        }
                    }
                    xw7.e().k(xw7.X4, 2, Long.valueOf(j));
                    pk7 u1 = pk7.u1(i2);
                    TLMethod_messages_editChatAbout tLMethod_messages_editChatAbout = new TLMethod_messages_editChatAbout();
                    tLMethod_messages_editChatAbout.peer = u1.l1(-j2);
                    tLMethod_messages_editChatAbout.about = obj2;
                    u1.getConnectionsManager().sendRequest(tLMethod_messages_editChatAbout, new jd5(u1, N0, obj2, (byte) 23), 64);
                }
                deVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = pk7.u1(znc.t0).Z3.edit();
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
    @Override // ku5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        cqc cqcVar = (cqc) this.d;
        int i = this.c;
        long j = this.b;
        iu5 o = imageReceiver.o();
        iu5 t = imageReceiver.t();
        if (!z || o == null) {
            return;
        }
        if (t != null) {
            Drawable drawable = t.d;
            if (drawable instanceof q9d) {
                list = ((q9d) drawable).a;
                bitmap = o.c;
                if (bitmap == null) {
                    Drawable drawable2 = o.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                cqcVar.a(new i9d(bitmap, 0, list));
                hh2.e(i);
                hh2.s.b(new dh2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = o.c;
        if (bitmap == null) {
        }
        cqcVar.a(new i9d(bitmap, 0, list));
        hh2.e(i);
        hh2.s.b(new dh2(j, bitmap, (byte) 0));
    }

    public /* synthetic */ fg(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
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

    @Override // ku5
    public final void o(ImageReceiver imageReceiver) {
    }

    @Override // ku5
    public final void G(int i, Drawable drawable) {
    }
}
