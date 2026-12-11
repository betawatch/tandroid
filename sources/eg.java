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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class eg implements ud, td6, at5, s47, v47, xk7, sv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ eg(nk nkVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = nkVar;
        this.c = i;
        this.b = j;
    }

    @Override // xk7
    public final void a(String str) {
        ((era) this.d).J0(this.c, str, this.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // at5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        xkc xkcVar = (xkc) this.d;
        int i = this.c;
        long j = this.b;
        ys5 p = imageReceiver.p();
        ys5 u = imageReceiver.u();
        if (!z || p == null) {
            return;
        }
        if (u != null) {
            Drawable drawable = u.d;
            if (drawable instanceof c4d) {
                list = ((c4d) drawable).a;
                bitmap = p.c;
                if (bitmap == null) {
                    Drawable drawable2 = p.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                xkcVar.a(new u3d(bitmap, 0, list));
                yg2.e(i);
                yg2.s.b(new ug2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = p.c;
        if (bitmap == null) {
        }
        xkcVar.a(new u3d(bitmap, 0, list));
        yg2.e(i);
        yg2.s.b(new ug2(j, bitmap, (byte) 0));
    }

    @Override // sv2
    public final void accept(Object obj) {
        cnb cnbVar = (cnb) this.d;
        w63 w63Var = (w63) obj;
        cnbVar.h.getClass();
        byte[] l3 = wff.l3(w63Var.a, w63Var.c);
        o58 o58Var = cnbVar.c;
        o58Var.L(l3.length, l3);
        cnbVar.a.e(l3.length, o58Var);
        long j = w63Var.b;
        sr4 sr4Var = cnbVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            g5f.p(sr4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = sr4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        cnbVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    @Override // s47
    public final void f(fo8 fo8Var, d27 d27Var) {
        y47 y47Var = (y47) this.d;
        fo8Var.p(y47Var.f(d27Var, fo8Var, this.c), this.b);
    }

    @Override // td6
    public final void invoke(Object obj) {
        ((ok) obj).n((nk) this.d, this.c, this.b);
    }

    @Override // v47
    public final Object n(e37 e37Var, d27 d27Var, int i) {
        long j;
        try {
            bu5 a = o41.a((IBinder) this.d);
            yt5 p = bu5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(my6.a(d27Var.c, bundle));
            }
            dh9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                e37Var.t();
                i3 = e37Var.t.l0();
                e37Var.t();
                j = e37Var.t.k();
            } else {
                j = this.b;
            }
            return e37Var.o(d27Var, f, i3, j);
        } catch (RuntimeException e) {
            hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return jwe.b(e);
        }
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                if (j > 0) {
                    TLRPC.UserFull Y1 = li7.s1(i2).Y1(djc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str = Y1.about;
                        if ((str != null ? str : "").equals(trim)) {
                            am.w1(editText);
                            ceVar.dismiss();
                            break;
                        } else {
                            Y1.about = trim;
                            ru7.f(i2).k(70, Long.valueOf(j), Y1);
                        }
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    ru7.e().k(ru7.U4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new vg2(b2), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = li7.s1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str2 = N0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            am.w1(editText);
                            ceVar.dismiss();
                            break;
                        } else {
                            N0.about = obj2;
                            ru7 f = ru7.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, N0, 0, bool, bool);
                        }
                    }
                    ru7.e().k(ru7.U4, 2, Long.valueOf(j));
                    li7 s1 = li7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new zb5(s1, N0, obj2, (byte) 20), 64);
                }
                ceVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = li7.s1(djc.t0).Z3.edit();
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

    public /* synthetic */ eg(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public /* synthetic */ eg(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public /* synthetic */ eg(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // at5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // at5
    public final void y0(int i, Drawable drawable) {
    }
}
