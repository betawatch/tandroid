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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg implements fe, z96, jp5, j17, m17, lh7, tu2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lg(uk ukVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = ukVar;
        this.c = i;
        this.b = j;
    }

    @Override // lh7
    public final void a(String str) {
        ((zla) this.d).F0(this.c, str, this.b);
    }

    @Override // tu2
    public final void accept(Object obj) {
        thb thbVar = (thb) this.d;
        w53 w53Var = (w53) obj;
        thbVar.h.getClass();
        byte[] l3 = iaf.l3(w53Var.a, w53Var.c);
        n08 n08Var = thbVar.c;
        n08Var.L(l3.length, l3);
        thbVar.a.e(l3.length, n08Var);
        long j = w53Var.b;
        np4 np4Var = thbVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            kze.p(np4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = np4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        thbVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    @Override // j17
    public final void f(zi8 zi8Var, uy6 uy6Var) {
        p17 p17Var = (p17) this.d;
        zi8Var.p(p17Var.f(uy6Var, zi8Var, this.c), this.b);
    }

    @Override // z96
    public final void invoke(Object obj) {
        ((vk) obj).k((uk) this.d, this.c, this.b);
    }

    @Override // m17
    public final Object k(vz6 vz6Var, uy6 uy6Var, int i) {
        long j;
        try {
            kq5 a = f41.a((IBinder) this.d);
            hq5 p = kq5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(dv6.a(uy6Var.c, bundle));
            }
            bc9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                vz6Var.t();
                i3 = vz6Var.t.l0();
                vz6Var.t();
                j = vz6Var.t.k();
            } else {
                j = this.b;
            }
            return vz6Var.o(uy6Var, f, i3, j);
        } catch (RuntimeException e) {
            rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return pqe.b(e);
        }
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                if (j > 0) {
                    TLRPC.UserFull Z1 = ye7.t1(i2).Z1(aec.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Z1 != null) {
                        String str = Z1.about;
                        if ((str != null ? str : "").equals(trim)) {
                            hm.t1(editText);
                            ieVar.dismiss();
                            break;
                        } else {
                            Z1.about = trim;
                            op7.f(i2).k(68, Long.valueOf(j), Z1);
                        }
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    op7.e().k(op7.S4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new dg2(b2), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull O0 = ye7.t1(i2).O0(j2);
                    String obj2 = editText.getText().toString();
                    if (O0 != null) {
                        String str2 = O0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            hm.t1(editText);
                            ieVar.dismiss();
                            break;
                        } else {
                            O0.about = obj2;
                            op7 f = op7.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(31, O0, 0, bool, bool);
                        }
                    }
                    op7.e().k(op7.S4, 2, Long.valueOf(j));
                    ye7 t1 = ye7.t1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = t1.k1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    t1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new e85(t1, O0, obj2, (byte) 20), 64);
                }
                ieVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = ye7.t1(aec.t0).X3.edit();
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
    @Override // jp5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        rfc rfcVar = (rfc) this.d;
        int i = this.c;
        long j = this.b;
        hp5 p = imageReceiver.p();
        hp5 u = imageReceiver.u();
        if (!z || p == null) {
            return;
        }
        if (u != null) {
            Drawable drawable = u.d;
            if (drawable instanceof myc) {
                list = ((myc) drawable).a;
                bitmap = p.c;
                if (bitmap == null) {
                    Drawable drawable2 = p.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                rfcVar.a(new fyc(bitmap, 0, list));
                gg2.e(i);
                gg2.s.c(new cg2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = p.c;
        if (bitmap == null) {
        }
        rfcVar.a(new fyc(bitmap, 0, list));
        gg2.e(i);
        gg2.s.c(new cg2(j, bitmap, (byte) 0));
    }

    public /* synthetic */ lg(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public /* synthetic */ lg(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public /* synthetic */ lg(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // jp5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // jp5
    public final void G(int i, Drawable drawable) {
    }
}
